package Y;

import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.ugc.live.sdk.message.data.IMessage;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public class AOSubscribeS757S0100000_2 implements ObservableOnSubscribe {
    public final int $t;
    public Object l0;

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter<Boolean> observableEmitter) {
        switch (this.$t) {
            case 0:
                subscribe$0(this, observableEmitter);
                break;
            case 1:
                subscribe$1(this, observableEmitter);
                break;
        }
    }

    public AOSubscribeS757S0100000_2(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void subscribe$1(AOSubscribeS757S0100000_2 aOSubscribeS757S0100000_2, ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ALogger.d("ttlive_cny_stay_time_task_message", GsonProtectorUtils.toJson(GsonHelper.get(), (IMessage) aOSubscribeS757S0100000_2.l0));
    }

    public static final void subscribe$0(AOSubscribeS757S0100000_2 aOSubscribeS757S0100000_2, ObservableEmitter it) {
        boolean z;
        Intrinsics.checkNotNullParameter(it, "it");
        IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
        if (iFeatureService != null) {
            iFeatureService.unifyHandleRoom((IRoom) aOSubscribeS757S0100000_2.l0);
            z = true;
        } else {
            z = false;
        }
        it.onNext(Boolean.valueOf(z));
    }
}
