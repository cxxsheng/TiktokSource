package X;

import X.C0CUM;
import X.C320340CaL;
import X.C321940Ccv;
import X.InterfaceC320350CaM;
import X.InterfaceC321870Cco;
import Y.ASListenerS3S0100000_7;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.opt.ab.BusinessSample;
import com.bytedance.android.ec.core.utils.GsonHelper;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ecom.arch.slice.render.context.SlcRenderContext;
import com.bytedance.android.shopping.anchorv4.containers.FullScreenGalleryDialogActivity;
import com.bytedance.android.shopping.anchorv4.containers.GalleryViewerParams;
import com.bytedance.android.shopping.anchorv4.dto.meta.CommonMeta;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.android.shopping.anchorv4.voavhs.head.AnchorV4HeadView;
import com.bytedance.android.shopping.anchorv4.voavhs.head.CommonFindSameElement;
import com.bytedance.android.shopping.anchorv4.voavhs.head.base.HeadViewHolderBuilder;
import com.bytedance.android.shopping.anchorv4.voavhs.head.gallery.AnchorV4GalleryDialogFragment;
import com.bytedance.android.shopping.anchorv4.voavhs.head.gallery.AnchorV4GalleryViewerCompat;
import com.bytedance.android.shopping.anchorv4.voavhs.head.smallmode.TransSmallComponent;
import com.bytedance.android.ui.ec.widget.photodraweeview.OnDismissListener;
import com.bytedance.android.ui.ec.widget.photodraweeview.OnPageSelectedListener;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ccv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C321940Ccv implements InterfaceC328280Cn9 {
    public final C0CRR A;
    public final Lazy B;
    public boolean C;
    public TransSmallComponent D;
    public Integer E;
    public final C321950Ccw F;
    public C329450Cp2 G;
    public final Lazy H;
    public final FrameLayout a;
    public final FrameLayout b;
    public final FrameLayout c;
    public final InterfaceC321930Ccu d;
    public final InterfaceC317990CRu e;
    public final InterfaceC322360Cdb f;
    public final InterfaceC322350Cda g;
    public final InterfaceC321650CcS h;
    public final InterfaceC330310CqQ i;
    public final InterfaceC321690CcW j;
    public final Function0<AnchorV4VM> k;
    public final Function0<SlcRenderContext> l;

    /* renamed from: m, reason: collision with root package name */
    public final View f1453m;
    public C0CXE n;
    public InterfaceC322340CdZ o;
    public InterfaceC321310Cbu p;
    public InterfaceC318300CSz q;
    public C321700CcX r;
    public C321860Ccn s;

    /* renamed from: t, reason: collision with root package name */
    public List<C321160Cbf> f1454t;
    public List<Pair<C322460Cdl, String>> u;
    public CommonFindSameElement v;
    public boolean w;
    public C321970Ccy x;
    public C321830Cck y;
    public View z;

    @Override // X.InterfaceC328280Cn9
    public final void LJIIJ(View view) {
        throw null;
    }

    @Override // X.InterfaceC328280Cn9
    public final void onResume() {
    }

    @Override // X.InterfaceC328280Cn9
    public final boolean LIZJ() {
        return this.C;
    }

    @Override // X.InterfaceC328280Cn9
    public final View LJ() {
        return this.z;
    }

    @Override // X.InterfaceC328280Cn9
    public final View LJI() {
        return this.f1453m;
    }

    static {
        new Object() { // from class: X.0CRE
        };
    }

    @Override // X.InterfaceC328280Cn9
    public final boolean LJII() {
        return this.F.LJII();
    }

    @Override // X.InterfaceC328280Cn9
    public final String LIZLLL() {
        C321700CcX c321700CcX = this.r;
        if (c321700CcX != null) {
            return c321700CcX.getCurrentImageUri();
        }
        return null;
    }

    @Override // X.InterfaceC328280Cn9
    public final List<ECUrlModel> LJIIIIZZ() {
        C321700CcX c321700CcX = this.r;
        if (c321700CcX != null) {
            return c321700CcX.getTotalBottomTabCount();
        }
        return null;
    }

    @Override // X.InterfaceC328280Cn9
    public final List<ECUrlModel> LJIIJJI() {
        C321700CcX c321700CcX = this.r;
        if (c321700CcX != null) {
            return c321700CcX.getTotalNavBlurTabCount();
        }
        return null;
    }

    @Override // X.InterfaceC328280Cn9
    public final boolean LJIIIZ() {
        Boolean boolValueOf;
        CommonMeta commonMetaBl1;
        AnchorV4VM anchorV4VMInvoke = this.k.invoke();
        if (anchorV4VMInvoke != null && (commonMetaBl1 = anchorV4VMInvoke.bl1()) != null) {
            boolValueOf = Boolean.valueOf(commonMetaBl1.getEnablePDPOptimize());
        } else {
            boolValueOf = null;
        }
        return C337620D5h.LJIIIIZZ(boolValueOf);
    }

    @Override // X.InterfaceC328280Cn9
    public final void LIZIZ() {
        HeadViewHolderBuilder headViewHolderBuilder;
        C0CUR c0cur;
        C321700CcX c321700CcX = this.r;
        if (c321700CcX != null && (headViewHolderBuilder = c321700CcX.j) != null) {
            for (C0CXC c0cxc : headViewHolderBuilder.LJFF.keySet()) {
                Intrinsics.checkNotNullExpressionValue(c0cxc, "next(...)");
                C0CXC c0cxc2 = c0cxc;
                if ((c0cxc2 instanceof C0CUR) && (c0cur = (C0CUR) c0cxc2) != null) {
                    c0cur.LIZIZ();
                }
            }
        }
    }

    public final void LJIILIIL(int i) {
        C321700CcX c321700CcX;
        C321700CcX c321700CcX2 = this.r;
        if ((c321700CcX2 != null && c321700CcX2.getCurrentItem() == i) || (c321700CcX = this.r) == null) {
            return;
        }
        c321700CcX.setCurrentItem(i);
    }

    @Override // X.InterfaceC328280Cn9
    public final void LIZ(boolean z) {
        HeadViewHolderBuilder headViewHolderBuilder;
        C0CUR c0cur;
        C321700CcX c321700CcX = this.r;
        if (c321700CcX != null && (headViewHolderBuilder = c321700CcX.j) != null) {
            for (C0CXC c0cxc : headViewHolderBuilder.LJFF.keySet()) {
                Intrinsics.checkNotNullExpressionValue(c0cxc, "next(...)");
                C0CXC c0cxc2 = c0cxc;
                if ((c0cxc2 instanceof C0CUR) && (c0cur = (C0CUR) c0cxc2) != null) {
                    c0cur.LIZ(z);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.util.List<kotlin.Pair<X.0Cdl, java.lang.String>>] */
    /* JADX WARN: Type inference failed for: r2v8, types: [java.util.ArrayList] */
    public final void LJIIL(int i, boolean z, Integer num) {
        List<Pair<C322460Cdl, String>> listEmptyList;
        int iIntValue;
        int iLJIIIIZZ;
        int iLJIIIIZZ2;
        Context context;
        C321700CcX c321700CcX;
        C321700CcX c321700CcX2;
        ?? EmptyList;
        C321700CcX c321700CcX3 = this.r;
        if (c321700CcX3 == null || (listEmptyList = c321700CcX3.getGalleryDisplayData()) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        this.u = listEmptyList;
        if (this.D != null && !this.f.LIZ()) {
            TransSmallComponent transSmallComponent = this.D;
            if (transSmallComponent != null) {
                ArrayList<AbstractC321330Cbw> arrayList = transSmallComponent.LJIIJ;
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                Iterator<AbstractC321330Cbw> it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(it.next().LJI());
                }
                EmptyList = new ArrayList();
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    EmptyList.addAll((List) it2.next());
                }
            } else {
                EmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            this.u = EmptyList;
        }
        this.C = true;
        this.g.LIZ(true);
        if (num != null || ((c321700CcX2 = this.r) != null && (num = Integer.valueOf(c321700CcX2.getCurrentItem())) != null)) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        int i2 = -1;
        if (BusinessSample.LJIIJ()) {
            C322310CdW c322310CdW = C322310CdW.LIZ;
            final AnchorV4GalleryDialogFragment anchorV4GalleryDialogFragment = new AnchorV4GalleryDialogFragment(new InterfaceC333590Cvi() { // from class: X.0CdB
                public final Set<Integer> LIZ = new LinkedHashSet();

                @Override // X.InterfaceC333590Cvi
                public final void LIZIZ(int i3, String str, String str2) {
                    this.LIZIZ.d.LJIJJ(i3, null, null);
                }

                @Override // X.InterfaceC333590Cvi
                public final void LIZ(int i3, String str, String str2) {
                    if (!this.LIZ.contains(Integer.valueOf(i3))) {
                        this.LIZ.add(Integer.valueOf(i3));
                        this.LIZIZ.d.LJJIJIIJIL(i3, null, null);
                    }
                }
            });
            anchorV4GalleryDialogFragment.setKolData(new InterfaceC333620Cvl() { // from class: X.0CdD
                @Override // X.InterfaceC333620Cvl
                public final String LIZ() {
                    CommonMeta commonMetaBl1;
                    AnchorV4VM anchorV4VMInvoke = this.LIZ.k.invoke();
                    if (anchorV4VMInvoke != null && (commonMetaBl1 = anchorV4VMInvoke.bl1()) != null) {
                        return commonMetaBl1.getProductId();
                    }
                    return null;
                }

                @Override // X.InterfaceC333620Cvl
                public final String LIZIZ() {
                    Map<String, Object> eventParams;
                    try {
                        Gson gson = GsonHelper.getDefault();
                        AnchorV4VM anchorV4VMInvoke = this.LIZ.k.invoke();
                        if (anchorV4VMInvoke != null) {
                            eventParams = anchorV4VMInvoke.getEventParams();
                        } else {
                            eventParams = null;
                        }
                        String json = gson.toJson(eventParams);
                        Intrinsics.checkNotNull(json);
                        return json;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.vo.hea5.SlidesAndIndicatorV4Component$openGalleryViewer$1$1", "tracker", "java/lang/Exception", ProfileManager.VERSION);
                        ECExceptionMonitor.ensureNotReachHere(e);
                        return "";
                    }
                }

                @Override // X.InterfaceC333620Cvl
                public final String LIZJ() {
                    Object next;
                    C322460Cdl c322460Cdl;
                    C321940Ccv c321940Ccv = this.LIZ;
                    if (c321940Ccv.r == null) {
                        return null;
                    }
                    List<Pair<C322460Cdl, String>> displayData = c321940Ccv.u;
                    Intrinsics.checkNotNullParameter(displayData, "displayData");
                    Iterator<T> it3 = displayData.iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            next = it3.next();
                            if (((C322460Cdl) ((Pair) next).getFirst()).LJII) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    Pair pair = (Pair) next;
                    if (pair == null || (c322460Cdl = (C322460Cdl) pair.getFirst()) == null) {
                        return null;
                    }
                    return c322460Cdl.LJIIIZ;
                }

                @Override // X.InterfaceC333620Cvl
                public final Float LIZLLL() {
                    Object next;
                    C322460Cdl c322460Cdl;
                    C321940Ccv c321940Ccv = this.LIZ;
                    if (c321940Ccv.r == null) {
                        return null;
                    }
                    List<Pair<C322460Cdl, String>> displayData = c321940Ccv.u;
                    Intrinsics.checkNotNullParameter(displayData, "displayData");
                    Iterator<T> it3 = displayData.iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            next = it3.next();
                            if (((C322460Cdl) ((Pair) next).getFirst()).LJII) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    Pair pair = (Pair) next;
                    if (pair == null || (c322460Cdl = (C322460Cdl) pair.getFirst()) == null) {
                        return null;
                    }
                    return c322460Cdl.LJIIIIZZ;
                }
            });
            anchorV4GalleryDialogFragment.setMediaGroup(this.u);
            anchorV4GalleryDialogFragment.setOnPageSelectedListener(new OnPageSelectedListener() { // from class: X.0Ccs
                /* JADX WARN: Removed duplicated region for block: B:12:0x0025  */
                /* JADX WARN: Removed duplicated region for block: B:14:0x0034  */
                /* JADX WARN: Removed duplicated region for block: B:19:0x006c  */
                /* JADX WARN: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:9:0x0017  */
                @Override // com.bytedance.android.ui.ec.widget.photodraweeview.OnPageSelectedListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onPageSelected(int r6) throws android.content.res.Resources.NotFoundException {
                    /*
                        r5 = this;
                        X.0Ccv r0 = r5.LIZ
                        X.0CcX r0 = r0.r
                        r3 = 0
                        if (r0 == 0) goto L6e
                        kotlin.Pair r4 = r0.LJIIIZ(r6)
                        if (r4 == 0) goto L6f
                        java.lang.Object r1 = r4.getFirst()
                    L11:
                        X.0Ccv r0 = r5.LIZ
                        X.0CcX r0 = r0.r
                        if (r0 == 0) goto L6c
                        int r0 = r0.getCurrentItem()
                        java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                    L1f:
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                        if (r0 != 0) goto L32
                        X.0Ccv r0 = r5.LIZ
                        X.0Ccu r1 = r0.d
                        com.bytedance.android.shopping.anchorv4.voavhs.head.gallery.AnchorV4GalleryDialogFragment r0 = r2
                        java.lang.String r0 = r0.mapGalleryPos2TabEventValue(r6)
                        r1.LJJIFFI(r6, r0)
                    L32:
                        if (r4 == 0) goto L6b
                        X.0Ccv r0 = r5.LIZ
                        X.0CcX r1 = r0.r
                        if (r1 == 0) goto L47
                        java.lang.Object r0 = r4.getFirst()
                        java.lang.Number r0 = (java.lang.Number) r0
                        int r0 = r0.intValue()
                        r1.setCurrentItem(r0)
                    L47:
                        X.0Ccv r0 = r5.LIZ
                        X.0CcW r2 = r0.j
                        java.lang.Object r1 = r4.getFirst()
                        java.lang.Integer r1 = (java.lang.Integer) r1
                        r0 = 1
                        r2.LIZ(r1, r3, r0)
                        X.0CcI r2 = X.C321550CcI.b
                        X.0Cct r1 = new X.0Cct
                        java.lang.Object r0 = r4.getSecond()
                        java.lang.Number r0 = (java.lang.Number) r0
                        r0.intValue()
                        r1.<init>()
                        r2.getClass()
                        X.C321550CcI.LIZIZ(r1)
                    L6b:
                        return
                    L6c:
                        r0 = r3
                        goto L1f
                    L6e:
                        r4 = r3
                    L6f:
                        r1 = r3
                        goto L11
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C321910Ccs.onPageSelected(int):void");
                }
            });
            anchorV4GalleryDialogFragment.setOnDestroyListener(new ALambdaS838S0100000_7(this, 442));
            C321700CcX c321700CcX4 = this.r;
            if (c321700CcX4 != null) {
                iLJIIIIZZ2 = c321700CcX4.LJIIIIZZ(iIntValue, i);
            } else {
                iLJIIIIZZ2 = -1;
            }
            if (!z) {
                Iterator<Pair<C322460Cdl, String>> it3 = this.u.iterator();
                int i3 = 0;
                while (true) {
                    if (!it3.hasNext()) {
                        break;
                    }
                    if (it3.next().getFirst().LJII) {
                        i2 = i3;
                        break;
                    }
                    i3++;
                }
                if (iLJIIIIZZ2 == i2) {
                    c321700CcX = null;
                } else {
                    c321700CcX = this.r;
                }
                anchorV4GalleryDialogFragment.setStartView(c321700CcX);
            }
            if (iLJIIIIZZ2 >= 0) {
                C321700CcX c321700CcX5 = this.r;
                if (c321700CcX5 != null && (context = c321700CcX5.getContext()) != null) {
                    C334190Cwg c334190Cwg = FullScreenGalleryDialogActivity.c;
                    GalleryViewerParams galleryViewerParams = new GalleryViewerParams(iLJIIIIZZ2);
                    c334190Cwg.getClass();
                    C334190Cwg.LIZ(context, galleryViewerParams, null);
                }
            } else {
                this.C = false;
            }
            c322310CdW.getClass();
            C322310CdW.LIZIZ = anchorV4GalleryDialogFragment;
        } else {
            Context context2 = this.a.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            final AnchorV4GalleryViewerCompat anchorV4GalleryViewerCompat = new AnchorV4GalleryViewerCompat(context2, new InterfaceC333590Cvi() { // from class: X.0CdB
                public final Set<Integer> LIZ = new LinkedHashSet();

                @Override // X.InterfaceC333590Cvi
                public final void LIZIZ(int i32, String str, String str2) {
                    this.LIZIZ.d.LJIJJ(i32, null, null);
                }

                @Override // X.InterfaceC333590Cvi
                public final void LIZ(int i32, String str, String str2) {
                    if (!this.LIZ.contains(Integer.valueOf(i32))) {
                        this.LIZ.add(Integer.valueOf(i32));
                        this.LIZIZ.d.LJJIJIIJIL(i32, null, null);
                    }
                }
            });
            anchorV4GalleryViewerCompat.setMediaGroup(this.u);
            anchorV4GalleryViewerCompat.setOnPageSelectedListener(new OnPageSelectedListener() { // from class: X.0Ccr
                /* JADX WARN: Removed duplicated region for block: B:12:0x0025  */
                /* JADX WARN: Removed duplicated region for block: B:14:0x0034  */
                /* JADX WARN: Removed duplicated region for block: B:19:0x006c  */
                /* JADX WARN: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:9:0x0017  */
                @Override // com.bytedance.android.ui.ec.widget.photodraweeview.OnPageSelectedListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onPageSelected(int r6) throws android.content.res.Resources.NotFoundException {
                    /*
                        r5 = this;
                        X.0Ccv r0 = r5.LIZ
                        X.0CcX r0 = r0.r
                        r3 = 0
                        if (r0 == 0) goto L6e
                        kotlin.Pair r4 = r0.LJIIIZ(r6)
                        if (r4 == 0) goto L6f
                        java.lang.Object r1 = r4.getFirst()
                    L11:
                        X.0Ccv r0 = r5.LIZ
                        X.0CcX r0 = r0.r
                        if (r0 == 0) goto L6c
                        int r0 = r0.getCurrentItem()
                        java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                    L1f:
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                        if (r0 != 0) goto L32
                        X.0Ccv r0 = r5.LIZ
                        X.0Ccu r1 = r0.d
                        com.bytedance.android.shopping.anchorv4.voavhs.head.gallery.AnchorV4GalleryViewerCompat r0 = r2
                        java.lang.String r0 = r0.mapGalleryPos2TabEventValue(r6)
                        r1.LJJIFFI(r6, r0)
                    L32:
                        if (r4 == 0) goto L6b
                        X.0Ccv r0 = r5.LIZ
                        X.0CcX r1 = r0.r
                        if (r1 == 0) goto L47
                        java.lang.Object r0 = r4.getFirst()
                        java.lang.Number r0 = (java.lang.Number) r0
                        int r0 = r0.intValue()
                        r1.setCurrentItem(r0)
                    L47:
                        X.0Ccv r0 = r5.LIZ
                        X.0CcW r2 = r0.j
                        java.lang.Object r1 = r4.getFirst()
                        java.lang.Integer r1 = (java.lang.Integer) r1
                        r0 = 1
                        r2.LIZ(r1, r3, r0)
                        X.0CcI r2 = X.C321550CcI.b
                        X.0Cct r1 = new X.0Cct
                        java.lang.Object r0 = r4.getSecond()
                        java.lang.Number r0 = (java.lang.Number) r0
                        r0.intValue()
                        r1.<init>()
                        r2.getClass()
                        X.C321550CcI.LIZIZ(r1)
                    L6b:
                        return
                    L6c:
                        r0 = r3
                        goto L1f
                    L6e:
                        r4 = r3
                    L6f:
                        r1 = r3
                        goto L11
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C321900Ccr.onPageSelected(int):void");
                }
            });
            anchorV4GalleryViewerCompat.addOnScrollListener(new ASListenerS3S0100000_7(this, 12));
            anchorV4GalleryViewerCompat.setOnDismissListener(new OnDismissListener() { // from class: X.0CdC
                @Override // com.bytedance.android.ui.ec.widget.photodraweeview.OnDismissListener
                public final void onDismiss(int i4) {
                    C329670CpO c329670CpO;
                    C321940Ccv c321940Ccv = this.LIZ;
                    c321940Ccv.C = false;
                    c321940Ccv.g.LIZ(false);
                    AnchorV4VM anchorV4VMInvoke = this.LIZ.k.invoke();
                    if (anchorV4VMInvoke != null && (c329670CpO = anchorV4VMInvoke.y2) != null) {
                        c329670CpO.LLJJJJJIL(null);
                    }
                }
            });
            C321700CcX c321700CcX6 = this.r;
            if (c321700CcX6 != null && (iLJIIIIZZ = c321700CcX6.LJIIIIZZ(iIntValue, i)) >= 0) {
                if (z) {
                    anchorV4GalleryViewerCompat.show(iLJIIIIZZ);
                } else {
                    C321700CcX c321700CcX7 = this.r;
                    Intrinsics.checkNotNull(c321700CcX7, "null cannot be cast to non-null type android.view.View");
                    anchorV4GalleryViewerCompat.showAnimated(iLJIIIIZZ, c321700CcX7);
                }
            } else {
                this.C = false;
            }
        }
        this.d.LJJIIJ();
        this.d.LJJIJLIJ();
    }

    /* JADX WARN: Type inference failed for: r0v15, types: [X.0CRR] */
    public C321940Ccv(FrameLayout slidesContainer, FrameLayout indicatorContainer, FrameLayout downTabIndicatorContainer, C331260Crx logAction, C0CRQ guessULikeAction, C322200CdL statusTracker, C322210CdM galleryStatusChecker, C322750CeE findSameAction, C321540CcH videoPlayListener, C322220CdN pageScrollAction, Function0 anchorV4VM, Function0 slcRenderContext, AnchorV4HeadView headView) {
        Intrinsics.checkNotNullParameter(slidesContainer, "slidesContainer");
        Intrinsics.checkNotNullParameter(indicatorContainer, "indicatorContainer");
        Intrinsics.checkNotNullParameter(downTabIndicatorContainer, "downTabIndicatorContainer");
        Intrinsics.checkNotNullParameter(logAction, "logAction");
        Intrinsics.checkNotNullParameter(guessULikeAction, "guessULikeAction");
        Intrinsics.checkNotNullParameter(statusTracker, "statusTracker");
        Intrinsics.checkNotNullParameter(galleryStatusChecker, "galleryStatusChecker");
        Intrinsics.checkNotNullParameter(findSameAction, "findSameAction");
        Intrinsics.checkNotNullParameter(videoPlayListener, "videoPlayListener");
        Intrinsics.checkNotNullParameter(pageScrollAction, "pageScrollAction");
        Intrinsics.checkNotNullParameter(anchorV4VM, "anchorV4VM");
        Intrinsics.checkNotNullParameter(slcRenderContext, "slcRenderContext");
        Intrinsics.checkNotNullParameter(headView, "headView");
        this.a = slidesContainer;
        this.b = indicatorContainer;
        this.c = downTabIndicatorContainer;
        this.d = logAction;
        this.e = guessULikeAction;
        this.f = statusTracker;
        this.g = galleryStatusChecker;
        this.h = findSameAction;
        this.i = videoPlayListener;
        this.j = pageScrollAction;
        this.k = anchorV4VM;
        this.l = slcRenderContext;
        this.f1453m = headView;
        this.f1454t = CollectionsKt__CollectionsKt.emptyList();
        this.u = CollectionsKt__CollectionsKt.emptyList();
        this.A = new InterfaceC317920CRn() { // from class: X.0CRR
        };
        this.B = LazyKt__LazyJVMKt.lazy(new Function0<C320340CaL>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.head.SlidesAndIndicatorV4Component$tabLogicInterceptor$2
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r1v0, types: [com.bytedance.android.shopping.anchorv4.voavhs.head.SlidesAndIndicatorV4Component$tabLogicInterceptor$2$3] */
            /* JADX WARN: Type inference failed for: r2v0, types: [com.bytedance.android.shopping.anchorv4.voavhs.head.SlidesAndIndicatorV4Component$tabLogicInterceptor$2$2] */
            /* JADX WARN: Type inference failed for: r3v0, types: [com.bytedance.android.shopping.anchorv4.voavhs.head.SlidesAndIndicatorV4Component$tabLogicInterceptor$2$1] */
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ C320340CaL invoke() {
                final C321940Ccv c321940Ccv = this.this$0;
                ?? r3 = new Function0<C0CUM>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.head.SlidesAndIndicatorV4Component$tabLogicInterceptor$2.1
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ C0CUM invoke() {
                        return c321940Ccv.r;
                    }
                };
                final C321940Ccv c321940Ccv2 = this.this$0;
                ?? r2 = new Function0<InterfaceC320350CaM>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.head.SlidesAndIndicatorV4Component$tabLogicInterceptor$2.2
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ InterfaceC320350CaM invoke() {
                        return c321940Ccv2.s;
                    }
                };
                final C321940Ccv c321940Ccv3 = this.this$0;
                return new C320340CaL(r3, r2, new Function0<InterfaceC321870Cco>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.head.SlidesAndIndicatorV4Component$tabLogicInterceptor$2.3
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ InterfaceC321870Cco invoke() {
                        final C321940Ccv c321940Ccv4 = c321940Ccv3;
                        return new InterfaceC321870Cco() { // from class: X.0CSr
                            @Override // X.InterfaceC321870Cco
                            public final boolean LIZJ() {
                                return c321940Ccv4.C;
                            }
                        };
                    }
                }, 1);
            }
        });
        this.F = new C321950Ccw(this);
        this.H = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 441));
    }
}
