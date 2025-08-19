package X;

import com.bytedance.creationkit.jni.NPError;
import com.bytedance.creationkit.jni.TrackChangeInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.property.VideoTemplateCommitOptimize;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackLivePhotoData;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.sticker.template.TaskStatus;
import com.ss.android.ugc.aweme.sticker.util.GenericTemplateExtKt;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.effect.INLEEffectEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0U6O, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0U6O implements InterfaceC771450U7w {
    public final C0GNE LIZ;
    public final InfiniWindowsPreviewApi LIZIZ;
    public final CreationData LIZJ;

    @Override // X.InterfaceC771450U7w
    public final AbstractC771170U6u getScene() {
        return C0U6S.LJ;
    }

    @Override // X.InterfaceC771450U7w, X.C0U79
    public final void LIZ(C771410U7s config) {
        Intrinsics.checkNotNullParameter(config, "config");
    }

    @Override // X.InterfaceC771450U7w, X.C0U79
    public final void LIZIZ(C771070U6k config) {
        Intrinsics.checkNotNullParameter(config, "config");
    }

    @Override // X.InterfaceC771450U7w
    public final boolean LJI(C0U6I config) {
        Intrinsics.checkNotNullParameter(config, "config");
        if (config.LIZJ instanceof AbstractC770990U6c) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC771450U7w, X.C0U79
    public final void LIZLLL(C771410U7s c771410U7s, TaskStatus taskStatus) {
        C429880Gmd.LIZ(c771410U7s, taskStatus);
    }

    @Override // X.InterfaceC771450U7w, X.C0U79
    public final void LJ(C771410U7s config, NPError nPError) {
        Intrinsics.checkNotNullParameter(config, "config");
        if (!LJI(config.LIZLLL)) {
            return;
        }
        PackEditorRuntime editor = config.LIZLLL.LIZIZ.getEditor();
        C0GNE c0gne = this.LIZ;
        if (c0gne != null) {
            InterfaceC741680SwN interfaceC741680SwN = config.LIZLLL.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("add template fail ");
            sb.append(config.LIZLLL.LIZJ.getName());
            c0gne.UR(interfaceC741680SwN, StringBuilderCache.release(sb));
        }
        editor.LJIJI();
        editor.LIZ.LIZJ();
    }

    @Override // X.InterfaceC771450U7w, X.C0U79
    public final void LIZJ(C771410U7s config, ArrayList<TrackChangeInfo> arrayList) {
        InfiniPackLivePhotoData livePhotoData;
        Long lValueOf;
        C0U6Q c0u6q;
        C0U6Q c0u6q2;
        SlideGenericTemplateModel slideGenericTemplateModel;
        Intrinsics.checkNotNullParameter(config, "config");
        if (!LJI(config.LIZLLL)) {
            return;
        }
        C771150U6s.LIZ(this, "applySuccess", config.LIZLLL.LIZJ, "canvas");
        C0U6I c0u6i = config.LIZLLL;
        if (c0u6i.LIZJ instanceof AbstractC770990U6c) {
            InfiniEditEffectData editPageEffectData = c0u6i.LIZIZ.getData().getEditPageEffectData();
            if (editPageEffectData != null && (slideGenericTemplateModel = editPageEffectData.getSlideGenericTemplateModel()) != null) {
                slideGenericTemplateModel.setPreUseGenericTemplate(true);
            }
            PackEditorRuntime editor = config.LIZLLL.LIZIZ.getEditor();
            InfiniWindowsPreviewApi infiniWindowsPreviewApi = this.LIZIZ;
            C1373170ljE c1373170ljE = C1373170ljE.LIZIZ;
            infiniWindowsPreviewApi.mj(c1373170ljE);
            editor.LJIJI();
            C0U6P c0u6p = config.LJFF;
            if (c0u6p != null && (c0u6q2 = c0u6p.LIZ) != null) {
                c0u6q2.LIZIZ();
            }
            if (GenericTemplateExtKt.isTemplateTypeOfGeneric(config.LIZJ)) {
                C0U6H.LIZ(this.LIZIZ, config);
            } else if (GenericTemplateExtKt.isEffectTypeOfGenericTemplate(config.LIZJ) && InfiniPackDataReviewerExtKt.LJJJLZIJ(config.LIZLLL.LIZIZ.getData()) && (livePhotoData = config.LIZLLL.LIZIZ.getData().getLivePhotoData()) != null && Long.valueOf(livePhotoData.getVideoDuration()) != null) {
                INLEEffectEditorRuntime iNLEEffectEditorRuntimeLJI = editor.LJI();
                InfiniPackLivePhotoData livePhotoData2 = config.LIZLLL.LIZIZ.getData().getLivePhotoData();
                if (livePhotoData2 != null) {
                    lValueOf = Long.valueOf(livePhotoData2.getVideoDuration());
                } else {
                    lValueOf = null;
                }
                Intrinsics.checkNotNull(lValueOf);
                iNLEEffectEditorRuntimeLJI.B5(lValueOf.longValue());
            } else {
                if (((Boolean) VideoTemplateCommitOptimize.LIZIZ.getValue()).booleanValue()) {
                    editor.LIZ.LIZJ();
                }
                C771150U6s.LIZ(this, "applySuccess, not template", config.LIZLLL.LIZJ, null);
            }
            C0U6P c0u6p2 = config.LJFF;
            if (c0u6p2 != null && (c0u6q = c0u6p2.LIZ) != null) {
                c0u6q.LIZ();
            }
            this.LIZIZ.rW(c1373170ljE);
        }
        C771150U6s.LIZ(this, "applySuccess end", config.LIZLLL.LIZJ, null);
    }

    @Override // X.InterfaceC771450U7w, X.C0U79
    public final void LJFF(C771070U6k config, ArrayList<TrackChangeInfo> arrayList) {
        SlideGenericTemplateModel slideGenericTemplateModel;
        Intrinsics.checkNotNullParameter(config, "config");
        if (!LJI(config.LIZJ)) {
            return;
        }
        C771150U6s.LIZ(this, "removeSuccess", config.LIZJ.LIZJ, "canvas");
        C0U6I c0u6i = config.LIZJ;
        if (c0u6i.LIZJ instanceof AbstractC770990U6c) {
            InfiniEditEffectData editPageEffectData = c0u6i.LIZIZ.getData().getEditPageEffectData();
            if (editPageEffectData != null && (slideGenericTemplateModel = editPageEffectData.getSlideGenericTemplateModel()) != null) {
                slideGenericTemplateModel.setPreUseGenericTemplate(false);
            }
            PackEditorRuntime editor = config.LIZJ.LIZIZ.getEditor();
            editor.LJIJI();
            GenericTemplate genericTemplate = config.LIZ;
            if (genericTemplate != null) {
                if (!GenericTemplateExtKt.isTemplateTypeOfGeneric(genericTemplate) && GenericTemplateExtKt.isTemplateTypeOfGeneric(config.LIZIZ)) {
                    C0U6H.LIZIZ(this.LIZIZ, this.LIZJ, config);
                    return;
                } else {
                    if (!C0U83.LIZLLL(config.LIZ) && !C0U83.LIZJ(config.LIZ)) {
                        return;
                    }
                    editor.LIZ.LIZJ();
                    return;
                }
            }
            if (!GenericTemplateExtKt.isTemplateTypeOfGeneric(config.LIZIZ)) {
                editor.LIZ.LIZJ();
            } else {
                C0U6H.LIZIZ(this.LIZIZ, this.LIZJ, config);
            }
            C0GNE c0gne = this.LIZ;
            if (c0gne == null) {
                return;
            }
            InterfaceC741680SwN interfaceC741680SwN = config.LIZJ.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("remove template ");
            sb.append(((AbstractC770990U6c) config.LIZJ.LIZJ).LIZ);
            c0gne.UR(interfaceC741680SwN, StringBuilderCache.release(sb));
        }
    }

    public C0U6O(C0GNE c0gne, InfiniWindowsPreviewApi infiniWindowsPreviewApi, CreationData creationData) {
        Intrinsics.checkNotNullParameter(infiniWindowsPreviewApi, "infiniWindowsPreviewApi");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        this.LIZ = c0gne;
        this.LIZIZ = infiniWindowsPreviewApi;
        this.LIZJ = creationData;
    }
}
