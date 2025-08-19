package X;

import com.bytedance.locallife.aweme.groupon.bizmodule.undertake.manager.NewNearbyUndertakeManager;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bIx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C972480bIx {
    @JvmStatic
    public static NewNearbyUndertakeManager LIZ(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        return NewNearbyUndertakeManager.instanceHelper.LIZ(pageType, true);
    }
}
