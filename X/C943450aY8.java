package X;

import android.app.Activity;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.react.bridge.ReadableMap;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.live.vs.Episode;
import com.ss.android.ugc.aweme.feed.model.live.vs.EpisodePaidInfo;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aY8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C943450aY8 extends FrameLayout implements InterfaceC20185713ro {
    public AbstractC942050aVs a;
    public C943470aYA b;
    public Object c;
    public boolean d;
    public boolean e;
    public final Map<String, Object> f;

    @Override // X.InterfaceC20185713ro
    public final void LIZ() {
        AbstractC942050aVs abstractC942050aVs;
        if (this.c != null && (abstractC942050aVs = this.a) != null) {
            abstractC942050aVs.LIZ();
        }
    }

    @Override // X.InterfaceC20185713ro
    public ISimPlayer getPlayer() {
        AbstractC942050aVs abstractC942050aVs = this.a;
        if (abstractC942050aVs != null) {
            return abstractC942050aVs.getPlayer();
        }
        return null;
    }

    public final void LIZJ() {
        if (!this.d) {
            AbstractC942050aVs abstractC942050aVs = this.a;
            if (abstractC942050aVs != null) {
                abstractC942050aVs.LIZJ(this.c, this, this.f);
            }
            this.d = true;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        Aweme aweme;
        Episode episode;
        EpisodePaidInfo episodePaidInfo;
        Room room;
        Window window;
        super.onDetachedFromWindow();
        Object obj = this.c;
        if (obj instanceof Aweme) {
            aweme = (Aweme) obj;
        } else {
            aweme = null;
        }
        if (aweme == null || !C1693080u3D.LIZLLL(aweme)) {
            Object obj2 = this.c;
            if (!(obj2 instanceof Room) || (room = (Room) obj2) == null || !room.isPaidLive()) {
                Object obj3 = this.c;
                if (!(obj3 instanceof Episode) || (episode = (Episode) obj3) == null || (episodePaidInfo = episode.paidInfo) == null || !Intrinsics.areEqual(episodePaidInfo.isPaidEpisode(), Boolean.TRUE)) {
                    return;
                }
            }
        }
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if ((currentActivity instanceof FragmentActivity) && currentActivity != null && (window = currentActivity.getWindow()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 8192);
        }
    }

    public final void setEventChangeListener(C943470aYA c943470aYA) {
        if (c943470aYA != null) {
            this.b = c943470aYA;
            AbstractC942050aVs abstractC942050aVs = this.a;
            if (abstractC942050aVs != null) {
                abstractC942050aVs.a = c943470aYA;
            }
        }
    }

    public final void setLogExtra(ReadableMap logExtra) {
        Intrinsics.checkNotNullParameter(logExtra, "logExtra");
        Map<String, Object> map = this.f;
        if (map != null) {
            map.put("log-extra", logExtra);
        }
    }

    public final void setObjectFit(String objectFit) {
        Intrinsics.checkNotNullParameter(objectFit, "objectFit");
        Map<String, Object> map = this.f;
        if (map != null) {
            map.put("object-fit", objectFit);
        }
    }

    public final void setPoster(String poster) {
        Intrinsics.checkNotNullParameter(poster, "poster");
        Map<String, Object> map = this.f;
        if (map != null) {
            map.put("poster", poster);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C943450aY8(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f = new LinkedHashMap();
    }

    public final void LIZIZ(Object playerData) {
        Intrinsics.checkNotNullParameter(playerData, "playerData");
        setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        this.c = playerData;
        AbstractC942050aVs abstractC942050aVsLIZ = C942070aVu.LIZ(playerData, this);
        this.a = abstractC942050aVsLIZ;
        C943470aYA c943470aYA = this.b;
        if (c943470aYA != null && abstractC942050aVsLIZ != null) {
            abstractC942050aVsLIZ.a = c943470aYA;
        }
        if (this.d) {
            LIZJ();
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lv.th.new5.pl.con.EntMixPlayerForLynx", "com_ss_android_ugc_aweme_lvideo_theater_newui_player_container_EntMixPlayerForLynx_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View changedView, int i) {
        Episode episode;
        EpisodePaidInfo episodePaidInfo;
        Room room;
        Window window;
        Aweme aweme;
        Episode episode2;
        EpisodePaidInfo episodePaidInfo2;
        Room room2;
        Window window2;
        Aweme aweme2;
        Intrinsics.checkNotNullParameter(changedView, "changedView");
        super.onVisibilityChanged(changedView, i);
        if (i == 0 && this.e) {
            LIZJ();
            Object obj = this.c;
            if (!(obj instanceof Aweme) || (aweme2 = (Aweme) obj) == null || !C1693080u3D.LIZLLL(aweme2)) {
                Object obj2 = this.c;
                if (!(obj2 instanceof Room) || (room2 = (Room) obj2) == null || !room2.isPaidLive()) {
                    Object obj3 = this.c;
                    if (!(obj3 instanceof Episode) || (episode2 = (Episode) obj3) == null || (episodePaidInfo2 = episode2.paidInfo) == null || !Intrinsics.areEqual(episodePaidInfo2.isPaidEpisode(), Boolean.TRUE)) {
                        return;
                    }
                }
            }
            Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
            if ((currentActivity instanceof FragmentActivity) && currentActivity != null && (window2 = currentActivity.getWindow()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setFlags(window2, 8192, 8192);
                return;
            }
            return;
        }
        this.e = this.d;
        this.d = false;
        AbstractC942050aVs abstractC942050aVs = this.a;
        if (abstractC942050aVs != null) {
            abstractC942050aVs.pause();
        }
        Object obj4 = this.c;
        if (!(obj4 instanceof Aweme) || (aweme = (Aweme) obj4) == null || !C1693080u3D.LIZLLL(aweme)) {
            Object obj5 = this.c;
            if (!(obj5 instanceof Room) || (room = (Room) obj5) == null || !room.isPaidLive()) {
                Object obj6 = this.c;
                if (!(obj6 instanceof Episode) || (episode = (Episode) obj6) == null || (episodePaidInfo = episode.paidInfo) == null || !Intrinsics.areEqual(episodePaidInfo.isPaidEpisode(), Boolean.TRUE)) {
                    return;
                }
            }
        }
        Activity currentActivity2 = AppMonitor.INSTANCE.getCurrentActivity();
        if (!(currentActivity2 instanceof FragmentActivity) || currentActivity2 == null || (window = currentActivity2.getWindow()) == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 8192);
    }
}
