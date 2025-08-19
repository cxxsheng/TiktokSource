package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.poi.anchor.common.vc.popup.PopupViewShowStatus;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UUd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C777240UUd {
    public final Integer LIZ;
    public final PopupViewShowStatus LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C777240UUd)) {
            return false;
        }
        C777240UUd c777240UUd = (C777240UUd) obj;
        return Intrinsics.areEqual(this.LIZ, c777240UUd.LIZ) && this.LIZIZ == c777240UUd.LIZIZ;
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        return ((num == null ? 0 : num.hashCode()) * 31) + this.LIZIZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PopupShowInfo(type=");
        sb.append(this.LIZ);
        sb.append(", popupViewShowStatus=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C777240UUd(Integer num, PopupViewShowStatus popupViewShowStatus) {
        Intrinsics.checkNotNullParameter(popupViewShowStatus, "popupViewShowStatus");
        this.LIZ = num;
        this.LIZIZ = popupViewShowStatus;
    }
}
