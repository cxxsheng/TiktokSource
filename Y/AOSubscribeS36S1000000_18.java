package Y;

import X.C1340590ksg;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.initializer.AVServiceProxyImpl;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class AOSubscribeS36S1000000_18 implements ObservableOnSubscribe {
    public final int $t;
    public String s0;

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter<Aweme> observableEmitter) {
        switch (this.$t) {
            case 0:
                subscribe$0(this, observableEmitter);
                break;
            case 1:
                subscribe$1(this, observableEmitter);
                break;
        }
    }

    public AOSubscribeS36S1000000_18(String str, int i) {
        this.$t = i;
        this.s0 = str;
    }

    public static final void subscribe$0(AOSubscribeS36S1000000_18 aOSubscribeS36S1000000_18, ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        try {
            Aweme awemeLIZIZ = ((C1340590ksg) AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).getMainAwemeService()).LIZIZ(aOSubscribeS36S1000000_18.s0, "");
            if (awemeLIZIZ != null) {
                it.onNext(awemeLIZIZ);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.cha80.ChangeBanMusicPublishHelper$updateAweme$disposeable$1", "sub1", "java/lang/Exception", ProfileManager.VERSION);
            it.onError(e);
        }
    }

    public static final void subscribe$1(AOSubscribeS36S1000000_18 aOSubscribeS36S1000000_18, ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        try {
            Aweme awemeLIZIZ = ((C1340590ksg) AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).getMainAwemeService()).LIZIZ(aOSubscribeS36S1000000_18.s0, "");
            if (awemeLIZIZ != null) {
                it.onNext(awemeLIZIZ);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.ChangeBanMusicFailedPopView$updateAweme$1$disposeable$1", "sub1", "java/lang/Exception", ProfileManager.VERSION);
            it.onError(e);
        }
    }
}
