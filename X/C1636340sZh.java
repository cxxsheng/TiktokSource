package X;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.debug.DebugGiftPreviewDebugWidget;
import com.bytedance.android.live.gift.IGiftService;
import com.bytedance.android.livesdk.gift.platform.business.effect.assets.AssetsUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0sZh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1636340sZh extends C1580330r7M {
    public final /* synthetic */ DebugGiftPreviewDebugWidget LIZ;

    public C1636340sZh(DebugGiftPreviewDebugWidget debugGiftPreviewDebugWidget) {
        this.LIZ = debugGiftPreviewDebugWidget;
    }

    @Override // X.C1580330r7M, X.InterfaceC21212917t6
    public final void LIZ(long j) {
        C21198317qk.LIZIZ("特效资源下载任务被取消", 0);
    }

    @Override // X.C1580330r7M, X.InterfaceC21212917t6
    public final void onFailed(Throwable t2) {
        Intrinsics.checkNotNullParameter(t2, "t");
        C21198317qk.LIZIZ("获取特效资源本地路径失败", 0);
    }

    @Override // X.C1580330r7M, X.InterfaceC21212917t6
    public final void LIZLLL(long j, String path) {
        final C1636350sZi c1636350sZi;
        View viewLIZJ;
        InterfaceC1605650rmC interfaceC1605650rmC;
        View viewLIZJ2;
        ViewParent parent;
        View viewLIZJ3;
        Intrinsics.checkNotNullParameter(path, "path");
        DebugGiftPreviewDebugWidget debugGiftPreviewDebugWidget = this.LIZ;
        FrameLayout frameLayout = debugGiftPreviewDebugWidget.i;
        if (frameLayout != null && (c1636350sZi = debugGiftPreviewDebugWidget.j) != null) {
            Object context = debugGiftPreviewDebugWidget.context;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            final String filePath = AssetsUtils.LIZJ(path);
            Intrinsics.checkNotNullParameter(filePath, "filePath");
            c1636350sZi.LIZ = frameLayout;
            if (c1636350sZi.LIZIZ == null && (context instanceof FragmentActivity)) {
                C2354331Gz6 c2354331Gz6LIZJ = ((IGiftService) C1486800ogV.LIZ(IGiftService.class)).giftPlayControllerManager().LIZJ((LifecycleOwner) context);
                c1636350sZi.LIZIZ = c2354331Gz6LIZJ;
                if (c2354331Gz6LIZJ != null) {
                    C1636370sZk listener = c1636350sZi.LIZJ;
                    Intrinsics.checkNotNullParameter(listener, "listener");
                    c2354331Gz6LIZJ.LIZJ = listener;
                }
                InterfaceC1605650rmC interfaceC1605650rmC2 = c1636350sZi.LIZIZ;
                if (interfaceC1605650rmC2 != null && (viewLIZJ2 = ((C2354331Gz6) interfaceC1605650rmC2).LIZJ()) != null && (parent = viewLIZJ2.getParent()) != null) {
                    ViewGroup viewGroup = (ViewGroup) parent;
                    InterfaceC1605650rmC interfaceC1605650rmC3 = c1636350sZi.LIZIZ;
                    if (interfaceC1605650rmC3 != null) {
                        viewLIZJ3 = ((C2354331Gz6) interfaceC1605650rmC3).LIZJ();
                    } else {
                        viewLIZJ3 = null;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, viewLIZJ3);
                }
                FrameLayout frameLayout2 = c1636350sZi.LIZ;
                if (frameLayout2 != null && (interfaceC1605650rmC = c1636350sZi.LIZIZ) != null) {
                    ((C2354331Gz6) interfaceC1605650rmC).LIZ(frameLayout2);
                }
            }
            InterfaceC1605650rmC interfaceC1605650rmC4 = c1636350sZi.LIZIZ;
            if (interfaceC1605650rmC4 != null && (viewLIZJ = ((C2354331Gz6) interfaceC1605650rmC4).LIZJ()) != null) {
                TimonTransmit.android_view_View_postDelayed(viewLIZJ, new Runnable() { // from class: X.0sZj
                    public CallbackRunnable _d_p;
                    public final /* synthetic */ boolean c = false;

                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC1605650rmC interfaceC1605650rmC5 = c1636350sZi.LIZIZ;
                        if (interfaceC1605650rmC5 != null) {
                            C2354271Gz0.LIZ(interfaceC1605650rmC5, filePath, this.c, false, false, null, 28);
                        }
                    }
                }, 1000L);
            }
        }
    }
}
