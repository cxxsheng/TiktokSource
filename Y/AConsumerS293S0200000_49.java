package Y;

import X.C2266641Dgx;
import X.C2284821EOn;
import android.app.Activity;
import com.bytedance.android.livesdk.feed.tab.monitor.FeedTabMonitor;
import com.ss.android.ugc.aweme.im.service.model.ShareCompleteEvent;
import io.reactivex.ObservableEmitter;
import io.reactivex.functions.Consumer;
import java.util.List;
import org.json.JSONException;

/* loaded from: classes46.dex */
public class AConsumerS293S0200000_49 implements Consumer {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) throws JSONException {
        switch (this.$t) {
            case 0:
                accept$0(this, obj);
                break;
            case 1:
                accept$1(this, obj);
                break;
            case 2:
                accept$2(this, obj);
                break;
            case 3:
                accept$3(this, obj);
                break;
            case 4:
                accept$4(this, obj);
                break;
        }
    }

    public static final void accept$2(AConsumerS293S0200000_49 aConsumerS293S0200000_49, Object obj) throws JSONException {
        ((C2284821EOn) aConsumerS293S0200000_49.l0).LIZJ.LJIIZILJ((FeedTabMonitor.Action) aConsumerS293S0200000_49.l1, (Throwable) obj);
    }

    public static final void accept$4(AConsumerS293S0200000_49 aConsumerS293S0200000_49, Object obj) {
        ((C2266641Dgx) aConsumerS293S0200000_49.l0).onEvent((Activity) aConsumerS293S0200000_49.l1, (ShareCompleteEvent) obj);
    }

    public static final void accept$0(AConsumerS293S0200000_49 aConsumerS293S0200000_49, Object obj) throws JSONException {
        C2284821EOn c2284821EOn = (C2284821EOn) aConsumerS293S0200000_49.l0;
        ObservableEmitter observableEmitter = (ObservableEmitter) aConsumerS293S0200000_49.l1;
        c2284821EOn.getClass();
        observableEmitter.onComplete();
        c2284821EOn.LIZJ.LJIIZILJ(FeedTabMonitor.Action.DEFAULT, (Throwable) obj);
    }

    public static final void accept$1(AConsumerS293S0200000_49 aConsumerS293S0200000_49, Object obj) throws JSONException {
        C2284821EOn c2284821EOn = (C2284821EOn) aConsumerS293S0200000_49.l0;
        FeedTabMonitor.Action action = (FeedTabMonitor.Action) aConsumerS293S0200000_49.l1;
        c2284821EOn.LIZ.LIZ((List) obj);
        c2284821EOn.LIZJ.LJIJ(action);
    }

    public static final void accept$3(AConsumerS293S0200000_49 aConsumerS293S0200000_49, Object obj) throws JSONException {
        C2284821EOn c2284821EOn = (C2284821EOn) aConsumerS293S0200000_49.l0;
        ObservableEmitter observableEmitter = (ObservableEmitter) aConsumerS293S0200000_49.l1;
        c2284821EOn.getClass();
        observableEmitter.onNext(obj);
        observableEmitter.onComplete();
        c2284821EOn.LIZJ.LJIJ(FeedTabMonitor.Action.DEFAULT);
    }

    public AConsumerS293S0200000_49(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
