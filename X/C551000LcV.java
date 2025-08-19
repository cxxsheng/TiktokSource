package X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LcV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C551000LcV extends C1351240l9r {
    public RelativeLayout T;
    public boolean U = true;
    public View V;

    @Override // X.C1351240l9r, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/detail/store/fragment/StoreDetailPageFragment";
    }

    @Override // X.C1351240l9r, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "StoreDetailPageFragment";
    }

    @Override // X.C1351240l9r, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) throws Throwable {
        RelativeLayout relativeLayout;
        Object objCreateFailure;
        List<Aweme> listLLLJL;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        if (!(view instanceof ViewGroup)) {
            return;
        }
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        if (layoutInflaterFrom != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d0b31, (ViewGroup) view, true);
        }
        this.T = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.y61);
        C0LMC c0lmc = this.u;
        int iIntValue = 0;
        if ((c0lmc == null || (listLLLJL = c0lmc.LLLJL()) == null || listLLLJL.size() <= 1) && (relativeLayout = this.T) != null) {
            relativeLayout.setVisibility(8);
        }
        try {
            int i = C14HE.LJIIL;
            C14HE c14he = C920003bv.LIZ;
            Context activity = getActivity();
            if (activity == null) {
                activity = getContext();
            }
            c14he.getClass();
            objCreateFailure = Integer.valueOf(C14HE.LJIIJ(activity));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.de.sto.fra.sto49", "gmaipagbothe", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        Integer num = (Integer) objCreateFailure;
        if (num != null) {
            iIntValue = num.intValue();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.y6y);
        this.V = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        double d = iIntValue;
        C1044620dBJ.LJJJLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, UnitUtils.dp2px(d));
        C1044620dBJ.LJJJLL(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.y60), UnitUtils.dp2px(d));
        C0LMC c0lmc2 = this.u;
        if (c0lmc2 != null) {
            c0lmc2.U = new InterfaceC545910LMk() { // from class: X.0LcW
                @Override // X.InterfaceC545910LMk
                public final void LIZ(int i2) {
                    C0LMC c0lmc3;
                    List<Aweme> listLLLJL2;
                    C551000LcV c551000LcV = this.LIZ;
                    if (i2 == 1 && c551000LcV.U && (c0lmc3 = c551000LcV.u) != null && (listLLLJL2 = c0lmc3.LLLJL()) != null && listLLLJL2.size() > 1) {
                        RelativeLayout relativeLayout2 = c551000LcV.T;
                        if (relativeLayout2 != null) {
                            relativeLayout2.setVisibility(0);
                        }
                    } else {
                        RelativeLayout relativeLayout3 = c551000LcV.T;
                        if (relativeLayout3 != null) {
                            relativeLayout3.setVisibility(8);
                        }
                    }
                    c551000LcV.U = false;
                }
            };
        }
    }
}
