package X;

import com.bytedance.android.shopping.anchorv4.dto.business.ComponentDTO;
import com.bytedance.android.shopping.anchorv4.voavhs.VOIdentifier;
import com.bytedance.android.shopping.anchorv4.voavhs.baseinfo.AnchorV4BaseInfoDisplay;
import com.bytedance.android.shopping.anchorv4.voavhs.baseinfo.AnchorV4BaseInfoMeta;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CWW, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0CWW extends VOIdentifier {
    public static final C320450CaW f = new C320450CaW();
    public AnchorV4BaseInfoDisplay b;
    public AnchorV4BaseInfoMeta c;
    public ComponentDTO d;
    public boolean e;

    public C0CWW() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0CWW)) {
            return false;
        }
        C0CWW c0cww = (C0CWW) obj;
        return Intrinsics.areEqual(this.b, c0cww.b) && Intrinsics.areEqual(this.c, c0cww.c) && Intrinsics.areEqual(this.d, c0cww.d) && this.e == c0cww.e;
    }

    public final int hashCode() {
        AnchorV4BaseInfoDisplay anchorV4BaseInfoDisplay = this.b;
        int iHashCode = (anchorV4BaseInfoDisplay == null ? 0 : anchorV4BaseInfoDisplay.hashCode()) * 31;
        AnchorV4BaseInfoMeta anchorV4BaseInfoMeta = this.c;
        int iHashCode2 = (iHashCode + (anchorV4BaseInfoMeta == null ? 0 : anchorV4BaseInfoMeta.hashCode())) * 31;
        ComponentDTO componentDTO = this.d;
        return ((iHashCode2 + (componentDTO != null ? componentDTO.hashCode() : 0)) * 31) + (this.e ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnchorV4BaseInfoVO(display=");
        sb.append(this.b);
        sb.append(", meta=");
        sb.append(this.c);
        sb.append(", component=");
        sb.append(this.d);
        sb.append(", collapseDetail=");
        sb.append(this.e);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.android.shopping.anchorv4.voavhs.VOIdentifier
    public final String identifier() {
        String componentId;
        ComponentDTO componentDTO = this.d;
        if (componentDTO == null || (componentId = componentDTO.getComponentId()) == null) {
            return "";
        }
        return componentId;
    }

    public C0CWW(int i) {
        this.b = null;
        this.c = null;
        this.d = null;
        this.e = false;
    }
}
