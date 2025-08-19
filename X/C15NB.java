package X;

import com.ss.android.ugc.aweme.im.streak.constant.StreakLevel;
import com.ss.android.ugc.aweme.im.streak.constant.StreakState;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15NB, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15NB implements Comparable<C15NB> {
    public final StreakState a;
    public final int b;
    public final String c;
    public final int d;
    public final int e;
    public final Integer f;
    public final String g;
    public final String h;
    public final C1747820vTV i;
    public final C0CVJ j;
    public final C15NK k;
    public final Map<String, String> l;

    /* renamed from: m, reason: collision with root package name */
    public final Map<String, String> f4172m;
    public final List<String> n;
    public final String o;
    public final Map<String, String> p;
    public final String q;
    public final long r;
    public transient boolean s;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public C15NB() {
        int i = 0;
        this(null, i, 0 == true ? 1 : 0, i, i, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 262143);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C15NB)) {
            return false;
        }
        C15NB c15nb = (C15NB) obj;
        return this.a == c15nb.a && this.b == c15nb.b && Intrinsics.areEqual(this.c, c15nb.c) && this.d == c15nb.d && this.e == c15nb.e && Intrinsics.areEqual(this.f, c15nb.f) && Intrinsics.areEqual(this.g, c15nb.g) && Intrinsics.areEqual(this.h, c15nb.h) && Intrinsics.areEqual(this.i, c15nb.i) && Intrinsics.areEqual(this.j, c15nb.j) && Intrinsics.areEqual(this.k, c15nb.k) && Intrinsics.areEqual(this.l, c15nb.l) && Intrinsics.areEqual(this.f4172m, c15nb.f4172m) && Intrinsics.areEqual(this.n, c15nb.n) && Intrinsics.areEqual(this.o, c15nb.o) && Intrinsics.areEqual(this.p, c15nb.p) && Intrinsics.areEqual(this.q, c15nb.q) && this.r == c15nb.r;
    }

    public final int hashCode() {
        int iHashCode = ((((((((this.a.hashCode() * 31) + this.b) * 31) + this.c.hashCode()) * 31) + this.d) * 31) + this.e) * 31;
        Integer num = this.f;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.g;
        int iHashCode3 = (((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31) + this.h.hashCode()) * 31;
        C1747820vTV c1747820vTV = this.i;
        int iHashCode4 = (iHashCode3 + (c1747820vTV == null ? 0 : c1747820vTV.hashCode())) * 31;
        C0CVJ c0cvj = this.j;
        int iHashCode5 = (iHashCode4 + (c0cvj == null ? 0 : c0cvj.hashCode())) * 31;
        C15NK c15nk = this.k;
        int iHashCode6 = (iHashCode5 + (c15nk == null ? 0 : c15nk.hashCode())) * 31;
        Map<String, String> map = this.l;
        int iHashCode7 = (iHashCode6 + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, String> map2 = this.f4172m;
        int iHashCode8 = (iHashCode7 + (map2 == null ? 0 : map2.hashCode())) * 31;
        List<String> list = this.n;
        int iHashCode9 = (iHashCode8 + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.o;
        int iHashCode10 = (((iHashCode9 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.p.hashCode()) * 31;
        String str3 = this.q;
        int iHashCode11 = (iHashCode10 + (str3 != null ? str3.hashCode() : 0)) * 31;
        long j = this.r;
        return iHashCode11 + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        return "StreakBizData(streakState=" + this.a + ", chatDays=" + this.b + ", level=" + this.c + ", recoverDay=" + this.d + ", recoverNeedDays=" + this.e + ", recoverDDL=" + this.f + ", text=" + this.g + ", conversationId=" + this.h + ", petBizData=" + this.i + ", petSpaceBizData=" + this.j + ", preFlameParenting=" + this.k + ", versionMap=" + this.l + ", coreInfoExtRef=" + this.f4172m + ", textStyle=" + this.n + ", simplifyText=" + this.o + ", mobParams=" + this.p + ", relation=" + this.q + ", updateTimeMs=" + this.r + ')';
    }

    @Override // java.lang.Comparable
    /* renamed from: LIZIZ, reason: merged with bridge method [inline-methods] */
    public final int compareTo(C15NB other) {
        int state;
        int state2;
        Intrinsics.checkNotNullParameter(other, "other");
        StreakState streakState = this.a;
        StreakState streakState2 = other.a;
        if (streakState != streakState2) {
            state2 = streakState2.getState();
            state = this.a.getState();
        } else {
            state = this.e;
            state2 = other.e;
            if (state == state2) {
                return 0;
            }
        }
        return state2 - state;
    }

    public /* synthetic */ C15NB(StreakState streakState, int i, String str, int i2, int i3, Integer num, String str2, String str3, C1747820vTV c1747820vTV, C0CVJ c0cvj, C15NK c15nk, Map map, Map map2, List list, String str4, int i4) {
        this((i4 & 1) != 0 ? StreakState.LIGHT_DOWN : streakState, (i4 & 2) != 0 ? 0 : i, (i4 & 4) != 0 ? StreakLevel.LEVEL_NO_LEVEL.getLevel() : str, (i4 & 8) != 0 ? 0 : i2, (i4 & 16) != 0 ? 0 : i3, (i4 & 32) != 0 ? null : num, (i4 & 64) != 0 ? null : str2, (i4 & 128) != 0 ? "" : str3, (i4 & 256) != 0 ? null : c1747820vTV, (i4 & 512) != 0 ? null : c0cvj, (i4 & 1024) != 0 ? null : c15nk, (i4 & 2048) != 0 ? null : map, (i4 & 4096) != 0 ? null : map2, (i4 & 8192) != 0 ? null : list, (i4 & 16384) != 0 ? null : str4, (i4 & 32768) != 0 ? MapsKt__MapsKt.emptyMap() : null, null, 0L);
    }

    public C15NB(StreakState streakState, int i, String level, int i2, int i3, Integer num, String str, String conversationId, C1747820vTV c1747820vTV, C0CVJ c0cvj, C15NK c15nk, Map<String, String> map, Map<String, String> map2, List<String> list, String str2, Map<String, String> mobParams, String str3, long j) {
        Intrinsics.checkNotNullParameter(streakState, "streakState");
        Intrinsics.checkNotNullParameter(level, "level");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        this.a = streakState;
        this.b = i;
        this.c = level;
        this.d = i2;
        this.e = i3;
        this.f = num;
        this.g = str;
        this.h = conversationId;
        this.i = c1747820vTV;
        this.j = c0cvj;
        this.k = c15nk;
        this.l = map;
        this.f4172m = map2;
        this.n = list;
        this.o = str2;
        this.p = mobParams;
        this.q = str3;
        this.r = j;
    }
}
