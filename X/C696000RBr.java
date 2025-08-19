package X;

import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.photo.jump.tasks.Jump2EditActivityTask$Companion$goInfiniEditActivity$2;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS239S0300000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;

/* renamed from: X.0RBr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C696000RBr {
    public static void LIZIZ(FragmentActivity activity, ShortVideoContext shortVideoContext, C0R8G photoResult, Intent postIntent, LifecycleOwner lifecycleOwner) {
        long jCurrentTimeMillis;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(photoResult, "photoResult");
        Intrinsics.checkNotNullParameter(postIntent, "postIntent");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        C0R9I.LIZIZ("enter infini edit page from: old shoot logic");
        Long startTime = shortVideoContext.LJIILJJIL().getStartTime();
        if (startTime != null) {
            jCurrentTimeMillis = startTime.longValue();
        } else {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        LIZ(activity, jCurrentTimeMillis, shortVideoContext, postIntent, lifecycleOwner, new ALambdaS239S0300000_16(photoResult, postIntent, shortVideoContext, 62));
    }

    public static void LIZ(FragmentActivity activity, long j, ShortVideoContext shortVideoContext, Intent postIntent, LifecycleOwner lifecycleOwner, Function1 buildMedia) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(postIntent, "postIntent");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(buildMedia, "buildMedia");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new Jump2EditActivityTask$Companion$goInfiniEditActivity$2(j, activity, lifecycleOwner, buildMedia, shortVideoContext, postIntent, null), 2, null);
    }
}
