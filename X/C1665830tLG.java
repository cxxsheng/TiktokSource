package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.ugc.aweme.CommerceLabelStruct;
import com.ss.ugc.aweme.TagBean;
import com.ss.ugc.aweme.TagInteractionStickerStruct;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tLG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1665830tLG {
    public static final Map<String, String> LIZ(Aweme aweme) {
        CommerceLabelStruct commerceLabelStruct;
        String str;
        Object objCreateFailure;
        Object obj = null;
        if (aweme == null || (commerceLabelStruct = aweme.commerceBelowLabel) == null || (str = commerceLabelStruct.extra) == null) {
            return null;
        }
        try {
            objCreateFailure = (Map) GsonUtil.fromJson(str, new TypeToken<Map<String, ? extends String>>() { // from class: X.088T
            }.getType());
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.q.pre.ph.TagMobHelperKt", "gexma", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (Map) obj;
    }

    public static final void LIZIZ(Aweme aweme, TagBean bean) {
        CommerceLabelStruct commerceLabelStruct;
        Intrinsics.checkNotNullParameter(bean, "bean");
        TagInteractionStickerStruct tagInteractStruct = bean.getTagInteractStruct();
        Integer numValueOf = null;
        if (tagInteractStruct != null) {
            numValueOf = Integer.valueOf(tagInteractStruct.type);
        }
        String type = C1666520tMN.LIZIZ(numValueOf);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("tag_type", type);
        eventMapBuilderNewBuilder.appendParam("enter_from", bean.getEnterFrom());
        eventMapBuilderNewBuilder.appendParam("group_id", bean.getGroupId());
        eventMapBuilderNewBuilder.appendParam("pic_cnt", bean.getPicCnt());
        eventMapBuilderNewBuilder.appendParam("pic_location", bean.getPageIndex() + 1);
        eventMapBuilderNewBuilder.appendParam("relation_tag", bean.getRelationTag());
        eventMapBuilderNewBuilder.appendParam("author_id", bean.getAuthorId());
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        C1666520tMN.LIZ(eventMapBuilderNewBuilder, type, bean);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("multi_photo_tag_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.quick.presenter.photos.TagMobHelperKt", "com.ss.android.ugc.aweme.feed.quick.presenter.photos.TagMobHelperKt", "mobMultiPhotoTagShow", "(Lcom/ss/ugc/aweme/TagBean;Lcom/ss/android/ugc/aweme/feed/model/Aweme;)V", ProfileManager.VERSION);
        Intrinsics.checkNotNullParameter(type, "type");
        if (Intrinsics.areEqual(type, "goods") && aweme != null && (commerceLabelStruct = aweme.commerceBelowLabel) != null && commerceLabelStruct.extra != null) {
            eventMapBuilderNewBuilder.appendParam("EVENT_ORIGIN_FEATURE", "TEMAI");
            eventMapBuilderNewBuilder.appendParam("store_type", "shop");
            eventMapBuilderNewBuilder.appendParam(LIZ(aweme));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("moments_tag_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.quick.presenter.photos.TagMobHelperKt", "com.ss.android.ugc.aweme.feed.quick.presenter.photos.TagMobHelperKt", "mobMomentTagShow", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Lcom/ss/android/ugc/aweme/app/event/EventMapBuilder;)V", ProfileManager.VERSION);
        }
    }
}
