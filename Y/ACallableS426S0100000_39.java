package Y;

import android.view.ViewParent;
import com.bytedance.article.common.monitor.stack.ExceptionMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ad_xplayer_impl.AdXGroundContainer;
import com.ss.android.ugc.aweme.feed.panel.ViewNotRequestLayoutException;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayer;
import java.util.concurrent.Callable;
import kotlin.Unit;

/* loaded from: classes35.dex */
public class ACallableS426S0100000_39 implements Callable {
    public final int $t;
    public Object l0;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            default:
                return null;
        }
    }

    public static final Object call$2(ACallableS426S0100000_39 aCallableS426S0100000_39) {
        ((Runnable) aCallableS426S0100000_39.l0).run();
        return null;
    }

    public static final Object call$0(ACallableS426S0100000_39 aCallableS426S0100000_39) {
        ALog.i("XGroundAdEntrance", "xplay stop");
        XGroundPlayer xGroundPlayer = ((AdXGroundContainer) aCallableS426S0100000_39.l0).f;
        if (xGroundPlayer != null) {
            xGroundPlayer.stop();
        }
        XGroundPlayer xGroundPlayer2 = ((AdXGroundContainer) aCallableS426S0100000_39.l0).f;
        if (xGroundPlayer2 != null) {
            xGroundPlayer2.reset();
        }
        XGroundPlayer xGroundPlayer3 = ((AdXGroundContainer) aCallableS426S0100000_39.l0).f;
        if (xGroundPlayer3 != null) {
            xGroundPlayer3.enableAudio(false);
        }
        ((AdXGroundContainer) aCallableS426S0100000_39.l0).f = null;
        return Unit.INSTANCE;
    }

    public static final Object call$1(ACallableS426S0100000_39 aCallableS426S0100000_39) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("maybe incorrect view:");
        sb.append((ViewParent) aCallableS426S0100000_39.l0);
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("forceViewRequestLayout:");
        sb2.append(strRelease);
        CrashlyticsWrapper.log(4, "VideoViewBlackSolver", StringBuilderCache.release(sb2));
        ExceptionMonitor.ensureNotReachHere(new ViewNotRequestLayoutException(strRelease));
        return Unit.INSTANCE;
    }

    public ACallableS426S0100000_39(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
