package X;

import com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Yma, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public abstract class AbstractCallableC888490Yma implements Callable<Unit> {
    public final DynamicCardData a;

    public AbstractCallableC888490Yma(DynamicCardData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.a = data;
    }
}
