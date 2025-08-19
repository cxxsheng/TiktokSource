package X;

import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ulz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1720840ulz extends C1708580uSD {
    public final boolean b;
    public final SystemContent c;
    public final Message d;
    public final String e;
    public final String f;

    public C1720840ulz() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1720840ulz)) {
            return false;
        }
        C1720840ulz c1720840ulz = (C1720840ulz) obj;
        return this.b == c1720840ulz.b && Intrinsics.areEqual(this.c, c1720840ulz.c) && Intrinsics.areEqual(this.d, c1720840ulz.d) && Intrinsics.areEqual(this.e, c1720840ulz.e) && Intrinsics.areEqual(this.f, c1720840ulz.f);
    }

    public final int hashCode() {
        int i = (this.b ? 1231 : 1237) * 31;
        SystemContent systemContent = this.c;
        int iHashCode = (i + (systemContent == null ? 0 : systemContent.hashCode())) * 31;
        Message message = this.d;
        return ((((iHashCode + (message != null ? message.hashCode() : 0)) * 31) + this.e.hashCode()) * 31) + this.f.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StrongDangerTopBarState(show=");
        sb.append(this.b);
        sb.append(", content=");
        sb.append(this.c);
        sb.append(", msg=");
        sb.append(this.d);
        sb.append(", uid=");
        sb.append(this.e);
        sb.append(", secUid=");
        sb.append(this.f);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.C1708580uSD
    public final boolean LIZ() {
        return this.b;
    }

    public /* synthetic */ C1720840ulz(int i) {
        this(false, null, null, "", "");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1720840ulz(boolean z, SystemContent systemContent, Message message, String uid, String secUid) {
        super(z);
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        this.b = z;
        this.c = systemContent;
        this.d = message;
        this.e = uid;
        this.f = secUid;
    }

    public static C1720840ulz LIZIZ(C1720840ulz c1720840ulz, boolean z, SystemContent systemContent, Message message, String str, String str2, int i) {
        String secUid = str2;
        String uid = str;
        Message message2 = message;
        SystemContent systemContent2 = systemContent;
        boolean z2 = z;
        if ((i & 1) != 0) {
            z2 = c1720840ulz.b;
        }
        if ((i & 2) != 0) {
            systemContent2 = c1720840ulz.c;
        }
        if ((i & 4) != 0) {
            message2 = c1720840ulz.d;
        }
        if ((i & 8) != 0) {
            uid = c1720840ulz.e;
        }
        if ((i & 16) != 0) {
            secUid = c1720840ulz.f;
        }
        c1720840ulz.getClass();
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        return new C1720840ulz(z2, systemContent2, message2, uid, secUid);
    }
}
