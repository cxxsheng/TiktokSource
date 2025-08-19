package X;

import com.bytedance.creationkit.jni.NPError;
import com.bytedance.creationkit.jni.TrackChangeInfo;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.ies.nle.editor_jni.INLEMediaRuntime;
import com.ss.android.ugc.aweme.property.CreateEnableSingleSlotTemplateAlgoCache;
import com.ss.android.ugc.aweme.property.CreateEnableSingleSlotTemplateRenderCache;
import com.ss.android.ugc.aweme.property.NoteEnableEffectAlgoResultCache;
import com.ss.android.ugc.aweme.property.NoteEnableVERenderCacheLevel;
import com.ss.android.ugc.aweme.setting.CoverFusionExperiment;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.sticker.template.Status;
import com.ss.android.ugc.aweme.sticker.template.TaskStatus;
import com.ss.android.ugc.aweme.sticker.util.GenericTemplateExtKt;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.effect.control.PixelApplyException;
import java.util.ArrayList;
import java.util.Set;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0U6q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C771130U6q implements InterfaceC771450U7w {
    public final InfiniWindowsPreviewApi LIZ;
    public final InterfaceC731710SgI LIZIZ;

    @Override // X.InterfaceC771450U7w
    public final AbstractC771170U6u getScene() {
        return new AbstractC771170U6u() { // from class: X.0U6r
        };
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
        return config.LIZJ instanceof C0U7D;
    }

    @Override // X.InterfaceC771450U7w, X.C0U79
    public final void LIZLLL(C771410U7s c771410U7s, TaskStatus taskStatus) {
        C429880Gmd.LIZ(c771410U7s, taskStatus);
    }

    public C771130U6q(InfiniWindowsPreviewApi windowsPreviewApi, InterfaceC731710SgI interfaceC731710SgI) {
        Intrinsics.checkNotNullParameter(windowsPreviewApi, "windowsPreviewApi");
        this.LIZ = windowsPreviewApi;
        this.LIZIZ = interfaceC731710SgI;
    }

    @Override // X.InterfaceC771450U7w, X.C0U79
    public final void LJ(C771410U7s config, NPError nPError) {
        InterfaceC771180U6v interfaceC771180U6v;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(config, "config");
        if (!LJI(config.LIZLLL)) {
            return;
        }
        C771150U6s.LIZ(this, "applyFail", config.LIZLLL.LIZJ, "image_after_commit");
        C771160U6t c771160U6t = config.LJ;
        if (c771160U6t != null && (interfaceC771180U6v = c771160U6t.LIZIZ) != null) {
            String msg = null;
            if (nPError != null) {
                numValueOf = Integer.valueOf(nPError.getCode());
                msg = nPError.getMsg();
            } else {
                numValueOf = null;
            }
            interfaceC771180U6v.LIZLLL(new PixelApplyException(numValueOf, msg));
        }
    }

    @Override // X.InterfaceC771450U7w, X.C0U79
    public final void LJFF(C771070U6k config, ArrayList<TrackChangeInfo> arrayList) {
        InterfaceC771180U6v interfaceC771180U6v;
        Intrinsics.checkNotNullParameter(config, "config");
        if (!LJI(config.LIZJ)) {
            return;
        }
        C771150U6s.LIZ(this, "removeSuccess", config.LIZJ.LIZJ, "image_after_commit");
        InterfaceC741680SwN interfaceC741680SwN = config.LIZJ.LIZIZ;
        PackEditorRuntime editor = interfaceC741680SwN.getEditor();
        GenericTemplate genericTemplate = config.LIZIZ;
        if (config.LIZ != null) {
            if (GenericTemplateExtKt.isPixelImageTemplateTypeOfGeneric(genericTemplate) && !CoverFusionExperiment.INSTANCE.coverEditEnable()) {
                C761050TmW.LIZIZ(interfaceC741680SwN);
                editor.LJIJI();
            }
        } else if (GenericTemplateExtKt.isPixelImageTemplateTypeOfGeneric(genericTemplate) && !CoverFusionExperiment.INSTANCE.coverEditEnable()) {
            C761050TmW.LIZIZ(interfaceC741680SwN);
            editor.LJIJI();
        }
        C771160U6t c771160U6t = config.LIZLLL;
        if (c771160U6t != null && (interfaceC771180U6v = c771160U6t.LIZIZ) != null) {
            interfaceC771180U6v.LJ(c771160U6t.LIZ, true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC771450U7w, X.C0U79
    public final void LIZJ(C771410U7s config, ArrayList<TrackChangeInfo> arrayList) {
        InterfaceC741680SwN interfaceC741680SwN;
        InterfaceC771180U6v interfaceC771180U6v;
        TaskStatus taskStatus;
        C694510R5y<TaskStatus> c694510R5yFZ0;
        Boolean boolValueOf;
        Boolean boolValueOf2;
        Set<String> set;
        Set<String> set2;
        Intrinsics.checkNotNullParameter(config, "config");
        if (!LJI(config.LIZLLL)) {
            return;
        }
        C771150U6s.LIZ(this, "applySuccess", config.LIZLLL.LIZJ, "image_after_commit");
        C771160U6t c771160U6t = config.LJ;
        if (c771160U6t == null || (interfaceC741680SwN = c771160U6t.LJFF) == null) {
            interfaceC741680SwN = config.LIZLLL.LIZIZ;
        }
        interfaceC741680SwN.getData().getEditedData().setEditTwiceWhenBackToEditPageFromPublishPage(true);
        if (GenericTemplateExtKt.isPixelImageTemplateTypeOfGeneric(config.LIZJ)) {
            C771160U6t c771160U6t2 = config.LJ;
            String template_id = null;
            if (c771160U6t2 == null || c771160U6t2.LJFF == null) {
                PackEditorRuntime editor = config.LIZLLL.LIZIZ.getEditor();
                this.LIZ.rW(C1373170ljE.LIZIZ);
                INLEMediaRuntime iNLEMediaRuntimeLJI = editor.LJIJJ.invoke().LJI();
                if (iNLEMediaRuntimeLJI != null) {
                    iNLEMediaRuntimeLJI.LJJLL(false);
                }
            }
            if (C771150U6s.LIZJ(config)) {
                C0SPM c0spm = (C0SPM) this.LIZ.WL().getValue();
                if (c0spm != null && (set2 = c0spm.LIZIZ) != null) {
                    boolValueOf = Boolean.valueOf(set2.contains("INFINI_TEMPLATE_FOCUS"));
                } else {
                    boolValueOf = null;
                }
                boolean zLIZLLL = C759160TjT.LIZLLL(boolValueOf);
                C0SPM c0spm2 = (C0SPM) this.LIZ.WL().getValue();
                if (c0spm2 != null && (set = c0spm2.LIZIZ) != null) {
                    boolValueOf2 = Boolean.valueOf(set.contains("effect"));
                } else {
                    boolValueOf2 = null;
                }
                boolean zLIZLLL2 = C759160TjT.LIZLLL(boolValueOf2);
                if (zLIZLLL) {
                    this.LIZ.rV("INFINI_TEMPLATE_FOCUS", false);
                }
                if (zLIZLLL2) {
                    this.LIZ.rV("effect", false);
                }
                InfiniWindowsPreviewApi infiniWindowsPreviewApi = this.LIZ;
                infiniWindowsPreviewApi.K81(InfiniWindowsPreviewApi.PackFrom.PIXEL_MULTI_TEMPLATE_PACK_ADD, true, infiniWindowsPreviewApi.isPlaying(), new ALambdaS902S0100000_18(config, 451));
                if (zLIZLLL) {
                    this.LIZ.rV("INFINI_TEMPLATE_FOCUS", true);
                }
            }
            if (C760580Tll.LJ(interfaceC741680SwN)) {
                if (((Boolean) NoteEnableVERenderCacheLevel.LIZ.getValue()).booleanValue()) {
                    C731830SgU.LIZJ.LIZ("multi pack setRenderCacheLevel -------");
                    INLEMediaRuntime iNLEMediaRuntimeLJI2 = interfaceC741680SwN.getEditor().LJIJJ.invoke().LJI();
                    if (iNLEMediaRuntimeLJI2 != null) {
                        iNLEMediaRuntimeLJI2.LJLL(1);
                    }
                }
                if (((Boolean) NoteEnableEffectAlgoResultCache.LIZ.getValue()).booleanValue()) {
                    C731830SgU.LIZJ.LIZ("multi pack enableEffectAlgoResultCache -------");
                    INLEMediaRuntime iNLEMediaRuntimeLJI3 = interfaceC741680SwN.getEditor().LJIJJ.invoke().LJI();
                    if (iNLEMediaRuntimeLJI3 != null) {
                        iNLEMediaRuntimeLJI3.LJJJZ(true);
                    }
                }
            } else {
                if (((Boolean) CreateEnableSingleSlotTemplateRenderCache.LIZ.getValue()).booleanValue()) {
                    C731830SgU.LIZJ.LIZ("multi pack setRenderCacheLevel -------");
                    INLEMediaRuntime iNLEMediaRuntimeLJI4 = interfaceC741680SwN.getEditor().LJIJJ.invoke().LJI();
                    if (iNLEMediaRuntimeLJI4 != null) {
                        iNLEMediaRuntimeLJI4.LJLL(1);
                    }
                } else {
                    INLEMediaRuntime iNLEMediaRuntimeLJI5 = interfaceC741680SwN.getEditor().LJIJJ.invoke().LJI();
                    if (iNLEMediaRuntimeLJI5 != null) {
                        iNLEMediaRuntimeLJI5.LJLL(0);
                    }
                }
                if (((Boolean) CreateEnableSingleSlotTemplateAlgoCache.LIZ.getValue()).booleanValue()) {
                    C731830SgU.LIZJ.LIZ("multi pack enableEffectAlgoResultCache -------");
                    INLEMediaRuntime iNLEMediaRuntimeLJI6 = interfaceC741680SwN.getEditor().LJIJJ.invoke().LJI();
                    if (iNLEMediaRuntimeLJI6 != null) {
                        iNLEMediaRuntimeLJI6.LJJJZ(true);
                    }
                } else {
                    INLEMediaRuntime iNLEMediaRuntimeLJI7 = interfaceC741680SwN.getEditor().LJIJJ.invoke().LJI();
                    if (iNLEMediaRuntimeLJI7 != null) {
                        iNLEMediaRuntimeLJI7.LJJJZ(false);
                    }
                }
            }
            GenericTemplate genericTemplate = config.LIZJ;
            if (genericTemplate.getTask() != null) {
                TaskStatus task = genericTemplate.getTask();
                Intrinsics.checkNotNull(task);
                taskStatus = TaskStatus.LIZ(task, 0L, false, Status.CLIENT_APPLY_SUCCESS, false, false, null, 0L, false, interfaceC741680SwN.getData().getUuid(), 32247);
            } else {
                CKGenericTemplateModel genericTemplateModel = genericTemplate.getGenericTemplateModel();
                if (genericTemplateModel != null) {
                    template_id = genericTemplateModel.getTemplate_id();
                }
                taskStatus = new TaskStatus(0L, template_id, false, Status.CLIENT_APPLY_SUCCESS, false, true, null, 0L, true, interfaceC741680SwN.getData().getUuid(), false, false, false, false, 0);
            }
            genericTemplate.setTask(taskStatus);
            InterfaceC731710SgI interfaceC731710SgI = this.LIZIZ;
            if (interfaceC731710SgI != null && (c694510R5yFZ0 = interfaceC731710SgI.FZ0()) != null) {
                c694510R5yFZ0.LJI(genericTemplate.getTask());
            }
        }
        C771160U6t c771160U6t3 = config.LJ;
        if (c771160U6t3 != null && (interfaceC771180U6v = c771160U6t3.LIZIZ) != null) {
            interfaceC771180U6v.LJ(c771160U6t3.LJFF, false);
        }
    }
}
