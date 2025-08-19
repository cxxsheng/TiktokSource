package X;

import com.bytedance.ies.nle.editor_jni.INLEPurePlayer;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLEEditorListener;
import com.bytedance.ies.nle.mediapublic.NLEPlayerPublic;
import com.bytedance.ies.nle.mediapublic.nlesession.NLEMediaSessionPublic;
import com.ss.android.ugc.aweme.property.EnableVeEffectFusionOverNoteMode;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tx2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C767570Tx2 {
    public static boolean LIZIZ;
    public final NLEMediaSessionPublic LIZ;

    public final NLEPlayerPublic LIZ() {
        return (NLEPlayerPublic) this.LIZ.LJIIIIZZ();
    }

    public C767570Tx2(String rootDir, CreationData creationData) {
        Intrinsics.checkNotNullParameter(rootDir, "rootDir");
        boolean z = false;
        NLEMediaSessionPublic nLEMediaSessionPublic = new NLEMediaSessionPublic(C1114510f02.LIZ(rootDir, false), null, null);
        this.LIZ = nLEMediaSessionPublic;
        C756840Tfj.LIZ();
        if (EnableVeEffectFusionOverNoteMode.LIZ()) {
            if (C759160TjT.LIZLLL(creationData != null ? Boolean.valueOf(CreationReviewerExtKt.LLLZ(creationData)) : null)) {
                z = true;
            }
        }
        ((C1114540f05) nLEMediaSessionPublic.LJFF()).LJL(z);
        ((NLEPlayerPublic) nLEMediaSessionPublic.LJIIIIZZ()).LLILLIZIL(new INLEPurePlayer.INLEPurePlayerInfoListener() { // from class: X.0Tx4
            @Override // com.bytedance.ies.nle.editor_jni.INLEPurePlayer.INLEPurePlayerInfoListener
            public final void LIZIZ() {
                Intrinsics.checkNotNullParameter(this, "this");
            }

            @Override // com.bytedance.ies.nle.editor_jni.INLEPurePlayer.INLEPurePlayerInfoListener
            public final void LJI() {
                Intrinsics.checkNotNullParameter(this, "this");
            }

            @Override // com.bytedance.ies.nle.editor_jni.INLEPurePlayer.INLEPurePlayerInfoListener
            public final void onPlayEnd() {
                Intrinsics.checkNotNullParameter(this, "this");
            }

            @Override // com.bytedance.ies.nle.editor_jni.INLEPurePlayer.INLEPurePlayerInfoListener
            public final void onPrepared() {
                Intrinsics.checkNotNullParameter(this, "this");
            }

            @Override // com.bytedance.ies.nle.editor_jni.INLEPurePlayer.INLEPurePlayerInfoListener
            public final void LIZ(int i, long j) {
                Intrinsics.checkNotNullParameter(this, "this");
            }
        });
    }

    public final void LIZIZ(boolean z, final NLEEditor editor, boolean z2) {
        Intrinsics.checkNotNullParameter(editor, "editor");
        editor.addConsumer(new NLEEditorListener() { // from class: X.0Tx3
            @Override // com.bytedance.ies.nle.editor_jni.NLEEditorListener
            public final void onChanged() {
                this.LIZ.LIZ.LJIIIZ(editor.LJIIIZ());
            }
        });
        this.LIZ.LJIIIZ(editor.LJIIIZ());
        if (z2) {
            ((NLEPlayerPublic) this.LIZ.LJIIIIZZ()).prepare();
        }
        ((NLEPlayerPublic) this.LIZ.LJIIIIZZ()).seekTime(0L);
        if (z) {
            ((NLEPlayerPublic) this.LIZ.LJIIIIZZ()).play();
        } else {
            ((NLEPlayerPublic) this.LIZ.LJIIIIZZ()).LLIL();
        }
    }
}
