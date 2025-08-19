package X;

import X.AbstractC321330Cbw;
import android.content.Context;
import android.content.res.Resources;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import androidx.core.view.ViewCompat;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.opt.ab.ShoppingDetailPageOptimizeAB;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv4.data.FindSameSource;
import com.bytedance.android.shopping.anchorv4.dto.base.Action;
import com.bytedance.android.shopping.anchorv4.voavhs.base.design.ActionHubAccessor;
import com.bytedance.android.shopping.anchorv4.voavhs.base.extensions.ExtensionsKt;
import com.bytedance.android.shopping.anchorv4.voavhs.head.AnchorV4HeadViewPager$enableOptimize$2;
import com.bytedance.android.shopping.anchorv4.voavhs.head.AnchorV4HeadViewPager$headViewHolders$2;
import com.bytedance.android.shopping.anchorv4.voavhs.head.CommonFindSameElement;
import com.bytedance.android.shopping.anchorv4.voavhs.head.base.HeadViewHolderBuilder;
import com.bytedance.android.shopping.anchorv4.voavhs.head.base.HeadViewType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0CcX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C321700CcX extends ViewPager implements InterfaceC321630CcQ, C0CUM, ActionHubAccessor, InterfaceC319430CXi {
    public final C320340CaL a;
    public final InterfaceC321340Cbx b;
    public final InterfaceC320350CaM c;
    public float d;
    public float e;
    public boolean f;
    public final Lazy g;
    public InterfaceC317920CRn h;
    public C329450Cp2 i;
    public HeadViewHolderBuilder j;
    public List<? extends List<Integer>> k;
    public final List<Integer> l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f1452m;
    public InterfaceC319430CXi n;
    public final Lazy o;
    public float p;
    public boolean q;
    public Function1<? super HeadViewHolderBuilder, Unit> r;

    @Override // X.InterfaceC319430CXi
    public final Function0<Unit> I(Action action) {
        return null;
    }

    @Override // com.bytedance.android.shopping.anchorv4.voavhs.base.design.ActionHubAccessor
    public final Action associatedAction() {
        return null;
    }

    @Override // com.bytedance.android.shopping.anchorv4.voavhs.base.design.ActionHubAccessor
    public final Object descriptionVO() {
        return null;
    }

    @Override // com.bytedance.android.shopping.anchorv4.voavhs.base.design.ActionHubAccessor
    public final InterfaceC319430CXi actionHub() {
        return this.n;
    }

    @Override // com.bytedance.android.shopping.anchorv4.voavhs.base.design.ActionHubAccessor
    public final void dispatchPossibleShow() {
        ActionHubAccessor.DefaultImpls.LIZIZ(this);
    }

    public final List<Integer> getLastPosition() {
        return this.l;
    }

    public final InterfaceC317920CRn getOnHolderIndicatorChangedListener() {
        return this.h;
    }

    public final C320340CaL getTabLogicInterceptor() {
        return this.a;
    }

    private final ArrayList<AbstractC321330Cbw> getHeadViewHolders() {
        return (ArrayList) this.g.getValue();
    }

    public final boolean getEnableOptimize() {
        return ((Boolean) this.o.getValue()).booleanValue();
    }

    public final int getTotalBuilderCount() {
        return getHeadViewHolders().size();
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.q) {
            requestLayout();
            this.q = false;
        }
    }

    public final String getCurrentImageUri() {
        ECUrlModel eCUrlModel;
        HeadViewHolderBuilder headViewHolderBuilder = this.j;
        if (headViewHolderBuilder == null) {
            return null;
        }
        int currentItem = getCurrentItem();
        List<C320660Car> list = headViewHolderBuilder.LJ;
        if (list == null || list.size() <= currentItem || currentItem < 0 || list.get(currentItem).LIZ != HeadViewType.PICTURE.getType() || (eCUrlModel = list.get(currentItem).LIZIZ) == null) {
            return null;
        }
        return eCUrlModel.getUri();
    }

    public final List<Pair<C322460Cdl, String>> getGalleryDisplayData() {
        ArrayList<AbstractC321330Cbw> headViewHolders = getHeadViewHolders();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(headViewHolders, 10));
        Iterator<AbstractC321330Cbw> it = headViewHolders.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().LJI());
        }
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            arrayList2.add(CollectionsKt__CollectionsKt.emptyList());
        }
        int size2 = arrayList.size();
        for (int i2 = 0; i2 < size2; i2++) {
            Iterable iterable = (Iterable) arrayList.get(i2);
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10));
            Iterator it2 = iterable.iterator();
            while (it2.hasNext()) {
                it2.next();
                arrayList3.add(0);
            }
            arrayList2.set(i2, arrayList3);
        }
        this.k = arrayList2;
        ArrayList arrayList4 = new ArrayList();
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            arrayList4.addAll((List) it3.next());
        }
        return arrayList4;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0087 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006b A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.bytedance.android.ec.model.ECUrlModel> getTotalBottomTabCount() {
        /*
            r10 = this;
            com.bytedance.android.shopping.anchorv4.voavhs.head.base.HeadViewHolderBuilder r6 = r10.j
            r5 = 0
            if (r6 == 0) goto La1
            r0 = 3
            java.lang.String[] r2 = new java.lang.String[r0]
            com.bytedance.android.shopping.anchorv4.voavhs.head.base.HeadViewType r0 = com.bytedance.android.shopping.anchorv4.voavhs.head.base.HeadViewType.SIZE
            java.lang.String r1 = r0.getType()
            r0 = 0
            r2[r0] = r1
            com.bytedance.android.shopping.anchorv4.voavhs.head.base.HeadViewType r0 = com.bytedance.android.shopping.anchorv4.voavhs.head.base.HeadViewType.FIND_SAME
            java.lang.String r1 = r0.getType()
            r0 = 1
            r2[r0] = r1
            com.bytedance.android.shopping.anchorv4.voavhs.head.base.HeadViewType r0 = com.bytedance.android.shopping.anchorv4.voavhs.head.base.HeadViewType.COMMENT
            java.lang.String r1 = r0.getType()
            r0 = 2
            r2[r0] = r1
            java.util.List r4 = kotlin.collections.CollectionsKt.listOf(r2)
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.List<X.0Car> r0 = r6.LJ
            if (r0 == 0) goto La0
            java.util.Iterator r9 = r0.iterator()
        L34:
            boolean r0 = r9.hasNext()
            if (r0 == 0) goto La0
            java.lang.Object r8 = r9.next()
            X.0Car r8 = (X.C320660Car) r8
            java.util.Map<java.lang.String, ? extends X.0CXC> r1 = r6.LJI
            java.lang.String r0 = r8.LIZ
            java.lang.Object r0 = r1.get(r0)
            X.0CXC r0 = (X.C0CXC) r0
            if (r0 == 0) goto L52
            java.util.List r7 = r0.LJ(r8)
            if (r7 != 0) goto L56
        L52:
            java.util.List r7 = kotlin.collections.CollectionsKt.emptyList()
        L56:
            boolean r0 = r4 instanceof java.util.Collection
            if (r0 == 0) goto L6f
            r0 = r4
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L6f
        L63:
            boolean r0 = r7.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto L87
            r3.addAll(r7)
            goto L34
        L6f:
            java.util.Iterator r2 = r4.iterator()
        L73:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L63
            java.lang.Object r1 = r2.next()
            java.lang.String r0 = r8.LIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            r0 = r0 ^ 1
            if (r0 != 0) goto L73
        L87:
            boolean r0 = r7.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto L9c
            int r1 = r7.size()
            r0 = 0
        L94:
            if (r0 >= r1) goto L34
            r3.add(r5)
            int r0 = r0 + 1
            goto L94
        L9c:
            r3.add(r5)
            goto L34
        La0:
            return r3
        La1:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C321700CcX.getTotalBottomTabCount():java.util.List");
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0087 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x006b A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.bytedance.android.ec.model.ECUrlModel> getTotalNavBlurTabCount() {
        /*
            r10 = this;
            com.bytedance.android.shopping.anchorv4.voavhs.head.base.HeadViewHolderBuilder r7 = r10.j
            r6 = 0
            if (r7 == 0) goto L8c
            r0 = 3
            java.lang.String[] r2 = new java.lang.String[r0]
            com.bytedance.android.shopping.anchorv4.voavhs.head.base.HeadViewType r0 = com.bytedance.android.shopping.anchorv4.voavhs.head.base.HeadViewType.SIZE
            java.lang.String r1 = r0.getType()
            r0 = 0
            r2[r0] = r1
            com.bytedance.android.shopping.anchorv4.voavhs.head.base.HeadViewType r0 = com.bytedance.android.shopping.anchorv4.voavhs.head.base.HeadViewType.FIND_SAME
            java.lang.String r1 = r0.getType()
            r0 = 1
            r2[r0] = r1
            com.bytedance.android.shopping.anchorv4.voavhs.head.base.HeadViewType r0 = com.bytedance.android.shopping.anchorv4.voavhs.head.base.HeadViewType.COMMENT
            java.lang.String r1 = r0.getType()
            r0 = 2
            r2[r0] = r1
            java.util.List r5 = kotlin.collections.CollectionsKt.listOf(r2)
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.List<X.0Car> r0 = r7.LJ
            if (r0 == 0) goto L8b
            java.util.Iterator r9 = r0.iterator()
        L34:
            boolean r0 = r9.hasNext()
            if (r0 == 0) goto L8b
            java.lang.Object r8 = r9.next()
            X.0Car r8 = (X.C320660Car) r8
            java.util.Map<java.lang.String, ? extends X.0CXC> r1 = r7.LJI
            java.lang.String r0 = r8.LIZ
            java.lang.Object r0 = r1.get(r0)
            X.0CXC r0 = (X.C0CXC) r0
            if (r0 == 0) goto L52
            java.util.List r3 = r0.LIZLLL(r8)
            if (r3 != 0) goto L56
        L52:
            java.util.List r3 = kotlin.collections.CollectionsKt.emptyList()
        L56:
            boolean r0 = r5 instanceof java.util.Collection
            if (r0 == 0) goto L6f
            r0 = r5
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L6f
        L63:
            boolean r0 = r3.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto L87
            r4.addAll(r3)
            goto L34
        L6f:
            java.util.Iterator r2 = r5.iterator()
        L73:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L63
            java.lang.Object r1 = r2.next()
            java.lang.String r0 = r8.LIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            r0 = r0 ^ 1
            if (r0 != 0) goto L73
        L87:
            r4.add(r6)
            goto L34
        L8b:
            return r4
        L8c:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C321700CcX.getTotalNavBlurTabCount():java.util.List");
    }

    public final void setOnHolderIndicatorChangedListener(InterfaceC317920CRn interfaceC317920CRn) {
        this.h = interfaceC317920CRn;
    }

    @Override // com.bytedance.android.shopping.anchorv4.voavhs.base.design.ActionHubAccessor
    public final String getOnLimitClickBindKey(Action action) {
        return ActionHubAccessor.DefaultImpls.LIZJ(action);
    }

    @Override // com.bytedance.android.shopping.anchorv4.voavhs.base.design.ActionHubAccessor
    public void setActionHub(InterfaceC319430CXi hub) {
        Intrinsics.checkNotNullParameter(hub, "hub");
        this.n = hub;
    }

    public final void setCollisionNegotiator(C329450Cp2 collisionNegotiator) {
        Intrinsics.checkNotNullParameter(collisionNegotiator, "collisionNegotiator");
        this.i = collisionNegotiator;
    }

    @Override // X.C0CUM
    public final void LIZ(int i) throws Resources.NotFoundException {
        if (getCurrentItem() == i) {
            return;
        }
        setCurrentItem(i, false);
    }

    public final AbstractC321330Cbw LJII(int i) {
        return (AbstractC321330Cbw) CollectionsKt___CollectionsKt.getOrNull(getHeadViewHolders(), i);
    }

    @Override // X.InterfaceC321630CcQ
    public final void LJ(C321320Cbv itemViewDetail) {
        C0CUR c0cur;
        Intrinsics.checkNotNullParameter(itemViewDetail, "itemViewDetail");
        HeadViewHolderBuilder headViewHolderBuilder = this.j;
        if (headViewHolderBuilder != null) {
            C0CXC c0cxc = headViewHolderBuilder.LJI.get(itemViewDetail.LIZ);
            if ((c0cxc instanceof C0CUR) && (c0cur = (C0CUR) c0cxc) != null) {
                c0cur.LJIIIIZZ(itemViewDetail.LIZIZ);
            }
        }
    }

    public final void LJIIJ(boolean z) {
        Iterator<AbstractC321330Cbw> it = getHeadViewHolders().iterator();
        while (it.hasNext()) {
            it.next().g1(z);
        }
    }

    @Override // androidx.viewpager.widget.ViewPager
    public void setCurrentItem(int i) throws Resources.NotFoundException {
        super.setCurrentItem(i);
        if (!ViewCompat.isAttachedToWindow(this)) {
            this.q = true;
        }
    }

    public final Pair<Integer, Integer> LJIIIZ(int i) {
        int size = this.k.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            int size2 = this.k.get(i3).size();
            int i4 = 0;
            while (i4 < size2) {
                int i5 = i2 + 1;
                if (i2 == i) {
                    return new Pair<>(Integer.valueOf(i3), Integer.valueOf(i4));
                }
                i4++;
                i2 = i5;
            }
        }
        return null;
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public final boolean onTouchEvent(MotionEvent ev) {
        boolean z;
        Intrinsics.checkNotNullParameter(ev, "ev");
        boolean zOnTouchEvent = false;
        try {
            int action = ev.getAction();
            if (action != 0) {
                if (action == 2) {
                    if (Math.abs(ev.getY() - this.e) <= Math.abs(ev.getX() - this.d)) {
                        ViewParent parent = getParent();
                        z = true;
                        if (parent != null) {
                            parent.requestDisallowInterceptTouchEvent(true);
                        }
                    } else {
                        z = false;
                    }
                    this.f = z;
                }
            } else {
                this.d = ev.getX();
                this.e = ev.getY();
            }
            if (this.f) {
                super.onTouchEvent(ev);
                zOnTouchEvent = this.f;
            } else {
                zOnTouchEvent = super.onTouchEvent(ev);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.vo.hea5.anc45", "com_bytedance_android_shopping_anchorv4_voavhs_head_AnchorV4HeadViewPager__onTouchEvent$___twin___", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    Intrinsics.checkNotNullExpressionValue(this, "This.get()");
                    v2.LIZJ(zBooleanValue, ev, this);
                    return zBooleanValue;
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.sh.anc1.vo.hea5.anc45", "com_bytedance_android_shopping_anchorv4_voavhs_head_AnchorV4HeadViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0167  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJJI(java.util.List<X.C321160Cbf> r20) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 600
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C321700CcX.LJIIJJI(java.util.List):void");
    }

    @Override // X.InterfaceC319430CXi
    public final void G(Action action, Object obj) {
        InterfaceC319430CXi interfaceC319430CXi = this.n;
        if (interfaceC319430CXi != null) {
            interfaceC319430CXi.G(action, obj);
        }
    }

    @Override // androidx.viewpager.widget.ViewPager
    public final void setCurrentItem(int i, boolean z) throws Resources.NotFoundException {
        super.setCurrentItem(i, z);
        if (!ViewCompat.isAttachedToWindow(this)) {
            this.q = true;
        }
    }

    public final int LJIIIIZZ(int i, int i2) {
        Collection collection = (Collection) CollectionsKt___CollectionsKt.getOrNull(this.k, i);
        if (collection != null && !collection.isEmpty()) {
            int size = 0;
            for (int i3 = 0; i3 < i; i3++) {
                size += this.k.get(i3).size();
            }
            return RangesKt___RangesKt.coerceAtMost(i2, this.k.get(i).size()) + size;
        }
        return -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003d  */
    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMeasure(int r6, int r7) {
        /*
            r5 = this;
            X.0Cbx r0 = r5.b
            r1 = 1
            if (r0 == 0) goto L3d
            boolean r0 = r0.LJII()
            if (r0 != r1) goto L3d
            com.bytedance.android.shopping.anchorv3.detail.utils.Device r0 = com.bytedance.android.shopping.anchorv3.detail.utils.Device.LIZ
            r0.getClass()
            boolean r0 = com.bytedance.android.shopping.anchorv3.detail.utils.Device.LIZ()
            if (r0 != 0) goto L3d
            float r1 = r5.p
            r0 = 0
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 > 0) goto L24
            r0 = 1065353216(0x3f800000, float:1.0)
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 > 0) goto L24
            goto L3e
        L24:
            X.0Cbx r0 = r5.b
            boolean r0 = r0.LJIIJ()
            if (r0 == 0) goto L3d
            int r1 = android.view.View.MeasureSpec.getMode(r6)
            int r0 = android.view.View.MeasureSpec.getSize(r6)
            int r0 = r0 * 4
            int r0 = r0 / 3
            int r7 = android.view.View.MeasureSpec.makeMeasureSpec(r0, r1)
            goto L3e
        L3d:
            r7 = r6
        L3e:
            super.onMeasure(r6, r7)     // Catch: java.lang.Exception -> L42
            goto L52
        L42:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.sh.anc1.vo.hea5.anc45"
            java.lang.String r2 = "omea"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            com.bytedance.android.ec.core.monitor.ECExceptionMonitor.ensureNotReachHere(r4)
            return
        L52:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C321700CcX.onMeasure(int, int):void");
    }

    @Override // X.InterfaceC319430CXi
    public final void h0(View view, Action action, Object obj) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(action, "action");
        InterfaceC319430CXi interfaceC319430CXi = this.n;
        if (interfaceC319430CXi != null) {
            interfaceC319430CXi.h0(view, action, obj);
        }
    }

    @Override // X.InterfaceC321630CcQ
    public final void LIZLLL(int i, boolean z, C321320Cbv itemViewDetail) {
        C320340CaL c320340CaL;
        C0CUR c0cur;
        Intrinsics.checkNotNullParameter(itemViewDetail, "itemViewDetail");
        List<Integer> list = this.l;
        list.set(0, list.get(1));
        this.l.set(1, Integer.valueOf(i));
        HeadViewHolderBuilder headViewHolderBuilder = this.j;
        if (headViewHolderBuilder != null) {
            C0CXC c0cxc = headViewHolderBuilder.LJI.get(itemViewDetail.LIZ);
            if ((c0cxc instanceof C0CUR) && (c0cur = (C0CUR) c0cxc) != null) {
                c0cur.LJI(itemViewDetail.LIZIZ, z);
            }
        }
        if (!getEnableOptimize() && (c320340CaL = this.a) != null) {
            c320340CaL.LIZIZ(i, z);
        }
        LIZJ(Integer.valueOf(i), itemViewDetail, Boolean.FALSE);
        C320340CaL c320340CaL2 = this.a;
        if (c320340CaL2 != null) {
            c320340CaL2.LJ(Integer.valueOf(i));
        }
        ExtensionsKt.LJ(this, this);
        ExtensionsKt.LIZIZ(this, this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v18, types: [X.0ClY] */
    @Override // X.C0CUM
    public final void LIZJ(Integer num, C321320Cbv c321320Cbv, Boolean bool) {
        final Map<String, Object> requestParams;
        final Integer type;
        CommonFindSameElement findSameElement;
        boolean z;
        Integer numValueOf;
        int iIntValue;
        CommonFindSameElement commonFindSameElementLIZ;
        CommonFindSameElement findSameElement2;
        CommonFindSameElement commonFindSameElementLIZ2;
        if (getHeadViewHolders().size() > 1 && !this.f1452m) {
            FindSameSource findSameSource = FindSameSource.DEFAULT;
            HeadViewHolderBuilder headViewHolderBuilder = this.j;
            String str = null;
            if (headViewHolderBuilder != null && (commonFindSameElementLIZ2 = headViewHolderBuilder.LIZ()) != null) {
                requestParams = commonFindSameElementLIZ2.getRequestParams();
            } else {
                requestParams = null;
            }
            FindSameSource findSameSource2 = FindSameSource.HEAD_VH;
            if (requestParams == null) {
                InterfaceC320350CaM interfaceC320350CaM = this.c;
                if (interfaceC320350CaM != null && (findSameElement2 = interfaceC320350CaM.getFindSameElement()) != null) {
                    requestParams = findSameElement2.getRequestParams();
                } else {
                    requestParams = null;
                }
                findSameSource2 = FindSameSource.HEAD_INDICATOR;
            }
            HeadViewHolderBuilder headViewHolderBuilder2 = this.j;
            if (headViewHolderBuilder2 == null || (commonFindSameElementLIZ = headViewHolderBuilder2.LIZ()) == null || (type = commonFindSameElementLIZ.getType()) == null) {
                InterfaceC320350CaM interfaceC320350CaM2 = this.c;
                if (interfaceC320350CaM2 != null && (findSameElement = interfaceC320350CaM2.getFindSameElement()) != null) {
                    type = findSameElement.getType();
                } else {
                    type = null;
                }
            }
            boolean z2 = false;
            if (ECSettingKeys.getEC_FIND_SAME_V2_REQUEST_OPT() == 0 && Intrinsics.areEqual(bool, Boolean.TRUE)) {
                z = true;
            } else {
                z = false;
            }
            C320340CaL c320340CaL = this.a;
            if (c320340CaL != null) {
                numValueOf = Integer.valueOf(c320340CaL.LIZLLL());
            } else {
                numValueOf = null;
            }
            int iLJI = C337620D5h.LJI(numValueOf);
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            if ((iLJI - iIntValue) - 1 <= ECSettingKeys.getEC_FIND_SAME_V2_REQUEST_OPT()) {
                z2 = true;
            }
            if (c321320Cbv != null) {
                str = c321320Cbv.LIZ;
            }
            boolean zAreEqual = Intrinsics.areEqual(str, HeadViewType.FIND_SAME.getType());
            if ((z || z2 || zAreEqual) && requestParams != null) {
                InterfaceC321340Cbx interfaceC321340Cbx = this.b;
                if (interfaceC321340Cbx != 0) {
                    interfaceC321340Cbx.LJI(new InterfaceC326920Ckx() { // from class: X.0ClY
                        @Override // X.InterfaceC326920Ckx
                        public final int getTypeInt() {
                            Integer num2 = type;
                            if (num2 != null) {
                                return num2.intValue();
                            }
                            return 0;
                        }

                        @Override // X.InterfaceC326920Ckx
                        public final String getBlockNameStr() {
                            Object obj = requestParams.get("block_name");
                            if (obj instanceof String) {
                                return (String) obj;
                            }
                            return null;
                        }

                        @Override // X.InterfaceC326920Ckx
                        public final String getEnterFromStr() {
                            Object obj = requestParams.get("enter_from");
                            if (obj instanceof String) {
                                return (String) obj;
                            }
                            return null;
                        }

                        @Override // X.InterfaceC326920Ckx
                        public final String getImageUriStr() {
                            Object obj = requestParams.get("image_uri");
                            if (obj instanceof String) {
                                return (String) obj;
                            }
                            return null;
                        }

                        @Override // X.InterfaceC326920Ckx
                        public final Integer getPageCounterInt() {
                            int iIntValue2;
                            Integer num2;
                            Object obj = requestParams.get("page_counter");
                            if ((obj instanceof Integer) && (num2 = (Integer) obj) != null) {
                                iIntValue2 = num2.intValue();
                            } else {
                                iIntValue2 = 0;
                            }
                            return Integer.valueOf(iIntValue2);
                        }

                        @Override // X.InterfaceC326920Ckx
                        public final Integer getPageCursorInt() {
                            int iIntValue2;
                            Integer num2;
                            Object obj = requestParams.get("page_cursor");
                            if ((obj instanceof Integer) && (num2 = (Integer) obj) != null) {
                                iIntValue2 = num2.intValue();
                            } else {
                                iIntValue2 = 0;
                            }
                            return Integer.valueOf(iIntValue2);
                        }

                        @Override // X.InterfaceC326920Ckx
                        public final String getProductIdStr() {
                            Object obj = requestParams.get("product_id");
                            if (obj instanceof String) {
                                return (String) obj;
                            }
                            return null;
                        }

                        @Override // X.InterfaceC326920Ckx
                        public final String getProductNameStr() {
                            Object obj = requestParams.get("product_name");
                            if (obj instanceof String) {
                                return (String) obj;
                            }
                            return null;
                        }

                        @Override // X.InterfaceC326920Ckx
                        public final String getRecommendProductIdStr() {
                            Object obj = requestParams.get("recommend_product_id");
                            if (obj instanceof String) {
                                return (String) obj;
                            }
                            return null;
                        }

                        @Override // X.InterfaceC326920Ckx
                        public final String getSceneIdStr() {
                            Object obj = requestParams.get("scene_id");
                            if (obj instanceof String) {
                                return (String) obj;
                            }
                            return null;
                        }

                        @Override // X.InterfaceC326920Ckx
                        public final String getSceneProductIdStr() {
                            Object obj = requestParams.get("scene_product_id");
                            if (obj instanceof String) {
                                return (String) obj;
                            }
                            return null;
                        }

                        @Override // X.InterfaceC326920Ckx
                        public final String getSearchChannelStr() {
                            Object obj = requestParams.get("search_channel");
                            if (obj instanceof String) {
                                return (String) obj;
                            }
                            return null;
                        }

                        @Override // X.InterfaceC326920Ckx
                        public final String getSearchSourceStr() {
                            Object obj = requestParams.get("search_source");
                            if (obj instanceof String) {
                                return (String) obj;
                            }
                            return null;
                        }

                        @Override // X.InterfaceC326920Ckx
                        public final Integer getShownCountInt() {
                            int iDoubleValue;
                            Double d;
                            Object obj = requestParams.get("shown_count");
                            if ((obj instanceof Double) && (d = (Double) obj) != null) {
                                iDoubleValue = (int) d.doubleValue();
                            } else {
                                iDoubleValue = 0;
                            }
                            return Integer.valueOf(iDoubleValue);
                        }
                    }, findSameSource2);
                }
                this.f1452m = true;
            }
        }
    }

    @Override // android.view.View
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        LIZJ(null, null, Boolean.TRUE);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C321700CcX(Context context, C320340CaL c320340CaL, C321950Ccw c321950Ccw, InterfaceC320350CaM interfaceC320350CaM) {
        super(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = c320340CaL;
        this.b = c321950Ccw;
        this.c = interfaceC320350CaM;
        this.g = LazyKt__LazyJVMKt.lazy((AnchorV4HeadViewPager$headViewHolders$2) new Function0<ArrayList<AbstractC321330Cbw>>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.head.AnchorV4HeadViewPager$headViewHolders$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ ArrayList<AbstractC321330Cbw> invoke() {
                return new ArrayList<>();
            }
        });
        this.k = CollectionsKt__CollectionsKt.emptyList();
        this.l = CollectionsKt__CollectionsKt.mutableListOf(-1, -1);
        this.o = LazyKt__LazyJVMKt.lazy((AnchorV4HeadViewPager$enableOptimize$2) new Function0<Boolean>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.head.AnchorV4HeadViewPager$enableOptimize$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Boolean invoke() {
                boolean z = true;
                if (ShoppingDetailPageOptimizeAB.getENABLE_DETAIL_OPTIMIZE() != 1) {
                    z = false;
                }
                return Boolean.valueOf(z);
            }
        });
        this.p = -1.0f;
    }
}
