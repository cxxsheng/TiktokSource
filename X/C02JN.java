package X;

import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;
import org.json.JSONObject;

/* renamed from: X.02JN, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02JN implements Iterable<String>, KMappedMarker {
    public final /* synthetic */ JSONObject a;

    @Override // java.lang.Iterable
    public final Iterator<String> iterator() {
        Iterator<String> itKeys = this.a.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        return itKeys;
    }

    public C02JN(JSONObject jSONObject) {
        this.a = jSONObject;
    }
}
