package Y;

import X.C1359160lMd;
import X.C1367150lZW;
import X.C1367350lZq;
import X.C1374850llw;
import X.C1375450lmu;
import X.C1375460lmv;
import X.C1377120lpb;
import X.C1381760lx5;
import com.bytedance.jedi.arch.Tuple3;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.face2face.event.Face2FaceAdvertisementActivityInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryResponse;
import kotlin.jvm.functions.Function1;

/* loaded from: classes24.dex */
public class AObjectS197S0200000_29 implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            default:
                return null;
        }
    }

    public static final Object invoke$0(AObjectS197S0200000_29 aObjectS197S0200000_29, Object obj) {
        C1377120lpb c1377120lpb = (C1377120lpb) aObjectS197S0200000_29.l0;
        Face2FaceAdvertisementActivityInfo face2FaceAdvertisementActivityInfo = (Face2FaceAdvertisementActivityInfo) aObjectS197S0200000_29.l1;
        c1377120lpb.getClass();
        if (face2FaceAdvertisementActivityInfo.LJJLIIJ() != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "face_to_face");
            eventMapBuilderNewBuilder.appendParam("activity_name", face2FaceAdvertisementActivityInfo.LJJLIIJ());
            eventMapBuilderNewBuilder.appendParam("event_type", "click_Introduction");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("click_activity_info", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.face2face.Face2FaceAddFriendFragment", "com.ss.android.ugc.aweme.face2face.Face2FaceAddFriendFragment", "lambda$initBannerJumpViewEvent$5", "(Lcom/ss/android/ugc/aweme/face2face/event/Face2FaceAdvertisementActivityInfo;Landroid/view/View;)Lkotlin/Unit;", "0");
        }
        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder2.appendParam("enter_from", "face_to_face");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("douyidou_activity_banner_click", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.face2face.Face2FaceAddFriendFragment", "com.ss.android.ugc.aweme.face2face.Face2FaceAddFriendFragment", "mobDouyidouActivityBannerClick", "()V", "0");
        if (face2FaceAdvertisementActivityInfo.LJJLJ() != null) {
            C1381760lx5.LIZJ(c1377120lpb.getActivity(), face2FaceAdvertisementActivityInfo.LJJLJ().LJ());
            return null;
        }
        return null;
    }

    public static final Object invoke$2(AObjectS197S0200000_29 aObjectS197S0200000_29, Object obj) {
        String str;
        C1367350lZq c1367350lZq = (C1367350lZq) aObjectS197S0200000_29.l0;
        C1374850llw c1374850llw = (C1374850llw) aObjectS197S0200000_29.l1;
        EventMapBuilder eventMapBuilder = (EventMapBuilder) obj;
        c1367350lZq.getClass();
        eventMapBuilder.appendParam("scene_id", 1002);
        eventMapBuilder.appendParam("creation_id", c1367350lZq.LIZIZ.f.getEditContextModel().getCreationId());
        eventMapBuilder.appendParam("shoot_way", c1367350lZq.LIZIZ.f.getEditReportModel().getShootWay());
        eventMapBuilder.appendParam("draft_id", c1367350lZq.LIZIZ.f.getEditReportModel().getDraftId());
        C1375460lmv c1375460lmv = c1367350lZq.LIZIZ;
        eventMapBuilder.appendParam("tab_name", c1375460lmv.a.getString(c1375460lmv.k.LJFF(c1374850llw.LIZLLL)));
        if (c1367350lZq.LIZIZ.i) {
            str = "edit_post_page";
        } else {
            str = "video_edit_page";
        }
        eventMapBuilder.appendParam("enter_from", str);
        return null;
    }

    public static final Object invoke$3(AObjectS197S0200000_29 aObjectS197S0200000_29, Object obj) {
        ACListenerS17S0201000_29 aCListenerS17S0201000_29 = (ACListenerS17S0201000_29) aObjectS197S0200000_29.l0;
        EffectCategoryResponse effectCategoryResponse = (EffectCategoryResponse) aObjectS197S0200000_29.l1;
        EventMapBuilder eventMapBuilder = (EventMapBuilder) obj;
        eventMapBuilder.appendParam("creation_id", ((C1367150lZW) aCListenerS17S0201000_29.l1).i.getCreationId());
        eventMapBuilder.appendParam("shoot_way", ((C1367150lZW) aCListenerS17S0201000_29.l1).j.getShootWay());
        eventMapBuilder.appendParam("tab_name", effectCategoryResponse.getName());
        eventMapBuilder.appendParam("content_source", ((C1367150lZW) aCListenerS17S0201000_29.l1).j.getContentSource());
        eventMapBuilder.appendParam("content_type", ((C1367150lZW) aCListenerS17S0201000_29.l1).j.getContentType());
        eventMapBuilder.appendParam("enter_from", "video_shoot_page");
        eventMapBuilder.appendParam("scene_id", "1002");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object invoke$1(AObjectS197S0200000_29 aObjectS197S0200000_29, Object obj) {
        String str;
        String str2;
        C1359160lMd c1359160lMd = (C1359160lMd) aObjectS197S0200000_29.l0;
        Tuple3 tuple3 = (Tuple3) aObjectS197S0200000_29.l1;
        EventMapBuilder eventMapBuilder = (EventMapBuilder) obj;
        VideoPublishEditModel videoPublishEditModel = C1375450lmu.LIZJ(c1359160lMd.getActivity()).g;
        String effectId = ((Effect) tuple3.LIZ).getEffectId();
        if (videoPublishEditModel.infoStickerCategoryParams.getInfoStickerCategoryMap().containsKey(effectId)) {
            str = videoPublishEditModel.infoStickerCategoryParams.getInfoStickerCategoryMap().get(effectId);
        } else {
            str = "";
        }
        eventMapBuilder.appendParam("scene_id", 1002);
        eventMapBuilder.appendParam("tab_name", (String) null);
        eventMapBuilder.appendParam("prop_id", effectId);
        eventMapBuilder.appendParam("prop_index", ((Effect) tuple3.LIZ).getGradeKey());
        eventMapBuilder.appendParam("enter_method", "click_main_panel");
        eventMapBuilder.appendParam("creation_id", videoPublishEditModel.getEditContextModel().getCreationId());
        eventMapBuilder.appendParam("shoot_way", videoPublishEditModel.getEditReportModel().getShootWay());
        eventMapBuilder.appendParam("draft_id", videoPublishEditModel.getEditReportModel().getDraftId());
        if (c1359160lMd.c) {
            str2 = "edit_post_page";
        } else {
            str2 = "video_edit_page";
        }
        eventMapBuilder.appendParam("enter_from", str2);
        eventMapBuilder.appendParam("category_name", "emoji");
        eventMapBuilder.appendParam("tab_id", str);
        eventMapBuilder.appendParam("is_giphy", 0);
        return null;
    }

    public AObjectS197S0200000_29(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
