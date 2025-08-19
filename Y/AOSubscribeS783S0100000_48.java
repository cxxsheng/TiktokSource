package Y;

import X.C1759310vm2;
import X.C19895512m6;
import X.C2244201Clr;
import X.C2244211Cls;
import X.C2263111DbG;
import androidx.core.util.Pair;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.api.FeedActionApi;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public class AOSubscribeS783S0100000_48 implements ObservableOnSubscribe {
    public final int $t;
    public Object l0;

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter<C1759310vm2> observableEmitter) {
        switch (this.$t) {
            case 0:
                subscribe$0(this, observableEmitter);
                break;
            case 1:
                subscribe$1(this, observableEmitter);
                break;
            case 2:
                subscribe$2(this, observableEmitter);
                break;
        }
    }

    public AOSubscribeS783S0100000_48(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void subscribe$0(AOSubscribeS783S0100000_48 aOSubscribeS783S0100000_48, ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((C2244201Clr) aOSubscribeS783S0100000_48.l0).LIZ = new C2244211Cls(it);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void subscribe$1(AOSubscribeS783S0100000_48 aOSubscribeS783S0100000_48, ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        try {
            C2263111DbG c2263111DbG = (C2263111DbG) aOSubscribeS783S0100000_48.l0;
            Pair pairLIZJ = FeedActionApi.LIZJ(c2263111DbG.LIZIZ, c2263111DbG.LIZJ, c2263111DbG.LIZ, c2263111DbG.LIZLLL);
            F f = pairLIZJ.first;
            Intrinsics.checkNotNull(f);
            S s = pairLIZJ.second;
            Intrinsics.checkNotNull(s);
            emitter.onNext(new C19895512m6((String) f, ((Number) s).intValue()));
            emitter.onComplete();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.tab.api.PostAwemeRepo$diggItem$1", "sub1", "java/lang/Exception", ProfileManager.VERSION);
            emitter.onError(e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void subscribe$2(AOSubscribeS783S0100000_48 aOSubscribeS783S0100000_48, ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        try {
            C2263111DbG c2263111DbG = (C2263111DbG) aOSubscribeS783S0100000_48.l0;
            Pair pairLIZJ = FeedActionApi.LIZJ(c2263111DbG.LIZIZ, c2263111DbG.LIZJ, c2263111DbG.LIZ, c2263111DbG.LIZLLL);
            F f = pairLIZJ.first;
            Intrinsics.checkNotNull(f);
            S s = pairLIZJ.second;
            Intrinsics.checkNotNull(s);
            emitter.onNext(new C19895512m6((String) f, ((Number) s).intValue()));
            emitter.onComplete();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.tab2.col2.CollectAwemeModel$diggItem$1", "sub1", "java/lang/Exception", ProfileManager.VERSION);
            emitter.onError(e);
        }
    }
}
