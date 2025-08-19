package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.inputtips.idletips.smartassistant.model.ws.RecommendQuickReply;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.inputtips.idletips.smartassistant.model.ws.SuggestMsg;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uZd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1713180uZd implements InterfaceC1713170uZc {
    public final C1713150uZa a;
    public final List<SuggestMsg> b;
    public final Long c;
    public final List<RecommendQuickReply> d;
    public final Boolean e;

    public C1713180uZd() {
        this(null, 31);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1713180uZd)) {
            return false;
        }
        C1713180uZd c1713180uZd = (C1713180uZd) obj;
        return Intrinsics.areEqual(this.a, c1713180uZd.a) && Intrinsics.areEqual(this.b, c1713180uZd.b) && Intrinsics.areEqual(this.c, c1713180uZd.c) && Intrinsics.areEqual(this.d, c1713180uZd.d) && Intrinsics.areEqual(this.e, c1713180uZd.e);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        List<SuggestMsg> list = this.b;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Long l = this.c;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        List<RecommendQuickReply> list2 = this.d;
        int iHashCode4 = (iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Boolean bool = this.e;
        return iHashCode4 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SmartAssistantCombinedState(visibleState=");
        sb.append(this.a);
        sb.append(", suggestMsgList=");
        sb.append(this.b);
        sb.append(", recommendId=");
        sb.append(this.c);
        sb.append(", quickReplyList=");
        sb.append(this.d);
        sb.append(", isHotUpdate=");
        sb.append(this.e);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC1713170uZc
    public final C1713150uZa LIZJ() {
        return this.a;
    }

    public /* synthetic */ C1713180uZd(C1713150uZa c1713150uZa, int i) {
        this((i & 1) != 0 ? new C1713150uZa(false, false) : c1713150uZa, null, null, null, null);
    }

    public C1713180uZd(C1713150uZa visibleState, List<SuggestMsg> list, Long l, List<RecommendQuickReply> list2, Boolean bool) {
        Intrinsics.checkNotNullParameter(visibleState, "visibleState");
        this.a = visibleState;
        this.b = list;
        this.c = l;
        this.d = list2;
        this.e = bool;
    }

    public static C1713180uZd LIZ(C1713180uZd c1713180uZd, C1713150uZa c1713150uZa, List list, Long l, List list2, Boolean bool, int i) {
        Boolean bool2 = bool;
        List list3 = list2;
        Long l2 = l;
        List list4 = list;
        C1713150uZa visibleState = c1713150uZa;
        if ((i & 1) != 0) {
            visibleState = c1713180uZd.a;
        }
        if ((i & 2) != 0) {
            list4 = c1713180uZd.b;
        }
        if ((i & 4) != 0) {
            l2 = c1713180uZd.c;
        }
        if ((i & 8) != 0) {
            list3 = c1713180uZd.d;
        }
        if ((i & 16) != 0) {
            bool2 = c1713180uZd.e;
        }
        c1713180uZd.getClass();
        Intrinsics.checkNotNullParameter(visibleState, "visibleState");
        return new C1713180uZd(visibleState, list4, l2, list3, bool2);
    }
}
