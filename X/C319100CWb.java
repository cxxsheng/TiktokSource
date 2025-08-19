package X;

import com.bytedance.android.shopping.anchorv4.dto.business.ComponentDTO;
import com.bytedance.android.shopping.anchorv4.voavhs.ComponentIDs;
import com.bytedance.android.shopping.anchorv4.voavhs.VOIdentifier;
import com.bytedance.android.shopping.anchorv4.voavhs.comment.AnchorV4CommentDisplay;
import com.bytedance.android.shopping.anchorv4.voavhs.comment.AnchorV4CommentMeta;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CWb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C319100CWb extends VOIdentifier {
    public static final C320560Cah e = new C320560Cah();
    public AnchorV4CommentDisplay b;
    public AnchorV4CommentMeta c;
    public ComponentDTO d;

    public C319100CWb() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C319100CWb)) {
            return false;
        }
        C319100CWb c319100CWb = (C319100CWb) obj;
        return Intrinsics.areEqual(this.b, c319100CWb.b) && Intrinsics.areEqual(this.c, c319100CWb.c) && Intrinsics.areEqual(this.d, c319100CWb.d);
    }

    public final int hashCode() {
        AnchorV4CommentDisplay anchorV4CommentDisplay = this.b;
        int iHashCode = (anchorV4CommentDisplay == null ? 0 : anchorV4CommentDisplay.hashCode()) * 31;
        AnchorV4CommentMeta anchorV4CommentMeta = this.c;
        int iHashCode2 = (iHashCode + (anchorV4CommentMeta == null ? 0 : anchorV4CommentMeta.hashCode())) * 31;
        ComponentDTO componentDTO = this.d;
        return iHashCode2 + (componentDTO != null ? componentDTO.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnchorV4CommentVO(display=");
        sb.append(this.b);
        sb.append(", meta=");
        sb.append(this.c);
        sb.append(", component=");
        sb.append(this.d);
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

    public C319100CWb(int i) {
        this.b = null;
        this.c = null;
        this.d = null;
        String id = ComponentIDs.COMMENTS.getId();
        C327300ClZ.i.getClass();
        scrollConfig(id, C327300ClZ.k);
    }
}
