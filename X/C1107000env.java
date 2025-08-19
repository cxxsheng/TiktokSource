package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.ui.seekbar.PlayerControllerVideoStatusEvent;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.0env, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1107000env extends AbstractC806900VeH<C1102740eh3> implements C0UN5, ByteXGenericLifecycleObserver {
    public final String c;
    public String d;
    public boolean e;
    public boolean f;
    public boolean g;
    public final ConcurrentHashMap<String, Boolean> h;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        } else if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
        LIZ(new C1102740eh3(false, null, null, false, 12));
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        String str = this.c;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onResume: plying=true， isFirstResume=");
        sb.append(this.g);
        campaignLogger.i(str, StringBuilderCache.release(sb));
        if (this.g) {
            this.g = false;
        } else {
            LIZ(new C1102740eh3(true, null, null, true, 4));
        }
    }

    @Override // X.C0UN5
    public final boolean LIZIZ(String str) {
        ConcurrentHashMap<String, Boolean> concurrentHashMap = this.h;
        if (str == null) {
            str = "";
        }
        return Intrinsics.areEqual(concurrentHashMap.get(str), Boolean.TRUE);
    }

    @Subscribe
    public final void onPlayingEvent(C1107050eo0 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ) {
            CampaignLogger.INSTANCE.i(this.c, "onPlayingEvent: playing");
            LIZ(new C1102740eh3(true, this.d, null, false, 12));
        } else {
            CampaignLogger.INSTANCE.i(this.c, "onPlayingEvent: not playing");
            LIZ(new C1102740eh3(false, this.d, null, false, 12));
        }
    }

    @Subscribe
    public final void onTryPlayEvent(C960930b0K event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ) {
            this.f = false;
            LIZ(new C1102740eh3(true, null, null, false, 12));
        } else {
            this.f = true;
            LIZ(new C1102740eh3(false, null, null, false, 12));
        }
    }

    public C1107000env(FragmentActivity fragmentActivity) {
        C1104270ejW c1104270ejW;
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        this.c = "PlayerStatusLiveData";
        C1039703vE.LIZ.getClass();
        Object obj = C1039703vE.LIZIZ.get(Reflection.getOrCreateKotlinClass(InterfaceC1107040enz.class));
        if (obj == null) {
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("inject not found: ");
            sb.append(Reflection.getOrCreateKotlinClass(InterfaceC1107040enz.class).getQualifiedName());
            campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb));
        }
        String str = null;
        InterfaceC1103330ei0 interfaceC1103330ei0 = (InterfaceC1103330ei0) (obj instanceof InterfaceC1107040enz ? obj : null);
        if (interfaceC1103330ei0 != null && (c1104270ejW = (C1104270ejW) interfaceC1103330ei0.getValue()) != null) {
            str = c1104270ejW.LIZ;
        }
        this.d = str;
        this.e = true;
        this.g = true;
        this.h = new ConcurrentHashMap<>();
        fragmentActivity.getLifecycle().addObserver(this);
    }

    @Subscribe
    public final void onPlayerControllerVideoStatusEvent(PlayerControllerVideoStatusEvent event) {
        String aid;
        Intrinsics.checkNotNullParameter(event, "event");
        Aweme aweme = event.LIZ;
        if (aweme != null && (aid = aweme.getAid()) != null) {
            int i = event.LIZJ;
            if (i != 1) {
                if (i == 2) {
                    this.e = true;
                    LIZ(new C1102740eh3(true, aid, null, false, 12));
                }
            } else {
                this.e = false;
                LIZ(new C1102740eh3(false, aid, null, false, 12));
            }
            this.d = aid;
            return;
        }
        CampaignLogger.INSTANCE.i(this.c, "PlayerStatusLiveData onPlayerControllerVideoStatusEvent: id is null");
        LIZ(new C1102740eh3(this.e, null, null, false, 12));
    }

    @Subscribe
    public final void onVideoPlayerStatus(C871930Y2i event) {
        Intrinsics.checkNotNullParameter(event, "event");
        String str = event.LJFF;
        if (str == null) {
            CampaignLogger.INSTANCE.w(this.c, "PlayerStatusLiveData onVideoPlayerStatus: id == null");
            LIZ(new C1102740eh3(false, null, null, false, 12));
            return;
        }
        this.d = str;
        int i = event.LIZJ;
        if (i != 5) {
            if (i != 6 && i != 7) {
                if (this.f) {
                    this.f = false;
                    return;
                }
                return;
            }
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            String str2 = this.c;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("PlayerStatusLiveData onVideoPlayerStatus: complete, playing=");
            sb.append(this.e);
            sb.append(", isPause=");
            sb.append(this.f);
            sb.append(", aid=");
            sb.append(str);
            campaignLogger.i(str2, StringBuilderCache.release(sb));
            this.h.put(str, Boolean.TRUE);
            LIZ(new C1102740eh3(!this.f, str, "complete", false, 8));
            return;
        }
        CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
        String str3 = this.c;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("PlayerStatusLiveData onVideoPlayerStatus: renderFirst, playing=");
        sb2.append(this.e);
        sb2.append(", isPause=");
        sb2.append(this.f);
        campaignLogger2.i(str3, StringBuilderCache.release(sb2));
        LIZ(new C1102740eh3(!this.f, str, null, false, 12));
    }
}
