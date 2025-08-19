package X;

import com.bytedance.speech.speechengine.SpeechEngine;

/* renamed from: X.0aT2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public class C940290aT2 implements SpeechEngine.SpeechListener {
    public final InterfaceC940340aT7 LIZ;

    public C940290aT2(InterfaceC940340aT7 interfaceC940340aT7) {
        this.LIZ = interfaceC940340aT7;
    }

    @Override // com.bytedance.speech.speechengine.SpeechEngine.SpeechListener
    public final void onSpeechMessage(int i, byte[] bArr, int i2) {
        InterfaceC940340aT7 interfaceC940340aT7 = this.LIZ;
        if (interfaceC940340aT7 != null) {
            interfaceC940340aT7.LIZ(i, bArr);
        }
    }
}
