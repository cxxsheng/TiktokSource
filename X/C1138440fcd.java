package X;

import Y.AConsumerS112S0100000_25;
import Y.AObserverS394S0200000_25;
import android.app.Activity;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fcd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1138440fcd {
    public static final C1138440fcd LIZ = new C1138440fcd();
    public static boolean LIZIZ;

    public static void LIZIZ(DuxPopover duxPopover) {
        if (duxPopover.isShowing()) {
            ALog.d("BubbleUtils", "duxPopover dismissDirectly is called.");
            duxPopover.LJFF();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ(C1130750fQE anchor, String text, long j, float f, final InterfaceC1134090fVc interfaceC1134090fVc) {
        int i;
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        Intrinsics.checkNotNullParameter(text, "text");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showPendantBubble, text=");
        sb.append(text);
        sb.append(", duration=");
        sb.append(j);
        ALog.i("BubbleUtils", StringBuilderCache.release(sb));
        if (LIZIZ) {
            ALog.w("BubbleUtils", "cancel, other bubble is showing");
            if (interfaceC1134090fVc != null) {
                interfaceC1134090fVc.LIZJ();
                return;
            }
            return;
        }
        if (anchor.getStayOnRight()) {
            i = 3;
        } else {
            i = 5;
        }
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity == 0) {
            if (interfaceC1134090fVc != null) {
                interfaceC1134090fVc.LIZJ();
                return;
            }
            return;
        }
        DuxPopover.Builder builder = new DuxPopover.Builder(currentActivity);
        builder.setUseDefaultView(true);
        builder.setNeedArrow(true);
        builder.setBubbleText(text);
        builder.setAutoDismissDelayMillis(j);
        builder.setArrowOffset(0.0f);
        InterfaceC1036180cxh interfaceC1036180cxh = new InterfaceC1036180cxh() { // from class: X.0fcc
            @Override // X.InterfaceC1036180cxh
            public final void bubbleShow() {
                C1138440fcd.LIZIZ = true;
                InterfaceC1134090fVc interfaceC1134090fVc2 = interfaceC1134090fVc;
                if (interfaceC1134090fVc2 != null) {
                    interfaceC1134090fVc2.LIZ();
                }
            }
        };
        builder.getClass();
        builder.LJIJJLI = interfaceC1036180cxh;
        builder.setOnDismissListener(new DuxPopover.OnBubbleDismissListener() { // from class: X.0fcb
            @Override // com.bytedance.dux.popover.DuxPopover.OnBubbleDismissListener
            public final void bubbleDismiss() {
                C1138440fcd.LIZIZ = false;
                InterfaceC1134090fVc interfaceC1134090fVc2 = interfaceC1134090fVc;
                if (interfaceC1134090fVc2 != null) {
                    interfaceC1134090fVc2.LIZIZ();
                }
            }
        });
        final DuxPopover duxPopoverBuild = builder.build();
        duxPopoverBuild.show(anchor, i, false, 0.0f, (int) UIUtils.dip2Px(anchor.getContext(), f), (int) UIUtils.dip2Px(anchor.getContext(), 9.0f));
        LIZ.getClass();
        if (currentActivity instanceof FragmentActivity) {
            FragmentActivity fragmentActivity = (FragmentActivity) currentActivity;
            AbstractC21647719h2.w.getClass();
            AbstractC21647719h2 abstractC21647719h2LIZ = C565630M0g.LIZ(fragmentActivity);
            abstractC21647719h2LIZ.ul1((LifecycleOwner) currentActivity, new AObserverS394S0200000_25(duxPopoverBuild, abstractC21647719h2LIZ, 1));
            C0M1D.LIZ(fragmentActivity).x7(new InterfaceC2209471BSs() { // from class: X.0fce
                public final void LIZ(String str, String str2, boolean z, boolean z2) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("toFragmentTag=");
                    sb2.append(str);
                    sb2.append(", lastFragmentTag=");
                    sb2.append(str2);
                    ALog.d("BubbleUtils", StringBuilderCache.release(sb2));
                    C1138440fcd c1138440fcd = C1138440fcd.LIZ;
                    DuxPopover duxPopover = duxPopoverBuild;
                    c1138440fcd.getClass();
                    C1138440fcd.LIZIZ(duxPopover);
                }

                @Override // X.InterfaceC2209471BSs
                public final void LJJLJLI(String str, String str2, boolean z, boolean z2, Bundle bundle) {
                    LIZ(str, str2, z, z2);
                }
            });
        }
        GoldBoosterDowngradeImpl.LIZ().luckyCatFragmentChange().skip(1L).subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25(duxPopoverBuild, 329), 171));
    }
}
