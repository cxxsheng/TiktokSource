package X;

import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.closefriends.moment3.feed.model.MomentPageLoadMoreStatus;
import com.ss.android.ugc.aweme.closefriends.moment3.feed.model.MomentPageStatus;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mVU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1403090mVU implements InterfaceC1403140mVZ {
    public static final /* synthetic */ int n = 0;
    public final C1403170mVc a = new C1403170mVc();
    public final C983003m5<C1402430mUQ> b = new C983003m5<>();
    public final C983003m5<InterfaceC1400690mRc> c = new C983003m5<>();
    public final C983003m5<InterfaceC1400690mRc> d = new C983003m5<>();
    public final C983003m5<List<InterfaceC1400690mRc>> e = new C983003m5<>();
    public final C983003m5<Triple<Integer, Float, Integer>> f = new C983003m5<>();
    public final C983003m5<Integer> g = new C983003m5<>();
    public final C983003m5<C1402980mVJ> h = new C983003m5<>();
    public final C983003m5<MomentPageStatus> i = new C983003m5<>();
    public final C983003m5<MomentPageLoadMoreStatus> j = new C983003m5<>();
    public final C983003m5<Integer> k = new C983003m5<>();
    public final C983003m5<Boolean> l = new C983003m5<>();

    /* renamed from: m, reason: collision with root package name */
    public final C983003m5<Float> f3316m = new C983003m5<>();

    @Override // X.InterfaceC1403130mVY
    public final C1403180mVd CX() {
        return this.a;
    }

    @Override // X.InterfaceC1403130mVY
    public final C982903m4 Ek0() {
        return this.d;
    }

    @Override // X.InterfaceC1403130mVY
    public final C982903m4 LJJJI() {
        return this.i;
    }

    @Override // X.InterfaceC1403130mVY
    public final C982903m4 Zh() {
        return this.j;
    }

    @Override // X.InterfaceC1403130mVY
    public final C982903m4 d91() {
        return this.l;
    }

    @Override // X.InterfaceC1403130mVY
    public final C982903m4 dm() {
        return this.b;
    }

    @Override // X.InterfaceC1403130mVY
    public final C982903m4 ea1() {
        return this.e;
    }

    @Override // X.InterfaceC1403130mVY
    public final C982903m4 fa1() {
        return this.f3316m;
    }

    @Override // X.InterfaceC1403130mVY
    public final C982903m4 ki1() {
        return this.h;
    }

    @Override // X.InterfaceC1403130mVY
    public final C983003m5<InterfaceC1400690mRc> mb0() {
        return this.c;
    }

    @Override // X.InterfaceC1403130mVY
    public final C982903m4 r30() {
        return this.g;
    }

    @Override // X.InterfaceC1403130mVY
    public final C982903m4 y61() {
        return this.k;
    }

    @Override // X.InterfaceC1403140mVZ
    public final void Gn0(Triple<Integer, Float, Integer> triple) {
        Intrinsics.checkNotNullParameter(triple, "triple");
        this.f.setValue(triple);
    }

    @Override // X.InterfaceC1403140mVZ
    public final void IQ0(List<? extends InterfaceC1400690mRc> momentAweme) {
        Intrinsics.checkNotNullParameter(momentAweme, "momentAweme");
        this.e.setValue(momentAweme);
    }

    public final void LIZ(MomentPageLoadMoreStatus status) {
        Intrinsics.checkNotNullParameter(status, "status");
        this.j.LIZ(status);
    }

    public final void LIZIZ(MomentPageStatus status) {
        Intrinsics.checkNotNullParameter(status, "status");
        this.i.LIZ(status);
    }

    @Override // X.InterfaceC1403140mVZ
    public final void Qu0(int i) {
        this.g.setValue(Integer.valueOf(i));
    }

    @Override // X.InterfaceC1403140mVZ
    public final void lr(Function1<? super C1403170mVc, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        block.invoke(this.a);
    }

    @Override // X.InterfaceC1403140mVZ
    public final void XJ0(C1402980mVJ state) {
        InterfaceC1400690mRc interfaceC1400690mRc;
        Intrinsics.checkNotNullParameter(state, "state");
        this.h.setValue(state);
        if (state.LIZ.getSecond().floatValue() > 0.5f) {
            interfaceC1400690mRc = state.LIZJ;
        } else {
            interfaceC1400690mRc = state.LIZIZ;
        }
        if (interfaceC1400690mRc == null) {
            return;
        }
        this.c.LIZ(interfaceC1400690mRc);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x004a  */
    @Override // X.InterfaceC1403130mVY
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean r7(X.C409920FvX r7) {
        /*
            r6 = this;
            X.0mVc r0 = r6.a
            X.03m5<com.ss.android.ugc.aweme.feed.model.VideoItemParams> r0 = r0.LIZ
            java.lang.Object r1 = r0.getValue()
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r1 = (com.ss.android.ugc.aweme.feed.model.VideoItemParams) r1
            r4 = 1
            if (r1 == 0) goto L4a
            boolean r0 = r1.LJJJLL()
            if (r0 != r4) goto L4a
            if (r1 == 0) goto L62
            com.ss.android.ugc.aweme.feed.model.Aweme r5 = r1.LJJJJI()
            if (r5 == 0) goto L62
            boolean r0 = r1.LJJJLL()
            if (r0 == 0) goto L62
            androidx.fragment.app.Fragment r3 = r1.fragment
            if (r3 == 0) goto L62
            boolean r0 = r3.isAdded()
            if (r0 == 0) goto L62
            androidx.fragment.app.FragmentActivity r0 = r3.getActivity()
            if (r0 == 0) goto L62
            com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService r0 = com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService.INSTANCE
            com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarStoryService r2 = r0.getFamiliarStoryService()
            java.lang.String r1 = r1.getEventType()
            java.lang.String r0 = "getEventType(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            X.0t8P r0 = r2.LJIIL(r3, r3, r1)
            int r0 = r0.Vq(r5)
            if (r0 != 0) goto L62
        L4a:
            r1 = 0
        L4b:
            X.C1404260mXN.LIZJ(r7)
            X.03m5<X.0mVJ> r0 = r6.h
            java.lang.Object r0 = r0.getValue()
            X.0mVJ r0 = (X.C1402980mVJ) r0
            if (r0 == 0) goto L61
            int r0 = r0.LIZ()
            if (r0 != 0) goto L61
            if (r1 != 0) goto L61
            r4 = 0
        L61:
            return r4
        L62:
            r1 = 1
            goto L4b
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1403090mVU.r7(X.0FvX):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0072  */
    @Override // X.InterfaceC1403130mVY
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean uE(X.C409920FvX r9) {
        /*
            r8 = this;
            X.0mVc r0 = r8.a
            X.03m5<com.ss.android.ugc.aweme.feed.model.VideoItemParams> r0 = r0.LIZ
            java.lang.Object r0 = r0.getValue()
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = (com.ss.android.ugc.aweme.feed.model.VideoItemParams) r0
            r7 = 0
            r5 = 1
            if (r0 == 0) goto L7e
            X.0tB6 r0 = r0.mFeedContext
            if (r0 == 0) goto L7e
            com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext r0 = r0.feedDataContext()
            if (r0 == 0) goto L7e
            int r1 = r0.getCurrentPosition()
            int r0 = r0.getItemCount()
            int r0 = r0 - r5
            if (r1 != r0) goto L7e
            r6 = 0
        L24:
            X.0mVc r0 = r8.a
            X.03m5<com.ss.android.ugc.aweme.feed.model.VideoItemParams> r0 = r0.LIZ
            java.lang.Object r1 = r0.getValue()
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r1 = (com.ss.android.ugc.aweme.feed.model.VideoItemParams) r1
            if (r1 == 0) goto L72
            boolean r0 = r1.LJJJLL()
            if (r0 != r5) goto L72
            if (r1 == 0) goto L7c
            com.ss.android.ugc.aweme.feed.model.Aweme r4 = r1.LJJJJI()
            if (r4 == 0) goto L7c
            boolean r0 = r1.LJJJLL()
            if (r0 == 0) goto L7c
            androidx.fragment.app.Fragment r3 = r1.fragment
            if (r3 == 0) goto L7c
            boolean r0 = r3.isAdded()
            if (r0 == 0) goto L7c
            androidx.fragment.app.FragmentActivity r0 = r3.getActivity()
            if (r0 == 0) goto L7c
            com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService r0 = com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService.INSTANCE
            com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarStoryService r2 = r0.getFamiliarStoryService()
            java.lang.String r1 = r1.getEventType()
            java.lang.String r0 = "getEventType(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            X.0t8P r0 = r2.LJIIL(r3, r3, r1)
            int r1 = r0.Vq(r4)
            int r0 = r0.o90(r4)
            int r0 = r0 - r5
            if (r1 != r0) goto L7c
        L72:
            r0 = 0
        L73:
            X.C1404260mXN.LIZJ(r9)
            if (r6 != 0) goto L7a
            if (r0 == 0) goto L7b
        L7a:
            r7 = 1
        L7b:
            return r7
        L7c:
            r0 = 1
            goto L73
        L7e:
            r6 = 1
            goto L24
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1403090mVU.uE(X.0FvX):boolean");
    }

    @Override // X.InterfaceC1403140mVZ
    public final void c50(C1402430mUQ model, InterfaceC1400690mRc momentAweme) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(momentAweme, "momentAweme");
        if (!Intrinsics.areEqual(this.b.getValue(), model)) {
            this.b.setValue(model);
        }
        if (!Intrinsics.areEqual(this.d.getValue(), momentAweme)) {
            this.d.setValue(momentAweme);
        }
        this.c.LIZ(momentAweme);
    }

    @Override // X.InterfaceC1403140mVZ
    public final void o11(float f, int i, boolean z) {
        this.f3316m.LIZ(Float.valueOf(f));
        this.l.setValue(Boolean.valueOf(z));
        this.k.LIZ(Integer.valueOf(i));
    }

    @Override // X.InterfaceC1403140mVZ
    public final void tX(final int i, final List curMomentAwemeList, final boolean z) {
        Intrinsics.checkNotNullParameter(curMomentAwemeList, "curMomentAwemeList");
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "MomentFeedStateBridge_onRepoStatePageStatusLiveData");
        transmitHandler.post(new Runnable() { // from class: X.0mVT
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                List<InterfaceC1400690mRc> list = curMomentAwemeList;
                Intrinsics.checkNotNullParameter(list, "<this>");
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (!Intrinsics.areEqual(obj, C1402590mUg.LIZJ) && !Intrinsics.areEqual(obj, C1402600mUh.LIZJ)) {
                        Intrinsics.areEqual(obj, C1402610mUi.LIZJ);
                    }
                    arrayList.add(obj);
                }
                boolean zIsEmpty = arrayList.isEmpty();
                int i2 = i;
                if (i2 != -1) {
                    if (i2 != 0) {
                        if (i2 != 1) {
                            if (i2 == 2) {
                                C1403090mVU c1403090mVU = this;
                                if (zIsEmpty) {
                                    c1403090mVU.LIZIZ(MomentPageStatus.ERROR);
                                    return;
                                } else {
                                    c1403090mVU.LIZ(MomentPageLoadMoreStatus.LOADING_MORE_ERROR);
                                    return;
                                }
                            }
                            return;
                        }
                        C1403090mVU c1403090mVU2 = this;
                        if (zIsEmpty) {
                            c1403090mVU2.LIZIZ(MomentPageStatus.EMPTY);
                            c1403090mVU2.LIZ(MomentPageLoadMoreStatus.LOADING_FINISH);
                            return;
                        } else {
                            c1403090mVU2.LIZIZ(MomentPageStatus.NORMAL);
                            c1403090mVU2.LIZ(MomentPageLoadMoreStatus.LOADING_FINISH);
                            return;
                        }
                    }
                    C1403090mVU c1403090mVU3 = this;
                    if (zIsEmpty) {
                        c1403090mVU3.LIZIZ(MomentPageStatus.LOADING);
                        return;
                    } else {
                        c1403090mVU3.LIZ(MomentPageLoadMoreStatus.LOADING_MORE);
                        return;
                    }
                }
                C1403090mVU c1403090mVU4 = this;
                boolean z2 = z;
                if (zIsEmpty) {
                    c1403090mVU4.LIZIZ(MomentPageStatus.NONE);
                    c1403090mVU4.LIZ(MomentPageLoadMoreStatus.NORMAL);
                    return;
                }
                c1403090mVU4.LIZIZ(MomentPageStatus.NORMAL);
                if (z2) {
                    c1403090mVU4.LIZ(MomentPageLoadMoreStatus.NORMAL);
                } else {
                    c1403090mVU4.LIZ(MomentPageLoadMoreStatus.LOADING_FINISH);
                }
            }
        });
    }
}
