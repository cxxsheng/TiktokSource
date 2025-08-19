package X;

import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.JavaOnlyMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11Ss, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19546711Ss implements InterfaceC19546411Sp {
    public final /* synthetic */ Callback LIZ;

    public C19546711Ss(Callback callback) {
        this.LIZ = callback;
    }

    @Override // X.InterfaceC19546411Sp
    public final void LIZ(int i, JavaOnlyMap params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ.invoke(Integer.valueOf(i), JavaOnlyMap.from(params));
    }
}
