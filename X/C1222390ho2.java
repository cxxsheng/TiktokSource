package X;

import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.profile.cardentry.CardEntriesScrollView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0ho2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1222390ho2 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZJ(DuxPopover popover, View anchor, int i) {
        Intrinsics.checkNotNullParameter(popover, "popover");
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        int iPx2dp = UnitUtils.px2dp(ScreenUtils.getScreenWidth(anchor.getContext()));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(anchor, new int[2]);
        int i2 = i >> 1;
        float fRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, i2 - 17, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        int iPx2dp2 = (UnitUtils.px2dp(r5[0]) + UnitUtils.px2dp(anchor.getWidth() / 2)) - 10;
        int iPx2dp3 = UnitUtils.px2dp(r5[0]) + UnitUtils.px2dp(anchor.getWidth() / 2);
        if (iPx2dp2 < i2 + 16) {
            if (UnitUtils.px2dp(anchor.getWidth() / 2) + iPx2dp3 > i + 16) {
                popover.show(anchor, 48, true, 0.0f, 0, UnitUtils.dp2px(-3.0d));
                return;
            } else if (iPx2dp3 < 26) {
                popover.show(anchor, 48, true, -fRoundToInt, UnitUtils.dp2px((r4 - iPx2dp2) - 10), UnitUtils.dp2px(-3.0d));
                return;
            } else {
                popover.show(anchor, 48, true, -fRoundToInt, (int) fRoundToInt, UnitUtils.dp2px(-3.0d));
                return;
            }
        }
        if (iPx2dp2 > (iPx2dp - i2) - 16) {
            if (((iPx2dp - iPx2dp2) - 10) + UnitUtils.px2dp(anchor.getWidth() / 2) > i + 16) {
                popover.show(anchor, 48, true, 0.0f, 0, UnitUtils.dp2px(-3.0d));
                return;
            } else if (iPx2dp3 > (iPx2dp - 16) - 10) {
                popover.show(anchor, 48, true, fRoundToInt, UnitUtils.dp2px(r4 - iPx2dp3), UnitUtils.dp2px(-3.0d));
                return;
            } else {
                popover.show(anchor, 48, true, fRoundToInt, -((int) fRoundToInt), UnitUtils.dp2px(-3.0d));
                return;
            }
        }
        popover.show(anchor, 48, true, 0.0f, 0, UnitUtils.dp2px(-3.0d));
    }

    public static void LIZ(final View anchor, final CardEntriesScrollView cardEntriesScrollView, final boolean z, final int[] extraHorizontalMargin, final Runnable onScrollStop) {
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        Intrinsics.checkNotNullParameter(cardEntriesScrollView, "cardEntriesScrollView");
        Intrinsics.checkNotNullParameter(extraHorizontalMargin, "extraHorizontalMargin");
        Intrinsics.checkNotNullParameter(onScrollStop, "onScrollStop");
        final int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(anchor, iArr);
        int i3 = iArr[0];
        Context context = anchor.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        final int iLIZJ = DuxUnitExtensionKt.LIZJ(context);
        int paddingStart = cardEntriesScrollView.getPaddingStart();
        if (extraHorizontalMargin.length > 0) {
            i = extraHorizontalMargin[0];
        } else {
            i = 0;
        }
        int i4 = paddingStart + i;
        int paddingEnd = cardEntriesScrollView.getPaddingEnd();
        if (1 < extraHorizontalMargin.length) {
            i2 = extraHorizontalMargin[1];
        } else {
            i2 = 0;
        }
        int i5 = paddingEnd + i2;
        int width = anchor.getWidth() + i3;
        if (width > iLIZJ - i5) {
            cardEntriesScrollView.smoothScrollBy((width - iLIZJ) + i5, 0);
            cardEntriesScrollView.setOnScrollChangeStateListener(new InterfaceC1222430ho6() { // from class: X.0ho3
                @Override // X.InterfaceC1222430ho6
                public final void onScrolling() {
                }

                @Override // X.InterfaceC1222430ho6
                public final void onScrollStop() {
                    boolean z2;
                    View view = anchor;
                    int[] iArr2 = iArr;
                    int i6 = iLIZJ;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr2);
                    int i7 = iArr2[0];
                    if (view.getWidth() + i7 <= i6 && i7 >= 0) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if (z2) {
                        if (z) {
                            C1222390ho2.LIZ(anchor, cardEntriesScrollView, false, extraHorizontalMargin, onScrollStop);
                            return;
                        } else {
                            cardEntriesScrollView.setOnScrollChangeStateListener(null);
                            return;
                        }
                    }
                    onScrollStop.run();
                    cardEntriesScrollView.setOnScrollChangeStateListener(null);
                }
            });
        } else if (i3 < i4) {
            cardEntriesScrollView.smoothScrollBy(i3 - i4, 0);
            cardEntriesScrollView.setOnScrollChangeStateListener(new InterfaceC1222430ho6() { // from class: X.0ho4
                @Override // X.InterfaceC1222430ho6
                public final void onScrolling() {
                }

                @Override // X.InterfaceC1222430ho6
                public final void onScrollStop() {
                    boolean z2;
                    View view = anchor;
                    int[] iArr2 = iArr;
                    int i6 = iLIZJ;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr2);
                    int i7 = iArr2[0];
                    if (view.getWidth() + i7 <= i6 && i7 >= 0) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if (z2) {
                        if (z) {
                            C1222390ho2.LIZ(anchor, cardEntriesScrollView, false, extraHorizontalMargin, onScrollStop);
                            return;
                        } else {
                            cardEntriesScrollView.setOnScrollChangeStateListener(null);
                            return;
                        }
                    }
                    onScrollStop.run();
                    cardEntriesScrollView.setOnScrollChangeStateListener(null);
                }
            });
        } else {
            onScrollStop.run();
        }
    }
}
