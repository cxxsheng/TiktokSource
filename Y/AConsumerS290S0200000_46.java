package Y;

import X.AbstractC2181241AId;
import X.AbstractC620810OGm;
import X.C1AG2;
import X.C2181251AIe;
import android.util.Pair;
import androidx.lifecycle.MutableLiveData;
import androidx.paging.PageKeyedDataSource;
import com.bytedance.android.live.base.model.feed.FeedExtra;
import com.bytedance.android.live.core.network.NetworkStat;
import com.bytedance.common.utility.Lists;
import io.reactivex.functions.Consumer;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public class AConsumerS290S0200000_46 implements Consumer {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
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
            case 5:
                accept$5(this, obj);
                break;
        }
    }

    public static final void accept$0(AConsumerS290S0200000_46 aConsumerS290S0200000_46, Object obj) {
        AbstractC2181241AId abstractC2181241AId = (AbstractC2181241AId) aConsumerS290S0200000_46.l0;
        C2181251AIe c2181251AIe = (C2181251AIe) aConsumerS290S0200000_46.l1;
        if (!abstractC2181241AId.LJIILIIL.LJIIIIZZ) {
            c2181251AIe.getClass();
            c2181251AIe.LJIIIZ = true;
            abstractC2181241AId.LJFF();
        }
    }

    public static final void accept$4(AConsumerS290S0200000_46 aConsumerS290S0200000_46, Object obj) {
        C1AG2 this$0 = (C1AG2) aConsumerS290S0200000_46.l0;
        Function1 strategy = (Function1) aConsumerS290S0200000_46.l1;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(strategy, "$strategy");
        this$0.LLLLJI(strategy);
    }

    public static final void accept$5(AConsumerS290S0200000_46 aConsumerS290S0200000_46, Object obj) {
        C1AG2 this$0 = (C1AG2) aConsumerS290S0200000_46.l0;
        Function1 strategy = (Function1) aConsumerS290S0200000_46.l1;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(strategy, "$strategy");
        this$0.LLLLL();
        strategy.invoke(this$0.getItems());
    }

    public static final void accept$1(AConsumerS290S0200000_46 aConsumerS290S0200000_46, Object obj) {
        AbstractC2181241AId abstractC2181241AId = (AbstractC2181241AId) aConsumerS290S0200000_46.l0;
        C2181251AIe c2181251AIe = (C2181251AIe) aConsumerS290S0200000_46.l1;
        if (abstractC2181241AId.LJIIIIZZ.getValue() != null && abstractC2181241AId.LJIIIIZZ.getValue() == NetworkStat.LOADING) {
            return;
        }
        c2181251AIe.LJIIJ = true;
        abstractC2181241AId.LJFF();
    }

    public static final void accept$2(AConsumerS290S0200000_46 aConsumerS290S0200000_46, Object obj) {
        boolean z;
        AbstractC2181241AId abstractC2181241AId = (AbstractC2181241AId) aConsumerS290S0200000_46.l0;
        AbstractC620810OGm abstractC620810OGm = (AbstractC620810OGm) aConsumerS290S0200000_46.l1;
        Pair pair = (Pair) obj;
        abstractC2181241AId.getClass();
        Object objLJIJJ = abstractC2181241AId.LJIJJ((FeedExtra) pair.second);
        MutableLiveData<Boolean> mutableLiveData = abstractC2181241AId.LJIIJJI;
        if (objLJIJJ != null) {
            z = true;
        } else {
            z = false;
        }
        mutableLiveData.postValue(Boolean.valueOf(z));
        abstractC620810OGm.LIZ(objLJIJJ, abstractC2181241AId.LJIJJLI((List) pair.first, (FeedExtra) pair.second));
        abstractC2181241AId.LJIIIIZZ.postValue(NetworkStat.LOADED);
    }

    public static final void accept$3(AConsumerS290S0200000_46 aConsumerS290S0200000_46, Object obj) {
        boolean z;
        AbstractC2181241AId abstractC2181241AId = (AbstractC2181241AId) aConsumerS290S0200000_46.l0;
        PageKeyedDataSource.LoadInitialCallback loadInitialCallback = (PageKeyedDataSource.LoadInitialCallback) aConsumerS290S0200000_46.l1;
        Pair pair = (Pair) obj;
        MutableLiveData<NetworkStat> mutableLiveData = abstractC2181241AId.LJIIIZ;
        NetworkStat networkStat = NetworkStat.LOADED;
        mutableLiveData.postValue(networkStat);
        abstractC2181241AId.LJIIIIZZ.postValue(networkStat);
        if (!abstractC2181241AId.LJIJI()) {
            if (abstractC2181241AId.LJIILIIL.LJIIIIZZ) {
                abstractC2181241AId.LJIILIIL.LJIIIIZZ = false;
                return;
            }
            return;
        }
        Object objLJIJJ = abstractC2181241AId.LJIJJ((FeedExtra) pair.second);
        MutableLiveData<Boolean> mutableLiveData2 = abstractC2181241AId.LJIIJJI;
        boolean z2 = true;
        if (objLJIJJ != null) {
            z = true;
        } else {
            z = false;
        }
        mutableLiveData2.postValue(Boolean.valueOf(z));
        if (!Lists.isEmpty(abstractC2181241AId.LJI.get(abstractC2181241AId.LJFF)) || !Lists.isEmpty((List) pair.first)) {
            z2 = false;
        }
        if (abstractC2181241AId.LJIILIIL.LJIIIIZZ && !z2) {
            if (abstractC2181241AId.LJIILIIL.LJIIIIZZ) {
                abstractC2181241AId.LJI.LIZLLL(abstractC2181241AId.LJFF);
                abstractC2181241AId.LJII.LIZ(abstractC2181241AId.LJFF);
                abstractC2181241AId.LJIILIIL.LJIIIIZZ = false;
            }
            abstractC2181241AId.LJIJJLI((List) pair.first, (FeedExtra) pair.second);
            abstractC2181241AId.LJFF();
            abstractC2181241AId.LJIIL.postValue(Boolean.FALSE);
            return;
        }
        if (!Lists.isEmpty((List) pair.first)) {
            abstractC2181241AId.LJI.LIZLLL(abstractC2181241AId.LJFF);
            abstractC2181241AId.LJII.LIZ(abstractC2181241AId.LJFF);
        }
        List listLJIJJLI = abstractC2181241AId.LJIJJLI((List) pair.first, (FeedExtra) pair.second);
        abstractC2181241AId.LJIIL.postValue(Boolean.valueOf(Lists.isEmpty(listLJIJJLI)));
        loadInitialCallback.LIZ(null, objLJIJJ, listLJIJJLI);
        abstractC2181241AId.LJIILIIL.LJIIIIZZ = false;
    }

    public AConsumerS290S0200000_46(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
