package X;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pia.core.setting.Config;
import com.bytedance.pia.core.setting.Settings;
import com.bytedance.pia.core.utils.DefaultResourceLoader;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ttnet.utils.RetrofitUtils;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.SetsKt__SetsJVMKt;

/* renamed from: X.1GAt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public class C2332201GAt {
    public String LIZ;
    public String LIZIZ;
    public Object LIZJ;
    public boolean LIZLLL;
    public Config LJ;
    public String LJFF;
    public C2332211GAu LJI;
    public C1GBE LJII;
    public Uri LJIIIIZZ;

    public final String LIZIZ() {
        if (TextUtils.isEmpty(this.LIZIZ)) {
            return null;
        }
        if (!Settings.LIZ().LJIILJJIL() && !this.LIZIZ.contains("__pia_manifest__") && !this.LIZIZ.contains("_pia_")) {
            return null;
        }
        String str = this.LJFF;
        if (str != null) {
            return str;
        }
        Uri uri = Uri.parse(this.LIZIZ);
        this.LJIIIIZZ = uri;
        String strLJ = C029N.LJ(uri, null);
        this.LJFF = strLJ;
        return strLJ;
    }

    public final C2332391GBm LIZ() {
        C1GB2 c1gb2;
        C1G1A c1g1aCreate;
        InterfaceC410580Fwb interfaceC410580FwbCreate;
        String strCreate;
        Object obj = this.LIZJ;
        Map<String, ?> mapCreate = null;
        if (!(obj instanceof InterfaceC1526170pi0) || (c1gb2 = (C1GB2) ((InterfaceC1526170pi0) obj).get(C1GB2.class)) == null) {
            c1gb2 = C1GB2.LIZ;
        }
        c1gb2.LIZIZ("initialize.start", System.currentTimeMillis());
        Lazy<Settings> lazy = Settings.LJJIII;
        if (!C19869612hv.LIZ().LJIILIIL()) {
            return null;
        }
        LIZIZ();
        String str = this.LJFF;
        if (str == null || str.isEmpty()) {
            return null;
        }
        if (!C2332191GAs.LIZLLL(this.LJIIIIZZ)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[Runtime]: url is not support. Url: ");
            sb.append(this.LIZIZ);
            C1GBK.LJIIIIZZ(StringBuilderCache.release(sb));
            return null;
        }
        boolean z = false;
        boolean booleanQueryParameter = this.LJIIIIZZ.getBooleanQueryParameter("_pia_", false);
        if (!booleanQueryParameter && this.LJIIIIZZ.getBooleanQueryParameter("__pia_manifest__", false)) {
            z = true;
        }
        if (C19869612hv.LIZ().LJIILJJIL()) {
            Config configLIZIZ = Config.LIZIZ(this.LJIIIIZZ);
            this.LJ = configLIZIZ;
            if (configLIZIZ == null && booleanQueryParameter) {
                this.LJ = new Config(SetsKt__SetsJVMKt.setOf("prefetch"), "", "", false);
            }
        }
        if (this.LJ == null && booleanQueryParameter) {
            this.LJ = Config.LIZIZ(this.LJIIIIZZ);
        }
        if (this.LJ == null && z) {
            this.LJ = Config.LJI;
        }
        if (this.LJ == null) {
            return null;
        }
        C1GBA c1gbaLIZIZ = C1GB4.LIZ.LIZIZ(this.LIZ);
        C1G1G<C1G1A> c1g1g = c1gbaLIZIZ.LIZJ;
        if (c1g1g == null) {
            c1g1g = C1GBB.LIZLLL;
        }
        if (c1g1g != null) {
            try {
                c1g1aCreate = c1g1g.create(this.LIZJ);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.pi.co.ru.pia1", "bu", "java/lang/Throwable", ProfileManager.VERSION);
                C1GBK.LIZJ("[Runtime] create ResourceLoader error:", th);
            }
        } else {
            c1g1aCreate = null;
        }
        DefaultResourceLoader defaultResourceLoader = new DefaultResourceLoader(c1g1aCreate);
        C1G1G<InterfaceC410580Fwb> c1g1g2 = c1gbaLIZIZ.LJ;
        if (c1g1g2 != null || (c1g1g2 = C1GBB.LJFF) != null) {
            try {
                interfaceC410580FwbCreate = c1g1g2.create(this.LIZJ);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.pi.co.ru.pia1", "bu", "java/lang/Throwable", ProfileManager.VERSION);
                C1GBK.LIZJ("[Runtime] create Retrofit error:", th2);
            }
            if (interfaceC410580FwbCreate == null) {
                interfaceC410580FwbCreate = new InterfaceC410580Fwb() { // from class: X.1G1D
                    @Override // X.InterfaceC410580Fwb
                    public final Object create(String str2, Class cls) {
                        return RetrofitUtils.createSsService(str2, cls);
                    }
                };
            }
        } else {
            interfaceC410580FwbCreate = new InterfaceC410580Fwb() { // from class: X.1G1D
                @Override // X.InterfaceC410580Fwb
                public final Object create(String str2, Class cls) {
                    return RetrofitUtils.createSsService(str2, cls);
                }
            };
        }
        C1G1G<String> c1g1g3 = c1gbaLIZIZ.LIZIZ;
        if (c1g1g3 != null) {
            try {
                strCreate = c1g1g3.create(this.LIZJ);
            } catch (Throwable th3) {
                CatcherTrace.reportThrowable(th3, "c.b.pi.co.ru.pia1", "bu", "java/lang/Throwable", ProfileManager.VERSION);
                C1GBK.LIZJ("[Runtime] create custom UserAgent error:", th3);
            }
            if (strCreate == null) {
                strCreate = "";
            }
        } else {
            strCreate = "";
        }
        C1G1G<Map<String, ?>> c1g1g4 = c1gbaLIZIZ.LJI;
        if (c1g1g4 != null) {
            try {
                mapCreate = c1g1g4.create(this.LIZJ);
            } catch (Throwable th4) {
                CatcherTrace.reportThrowable(th4, "c.b.pi.co.ru.pia1", "bu", "java/lang/Throwable", ProfileManager.VERSION);
                C1GBK.LIZJ("[Runtime] create globalProps error:", th4);
            }
        }
        return new C2332391GBm(this.LJIIIIZZ, this.LJFF, this.LIZ, this.LIZJ, this.LIZLLL, defaultResourceLoader, interfaceC410580FwbCreate, strCreate, this.LJ, mapCreate, c1gb2, this.LJI, this.LJII);
    }
}
