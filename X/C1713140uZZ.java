package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.inputtips.idletips.smartassistant.model.ws.SuggestMsg;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uZZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1713140uZZ implements InterfaceC1713170uZc {
    public final C1713150uZa a;
    public final List<SuggestMsg> b;
    public final Long c;
    public final boolean d;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1713140uZZ)) {
            return false;
        }
        C1713140uZZ c1713140uZZ = (C1713140uZZ) obj;
        return Intrinsics.areEqual(this.a, c1713140uZZ.a) && Intrinsics.areEqual(this.b, c1713140uZZ.b) && Intrinsics.areEqual(this.c, c1713140uZZ.c) && this.d == c1713140uZZ.d;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        List<SuggestMsg> list = this.b;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Long l = this.c;
        return ((iHashCode2 + (l != null ? l.hashCode() : 0)) * 31) + (this.d ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SmartAssistantSuggestMsgState(visibleState=");
        sb.append(this.a);
        sb.append(", suggestMsgList=");
        sb.append(this.b);
        sb.append(", recommendId=");
        sb.append(this.c);
        sb.append(", isRealTime=");
        sb.append(this.d);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC1713170uZc
    public final C1713150uZa LIZJ() {
        return this.a;
    }

    public C1713140uZZ() {
        this(new C1713150uZa(false, false), null, null, false);
    }

    public C1713140uZZ(C1713150uZa visibleState, List<SuggestMsg> list, Long l, boolean z) {
        Intrinsics.checkNotNullParameter(visibleState, "visibleState");
        this.a = visibleState;
        this.b = list;
        this.c = l;
        this.d = z;
    }

    public static C1713140uZZ LIZ(C1713140uZZ c1713140uZZ, C1713150uZa visibleState, List list, Long l, boolean z, int i) {
        if ((i & 1) != 0) {
            visibleState = c1713140uZZ.a;
        }
        if ((i & 2) != 0) {
            list = c1713140uZZ.b;
        }
        if ((i & 4) != 0) {
            l = c1713140uZZ.c;
        }
        if ((i & 8) != 0) {
            z = c1713140uZZ.d;
        }
        c1713140uZZ.getClass();
        Intrinsics.checkNotNullParameter(visibleState, "visibleState");
        return new C1713140uZZ(visibleState, list, l, z);
    }
}
