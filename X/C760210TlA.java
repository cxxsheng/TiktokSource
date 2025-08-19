package X;

import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.editSticker.model.InfoStickerModel;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasExtra;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasVideoData;
import com.ss.android.ugc.aweme.groot.GrootStickerModel;
import com.ss.android.ugc.aweme.property.EnterInfiniSafeSwitch;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.InteractTrackPage;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcTemplateInfoGCC;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AlbumAutoFilmCCGModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditImageTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.GeneralPostThemeCCGModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.GenericTemplateSubType;
import com.ss.android.ugc.aweme.shortvideo.editmodel.MvMobModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideEffectMusicModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideImageTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.TemplateMusicInfo;
import com.ss.android.ugc.aweme.shortvideo.infini.AIImageExpandData;
import com.ss.android.ugc.aweme.shortvideo.infini.DynamicTemplateInfo;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniAdjustData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniAdvanceEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniAdvanceEditorData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniAudioEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniBeautyData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditStateData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEraseData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackBrushData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackCoverModel;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackSecurityData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackStickerData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackSyntheticData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniSmartBeautyData;
import com.ss.android.ugc.aweme.shortvideo.infini.UploadData;
import com.ss.android.ugc.aweme.shortvideo.infini.aicommon.InfiniAiCommonData;
import com.ss.android.ugc.aweme.shortvideo.infini.enhancehdr.InfiniAiEnhanceData;
import com.ss.android.ugc.aweme.sticker.StickerInfo;
import com.ss.android.ugc.aweme.sticker.model.InteractStickerData;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniPacType;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniPackFrameMode;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniPackMode;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceFrom;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode;
import com.ss.android.ugc.aweme.tools.infini.serviceimpl.restore.video.LegacyPackInfoStickerConvertor;
import com.ss.android.ugc.aweme.tools.infini.serviceimpl.restore.video.LegacyProjectPacksConvertor$buildDataFromDraft$1;
import com.ss.android.ugc.aweme.tools.infini.serviceimpl.restore.video.LegacyProjectPacksConvertor$buildDataFromDraft$10;
import com.ss.android.ugc.aweme.tools.infini.serviceimpl.restore.video.LegacyProjectPacksConvertor$buildDataFromDraft$12;
import com.ss.android.ugc.aweme.tools.infini.serviceimpl.restore.video.LegacyProjectPacksConvertor$buildDataFromDraft$14;
import com.ss.android.ugc.aweme.tools.infini.serviceimpl.restore.video.LegacyProjectPacksConvertor$buildDataFromDraft$2;
import com.ss.android.ugc.aweme.tools.infini.serviceimpl.restore.video.LegacyProjectPacksConvertor$buildDataFromDraft$4;
import com.ss.android.ugc.aweme.tools.infini.serviceimpl.restore.video.LegacyProjectPacksConvertor$buildDataFromDraft$6;
import com.ss.android.ugc.aweme.tools.infini.serviceimpl.restore.video.LegacyProjectPacksConvertor$buildDataFromDraft$8;
import com.ss.ugc.aweme.creation.base.GestureSupport;
import com.ss.ugc.aweme.creative.FilterModel;
import com.ss.ugc.aweme.creative.InfiniFilterData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference0Impl;

