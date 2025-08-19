package X;

import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.ss.android.ugc.aweme.memories.ui.guide.PastMemoryGuideFragment;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LaunchConfig;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0m77, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1387980m77 {
    @JvmStatic
    public static void LIZ(FragmentActivity activity, Function1 onGranted, Function0 onNotGranted, Function0 onCancel, LaunchConfig launchConfig) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(onGranted, "onGranted");
        Intrinsics.checkNotNullParameter(onNotGranted, "onNotGranted");
        Intrinsics.checkNotNullParameter(onCancel, "onCancel");
        FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        PastMemoryGuideFragment pastMemoryGuideFragment = new PastMemoryGuideFragment();
        pastMemoryGuideFragment.setOnGranted(onGranted);
        pastMemoryGuideFragment.setOnNotGranted(onNotGranted);
        pastMemoryGuideFragment.setOnCancel(onCancel);
        Bundle bundle = new Bundle();
        if (launchConfig != null) {
            bundle.putSerializable("key_player_config", launchConfig);
        }
        pastMemoryGuideFragment.setArguments(bundle);
        pastMemoryGuideFragment.show(supportFragmentManager, "PastMemoryGuideFragment");
    }
}
