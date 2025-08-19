package X;

import android.content.Context;
import android.content.res.AssetManager;
import bytekn.foundation.io.file.FileManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.1FdC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2315271FdC {
    public final Object LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final C2316701FfV<String, String> LIZLLL = new C2316701FfV<>(true);
    public final C2316701FfV<String, Boolean> LJ = new C2316701FfV<>(true);
    public final C2316701FfV<String, String> LJFF = new C2316701FfV<>(true);
    public final ArrayList<String> LJI = CollectionsKt__CollectionsKt.arrayListOf("algo_ggl1pqhlhmg7p");

    public final boolean LIZIZ(String fileName) {
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        boolean z = false;
        if (LJI(fileName)) {
            return false;
        }
        try {
            C2315491FdY c2315491FdYLJ = LJ(fileName);
            if (c2315491FdYLJ != null) {
                z = true;
                FileManager.LIZ.getClass();
                FileManager.LIZIZ(c2315491FdYLJ);
            }
            return z;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.u.eff1.alg.BuiltInResourceManager", "exists", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    public final boolean LJI(String str) {
        int iLastIndexOf$default;
        if (this.LIZJ && (iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) str, '/', 0, false, 6, (Object) null) + 1) < str.length()) {
            String strSubstring = str.substring(iLastIndexOf$default);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String).substring(startIndex)");
            if (this.LJI.contains(C2314831FcU.LIZLLL(strSubstring))) {
                return true;
            }
        }
        return false;
    }

    public final String LIZ(String str) {
        Object objCreateFailure;
        String strReplace$default;
        String str2 = this.LIZLLL.get(str);
        if (str2 == null) {
            try {
                objCreateFailure = str.substring(0, StringsKt__StringsKt.lastIndexOf$default((CharSequence) str, "/", 0, false, 6, (Object) null));
                Intrinsics.checkNotNullExpressionValue(objCreateFailure, "this as java.lang.String…ing(startIndex, endIndex)");
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.u.eff1.alg.BuiltInResourceManager", "exchangeRequirement", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = "";
            }
            String str3 = (String) objCreateFailure;
            if (StringsKt__StringsJVMKt.startsWith$default(str3, "tt", false, 2, null)) {
                String strSubstring = str3.substring(2, str3.length());
                Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                strReplace$default = StringsKt__StringsJVMKt.replace$default(str, str3, Intrinsics.stringPlus("algo", strSubstring), false, 4, (Object) null);
            } else {
                strReplace$default = str;
            }
            String strLIZLLL = C2314831FcU.LIZLLL(str);
            String strReplace$default2 = StringsKt__StringsJVMKt.replace$default(strReplace$default, strLIZLLL, C028C.LIZ(strLIZLLL), false, 4, (Object) null);
            this.LIZLLL.put(str, strReplace$default2);
            return strReplace$default2;
        }
        return str2;
    }

    public final List<String> LIZJ(String filePath) throws IOException {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Object obj = this.LIZ;
        List<String> list = null;
        if (!(obj instanceof Context)) {
            return null;
        }
        try {
            String[] list2 = ((Context) obj).getApplicationContext().getAssets().list(filePath);
            if (list2 != null) {
                ArrayList arrayList = new ArrayList();
                int length = list2.length;
                int i = 0;
                while (i < length) {
                    String it = list2[i];
                    i++;
                    Intrinsics.checkNotNullExpressionValue(it, "it");
                    if (!LJI(it)) {
                        arrayList.add(it);
                    }
                }
                list = CollectionsKt___CollectionsKt.toList(arrayList);
                return list;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.u.eff1.alg.BuiltInResourceManager", "li", "java/lang/Exception", ProfileManager.VERSION);
            C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
            String strStringPlus = Intrinsics.stringPlus("error in list file: ", filePath);
            c2318031Fhe.getClass();
            C2318031Fhe.LIZIZ("effect_platform", strStringPlus, e);
        }
        return list;
    }

    public final C2315491FdY LJ(String str) throws IOException {
        if (!(this.LIZ instanceof Context) || LJI(str)) {
            return null;
        }
        Object obj = this.LIZ;
        if (obj != null) {
            AssetManager assets = ((Context) obj).getApplicationContext().getAssets();
            String strLIZLLL = C2314831FcU.LIZLLL(str);
            if (this.LIZIZ != null && new Regex(this.LIZIZ).matches(strLIZLLL)) {
                throw new RuntimeException(Intrinsics.stringPlus(str, " manually excluded by DownloadableModelSupport.exclusionPattern"));
            }
            C2315491FdY c2315491FdY = new C2315491FdY();
            InputStream inputStreamOpen = assets.open(str, 2);
            Intrinsics.checkNotNullExpressionValue(inputStreamOpen, "assetManager.open(fileNa…Manager.ACCESS_STREAMING)");
            c2315491FdY.LIZ = inputStreamOpen;
            return c2315491FdY;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.content.Context");
    }

    public final String LJFF(String filePath) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        if (!(this.LIZ instanceof Context) || LJI(filePath)) {
            return null;
        }
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(((Context) this.LIZ).getApplicationContext().getAssets().open(filePath)));
            try {
                StringBuilder sb = new StringBuilder();
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line != null) {
                        sb.append(line);
                    } else {
                        String string = sb.toString();
                        CloseableKt.closeFinally(bufferedReader, null);
                        return string;
                    }
                }
            } finally {
                th = th;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.u.eff1.alg.BuiltInResourceManager", "reafi", "java/lang/Exception", ProfileManager.VERSION);
            C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("AssetUtils#loadJson::jsonFilePath=");
            sb2.append(filePath);
            sb2.append(", file not exists");
            String strRelease = StringBuilderCache.release(sb2);
            c2318031Fhe.getClass();
            C2318031Fhe.LIZ("effect_platform", strRelease);
            return null;
        }
    }

    public final boolean LIZLLL(String str, Function1<? super String, Unit> function1) {
        Object objCreateFailure;
        try {
            objCreateFailure = str.substring(0, StringsKt__StringsKt.lastIndexOf$default((CharSequence) str, "/", 0, false, 6, (Object) null));
            Intrinsics.checkNotNullExpressionValue(objCreateFailure, "this as java.lang.String…ing(startIndex, endIndex)");
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.u.eff1.alg.BuiltInResourceManager", "lookupBuiltInModel", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        String strStringPlus = "";
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = "";
        }
        String strStringPlus2 = (String) objCreateFailure;
        if (StringsKt__StringsJVMKt.startsWith$default(strStringPlus2, "tt", false, 2, null)) {
            String strSubstring = strStringPlus2.substring(2, strStringPlus2.length());
            Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            strStringPlus2 = Intrinsics.stringPlus("algo", strSubstring);
        }
        if (strStringPlus2.length() > 0) {
            strStringPlus = Intrinsics.stringPlus("/", strStringPlus2);
        }
        String strStringPlus3 = Intrinsics.stringPlus("model", strStringPlus);
        List<String> listLIZJ = LIZJ(strStringPlus3);
        String strLIZ = C028C.LIZ(C2314831FcU.LIZLLL(str));
        if (listLIZJ != null) {
            for (String str2 : listLIZJ) {
                if (Intrinsics.areEqual(C2314831FcU.LIZLLL(str2), strLIZ)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("asset://");
                    sb.append(strStringPlus3);
                    sb.append('/');
                    sb.append(str2);
                    function1.invoke(StringBuilderCache.release(sb));
                    return true;
                }
            }
        }
        return false;
    }

    public C2315271FdC(Object obj, String str, boolean z) {
        this.LIZ = obj;
        this.LIZIZ = str;
        this.LIZJ = z;
    }
}
