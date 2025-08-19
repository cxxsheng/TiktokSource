package X;

import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.im.infra.utils.DuxUnitExtensionKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.BaseActionbarViewHolder;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0unM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public class C1721690unM extends BaseActionbarViewHolder {
    public static final /* synthetic */ int g = 0;
    public float f;

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.BaseActionbarViewHolder
    public final void l2() {
        C1719980ukb.LJ(this.d);
    }

    public int m2() {
        return (int) DuxUnitExtensionKt.LJFF(50);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.BaseActionbarViewHolder
    public final int j2() {
        C1719980ukb.LJ(this.d);
        if (C1720520ulT.LIZIZ) {
            return R.drawable.im_bg_action_bar_younger;
        }
        return R.drawable.im_bg_action_bar_fill;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x009c A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Integer o2(java.lang.String r11) {
        /*
            int r0 = r11.length()
            r6 = 0
            if (r0 != 0) goto Lc
            r0 = 1
        L8:
            r5 = 0
            if (r0 == 0) goto Le
            return r5
        Lc:
            r0 = 0
            goto L8
        Le:
            java.lang.String r4 = "#"
            r3 = 2
            boolean r0 = kotlin.text.StringsKt.startsWith$default(r11, r4, r6, r3, r5)
            java.lang.String r8 = ", t="
            java.lang.String r10 = "1"
            java.lang.String r9 = "java/lang/Throwable"
            java.lang.String r7 = "rgstr2targ2int3"
            java.lang.String r1 = "c.s.a.u.aw.i.bu.cha.fea.act2.act31"
            if (r0 != 0) goto L4c
            int r0 = java.lang.Integer.parseInt(r11)     // Catch: java.lang.Throwable -> L2a
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> L2a
            goto L77
        L2a:
            r2 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r1, r7, r9, r10)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "zyh ttt 颜色转换失败1 colorStr="
            r1.append(r0)
            r1.append(r11)
            r1.append(r8)
            java.lang.String r0 = r2.getMessage()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.im.service.utils.IMLog.LIZ(r0)
            goto L76
        L4c:
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(r11)     // Catch: java.lang.Throwable -> L55
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> L55
            goto L77
        L55:
            r2 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r1, r7, r9, r10)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "zyh ttt 颜色转换失败2 colorStr="
            r1.append(r0)
            r1.append(r11)
            r1.append(r8)
            java.lang.String r0 = r2.getMessage()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.im.service.utils.IMLog.LIZ(r0)
        L76:
            r2 = r5
        L77:
            if (r2 == 0) goto L9c
            r2.intValue()
            int r1 = r11.length()
            r0 = 7
            if (r1 != r0) goto L8a
            boolean r0 = kotlin.text.StringsKt.startsWith$default(r11, r4, r6, r3, r5)
            if (r0 == 0) goto L8a
            return r2
        L8a:
            int r0 = r2.intValue()
            int r1 = r0 << 24
            int r0 = r2.intValue()
            int r0 = r0 >>> 8
            r1 = r1 | r0
            java.lang.Integer r2 = java.lang.Integer.valueOf(r1)
            return r2
        L9c:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1721690unM.o2(java.lang.String):java.lang.Integer");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1721690unM(View parentView, View view, int i) {
        super(parentView, view);
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        Intrinsics.checkNotNullParameter(view, "view");
        if (i != -400) {
            ((ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sq)).setMinWidth(m2());
        }
        ViewGroup.LayoutParams layoutParams = this.itemView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.itemView, marginLayoutParams);
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x0204  */
    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.BaseActionbarViewHolder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void i2(X.C1721670unK r11, java.lang.String r12, com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r13, java.lang.Boolean r14) {
        /*
            Method dump skipped, instructions count: 540
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1721690unM.i2(X.0unK, java.lang.String, com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo, java.lang.Boolean):void");
    }
}
