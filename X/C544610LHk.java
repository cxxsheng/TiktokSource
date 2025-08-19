package X;

import android.content.Context;
import com.ss.android.ugc.aweme.openplatform.commonability.CommonAbilityManager$start$1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;

/* renamed from: X.0LHk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C544610LHk {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Context context, C544620LHl abilityParam, C544600LHj request) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(abilityParam, "abilityParam");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new CommonAbilityManager$start$1(abilityParam, context, request, null), 2, null);
    }
}
