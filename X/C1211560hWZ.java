package X;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.Window;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0hWZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1211560hWZ extends AbstractC1506330pC0 {
    public final String a;

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1211560hWZ(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "webviewControl";
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) throws JSONException {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        Context context = getContext();
        if (context != null) {
            Activity activity = ViewUtils.getActivity(context);
            if (!(activity instanceof AbsBulletContainerActivity)) {
                iReturn.onFailed(-1, "activity isn't AbsBulletContainerActivity");
                return;
            }
            String strOptString = params.optString("type");
            if (params.has("args")) {
                try {
                    JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(params, "args");
                    if (jSONObject != null) {
                        if (Intrinsics.areEqual(strOptString, "full-screen")) {
                            if (jSONObject.optBoolean("enable")) {
                                StatusBarUtils.setTransparentSystemUI(activity);
                                View viewFindViewById = ((AppCompatActivity) activity).findViewById(R.id.css);
                                if (viewFindViewById != null) {
                                    viewFindViewById.setPadding(0, 0, 0, 0);
                                }
                            }
                        } else if (Intrinsics.areEqual(strOptString, "status-bar")) {
                            boolean zOptBoolean = jSONObject.optBoolean("dark");
                            Window window = activity.getWindow();
                            if (window != null) {
                                try {
                                    View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
                                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "getDecorView(...)");
                                    int iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView);
                                    if (!zOptBoolean) {
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility & (-8193));
                                    } else {
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility | 8192);
                                    }
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 67108864);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.br.com.web51", "trsestabar", "java/lang/Exception", ProfileManager.VERSION);
                                }
                            }
                            if (jSONObject.optBoolean("hidden")) {
                                StatusBarUtil.LIZIZ(activity);
                            } else {
                                Window window2 = activity.getWindow();
                                if (window2 != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window2, 1024);
                                }
                            }
                        }
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("code", 0);
                        iReturn.onRawSuccess(jSONObject2);
                        return;
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.bul.br.com.web51", "h", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            iReturn.onFailed(-1, "args is empty");
        }
    }
}
