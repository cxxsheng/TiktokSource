package X;

import X.C0F21;
import androidx.compose.foundation.lazy.layout.DefaultLazyKey;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0F1u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public abstract class AbstractC387670F1u<Interval extends C0F21> {
    public abstract C387700F1x LJFF();

    public final Object LJ(int i) {
        C387690F1w c387690F1w = LJFF().get(i);
        return ((C0F21) c387690F1w.LIZJ).getType().invoke(Integer.valueOf(i - c387690F1w.LIZ));
    }

    public final Object LJI(int i) {
        Object objInvoke;
        C387690F1w c387690F1w = LJFF().get(i);
        int i2 = i - c387690F1w.LIZ;
        Function1<Integer, Object> key = ((C0F21) c387690F1w.LIZJ).getKey();
        if (key == null || (objInvoke = key.invoke(Integer.valueOf(i2))) == null) {
            return new DefaultLazyKey(i);
        }
        return objInvoke;
    }
}
