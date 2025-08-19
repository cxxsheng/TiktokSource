package X;

import Y.ARunnableS8S0100100_23;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.feed.controller.FeedVolumeMocHelper;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.MobEventParamsKey;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.metrics.StayTimeEvent;
import com.ss.android.ugc.aweme.service.MainActivityTabServiceImpl;

/* renamed from: X.1B2O, reason: invalid class name */
/* loaded from: classes42.dex */
public abstract class C1B2O extends AmeBaseFragment implements InterfaceC1026410chw, InterfaceC21632519ea {
    public static final /* synthetic */ int k = 0;
    public long c = -1;
    public String d;
    public int e;
    public String f;
    public String g;
    public String h;
    public String j;

    public boolean Ts(boolean z) {
        return false;
    }

    public String getEnterFrom() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/feed/ui/FeedFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "FeedFragment";
    }

    public void handlePauseP(C1690660tzJ c1690660tzJ) {
    }

    public void handleResumeP(C1690660tzJ c1690660tzJ) {
    }

    public abstract boolean nf(boolean z);

    public boolean uV() {
        return true;
    }

    public void wV(long j) {
    }

    public String getEventType() {
        return this.d;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        AV();
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        zV();
    }

    public void AV() {
        if (getUserVisibleHint() && this.c != -1) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.c;
            if (jCurrentTimeMillis > 0) {
                if ("nearby".equals(this.d)) {
                    this.d = "homepage_fresh";
                }
                Worker.postWorker(new ARunnableS8S0100100_23(this, jCurrentTimeMillis, 0));
            }
            this.c = -1L;
        }
    }

    public void xV() {
        Object obj;
        if (!getUserVisibleHint() || !(getActivity() instanceof IMainActivity) || (obj = (IMainActivity) getActivity()) == null) {
            return;
        }
        C1318760kJT.Yk1(ViewModelProviders.of((FragmentActivity) obj), (LifecycleOwner) obj);
    }

    public void zV() {
        if (getUserVisibleHint() && (getActivity() instanceof IMainActivity) && this.c == -1 && MainActivityTabServiceImpl.LJI().LIZLLL(getActivity())) {
            this.c = System.currentTimeMillis();
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
    }

    public void handlePageStop(boolean z) {
        AV();
        String str = FeedVolumeMocHelper.LIZ;
        FeedVolumeMocHelper.LJII(getEventType(), false);
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        if (z) {
            zV();
        } else {
            AV();
        }
    }

    public void handlePageResume(boolean z) {
        zV();
        String eventType = getEventType();
        if (!TextUtils.isEmpty(eventType)) {
            C2265801Dfb.LIZ(eventType);
            String str = FeedVolumeMocHelper.LIZ;
            FeedVolumeMocHelper.LJII(eventType, true);
        }
    }

    public void initArguments(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        this.e = bundle.getInt("com.ss.android.ugc.aweme.intent.extra.FEED_TYPE", 0);
        this.d = bundle.getString("com.ss.android.ugc.aweme.intent.extra.EVENT_TYPE", "homepage_hot");
        bundle.getString("extra_follow_type", "extra_follow_type_follow");
        this.f = bundle.getString("com.ss.android.ugc.aweme.intent.extra.EXTRA_ACTIVITY_TAB_NAME", "");
        this.g = bundle.getString("com.ss.android.ugc.aweme.intent.extra.EXTRA_ACTIVITY_TAB_TYPE", "");
        this.h = bundle.getString("com.ss.android.ugc.aweme.intent.extra.EXTRA_ACTIVITY_ID", "");
    }

    public void vV(long j) {
        StayTimeEvent stayTimeEvent = new StayTimeEvent();
        stayTimeEvent.LJJJJZ = String.valueOf(j);
        stayTimeEvent.LIZJ = this.d;
        stayTimeEvent.LJJLI = this.f;
        stayTimeEvent.LJJLIIIJ = this.h;
        stayTimeEvent.LJJLIIIIJ = this.g;
        if (C20191713sm.LIZJ()) {
            stayTimeEvent.LJJLIIIJILLIZJL = C20191713sm.LIZ;
            stayTimeEvent.LJJLIIIJJI = MobEventParamsKey.EnterMethod.getValue();
            stayTimeEvent.LJJLIIIJJIZ = C20191713sm.LIZJ;
        }
        stayTimeEvent.post();
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        initArguments(getArguments());
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return super.onCreateView(layoutInflater, viewGroup, bundle);
    }
}
