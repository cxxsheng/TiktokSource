package X;

import android.app.Activity;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.Base64;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.collection.RenamedArrayMap;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.sdk.account.impl.BDAccountDelegate;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.model.InterceptResult;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.0VS0, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VS0 implements C0VOG {
    public final CountDownLatch a = new CountDownLatch(1);
    public C0V0J b;
    public RenamedArrayMap<String, String> c;
    public URL d;

    @Override // X.C0VOG
    public final /* synthetic */ InterceptResult LIZIZ(String str, String str2, int i, Map map) {
        return C0VOP.LIZ(this, str, null, str2, i, map);
    }

    public final void LIZJ(C0VS4 c0vs4) throws Resources.NotFoundException {
        String str = c0vs4.LIZ;
        String str2 = c0vs4.LIZJ;
        String str3 = c0vs4.LIZIZ;
        HashMap map = new HashMap();
        map.put("event", "on show captcha");
        if (str == null) {
            str = "";
        }
        map.put("captcha", str);
        if (str2 == null) {
            str2 = "";
        }
        map.put("scenario", str2);
        if (str3 == null) {
            str3 = "";
        }
        map.put("errorMsg", str3);
        C802090VRs c802090VRs = C802090VRs.LIZ;
        String string = map.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        c802090VRs.LIZIZ(string);
        this.b = BDAccountDelegate.createBDAccountApi(AppContextManager.INSTANCE.getApplicationContext());
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        C0VS1 c0vs1 = new C0VS1(currentActivity);
        c0vs1.LJIIIIZZ = c0vs4.LIZJ;
        c0vs1.LJII = c0vs4.LIZ;
        ImageView imageView = c0vs1.LIZ;
        if (imageView != null) {
            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
            byte[] bArrDecode = Base64.decode(c0vs1.LJII, 1);
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray(bArrDecode, 0, bArrDecode.length);
            c0vs1.LIZ.setImageBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray);
            if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray.getWidth() > 0 && bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray.getHeight() > 0) {
                int dimensionPixelSize = currentActivity.getResources().getDimensionPixelSize(R.dimen.__res_0x7f0701c4);
                layoutParams.width = dimensionPixelSize;
                layoutParams.height = (dimensionPixelSize * bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray.getHeight()) / bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray.getWidth();
            } else {
                layoutParams.height = 0;
            }
        }
        if (TextUtils.isEmpty(c0vs4.LIZIZ)) {
            c0vs1.LJ.setVisibility(0);
            c0vs1.LIZLLL.setVisibility(8);
        } else {
            c0vs1.LJ.setVisibility(8);
            c0vs1.LIZLLL.setVisibility(0);
            c0vs1.LIZLLL.setText(c0vs4.LIZIZ);
        }
        c0vs1.LJI = new C0VS5(this);
        c0vs1.LJFF = new C802160VRz(this, c0vs1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(c0vs1.LJIIIZ);
    }

    @Override // X.C0VOG
    public final Map<String, String> LIZ(String str, Request request, String str2, int i, Map<String, String> map) throws InterruptedException {
        final C0VS4 c0vs4;
        String string;
        String string2;
        String path;
        this.c = new RenamedArrayMap<>();
        try {
            try {
                JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(new JSONObject(str2), "data");
                try {
                    this.d = new URL(str);
                } catch (MalformedURLException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.se.int2.pic1", "trtint", "java/net/MalformedURLException", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere(e, "aweme-account-throwable");
                }
                URL url = this.d;
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    if (url != null) {
                        try {
                            String path2 = url.getPath();
                            if (TextUtils.isEmpty(path2)) {
                                path2 = "passport";
                            }
                            jSONObject2.put("URL", path2);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ac.se.int2.pic1", "pacap2d", "java/lang/Throwable", ProfileManager.VERSION);
                            EnsureManager.ensureNotReachHere(th, "aweme-account-throwable");
                        }
                    }
                    jSONObject2.put("errorCode", i);
                    TerminalMonitor.monitorStatusRate("account_captcha_show", 0, jSONObject2);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ac.se.int2.pic1", "pacap2d", "java/lang/Throwable", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere(th2, "aweme-account-throwable");
                }
                try {
                    string = JSONObjectProtectorUtils.getString(jSONObject, "captcha");
                    string2 = JSONObjectProtectorUtils.getString(jSONObject, MiPushMessage.KEY_DESC);
                } catch (JSONException e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ac.se.int2.pic1", "pacap2d", "org/json/JSONException", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere(e2, "aweme-account-throwable");
                }
                if (!TextUtils.isEmpty(string)) {
                    if (url == null) {
                        path = "";
                    } else {
                        path = url.getPath();
                    }
                    c0vs4 = new C0VS4(string, string2, path);
                } else {
                    c0vs4 = null;
                }
                if (c0vs4 == null) {
                    return this.c;
                }
                Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                if (currentActivity == null) {
                    return this.c;
                }
                TimonTransmit.android_app_Activity_runOnUiThread(currentActivity, new Runnable() { // from class: X.0VS3
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws Resources.NotFoundException {
                        this.b.LIZJ(c0vs4);
                    }
                });
                try {
                    this.a.await();
                } catch (InterruptedException e3) {
                    CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.ac.se.int2.pic1", "trtint", "java/lang/InterruptedException", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere(e3, "aweme-account-throwable");
                }
                return this.c;
            } catch (JSONException e4) {
                CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.ac.se.int2.pic1", "trtint", "org/json/JSONException", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e4, "aweme-account-throwable");
                return this.c;
            }
        } catch (JSONException e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.ac.se.int2.pic1", "trtint", "org/json/JSONException", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e5, "aweme-account-throwable");
            return this.c;
        }
    }
}
