package X;

import Y.AActionS602S0100000_43;
import Y.AObjectS180S0100000_43;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.revlink.impl.multianchor.constants.PlayMode;
import com.bytedance.android.livesdk.link.model.IMultiTeamInfo;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import io.reactivex.disposables.CompositeDisposable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16n1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20920416n1 extends C1627510sLS {
    public final LiveData<AbstractC20896216j7> b;
    public final CompositeDisposable c;
    public final NextLiveData<PlayMode> d;
    public final NextLiveData e;
    public final C268150AWc f;
    public Map<String, Long> g;
    public final AObjectS180S0100000_43 h;

    public C20920416n1(MutableLiveData pkSideEffect) {
        Intrinsics.checkNotNullParameter(pkSideEffect, "pkSideEffect");
        this.b = pkSideEffect;
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.c = compositeDisposable;
        NextLiveData<PlayMode> nextLiveData = new NextLiveData<>();
        this.d = nextLiveData;
        this.e = nextLiveData;
        this.f = C268150AWc.LIZ;
        AObjectS180S0100000_43 aObjectS180S0100000_43 = new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 114);
        this.h = aObjectS180S0100000_43;
        pkSideEffect.observeForever(aObjectS180S0100000_43);
        DisposableKt.bind(Yk1().subscribe(new AActionS602S0100000_43(this, 34)), compositeDisposable);
    }

    public final void Zk1(Map<Long, ? extends IMultiTeamInfo> map) {
        if (map != null && (!map.isEmpty())) {
            this.f.getClass();
            this.g = C268150AWc.LIZIZ(map);
            this.d.setValue(PlayMode.TEAM_PK);
            return;
        }
        this.d.setValue(PlayMode.PERSONAL_PK);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updatePkMode to ");
        sb.append(this.e.getValue());
        sb.append(", userIdToTeamId=");
        sb.append(this.g);
        C21223317um.LJ("ttlive_PkBaseModeDataContext", StringBuilderCache.release(sb), null);
    }
}
