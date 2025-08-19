package X;

import Y.AOSubscribeS92S0101000_38;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10KA, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10KA extends ViewModel {
    public static String e;
    public static String f;
    public final MutableLiveData<C10KF> a = new MutableLiveData<>();
    public Disposable b;
    public boolean c;
    public long d;

    public final Observable Yk1(int i) {
        Observable observableObserveOn = Observable.create(new AOSubscribeS92S0101000_38(this, i, 1)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        return observableObserveOn;
    }

    public static void Zk1(String str, String str2) {
        if (str != null && str.length() != 0 && str2 != null && str2.length() != 0) {
            e = str;
            f = str2;
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("recommend data text or schema is error text:");
        sb.append(str);
        sb.append(", schema:");
        sb.append(str2);
        PandaLog.LIZLLL("SimplePostViewModel", StringBuilderCache.release(sb));
    }
}
