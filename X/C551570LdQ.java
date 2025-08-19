package X;

import android.content.Intent;
import com.ss.android.ugc.aweme.detail.ultra.DetailFeedScene;
import com.ss.android.ugc.aweme.detail.ultra.component.arch.context.UltraDetailFeedContextImpl;
import com.ss.android.ugc.aweme.detail.ultra.config.NavigationParams;
import com.ss.android.ugc.aweme.detail.ultra.ui.UltraDetailActivity;
import kotlin.jvm.internal.ALambdaS950S0100000_13;

/* renamed from: X.0LdQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C551570LdQ {
    public static final UltraDetailFeedContextImpl LIZ(UltraDetailActivity ultraDetailActivity, Intent intent) {
        UltraDetailFeedContextImpl ultraDetailFeedContextImpl = new UltraDetailFeedContextImpl(new NavigationParams(DetailFeedScene.GENERAL, "default"), new ALambdaS950S0100000_13(intent, 18));
        intent.putExtra("ezparam-page-kay", ultraDetailFeedContextImpl.f9335m);
        ultraDetailFeedContextImpl.LJIJJLI(ultraDetailActivity);
        return ultraDetailFeedContextImpl;
    }
}
