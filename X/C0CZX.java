package X;

import com.bytedance.android.shopping.anchorv4.dto.business.ComponentDTO;
import com.bytedance.android.shopping.anchorv4.voavhs.VOIdentifier;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0CZX, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0CZX extends VOIdentifier {
    public static final C326330Ck0 g = new C326330Ck0();
    public final String b;
    public final String c;
    public final JSONObject d;
    public final JSONObject e;
    public final ComponentDTO f;

    public C0CZX() {
        this(null, null, null, null, 31);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0CZX)) {
            return false;
        }
        C0CZX c0czx = (C0CZX) obj;
        return Intrinsics.areEqual(this.b, c0czx.b) && Intrinsics.areEqual(this.c, c0czx.c) && Intrinsics.areEqual(this.d, c0czx.d) && Intrinsics.areEqual(this.e, c0czx.e) && Intrinsics.areEqual(this.f, c0czx.f);
    }

    public final int hashCode() {
        String str = this.b;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.c;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        JSONObject jSONObject = this.d;
        int iHashCode3 = (iHashCode2 + (jSONObject == null ? 0 : jSONObject.hashCode())) * 31;
        JSONObject jSONObject2 = this.e;
        int iHashCode4 = (iHashCode3 + (jSONObject2 == null ? 0 : jSONObject2.hashCode())) * 31;
        ComponentDTO componentDTO = this.f;
        return iHashCode4 + (componentDTO != null ? componentDTO.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnchorV4LynxAirNodeVO(lynxAddress=");
        sb.append(this.b);
        sb.append(", meta=");
        sb.append(this.c);
        sb.append(", logParams=");
        sb.append(this.d);
        sb.append(", originMetaParams=");
        sb.append(this.e);
        sb.append(", component=");
        sb.append(this.f);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.android.shopping.anchorv4.voavhs.VOIdentifier
    public final String identifier() {
        String componentId;
        ComponentDTO componentDTO = this.f;
        if (componentDTO == null || (componentId = componentDTO.getComponentId()) == null) {
            return "";
        }
        return componentId;
    }

    public C0CZX(String str, String str2, JSONObject jSONObject, ComponentDTO componentDTO, int i) {
        str = (i & 1) != 0 ? null : str;
        str2 = (i & 2) != 0 ? null : str2;
        jSONObject = (i & 4) != 0 ? null : jSONObject;
        componentDTO = (i & 16) != 0 ? null : componentDTO;
        this.b = str;
        this.c = str2;
        this.d = jSONObject;
        this.e = null;
        this.f = componentDTO;
    }
}
