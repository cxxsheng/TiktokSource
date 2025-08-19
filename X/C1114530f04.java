package X;

import com.bytedance.ies.nle.editor_jni.INLEBrushRuntime;
import com.bytedance.ies.nle.editor_jni.LogLevel;
import com.bytedance.ies.nle.editor_jni.NLEBrushRuntimeController;
import com.bytedance.ies.nle.editor_jni.NLEBrushSaveCallbackWrapper;
import com.bytedance.ies.nle.editor_jni.NLEBrushStickerState;
import com.bytedance.ies.nle.editor_jni.NLEGestureType;
import com.bytedance.ies.nle.editor_jni.NLELoggerListener;
import com.bytedance.ies.nle.mediapublic.nlesession.NLEMediaSessionWrapper;
import com.bytedance.ies.nleeditor.NLE;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0f04, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1114530f04 extends C1097570eYi implements INLEBrushRuntime {
    public NLEBrushSaveCallbackWrapper LJ;

    public final int LJZI() {
        NLEBrushRuntimeController nLEBrushRuntimeControllerLLD = LLD();
        if (nLEBrushRuntimeControllerLLD == null) {
            return -1;
        }
        return nLEBrushRuntimeControllerLLD.LIZ();
    }

    public final int LL() {
        NLEBrushRuntimeController nLEBrushRuntimeControllerLLD = LLD();
        if (nLEBrushRuntimeControllerLLD == null) {
            return -1;
        }
        return nLEBrushRuntimeControllerLLD.LIZLLL();
    }

    public final boolean LLF() {
        NLEBrushRuntimeController nLEBrushRuntimeControllerLLD = LLD();
        if (nLEBrushRuntimeControllerLLD == null) {
            return true;
        }
        return nLEBrushRuntimeControllerLLD.LJFF();
    }

    public final int LLII() {
        NLEBrushRuntimeController nLEBrushRuntimeControllerLLD = LLD();
        if (nLEBrushRuntimeControllerLLD == null) {
            return -1;
        }
        return nLEBrushRuntimeControllerLLD.LJIILJJIL();
    }

    public final NLEBrushRuntimeController LLD() {
        NLEMediaSessionWrapper nLEMediaSessionWrapper = this.LIZ;
        if (nLEMediaSessionWrapper.LIZ != null && !nLEMediaSessionWrapper.LIZLLL.get()) {
            return (NLEBrushRuntimeController) nLEMediaSessionWrapper.LJIIJJI.getValue();
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1114530f04(NLEMediaSessionWrapper session) {
        super(session);
        Intrinsics.checkNotNullParameter(session, "session");
    }

    public final int LJZL(String str) {
        NLEBrushRuntimeController nLEBrushRuntimeControllerLLD = LLD();
        if (nLEBrushRuntimeControllerLLD == null) {
            return -1;
        }
        return nLEBrushRuntimeControllerLLD.LIZJ(str);
    }

    public final int LLFZ(float f) {
        NLEBrushRuntimeController nLEBrushRuntimeControllerLLD = LLD();
        if (nLEBrushRuntimeControllerLLD == null) {
            return -1;
        }
        return nLEBrushRuntimeControllerLLD.LJIIJJI(f);
    }

    public final int LLI(int i) {
        NLEBrushRuntimeController nLEBrushRuntimeControllerLLD = LLD();
        if (nLEBrushRuntimeControllerLLD == null) {
            return -1;
        }
        return nLEBrushRuntimeControllerLLD.LJIIL(i);
    }

    public final int LLIFFJFJJ(float f) {
        NLEBrushRuntimeController nLEBrushRuntimeControllerLLD = LLD();
        if (nLEBrushRuntimeControllerLLD == null) {
            return -1;
        }
        return nLEBrushRuntimeControllerLLD.LJIILIIL(f);
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEBrushRuntime
    public final NLEBrushStickerState LJJJJJL(String str) {
        NLEBrushStickerState nLEBrushStickerStateLJ;
        NLEBrushRuntimeController nLEBrushRuntimeControllerLLD = LLD();
        if (nLEBrushRuntimeControllerLLD == null || (nLEBrushStickerStateLJ = nLEBrushRuntimeControllerLLD.LJ(str)) == null) {
            return new NLEBrushStickerState();
        }
        return nLEBrushStickerStateLJ;
    }

    public final int LLFFF(float f, float f2, NLEGestureType nLEGestureType) {
        NLEBrushRuntimeController nLEBrushRuntimeControllerLLD = LLD();
        if (nLEBrushRuntimeControllerLLD == null) {
            return -1;
        }
        return nLEBrushRuntimeControllerLLD.LJII(f, f2, nLEGestureType);
    }

    public final int LLFII(float f, float f2, NLEGestureType nLEGestureType) {
        NLEBrushRuntimeController nLEBrushRuntimeControllerLLD = LLD();
        if (nLEBrushRuntimeControllerLLD == null) {
            return -1;
        }
        return nLEBrushRuntimeControllerLLD.LJIIIIZZ(f, f2, nLEGestureType);
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEBrushRuntime
    public final int LJLIIIL(String str, String str2, final C1096390eWo c1096390eWo) {
        NLEBrushRuntimeController nLEBrushRuntimeControllerLLD = LLD();
        if (nLEBrushRuntimeControllerLLD == null) {
            return -1;
        }
        if (str != null && str2 != null) {
            NLEBrushSaveCallbackWrapper nLEBrushSaveCallbackWrapper = new NLEBrushSaveCallbackWrapper() { // from class: X.0f0L
                @Override // com.bytedance.ies.nle.editor_jni.NLEBrushSaveCallbackWrapper
                public final void onDone(String str3, boolean z) {
                    c1096390eWo.LIZ(z);
                }
            };
            this.LJ = nLEBrushSaveCallbackWrapper;
            return nLEBrushRuntimeControllerLLD.LJIIIZ(str, str2, nLEBrushSaveCallbackWrapper);
        }
        NLELoggerListener nLELoggerListener = NLE.LIZIZ;
        if (nLELoggerListener != null) {
            nLELoggerListener.onLog(LogLevel.LEVEL_ERROR, "saveBrushStickerContext fail: uuid or draftPath is null");
            return -2;
        }
        return -2;
    }

    public final int LLFF(float f, float f2, float f3, float f4) {
        NLEBrushRuntimeController nLEBrushRuntimeControllerLLD = LLD();
        if (nLEBrushRuntimeControllerLLD == null) {
            return -1;
        }
        return nLEBrushRuntimeControllerLLD.LJI(f, f2, f3, f4);
    }
}
