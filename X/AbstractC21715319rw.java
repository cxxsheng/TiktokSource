package X;

import android.text.TextUtils;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mira.plugin.core.func.soloader.SoLoader;
import dalvik.system.BaseDexClassLoader;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.19rw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public abstract class AbstractC21715319rw implements InterfaceC21715419rx {
    public SoLoader.Config LIZ;
    public Method LIZIZ;

    public final String LJ(Object obj) {
        try {
            return (String) this.LIZIZ.invoke(obj, new Object[0]);
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // X.InterfaceC21715419rx
    public void LIZ(SoLoader.Config config) {
        try {
            Method declaredMethod = BaseDexClassLoader.class.getDeclaredMethod("getLdLibraryPath", new Class[0]);
            this.LIZIZ = declaredMethod;
            declaredMethod.setAccessible(true);
        } catch (Throwable th) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("init getLdLibraryPath method error:\n");
            sb.append(Log.getStackTraceString(th));
            C21715519ry.LIZ(StringBuilderCache.release(sb));
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("soloader");
            this.LIZ = config;
        } catch (Throwable th2) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("init soloader so error:\n");
            sb2.append(Log.getStackTraceString(th2));
            C21715519ry.LIZ(StringBuilderCache.release(sb2));
            throw th2;
        }
    }

    public final boolean LIZLLL(String str) throws Throwable {
        String strSubstring;
        String strSubstring2;
        int i;
        int i2;
        int iLastIndexOf;
        if (this.LIZ == null) {
            return false;
        }
        if (str == null || TextUtils.isEmpty(str) || (iLastIndexOf = str.lastIndexOf(File.separatorChar)) < 0) {
            strSubstring = str;
        } else {
            strSubstring = str.substring(iLastIndexOf + 1);
        }
        String pkgFromSoName = this.LIZ.getPkgFromSoName(strSubstring);
        this.LIZ.getStateWrapper().dispatchStateChange(strSubstring, pkgFromSoName, 60000, null);
        if (TextUtils.isEmpty(pkgFromSoName)) {
            this.LIZ.getStateWrapper().dispatchStateChange(strSubstring, pkgFromSoName, 63004, null);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(" get pkg from so name fail,so name=");
            sb.append(strSubstring);
            C21715519ry.LIZ(StringBuilderCache.release(sb));
            return false;
        }
        if (!this.LIZ.getAction().checkPluginReady(strSubstring)) {
            this.LIZ.getStateWrapper().dispatchStateChange(strSubstring, pkgFromSoName, 63003, null);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(" check plugin ready fail,so name=");
            sb2.append(strSubstring);
            C21715519ry.LIZ(StringBuilderCache.release(sb2));
            return false;
        }
        ClassLoader classLoader = this.LIZ.getClassLoader(pkgFromSoName);
        if (!(classLoader instanceof BaseDexClassLoader)) {
            this.LIZ.getStateWrapper().dispatchStateChange(strSubstring, pkgFromSoName, 63005, null);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(" get classloader from pkg fail,so name=");
            sb3.append(strSubstring);
            sb3.append("; pkg=");
            sb3.append(pkgFromSoName);
            sb3.append("; classloader=");
            sb3.append(classLoader);
            C21715519ry.LIZ(StringBuilderCache.release(sb3));
            return false;
        }
        BaseDexClassLoader baseDexClassLoader = (BaseDexClassLoader) classLoader;
        if (strSubstring.startsWith("lib") && strSubstring.endsWith(".so")) {
            strSubstring2 = strSubstring.substring(3, strSubstring.lastIndexOf(".so"));
        } else {
            strSubstring2 = strSubstring;
        }
        String strFindLibrary = baseDexClassLoader.findLibrary(strSubstring2);
        if (!TextUtils.equals(strFindLibrary, str)) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("origin path=");
            sb4.append(str);
            sb4.append(" >>> real path=");
            sb4.append(strFindLibrary);
            C21715519ry.LIZ(StringBuilderCache.release(sb4));
        }
        if (TextUtils.isEmpty(strFindLibrary)) {
            this.LIZ.getStateWrapper().dispatchStateChange(strSubstring, pkgFromSoName, 63006, null);
            th = null;
        } else {
            try {
                boolean zLIZIZ = LIZIZ(strFindLibrary, baseDexClassLoader, LJ(baseDexClassLoader));
                SoLoader.StateManagerWrapper stateWrapper = this.LIZ.getStateWrapper();
                if (zLIZIZ) {
                    i = 61000;
                } else {
                    i = 63001;
                }
                stateWrapper.dispatchStateChange(strSubstring, pkgFromSoName, i, null);
                th = null;
                if (zLIZIZ) {
                    return true;
                }
            } catch (Throwable th) {
                th = th;
                this.LIZ.getStateWrapper().dispatchStateChange(strSubstring, pkgFromSoName, 63001, th);
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("load fail, real path=");
                sb5.append(strFindLibrary);
                sb5.append(", err info=");
                sb5.append(Log.getStackTraceString(th));
                C21715519ry.LIZ(StringBuilderCache.release(sb5));
            }
        }
        boolean zExtraWithProcessAndThreadLock = this.LIZ.getExtraAction().extraWithProcessAndThreadLock(pkgFromSoName, strSubstring);
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("origin path=");
        sb6.append(str);
        sb6.append(" >>> real path=");
        sb6.append(strFindLibrary);
        sb6.append(" >>> extraResult=");
        sb6.append(zExtraWithProcessAndThreadLock);
        C21715519ry.LIZ(StringBuilderCache.release(sb6));
        if (!zExtraWithProcessAndThreadLock) {
            this.LIZ.getStateWrapper().dispatchStateChange(strSubstring, pkgFromSoName, 63007, null);
            if (th == null) {
                return false;
            }
            throw th;
        }
        String strFindLibrary2 = baseDexClassLoader.findLibrary(strSubstring2);
        if (!TextUtils.equals(strFindLibrary2, str)) {
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("extra after, origin path=");
            sb7.append(str);
            sb7.append(" >>> real path=");
            sb7.append(strFindLibrary2);
            C21715519ry.LIZ(StringBuilderCache.release(sb7));
        }
        if (TextUtils.isEmpty(strFindLibrary2)) {
            this.LIZ.getStateWrapper().dispatchStateChange(strSubstring, pkgFromSoName, 63008, null);
            return false;
        }
        try {
            C2382251I7g c2382251I7g = new C2382251I7g(new File(strFindLibrary2));
            try {
                List<String> listLIZ = c2382251I7g.LIZ();
                Collections.sort(listLIZ);
                try {
                    c2382251I7g.close();
                } catch (IOException unused) {
                }
                Iterator<String> it = listLIZ.iterator();
                while (it.hasNext()) {
                    LIZLLL(it.next());
                }
                try {
                    boolean zLIZIZ2 = LIZIZ(strFindLibrary2, baseDexClassLoader, LJ(baseDexClassLoader));
                    SoLoader.StateManagerWrapper stateWrapper2 = this.LIZ.getStateWrapper();
                    if (zLIZIZ2) {
                        i2 = 62000;
                    } else {
                        i2 = 63002;
                    }
                    stateWrapper2.dispatchStateChange(strSubstring, pkgFromSoName, i2, null);
                    return zLIZIZ2;
                } catch (Throwable th2) {
                    this.LIZ.getStateWrapper().dispatchStateChange(strSubstring, pkgFromSoName, 63002, th2);
                    StringBuilder sb8 = StringBuilderCache.get();
                    sb8.append("load fail, real path=");
                    sb8.append(strFindLibrary2);
                    sb8.append(", err info=");
                    sb8.append(Log.getStackTraceString(th2));
                    C21715519ry.LIZ(StringBuilderCache.release(sb8));
                    throw th2;
                }
            } finally {
            }
        } catch (Throwable th3) {
            throw th3;
        }
    }
}
