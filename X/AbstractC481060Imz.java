package X;

import android.content.Context;
import android.text.TextUtils;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0Imz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC481060Imz {
    public static final /* synthetic */ int LJIIIIZZ = 0;
    public final Context LIZ;
    public String LIZIZ;
    public String LIZJ;
    public String[] LIZLLL;
    public String LJ;
    public String LJFF;
    public String LJI;
    public volatile boolean LJII;

    public abstract String LIZ(String str, String str2);

    public abstract String LIZJ(String str, String str2);

    public abstract String LIZLLL(String str, String str2);

    public abstract String LJ(String str, String str2);

    public abstract String LJIIIIZZ(String str, String str2);

    public abstract boolean LJIIIZ();

    public abstract String[] LJIIJJI(String str, String str2, String str3);

    public abstract String LJIIL(String str, String str2, String str3);

    public abstract void LJIILIIL(String str, String str2, String str3);

    public abstract String LJIILJJIL(String str, String str2);

    public final String LJI() {
        return C480980Imr.LJ(this.LIZ);
    }

    public final String LJII() {
        return C480980Imr.LJFF(this.LIZ);
    }

    public AbstractC481060Imz() {
        Context contextLIZ = C473470Iak.LIZ();
        Intrinsics.checkNotNullExpressionValue(contextLIZ, "getApplicationContext()");
        this.LIZ = contextLIZ;
    }

    public final boolean LJIIJ() {
        String str;
        if (TextUtils.isEmpty(this.LIZIZ) || TextUtils.isEmpty(this.LIZJ)) {
            return false;
        }
        String[] strArr = this.LIZLLL;
        if (strArr != null) {
            str = strArr[0];
        } else {
            str = null;
        }
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(this.LJ) || TextUtils.isEmpty(this.LJFF) || TextUtils.isEmpty(this.LJI)) {
            return false;
        }
        return true;
    }

    public static String LIZIZ(String dir, String... path) {
        Intrinsics.checkNotNullParameter(dir, "dir");
        Intrinsics.checkNotNullParameter(path, "path");
        StringBuilder sb = new StringBuilder(dir);
        String separator = File.separator;
        Intrinsics.checkNotNullExpressionValue(separator, "separator");
        if (StringsKt__StringsJVMKt.endsWith$default(dir, separator, false, 2, null)) {
            sb.deleteCharAt(sb.length() - 1);
        }
        for (String str : path) {
            if (!TextUtils.isEmpty(str)) {
                sb.append(File.separator);
                sb.append(str);
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "sb.toString()");
        return string;
    }

    public boolean LJFF(String appid, String version, String versionType, boolean z) {
        Intrinsics.checkNotNullParameter(appid, "appid");
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(versionType, "versionType");
        if (this.LJII) {
            return LJIIJ();
        }
        this.LJII = true;
        this.LIZIZ = LIZLLL(appid, versionType);
        this.LIZJ = LIZJ(appid, versionType);
        this.LJ = LJ(appid, versionType);
        this.LJFF = LIZ(appid, versionType);
        this.LJI = LJIIL(appid, version, versionType);
        this.LIZLLL = LJIIJJI(appid, versionType, version);
        LJIILJJIL(appid, versionType);
        C481050Imy.LIZLLL();
        LJIIIIZZ(appid, versionType);
        return LJIIJ();
    }
}
