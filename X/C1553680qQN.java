package X;

import com.bytedance.ies.android.loki_api.model.LokiComponentData;
import com.bytedance.ies.android.loki_base.LokiComponentContextHolder;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qQN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1553680qQN {
    public C1553700qQP LIZ;
    public final LokiComponentContextHolder LIZIZ;
    public final C1553660qQL LIZJ;
    public final LokiComponentData LIZLLL;

    public C1553680qQN(LokiComponentContextHolder lokiComponentContextHolder, C1553660qQL webSettings) {
        LokiComponentData data = lokiComponentContextHolder.LJFF;
        Intrinsics.checkNotNullParameter(webSettings, "webSettings");
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZIZ = lokiComponentContextHolder;
        this.LIZJ = webSettings;
        this.LIZLLL = data;
    }
}
