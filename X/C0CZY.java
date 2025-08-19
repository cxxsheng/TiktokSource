package X;

import com.bytedance.android.shopping.anchorv4.dto.business.ComponentDTO;
import com.bytedance.android.shopping.anchorv4.voavhs.VOIdentifier;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0CZY, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0CZY extends VOIdentifier {
    public static final C326320Cjz g = new C326320Cjz();
    public final String b;
    public String c;
    public final JSONObject d;
    public JSONObject e;
    public final ComponentDTO f;

    /* JADX WARN: Multi-variable type inference failed */
    public C0CZY() {
        this((String) null, (String) (0 == true ? 1 : 0), (JSONObject) (0 == true ? 1 : 0), (ComponentDTO) (0 == true ? 1 : 0), 31);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0CZY)) {
            return false;
        }
        C0CZY c0czy = (C0CZY) obj;
        return Intrinsics.areEqual(this.b, c0czy.b) && Intrinsics.areEqual(this.c, c0czy.c) && Intrinsics.areEqual(this.d, c0czy.d) && Intrinsics.areEqual(this.e, c0czy.e) && Intrinsics.areEqual(this.f, c0czy.f);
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
        sb.append("AnchorV4LynxNodeVO(lynxAddress=");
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

    public /* synthetic */ C0CZY(String str, String str2, JSONObject jSONObject, ComponentDTO componentDTO, int i) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : jSONObject, (JSONObject) null, (i & 16) != 0 ? null : componentDTO);
    }

    public C0CZY(String str, String str2, JSONObject jSONObject, JSONObject jSONObject2, ComponentDTO componentDTO) {
        this.b = str;
        this.c = str2;
        this.d = jSONObject;
        this.e = jSONObject2;
        this.f = componentDTO;
    }
}
