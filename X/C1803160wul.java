package X;

import android.app.Activity;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.locate.map.BdpMapActivity;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpHostMapNativeService;
import com.bytedance.bdp.serviceapi.hostimpl.ui.listener.BdpGetLocationCallback;

/* renamed from: X.0wul, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1803160wul implements BdpHostMapNativeService {
    @Override // com.bytedance.bdp.serviceapi.hostimpl.ui.BdpHostMapNativeService
    public final boolean chooseLocation(Activity activity, BdpGetLocationCallback bdpGetLocationCallback) {
        return false;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.ui.BdpHostMapNativeService
    public final boolean openLocation(Activity activity, String str, String str2, double d, double d2, int i, String str3) {
        Intent intent = new Intent(activity, (Class<?>) BdpMapActivity.class);
        intent.putExtra("name", str);
        intent.putExtra("address", str2);
        intent.putExtra("latitude", d);
        intent.putExtra("longitude", d2);
        intent.putExtra("scale", i);
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
        return true;
    }
}
