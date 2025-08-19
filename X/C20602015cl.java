package X;

import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.ugc.aweme.im.sdk.chat.input.audio.AudioRecordStatus;
import java.util.Iterator;

/* renamed from: X.15cl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public class C20602015cl implements C1IIV {
    public final /* synthetic */ C20588415aZ LIZ;

    @Override // X.C1IIV
    public final void LIZ(boolean z) {
    }

    @Override // X.C1IIV
    public final void onSpeechEngineStop(int i) {
    }

    @Override // X.C1IIV
    public final void onSpeechRecognize(String str, boolean z, int i) {
    }

    public C20602015cl(C20588415aZ c20588415aZ) {
        this.LIZ = c20588415aZ;
    }

    @Override // X.C1IIV
    public final void LIZIZ(final AudioRecordStatus audioRecordStatus, final C1751630vZe c1751630vZe) {
        Worker.postMain(new Runnable() { // from class: X.15ck
            @Override // java.lang.Runnable
            public final void run() {
                C20602015cl c20602015cl = this.a;
                AudioRecordStatus audioRecordStatus2 = audioRecordStatus;
                C1751630vZe c1751630vZe2 = c1751630vZe;
                Iterator<InterfaceC1751380vZF> it = c20602015cl.LIZ.LIZ.iterator();
                while (it.hasNext()) {
                    it.next().LIZIZ(audioRecordStatus2, c1751630vZe2);
                }
            }
        });
    }
}
