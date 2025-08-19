package Y;

import X.AbstractC20455714uG;
import X.C15LP;
import X.C20456114uK;
import com.bytedance.ug.sdk.luckydog.api.network.NetworkWrapper;
import com.ss.android.ugc.aweme.im.sdk.module.stranger.StrangerListTabModeFragment;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public class AOSubscribeS779S0100000_41 implements ObservableOnSubscribe {
    public final int $t;
    public Object l0;

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter<Integer> observableEmitter) {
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

    public AOSubscribeS779S0100000_41(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void subscribe$0(AOSubscribeS779S0100000_41 aOSubscribeS779S0100000_41, ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        AbstractC20455714uG abstractC20455714uG = ((StrangerListTabModeFragment) aOSubscribeS779S0100000_41.l0).o;
        if (abstractC20455714uG == null) {
            Intrinsics.throwUninitializedPropertyAccessException("strangerModel");
            abstractC20455714uG = null;
        }
        emitter.onNext(Integer.valueOf(abstractC20455714uG.a.LIZIZ().LJJJLZIJ()));
        emitter.onComplete();
    }

    public static final void subscribe$1(AOSubscribeS779S0100000_41 aOSubscribeS779S0100000_41, ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        C20456114uK c20456114uK = ((StrangerListTabModeFragment) aOSubscribeS779S0100000_41.l0).n;
        if (c20456114uK == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pureStrangerModel");
            c20456114uK = null;
        }
        emitter.onNext(Integer.valueOf(c20456114uK.cl1().size()));
        emitter.onComplete();
    }

    public static final void subscribe$2(AOSubscribeS779S0100000_41 aOSubscribeS779S0100000_41, ObservableEmitter emitter) {
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        String strLJII = ((C15LP) aOSubscribeS779S0100000_41.l0).LJII();
        if (strLJII != null) {
            jSONObject = new JSONObject(strLJII);
        } else {
            jSONObject = null;
        }
        String strBody = NetworkWrapper.executePostAddTag("https://polaris.zijieapi.com/luckycat/crossover/v:version/reack_install/", jSONObject, true).body();
        if (strBody != null) {
            emitter.onNext(strBody);
        } else {
            emitter.tryOnError(new IllegalStateException("response error"));
        }
    }
}
