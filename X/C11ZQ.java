package X;

import android.text.TextUtils;
import com.ss.android.ad.applinksdk.model.AppLinkEventConfig;
import com.ss.android.ad.applinksdk.model.BizLineType;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.11ZQ, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11ZQ {
    public static final String LIZ = C11ZQ.class.getSimpleName();

    public static C11ZY LIZ(int i, boolean z) {
        C11ZY c11zy = new C11ZY();
        C19567811aL c19567811aL = C19565611Zz.LIZ;
        C11PA c11pa = (C11PA) C19565611Zz.LIZIZ(C11PA.class);
        boolean z2 = true;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    C11W1.LJFF(LIZ, "generateCommonAppLinkActionConfig", "传入的场景值有问题");
                    return c11zy;
                }
                c11zy.LIZJ = true;
                c11zy.LJFF = z;
                return c11zy;
            }
            c11zy.LIZIZ = true;
            c11zy.LIZ = true;
            return c11zy;
        }
        if (c11pa == null || c11pa.getTTDownloaderAdSettings().optInt("enable_market_jump_show_toast", 0) != 1) {
            z2 = false;
        }
        c11zy.LIZLLL = z2;
        c11zy.LJFF = z;
        c11zy.LJ = 0L;
        return c11zy;
    }

    public static AppLinkEventConfig LIZIZ(C11XA c11xa, JSONObject jSONObject) {
        String strLIZIZ;
        String str;
        JSONObject jSONObject2 = C11XO.LIZ;
        if (c11xa != null) {
            JSONObject jSONObject3 = c11xa.LIZ.LJIIIZ;
            if (jSONObject3 != null) {
                strLIZIZ = C11UP.LIZIZ(c11xa.LIZIZ.LIZ, jSONObject3.optString("tag"), "embeded_ad");
            } else {
                strLIZIZ = C11UP.LIZIZ(c11xa.LIZIZ.LIZ, "embeded_ad");
            }
            C12VQ c12vq = new C12VQ();
            c12vq.LIZ.LIZLLL = strLIZIZ;
            C11XF c11xf = c11xa.LIZIZ;
            if (!c11xf.LJIIJ && TextUtils.isEmpty(c11xf.LJIIJJI)) {
                str = null;
            } else {
                str = c11xa.LIZIZ.LJIIJJI;
            }
            AppLinkEventConfig appLinkEventConfig = c12vq.LIZ;
            appLinkEventConfig.LJ = str;
            appLinkEventConfig.LJII = jSONObject;
            C11XF c11xf2 = c11xa.LIZIZ;
            appLinkEventConfig.LJI = c11xf2.LJIIJ;
            appLinkEventConfig.LJIIJ = c11xf2.LJIIL;
            return c12vq.LIZ();
        }
        C12VQ c12vq2 = new C12VQ();
        AppLinkEventConfig appLinkEventConfig2 = c12vq2.LIZ;
        appLinkEventConfig2.LIZLLL = "embeded_ad";
        appLinkEventConfig2.LJII = jSONObject;
        return c12vq2.LIZ();
    }

    public static C12VK LIZJ(C11XA c11xa, String packageName) {
        boolean z;
        if (c11xa != null) {
            BizLineType bizLineType = c11xa.LIZ.LJJJJLL;
            C12VO c12vo = new C12VO();
            C11UI c11ui = c11xa.LIZ;
            c12vo.LIZ.LIZIZ = c11ui.LIZ;
            String str = c11ui.LJ;
            if (str == null) {
                str = "";
            }
            c12vo.LJFF(str);
            if (c11xa.LIZIZ.LJIIIIZZ != 0) {
                z = true;
            } else {
                z = false;
            }
            c12vo.LIZ.LJIIIIZZ = z;
            c12vo.LJI(c11xa.LIZ.LJFF);
            Intrinsics.checkNotNullParameter(packageName, "packageName");
            c12vo.LIZ.LJI = packageName;
            c12vo.LIZJ(2);
            if (bizLineType == null) {
                bizLineType = BizLineType.DEFAULT;
            }
            c12vo.LIZIZ(bizLineType);
            c12vo.LIZLLL(c11xa.LIZJ.LJIJ);
            c12vo.LJ(c11xa.LIZJ.LJIJI);
            return c12vo.LIZ();
        }
        C12VO c12vo2 = new C12VO();
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        c12vo2.LIZ.LJI = packageName;
        c12vo2.LIZJ(2);
        return c12vo2.LIZ();
    }
}
