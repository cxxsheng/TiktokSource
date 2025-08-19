package X;

import Y.AActionS604S0100000_46;
import Y.AConsumerS133S0100000_46;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.miniluna.repo.LunaRepository;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import kotlin.Deprecated;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AoW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2194891AoW extends AbstractC2194971Aoe {
    public String o;
    public String p;
    public int q = 1;
    public int r = 14;
    public final MutableLiveData<List<AbstractC2195271Ap8>> s;

    /* renamed from: t, reason: collision with root package name */
    public final MutableLiveData f4593t;
    public final MutableLiveData<Boolean> u;
    public final MutableLiveData v;

    @Override // X.AbstractC2194971Aoe
    @Deprecated(message = "不加载更多")
    public final boolean Yk1() {
        return false;
    }

    public C2194891AoW() {
        MutableLiveData<List<AbstractC2195271Ap8>> mutableLiveData = new MutableLiveData<>();
        this.s = mutableLiveData;
        this.f4593t = mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2 = new MutableLiveData<>();
        this.u = mutableLiveData2;
        this.v = mutableLiveData2;
    }

    @Override // X.AbstractC2194971Aoe
    public final void refresh() {
        List listListOf;
        MutableLiveData<List<AbstractC2195271Ap8>> mutableLiveData = this.s;
        ArrayList arrayList = new ArrayList();
        int i = this.q;
        int i2 = 0;
        while (i2 < i) {
            i2++;
            arrayList.add(new C2195361ApH(i2));
        }
        mutableLiveData.setValue(arrayList);
        MutableLiveData<Boolean> mutableLiveData2 = this.u;
        Boolean bool = Boolean.TRUE;
        mutableLiveData2.setValue(bool);
        if (this.o != null && !Intrinsics.areEqual(this.c.getValue(), bool)) {
            C2194861AoT c2194861AoT = LunaRepository.LIZ;
            String str = this.o;
            if (str == null) {
                str = "0";
            }
            Integer numValueOf = Integer.valueOf(this.r);
            String curSecUserId = AccountProxyService.userService().getCurSecUserId();
            Intrinsics.checkNotNullExpressionValue(curSecUserId, "getCurSecUserId(...)");
            String str2 = this.p;
            if (str2 != null) {
                listListOf = CollectionsKt__CollectionsJVMKt.listOf(str2);
            } else {
                listListOf = null;
            }
            Disposable disposableSubscribe = LunaRepository.LJ(numValueOf, str, curSecUserId, listListOf).subscribeOn(Schedulers.io()).doOnSubscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(this, 685), 111)).doFinally(new AActionS604S0100000_46(this, 13)).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(this, 686), 111), new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(this, 687), 111));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            C2189431Afi.LIZ(disposableSubscribe, this);
        }
    }
}
