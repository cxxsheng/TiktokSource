package X;

import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import com.ss.ugc.aweme.BrandTagInteractionStickerStruct;
import com.ss.ugc.aweme.CustomTagInteractionStickerStruct;
import com.ss.ugc.aweme.PoiTagInteractionStickerStruct;
import com.ss.ugc.aweme.ProductTagInteractionStickerStruct;
import com.ss.ugc.aweme.ShootPositionTagInteractionStickerStruct;
import com.ss.ugc.aweme.TagInteractionStickerStruct;
import com.ss.ugc.aweme.UserTagInteractionStickerStruct;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS0S4300000_9;
import kotlin.jvm.internal.ALambdaS16S1201000_9;
import kotlin.jvm.internal.ALambdaS16S2200000_9;
import kotlin.jvm.internal.ALambdaS1S4201000_9;
import kotlin.jvm.internal.ALambdaS91S1200000_9;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1G4J, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1G4J {
    public static final String LIZIZ(TagInteractionStickerStruct tagInteractionStickerStruct) {
        Intrinsics.checkNotNullParameter(tagInteractionStickerStruct, "<this>");
        int i = tagInteractionStickerStruct.type;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            if (i != 8) {
                                return GeckoXAdapter.INVALID_BUCKET_ID;
                            }
                            ShootPositionTagInteractionStickerStruct shootPositionTagInteractionStickerStruct = tagInteractionStickerStruct.shootPositionTag;
                            if (shootPositionTagInteractionStickerStruct != null) {
                                return shootPositionTagInteractionStickerStruct.shootPositionId;
                            }
                            return null;
                        }
                        BrandTagInteractionStickerStruct brandTagInteractionStickerStruct = tagInteractionStickerStruct.brandTag;
                        Intrinsics.checkNotNull(brandTagInteractionStickerStruct);
                        return brandTagInteractionStickerStruct.brandId;
                    }
                    ProductTagInteractionStickerStruct productTagInteractionStickerStruct = tagInteractionStickerStruct.productTag;
                    Intrinsics.checkNotNull(productTagInteractionStickerStruct);
                    return productTagInteractionStickerStruct.productId;
                }
                PoiTagInteractionStickerStruct poiTagInteractionStickerStruct = tagInteractionStickerStruct.poiTag;
                Intrinsics.checkNotNull(poiTagInteractionStickerStruct);
                return poiTagInteractionStickerStruct.poiId;
            }
            UserTagInteractionStickerStruct userTagInteractionStickerStruct = tagInteractionStickerStruct.userTag;
            Intrinsics.checkNotNull(userTagInteractionStickerStruct);
            return userTagInteractionStickerStruct.userId;
        }
        CustomTagInteractionStickerStruct customTagInteractionStickerStruct = tagInteractionStickerStruct.customTag;
        Intrinsics.checkNotNull(customTagInteractionStickerStruct);
        return customTagInteractionStickerStruct.name;
    }

    public static final void LJII(VideoPublishEditModel model, Integer num) {
        Intrinsics.checkNotNullParameter(model, "model");
        CreativeMonitorExperiment.LJII("history_tag_show", new ALambdaS91S1200000_9("custom", model, num, 31));
    }

    public static final void LJ(VideoPublishEditModel model, Integer num, String type) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(type, "type");
        CreativeMonitorExperiment.LJII("change_tag_tab", new ALambdaS91S1200000_9(model, num, type, 28));
    }

    public static final void LJFF(VideoPublishEditModel model, Integer num, String tagType) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(tagType, "tagType");
        CreativeMonitorExperiment.LJII("click_create_new_tag", new ALambdaS91S1200000_9(tagType, model, num, 29));
    }

    public static final void LJI(VideoPublishEditModel model, Integer num, String tagType) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(tagType, "tagType");
        CreativeMonitorExperiment.LJII("enter_tag_search", new ALambdaS91S1200000_9(tagType, model, num, 30));
    }

    public static final void LIZLLL(VideoPublishEditModel model, String tagType, String clickType, Integer num) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(tagType, "tagType");
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        CreativeMonitorExperiment.LJII("add_tag_option", new ALambdaS16S2200000_9(tagType, clickType, model, num, 6));
    }

    public static final void LJIIIIZZ(TagInteractionStickerStruct struct, String tagType, VideoPublishEditModel model, int i) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(tagType, "tagType");
        Intrinsics.checkNotNullParameter(struct, "struct");
        CreativeMonitorExperiment.LJII("tag_delete", new ALambdaS16S1201000_9(struct, tagType, model, i, 3));
    }

    public static final void LJIIIZ(VideoPublishEditModel model, String type, String str, Integer num) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(type, "type");
        CreativeMonitorExperiment.LJII("tag_drag", new ALambdaS16S2200000_9(type, str, model, num, 7));
    }

    public static final void LJIIL(TagInteractionStickerStruct struct, String tagType, VideoPublishEditModel model, int i) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(tagType, "tagType");
        Intrinsics.checkNotNullParameter(struct, "struct");
        CreativeMonitorExperiment.LJII("tag_adjust", new ALambdaS16S1201000_9(struct, tagType, model, i, 4));
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    public static final void LIZ(EventMapBuilder builder, String type, String str, Integer num, String str2) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        Intrinsics.checkNotNullParameter(type, "type");
        switch (type.hashCode()) {
            case -1349088399:
                if (type.equals("custom")) {
                    builder.appendParam("custom_id", str);
                    break;
                }
                break;
            case 111178:
                if (type.equals("poi")) {
                    builder.appendParam("poi_id", str);
                    break;
                }
                break;
            case 3599307:
                if (type.equals("user")) {
                    builder.appendParam("relation_tag", num);
                    builder.appendParam("author_id", str);
                    break;
                }
                break;
            case 93997959:
                if (type.equals(Constants.PHONE_BRAND)) {
                    builder.appendParam("brand_id", str);
                    break;
                }
                break;
            case 98539350:
                if (type.equals("goods")) {
                    builder.appendParam("goods_id", str);
                    break;
                }
                break;
            case 608926025:
                if (type.equals("shoot_position")) {
                    builder.appendParam("shoot_position_id", str);
                    builder.appendParam("shoot_position_name", str2);
                    break;
                }
                break;
        }
    }

    public static final void LJIIJ(String type, VideoPublishEditModel model, Integer num, String str, String picUri, Integer num2) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(picUri, "picUri");
        CreativeMonitorExperiment.LJII("tag_rec_content_click", new ALambdaS0S4300000_9(type, "suppose_rec", model, num, picUri, str, num2, 1));
    }

    public static final void LJIIJJI(String type, VideoPublishEditModel model, Integer num, String str, String picUri, Integer num2) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(picUri, "picUri");
        CreativeMonitorExperiment.LJII("tag_rec_content_show", new ALambdaS0S4300000_9(type, "suppose_rec", model, num, picUri, str, num2, 2));
    }

    public static final void LJIILIIL(final String tagType, final String searchKeyword, final long j, final boolean z, final VideoPublishEditModel model, final Integer num, final String picUri) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(tagType, "tagType");
        Intrinsics.checkNotNullParameter(searchKeyword, "searchKeyword");
        Intrinsics.checkNotNullParameter(picUri, "picUri");
        CreativeMonitorExperiment.LJII("tag_search_finish", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.tag.widget.helper.TagMobHelperKt$mobTagSearchFinish$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                int iIntValue;
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("tag_type", tagType);
                creativeMobEvent.appendParam("search_keyword", searchKeyword);
                creativeMobEvent.appendParam("duration", j);
                creativeMobEvent.appendParam("is_success", z ? 1 : 0);
                creativeMobEvent.appendParam("shoot_way", model.getEditReportModel().getShootWay());
                creativeMobEvent.appendParam("creation_id", model.getEditContextModel().getCreationId());
                creativeMobEvent.appendParam("content_type", VideoPublishEditModelExtKt.LJIL(model));
                creativeMobEvent.appendParam("content_source", VideoPublishEditModelExtKt.LJIJJ(model));
                creativeMobEvent.appendParam("is_multi_content", MobUtilsKt.LJJJJLL(model));
                creativeMobEvent.appendParam("pic_cnt", model.getImageAlbumData().getImageAlbumItems().size());
                Integer num2 = num;
                if (num2 != null) {
                    iIntValue = num2.intValue();
                } else {
                    iIntValue = 0;
                }
                creativeMobEvent.appendParam("pic_location", iIntValue + 1);
                creativeMobEvent.appendParam("pic_uri", picUri);
                return Unit.INSTANCE;
            }
        });
    }

    public static final void LIZJ(String type, String tagSource, VideoPublishEditModel model, Integer num, String str, String picUri, Integer num2) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(tagSource, "tagSource");
        Intrinsics.checkNotNullParameter(picUri, "picUri");
        CreativeMonitorExperiment.LJII("tag_complete", new ALambdaS0S4300000_9(type, tagSource, model, num, picUri, str, num2, 0));
    }

    public static final void LJIILJJIL(String type, String searchKeyword, VideoPublishEditModel model, Integer num, String str, String picUri, int i) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(searchKeyword, "searchKeyword");
        Intrinsics.checkNotNullParameter(picUri, "picUri");
        CreativeMonitorExperiment.LJII("tag_search_word_click", new ALambdaS1S4201000_9(type, searchKeyword, model, num, picUri, str, i, 0));
    }

    public static final void LJIILL(String type, String searchKeyword, VideoPublishEditModel model, Integer num, String str, String picUri, int i) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(searchKeyword, "searchKeyword");
        Intrinsics.checkNotNullParameter(picUri, "picUri");
        CreativeMonitorExperiment.LJII("tag_search_word_show", new ALambdaS1S4201000_9(type, searchKeyword, model, num, picUri, str, i, 1));
    }
}
