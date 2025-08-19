package X;

import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0x2r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public abstract class AbstractC1808180x2r<T, CallbackData> {
    public final BdpAppContext LIZ;

    public abstract String LIZ();

    public boolean LIZIZ(T t2) {
        return true;
    }

    public CallbackData LJ(T t2, CallbackData callbackdata) {
        return callbackdata;
    }

    public Chain<T> LIZJ(T t2) {
        return Chain.Companion.simple(t2);
    }

    public Chain<T> LIZLLL(T t2) {
        return Chain.Companion.simple(t2);
    }

    public AbstractC1808180x2r(BdpAppContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
    }

    public Chain<T> LJFF(T t2, C479190Ijy videoMessageModel) {
        Intrinsics.checkNotNullParameter(videoMessageModel, "videoMessageModel");
        return Chain.Companion.simple(t2);
    }
}
