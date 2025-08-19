package X;

import android.content.Context;
import com.bytedance.sync.interfaze.ISyncClient;

/* renamed from: X.14aE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20331514aE implements ISyncClient {
    public volatile boolean LIZ = true;
    public volatile ISyncClient LIZIZ;

    @Override // com.bytedance.sync.interfaze.ISyncClient
    public final void remove() {
        this.LIZ = false;
        if (this.LIZIZ != null) {
            this.LIZIZ.remove();
        }
    }

    @Override // com.bytedance.sync.interfaze.ISyncClient
    public final C14ZY LIZ(Context context, byte[] bArr) {
        if (this.LIZIZ != null) {
            return this.LIZIZ.LIZ(context, bArr);
        }
        C20332614aP.LIZIZ("sdk not init yet");
        return new C14ZY(false);
    }
}
