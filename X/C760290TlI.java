package X;

import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.groot.GrootStickerModel;
import com.ss.android.ugc.aweme.log.ToolsLogger;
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
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.DynamicTemplateInfo;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniAdjustData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniAdvanceEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniAdvanceEditorData;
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
import com.ss.android.ugc.aweme.tools.biz.render.RenderBuz;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.core.nle.InfiniMultiNLEHelper;
import com.ss.android.ugc.aweme.tools.infini.core.project.InfiniPack;
import com.ss.ugc.aweme.creative.InfiniFilterData;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TlI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C760290TlI implements InterfaceC741680SwN {
    public final InfiniPack LIZ;

    @Override // X.InterfaceC741680SwN
    public final String LJIJI() {
        return null;
    }

    @Override // X.InterfaceC741680SwN
    public final void LJJIJL(String str) {
    }

    @Override // X.InterfaceC741680SwN
    public final InfiniPack LJIIL() {
        return this.LIZ;
    }

    @Override // X.InterfaceC741680SwN
    public final void LJ() {
        this.LIZ.LJ();
    }

    @Override // X.InterfaceC741680SwN
    public final boolean LJIILJJIL() {
        return this.LIZ.LJIILJJIL();
    }

    @Override // X.InterfaceC741680SwN
    public final InfiniMultiNLEHelper LJIL() {
        return this.LIZ.LJI;
    }

    @Override // X.InterfaceC741680SwN
    public final void LJJ() {
        this.LIZ.LJJ();
    }

    @Override // X.InterfaceC741680SwN
    public final CreationData getCreationData() {
        return this.LIZ.LIZJ;
    }

    @Override // X.InterfaceC741680SwN
    public final InfiniPackData getData() {
        return this.LIZ.LIZIZ;
    }

    @Override // X.InterfaceC741680SwN
    public final PackEditorRuntime getEditor() {
        return this.LIZ.getEditor();
    }

    @Override // X.InterfaceC741680SwN
    public final NLEModel LJJIFFI() {
        NLEModel nLEModel = this.LIZ.LJ;
        if (nLEModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleModel");
            return null;
        }
        return nLEModel;
    }

    @Override // X.InterfaceC741680SwN
    public final InfiniPackMode getMode() {
        return this.LIZ.LIZIZ.getMode();
    }

    public final String toString() {
        return this.LIZ.LIZIZ.getUuid();
    }

    @Override // X.InterfaceC741680SwN
    public final NLEEditor LJJIIJ() {
        InfiniPack infiniPack = this.LIZ;
        Intrinsics.checkNotNullParameter(infiniPack, "<this>");
        NLEEditor nLEEditor = new NLEEditor();
        NLEModel nLEModel = infiniPack.LJ;
        if (nLEModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleModel");
            nLEModel = null;
        }
        nLEEditor.LJIILLIIL(nLEModel);
        return nLEEditor;
    }

    @Override // X.InterfaceC741680SwN
    public final NLEModel LJJIZ() {
        InfiniPack infiniPack = this.LIZ;
        Intrinsics.checkNotNullParameter(infiniPack, "<this>");
        NLEModel nLEModel = infiniPack.LJ;
        if (nLEModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleModel");
            nLEModel = null;
        }
        NLEModel nLEModelLJJJJ = NLEModel.LJJJJ(nLEModel.deepClone());
        Intrinsics.checkNotNullExpressionValue(nLEModelLJJJJ, "dynamicCast(...)");
        return nLEModelLJJJJ;
    }

    @Override // X.InterfaceC741680SwN
    public final int getPlayDuration() {
        InfiniPack infiniPack = this.LIZ;
        Intrinsics.checkNotNullParameter(infiniPack, "<this>");
        return infiniPack.getEditor().LJIIJ().getDuration();
    }

    @Override // X.InterfaceC741680SwN
    public final void LJIILL() {
        InfiniPack infiniPack = this.LIZ;
        infiniPack.getClass();
        ToolsLogger toolsLogger = ToolsLogger.LIZ;
        C767430Two c767430Two = C767430Two.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Pack(");
        sb.append(infiniPack.hashCode());
        sb.append(").updateSnapShotSync");
        toolsLogger.LIZJ(c767430Two, StringBuilderCache.release(sb));
        NLEModel nLEModel = infiniPack.LJ;
        if (nLEModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleModel");
            nLEModel = null;
        }
        NLEModel nLEModelLJJJJ = NLEModel.LJJJJ(nLEModel.deepClone());
        Intrinsics.checkNotNullExpressionValue(nLEModelLJJJJ, "dynamicCast(...)");
        infiniPack.LJFF = nLEModelLJJJJ;
        infiniPack.LJ();
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x010f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:64:? A[LOOP:0: B:33:0x00aa->B:64:?, LOOP_END, SYNTHETIC] */
    @Override // X.InterfaceC741680SwN
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJJIIZ() {
        /*
            Method dump skipped, instructions count: 313
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C760290TlI.LJJIIZ():boolean");
    }

    @Override // X.InterfaceC741680SwN
    public final void LJJIL(InfiniMultiNLEHelper infiniMultiNLEHelper) {
        this.LIZ.LJI = infiniMultiNLEHelper;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // X.InterfaceC1386520m4l
    public final InfiniPackData LIZ(boolean z) {
        return this.LIZ.LIZ(z);
    }

    @Override // X.InterfaceC741680SwN
    public final void LJIJJLI(InfiniPackMode value) {
        Intrinsics.checkNotNullParameter(value, "value");
        InfiniPack infiniPack = this.LIZ;
        infiniPack.getClass();
        infiniPack.LIZIZ.setMode(value);
    }

    public C760290TlI(InfiniPack pack) {
        Intrinsics.checkNotNullParameter(pack, "pack");
        this.LIZ = pack;
        pack.getClass();
        pack.LIZLLL = this;
        new InfiniPackData("", new InfiniClipOriginalData(InfiniResourceMode.NONE, InfiniResourceFrom.NONE, 1.0f, 10000, -1, -1, 0L, null, null, 0, -1, -1, -1, -1, "", false, false, false, -1, "", "", false, null, -1, -1, null, null, -1L, null, null, false, 0L, null, null, null, new ArrayList(), null, false), new ArrayList(), new ArrayList(), null, null, null, new InfiniPackCoverModel(null, false, null, false, -1, "", "", false, new ArrayList(), new ArrayList(), false), null, new ArrayList(), new InfiniFilterData(CollectionsKt__CollectionsKt.emptyList()), new InfiniAdvanceEditEffectData(new ArrayList()), null, new ArrayList(), new InfiniPackSyntheticData(1080, 1920, 1080, 1920, false, 0, 0, 0, null, 0, false, false, -1, new UploadData.Image("", "", 0, 0, -1, null, null), new UploadData.Video("", "", 0, 0, -1, null, new UploadData.Image("", "", 0, 0, -1, null, null), 0, false, 0, 0, 0, 0), null), InfiniResourceMode.NONE, InfiniPackMode.NONE, InfiniPackFrameMode.NONE, new InfiniPackStickerData(new ArrayList(), 0, null, new InteractStickerData(new CopyOnWriteArrayList()), new GrootStickerModel(), null, null, new ArrayList(), null), new InfiniAdvanceEditorData(null, null), null, null, new InfiniAdjustData(1.0f, 0.0f, 0.0f, 0), null, new InfiniEditStateData(false, false, false, false, false, false, false, false, false, false, false, false, false, false), null, new InfiniEditEffectData(new EditPageSlideEffectMobModel("", "", "", "", "", "", null, null, false, null, null, null, null, null, null, null, null, false, null, false, null, false, null, null), "", "", new StickerInfo(), new SlideImageTemplateModel(null, null, null, false, null, null, null, null, null), new SlideGenericTemplateModel(null, null, null, false, false, false, null, null, null, null, null, false, -1, null, null, null, null, null, null, null, null, new MvMobModel(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null), null, null, null, GenericTemplateSubType.Normal, false, null, new TemplateMusicInfo(null, 0.0f), false, null, null, new AigcTemplateInfoGCC(null, null)), new SlideEffectMusicModel(false, false, null, false, 1.0f, null), new EditImageTemplateModel("", null, false, null, null), new AlbumAutoFilmCCGModel(false, "", null, null, false), new GeneralPostThemeCCGModel(false, "general_post", null, null, null), null, null, null, null, false, new DynamicTemplateInfo(null, 0L, -1L, null, false)), new InfiniBeautyData(new ArrayList(), false), null, null, null, null, new InfiniPackSecurityData(null, null, null), new InfiniPackBrushData(-1.0f, -1.0f, 0), new InfiniSmartBeautyData(false, false, null), new AIImageExpandData(0, null, null, null), InfiniPacType.NORMAL, null, null, new InfiniEraseData(false, false, false, false, false, "", "", "", null), new InfiniAiEnhanceData(1, -1.0f, null, null, null, null, null, null), new InfiniAiCommonData(new LinkedList(), new LinkedList(), "", "", 0.0f), null, null, null);
    }

    @Override // X.InterfaceC741680SwN
    public final int LJJIJIIJI(PackEditorRuntime editor, InfiniPackData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(editor, "editor");
        return C760300TlJ.LIZ(data, this.LIZ.LIZJ, editor);
    }

    @Override // X.InterfaceC741680SwN
    public final boolean LJIIIZ(String clipUUID, String newFilePath, RenderBuz buz) {
        Intrinsics.checkNotNullParameter(clipUUID, "clipUUID");
        Intrinsics.checkNotNullParameter(newFilePath, "newFilePath");
        Intrinsics.checkNotNullParameter(buz, "buz");
        return this.LIZ.LJIIIZ(clipUUID, newFilePath, buz);
    }
}
