package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageAdvanceEditEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.GeneralPostMobData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniAdvanceEditEffectData;
import com.ss.android.ugc.aweme.sticker.StickerInfo;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Triple;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0T4C, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0T4C {
    public static final void LJI(String str, EventMapBuilder eventMapBuilder) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        eventMapBuilder.appendParam("prop_rec_id", "0");
        if (str == null) {
            str = "0";
        }
        eventMapBuilder.appendParam("prop_req_id", str);
    }

    public static final void LIZIZ(EventMapBuilder eventMapBuilder, EditPageAdvanceEditEffectMobModel model) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        Intrinsics.checkNotNullParameter(model, "model");
        eventMapBuilder.appendParam("effect_id", model.getEffectId());
        eventMapBuilder.appendParam("effect_name", model.getEffectName());
        eventMapBuilder.appendParam("tab_name", model.getTabName());
        eventMapBuilder.appendParam("category_name", model.getCategoryName());
        eventMapBuilder.appendParam("tab_position", model.getTabIndex());
    }

    public static final void LIZJ(EventMapBuilder eventMapBuilder, InterfaceC744940T3x dataProvider) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        Intrinsics.checkNotNullParameter(dataProvider, "dataProvider");
        GeneralPostMobData generalPostMobDataNl = dataProvider.Nl();
        if (generalPostMobDataNl == null) {
            return;
        }
        eventMapBuilder.appendParam("is_general_post", 1);
        eventMapBuilder.appendParam("story_category", generalPostMobDataNl.getStoryCategory());
        eventMapBuilder.appendParam(MiPushMessage.KEY_TITLE, generalPostMobDataNl.getThemeTitle());
        eventMapBuilder.appendParam("memories_enter_method", "click_flashback_entrance");
        eventMapBuilder.appendParam("has_aweme_content", 1);
        Triple<Integer, Integer, Integer> tripleLJJIIJZLJL = dataProvider.LJJIIJZLJL();
        tripleLJJIIJZLJL.getFirst().intValue();
        tripleLJJIIJZLJL.getSecond().intValue();
        tripleLJJIIJZLJL.getThird().intValue();
        eventMapBuilder.appendParam("aweme_content_cnt", tripleLJJIIJZLJL);
        eventMapBuilder.appendParam("local_content_cnt", 0);
        eventMapBuilder.appendParam("entrance_theme", generalPostMobDataNl.getStoryCategory());
        eventMapBuilder.appendParam("entrance_title", generalPostMobDataNl.getThemeTitle());
    }

    public static final void LIZLLL(EventMapBuilder eventMapBuilder, InterfaceC744940T3x dataProvider) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        Intrinsics.checkNotNullParameter(dataProvider, "dataProvider");
        String strCn = dataProvider.Cn();
        if (strCn != null && !StringsKt__StringsKt.isBlank(strCn)) {
            eventMapBuilder.appendParam("prop_source", strCn);
        }
        String strLl = dataProvider.Ll();
        if (strLl != null && !StringsKt__StringsKt.isBlank(strLl) && !dataProvider.isFromNotesWithoutSkip()) {
            eventMapBuilder.appendParam("prop_selected_from", strLl);
        }
        String strVo = dataProvider.Vo();
        if (strVo != null && !StringsKt__StringsKt.isBlank(strVo)) {
            eventMapBuilder.appendParam("prop_impr_position", strVo);
        }
        eventMapBuilder.appendParam("effect_provider", dataProvider.mf());
    }

    public static final void LJFF(VideoPublishEditModel model, EventMapBuilder eventMapBuilder) {
        String propReqId;
        Effect effect;
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        Intrinsics.checkNotNullParameter(model, "model");
        StickerInfo stickerInfo = model.getStickerInfo();
        String recId = null;
        if (stickerInfo == null || (propReqId = stickerInfo.getRecId()) == null) {
            EditReportModel editReportModel = model.getEditReportModel();
            if (editReportModel != null) {
                propReqId = editReportModel.getPropReqId();
            } else {
                propReqId = null;
            }
        }
        SlideGenericTemplateModel slideGenericTemplateModel = model.getSlideGenericTemplateModel();
        if (slideGenericTemplateModel != null && slideGenericTemplateModel.getUseGenericTemplate()) {
            SlideGenericTemplateModel slideGenericTemplateModel2 = model.getSlideGenericTemplateModel();
            if (slideGenericTemplateModel2 != null) {
                recId = slideGenericTemplateModel2.getRequestId();
            }
        } else {
            EditPageSlideEffectMobModel editPageSlideEffectMobModel = model.getEditPageSlideEffectMobModel();
            if (editPageSlideEffectMobModel != null && (effect = editPageSlideEffectMobModel.getEffect()) != null) {
                recId = effect.getRecId();
            }
        }
        if (propReqId != null && propReqId.length() != 0) {
            if (recId != null && recId.length() != 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(propReqId);
                sb.append(',');
                sb.append(recId);
                LJI(StringBuilderCache.release(sb), eventMapBuilder);
                return;
            }
            LJI(propReqId, eventMapBuilder);
            return;
        }
        LJI(recId, eventMapBuilder);
    }

    public static final void LIZ(EventMapBuilder eventMapBuilder, InterfaceC744940T3x dataProvider) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        Intrinsics.checkNotNullParameter(dataProvider, "dataProvider");
        Object objLIZ = C23659098s.LIZ(Boolean.valueOf(Intrinsics.areEqual(dataProvider.Vq().isAdvancedEditEffect(), Boolean.TRUE)), ProfileManager.VERSION);
        if (objLIZ == null) {
            objLIZ = "0";
        }
        eventMapBuilder.appendParam("is_advanced_edit_effect", (String) objLIZ);
        List<InfiniAdvanceEditEffectData> listPq = dataProvider.pq();
        if (listPq != null && (!listPq.isEmpty())) {
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = listPq.iterator();
            while (it.hasNext()) {
                CollectionsKt__MutableCollectionsKt.addAll(arrayList, ((InfiniAdvanceEditEffectData) it.next()).getAdvanceEditEffectList());
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((EditPageAdvanceEditEffectMobModel) it2.next()).getEffectName());
            }
            eventMapBuilder.appendParam("advanced_effect_list", CollectionsKt___CollectionsKt.joinToString$default(arrayList2, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                arrayList3.add(((EditPageAdvanceEditEffectMobModel) it3.next()).getEffectId());
            }
            eventMapBuilder.appendParam("advanced_effect_id_list", CollectionsKt___CollectionsKt.joinToString$default(arrayList3, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x007b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LJ(com.ss.android.ugc.aweme.app.event.EventMapBuilder r4, X.InterfaceC744940T3x r5) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "provider"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            com.ss.android.ugc.aweme.sticker.StickerInfo r0 = r5.zi()
            if (r0 == 0) goto L16
            java.lang.String r3 = r0.getRecId()
            if (r3 != 0) goto L1e
        L16:
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel r0 = r5.getEditReportModel()
            java.lang.String r3 = r0.getPropReqId()
        L1e:
            java.lang.String r0 = r5.Mp()
            r1 = 1
            if (r0 == 0) goto L2b
            int r0 = r0.length()
            if (r0 != 0) goto L2d
        L2b:
            java.lang.String r3 = ""
        L2d:
            com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel r0 = r5.cj()
            if (r0 == 0) goto L6a
            boolean r0 = r0.getUseGenericTemplate()
            if (r0 != r1) goto L6a
            com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel r0 = r5.cj()
            if (r0 == 0) goto L7b
            java.lang.String r2 = r0.getRequestId()
        L43:
            if (r3 == 0) goto L81
            int r0 = r3.length()
            if (r0 == 0) goto L81
            if (r2 == 0) goto L7d
            int r0 = r2.length()
            if (r0 == 0) goto L7d
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r3)
            r0 = 44
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            LJI(r0, r4)
            return
        L6a:
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel r0 = r5.rl()
            if (r0 == 0) goto L7b
            com.ss.android.ugc.effectmanager.effect.model.Effect r0 = r0.getEffect()
            if (r0 == 0) goto L7b
            java.lang.String r2 = r0.getRecId()
            goto L43
        L7b:
            r2 = 0
            goto L43
        L7d:
            LJI(r3, r4)
            return
        L81:
            LJI(r2, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0T4C.LJ(com.ss.android.ugc.aweme.app.event.EventMapBuilder, X.0T3x):void");
    }
}
