package X;

import X.C2399541Ipp;
import X.C333380CvN;
import X.InterfaceC333620Cvl;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.shopping.api.host.feed.IECFeedHostService;
import com.bytedance.android.shopping.api.host.feed.IFeedPageInterface;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CvN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C333380CvN extends C0DSC {
    public InterfaceC333620Cvl d;
    public final boolean e;
    public final ViewGroup f;
    public Function0<? extends IFeedPageInterface> g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C333380CvN(final View itemView, InterfaceC333620Cvl interfaceC333620Cvl, boolean z, int i) {
        super(itemView);
        interfaceC333620Cvl = (i & 2) != 0 ? null : interfaceC333620Cvl;
        z = (i & 4) != 0 ? false : z;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.d = interfaceC333620Cvl;
        this.e = z;
        this.f = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.nxw);
        itemView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.head.gallery.AnchorV4KolFeedVH$1
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                Function0<? extends IFeedPageInterface> function0;
                IFeedPageInterface iFeedPageInterfaceInvoke;
                Intrinsics.checkNotNullParameter(v, "v");
                C333380CvN c333380CvN = this.a;
                if (c333380CvN.e && (function0 = c333380CvN.g) != null && (iFeedPageInterfaceInvoke = function0.invoke()) != null) {
                    iFeedPageInterfaceInvoke.onVisibilityChanged(false);
                }
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                Fragment fragmentObtainKolHeadFeedFragment;
                Function0<? extends IFeedPageInterface> function0;
                IFeedPageInterface iFeedPageInterfaceInvoke;
                FragmentActivity fragmentActivity;
                FragmentManager supportFragmentManager;
                List<Fragment> fragments;
                Fragment fragment;
                FragmentManager childFragmentManager;
                String strLIZ;
                float fFloatValue;
                String strLIZJ;
                Float fLIZLLL;
                String strLIZIZ;
                Intrinsics.checkNotNullParameter(v, "v");
                if (this.a.f.getChildCount() > 0) {
                    return;
                }
                IECFeedHostService iECFeedHostService = C2399541Ipp.LIZIZ.getIECFeedHostService();
                FragmentTransaction fragmentTransactionBeginTransaction = null;
                if (iECFeedHostService != null) {
                    InterfaceC333620Cvl interfaceC333620Cvl2 = this.a.d;
                    if (interfaceC333620Cvl2 != null) {
                        strLIZ = interfaceC333620Cvl2.LIZ();
                    } else {
                        strLIZ = null;
                    }
                    String str = "";
                    if (strLIZ == null) {
                        strLIZ = "";
                    }
                    InterfaceC333620Cvl interfaceC333620Cvl3 = this.a.d;
                    if (interfaceC333620Cvl3 != null && (strLIZIZ = interfaceC333620Cvl3.LIZIZ()) != null) {
                        str = strLIZIZ;
                    }
                    InterfaceC333620Cvl interfaceC333620Cvl4 = this.a.d;
                    if (interfaceC333620Cvl4 != null && (fLIZLLL = interfaceC333620Cvl4.LIZLLL()) != null) {
                        fFloatValue = fLIZLLL.floatValue();
                    } else {
                        fFloatValue = 0.0f;
                    }
                    Float fValueOf = Float.valueOf(fFloatValue);
                    InterfaceC333620Cvl interfaceC333620Cvl5 = this.a.d;
                    if (interfaceC333620Cvl5 != null) {
                        strLIZJ = interfaceC333620Cvl5.LIZJ();
                    } else {
                        strLIZJ = null;
                    }
                    fragmentObtainKolHeadFeedFragment = iECFeedHostService.obtainKolHeadFeedFragment(strLIZ, str, fValueOf, strLIZJ);
                } else {
                    fragmentObtainKolHeadFeedFragment = null;
                }
                Context context = itemView.getContext();
                if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null && (fragments = supportFragmentManager.getFragments()) != null && (fragment = (Fragment) CollectionsKt___CollectionsKt.firstOrNull((List) fragments)) != null && (childFragmentManager = fragment.getChildFragmentManager()) != null) {
                    fragmentTransactionBeginTransaction = childFragmentManager.beginTransaction();
                }
                C333380CvN c333380CvN = this.a;
                if (fragmentObtainKolHeadFeedFragment != null && fragmentTransactionBeginTransaction != null) {
                    c333380CvN.g = new ALambdaS838S0100000_7(fragmentObtainKolHeadFeedFragment, 446);
                    fragmentTransactionBeginTransaction.add(R.id.nxw, fragmentObtainKolHeadFeedFragment);
                    if (ECSettingKeys.getTRY_FIX_KOL_FRAGMENT_CRASH()) {
                        try {
                            fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.vo.hea5.gal.AnchorV4KolFeedVH$1", "ovatt1twi", "java/lang/Exception", ProfileManager.VERSION);
                            ECExceptionMonitor.ensureNotReachHere(e);
                        }
                    } else {
                        fragmentTransactionBeginTransaction.commit();
                    }
                }
                C333380CvN c333380CvN2 = this.a;
                if (c333380CvN2.e && (function0 = c333380CvN2.g) != null && (iFeedPageInterfaceInvoke = function0.invoke()) != null) {
                    iFeedPageInterfaceInvoke.onVisibilityChanged(true);
                }
            }
        });
    }
}
