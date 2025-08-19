package X;

import android.content.Context;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.recharge.model.ExchangeType;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17mC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21170117mC {
    public final Context LIZ;
    public final ExchangeType LIZIZ;
    public final long LIZJ;
    public final InterfaceC21185817oj LIZLLL;
    public final IImageModel LJ;
    public final Map<String, String> LJFF;
    public final Long LJI;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{ diamond = ");
        sb.append(this.LIZJ);
        sb.append(", type = ");
        sb.append(this.LIZIZ);
        sb.append(" }");
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C21170117mC(Context context, ExchangeType exchangeType, long j, InterfaceC21185817oj interfaceC21185817oj, IImageModel iImageModel) {
        this(context, exchangeType, j, interfaceC21185817oj, iImageModel, null, null);
    }

    public C21170117mC(Context context, ExchangeType type, long j, InterfaceC21185817oj listener, IImageModel iImageModel, Map<String, String> map, Long l) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ = context;
        this.LIZIZ = type;
        this.LIZJ = j;
        this.LIZLLL = listener;
        this.LJ = iImageModel;
        this.LJFF = map;
        this.LJI = l;
    }
}
