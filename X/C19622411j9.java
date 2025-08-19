package X;

import com.bytedance.android.gamecp.business.hybrid.GameDetailLynxConfigProvider;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sve_core.PureWidget;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.11j9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19622411j9 {
    public static final C19622411j9 LIZ = new C19622411j9();

    public static JSONObject LIZ(PureWidget view) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        Boolean boolValueOf;
        String str6;
        String str7;
        String str8;
        Integer num;
        String str9;
        Integer numValueOf;
        String str10;
        String str11;
        String str12;
        String str13;
        String str14;
        Integer numValueOf2;
        String strLJIJJLI;
        C19681511sg c19681511sgLJ;
        Intrinsics.checkNotNullParameter(view, "view");
        JSONObject jSONObject = new JSONObject();
        try {
            C19619511ig c19619511ig = (C19619511ig) C19622511jA.LIZ(view, C19634211l3.LIZIZ);
            String str15 = null;
            if (c19619511ig != null) {
                str = c19619511ig.LIZ;
            } else {
                str = null;
            }
            jSONObject.put("game_id", str);
            if (c19619511ig != null) {
                str2 = c19619511ig.LJ;
            } else {
                str2 = null;
            }
            jSONObject.put("room_id", str2);
            if (c19619511ig != null) {
                str3 = c19619511ig.LJIIL;
            } else {
                str3 = null;
            }
            jSONObject.put("video_id", str3);
            if (c19619511ig != null) {
                str4 = c19619511ig.LIZIZ;
            } else {
                str4 = null;
            }
            jSONObject.put("enter_from", str4);
            if (c19619511ig != null) {
                str5 = c19619511ig.LJIIJJI;
            } else {
                str5 = null;
            }
            jSONObject.put("promoter_id", str5);
            if (c19619511ig != null) {
                boolValueOf = Boolean.valueOf(c19619511ig.LIZJ());
            } else {
                boolValueOf = null;
            }
            jSONObject.put("is_open_as_full_screen", boolValueOf);
            if (c19619511ig != null) {
                str6 = c19619511ig.LJJI;
            } else {
                str6 = null;
            }
            jSONObject.put("can_half_screen", Intrinsics.areEqual(str6, ProfileManager.VERSION));
            if (c19619511ig != null) {
                str7 = c19619511ig.LJJIFFI;
            } else {
                str7 = null;
            }
            jSONObject.put("use_back_icon", Intrinsics.areEqual(str7, ProfileManager.VERSION));
            if (c19619511ig != null) {
                str8 = c19619511ig.LJIILIIL;
            } else {
                str8 = null;
            }
            jSONObject.put("default_tab_id", str8);
            if (c19619511ig != null) {
                num = c19619511ig.LJJII;
            } else {
                num = null;
            }
            jSONObject.put("biz_mode", num);
            if (c19619511ig != null) {
                str9 = c19619511ig.LJIL;
            } else {
                str9 = null;
            }
            jSONObject.put("biz_id", str9);
            if (c19619511ig != null) {
                numValueOf = Integer.valueOf(c19619511ig.LJIJJLI);
            } else {
                numValueOf = null;
            }
            jSONObject.put("biz_type", numValueOf);
            if (c19619511ig != null) {
                str10 = c19619511ig.LJJIIJ;
            } else {
                str10 = null;
            }
            jSONObject.put("is_rsvp", Intrinsics.areEqual(str10, ProfileManager.VERSION));
            if (c19619511ig != null) {
                str11 = c19619511ig.LJIILJJIL;
            } else {
                str11 = null;
            }
            jSONObject.put("tabs_control_msg", str11);
            if (!((Boolean) GameDetailLynxConfigProvider.LIZLLL.getValue()).booleanValue()) {
                C19626811jr c19626811jr = (C19626811jr) C19622511jA.LIZ(view, C19634111l2.LIZIZ);
                if (c19626811jr != null && (c19681511sgLJ = c19626811jr.LJ()) != null) {
                    strLJIJJLI = c19681511sgLJ.LJIJJLI();
                } else {
                    strLJIJJLI = null;
                }
                jSONObject.put("is_open_as_installed", C19545111Sc.LIZIZ(strLJIJJLI));
            }
            if (c19619511ig != null) {
                str12 = c19619511ig.LJJIIZ;
            } else {
                str12 = null;
            }
            jSONObject.put("promote_instance_id", str12);
            if (c19619511ig != null) {
                str13 = c19619511ig.LJJIIZI;
            } else {
                str13 = null;
            }
            jSONObject.put("report_params", str13);
            if (c19619511ig != null) {
                str14 = c19619511ig.LJJJ;
            } else {
                str14 = null;
            }
            jSONObject.put(MiPushMessage.KEY_EXTRA, str14);
            if (c19619511ig != null) {
                numValueOf2 = Integer.valueOf(c19619511ig.LJIIJ);
            } else {
                numValueOf2 = null;
            }
            jSONObject.put(Scene.SCENE_SERVICE, numValueOf2);
            if (c19619511ig != null) {
                str15 = c19619511ig.LJJIJIIJIL;
            }
            jSONObject.put("preload_lynx_card_ids", str15);
            Result.m1866constructorimpl(jSONObject);
            return jSONObject;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.gam2.uti.gam110", "gdetpagini1d", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return jSONObject;
        }
    }
}
