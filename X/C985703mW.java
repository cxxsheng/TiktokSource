package X;

import android.content.ComponentCallbacks2;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeed;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.xiaomi.camera.sdk.BuildConfig;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.03mW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C985703mW extends AbstractC1025460cgP {
    public final InterfaceC972203kL b;
    public Aweme c;

    @Override // X.AbstractC1025460cgP
    public final void LIZJ() {
        EventBusWrapper.unregister(this);
    }

    @Override // X.AbstractC1025460cgP
    public final void LIZ() {
        InterfaceC986203mb interfaceC986203mbLIZIZ;
        MutableLiveData mutableLiveDataGO;
        EventBusWrapper.register(this);
        Fragment fragment = this.b.getFragment();
        if ((fragment instanceof LifecycleOwner) && fragment != null && (interfaceC986203mbLIZIZ = this.b.LIZIZ()) != null && (mutableLiveDataGO = interfaceC986203mbLIZIZ.gO()) != null) {
            mutableLiveDataGO.observe(fragment, new C850403Dv(new ALambdaS885S0100000_1(this, BuildConfig.VERSION_CODE)));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C985703mW(InterfaceC972203kL context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = context;
    }

    @Subscribe
    public final void onStoryFlowPublishEvent(C985803mX event) {
        LifecycleOwner lifecycleOwner;
        Intrinsics.checkNotNullParameter(event, "event");
        ComponentCallbacks2 mainActivity = ActivityStack.getMainActivity();
        if ((mainActivity instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) mainActivity) != null) {
            C788130Up6.LIZ.getClass();
            C1BSN c1bsn = (C1BSN) C788130Up6.LJFF(C1BSN.class, lifecycleOwner);
            if (c1bsn != null) {
                c1bsn.rE0(event.LIZIZ, "story_flow_publish_finish");
            }
            InterfaceC986203mb interfaceC986203mbLIZIZ = this.b.LIZIZ();
            if (interfaceC986203mbLIZIZ != null) {
                interfaceC986203mbLIZIZ.FI(0);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v18, types: [T, kotlin.Unit] */
    @Subscribe
    public final void onVideoPublishEvent(C21629419e5 event) {
        Fragment fragment;
        FragmentActivity activity;
        InterfaceC1025030cfi interfaceC1025030cfiLIZIZ;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ == 15 && (fragment = this.b.getFragment()) != null && (activity = fragment.getActivity()) != null) {
            C788130Up6.LIZ.getClass();
            C1BSN c1bsn = (C1BSN) C788130Up6.LJFF(C1BSN.class, activity);
            if (c1bsn != null && c1bsn.isHasLandedToFamiliarAfterPublish()) {
                IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
                Object obj = event.LIZIZ;
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.model.Aweme");
                Aweme awemeLLIIIZ = iAwemeServiceLJIJI.LLIIIZ((Aweme) obj);
                if (awemeLLIIIZ != null && !PrivacyPermissionService.LIZIZ.LIZ(awemeLLIIIZ) && !Intrinsics.areEqual(this.c, awemeLLIIIZ)) {
                    this.c = awemeLLIIIZ;
                    EventBusWrapper.post(new C985903mY());
                    InterfaceC986203mb interfaceC986203mbLIZIZ = this.b.LIZIZ();
                    if (interfaceC986203mbLIZIZ != null) {
                        FamiliarFeed familiarFeed = new FamiliarFeed();
                        familiarFeed.setAweme(awemeLLIIIZ);
                        familiarFeed.setFeedType(1);
                        interfaceC986203mbLIZIZ.R80(0, familiarFeed);
                    }
                    Video video = awemeLLIIIZ.getVideo();
                    if (((video != null && video.getDuration() > 5000) || awemeLLIIIZ.getAwemeType() == 68) && (interfaceC1025030cfiLIZIZ = C1025110cfq.LIZIZ()) != null) {
                        interfaceC1025030cfiLIZIZ.B40(awemeLLIIIZ.getAid());
                    }
                    CallScope callScope = new CallScope();
                    AwemePaasTargetUtilsKt.getCurrentAppTarget();
                    if (!callScope.getHasMatched()) {
                        callScope.getCallResult().value = Unit.INSTANCE;
                    }
                    callScope.getCallResult();
                }
            }
        }
    }
}
