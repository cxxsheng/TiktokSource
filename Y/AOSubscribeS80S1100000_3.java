package Y;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public class AOSubscribeS80S1100000_3 implements ObservableOnSubscribe {
    public final int $t;
    public Object l1;
    public String s0;

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter<Float> observableEmitter) {
        switch (this.$t) {
            case 0:
                subscribe$0(this, observableEmitter);
                break;
            case 1:
                subscribe$1(this, observableEmitter);
                break;
        }
    }

    public static final void subscribe$0(AOSubscribeS80S1100000_3 aOSubscribeS80S1100000_3, ObservableEmitter it) {
        String[] strArr;
        Intrinsics.checkNotNullParameter(it, "it");
        try {
            IHostBusiness iHostBusiness = (IHostBusiness) ServiceManager.LJIIJ(IHostBusiness.class);
            ArrayList arrayList = (ArrayList) aOSubscribeS80S1100000_3.l1;
            if (arrayList != null) {
                strArr = (String[]) arrayList.toArray(new String[0]);
            } else {
                strArr = null;
            }
            if (iHostBusiness.concatVideo(strArr, aOSubscribeS80S1100000_3.s0) == 0) {
                it.onNext(Float.valueOf(100.0f));
                it.onComplete();
            } else {
                it.onError(new Throwable());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.aud18.RxBacktrackApi$createConcatVideoTask$1", "sub1", "java/lang/Exception", ProfileManager.VERSION);
            it.onError(e);
        }
    }

    public static final void subscribe$1(AOSubscribeS80S1100000_3 aOSubscribeS80S1100000_3, ObservableEmitter emitter) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        try {
            ALogger.d("HighlightBacktrackUtil", "调用合成接口");
            IMiddlewareHostBusiness iMiddlewareHostBusiness = (IMiddlewareHostBusiness) ServiceManager.getService(IMiddlewareHostBusiness.class);
            if (iMiddlewareHostBusiness != null) {
                numValueOf = Integer.valueOf(iMiddlewareHostBusiness.concatVideo((String[]) aOSubscribeS80S1100000_3.l1, aOSubscribeS80S1100000_3.s0));
                if (numValueOf != null && numValueOf.intValue() == 0) {
                    emitter.onNext(95);
                    emitter.onComplete();
                    return;
                }
            } else {
                numValueOf = null;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("concat failed with result ");
            sb.append(numValueOf);
            sb.append('.');
            emitter.onError(new RuntimeException(StringBuilderCache.release(sb)));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.com4.new18.pro4.MarkHighlightController$createConcatVideoTask$1", "sub1", "java/lang/Exception", ProfileManager.VERSION);
            emitter.onError(e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AOSubscribeS80S1100000_3(Object obj, ArrayList<String> arrayList, String str) {
        this.$t = str;
        this.l1 = obj;
        this.s0 = arrayList;
    }
}
