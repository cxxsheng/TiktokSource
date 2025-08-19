package X;

import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.rips.State;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ufY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1716850ufY implements State {
    public final boolean a;
    public final Message b;
    public final CharSequence c;
    public final Map<String, String> d;
    public final boolean e;
    public final IMMember f;
    public final Boolean g;

    public C1716850ufY() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1716850ufY)) {
            return false;
        }
        C1716850ufY c1716850ufY = (C1716850ufY) obj;
        return this.a == c1716850ufY.a && Intrinsics.areEqual(this.b, c1716850ufY.b) && Intrinsics.areEqual(this.c, c1716850ufY.c) && Intrinsics.areEqual(this.d, c1716850ufY.d) && this.e == c1716850ufY.e && Intrinsics.areEqual(this.f, c1716850ufY.f) && Intrinsics.areEqual(this.g, c1716850ufY.g);
    }

    public final int hashCode() {
        int i = (this.a ? 1231 : 1237) * 31;
        Message message = this.b;
        int iHashCode = (i + (message == null ? 0 : message.hashCode())) * 31;
        CharSequence charSequence = this.c;
        int iHashCode2 = (iHashCode + (charSequence == null ? 0 : charSequence.hashCode())) * 31;
        Map<String, String> map = this.d;
        int iHashCode3 = (((iHashCode2 + (map == null ? 0 : map.hashCode())) * 31) + (this.e ? 1231 : 1237)) * 31;
        IMMember iMMember = this.f;
        int iHashCode4 = (iHashCode3 + (iMMember == null ? 0 : iMMember.hashCode())) * 31;
        Boolean bool = this.g;
        return iHashCode4 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RefMessageState(haveRefMsg=");
        sb.append(this.a);
        sb.append(", message=");
        sb.append(this.b);
        sb.append(", defaultInput=");
        sb.append((Object) this.c);
        sb.append(", textLocalExtra=");
        sb.append(this.d);
        sb.append(", stayWithVoiceInput=");
        sb.append(this.e);
        sb.append(", mentionMember=");
        sb.append(this.f);
        sb.append(", showKeyboard=");
        sb.append(this.g);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1716850ufY(int i) {
        this(false, null, null, null, false, null, null);
    }

    public C1716850ufY(boolean z, Message message, CharSequence charSequence, Map<String, String> map, boolean z2, IMMember iMMember, Boolean bool) {
        this.a = z;
        this.b = message;
        this.c = charSequence;
        this.d = map;
        this.e = z2;
        this.f = iMMember;
        this.g = bool;
    }
}
