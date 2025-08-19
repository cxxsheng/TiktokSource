package Y;

import X.C1366840lZ1;
import X.C1366920lZ9;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.sticker.StickerWrapper;
import kotlin.jvm.functions.Function1;

/* loaded from: classes24.dex */
public class AObjectS32S1300000_29 implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static final Object invoke$0(AObjectS32S1300000_29 aObjectS32S1300000_29, Object obj) {
        String str;
        String str2;
        C1366840lZ1 c1366840lZ1 = (C1366840lZ1) aObjectS32S1300000_29.l1;
        VideoPublishEditModel videoPublishEditModel = (VideoPublishEditModel) aObjectS32S1300000_29.l2;
        String str3 = aObjectS32S1300000_29.s0;
        StickerWrapper stickerWrapper = (StickerWrapper) aObjectS32S1300000_29.l3;
        EventMapBuilder eventMapBuilder = (EventMapBuilder) obj;
        c1366840lZ1.getClass();
        if (videoPublishEditModel.infoStickerCategoryParams.getInfoStickerCategoryMap().containsKey(str3)) {
            str = videoPublishEditModel.infoStickerCategoryParams.getInfoStickerCategoryMap().get(str3);
        } else {
            str = "";
        }
        eventMapBuilder.appendParam("scene_id", 1002);
        eventMapBuilder.appendParam("prop_id", str3);
        eventMapBuilder.appendParam("prop_index", stickerWrapper.a.getGradeKey());
        eventMapBuilder.appendParam("enter_method", "click_main_panel");
        eventMapBuilder.appendParam("creation_id", videoPublishEditModel.getEditContextModel().getCreationId());
        eventMapBuilder.appendParam("shoot_way", videoPublishEditModel.getEditReportModel().getShootWay());
        eventMapBuilder.appendParam("draft_id", videoPublishEditModel.getEditReportModel().getDraftId());
        if (c1366840lZ1.j) {
            str2 = "edit_post_page";
        } else {
            str2 = "video_edit_page";
        }
        eventMapBuilder.appendParam("enter_from", str2);
        eventMapBuilder.appendParam("category_name", c1366840lZ1.o);
        eventMapBuilder.appendParam("tab_id", str);
        eventMapBuilder.appendParam("is_giphy", 0);
        eventMapBuilder.appendParam("from_prop_id", videoPublishEditModel.fromPropEffectId);
        eventMapBuilder.appendParam("music_id", videoPublishEditModel.musicId);
        return null;
    }

    public static final Object invoke$1(AObjectS32S1300000_29 aObjectS32S1300000_29, Object obj) {
        String str;
        String str2;
        C1366920lZ9 c1366920lZ9 = (C1366920lZ9) aObjectS32S1300000_29.l1;
        StickerWrapper stickerWrapper = (StickerWrapper) aObjectS32S1300000_29.l2;
        VideoPublishEditModel videoPublishEditModel = (VideoPublishEditModel) aObjectS32S1300000_29.l3;
        String str3 = aObjectS32S1300000_29.s0;
        EventMapBuilder eventMapBuilder = (EventMapBuilder) obj;
        c1366920lZ9.getClass();
        String effectId = stickerWrapper.a.getEffectId();
        if (videoPublishEditModel.infoStickerCategoryParams.getInfoStickerCategoryMap().containsKey(effectId)) {
            str = videoPublishEditModel.infoStickerCategoryParams.getInfoStickerCategoryMap().get(effectId);
        } else {
            str = "";
        }
        eventMapBuilder.appendParam("scene_id", 1002);
        eventMapBuilder.appendParam("tab_name", str3);
        eventMapBuilder.appendParam("prop_id", effectId);
        eventMapBuilder.appendParam("prop_index", stickerWrapper.a.getGradeKey());
        eventMapBuilder.appendParam("enter_method", "click_main_panel");
        eventMapBuilder.appendParam("creation_id", videoPublishEditModel.getEditContextModel().getCreationId());
        eventMapBuilder.appendParam("shoot_way", videoPublishEditModel.getEditReportModel().getShootWay());
        eventMapBuilder.appendParam("draft_id", videoPublishEditModel.getEditReportModel().getDraftId());
        if (c1366920lZ9.j.c) {
            str2 = "edit_post_page";
        } else {
            str2 = "video_edit_page";
        }
        eventMapBuilder.appendParam("enter_from", str2);
        eventMapBuilder.appendParam("category_name", c1366920lZ9.j.g);
        eventMapBuilder.appendParam("tab_id", str);
        eventMapBuilder.appendParam("is_giphy", 0);
        return null;
    }

    public AObjectS32S1300000_29(Object obj, Object obj2, String str, Object obj3, int i) {
        this.$t = i;
        this.l1 = obj;
        this.l2 = obj2;
        this.s0 = str;
        this.l3 = obj3;
    }
}
