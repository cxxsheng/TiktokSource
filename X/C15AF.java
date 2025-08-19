package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.notification.general.view.rips.state.LoadingState;
import com.ss.android.ugc.aweme.rips.State;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15AF, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C15AF implements State {
    public LoadingState a;
    public C15AH b;
    public C15AK c;
    public BaseNotice d;
    public List<? extends BaseNotice> e;
    public boolean f;
    public Integer g;
    public C15AN h;

    public C15AF() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C15AF)) {
            return false;
        }
        C15AF c15af = (C15AF) obj;
        return this.a == c15af.a && Intrinsics.areEqual(this.b, c15af.b) && Intrinsics.areEqual(this.c, c15af.c) && Intrinsics.areEqual(this.d, c15af.d) && Intrinsics.areEqual(this.e, c15af.e) && this.f == c15af.f && Intrinsics.areEqual(this.g, c15af.g) && Intrinsics.areEqual(this.h, c15af.h);
    }

    public final int hashCode() {
        LoadingState loadingState = this.a;
        int iHashCode = (loadingState == null ? 0 : loadingState.hashCode()) * 31;
        C15AH c15ah = this.b;
        int iHashCode2 = (iHashCode + (c15ah == null ? 0 : c15ah.hashCode())) * 31;
        C15AK c15ak = this.c;
        int iHashCode3 = (iHashCode2 + (c15ak == null ? 0 : c15ak.hashCode())) * 31;
        BaseNotice baseNotice = this.d;
        int iHashCode4 = (iHashCode3 + (baseNotice == null ? 0 : baseNotice.hashCode())) * 31;
        List<? extends BaseNotice> list = this.e;
        int iHashCode5 = (((iHashCode4 + (list == null ? 0 : list.hashCode())) * 31) + (this.f ? 1231 : 1237)) * 31;
        Integer num = this.g;
        int iHashCode6 = (iHashCode5 + (num == null ? 0 : num.hashCode())) * 31;
        C15AN c15an = this.h;
        return iHashCode6 + (c15an != null ? c15an.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GeneralNoticeContentState(loadingState=");
        sb.append(this.a);
        sb.append(", onRefreshResult=");
        sb.append(this.b);
        sb.append(", onLoadMoreResult=");
        sb.append(this.c);
        sb.append(", singleNoticeUpdate=");
        sb.append(this.d);
        sb.append(", list=");
        sb.append(this.e);
        sb.append(", resetLoadingView=");
        sb.append(this.f);
        sb.append(", adapterUnreadCount=");
        sb.append(this.g);
        sb.append(", vcdInfo=");
        sb.append(this.h);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C15AF(int i) {
        int i2 = 0;
        this(null, new C15AH(i2), new C15AK(i2), null, null, true, null, null);
    }

    public C15AF(LoadingState loadingState, C15AH c15ah, C15AK c15ak, BaseNotice baseNotice, List<? extends BaseNotice> list, boolean z, Integer num, C15AN c15an) {
        this.a = loadingState;
        this.b = c15ah;
        this.c = c15ak;
        this.d = baseNotice;
        this.e = list;
        this.f = z;
        this.g = num;
        this.h = c15an;
    }

    public static C15AF LIZ(C15AF c15af, LoadingState loadingState, C15AH c15ah, C15AK c15ak, BaseNotice baseNotice, List list, boolean z, Integer num, C15AN c15an, int i) {
        C15AN c15an2 = c15an;
        Integer num2 = num;
        boolean z2 = z;
        List list2 = list;
        BaseNotice baseNotice2 = baseNotice;
        C15AK c15ak2 = c15ak;
        C15AH c15ah2 = c15ah;
        LoadingState loadingState2 = loadingState;
        if ((i & 1) != 0) {
            loadingState2 = c15af.a;
        }
        if ((i & 2) != 0) {
            c15ah2 = c15af.b;
        }
        if ((i & 4) != 0) {
            c15ak2 = c15af.c;
        }
        if ((i & 8) != 0) {
            baseNotice2 = c15af.d;
        }
        if ((i & 16) != 0) {
            list2 = c15af.e;
        }
        if ((i & 32) != 0) {
            z2 = c15af.f;
        }
        if ((i & 64) != 0) {
            num2 = c15af.g;
        }
        if ((i & 128) != 0) {
            c15an2 = c15af.h;
        }
        c15af.getClass();
        return new C15AF(loadingState2, c15ah2, c15ak2, baseNotice2, list2, z2, num2, c15an2);
    }
}
