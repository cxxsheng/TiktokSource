package X;

import android.content.Intent;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import org.json.JSONException;

/* renamed from: X.0He0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C450010He0 extends AbstractC450020He1 implements InterfaceC440810HAe {
    @Override // X.AbstractC450020He1
    public final String LJJ() {
        return "pull_down_notification_bar";
    }

    @Override // X.InterfaceC440810HAe
    public final void onReceiveFromPushSystemBroadcastService(Intent intent) throws JSONException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onReceiveFromPushSystemBroadcastService]action:");
        sb.append(intent.getAction());
        C0HZA.LIZIZ("PullDownNotificationBarAdapter", StringBuilderCache.release(sb));
        if (TextUtils.equals(intent.getAction(), "com.android.systemui.fsgesture")) {
            ((C449950Hdu) C0HZ3.LJIJJLI.LJIILL().getISignalReporter()).LJJ(this.a, "pull_down_notification_bar", this.b, null);
        }
    }

    @Override // X.AbstractC450020He1
    public final void LJJII(String str, C450090He8 c450090He8) {
        super.LJJII(str, c450090He8);
        C0HZ3 c0hz3 = C0HZ3.LJIJJLI;
        if (c0hz3.LJIJ == null) {
            synchronized (c0hz3) {
                if (c0hz3.LJIJ == null) {
                    c0hz3.LJIJ = new C440790HAc();
                }
            }
        }
        c0hz3.LJIJ.LIZ(this);
    }
}
