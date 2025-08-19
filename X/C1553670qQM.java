package X;

import android.webkit.WebView;
import com.bytedance.ies.android.loki_base.LokiComponentContextHolder;
import com.bytedance.ies.android.loki_web.protocol.WebBridgeProtocol;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qQM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1553670qQM {
    public final CopyOnWriteArrayList<WebBridgeProtocol> LIZ;
    public final WebView LIZIZ;
    public final LokiComponentContextHolder LIZJ;

    public C1553670qQM(C0WAY view, LokiComponentContextHolder contextHolder) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(contextHolder, "contextHolder");
        this.LIZIZ = view;
        this.LIZJ = contextHolder;
        this.LIZ = new CopyOnWriteArrayList<>();
    }
}
