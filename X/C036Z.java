package X;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.036Z, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C036Z extends C036W {
    public static final C036Z c;

    @Override // X.InterfaceC886503Rs
    public final String LJII() {
        return "is_mute";
    }

    static {
        C036Z c036z = new C036Z();
        c = c036z;
        c036z.a.LIZ(0);
    }

    @Override // X.C036W
    public void onEvent(JSONObject params, long j) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.a.notifyObservers();
    }
}
