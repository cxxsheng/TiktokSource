package X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.als.dsl.AlsDSLKt;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.ui.ActivityCallbackRegisterLogicComponent;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GVW, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GVW extends AbstractC2274651Dts {
    public final ActivityCallbackRegisterLogicComponent a;
    public final C0GU4 b;
    public final ShortVideoContext c;
    public final C419150GOw d;
    public final C419160GOx e;

    @Override // com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        C2274291DtI.LIZIZ(this, false, new ALambdaS893S0100000_9(this, 437), 3);
        AlsDSLKt.LIZIZ(this, new ALambdaS893S0100000_9(this, 438));
    }

    @Override // X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final /* bridge */ /* synthetic */ View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        FrameLayout frameLayout = new FrameLayout(container.getContext());
        frameLayout.setBackground(null);
        return frameLayout;
    }

    public C0GVW(ActivityCallbackRegisterLogicComponent activityDelegate, C0GU4 lifecycleScene, ShortVideoContext shortVideoContext, C419150GOw aiProfilePortraitConfig, C419160GOx aiProfilePortraitMob) {
        Intrinsics.checkNotNullParameter(activityDelegate, "activityDelegate");
        Intrinsics.checkNotNullParameter(lifecycleScene, "lifecycleScene");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(aiProfilePortraitConfig, "aiProfilePortraitConfig");
        Intrinsics.checkNotNullParameter(aiProfilePortraitMob, "aiProfilePortraitMob");
        this.a = activityDelegate;
        this.b = lifecycleScene;
        this.c = shortVideoContext;
        this.d = aiProfilePortraitConfig;
        this.e = aiProfilePortraitMob;
    }
}
