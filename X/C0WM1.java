package X;

import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.bdturing.EventReport;
import com.bytedance.bdturing.livedetect.TuringLiveDetectActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0WM1, reason: invalid class name */
/* loaded from: classes14.dex */
public class C0WM1 implements InterfaceC825880WLf {
    public final /* synthetic */ TuringLiveDetectActivity LIZ;

    public C0WM1(TuringLiveDetectActivity turingLiveDetectActivity) {
        this.LIZ = turingLiveDetectActivity;
    }

    @Override // X.InterfaceC825880WLf
    public final void onError(final Throwable th) {
        this.LIZ.Z3(new Runnable() { // from class: X.0WM0
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("on Error:");
                sb.append(th);
                EventReport.LJI(this.b.LIZ.v, StringBuilderCache.release(sb), false);
                this.b.LIZ.X3();
                this.b.LIZ.c4();
            }
        });
    }

    @Override // X.InterfaceC825880WLf
    public final void LIZ(final int i, final JSONObject jSONObject, final String... strArr) {
        this.LIZ.Z3(new Runnable() { // from class: X.0WLy
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                String strOptString;
                this.d.LIZ.X3();
                int i2 = i;
                if (i2 == 200) {
                    TuringLiveDetectActivity turingLiveDetectActivity = this.d.LIZ;
                    JSONObject jSONObject2 = jSONObject;
                    String strOptString2 = "";
                    if (jSONObject2 == null) {
                        strOptString = "";
                    } else {
                        strOptString = jSONObject2.optString("ticket");
                    }
                    turingLiveDetectActivity.o = strOptString;
                    TuringLiveDetectActivity turingLiveDetectActivity2 = this.d.LIZ;
                    JSONObject jSONObject3 = jSONObject;
                    if (jSONObject3 != null) {
                        strOptString2 = jSONObject3.optString("salt");
                    }
                    turingLiveDetectActivity2.p = strOptString2;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("ticket=");
                    sb.append(this.d.LIZ.o);
                    sb.append(":salt=");
                    sb.append(this.d.LIZ.p);
                    EventReport.LJI(this.d.LIZ.v, StringBuilderCache.release(sb), true);
                    final TuringLiveDetectActivity turingLiveDetectActivity3 = this.d.LIZ;
                    turingLiveDetectActivity3.getClass();
                    turingLiveDetectActivity3.W3(new C0WM7() { // from class: X.0WM5
                        @Override // X.C0WM7
                        public final void l3() {
                            turingLiveDetectActivity3.finish();
                        }

                        @Override // X.C0WM7
                        public final void LLILIL(int i3) throws JSONException {
                            turingLiveDetectActivity3.j4();
                        }

                        @Override // X.C0WM7
                        public final void onDenied(int i3) {
                            if (i3 == 1) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(turingLiveDetectActivity3, "为确保功能正常，请授予摄像头权限", 0));
                            } else if (i3 == 2) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(turingLiveDetectActivity3, "为确保功能正常，请到设置中开启摄像头权限", 0));
                            }
                            turingLiveDetectActivity3.finish();
                        }
                    });
                    return;
                }
                if (i2 == -9999) {
                    EventReport.LJI(this.d.LIZ.v, "show NetFailDlg", false);
                    this.d.LIZ.c4();
                } else {
                    EventReport.LJI(this.d.LIZ.v, "show FailDlg:", false);
                    this.d.LIZ.a4(strArr);
                }
            }
        });
    }
}
