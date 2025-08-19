package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.dsp.bridge.image.picker.JSBImageResultCode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KyK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C539050KyK<T> {
    public JSBImageResultCode LIZ;
    public String LIZIZ;
    public T LIZJ;

    public C539050KyK() {
        throw null;
    }

    public final boolean LIZJ() {
        if (this.LIZ.getValue() == 1) {
            return true;
        }
        return false;
    }

    public final void LIZIZ(JSBImageResultCode newCode) {
        Intrinsics.checkNotNullParameter(newCode, "newCode");
        this.LIZ = newCode;
        this.LIZIZ = newCode.getMsg();
    }

    public final void LIZ(Throwable t2) {
        Intrinsics.checkNotNullParameter(t2, "t");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ.getMsg());
        sb.append(": ");
        sb.append(C391370FGa.LIZ(t2));
        StringBuilderCache.release(sb);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C539050KyK(JSBImageResultCode code, Throwable t2) {
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(t2, "t");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(code.getMsg());
        sb.append(": ");
        sb.append(C391370FGa.LIZ(t2));
        this(code, StringBuilderCache.release(sb), 4);
    }

    public /* synthetic */ C539050KyK(JSBImageResultCode jSBImageResultCode, String str, int i) {
        this(jSBImageResultCode, (i & 2) != 0 ? jSBImageResultCode.getMsg() : str, (Object) null);
    }

    public C539050KyK(JSBImageResultCode code, String msg, T t2) {
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.LIZ = code;
        this.LIZIZ = msg;
        this.LIZJ = t2;
    }
}
