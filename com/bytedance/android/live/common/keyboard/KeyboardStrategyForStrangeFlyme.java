package com.bytedance.android.live.common.keyboard;

import X.C1582890rBU;
import X.C1752906my;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public class KeyboardStrategyForStrangeFlyme extends BaseKeyboardStrategy {
    public float LJ;
    public int LJI;
    public int LIZLLL = -1;
    public int LJFF = Integer.MIN_VALUE;

    @Override // com.bytedance.android.live.common.keyboard.BaseKeyboardStrategy, X.C1HU9
    public final KeyBoardResult onBeforeMeasure(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }

    public final float LIZJ(Context context) {
        if (this.LJ == 0.0f) {
            this.LJ = C1752906my.LIZ(context, 80.0f);
        }
        return this.LJ;
    }

    public final int LJ(Context context) {
        if (this.LIZLLL == -1) {
            this.LIZLLL = BaseKeyboardStrategy.LIZIZ(context);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("screen height : ");
        sb.append(this.LIZLLL);
        C1582890rBU.LIZIZ(StringBuilderCache.release(sb));
        return this.LIZLLL;
    }

    public static int[] LIZLLL(ViewGroup viewGroup) {
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(viewGroup, iArr);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("data : root loc : ");
        String string = Arrays.toString(iArr);
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        sb.append(string);
        sb.append(" , root params: ");
        sb.append(viewGroup.getHeight());
        sb.append("   ");
        sb.append(viewGroup.getY());
        C1582890rBU.LIZIZ(StringBuilderCache.release(sb));
        iArr[1] = iArr[1] + viewGroup.getHeight();
        if (viewGroup.getChildCount() > 1) {
            View childAt = viewGroup.getChildAt(1);
            Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type android.view.ViewGroup");
            View childAt2 = ((ViewGroup) childAt).getChildAt(3);
            if (childAt2 != null) {
                int[] iArr2 = new int[2];
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(childAt2, iArr2);
                int[] iArr3 = new int[2];
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(childAt2, iArr3);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("datas: ps ");
                String string2 = Arrays.toString(iArr2);
                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                sb2.append(string2);
                sb2.append(" pss");
                String string3 = Arrays.toString(iArr3);
                Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
                sb2.append(string3);
                C1582890rBU.LIZIZ(StringBuilderCache.release(sb2));
            }
        }
        return iArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x00f0  */
    @Override // com.bytedance.android.live.common.keyboard.BaseKeyboardStrategy, X.C1HU9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.android.live.common.keyboard.KeyBoardResult afterDraw(android.content.Context r7, android.view.ViewGroup r8) {
        /*
            Method dump skipped, instructions count: 368
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.common.keyboard.KeyboardStrategyForStrangeFlyme.afterDraw(android.content.Context, android.view.ViewGroup):com.bytedance.android.live.common.keyboard.KeyBoardResult");
    }

    @Override // com.bytedance.android.live.common.keyboard.BaseKeyboardStrategy, X.C1HU9
    public final KeyBoardResult afterLayout(Context context, ViewGroup root, int i, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(root, "root");
        super.afterLayout(context, root, i, i2, i3, i4);
        C1582890rBU.LIZIZ("after layout ====");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("on judge screen : sheight: ");
        Context context2 = root.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        sb.append(LJ(context2));
        C1582890rBU.LIZIZ(StringBuilderCache.release(sb));
        LIZLLL(root);
        return null;
    }
}
