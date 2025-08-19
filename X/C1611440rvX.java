package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0rvX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1611440rvX {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(int i, long j, int i2, Map extra) throws JSONException {
        Intrinsics.checkNotNullParameter(extra, "extra");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ttlive_charge_pay_sequence");
        sb.append("_all");
        C936910aNa.LJIIIZ(i2 + i, StringBuilderCache.release(sb), j, extra);
    }
}
