package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.creationkit.jni.NPError;
import com.bytedance.creationkit.jni.TrackChangeInfo;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.sticker.template.TaskStatus;
import com.ss.android.ugc.aweme.sticker.util.GenericTemplateExtKt;
import com.ss.android.ugc.aweme.template.ExtensionKt;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.maintrack.INLEMainTrackEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.pixel.PixTemplateApi;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import java.util.ArrayList;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0U6Z, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0U6Z implements InterfaceC771450U7w {
    public final EditStickerAdaptApi LIZ;
    public final PixTemplateApi LIZIZ;
    public final InfiniWindowsPreviewApi LIZJ;

    @Override // X.InterfaceC771450U7w
    public final AbstractC771170U6u getScene() {
        return new AbstractC771170U6u() { // from class: X.0U6e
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
        C0U6Y c0u6y = config.LIZJ;
        if (c0u6y instanceof AbstractC770990U6c) {
            return ExtensionKt.LJIIJ();
        }
        if (c0u6y instanceof C0U7I) {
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
    }

    @Override // X.InterfaceC771450U7w, X.C0U79
    public final void LIZJ(C771410U7s config, ArrayList<TrackChangeInfo> arrayList) {
        PixTemplateApi.TemplateScene templateScene;
        Intrinsics.checkNotNullParameter(config, "config");
        if (!LJI(config.LIZLLL)) {
            return;
        }
        C0U6Y c0u6y = config.LIZLLL.LIZJ;
        if (c0u6y instanceof AbstractC770990U6c) {
            if (Intrinsics.areEqual(c0u6y, C0U6W.LIZIZ)) {
                templateScene = PixTemplateApi.TemplateScene.VIDEO_SLIDE_BAR;
            } else if (Intrinsics.areEqual(c0u6y, C771020U6f.LIZIZ)) {
                templateScene = PixTemplateApi.TemplateScene.VIDEO_ALBUM_AUTO_FILM;
            } else if (Intrinsics.areEqual(c0u6y, C771050U6i.LIZIZ)) {
                templateScene = PixTemplateApi.TemplateScene.VIDEO_MULTI_PHOTO;
            } else if (Intrinsics.areEqual(c0u6y, C771060U6j.LIZIZ)) {
                templateScene = PixTemplateApi.TemplateScene.VIDEO_MULTI_VIDEO;
            } else if (Intrinsics.areEqual(c0u6y, C771040U6h.LIZIZ)) {
                templateScene = PixTemplateApi.TemplateScene.MEMORISE_AUTO_FILM;
            } else {
                throw new NoWhenBranchMatchedException();
            }
            LJII(templateScene, config, arrayList);
        } else if (c0u6y instanceof C0U7I) {
            LJII(PixTemplateApi.TemplateScene.PHOTO_NOTE_EDIT, config, arrayList);
        }
        C771150U6s.LIZ(this, "applySuccess", config.LIZLLL.LIZJ, null);
    }

    @Override // X.InterfaceC771450U7w, X.C0U79
    public final void LJFF(C771070U6k config, ArrayList<TrackChangeInfo> arrayList) {
        InterfaceC741680SwN interfaceC741680SwNR5;
        PackEditorRuntime editor;
        INLEMainTrackEditorRuntime iNLEMainTrackEditorRuntimeLJIIJ;
        PixTemplateApi.TemplateScene templateScene;
        InterfaceC741680SwN interfaceC741680SwNR52;
        PackEditorRuntime editor2;
        INLEMainTrackEditorRuntime iNLEMainTrackEditorRuntimeLJIIJ2;
        Intrinsics.checkNotNullParameter(config, "config");
        if (!LJI(config.LIZJ)) {
            return;
        }
        C771150U6s.LIZ(this, "removeSuccess", config.LIZJ.LIZJ, "sticker_text_edit");
        C0U6Y c0u6y = config.LIZJ.LIZJ;
        if (c0u6y instanceof AbstractC770990U6c) {
            if (Intrinsics.areEqual(c0u6y, C0U6W.LIZIZ)) {
                templateScene = PixTemplateApi.TemplateScene.VIDEO_SLIDE_BAR;
            } else if (Intrinsics.areEqual(c0u6y, C771020U6f.LIZIZ)) {
                templateScene = PixTemplateApi.TemplateScene.VIDEO_ALBUM_AUTO_FILM;
            } else if (Intrinsics.areEqual(c0u6y, C771050U6i.LIZIZ)) {
                templateScene = PixTemplateApi.TemplateScene.VIDEO_MULTI_PHOTO;
            } else if (Intrinsics.areEqual(c0u6y, C771060U6j.LIZIZ)) {
                templateScene = PixTemplateApi.TemplateScene.VIDEO_MULTI_VIDEO;
            } else if (Intrinsics.areEqual(c0u6y, C771040U6h.LIZIZ)) {
                templateScene = PixTemplateApi.TemplateScene.MEMORISE_AUTO_FILM;
            } else {
                throw new NoWhenBranchMatchedException();
            }
            EditStickerAdaptApi editStickerAdaptApi = this.LIZ;
            if (editStickerAdaptApi != null) {
                editStickerAdaptApi.qr0(false);
            }
            PixTemplateApi pixTemplateApi = this.LIZIZ;
            if (pixTemplateApi != null) {
                pixTemplateApi.aN(templateScene, config.LIZJ.LIZIZ.getData().getUuid(), AFLambdaS316S0000000_18.get$arr$(649));
            }
            InfiniWindowsPreviewApi infiniWindowsPreviewApi = this.LIZJ;
            if (infiniWindowsPreviewApi != null && (interfaceC741680SwNR52 = infiniWindowsPreviewApi.r5()) != null && (editor2 = interfaceC741680SwNR52.getEditor()) != null && (iNLEMainTrackEditorRuntimeLJIIJ2 = editor2.LJIIJ()) != null) {
                iNLEMainTrackEditorRuntimeLJIIJ2.LJLJLLL(templateScene.getUniqueName());
            }
        } else if (c0u6y instanceof C0U7I) {
            PixTemplateApi.TemplateScene templateScene2 = PixTemplateApi.TemplateScene.PHOTO_NOTE_EDIT;
            if (GenericTemplateExtKt.isPixelImageTemplateTypeOfGeneric(config.LIZIZ)) {
                EditStickerAdaptApi editStickerAdaptApi2 = this.LIZ;
                if (editStickerAdaptApi2 != null) {
                    editStickerAdaptApi2.qr0(false);
                }
                PixTemplateApi pixTemplateApi2 = this.LIZIZ;
                if (pixTemplateApi2 != null) {
                    pixTemplateApi2.aN(templateScene2, config.LIZJ.LIZIZ.getData().getUuid(), AFLambdaS316S0000000_18.get$arr$(649));
                }
                InfiniWindowsPreviewApi infiniWindowsPreviewApi2 = this.LIZJ;
                if (infiniWindowsPreviewApi2 != null && (interfaceC741680SwNR5 = infiniWindowsPreviewApi2.r5()) != null && (editor = interfaceC741680SwNR5.getEditor()) != null && (iNLEMainTrackEditorRuntimeLJIIJ = editor.LJIIJ()) != null) {
                    iNLEMainTrackEditorRuntimeLJIIJ.LJLJLLL(templateScene2.getUniqueName());
                }
            }
        }
        C771150U6s.LIZ(this, "removeSuccess", config.LIZJ.LIZJ, null);
    }

    public C0U6Z(EditStickerAdaptApi editStickerAdaptApi, PixTemplateApi pixTemplateApi, InfiniWindowsPreviewApi infiniWindowsPreviewApi) {
        this.LIZ = editStickerAdaptApi;
        this.LIZIZ = pixTemplateApi;
        this.LIZJ = infiniWindowsPreviewApi;
    }

    public final void LJII(PixTemplateApi.TemplateScene templateScene, C771410U7s c771410U7s, ArrayList<TrackChangeInfo> arrayList) {
        InterfaceC741680SwN interfaceC741680SwNR5;
        PackEditorRuntime editor;
        INLEMainTrackEditorRuntime iNLEMainTrackEditorRuntimeLJIIJ;
        InterfaceC741680SwN interfaceC741680SwN;
        Unit unit;
        if ((c771410U7s.LIZLLL.LIZJ instanceof C0U7I) && !GenericTemplateExtKt.isPixelImageTemplateTypeOfGeneric(c771410U7s.LIZJ)) {
            return;
        }
        try {
            C771160U6t c771160U6t = c771410U7s.LJ;
            if (c771160U6t == null || (interfaceC741680SwN = c771160U6t.LJFF) == null) {
                interfaceC741680SwN = c771410U7s.LIZLLL.LIZIZ;
            }
            String uuid = interfaceC741680SwN.getData().getUuid();
            interfaceC741680SwN.getEditor().LJIJI();
            PixTemplateApi pixTemplateApi = this.LIZIZ;
            if (pixTemplateApi != null) {
                pixTemplateApi.OL(templateScene, arrayList, uuid, AFLambdaS316S0000000_18.get$arr$(650));
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.applytemplate.ha.CKTemplateEditStickerHandler", "con1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        EditStickerAdaptApi editStickerAdaptApi = this.LIZ;
        if (editStickerAdaptApi != null) {
            editStickerAdaptApi.qr0(true);
        }
        InfiniWindowsPreviewApi infiniWindowsPreviewApi = this.LIZJ;
        if (infiniWindowsPreviewApi != null && (interfaceC741680SwNR5 = infiniWindowsPreviewApi.r5()) != null && (editor = interfaceC741680SwNR5.getEditor()) != null && (iNLEMainTrackEditorRuntimeLJIIJ = editor.LJIIJ()) != null) {
            iNLEMainTrackEditorRuntimeLJIIJ.LLIIIILZ(templateScene.getUniqueName(), c771410U7s.LIZJ.getEffectId());
        }
    }
}
