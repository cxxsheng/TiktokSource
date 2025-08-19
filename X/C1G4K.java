package X;

import X.C1G4J;
import X.C1G4K;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.ugc.aweme.TagInteractionStickerStruct;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS18S1101000_16;
import kotlin.jvm.internal.ALambdaS98S1200000_16;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1G4K, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1G4K {
    public static final String LIZIZ(TagInteractionStickerStruct tagInteractionStickerStruct) {
        Intrinsics.checkNotNullParameter(tagInteractionStickerStruct, "<this>");
        String str = C1G4Q.LIZ.get(tagInteractionStickerStruct.type);
        Intrinsics.checkNotNullExpressionValue(str, "get(...)");
        return str;
    }

    public static final void LJ(CreationData creationData, int i) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        CreativeMonitorExperiment.LJII("click_photo_tag_entrance", new ALambdaS18S1101000_16("shoot_icon", creationData, i, 8));
    }

    public static final void LIZ(CreationData creationData, EventMapBuilder eventMapBuilder) {
        eventMapBuilder.appendParam("shoot_way", creationData.getEditReportModel().getShootWay());
        eventMapBuilder.appendParam("creation_id", creationData.getEditContextModel().getCreationId());
        eventMapBuilder.appendParam("content_type", CreationReviewerExtKt.LJJIL(creationData));
        eventMapBuilder.appendParam("content_source", CreationReviewerExtKt.LJJIJLIJ(creationData));
        int i = 1;
        if (creationData.getEditorData().getPackData().size() <= 1) {
            i = 0;
        }
        eventMapBuilder.appendParam("is_multi_content", i);
        eventMapBuilder.appendParam("pic_cnt", creationData.getEditorData().getPackData().size());
        eventMapBuilder.appendParam("enter_from", "video_edit_page");
    }

    public static final void LJFF(CreationData creationData, Integer num, String tagType) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(tagType, "tagType");
        CreativeMonitorExperiment.LJII("click_create_new_tag", new ALambdaS98S1200000_16(tagType, creationData, num, 36));
    }

    public static final void LJI(CreationData creationData, Integer num, String tagType) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(tagType, "tagType");
        CreativeMonitorExperiment.LJII("enter_tag_search", new ALambdaS98S1200000_16(tagType, creationData, num, 37));
    }

    public static final void LJIIJJI(final String tagType, final String searchKeyword, final long j, final boolean z, final CreationData creationData, final Integer num, final String picUri) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(tagType, "tagType");
        Intrinsics.checkNotNullParameter(searchKeyword, "searchKeyword");
        Intrinsics.checkNotNullParameter(picUri, "picUri");
        CreativeMonitorExperiment.LJII("tag_search_finish", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.tag.InfiniTagMobHelperKt$mobTagSearchFinish$1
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
                C1G4K.LIZ(creationData, creativeMobEvent);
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

    public static final void LIZJ(final String type, final String tagSource, final CreationData creationData, final Integer num, final String str, final String picUri, final String str2, final Integer num2, final String str3) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(tagSource, "tagSource");
        Intrinsics.checkNotNullParameter(picUri, "picUri");
        CreativeMonitorExperiment.LJII("tag_complete", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.tag.InfiniTagMobHelperKt$mobAddTag$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                int iIntValue;
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("tag_type", type);
                creativeMobEvent.appendParam("tag_source", tagSource);
                C1G4K.LIZ(creationData, creativeMobEvent);
                Integer num3 = num;
                if (num3 != null) {
                    iIntValue = num3.intValue();
                } else {
                    iIntValue = 0;
                }
                creativeMobEvent.appendParam("pic_location", iIntValue + 1);
                creativeMobEvent.appendParam("pic_uri", picUri);
                creativeMobEvent.appendParam("author_id", str3);
                C1G4J.LIZ(creativeMobEvent, type, str, num2, str2);
                return Unit.INSTANCE;
            }
        });
    }

    public static final void LJIIIZ(final String type, final CreationData creationData, final Integer num, final String str, final String picUri, final Integer num2, final String str2, final Integer num3, final String str3) {
        final String str4 = "suppose_rec";
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(picUri, "picUri");
        CreativeMonitorExperiment.LJII("tag_rec_content_show", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.tag.InfiniTagMobHelperKt$mobTagRecContentShow$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                int iIntValue;
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("tag_type", type);
                creativeMobEvent.appendParam("rec_type", str4);
                C1G4K.LIZ(creationData, creativeMobEvent);
                Integer num4 = num;
                if (num4 != null) {
                    iIntValue = num4.intValue();
                } else {
                    iIntValue = 0;
                }
                creativeMobEvent.appendParam("pic_location", iIntValue + 1);
                creativeMobEvent.appendParam("pic_uri", picUri);
                creativeMobEvent.appendParam("author_id", str3);
                creativeMobEvent.appendParam("rank", num3);
                C1G4J.LIZ(creativeMobEvent, type, str, num2, str2);
                return Unit.INSTANCE;
            }
        });
    }

    public static final void LJII(final String type, final CreationData creationData, final Integer num, final String str, final String picUri, final Integer num2, final String str2, final String str3, final Integer num3, final String str4) {
        final String str5 = "suppose_rec";
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(picUri, "picUri");
        CreativeMonitorExperiment.LJII("tag_rec_content_click", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.tag.InfiniTagMobHelperKt$mobTagRecContentClick$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                int iIntValue;
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("tag_type", type);
                creativeMobEvent.appendParam("rec_type", str5);
                C1G4K.LIZ(creationData, creativeMobEvent);
                Integer num4 = num;
                if (num4 != null) {
                    iIntValue = num4.intValue();
                } else {
                    iIntValue = 0;
                }
                creativeMobEvent.appendParam("pic_location", iIntValue + 1);
                creativeMobEvent.appendParam("pic_uri", picUri);
                creativeMobEvent.appendParam("author_id", str3);
                creativeMobEvent.appendParam("rank", num3);
                creativeMobEvent.appendParam("position", str4);
                C1G4J.LIZ(creativeMobEvent, type, str, num2, str2);
                return Unit.INSTANCE;
            }
        });
    }

    public static final void LJIILJJIL(final String type, final String searchKeyword, final CreationData creationData, final Integer num, final String str, final Integer num2, final String picUri, final String str2, final int i, final String str3) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(searchKeyword, "searchKeyword");
        Intrinsics.checkNotNullParameter(picUri, "picUri");
        CreativeMonitorExperiment.LJII("tag_search_word_show", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.tag.InfiniTagMobHelperKt$mobTagSearchWordShow$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                int iIntValue;
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("tag_type", type);
                creativeMobEvent.appendParam("search_keyword", searchKeyword);
                C1G4K.LIZ(creationData, creativeMobEvent);
                Integer num3 = num;
                if (num3 != null) {
                    iIntValue = num3.intValue();
                } else {
                    iIntValue = 0;
                }
                creativeMobEvent.appendParam("pic_location", iIntValue + 1);
                creativeMobEvent.appendParam("pic_uri", picUri);
                creativeMobEvent.appendParam("rank", num2);
                creativeMobEvent.appendParam("author_id", str3);
                C1G4J.LIZ(creativeMobEvent, type, str, Integer.valueOf(i), str2);
                return Unit.INSTANCE;
            }
        });
    }

    public static final void LJIIL(final String type, final String searchKeyword, final Integer num, final CreationData creationData, final String str, final Integer num2, final String picUri, final String str2, final String str3, final int i, final String str4) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(searchKeyword, "searchKeyword");
        Intrinsics.checkNotNullParameter(picUri, "picUri");
        CreativeMonitorExperiment.LJII("tag_search_word_click", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.tag.InfiniTagMobHelperKt$mobTagSearchWordClick$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                int iIntValue;
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("tag_type", type);
                creativeMobEvent.appendParam("search_keyword", searchKeyword);
                Integer num3 = num;
                if (num3 != null) {
                    iIntValue = num3.intValue();
                } else {
                    iIntValue = 0;
                }
                creativeMobEvent.appendParam("pic_location", iIntValue + 1);
                C1G4K.LIZ(creationData, creativeMobEvent);
                creativeMobEvent.appendParam("pic_uri", picUri);
                creativeMobEvent.appendParam("rank", num2);
                creativeMobEvent.appendParam("author_id", str3);
                creativeMobEvent.appendParam("position", str4);
                C1G4J.LIZ(creativeMobEvent, type, str, Integer.valueOf(i), str2);
                return Unit.INSTANCE;
            }
        });
    }
}
