package X;

import Y.AComparatorS78S0000000_25;
import android.text.Layout;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.pile.clientcount.ClientOcrPileAB;
import com.ss.android.ugc.aweme.pile.clientcount.VideoAreaAdjustAction;
import java.util.Collection;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FMy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2309891FMy {
    public final List<InterfaceC1096980eXl> LIZ = CollectionsKt___CollectionsKt.toMutableList((Collection) CollectionsKt___CollectionsKt.sortedWith(CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC1096980eXl[]{new InterfaceC1096980eXl() { // from class: X.1FMu
        @Override // X.InterfaceC1096980eXl
        public final int getPriority() {
            return 11;
        }

        @Override // X.InterfaceC1096980eXl
        public final boolean LIZ(C2309861FMv context) {
            Integer numValueOf;
            Intrinsics.checkNotNullParameter(context, "context");
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(context.LIZLLL, R.id.fv__res_0x7f0a2a33);
            int[] iArr = new int[2];
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, iArr);
            context.LJIIJ = iArr;
            int i = iArr[1];
            double width = iArr[0] + viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getWidth();
            C1FN2 c1fn2 = context.LJFF;
            if (width > c1fn2.LIZ) {
                double d = i;
                double d2 = c1fn2.LIZLLL;
                if (d < d2) {
                    context.LJIIIIZZ = d2 - d;
                    Layout layout = ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.desc)).getLayout();
                    if (layout != null && (numValueOf = Integer.valueOf(layout.getLineCount())) != null && numValueOf.intValue() > ClientOcrPileAB.LIZ().getFoldMaxLine()) {
                        context.LIZ.LIZJ(new C2309831FMs());
                        double height = ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getHeight() * 1.0d) / numValueOf.intValue()) * (numValueOf.intValue() - ClientOcrPileAB.LIZ().getFoldMaxLine());
                        double d3 = context.LJIIIIZZ - height;
                        context.LJIIIIZZ = d3;
                        context.LJIIIZ = height;
                        if (d3 > 0.0d) {
                            return false;
                        }
                    } else {
                        return false;
                    }
                }
            }
            return true;
        }
    }, new AbstractC2309871FMw() { // from class: X.1FN5
        @Override // X.InterfaceC1096980eXl
        public final int getPriority() {
            return 21;
        }

        @Override // X.AbstractC2309871FMw
        public final boolean LIZIZ(C2309861FMv context, C1FN2 scaledTextArea) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(scaledTextArea, "scaledTextArea");
            double d = context.LJIIIIZZ - (context.LJFF.LIZLLL - scaledTextArea.LIZLLL);
            context.LJIIIIZZ = d;
            if (d <= 0.0d) {
                return true;
            }
            return false;
        }
    }, new InterfaceC1096980eXl() { // from class: X.1FN1
        @Override // X.InterfaceC1096980eXl
        public final int getPriority() {
            return 31;
        }

        @Override // X.InterfaceC1096980eXl
        public final boolean LIZ(C2309861FMv context) {
            Intrinsics.checkNotNullParameter(context, "context");
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(context.LIZLLL, R.id.b_j_res_0x7f0a12b1);
            context.LJIIIIZZ -= viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getHeight();
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getHeight();
            context.LIZ.LIZJ(new C1FNB() { // from class: X.1FMt
                @Override // X.C1FNG
                public final void LIZ() {
                    FeedItemFragmentVM feedItemFragmentVM;
                    QLiveData<Pair<Boolean, List<String>>> qLiveData;
                    C20280314Gw c20280314Gw = this.LIZ;
                    if (c20280314Gw != null && (feedItemFragmentVM = c20280314Gw.LIZIZ) != null && (qLiveData = feedItemFragmentVM.y6) != null) {
                        Boolean bool = Boolean.TRUE;
                        List<String> bottomBarWhiteList = ClientOcrPileAB.LIZ().getBottomBarWhiteList();
                        if (bottomBarWhiteList == null) {
                            bottomBarWhiteList = CollectionsKt__CollectionsKt.emptyList();
                        }
                        qLiveData.setValue(new Pair<>(bool, bottomBarWhiteList));
                    }
                }
            });
            if (context.LJIIIIZZ <= 0.0d) {
                return true;
            }
            return false;
        }
    }, new C1FN7() { // from class: X.1FMz
        @Override // X.InterfaceC1096980eXl
        public final int getPriority() {
            return 41;
        }

        @Override // X.C1FN7
        public final boolean LIZLLL(C2309861FMv context) {
            Intrinsics.checkNotNullParameter(context, "context");
            C1FN2 c1fn2 = context.LJIILIIL;
            if (c1fn2 == null || c1fn2.LIZJ - context.LJIIIIZZ <= context.LJI.LIZLLL) {
                return false;
            }
            return true;
        }

        @Override // X.C1FN7
        public final boolean LIZJ(C2309861FMv context, double d) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (d > context.LJIIIIZZ) {
                return true;
            }
            return false;
        }

        @Override // X.C1FN7
        public final void LIZIZ(C2309861FMv context, double d) {
            Intrinsics.checkNotNullParameter(context, "context");
            double d2 = (context.LJIIIIZZ + d) / ((float) (d * 2));
            VideoAreaAdjustAction videoAreaAdjustAction = context.LJIIL;
            if (videoAreaAdjustAction != null) {
                Intrinsics.checkNotNullParameter(VideoAreaAdjustAction.AdjustType.UP, "<set-?>");
                videoAreaAdjustAction.LIZIZ = (float) d2;
            }
        }
    }, new InterfaceC1096980eXl() { // from class: X.1FN0
        @Override // X.InterfaceC1096980eXl
        public final int getPriority() {
            return 51;
        }

        @Override // X.InterfaceC1096980eXl
        public final boolean LIZ(C2309861FMv context) {
            Intrinsics.checkNotNullParameter(context, "context");
            context.LIZ.LIZIZ();
            context.LJIIL = null;
            if (ClientOcrPileAB.LIZ().getLeftSafeMatNeedFold()) {
                context.LIZ.LIZJ(new C2309831FMs());
                return true;
            }
            context.LJIIIZ = 0.0d;
            return true;
        }
    }}), new AComparatorS78S0000000_25(83)));
    public final List<InterfaceC1096980eXl> LIZIZ = CollectionsKt___CollectionsKt.toMutableList((Collection) CollectionsKt___CollectionsKt.sortedWith(CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC1096980eXl[]{new InterfaceC1096980eXl() { // from class: X.1FN4
        @Override // X.InterfaceC1096980eXl
        public final int getPriority() {
            return 11;
        }

        @Override // X.InterfaceC1096980eXl
        public final boolean LIZ(C2309861FMv context) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (context.LJIIL != null) {
                return true;
            }
            return !C2309821FMr.LIZ(context.LJI, context.LJFF);
        }
    }, new AbstractC2309871FMw() { // from class: X.1FN6
        @Override // X.InterfaceC1096980eXl
        public final int getPriority() {
            return 21;
        }

        @Override // X.AbstractC2309871FMw
        public final boolean LIZIZ(C2309861FMv context, C1FN2 scaledTextArea) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(scaledTextArea, "scaledTextArea");
            return !C2309821FMr.LIZ(context.LJI, scaledTextArea);
        }
    }, new C1FN7() { // from class: X.1FMx
        @Override // X.InterfaceC1096980eXl
        public final int getPriority() {
            return 31;
        }

        @Override // X.C1FN7
        public final boolean LIZLLL(C2309861FMv context) {
            int[] iArr;
            Intrinsics.checkNotNullParameter(context, "context");
            C1FN2 c1fn2 = context.LJIILIIL;
            if (c1fn2 == null || (iArr = context.LJIIJ) == null || (c1fn2.LIZLLL - iArr[1]) - context.LJIIIZ <= context.LJI.LIZLLL - c1fn2.LIZJ) {
                return false;
            }
            return true;
        }

        @Override // X.C1FN7
        public final boolean LIZJ(C2309861FMv context, double d) {
            Intrinsics.checkNotNullParameter(context, "context");
            C1FN2 c1fn2 = context.LJIILIIL;
            if (c1fn2 == null || d - (context.LJI.LIZLLL - c1fn2.LIZJ) <= 0.0d) {
                return false;
            }
            return true;
        }

        @Override // X.C1FN7
        public final void LIZIZ(C2309861FMv context, double d) {
            Intrinsics.checkNotNullParameter(context, "context");
            C1FN2 c1fn2 = context.LJIILIIL;
            if (c1fn2 == null) {
                return;
            }
            double d2 = (d - (context.LJI.LIZLLL - c1fn2.LIZJ)) / ((float) (d * 2));
            VideoAreaAdjustAction videoAreaAdjustAction = context.LJIIL;
            if (videoAreaAdjustAction != null) {
                Intrinsics.checkNotNullParameter(VideoAreaAdjustAction.AdjustType.DOWN, "<set-?>");
                videoAreaAdjustAction.LIZIZ = (float) d2;
            }
        }
    }, new InterfaceC1096980eXl() { // from class: X.1FN3
        @Override // X.InterfaceC1096980eXl
        public final int getPriority() {
            return 41;
        }

        @Override // X.InterfaceC1096980eXl
        public final boolean LIZ(C2309861FMv context) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (!ClientOcrPileAB.LIZ().getTopSafeMatNeedScale()) {
                context.LIZ.LIZIZ();
                context.LJIIL = null;
                return true;
            }
            return true;
        }
    }}), new AComparatorS78S0000000_25(84)));
    public final List<InterfaceC1096980eXl> LIZJ = CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC1096980eXl[]{new InterfaceC1096980eXl() { // from class: X.1FMu
        @Override // X.InterfaceC1096980eXl
        public final int getPriority() {
            return 11;
        }

        @Override // X.InterfaceC1096980eXl
        public final boolean LIZ(C2309861FMv context) {
            Integer numValueOf;
            Intrinsics.checkNotNullParameter(context, "context");
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(context.LIZLLL, R.id.fv__res_0x7f0a2a33);
            int[] iArr = new int[2];
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, iArr);
            context.LJIIJ = iArr;
            int i = iArr[1];
            double width = iArr[0] + viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getWidth();
            C1FN2 c1fn2 = context.LJFF;
            if (width > c1fn2.LIZ) {
                double d = i;
                double d2 = c1fn2.LIZLLL;
                if (d < d2) {
                    context.LJIIIIZZ = d2 - d;
                    Layout layout = ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.desc)).getLayout();
                    if (layout != null && (numValueOf = Integer.valueOf(layout.getLineCount())) != null && numValueOf.intValue() > ClientOcrPileAB.LIZ().getFoldMaxLine()) {
                        context.LIZ.LIZJ(new C2309831FMs());
                        double height = ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getHeight() * 1.0d) / numValueOf.intValue()) * (numValueOf.intValue() - ClientOcrPileAB.LIZ().getFoldMaxLine());
                        double d3 = context.LJIIIIZZ - height;
                        context.LJIIIIZZ = d3;
                        context.LJIIIZ = height;
                        if (d3 > 0.0d) {
                            return false;
                        }
                    } else {
                        return false;
                    }
                }
            }
            return true;
        }
    }, new InterfaceC1096980eXl() { // from class: X.1FN0
        @Override // X.InterfaceC1096980eXl
        public final int getPriority() {
            return 51;
        }

        @Override // X.InterfaceC1096980eXl
        public final boolean LIZ(C2309861FMv context) {
            Intrinsics.checkNotNullParameter(context, "context");
            context.LIZ.LIZIZ();
            context.LJIIL = null;
            if (ClientOcrPileAB.LIZ().getLeftSafeMatNeedFold()) {
                context.LIZ.LIZJ(new C2309831FMs());
                return true;
            }
            context.LJIIIZ = 0.0d;
            return true;
        }
    }});
}
