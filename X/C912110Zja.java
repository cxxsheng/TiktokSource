package X;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Zja, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C912110Zja extends AbstractC912100ZjZ {
    public static final /* synthetic */ int LIZJ = 0;
    public final JSONObject LIZIZ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C912110Zja(JSONObject jSONObject, InterfaceC912080ZjX callback) {
        super(callback);
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZIZ = jSONObject;
    }
}
