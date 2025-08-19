package X;

import android.content.Context;
import com.ss.android.ugc.aweme.live.distribute.LiveDistributePlayerConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aVA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C941610aVA {
    public static final Context LIZ(LiveDistributePlayerConfig liveDistributePlayerConfig) {
        Intrinsics.checkNotNullParameter(liveDistributePlayerConfig, "<this>");
        Context context = liveDistributePlayerConfig.getContainer().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return context;
    }
}
