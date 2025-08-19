package X;

import Y.ACListenerS40S0100000_2;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.challenge.model.ChallengeDetailParam;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.topic.vm.TopicDetailViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kbJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public abstract class AbstractC1329820kbJ implements ByteXGenericLifecycleObserver {
    public final ViewGroup a;
    public final TopicDetailViewModel b;

    public abstract void LIZ();

    public abstract void LIZIZ();

    public abstract void LJFF(ViewGroup viewGroup);

    public abstract void LJI();

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_CREATE) {
            onCreate();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        LJI();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public final void onCreate() {
        LJFF(this.a);
        LIZIZ();
    }

    public final Challenge LIZJ() {
        NextLiveData<Challenge> nextLiveDataYk1;
        TopicDetailViewModel topicDetailViewModel = this.b;
        if (topicDetailViewModel != null && (nextLiveDataYk1 = topicDetailViewModel.Yk1()) != null) {
            return nextLiveDataYk1.getValue();
        }
        return null;
    }

    public final ChallengeDetailParam LIZLLL() {
        NextLiveData<ChallengeDetailParam> nextLiveDataZk1;
        TopicDetailViewModel topicDetailViewModel = this.b;
        if (topicDetailViewModel != null && (nextLiveDataZk1 = topicDetailViewModel.Zk1()) != null) {
            return nextLiveDataZk1.getValue();
        }
        return null;
    }

    public AbstractC1329820kbJ(ViewGroup viewGroup, FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.a = viewGroup;
        this.b = C900420ZDx.LIZ(activity);
    }

    public static void LJ(View view, Function1 block) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(block, (Function1<? super View, Unit>) 4340));
    }
}
