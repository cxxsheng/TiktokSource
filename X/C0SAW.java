package X;

import com.bytedance.ies.nle.editor_jni.INLEListenerAsyncOnDone;

/* renamed from: X.0SAW, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SAW implements INLEListenerAsyncOnDone {
    public final /* synthetic */ INLEListenerAsyncOnDone LIZ;

    public C0SAW(C0S6R c0s6r) {
        this.LIZ = c0s6r;
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEListenerAsyncOnDone
    public final void onDone(int i) {
        this.LIZ.onDone(i);
    }
}
