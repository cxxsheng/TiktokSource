package X;

import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.utils.anim.ViewActionKt;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19gf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21645419gf {
    public static final List<InterfaceC1303530juu> LIZ = CollectionsKt___CollectionsKt.plus((Collection<? extends C21645519gg>) CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC21645019gb[]{new AbstractC21645019gb() { // from class: X.19gd
        @Override // X.InterfaceC1303530juu
        public final boolean LIZJ(FragmentActivity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            if (activity == ActivityStack.getMainActivity()) {
                return true;
            }
            return false;
        }

        /* JADX WARN: Removed duplicated region for block: B:13:0x0036  */
        /* JADX WARN: Removed duplicated region for block: B:31:0x0095  */
        @Override // X.AbstractC21645019gb, X.InterfaceC1303530juu
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.util.List LIZIZ(int r11, androidx.fragment.app.FragmentActivity r12) {
            /*
                r10 = this;
                java.lang.String r0 = "activity"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
                java.util.List r3 = super.LIZIZ(r11, r12)
                r0 = 3
                X.0ZP2[] r4 = new X.C0ZP2[r0]
                com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility r0 = com.ss.android.ugc.aweme.ability.EzHomePage.getBottomTabAbility()
                r9 = 0
                if (r0 == 0) goto Ldb
                java.lang.String r1 = r0.currentShowTab()
            L17:
                java.lang.String r0 = "homepage_home"
                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                r5 = 1
                r8 = 0
                if (r0 == 0) goto L9a
                X.0doU r0 = X.C1068910doU.LIZIZ
                android.view.View r1 = r0.LJIILL(r12)
                if (r1 == 0) goto Ld8
                r0 = 2131370872(0x7f0a2378, float:1.8361763E38)
                android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
            L30:
                if (r1 == 0) goto Ld8
            L32:
                boolean r0 = r1 instanceof X.InterfaceC21645619gh
                if (r0 == 0) goto L95
                X.0ZP2 r7 = new X.0ZP2
                kotlin.jvm.internal.ALambdaS928S0100000_44 r6 = new kotlin.jvm.internal.ALambdaS928S0100000_44
                r0 = 168(0xa8, float:2.35E-43)
                r6.<init>(r1, r0)
                kotlin.jvm.internal.ALambdaS928S0100000_44 r2 = new kotlin.jvm.internal.ALambdaS928S0100000_44
                r0 = 169(0xa9, float:2.37E-43)
                r2.<init>(r1, r0)
                r7.<init>(r1, r6, r2)
            L49:
                r4[r8] = r7
                X.1IlR r0 = X.C2396821IlR.LIZIZ
                boolean r0 = r0.LJJIFFI()
                if (r0 == 0) goto L91
                r0 = 2131366650(0x7f0a12fa, float:1.83532E38)
            L56:
                android.view.View r0 = r12.findViewById(r0)
                if (r0 == 0) goto L8f
                X.0ZP2 r0 = com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.utils.anim.ViewActionKt.LIZIZ(r0)
            L60:
                r4[r5] = r0
                kotlin.Lazy r0 = com.ss.android.ugc.aweme.pad_impl.experiment.PadHomeFeedLiteGoldEntranceExperiment.LIZ
                java.lang.Object r0 = r0.getValue()
                java.lang.Number r0 = (java.lang.Number) r0
                int r0 = r0.intValue()
                if (r0 != r5) goto L83
                r0 = 2131387344(0x7f0a63d0, float:1.8395172E38)
                android.view.View r1 = r12.findViewById(r0)
                if (r1 == 0) goto L83
                int r0 = r1.getVisibility()
                if (r0 != 0) goto L83
                X.0ZP2 r9 = com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.utils.anim.ViewActionKt.LIZ(r11, r1)
            L83:
                r0 = 2
                r4[r0] = r9
                java.util.List r0 = kotlin.collections.CollectionsKt.listOfNotNull(r4)
                java.util.List r0 = kotlin.collections.CollectionsKt.plus(r3, r0)
                return r0
            L8f:
                r0 = r9
                goto L60
            L91:
                r0 = 2131364961(0x7f0a0c61, float:1.8349774E38)
                goto L56
            L95:
                X.0ZP2 r7 = com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.utils.anim.ViewActionKt.LIZIZ(r1)
                goto L49
            L9a:
                X.0doU r2 = X.C1068910doU.LIZIZ
                android.view.View r1 = r2.LJIILL(r12)
                if (r1 == 0) goto Lb2
                r0 = 2131376261(0x7f0a3885, float:1.8372693E38)
                android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
                if (r1 == 0) goto Lb2
                int r0 = r1.getVisibility()
                if (r0 != 0) goto Lb2
                goto L32
            Lb2:
                android.view.View r1 = r2.LJIILL(r12)
                if (r1 == 0) goto Lc9
                r0 = 2131406284(0x7f0aadcc, float:1.8433587E38)
                android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
                if (r1 == 0) goto Lc9
                int r0 = r1.getVisibility()
                if (r0 != 0) goto Lc9
                goto L32
            Lc9:
                android.view.View r1 = r2.LJIILL(r12)
                if (r1 == 0) goto Ld8
                r0 = 2131406282(0x7f0aadca, float:1.8433583E38)
                android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
                goto L30
            Ld8:
                r7 = r9
                goto L49
            Ldb:
                r1 = r9
                goto L17
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C21645219gd.LIZIZ(int, androidx.fragment.app.FragmentActivity):java.util.List");
        }
    }, new AbstractC21645019gb() { // from class: X.19ge
        @Override // X.InterfaceC1303530juu
        public final boolean LIZJ(FragmentActivity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            if ((activity instanceof AnonymousClass1463) && !C1698990uCk.LIZ().LIZ(activity)) {
                return true;
            }
            return false;
        }

        @Override // X.AbstractC21645019gb, X.InterfaceC1303530juu
        public final List LIZIZ(int i, FragmentActivity activity) {
            C0ZP2 c0zp2LIZIZ;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            Intrinsics.checkNotNullParameter(activity, "activity");
            List listLIZIZ = super.LIZIZ(i, activity);
            C0ZP2[] c0zp2Arr = new C0ZP2[2];
            View viewLJIILL = C1068910doU.LIZIZ.LJIILL(activity);
            C0ZP2 c0zp2LIZIZ2 = null;
            if (viewLJIILL != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJIILL, R.id.ji__res_0x7f0a4143)) != null) {
                c0zp2LIZIZ = ViewActionKt.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                c0zp2LIZIZ = null;
            }
            c0zp2Arr[0] = c0zp2LIZIZ;
            View viewFindViewById = activity.findViewById(R.id.fya);
            if (viewFindViewById != null) {
                c0zp2LIZIZ2 = ViewActionKt.LIZIZ(viewFindViewById);
            }
            c0zp2Arr[1] = c0zp2LIZIZ2;
            return CollectionsKt___CollectionsKt.plus((Collection) listLIZIZ, (Iterable) CollectionsKt__CollectionsKt.listOfNotNull((Object[]) c0zp2Arr));
        }
    }, new AbstractC21645019gb() { // from class: X.19gc
        @Override // X.InterfaceC1303530juu
        public final boolean LIZJ(FragmentActivity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            return C1698990uCk.LIZ().LIZ(activity);
        }

        @Override // X.AbstractC21645019gb, X.InterfaceC1303530juu
        public final View LIZ(FragmentActivity activity) {
            Object next;
            Intrinsics.checkNotNullParameter(activity, "activity");
            List<Fragment> fragments = activity.getSupportFragmentManager().getFragments();
            Intrinsics.checkNotNullExpressionValue(fragments, "getFragments(...)");
            Iterator<T> it = fragments.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((Fragment) next).getTag(), "detailFragment")) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            Fragment fragment = (Fragment) next;
            if (fragment == null) {
                return null;
            }
            return fragment.getView();
        }

        @Override // X.AbstractC21645019gb, X.InterfaceC1303530juu
        public final List LIZIZ(int i, FragmentActivity activity) {
            C0ZP2 c0zp2LIZIZ;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            Intrinsics.checkNotNullParameter(activity, "activity");
            List listLIZIZ = super.LIZIZ(i, activity);
            C0ZP2[] c0zp2Arr = new C0ZP2[2];
            View viewLJIILL = C1068910doU.LIZIZ.LJIILL(activity);
            C0ZP2 c0zp2LIZIZ2 = null;
            if (viewLJIILL != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJIILL, R.id.ji__res_0x7f0a4143)) != null) {
                c0zp2LIZIZ = ViewActionKt.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                c0zp2LIZIZ = null;
            }
            c0zp2Arr[0] = c0zp2LIZIZ;
            View viewFindViewById = activity.findViewById(R.id.fyo);
            if (viewFindViewById != null) {
                c0zp2LIZIZ2 = ViewActionKt.LIZIZ(viewFindViewById);
            }
            c0zp2Arr[1] = c0zp2LIZIZ2;
            return CollectionsKt___CollectionsKt.plus((Collection) listLIZIZ, (Iterable) CollectionsKt__CollectionsKt.listOfNotNull((Object[]) c0zp2Arr));
        }
    }}), new InterfaceC1303530juu() { // from class: X.19gg
        @Override // X.InterfaceC1303530juu
        public final boolean LIZJ(FragmentActivity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            return true;
        }

        @Override // X.InterfaceC1303530juu
        public final View LIZ(FragmentActivity fragmentActivity) {
            return C1302850jto.LIZ(fragmentActivity);
        }

        @Override // X.InterfaceC1303530juu
        public final List LIZIZ(int i, FragmentActivity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            return CollectionsKt__CollectionsKt.listOfNotNull(ViewActionKt.LIZIZ(C1302850jto.LIZ(activity)));
        }
    });
}
