package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.discover.mixfeed.components.video.viewmodel.PauseActionType;
import com.ss.android.ugc.aweme.discover.mixfeed.components.video.viewmodel.PlayActionType;
import com.ss.android.ugc.aweme.discover.mixfeed.components.video.viewmodel.VideoPlayState;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XsV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C866680XsV extends C861450Xk4 {
    public final C1184770gpM<C866710XsY> a = new C1184770gpM<>();
    public final C1184770gpM<VideoPlayState> b = new C1184770gpM<>();
    public final QLiveData<C866650XsS> c = new QLiveData<>();
    public final QLiveData<C871930Y2i> d = new QLiveData<>();
    public final QLiveData<C868300Xv7> e = new QLiveData<>();
    public final QLiveData<C868290Xv6> f = new QLiveData<>();
    public final QLiveData<PlayerEvent> g = new QLiveData<>();
    public final QLiveData<C868280Xv5> h = new QLiveData<>();
    public final QLiveData<C868240Xv1> i = new QLiveData<>();
    public final QLiveData<C868230Xv0> j = new QLiveData<>();
    public final QLiveData<C868250Xv2> k = new QLiveData<>();
    public final QLiveData<C868260Xv3> l = new QLiveData<>();

    /* renamed from: m, reason: collision with root package name */
    public final QLiveData<C868270Xv4> f2473m = new QLiveData<>();
    public final QLiveData<C866740Xsb> n = new QLiveData<>();
    public final QLiveData<C866090XrY> o = new QLiveData<>();
    public final QLiveData<C870950XzO> p = new QLiveData<>();
    public final QLiveData<C866670XsU> q = new QLiveData<>();
    public final QLiveData<C868210Xuy> r = new QLiveData<>();
    public final C1184770gpM<Boolean> s;

    /* renamed from: t, reason: collision with root package name */
    public PauseActionType f2474t;
    public long u;

    public C866680XsV() {
        C1184770gpM<Boolean> c1184770gpM = new C1184770gpM<>();
        c1184770gpM.setValue(Boolean.TRUE);
        this.s = c1184770gpM;
    }

    public final void Yk1(PauseActionType actionType) {
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        this.f2474t = actionType;
        this.a.postValue(new C866690XsW(actionType));
    }

    public final void Zk1(PlayActionType actionType) {
        PauseActionType pauseActionType;
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        if (actionType == PlayActionType.AUTO_PLAY && (pauseActionType = this.f2474t) != PauseActionType.FORCE_PAUSE && pauseActionType != PauseActionType.MANUAL_PAUSE) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("can not auto play, pauseActionType=");
            sb.append(this.f2474t);
            C868200Xux.LIZ("VIDEO", StringBuilderCache.release(sb));
            return;
        }
        this.a.postValue(new C866700XsX(actionType));
    }
}
