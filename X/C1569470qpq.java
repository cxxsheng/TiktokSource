package X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.rifle.Rifle;
import com.bytedance.ies.android.rifle.initializer.bridge.EventType;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.SifAdSdkServiceImpl;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.Triple;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0qpq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public class C1569470qpq extends Fragment implements SceneInterface {
    public boolean c;
    public InterfaceC1569600qq3 d;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/profile/page/delegate/ProfilePageDelegateAd$AdProfileShellFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ProfilePageDelegateAd$AdProfileShellFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() throws JSONException, NoSuchMethodException, SecurityException {
        C1569590qq2 c1569590qq2;
        C1569460qpp c1569460qpp;
        C676850Qa0 c676850Qa0;
        MutableLiveData<Triple<Boolean, Double, String>> mutableLiveData;
        C1569470qpq c1569470qpq;
        super.onResume();
        InterfaceC1569600qq3 interfaceC1569600qq3 = this.d;
        if (interfaceC1569600qq3 != null && (c676850Qa0 = (c1569460qpp = (c1569590qq2 = (C1569590qq2) interfaceC1569600qq3).LIZ).LJIIL) != null && (mutableLiveData = c676850Qa0.a) != null && (c1569470qpq = c1569460qpp.LJI) != null) {
            mutableLiveData.observe(c1569470qpq.getActivity(), c1569590qq2.LIZ.LJIJ);
        }
        if (!this.c) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.accumulate("eventName", "show");
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.pag.del.pro69", "ores3", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        Rifle.getInstance().dispatchEvent(EventType.BROADCAST, new C1543970qAi(jSONObject, true));
        SifAdSdkServiceImpl.LJIIJJI().LJIIIIZZ(com.bytedance.android.ad.bridges.event.EventType.BROADCAST, new C1513180pN3(jSONObject));
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() throws JSONException, NoSuchMethodException, SecurityException {
        super.onPause();
        super.onStop();
        InterfaceC1569600qq3 interfaceC1569600qq3 = this.d;
        if (interfaceC1569600qq3 != null) {
            ((C1569590qq2) interfaceC1569600qq3).LIZ.LJIL();
        }
        if (!this.c) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.accumulate("eventName", "hide");
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.pag.del.pro69", "osto", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        Rifle.getInstance().dispatchEvent(EventType.BROADCAST, new C1543970qAi(jSONObject, true));
        SifAdSdkServiceImpl.LJIIJJI().LJIIIIZZ(com.bytedance.android.ad.bridges.event.EventType.BROADCAST, new C1513180pN3(jSONObject));
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        this.c = z;
    }

    public final void uV(Fragment fragment) {
        try {
            FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.replace(R.id.u0f, fragment);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.pag.del.pro69", "repfr", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(e);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        FrameLayout frameLayout = new FrameLayout(layoutInflater.getContext());
        frameLayout.setId(R.id.u0f);
        SceneContextHookUtil.setViewInvokePoint(frameLayout, "com.ss.android.ugc.aweme.profile.page.delegate.ProfilePageDelegateAd$AdProfileShellFragment.onCreateView()");
        return frameLayout;
    }
}
