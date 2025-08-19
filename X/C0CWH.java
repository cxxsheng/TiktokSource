package X;

import com.bytedance.android.shopping.anchorv4.dto.business.ComponentDTO;
import com.bytedance.android.shopping.anchorv4.voavhs.VOIdentifier;
import com.bytedance.android.shopping.anchorv4.voavhs.receivingnotice.AnchorV4ReceivingNoticeDisplay;
import com.bytedance.android.shopping.anchorv4.voavhs.receivingnotice.AnchorV4ReceivingNoticeMeta;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CWH, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0CWH extends VOIdentifier {
    public static final C320490Caa e = new C320490Caa();
    public AnchorV4ReceivingNoticeDisplay b;
    public AnchorV4ReceivingNoticeMeta c;
    public ComponentDTO d;

    public C0CWH() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0CWH)) {
            return false;
        }
        C0CWH c0cwh = (C0CWH) obj;
        return Intrinsics.areEqual(this.b, c0cwh.b) && Intrinsics.areEqual(this.c, c0cwh.c) && Intrinsics.areEqual(this.d, c0cwh.d);
    }

    public final int hashCode() {
        AnchorV4ReceivingNoticeDisplay anchorV4ReceivingNoticeDisplay = this.b;
        int iHashCode = (anchorV4ReceivingNoticeDisplay == null ? 0 : anchorV4ReceivingNoticeDisplay.hashCode()) * 31;
        AnchorV4ReceivingNoticeMeta anchorV4ReceivingNoticeMeta = this.c;
        int iHashCode2 = (iHashCode + (anchorV4ReceivingNoticeMeta == null ? 0 : anchorV4ReceivingNoticeMeta.hashCode())) * 31;
        ComponentDTO componentDTO = this.d;
        return iHashCode2 + (componentDTO != null ? componentDTO.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnchorV4ReceivingNoticeVO(display=");
        sb.append(this.b);
        sb.append(", meta=");
        sb.append(this.c);
        sb.append(", component=");
        sb.append(this.d);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0CWH(int i) {
        this.b = null;
        this.c = null;
        this.d = null;
    }
}