/* renamed from: X.0TlA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C760210TlA extends AbstractC429590GmA<List<? extends InfiniPackData>> {
    public final Function1<List<InfiniPackData>, Object> LIZ;

    @Override // X.AbstractC429590GmA
    public final Function1<List<? extends InfiniPackData>, Object> LIZIZ() {
        return this.LIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C760210TlA(Function1<? super List<InfiniPackData>, ? extends Object> impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        this.LIZ = impl;
    }

    @Override // X.AbstractC429590GmA
    public final List<? extends InfiniPackData> LIZ(AwemeDraft draft) {
        Intrinsics.checkNotNullParameter(draft, "draft");
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        final InfiniPackData infiniPackData = new InfiniPackData(string, new InfiniClipOriginalData(InfiniResourceMode.NONE, InfiniResourceFrom.NONE, 1.0f, 10000, -1, -1, 0L, null, null, 0, -1, -1, -1, -1, "", false, false, false, -1, "", "", false, null, -1, -1, null, null, -1L, null, null, false, 0L, null, null, null, new ArrayList(), null, false), new ArrayList(), new ArrayList(), null, null, null, new InfiniPackCoverModel(null, false, null, false, -1, "", "", false, new ArrayList(), new ArrayList(), false), null, new ArrayList(), new InfiniFilterData(CollectionsKt__CollectionsKt.emptyList()), new InfiniAdvanceEditEffectData(new ArrayList()), null, new ArrayList(), new InfiniPackSyntheticData(1080, 1920, 1080, 1920, false, 0, 0, 0, null, 0, false, false, -1, new UploadData.Image("", "", 0, 0, -1, null, null), new UploadData.Video("", "", 0, 0, -1, null, new UploadData.Image("", "", 0, 0, -1, null, null), 0, false, 0, 0, 0, 0), null), InfiniResourceMode.NONE, InfiniPackMode.NONE, InfiniPackFrameMode.NONE, new InfiniPackStickerData(new ArrayList(), 0, null, new InteractStickerData(new CopyOnWriteArrayList()), new GrootStickerModel(), null, null, new ArrayList(), null), new InfiniAdvanceEditorData(null, null), null, null, new InfiniAdjustData(1.0f, 0.0f, 0.0f, 0), null, new InfiniEditStateData(false, false, false, false, false, false, false, false, false, false, false, false, false, false), null, new InfiniEditEffectData(new EditPageSlideEffectMobModel("", "", "", "", "", "", null, null, false, null, null, null, null, null, null, null, null, false, null, false, null, false, null, null), "", "", new StickerInfo(), new SlideImageTemplateModel(null, null, null, false, null, null, null, null, null), new SlideGenericTemplateModel(null, null, null, false, false, false, null, null, null, null, null, false, -1, null, null, null, null, null, null, null, null, new MvMobModel(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null), null, null, null, GenericTemplateSubType.Normal, false, null, new TemplateMusicInfo(null, 0.0f), false, null, null, new AigcTemplateInfoGCC(null, null)), new SlideEffectMusicModel(false, false, null, false, 1.0f, null), new EditImageTemplateModel("", null, false, null, null), new AlbumAutoFilmCCGModel(false, "", null, null, false), new GeneralPostThemeCCGModel(false, "general_post", null, null, null), null, null, null, null, false, new DynamicTemplateInfo(null, 0L, -1L, null, false)), new InfiniBeautyData(new ArrayList(), false), null, null, null, null, new InfiniPackSecurityData(null, null, null), new InfiniPackBrushData(-1.0f, -1.0f, 0), new InfiniSmartBeautyData(false, false, null), new AIImageExpandData(0, null, null, null), InfiniPacType.NORMAL, null, null, new InfiniEraseData(false, false, false, false, false, "", "", "", null), new InfiniAiEnhanceData(1, -1.0f, null, null, null, null, null, null), new InfiniAiCommonData(new LinkedList(), new LinkedList(), "", "", 0.0f), null, null, null);
        final LegacyProjectPacksConvertor$buildDataFromDraft$1 legacyProjectPacksConvertor$buildDataFromDraft$1 = new LegacyProjectPacksConvertor$buildDataFromDraft$1(infiniPackData);
        final InfiniPackStickerData stickerData = infiniPackData.getStickerData();
        final InfiniPackStickerData stickerData2 = infiniPackData.getStickerData();
        final LegacyProjectPacksConvertor$buildDataFromDraft$6 legacyProjectPacksConvertor$buildDataFromDraft$6 = new LegacyProjectPacksConvertor$buildDataFromDraft$6(new MutablePropertyReference0Impl(stickerData2) { // from class: com.ss.android.ugc.aweme.tools.infini.serviceimpl.restore.video.LegacyProjectPacksConvertor$buildDataFromDraft$7
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((InfiniPackStickerData) this.receiver).getInteractStickerData();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((InfiniPackStickerData) this.receiver).setInteractStickerData((InteractStickerData) obj);
            }
        });
        final LegacyProjectPacksConvertor$buildDataFromDraft$8 legacyProjectPacksConvertor$buildDataFromDraft$8 = new LegacyProjectPacksConvertor$buildDataFromDraft$8(new MutablePropertyReference0Impl(infiniPackData) { // from class: com.ss.android.ugc.aweme.tools.infini.serviceimpl.restore.video.LegacyProjectPacksConvertor$buildDataFromDraft$9
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((InfiniPackData) this.receiver).getAudioEffectData();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((InfiniPackData) this.receiver).setAudioEffectData((InfiniAudioEffectData) obj);
            }
        });
        final LegacyProjectPacksConvertor$buildDataFromDraft$10 legacyProjectPacksConvertor$buildDataFromDraft$10 = new LegacyProjectPacksConvertor$buildDataFromDraft$10(new MutablePropertyReference0Impl(infiniPackData) { // from class: com.ss.android.ugc.aweme.tools.infini.serviceimpl.restore.video.LegacyProjectPacksConvertor$buildDataFromDraft$11
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((InfiniPackData) this.receiver).getFilterModel();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((InfiniPackData) this.receiver).setFilterModel((FilterModel) obj);
            }
        });
        final LegacyProjectPacksConvertor$buildDataFromDraft$12 legacyProjectPacksConvertor$buildDataFromDraft$12 = new LegacyProjectPacksConvertor$buildDataFromDraft$12(new MutablePropertyReference0Impl(infiniPackData) { // from class: com.ss.android.ugc.aweme.tools.infini.serviceimpl.restore.video.LegacyProjectPacksConvertor$buildDataFromDraft$13
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((InfiniPackData) this.receiver).getEditPageEffectData();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((InfiniPackData) this.receiver).setEditPageEffectData((InfiniEditEffectData) obj);
            }
        });
        final LegacyProjectPacksConvertor$buildDataFromDraft$14 legacyProjectPacksConvertor$buildDataFromDraft$14 = new LegacyProjectPacksConvertor$buildDataFromDraft$14(new MutablePropertyReference0Impl(infiniPackData) { // from class: com.ss.android.ugc.aweme.tools.infini.serviceimpl.restore.video.LegacyProjectPacksConvertor$buildDataFromDraft$15
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((InfiniPackData) this.receiver).getGestureSupport();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((InfiniPackData) this.receiver).setGestureSupport((GestureSupport) obj);
            }
        });
        Iterator it = CollectionsKt__CollectionsKt.arrayListOf(new AbstractC429590GmA<List<? extends InfiniClipOriginalData>>(legacyProjectPacksConvertor$buildDataFromDraft$1) { // from class: X.0TWm
            public final Function1<List<InfiniClipOriginalData>, Object> LIZ;

            @Override // X.AbstractC429590GmA
            public final Function1<List<? extends InfiniClipOriginalData>, Object> LIZIZ() {
                return this.LIZ;
            }

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(legacyProjectPacksConvertor$buildDataFromDraft$1, "impl");
                this.LIZ = legacyProjectPacksConvertor$buildDataFromDraft$1;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:170:0x03a3  */
            /* JADX WARN: Removed duplicated region for block: B:182:0x0429  */
            /* JADX WARN: Removed duplicated region for block: B:234:0x0573  */
            /* JADX WARN: Removed duplicated region for block: B:243:0x058c  */
            /* JADX WARN: Removed duplicated region for block: B:295:0x06e8  */
            /* JADX WARN: Removed duplicated region for block: B:298:0x06f0  */
            /* JADX WARN: Type inference failed for: r2v4, types: [java.util.List] */
            @Override // X.AbstractC429590GmA
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.util.List<? extends com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData> LIZ(com.ss.android.ugc.aweme.draft.model.AwemeDraft r63) {
                /*
                    Method dump skipped, instructions count: 1785
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C752370TWm.LIZ(com.ss.android.ugc.aweme.draft.model.AwemeDraft):java.lang.Object");
            }
        }, new C757520Tgp(new LegacyProjectPacksConvertor$buildDataFromDraft$2(new MutablePropertyReference0Impl(infiniPackData) { // from class: com.ss.android.ugc.aweme.tools.infini.serviceimpl.restore.video.LegacyProjectPacksConvertor$buildDataFromDraft$3
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((InfiniPackData) this.receiver).getNleString();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((InfiniPackData) this.receiver).setNleString((String) obj);
            }
        }), infiniPackData.getOriginDataList()), new LegacyPackInfoStickerConvertor(new LegacyProjectPacksConvertor$buildDataFromDraft$4(new MutablePropertyReference0Impl(stickerData) { // from class: com.ss.android.ugc.aweme.tools.infini.serviceimpl.restore.video.LegacyProjectPacksConvertor$buildDataFromDraft$5
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((InfiniPackStickerData) this.receiver).getInfoStickerModel();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((InfiniPackStickerData) this.receiver).setInfoStickerModel((InfoStickerModel) obj);
            }
        })), new AbstractC429590GmA<InteractStickerData>(legacyProjectPacksConvertor$buildDataFromDraft$6) { // from class: X.0SxE
            public final Function1<InteractStickerData, Object> LIZ;

            @Override // X.AbstractC429590GmA
            public final Function1<InteractStickerData, Object> LIZIZ() {
                return this.LIZ;
            }

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(legacyProjectPacksConvertor$buildDataFromDraft$6, "impl");
                this.LIZ = legacyProjectPacksConvertor$buildDataFromDraft$6;
            }

            @Override // X.AbstractC429590GmA
            public final InteractStickerData LIZ(AwemeDraft draft2) {
                Intrinsics.checkNotNullParameter(draft2, "draft");
                List listLJIILJJIL = C0TMS.LJIILJJIL(draft2.LJJLIIJ(), InteractTrackPage.TRACK_PAGE_EDIT);
                if (listLJIILJJIL == null) {
                    listLJIILJJIL = new ArrayList();
                }
                return new InteractStickerData(listLJIILJJIL);
            }
        }, new AbstractC429590GmA<InfiniAudioEffectData>(legacyProjectPacksConvertor$buildDataFromDraft$8) { // from class: X.0TOQ
            public final Function1<InfiniAudioEffectData, Object> LIZ;

            @Override // X.AbstractC429590GmA
            public final Function1<InfiniAudioEffectData, Object> LIZIZ() {
                return this.LIZ;
            }

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(legacyProjectPacksConvertor$buildDataFromDraft$8, "impl");
                this.LIZ = legacyProjectPacksConvertor$buildDataFromDraft$8;
            }

            @Override // X.AbstractC429590GmA
            public final InfiniAudioEffectData LIZ(AwemeDraft draft2) {
                Intrinsics.checkNotNullParameter(draft2, "draft");
                C0TO9 c0to9LJJIJL = draft2.LJJIJL();
                if (c0to9LJJIJL != null) {
                    InfiniAudioEffectData infiniAudioEffectData = new InfiniAudioEffectData(null, null, null, 0, "", "");
                    infiniAudioEffectData.setUploadId(c0to9LJJIJL.LJIJI());
                    infiniAudioEffectData.setEffectPath(c0to9LJJIJL.LJIIL());
                    infiniAudioEffectData.setEffectTag(c0to9LJJIJL.LJIILIIL());
                    infiniAudioEffectData.setVoiceConversion(c0to9LJJIJL.LJIJJLI());
                    infiniAudioEffectData.setVoiceConversionAudioPath(c0to9LJJIJL.LJIJJ());
                    infiniAudioEffectData.setSelectVoiceTab(c0to9LJJIJL.LJIILJJIL());
                    return infiniAudioEffectData;
                }
                return null;
            }
        }, new AbstractC429590GmA<FilterModel>(legacyProjectPacksConvertor$buildDataFromDraft$10) { // from class: X.0TOv
            public final Function1<FilterModel, Object> LIZ;

            @Override // X.AbstractC429590GmA
            public final Function1<FilterModel, Object> LIZIZ() {
                return this.LIZ;
            }

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(legacyProjectPacksConvertor$buildDataFromDraft$10, "impl");
                this.LIZ = legacyProjectPacksConvertor$buildDataFromDraft$10;
            }

            @Override // X.AbstractC429590GmA
            public final FilterModel LIZ(AwemeDraft draft2) {
                Intrinsics.checkNotNullParameter(draft2, "draft");
                return draft2.LJJIJ().getFilter();
            }
        }, new AbstractC429590GmA<InfiniEditEffectData>(legacyProjectPacksConvertor$buildDataFromDraft$12) { // from class: X.0Gm9
            public final Function1<InfiniEditEffectData, Object> LIZ;

            @Override // X.AbstractC429590GmA
            public final Function1<InfiniEditEffectData, Object> LIZIZ() {
                return this.LIZ;
            }

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(legacyProjectPacksConvertor$buildDataFromDraft$12, "impl");
                this.LIZ = legacyProjectPacksConvertor$buildDataFromDraft$12;
            }

            @Override // X.AbstractC429590GmA
            public final InfiniEditEffectData LIZ(AwemeDraft draft2) {
                EditPageSlideEffectMobModel editPageSlideEffectMobModel;
                Intrinsics.checkNotNullParameter(draft2, "draft");
                C750150TNy c750150TNyLJJJJI = draft2.LJJJJI();
                if (c750150TNyLJJJJI == null || (editPageSlideEffectMobModel = c750150TNyLJJJJI.LJJJJJ()) == null) {
                    if ((EnterInfiniSafeSwitch.LIZ() & 32) != 0) {
                        editPageSlideEffectMobModel = new EditPageSlideEffectMobModel("", "", "", "", "", "", null, null, false, null, null, null, null, null, null, null, null, false, null, false, null, false, null, null);
                    } else {
                        editPageSlideEffectMobModel = null;
                    }
                }
                return new InfiniEditEffectData(editPageSlideEffectMobModel, "", "", new StickerInfo(), new SlideImageTemplateModel(null, null, null, false, null, null, null, null, null), new SlideGenericTemplateModel(null, null, null, false, false, false, null, null, null, null, null, false, -1, null, null, null, null, null, null, null, null, new MvMobModel(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null), null, null, null, GenericTemplateSubType.Normal, false, null, new TemplateMusicInfo(null, 0.0f), false, null, null, new AigcTemplateInfoGCC(null, null)), new SlideEffectMusicModel(false, false, null, false, 1.0f, null), new EditImageTemplateModel("", null, false, null, null), new AlbumAutoFilmCCGModel(false, "", null, null, false), new GeneralPostThemeCCGModel(false, "general_post", null, null, null), null, null, null, null, false, new DynamicTemplateInfo(null, 0L, -1L, null, false));
            }
        }, new AbstractC429590GmA<GestureSupport>(legacyProjectPacksConvertor$buildDataFromDraft$14) { // from class: X.0LLA
            public final Function1<GestureSupport, Object> LIZ;

            @Override // X.AbstractC429590GmA
            public final Function1<GestureSupport, Object> LIZIZ() {
                return this.LIZ;
            }

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(legacyProjectPacksConvertor$buildDataFromDraft$14, "impl");
                this.LIZ = legacyProjectPacksConvertor$buildDataFromDraft$14;
            }

            @Override // X.AbstractC429590GmA
            public final GestureSupport LIZ(AwemeDraft draft2) {
                Float fValueOf;
                CanvasExtra extra;
                CanvasExtra extra2;
                Intrinsics.checkNotNullParameter(draft2, "draft");
                Float fValueOf2 = null;
                if (draft2.LJIJJ() == null || !Intrinsics.areEqual(draft2.LJJI(), "share")) {
                    return null;
                }
                GestureSupport gestureSupport = new GestureSupport(true, true, true, true, 1, null, null);
                CanvasVideoData canvasVideoDataLJIJJ = draft2.LJIJJ();
                if (canvasVideoDataLJIJJ != null && (extra2 = canvasVideoDataLJIJJ.getExtra()) != null) {
                    fValueOf = Float.valueOf(extra2.getScaleMaxLimit());
                } else {
                    fValueOf = null;
                }
                gestureSupport.setScaleMaxLimit(fValueOf);
                CanvasVideoData canvasVideoDataLJIJJ2 = draft2.LJIJJ();
                if (canvasVideoDataLJIJJ2 != null && (extra = canvasVideoDataLJIJJ2.getExtra()) != null) {
                    fValueOf2 = Float.valueOf(extra.getScaleMinLimit());
                }
                gestureSupport.setScaleMinLimit(fValueOf2);
                gestureSupport.setRotate(false);
                return gestureSupport;
            }
        }).iterator();
        while (it.hasNext()) {
            ((AbstractC429590GmA) it.next()).LIZJ(draft);
        }
        return CollectionsKt__CollectionsKt.arrayListOf(infiniPackData);
    }
}
