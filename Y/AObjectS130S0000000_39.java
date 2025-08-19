package Y;

import X.C11I9;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public class AObjectS130S0000000_39 implements Function1 {
    public final int $t;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public AObjectS130S0000000_39(int i) {
        this.$t = i;
    }

    public static final Object invoke$0(AObjectS130S0000000_39 aObjectS130S0000000_39, Object obj) {
        return new C11I9(obj);
    }

    public static final Object invoke$1(AObjectS130S0000000_39 aObjectS130S0000000_39, Object obj) {
        Observable observableEmpty;
        String str;
        C11I9 it = (C11I9) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        T t2 = it.LIZ;
        if (t2 != 0) {
            observableEmpty = Observable.just(t2);
            str = "just(t)";
        } else {
            observableEmpty = Observable.empty();
            str = "empty()";
        }
        Intrinsics.checkNotNullExpressionValue(observableEmpty, str);
        return observableEmpty;
    }

    public static final Object invoke$2(AObjectS130S0000000_39 aObjectS130S0000000_39, Object obj) {
        ExtraResponse it = (ExtraResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        DATA data = it.LIZJ;
        if (data != 0) {
            return data;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("/webcast/wallet/info/");
        sb.append(" returned null data");
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalStateException(strRelease);
    }
}
