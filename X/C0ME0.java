package X;

import com.ss.android.ugc.aweme.c2page.common.flow.RequestType;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ME0, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0ME0 implements InterfaceC551120Lch {
    public final RequestType a;
    public final HashMap<String, Object> b;
    public String c;

    @Override // X.InterfaceC551120Lch
    public final String getRequestFrom() {
        return this.c;
    }

    @Override // X.InterfaceC551120Lch
    public final void setRequestFrom(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.c = str;
    }

    @Override // X.InterfaceC551120Lch
    public final void addClientExtra(String str, Object value) {
        Intrinsics.checkNotNullParameter(value, "value");
    }

    public C0ME0(RequestType requestType, HashMap<String, Object> map) {
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        this.a = requestType;
        this.b = map;
        this.c = "";
    }
}
