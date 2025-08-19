package X;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.album.MvChoosePhotoActivity;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.shortvideo.performance.AVPerformance;
import com.ss.android.ugc.aweme.shortvideo.performance.PerfStepMonitor;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QaL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C677060QaL {
    @JvmStatic
    public static void LIZIZ(Activity activity, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        C1G59.LJIILIIL(C418110GKw.LIZIZ, "MvChoosePhotoActivity#startChoosePhotoActivity");
        AVPerformance.a.start("tool_performance_open_album_panel", "MvChoosePhotoActivity#startChoosePhotoActivity");
        PerfStepMonitor.LIZ.pathStart("creative_tools_pref_path_album_first_frame", AFLambdaS371S0000000_16.get$arr$(18));
        Intent intent = new Intent(activity, (Class<?>) MvChoosePhotoActivity.class);
        intent.putExtras(bundle);
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
    }

    @JvmStatic
    public static Creation LIZ(FragmentActivity activity, Bundle bundle, Integer num) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        return CreationDslKt.creation(new ALambdaS482S0200000_9(bundle, num, 6));
    }

    @JvmStatic
    public static void LIZJ(Activity activity, Bundle bundle, int i) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        C1G59.LJIILIIL(C418110GKw.LIZIZ, "MvChoosePhotoActivity#startChoosePhotoActivityForResult");
        AVPerformance.a.start("tool_performance_open_album_panel", "MvChoosePhotoActivity#startChoosePhotoActivityForResult");
        PerfStepMonitor.LIZ.pathStart("creative_tools_pref_path_album_first_frame", AFLambdaS371S0000000_16.get$arr$(18));
        Intent intent = new Intent(activity, (Class<?>) MvChoosePhotoActivity.class);
        intent.putExtras(bundle);
        intent.putExtra("key_start_activity_request_code", i);
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity, intent, i);
    }

    @JvmStatic
    public static void LIZLLL(Fragment fragment, Bundle bundle, int i) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        C1G59.LJIILIIL(C418110GKw.LIZIZ, "MvChoosePhotoActivity#startChoosePhotoActivityForResult");
        AVPerformance.a.start("tool_performance_open_album_panel", "MvChoosePhotoActivity#startChoosePhotoActivityForResult");
        PerfStepMonitor.LIZ.pathStart("creative_tools_pref_path_album_first_frame", AFLambdaS371S0000000_16.get$arr$(18));
        Intent intent = new Intent(fragment.getActivity(), (Class<?>) MvChoosePhotoActivity.class);
        intent.putExtras(bundle);
        intent.putExtra("key_start_activity_request_code", i);
        fragment.startActivityForResult(intent, i);
    }
}
