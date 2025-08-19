package X;

import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Upk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C788530Upk implements InterfaceC939210aRI {
    public static final C788530Upk LIZ = new C788530Upk();

    @Override // X.InterfaceC939210aRI
    public final void LIZ(String key, Set<String> stringSet) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(stringSet, "stringSet");
    }

    @Override // X.InterfaceC939210aRI
    public final String getString(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return "";
    }

    @Override // X.InterfaceC939210aRI
    public final void sendAppLog(String eventName, JSONObject params) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // X.InterfaceC939210aRI
    public final void storeString(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
    }

    @Override // X.InterfaceC939210aRI
    public final Set<String> getStringSet(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return SetsKt__SetsKt.emptySet();
    }
}
