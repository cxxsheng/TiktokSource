package X;

import Y.AConsumerS119S0100000_32;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.revenue.platform.network.api.INetworkService;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.0sva, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1649910sva extends ViewModel {
    public final CompositeDisposable a = new CompositeDisposable();
    public final MutableLiveData<C2459209db> b = new MutableLiveData<>();

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.a.dispose();
    }

    public C1649910sva() {
        new NextLiveData();
    }

    public final void Yk1(int i, long j, long j2) {
        C17HY c17hy = C17HY.LIZ;
        C1643170ski c1643170ski = new C1643170ski();
        c17hy.getClass();
        C1644810snM c1644810snM = new C1644810snM(c1643170ski.LJ);
        c1644810snM.LIZ("room_id", Long.valueOf(j).toString());
        c1644810snM.LIZ("episode_id", Long.valueOf(j2).toString());
        c1644810snM.LIZ("gift_scene", Integer.valueOf(i).toString());
        RxUtilKt.LIZIZ(((INetworkService) C1486800ogV.LIZ(INetworkService.class)).o1(INetworkService.Biz.Revenue, "/webcast/show/gift/guests/", TypesJVMKt.getJavaType(Reflection.typeOf(C2459209db.class)), Extra.class, c1643170ski.LIZLLL, c1643170ski.LIZ, c1643170ski.LIZIZ, c1643170ski.LIZJ, c1643170ski.LJ, c1643170ski.LJFF, c1643170ski.LJI).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 456), 250), new AConsumerS119S0100000_32((Function1) AFLambdaS383S0000000_25.get$arr$(152), 250)), this.a);
    }
}
