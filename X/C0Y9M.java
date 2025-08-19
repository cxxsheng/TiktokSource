package X;

import android.view.View;
import com.bytedance.android.livesdkapi.paidlive.IPaidLivePresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.search.components.tool.ChannelLogDataWrapper;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Y9M, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Y9M implements InterfaceC873370Y7w {
    public C0Y11 a;
    public a0 b;
    public ScrollStateObserver c;
    public InterfaceC872110Y3a d;
    public int e;
    public Aweme f;
    public ItemMobParam g;
    public InterfaceC909240Zex h;
    public IPaidLivePresenter i;
    public boolean j;
    public boolean k;
    public C0Y9R l;

    /* renamed from: m, reason: collision with root package name */
    public final ChannelLogDataWrapper f2550m;
    public C0YBF n;
    public AbstractC874830YDm o;
    public InterfaceC873680Y9b p;
    public InterfaceC872300Y3t q;
    public View r;
    public C0Y4L s;

    public C0Y9M() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0Y9M)) {
            return false;
        }
        C0Y9M c0y9m = (C0Y9M) obj;
        return Intrinsics.areEqual(this.a, c0y9m.a) && Intrinsics.areEqual(this.b, c0y9m.b) && Intrinsics.areEqual(this.c, c0y9m.c) && Intrinsics.areEqual(this.d, c0y9m.d) && this.e == c0y9m.e && Intrinsics.areEqual(this.f, c0y9m.f) && Intrinsics.areEqual(this.g, c0y9m.g) && Intrinsics.areEqual(this.h, c0y9m.h) && Intrinsics.areEqual(this.i, c0y9m.i) && this.j == c0y9m.j && this.k == c0y9m.k && Intrinsics.areEqual(this.l, c0y9m.l) && Intrinsics.areEqual(this.f2550m, c0y9m.f2550m) && Intrinsics.areEqual(this.n, c0y9m.n) && Intrinsics.areEqual(this.o, c0y9m.o) && Intrinsics.areEqual(this.p, c0y9m.p);
    }

    public final int hashCode() {
        C0Y11 c0y11 = this.a;
        int iHashCode = (c0y11 == null ? 0 : c0y11.hashCode()) * 31;
        a0 a0Var = this.b;
        int iHashCode2 = (iHashCode + (a0Var == null ? 0 : a0Var.hashCode())) * 31;
        ScrollStateObserver scrollStateObserver = this.c;
        int iHashCode3 = (iHashCode2 + (scrollStateObserver == null ? 0 : scrollStateObserver.hashCode())) * 31;
        InterfaceC872110Y3a interfaceC872110Y3a = this.d;
        int iHashCode4 = (((iHashCode3 + (interfaceC872110Y3a == null ? 0 : interfaceC872110Y3a.hashCode())) * 31) + this.e) * 31;
        Aweme aweme = this.f;
        int iHashCode5 = (iHashCode4 + (aweme == null ? 0 : aweme.hashCode())) * 31;
        ItemMobParam itemMobParam = this.g;
        int iHashCode6 = (iHashCode5 + (itemMobParam == null ? 0 : itemMobParam.hashCode())) * 31;
        InterfaceC909240Zex interfaceC909240Zex = this.h;
        int iHashCode7 = (iHashCode6 + (interfaceC909240Zex == null ? 0 : interfaceC909240Zex.hashCode())) * 31;
        IPaidLivePresenter iPaidLivePresenter = this.i;
        int iHashCode8 = (((((iHashCode7 + (iPaidLivePresenter == null ? 0 : iPaidLivePresenter.hashCode())) * 31) + (this.j ? 1231 : 1237)) * 31) + (this.k ? 1231 : 1237)) * 31;
        C0Y9R c0y9r = this.l;
        int iHashCode9 = (iHashCode8 + (c0y9r == null ? 0 : c0y9r.hashCode())) * 31;
        ChannelLogDataWrapper channelLogDataWrapper = this.f2550m;
        int iHashCode10 = (iHashCode9 + (channelLogDataWrapper == null ? 0 : channelLogDataWrapper.hashCode())) * 31;
        C0YBF c0ybf = this.n;
        int iHashCode11 = (iHashCode10 + (c0ybf == null ? 0 : c0ybf.hashCode())) * 31;
        AbstractC874830YDm abstractC874830YDm = this.o;
        int iHashCode12 = (iHashCode11 + (abstractC874830YDm == null ? 0 : abstractC874830YDm.hashCode())) * 31;
        InterfaceC873680Y9b interfaceC873680Y9b = this.p;
        return iHashCode12 + (interfaceC873680Y9b != null ? interfaceC873680Y9b.hashCode() : 0);
    }

    public final String toString() {
        return "SearchLiveDataProvider(mPlayVideoObserver=" + this.a + ", mScrollStateManager=" + this.b + ", mScrollStateObserver=" + this.c + ", searchMediaLiveHelper=" + this.d + ", rank=" + this.e + ", aweme=" + this.f + ", itemMobParam=" + this.g + ", mLivePlayHelper=" + this.h + ", mPaidLivePresenter=" + this.i + ", mLiveStarted=" + this.j + ", mAttached=" + this.k + ", customCover=" + this.l + ", channelLogDataWrapper=" + this.f2550m + ", mobListener=" + this.n + ", defaultSearchLivePlayListener=" + this.o + ", parent=" + this.p + ')';
    }

    @Override // X.InterfaceC873370Y7w
    public final Aweme getAweme() {
        return this.f;
    }

    public C0Y9M(int i) {
        this.a = null;
        this.b = null;
        this.c = null;
        this.d = null;
        this.e = -1;
        this.f = null;
        this.g = null;
        this.h = null;
        this.i = null;
        this.j = false;
        this.k = false;
        this.l = null;
        this.f2550m = null;
        this.n = null;
        this.o = null;
        this.p = null;
    }
}
