package Y;

import X.C2352821Gwf;
import X.C2359291HGy;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.ixigua.videomanage.entity.CreateVideoItem;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;

/* loaded from: classes48.dex */
public class AOSubscribeS786S0100000_51 implements ObservableOnSubscribe {
    public final int $t;
    public Object l0;

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter<CreateVideoItem> observableEmitter) {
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
            case 3:
                subscribe$3(this, observableEmitter);
                break;
        }
    }

    public static final void subscribe$2(AOSubscribeS786S0100000_51 aOSubscribeS786S0100000_51, ObservableEmitter observableEmitter) {
        ((C2359291HGy) aOSubscribeS786S0100000_51.l0).LJ = observableEmitter;
    }

    public static final void subscribe$3(AOSubscribeS786S0100000_51 aOSubscribeS786S0100000_51, ObservableEmitter observableEmitter) {
        ((MiddlewareLiveLogger) aOSubscribeS786S0100000_51.l0).LIZJ = observableEmitter;
    }

    public AOSubscribeS786S0100000_51(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void subscribe$0(AOSubscribeS786S0100000_51 aOSubscribeS786S0100000_51, ObservableEmitter observableEmitter) {
        observableEmitter.onNext(C2352821Gwf.FV(((C2352821Gwf) aOSubscribeS786S0100000_51.l0).B));
        observableEmitter.onComplete();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:6|(0)(2:10|13)|14|67|(4:37|(2:39|(4:41|42|(1:44)|45)(1:48))(0)|60|61)(4:18|(6:20|(8:22|23|(1:25)(1:26)|27|(2:29|32)|33|65|(1:35)(1:36))(1:30)|31|33|65|(0)(0))(0)|60|61)|62|49|(2:51|(1:53))|60|61) */
    /* JADX WARN: Can't wrap try/catch for region: R(12:0|2|64|3|(2:5|11)(10:6|(0)(2:10|13)|14|67|(4:37|(2:39|(4:41|42|(1:44)|45)(1:48))(0)|60|61)(4:18|(6:20|(8:22|23|(1:25)(1:26)|27|(2:29|32)|33|65|(1:35)(1:36))(1:30)|31|33|65|(0)(0))(0)|60|61)|62|49|(2:51|(1:53))|60|61)|12|14|67|(3:16|37|(0)(0))(0)|60|61|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x01cd, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x01e5, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00e0 A[Catch: all -> 0x01ea, TRY_ENTER, TryCatch #2 {all -> 0x01ea, blocks: (B:35:0x00e0, B:36:0x010f), top: B:65:0x00de }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x010f A[Catch: all -> 0x01ea, TRY_LEAVE, TryCatch #2 {all -> 0x01ea, blocks: (B:35:0x00e0, B:36:0x010f), top: B:65:0x00de }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x013e A[Catch: all -> 0x01e7, TRY_ENTER, TryCatch #1 {all -> 0x01e7, blocks: (B:3:0x0007, B:16:0x0030, B:18:0x0038, B:20:0x009e, B:22:0x00a9, B:37:0x013e, B:39:0x01a8, B:41:0x01b3, B:8:0x0012), top: B:64:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x01a8 A[Catch: all -> 0x01e7, TryCatch #1 {all -> 0x01e7, blocks: (B:3:0x0007, B:16:0x0030, B:18:0x0038, B:20:0x009e, B:22:0x00a9, B:37:0x013e, B:39:0x01a8, B:41:0x01b3, B:8:0x0012), top: B:64:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01cf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void subscribe$1(Y.AOSubscribeS786S0100000_51 r14, io.reactivex.ObservableEmitter r15) {
        /*
            Method dump skipped, instructions count: 501
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AOSubscribeS786S0100000_51.subscribe$1(Y.AOSubscribeS786S0100000_51, io.reactivex.ObservableEmitter):void");
    }
}
