package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0He5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C450060He5 extends AbstractC450020He1 implements InterfaceC450110HeA {
    public long c;
    public volatile boolean d;

    @Override // X.AbstractC450020He1
    public final String LJJ() {
        return "clear_notification";
    }

    public final void LJJIIJ(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        add(jSONObject, "clear_type", str);
        ((C449950Hdu) C0HZ3.LJIJJLI.LJIILL().getISignalReporter()).LJJ(this.a, "clear_notification", this.b, jSONObject);
    }

    @Override // X.InterfaceC450110HeA
    public final void onNotificationDelete(long j) throws JSONException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j2 = jCurrentTimeMillis - this.c;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onNotificationDelete]notificationId:");
        sb.append(j);
        sb.append(" currentTimeMillis:");
        sb.append(jCurrentTimeMillis);
        sb.append(" lastNotificationDeleteTime:");
        sb.append(this.c);
        sb.append(" gap:");
        sb.append(j2);
        C0HZA.LIZIZ("NotificationClearReporter", StringBuilderCache.release(sb));
        if (j2 <= 1000) {
            if (this.d) {
                C0HZA.LIZIZ("NotificationClearReporter", "[onNotificationDelete]do nothing because cur batch clear signal has reported");
            } else {
                C0HZA.LIZIZ("NotificationClearReporter", "[onNotificationDelete]find all type notification clear");
                LJJIIJ("all");
            }
            this.d = true;
        } else {
            C0HZA.LIZIZ("NotificationClearReporter", "[onNotificationDelete]find single notification clear");
            this.d = false;
            C440770HAa.LIZJ().LJ(new Runnable() { // from class: X.0He9
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    if (!this.a.d) {
                        C0HZA.LIZIZ("NotificationClearReporter", "[onNotificationDelete]find single type notification clear");
                        this.a.LJJIIJ("single");
                    } else {
                        C0HZA.LIZIZ("NotificationClearReporter", "[onNotificationDelete]hasReportCurBatchClearSignal is true so cur notification clear is an all type clear,not report single clear");
                    }
                }
            }, 1000L);
        }
        this.c = jCurrentTimeMillis;
    }

    @Override // X.AbstractC450020He1
    public final void LJJII(String str, C450090He8 c450090He8) {
        super.LJJII(str, c450090He8);
        C0HZ3.LJIJJLI.LJIILL().registerNotificationDeleteListener(this);
    }
}
