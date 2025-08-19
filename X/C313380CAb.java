package X;

import android.content.Context;
import android.opengl.GLSurfaceView;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.LinkWindowLayoutConfig;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.CommonMultiLinkWindowManager;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0CAb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C313380CAb extends CommonMultiLinkWindowManager {
    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager
    public final void LJJLIIIIJ(final LinkWindowLayoutConfig config, final int i, final int i2) {
        Intrinsics.checkNotNullParameter(config, "config");
        super.LJJLIIIIJ(config, i, i2);
        AbstractC665900PxR abstractC665900PxR = this.f5922m;
        if (abstractC665900PxR != null) {
            TimonTransmit.android_view_View_post(abstractC665900PxR, new Runnable() { // from class: X.0PyA
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    AbstractC665900PxR abstractC665900PxR2;
                    Pair<Integer, Integer> pairH1;
                    InterfaceC666280Py3 rvLayoutManager;
                    C313380CAb c313380CAb = this.a;
                    LinkWindowLayoutConfig linkWindowLayoutConfig = config;
                    int i3 = i;
                    int i4 = i2;
                    c313380CAb.getClass();
                    float fLJIJ = linkWindowLayoutConfig.LJIJ(i3, i4);
                    int iLJIIZILJ = linkWindowLayoutConfig.LJIIZILJ(i4);
                    List<String> list = C665940PxV.LIZ;
                    int iLIZ = C665940PxV.LIZ(linkWindowLayoutConfig.LJIJJ()) * 2;
                    AbstractC665900PxR abstractC665900PxR3 = c313380CAb.f5922m;
                    if ((abstractC665900PxR3 == null || (rvLayoutManager = abstractC665900PxR3.getRvLayoutManager()) == null || (pairH1 = rvLayoutManager.LJIIIZ(1)) == null) && ((abstractC665900PxR2 = c313380CAb.f5922m) == null || (pairH1 = abstractC665900PxR2.H1(1, null)) == null)) {
                        return;
                    }
                    NextLiveData<ConstraintLayout.LayoutParams> nextLiveData = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getVideoTalkService().LJJIJ().LIZ;
                    int iIntValue = pairH1.getFirst().intValue() + iLIZ;
                    int i5 = (int) fLJIJ;
                    ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(iIntValue, i5);
                    ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = 0;
                    ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = (i4 - i5) - iLJIIZILJ;
                    nextLiveData.setValue(layoutParams);
                    ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getVideoTalkService().LJJIJ().LIZIZ.setValue(Boolean.TRUE);
                    ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getVideoTalkService().LJJIJ().LIZJ.setValue(Float.valueOf(0.7375f));
                    ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getVideoTalkService().LJJIJ().LIZLLL.setValue(Float.valueOf(0.7815f));
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C313380CAb(Context context, ConstraintLayout containerView, LinkWindowLayoutConfig layoutConfig, C0CCV c0ccv, C0CHZ dataMergeCenter, DataCenter dataCenter, C0CFM callBack, LifecycleOwner lifecycleOwner, View interactEmojiLayout, GLSurfaceView renderContainer, InterfaceC639450Ovs interfaceC639450Ovs, C0C8C c0c8c) {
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
