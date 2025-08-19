package X;

import android.content.Context;
import android.opengl.GLSurfaceView;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.LinkWindowLayoutConfig;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.CommonMultiLinkWindowManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CBb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C313640CBb extends CommonMultiLinkWindowManager {
    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.CommonMultiLinkWindowManager, com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager, X.C0CAV
    public final void P() {
        C0CBI c0cbiLJIIL;
        super.P();
        boolean z = this.w;
        if (z && (c0cbiLJIIL = BaseMultiLinkWindowManager.LJIIL(z)) != null) {
            c0cbiLJIIL.LJJLIIIJLLLLLLLZ();
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.CommonMultiLinkWindowManager, com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager, X.C0CAV
    public final void end() {
        C0CBI c0cbiLJIIL;
        super.end();
        boolean z = this.w;
        if (z && (c0cbiLJIIL = BaseMultiLinkWindowManager.LJIIL(z)) != null) {
            c0cbiLJIIL.LJJLIIIJLLLLLLLZ();
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.CommonMultiLinkWindowManager, com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager, X.C0CAV
    public final void q() {
        C0CBI c0cbiLJIIL;
        LJJLJLI();
        boolean z = this.w;
        if (z && (c0cbiLJIIL = BaseMultiLinkWindowManager.LJIIL(z)) != null) {
            c0cbiLJIIL.LJIJI();
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.CommonMultiLinkWindowManager, com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager, X.C0CAV
    public final void v(Pair livePlayerVideoSize, Pair livePlayerLayoutSize, boolean z) {
        C0CBI c0cbiLJIIL;
        Intrinsics.checkNotNullParameter(livePlayerVideoSize, "livePlayerVideoSize");
        Intrinsics.checkNotNullParameter(livePlayerLayoutSize, "livePlayerLayoutSize");
        super.v(livePlayerVideoSize, livePlayerLayoutSize, z);
        boolean z2 = this.w;
        if (z2 && (c0cbiLJIIL = BaseMultiLinkWindowManager.LJIIL(z2)) != null) {
            c0cbiLJIIL.LJIJI();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C313640CBb(Context context, ConstraintLayout containerView, LinkWindowLayoutConfig layoutConfig, C0CCV c0ccv, C0CHZ dataMergeCenter, DataCenter dataCenter, C0CFM callBack, LifecycleOwner lifecycleOwner, View interactEmojiLayout, GLSurfaceView renderContainer, InterfaceC639450Ovs interfaceC639450Ovs, C0C8C c0c8c) {
        super(context, containerView, layoutConfig, c0ccv, dataMergeCenter, dataCenter, callBack, lifecycleOwner, interactEmojiLayout, renderContainer, interfaceC639450Ovs, c0c8c);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        Intrinsics.checkNotNullParameter(layoutConfig, "layoutConfig");
        Intrinsics.checkNotNullParameter(dataMergeCenter, "dataMergeCenter");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(interactEmojiLayout, "interactEmojiLayout");
        Intrinsics.checkNotNullParameter(renderContainer, "renderContainer");
    }
}
