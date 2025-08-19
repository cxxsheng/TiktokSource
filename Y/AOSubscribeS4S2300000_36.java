package Y;

import X.C1827040xXH;
import com.bytedance.android.xferrari.network.XQHostNetwork;
import com.bytedance.android.xferrari.network.XQNameValuePair;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public class AOSubscribeS4S2300000_36 implements ObservableOnSubscribe {
    public final int $t;
    public Object l2;
    public Object l3;
    public Object l4;
    public String s0;
    public String s1;

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter<C1827040xXH> observableEmitter) {
        switch (this.$t) {
            case 0:
                subscribe$0(this, observableEmitter);
                break;
            case 1:
                subscribe$1(this, observableEmitter);
                break;
        }
    }

    public static final void subscribe$0(AOSubscribeS4S2300000_36 aOSubscribeS4S2300000_36, ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.onNext(((XQHostNetwork) aOSubscribeS4S2300000_36.l2).post(aOSubscribeS4S2300000_36.s0, (List) aOSubscribeS4S2300000_36.l3, aOSubscribeS4S2300000_36.s1, (byte[]) aOSubscribeS4S2300000_36.l4).execute());
        it.onComplete();
    }

    public static final void subscribe$1(AOSubscribeS4S2300000_36 aOSubscribeS4S2300000_36, ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.onNext(((XQHostNetwork) aOSubscribeS4S2300000_36.l2).post(aOSubscribeS4S2300000_36.s0, (List) aOSubscribeS4S2300000_36.l3, aOSubscribeS4S2300000_36.s1, (byte[]) aOSubscribeS4S2300000_36.l4).execute());
        it.onComplete();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AOSubscribeS4S2300000_36(XQHostNetwork xQHostNetwork, XQHostNetwork xQHostNetwork2, String str, List<? extends XQNameValuePair> list, String str2, byte[] bArr) {
        this.$t = bArr;
        this.l2 = xQHostNetwork;
        this.s0 = xQHostNetwork2;
        this.l3 = str;
        this.s1 = list;
        this.l4 = str2;
    }
}
