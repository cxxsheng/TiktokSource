package X;

import android.text.TextUtils;
import com.bytedance.applog.AppLog;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.03D8, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03D8 implements C03RD, InterfaceC21672819l5 {
    public static final C03D8 a = new C03D8();
    public static int b;
    public static boolean c;

    @Override // X.InterfaceC21672819l5
    public final void LIZLLL(long j, String str, JSONObject jSONObject) {
    }

    @Override // X.C03RD
    public final boolean LJIL() {
        return false;
    }

    @Override // X.InterfaceC21672819l5
    public void onSessionBatchEvent(long j, String str, JSONObject jSONObject) {
    }

    @Override // X.InterfaceC21672819l5
    public final void LJ(long j, String str) {
        b = 0;
    }

    @Override // X.C03RD
    public void onMiscEvent(String str, JSONObject jSONObject) {
        C03RK.onMiscEvent(this, str, jSONObject);
    }

    @Override // X.C03RD
    public final boolean LJJLIIIIJ(String event, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(event, "event");
        return TextUtils.equals("click_comment_button", event);
    }

    @Override // X.C03RD
    public final void onEventV3(String event, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (TextUtils.equals("click_comment_button", event)) {
            if (!c) {
                ThreadPoolHelper.getBackgroundExecutor().execute(new Runnable() { // from class: X.03D7
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        AppLog.addSessionHook(C03D8.a);
                    }
                });
                c = true;
            }
            b++;
        }
    }

    @Override // X.C03RD
    public void onEvent(String str, String str2, String str3, long j, long j2, String str4) {
        C03RK.onEvent(this, str, str2, str3, j, j2, str4);
    }
}
