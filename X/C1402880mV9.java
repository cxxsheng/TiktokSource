package X;

import com.ss.android.ugc.aweme.closefriends.moment3.container.route.MomentFeedPageParam;
import com.ss.android.ugc.aweme.closefriends.moment3.feed.model.MomentPageLoadMoreStatus;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Triple;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mV9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1402880mV9 extends QViewModel implements InterfaceC1403130mVY {
    public static final /* synthetic */ int p = 0;
    public final /* synthetic */ InterfaceC1403130mVY a;
    public final QArchLiveData<Boolean> b;
    public final QArchLiveData<Triple<Integer, Integer, Float>> c;
    public final QArchLiveData<String> d;
    public final QArchLiveData<String> e;
    public final QArchLiveData<String> f;
    public final QArchLiveData<String> g;
    public final QArchLiveData<MomentFeedPageParam> h;
    public final QArchLiveData<String> i;
    public final C983003m5<List<C1402430mUQ>> j;
    public final C983003m5<List<InterfaceC1400690mRc>> k;
    public final C983003m5<List<InterfaceC1400690mRc>> l;

    /* renamed from: m, reason: collision with root package name */
    public final ConcurrentHashMap<String, InterfaceC1400690mRc> f3315m;
    public final ConcurrentHashMap<String, InterfaceC1400690mRc> n;
    public boolean o;

    @Override // X.InterfaceC1403130mVY
    public final C982903m4<InterfaceC1400690mRc> Ek0() {
        return this.a.Ek0();
    }

    @Override // X.InterfaceC1403130mVY
    public final C982903m4<MomentPageLoadMoreStatus> Zh() {
        return this.a.Zh();
    }

    @Override // X.InterfaceC1403130mVY
    public final C982903m4<C1402430mUQ> dm() {
        return this.a.dm();
    }

    @Override // X.InterfaceC1403130mVY
    public final C982903m4<C1402980mVJ> ki1() {
        return this.a.ki1();
    }

    @Override // X.InterfaceC1403130mVY
    public final C983003m5<InterfaceC1400690mRc> mb0() {
        return this.a.mb0();
    }

    public final InterfaceC1400690mRc Yk1(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        String str = "";
        if (C21629519e6.LJJLI(aweme)) {
            ConcurrentHashMap<String, InterfaceC1400690mRc> concurrentHashMap = this.n;
            String aid = aweme.getAid();
            if (aid == null) {
                aid = "";
            }
            InterfaceC1400690mRc interfaceC1400690mRc = concurrentHashMap.get(aid);
            if (interfaceC1400690mRc == null) {
                List listLIZJ = C1403050mVQ.LIZJ(CollectionsKt__CollectionsJVMKt.listOf(aweme));
                if (listLIZJ != null && (interfaceC1400690mRc = (InterfaceC1400690mRc) CollectionsKt___CollectionsKt.firstOrNull(listLIZJ)) != null) {
                    ConcurrentHashMap<String, InterfaceC1400690mRc> concurrentHashMap2 = this.n;
                    String aid2 = aweme.getAid();
                    if (aid2 != null) {
                        str = aid2;
                    }
                    concurrentHashMap2.put(str, interfaceC1400690mRc);
                } else {
                    return new C2397081Ilr(aweme, null);
                }
            }
            return interfaceC1400690mRc;
        }
        ConcurrentHashMap<String, InterfaceC1400690mRc> concurrentHashMap3 = this.f3315m;
        String aid3 = aweme.getAid();
        if (aid3 != null) {
            str = aid3;
        }
        InterfaceC1400690mRc interfaceC1400690mRc2 = concurrentHashMap3.get(str);
        if (interfaceC1400690mRc2 == null) {
            return C1403060mVR.LIZ(aweme);
        }
        return interfaceC1400690mRc2;
    }

    public C1402880mV9(InterfaceC1403140mVZ feedBridge) {
        Intrinsics.checkNotNullParameter(feedBridge, "feedBridge");
        this.a = feedBridge;
        QArchLiveData<Boolean> qArchLiveData = new QArchLiveData<>();
        qArchLiveData.setValue(Boolean.FALSE);
        this.b = qArchLiveData;
        QArchLiveData<Triple<Integer, Integer, Float>> qArchLiveData2 = new QArchLiveData<>();
        qArchLiveData2.setValue(new Triple<>(0, 1000, Float.valueOf(0.0f)));
        this.c = qArchLiveData2;
        this.d = new QArchLiveData<>();
        this.e = new QArchLiveData<>();
        new QArchLiveData();
        this.f = new QArchLiveData<>();
        this.g = new QArchLiveData<>();
        this.h = new QArchLiveData<>();
        this.i = new QArchLiveData<>();
        this.j = new C983003m5<>();
        this.k = new C983003m5<>();
        this.l = new C983003m5<>();
        this.f3315m = new ConcurrentHashMap<>();
        this.n = new ConcurrentHashMap<>();
    }

    /* JADX WARN: Removed duplicated region for block: B:44:? A[RETURN, SYNTHETIC] */
    @kotlin.Deprecated(message = "由 getMomentAweme 替换")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1402430mUQ Zk1(com.ss.android.ugc.aweme.feed.model.Aweme r7) {
        /*
            r6 = this;
            java.lang.String r0 = "aweme"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            X.0mRc r5 = r6.Yk1(r7)
            boolean r0 = r5 instanceof X.InterfaceC1401630mT8
            r4 = 0
            if (r0 == 0) goto L55
            X.03m5<java.util.List<X.0mUQ>> r0 = r6.j
            java.lang.Object r0 = r0.getValue()
            java.util.List r0 = (java.util.List) r0
            if (r0 == 0) goto L4b
            java.util.Iterator r3 = r0.iterator()
        L1c:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L47
            java.lang.Object r2 = r3.next()
            r1 = r2
            X.0mUQ r1 = (X.C1402430mUQ) r1
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r1.LIZ
            if (r0 != 0) goto L1c
            com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel r0 = r1.LIZJ
            if (r0 == 0) goto L53
            java.lang.String r1 = r0.getPublishId()
        L35:
            r0 = r5
            X.0mT8 r0 = (X.InterfaceC1401630mT8) r0
            com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel r0 = r0.getPublishModel()
            java.lang.String r0 = r0.getPublishId()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L1c
            r4 = r2
        L47:
            X.0mUQ r4 = (X.C1402430mUQ) r4
        L49:
            if (r4 != 0) goto L52
        L4b:
            X.0mUQ r4 = new X.0mUQ
            r4.<init>()
            r4.LIZ = r7
        L52:
            return r4
        L53:
            r1 = r4
            goto L35
        L55:
            X.03m5<java.util.List<X.0mUQ>> r0 = r6.j
            java.lang.Object r0 = r0.getValue()
            java.util.List r0 = (java.util.List) r0
            if (r0 == 0) goto L4b
            java.util.Iterator r3 = r0.iterator()
        L63:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L87
            java.lang.Object r2 = r3.next()
            r0 = r2
            X.0mUQ r0 = (X.C1402430mUQ) r0
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.LIZ
            if (r0 == 0) goto L8a
            java.lang.String r1 = r0.getAid()
        L78:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.LJII()
            java.lang.String r0 = r0.getAid()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L63
            r4 = r2
        L87:
            X.0mUQ r4 = (X.C1402430mUQ) r4
            goto L49
        L8a:
            r1 = r4
            goto L78
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1402880mV9.Zk1(com.ss.android.ugc.aweme.feed.model.Aweme):X.0mUQ");
    }
}
