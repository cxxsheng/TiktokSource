package X;

import com.bytedance.applog.AppLog;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.03D4, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03D4 extends AbstractC8145030a implements InterfaceC21672819l5 {
    public static final C03D4 c;
    public static int d;
    public static final String e;

    @Override // X.InterfaceC21672819l5
    public final void LIZLLL(long j, String str, JSONObject jSONObject) {
    }

    @Override // X.InterfaceC21672819l5
    public void onSessionBatchEvent(long j, String str, JSONObject jSONObject) {
    }

    @Override // X.InterfaceC886503Rs
    public final String LJII() {
        return e;
    }

    static {
        C03D4 c03d4 = new C03D4();
        c = c03d4;
        AppLog.addSessionHook(c03d4);
        e = "medium_video_feed_index_in_session";
    }

    @Override // X.AbstractC8145030a
    public final void LJIIIZ(C030M context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a.LIZ(Integer.valueOf(d));
    }

    @Override // X.InterfaceC21672819l5
    public final void LJ(long j, String str) {
        d = 0;
    }
}
