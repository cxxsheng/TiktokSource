package X;

import X.C470410IQa;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.als.ui.UIScene;
import com.ss.android.ugc.aweme.property.UnifiedPromptTextUI;
import com.ss.android.ugc.gamora.editor.livephoto.LivePhotoEditIndicator;
import com.ss.android.ugc.tools.utils.UIUtils;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* renamed from: X.0ldz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1369920ldz extends UIScene<C470410IQa, C1385640m3L> {
    public LivePhotoEditIndicator a;
    public C1369600ldT b;

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.livephoto.InfiniLivePhotoIndicatorScene$initObserver$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C470410IQa) obj).LIZ);
            }
        }, null, new ALambdaS913S0100000_29(this, 931), 2, null);
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        Context context = container.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.a = new LivePhotoEditIndicator(context);
        Context context2 = container.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        this.b = new C1369600ldT(context2);
        FrameLayout frameLayout = new FrameLayout(container.getContext());
        View view = null;
        if (UnifiedPromptTextUI.LIZ()) {
            C1369600ldT c1369600ldT = this.b;
            if (c1369600ldT == null) {
                Intrinsics.throwUninitializedPropertyAccessException("textIndicator");
            } else {
                view = c1369600ldT;
            }
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            layoutParams.gravity = 17;
            Context context3 = container.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            layoutParams.bottomMargin = (int) UIUtils.dip2Px(context3, 10.0f);
            frameLayout.addView(view, layoutParams);
            return frameLayout;
        }
        LivePhotoEditIndicator livePhotoEditIndicator = this.a;
        if (livePhotoEditIndicator == null) {
            Intrinsics.throwUninitializedPropertyAccessException("livePhotoIndicator");
        } else {
            view = livePhotoEditIndicator;
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 49;
        layoutParams2.topMargin = (int) (C706770RhA.LJI(getActivity()) * 0.2f);
        frameLayout.addView(view, layoutParams2);
        return frameLayout;
    }
}
