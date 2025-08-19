package X;

import android.os.Message;

/* renamed from: X.1AMC, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AMC implements InterfaceC1114780f0T {
    public final /* synthetic */ C1AM7 LIZ;

    public C1AMC(C1AM7 c1am7) {
        this.LIZ = c1am7;
    }

    @Override // X.InterfaceC1114780f0T
    public final void onProgress(float f) {
        Message messageObtain = Message.obtain();
        messageObtain.what = 1001;
        messageObtain.obj = Float.valueOf(f);
        sendMessage(messageObtain);
    }
}
