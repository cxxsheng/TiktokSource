package X;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.MessagesFragment3;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yXz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1865920yXz extends C1865950yY2 implements InterfaceC1866060yYD {
    public static final /* synthetic */ int f = 0;
    public boolean e;

    @Override // X.C1865950yY2, X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/sdk/module/session/rips/MessagesFragment3Wrapper";
    }

    @Override // X.C1865950yY2, X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "MessagesFragment3Wrapper";
    }

    @Override // X.InterfaceC1866060yYD
    public final void lI() {
        this.e = true;
    }

    @Override // X.InterfaceC1866060yYD
    public final void Ow() {
        MessagesFragment3 messagesFragment3IV = IV();
        if (messagesFragment3IV != null) {
            messagesFragment3IV.Ow();
        }
    }

    @Override // X.InterfaceC1866060yYD
    public final void pn() {
        MessagesFragment3 messagesFragment3IV = IV();
        if (messagesFragment3IV != null) {
            messagesFragment3IV.pn();
        }
    }

    @Override // X.InterfaceC1866060yYD
    public final void rP() {
        MessagesFragment3 messagesFragment3IV = IV();
        if (messagesFragment3IV != null) {
            messagesFragment3IV.rP();
        }
    }

    public final MessagesFragment3 IV() {
        Fragment fragmentFindFragmentByTag = getParentFragmentManager().findFragmentByTag("message_fragment3_real");
        if (fragmentFindFragmentByTag instanceof MessagesFragment3) {
            return (MessagesFragment3) fragmentFindFragmentByTag;
        }
        return null;
    }

    @Override // X.InterfaceC1866060yYD
    public final void HA(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
    }

    @Override // X.InterfaceC1866060yYD
    public final void WC(boolean z) {
        MessagesFragment3 messagesFragment3IV = IV();
        if (messagesFragment3IV != null) {
            messagesFragment3IV.WC(z);
        }
    }

    @Override // X.InterfaceC1866060yYD
    public final void lg(String messageTabName) {
        Intrinsics.checkNotNullParameter(messageTabName, "messageTabName");
        MessagesFragment3 messagesFragment3IV = IV();
        if (messagesFragment3IV != null) {
            messagesFragment3IV.lg(messageTabName);
        }
    }

    @Override // X.C1865950yY2, X.AbstractC1866010yY8, androidx.fragment.app.Fragment
    public final void onHiddenChanged(boolean z) {
        MessagesFragment3 messagesFragment3IV = IV();
        if (messagesFragment3IV != null) {
            messagesFragment3IV.onHiddenChanged(z);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        MessagesFragment3 messagesFragment3 = new MessagesFragment3();
        messagesFragment3.h = this.e;
        FragmentManager parentFragmentManager = getParentFragmentManager();
        Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "getParentFragmentManager(...)");
        FragmentTransaction fragmentTransactionBeginTransaction = parentFragmentManager.beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        try {
            fragmentTransactionBeginTransaction.replace(R.id.message_fragment3_container, messagesFragment3, "message_fragment3_real");
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.mod.ses.ri.mes31", "ovcr", "java/lang/Exception", ProfileManager.VERSION);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.message_fragment3_container);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("no view found for id, container: ");
            sb.append(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            IMLog.LIZJ(StringBuilderCache.release(sb));
            C559630LqQ.LJI(e, false, false, 14);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "fragment");
        super.onActivityResult(i, i2, intent);
        MessagesFragment3 messagesFragment3IV = IV();
        if (messagesFragment3IV != null) {
            messagesFragment3IV.onActivityResult(i, i2, intent);
        }
        SceneContextTracker.pop(zPush);
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        IMModuleTag iMModuleTag = IMModuleTag.SERVICE_CONTAINER;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MessagesFragment3Wrapper onCreate,MESSSAGE_FRAGMENT3_CONTAINER_ID = ");
        sb.append(R.id.message_fragment3_container);
        sb.append(' ');
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1bff, viewGroup, false);
    }
}
