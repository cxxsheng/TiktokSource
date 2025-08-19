package X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GU4, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GU4 extends AbstractC2274651Dts {
    public final int a = View.generateViewId();

    @Override // X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final /* bridge */ /* synthetic */ View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        FrameLayout frameLayout = new FrameLayout(container.getContext());
        frameLayout.setId(this.a);
        SceneContextHookUtil.setViewInvokePoint(frameLayout, "com.ss.android.ugc.aweme.servicimpl.aicreation.profile.scene.AIProfilePortraitLifecycleScene.onCreateView()");
        frameLayout.setBackground(null);
        return frameLayout;
    }
}
