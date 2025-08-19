package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.vesdk.VEDuetLayout;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0RSt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C700440RSt {
    public static final boolean LJ(Effect effect) {
        if (effect != null) {
            return Intrinsics.areEqual(LIZLLL(effect), "horizontal");
        }
        return false;
    }

    public static final boolean LJFF(Effect effect) {
        if (effect != null) {
            return Intrinsics.areEqual(LIZLLL(effect), "vertical");
        }
        return false;
    }

    public static final String LIZLLL(Effect effect) {
        String strLIZJ;
        Intrinsics.checkNotNullParameter(effect, "<this>");
        C0CXF c0cxfLIZJ = LIZJ(effect);
        if (c0cxfLIZJ == null || (strLIZJ = c0cxfLIZJ.LIZJ()) == null) {
            return "";
        }
        return strLIZJ;
    }

    public static final int LIZ(Effect effect) {
        C0CXF c0cxfLIZJ;
        Integer numValueOf;
        if (effect != null && (c0cxfLIZJ = LIZJ(effect)) != null && (numValueOf = Integer.valueOf(c0cxfLIZJ.LIZ())) != null) {
            int i = 1;
            if (numValueOf.intValue() != 1) {
                i = 2;
                if (numValueOf.intValue() != 2) {
                    return 0;
                }
            }
            return i;
        }
        return 0;
    }

    public static final C0CXF LIZJ(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "<this>");
        try {
            return (C0CXF) new Gson().fromJson(JSONObjectProtectorUtils.getString(new JSONObject(effect.getExtra()), "duet_layout_mode"), C0CXF.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.due.due12", "gduelaymod1", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final VEDuetLayout LIZIZ(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "<this>");
        String strLIZLLL = LIZLLL(effect);
        switch (strLIZLLL.hashCode()) {
            case -1984141450:
                if (strLIZLLL.equals("vertical")) {
                    return VEDuetLayout.VEDuetLayoutVertical;
                }
                break;
            case 346401221:
                if (strLIZLLL.equals("picture_in_picture")) {
                    return VEDuetLayout.VEDuetLayoutPictureInPicture;
                }
                break;
            case 1387629604:
                if (strLIZLLL.equals("horizontal")) {
                    return VEDuetLayout.VEDuetLayoutHorizontal;
                }
                break;
            case 1415681320:
                if (strLIZLLL.equals("green_screen")) {
                    return VEDuetLayout.VEDuetLayoutGreenScreen;
                }
                break;
        }
        return VEDuetLayout.VEDuetLayoutUnknown;
    }
}
