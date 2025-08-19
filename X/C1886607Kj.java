package X;

import O.O;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.container.HybridFragment;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.chatroom.vs_base.base.util.VSOptimizeUtils;
import com.bytedance.android.livesdkapi.model.VSOptimizeConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07Kj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1886607Kj extends C04YA {
    public Fragment d;
    public ViewGroup e;
    public final String c = "LiveTabFragment";
    public final boolean f = ((VSOptimizeConfig) VSOptimizeUtils.LIZ.getValue()).getMultiTabH5();

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/livesdk/vscore_impl/component/tabs/LiveTabFragment";
    }

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "LiveTabFragment";
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroy() {
        ViewGroup viewGroup;
        super.onDestroy();
        if (this.f && (viewGroup = this.e) != null) {
            viewGroup.setLayerType(0, null);
        }
        this.d = null;
    }

    public final void removeFragment() {
        FragmentTransaction fragmentTransactionBeginTransaction;
        String tag;
        if (!isAdded() && this.d == null) {
            return;
        }
        try {
            Fragment fragment = this.d;
            if (fragment instanceof HybridFragment) {
                Intrinsics.checkNotNull(fragment, "null cannot be cast to non-null type com.bytedance.android.annie.api.container.HybridFragment");
                ((HybridFragment) fragment).release();
                FragmentManager childFragmentManager = getChildFragmentManager();
                if (childFragmentManager != null) {
                    fragmentTransactionBeginTransaction = childFragmentManager.beginTransaction();
                } else {
                    fragmentTransactionBeginTransaction = null;
                }
                if (this.d != null) {
                    String str = this.c;
                    Fragment fragment2 = this.d;
                    if (fragment2 != null) {
                        tag = fragment2.getTag();
                    } else {
                        tag = null;
                    }
                    ALogger.i(str, O.C("removeFragment withid tagid = ", tag));
                    if (fragmentTransactionBeginTransaction != null) {
                        Fragment fragment3 = this.d;
                        Intrinsics.checkNotNull(fragment3);
                        fragmentTransactionBeginTransaction.remove(fragment3);
                        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                    }
                }
                this.d = null;
            }
        } catch (IllegalArgumentException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.vsc.com3.tab3.liv48", "remfr", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            ALogger.e(this.c, e);
        } catch (IllegalStateException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.vsc.com3.tab3.liv48", "remfr", "java/lang/IllegalStateException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            ALogger.e(this.c, e2);
        } catch (NullPointerException e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.li.vsc.com3.tab3.liv48", "remfr", "java/lang/NullPointerException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
            ALogger.e(this.c, e3);
        } catch (Exception e4) {
            CatcherTrace.reportThrowable(e4, "c.b.a.li.vsc.com3.tab3.liv48", "remfr", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e(this.c, e4);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        ALogger.i(this.c, "onAttch");
        Fragment fragment = this.d;
        if (fragment != null) {
            uV(fragment);
        }
    }

    public final void uV(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        String str = this.c;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addFragment containerFragment = ");
        sb.append(getTag());
        ALogger.i(str, StringBuilderCache.release(sb));
        this.d = fragment;
        Intrinsics.checkNotNull(fragment);
        if (fragment.isAdded()) {
            Fragment fragment2 = this.d;
            Intrinsics.checkNotNull(fragment2);
            if (fragment2.getTag() != null) {
                String str2 = this.c;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("mChildFragment : isAdded = ");
                Fragment fragment3 = this.d;
                Intrinsics.checkNotNull(fragment3);
                sb2.append(fragment3.isAdded());
                sb2.append(" + tag = ");
                Fragment fragment4 = this.d;
                Intrinsics.checkNotNull(fragment4);
                sb2.append(fragment4.getTag());
                ALogger.i(str2, StringBuilderCache.release(sb2));
                return;
            }
        }
        try {
            FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
            Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
            Fragment fragment5 = this.d;
            if (fragment5 != null) {
                Intrinsics.checkNotNull(fragment5);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(getTag());
                sb3.append("_childlynx");
                fragmentTransactionBeginTransaction.replace(R.id._1ab_res_0x7f0ab1cf, fragment5, StringBuilderCache.release(sb3));
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            }
        } catch (IllegalArgumentException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.vsc.com3.tab3.liv48", "afr", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            ALogger.e(this.c, e);
        } catch (IllegalStateException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.vsc.com3.tab3.liv48", "afr", "java/lang/IllegalStateException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            ALogger.e(this.c, e2);
        } catch (NullPointerException e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.li.vsc.com3.tab3.liv48", "afr", "java/lang/NullPointerException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
            ALogger.e(this.c, e3);
        } catch (Exception e4) {
            CatcherTrace.reportThrowable(e4, "c.b.a.li.vsc.com3.tab3.liv48", "afr", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e(this.c, e4);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3faf, viewGroup, false);
        ViewGroup viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._1ab_res_0x7f0ab1cf);
        this.e = viewGroup2;
        if (this.f && viewGroup2 != null) {
            viewGroup2.setLayerType(2, null);
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
