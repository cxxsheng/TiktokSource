package X;

import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.alligator.tools.now.camera.shoot.NowSourceType;
import com.ss.android.ugc.aweme.filter.FilterBean;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0w6b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1772060w6b {
    public static final C1772060w6b LIZ = new C1772060w6b();

    public static String LIZIZ(int i) {
        if (i != C1772470w7G.LIZ) {
            if (i == C1772470w7G.LIZIZ) {
                return "public";
            }
            if (i == C1772470w7G.LIZJ) {
                return "friends";
            }
            if (i == C1772470w7G.LJFF) {
                return "mate";
            }
            if (i == C1772470w7G.LJ) {
                return "close_friends";
            }
            if (i == C1772470w7G.LIZLLL) {
                return "include";
            }
            return "null";
        }
        return "null";
    }

    public static void LIZ(C942780aX3 c942780aX3, C1772090w6e c1772090w6e) {
        c942780aX3.LIZLLL("creation_id", c1772090w6e.LIZ);
        c942780aX3.LIZLLL("enter_from", "video_post_page");
        c942780aX3.LIZLLL("shoot_way", "close_friends_moment");
        c942780aX3.LIZLLL("content_type", C1772100w6f.LIZIZ(c1772090w6e));
        c942780aX3.LIZLLL("content_source", C1772100w6f.LIZ(c1772090w6e));
    }

    public static void LIZJ(String tabName, C1772090w6e shootResult) {
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        Intrinsics.checkNotNullParameter(shootResult, "shootResult");
        C942780aX3 c942780aX3 = new C942780aX3();
        LIZ(c942780aX3, shootResult);
        c942780aX3.LJ("to_status", tabName, InterfaceC940690aTg.LIZ);
        C1771900w6L.LIZ("change_text_mode", c942780aX3.LIZ);
    }

    public static void LJFF(String toStatus, String page) {
        Intrinsics.checkNotNullParameter(toStatus, "toStatus");
        Intrinsics.checkNotNullParameter(page, "page");
        C942780aX3 c942780aX3 = new C942780aX3();
        C940680aTf c940680aTf = InterfaceC940690aTg.LIZ;
        c942780aX3.LJ("to_status", toStatus, c940680aTf);
        c942780aX3.LJ("enter_from", "close_friends_moment", c940680aTf);
        c942780aX3.LIZ(0, "is_direct_shoot");
        c942780aX3.LJ("content_source", page, c940680aTf);
        C1771900w6L.LIZ("switch_frame", c942780aX3.LIZ);
    }

    public static void LIZLLL(FragmentActivity fragmentActivity, C1772090w6e shootResult, String downloadMethod) {
        String stringExtra;
        Intent intent;
        Intrinsics.checkNotNullParameter(shootResult, "shootResult");
        Intrinsics.checkNotNullParameter(downloadMethod, "downloadMethod");
        C942780aX3 c942780aX3 = new C942780aX3();
        String strLIZJ = C1772100w6f.LIZJ(shootResult);
        C940680aTf c940680aTf = InterfaceC940690aTg.LIZ;
        c942780aX3.LJ("moment_type", strLIZJ, c940680aTf);
        c942780aX3.LJ("pic_frame", "full", c940680aTf);
        c942780aX3.LJ("text_added", String.valueOf(shootResult.LJIIL ? 1 : 0), c940680aTf);
        c942780aX3.LJ("content_source", C1772100w6f.LIZ(shootResult), c940680aTf);
        c942780aX3.LJ("content_type", C1772100w6f.LIZIZ(shootResult), c940680aTf);
        c942780aX3.LJ("is_direct_shoot", "0", c940680aTf);
        c942780aX3.LJ("download_method", downloadMethod, c940680aTf);
        c942780aX3.LJ("aweme_type", "122", c940680aTf);
        c942780aX3.LIZ(C1772360w75.LIZ.getBoolean("save_local_with_frame", false) ? 1 : 0, "is_moment_frame");
        c942780aX3.LIZ(Intrinsics.areEqual(downloadMethod, "download_with_publish") ? 1 : 0, "is_moment_auto_save");
        if (fragmentActivity == null || (intent = fragmentActivity.getIntent()) == null || (stringExtra = intent.getStringExtra("shoot_way")) == null) {
            stringExtra = "close_friends_moment";
        }
        c942780aX3.LIZLLL("shoot_way", stringExtra);
        Intrinsics.checkNotNull(c942780aX3);
        C1771760w67.LIZ(c942780aX3, fragmentActivity, null, shootResult.LIZJ);
        c942780aX3.LIZLLL("enter_from", "video_post_page");
        c942780aX3.LIZ(0, "is_direct_shoot");
        InterfaceC1772210w6q relationService = C1795780wir.LIZ().getRelationService();
        Map<String, String> map = c942780aX3.LIZ;
        Intrinsics.checkNotNullExpressionValue(map, "builder(...)");
        C1771900w6L.LIZ("download", relationService.LIZJ(fragmentActivity, map));
    }

    public static void LJ(FragmentActivity fragmentActivity, C1772090w6e c1772090w6e, int i, String cameraMode) {
        String strLIZJ;
        String strLIZ;
        NowSourceType nowSourceType;
        FilterBean filterBean;
        Intrinsics.checkNotNullParameter(cameraMode, "cameraMode");
        C942780aX3 c942780aX3 = new C942780aX3();
        if (c1772090w6e != null) {
            strLIZJ = C1772100w6f.LIZJ(c1772090w6e);
        } else {
            strLIZJ = null;
        }
        C940680aTf c940680aTf = InterfaceC940690aTg.LIZ;
        c942780aX3.LJ("moment_type", strLIZJ, c940680aTf);
        if (c1772090w6e != null) {
            strLIZ = C1772100w6f.LIZ(c1772090w6e);
        } else {
            strLIZ = null;
        }
        c942780aX3.LJ("content_source", strLIZ, c940680aTf);
        c942780aX3.LJ("privacy_status", LIZIZ(i), C1772080w6d.LIZ);
        c942780aX3.LJ("is_direct_shoot", cameraMode, c940680aTf);
        if (c1772090w6e != null && (filterBean = c1772090w6e.LJIILL) != null) {
            c942780aX3.LIZLLL("filter_list", filterBean.getName());
        }
        String strLJFF = C1795780wir.LIZ().getRelationService().LJFF(fragmentActivity);
        if (strLJFF.length() > 0) {
            c942780aX3.LIZLLL("my_notes_cell_publish", strLJFF);
        }
        c942780aX3.LIZ(0, "is_direct_shoot");
        C1795780wir.LIZ().getMobService().LIZ();
        C1772000w6V c1772000w6V = C1771990w6U.LIZIZ;
        String str = c1772000w6V.LIZ;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        c942780aX3.LIZLLL("moment_enter_method", str);
        C1795780wir.LIZ().getMobService().LIZ();
        String str3 = c1772000w6V.LIZIZ;
        if (str3 != null) {
            str2 = str3;
        }
        c942780aX3.LIZLLL("moment_last_group_id", str2);
        Intrinsics.checkNotNull(c942780aX3);
        if (c1772090w6e != null) {
            nowSourceType = c1772090w6e.LIZJ;
        } else {
            nowSourceType = null;
        }
        C1771760w67.LIZ(c942780aX3, fragmentActivity, null, nowSourceType);
        InterfaceC1772210w6q relationService = C1795780wir.LIZ().getRelationService();
        Map<String, String> map = c942780aX3.LIZ;
        Intrinsics.checkNotNullExpressionValue(map, "builder(...)");
        Map<String, String> mapLIZJ = relationService.LIZJ(fragmentActivity, map);
        C1771900w6L.LIZ("enter_moment_post_page", mapLIZJ);
        C1771900w6L.LIZ("enter_video_post_page", mapLIZJ);
    }
}
