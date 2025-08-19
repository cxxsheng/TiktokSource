package com.bytedance.android.livesdk.chatroom.multitask;

import X.C1456650nts;
import X.C281570Au0;
import X.C289910BHu;
import android.app.Activity;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.bytedance.android.livehostapi.business.multitask.LiveIndependentConfig;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class LiveInnerIndependentHelper implements ILiveInnerDependentTaskHelper {
    public static final LiveInnerIndependentHelper LIZ = new LiveInnerIndependentHelper();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(220));

    @Override // com.bytedance.android.livesdk.chatroom.multitask.ILiveInnerDependentTaskHelper
    public final Object getLiveConfig() {
        Object value = LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-configList>(...)");
        return value;
    }

    @Override // com.bytedance.android.livesdk.chatroom.multitask.ILiveInnerDependentTaskHelper
    public final void recordLiveActivityBackGround(Activity activity) {
        Intent intent;
        LiveInnerIndependentManager liveInnerIndependentManager = LiveInnerIndependentManager.LIZ;
        PluginProperty<C281570Au0> pluginProperty = LiveInnerIndependentManager.LIZLLL;
        C289910BHu.LJ(pluginProperty, C281570Au0.LIZ(pluginProperty.LIZ(), false, false, null, null, true, 15));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("recordLiveActivityBackGround status:");
        sb.append(pluginProperty.LIZ());
        liveInnerIndependentManager.LIZLLL("LiveInnerIndependentTaskManager", StringBuilderCache.release(sb));
        if (activity != null && (intent = activity.getIntent()) != null) {
            intent.putExtra("live_independent_task_return_first_flag", true);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.multitask.ILiveInnerDependentTaskHelper
    public final boolean tryOpenPackage(Activity activity) {
        if (activity == null || !((LiveIndependentConfig) LIZIZ.getValue()).getCanOpenPackage()) {
            return false;
        }
        String packageName = activity.getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
        Intent intentLIZ = C1456650nts.LIZ(activity, packageName);
        if (intentLIZ == null) {
            return false;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intentLIZ);
        return true;
    }
}
