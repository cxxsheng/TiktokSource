package X;

import O.O;
import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.provider.Telephony;
import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Vvv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C817840Vvv extends AbstractC1506330pC0 {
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
    public C817840Vvv(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "openSms";
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
        Uri uri;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        String string = JSONObjectProtectorUtils.getString(params, "phone_number");
        String string2 = JSONObjectProtectorUtils.getString(params, "sms_content");
        Context context = getContext();
        if (context != null) {
            if (!TextUtils.isEmpty(string)) {
                uri = Uri.parse(O.C("smsto:", string));
            } else {
                uri = Uri.parse("smsto:");
            }
            Intent intent = new Intent("android.intent.action.SENDTO", uri);
            String defaultSmsPackage = Telephony.Sms.getDefaultSmsPackage(context);
            intent.putExtra("sms_body", string2);
            if (!TextUtils.isEmpty(defaultSmsPackage)) {
                intent.setPackage(defaultSmsPackage);
            }
            if (!(context instanceof Activity)) {
                intent.addFlags(268435456);
            }
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
            } catch (ActivityNotFoundException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.br.com.ope152", "shtsms", "android/content/ActivityNotFoundException", ProfileManager.VERSION);
            }
        }
        iReturn.onSuccess(null);
    }
}
