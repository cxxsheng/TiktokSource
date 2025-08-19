package Y;

import com.GlobalProxyLancet;
import com.facebook.common.memory.PooledByteBuffer;
import com.facebook.common.memory.PooledByteBufferInputStream;
import io.reactivex.functions.Function;

/* loaded from: classes32.dex */
public class AFunctionS237S0000000_37 implements Function {
    public final int $t;

    @Override // io.reactivex.functions.Function
    public final Object apply(Object obj) {
        switch (this.$t) {
            case 0:
                return apply$0(this, obj);
            case 1:
                return apply$1(this, obj);
            default:
                return null;
        }
    }

    public AFunctionS237S0000000_37(int i) {
        this.$t = i;
    }

    public static final Object apply$0(AFunctionS237S0000000_37 aFunctionS237S0000000_37, Object obj) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(new PooledByteBufferInputStream((PooledByteBuffer) obj));
    }

    public static final Object apply$1(AFunctionS237S0000000_37 aFunctionS237S0000000_37, Object obj) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(new PooledByteBufferInputStream((PooledByteBuffer) obj));
    }
}
