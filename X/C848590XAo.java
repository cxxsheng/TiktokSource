package X;

import android.util.SparseArray;
import com.bytedance.common.ultra.danmaku.DanmakuConfig;
import com.bytedance.common.ultra.danmaku.theme.IDanmakuTheme;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XAo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C848590XAo<Paint> implements IDanmakuTheme {
    public final DanmakuConfig LIZ;
    public final Function1<Integer, Paint> LIZIZ;
    public final SparseArray<Paint> LIZJ;

    public final Paint LIZ(int i) {
        Paint paintInvoke;
        Paint paint = this.LIZJ.get(i);
        if (paint != null) {
            return paint;
        }
        synchronized (this.LIZJ) {
            paintInvoke = this.LIZJ.get(i);
            if (paintInvoke == null) {
                paintInvoke = this.LIZIZ.invoke(Integer.valueOf(i));
                this.LIZJ.put(i, paintInvoke);
            }
        }
        return paintInvoke;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C848590XAo(DanmakuConfig config, Function1<? super Integer, ? extends Paint> factory) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(factory, "factory");
        this.LIZ = config;
        this.LIZIZ = factory;
        this.LIZJ = new SparseArray<>();
    }
}
