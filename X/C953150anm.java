package X;

import android.content.Context;
import com.bytedance.salamander.ability.RtsBridge;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0anm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C953150anm<T extends Map<String, ? extends Object>> {
    public C617400O3j LIZ;
    public T LIZIZ;
    public RtsBridge LIZJ;

    public final C617400O3j LIZ() {
        C617400O3j c617400O3j = this.LIZ;
        if (c617400O3j != null) {
            return c617400O3j;
        }
        Intrinsics.throwUninitializedPropertyAccessException("view");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C953150anm(Map state, Context context, String url) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        C617400O3j c617400O3j = new C617400O3j(context, url, state);
        this.LIZJ = c617400O3j.getBridgeHandler();
        this.LIZ = c617400O3j;
        final RtsBridge bridgeHandler = c617400O3j.getBridgeHandler();
        new Object(bridgeHandler) { // from class: X.0ann
            {
                Intrinsics.checkNotNullParameter(bridgeHandler, "bridgeHandler");
            }
        };
        this.LIZIZ = state;
    }
}
