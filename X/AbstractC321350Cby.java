package X;

import X.AbstractC321350Cby;
import X.C0CSY;
import X.C0CWR;
import X.C320660Car;
import X.C321320Cbv;
import X.C322170CdI;
import X.C322460Cdl;
import X.InterfaceC321340Cbx;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.imagex.ImageExtensionsKt;
import com.bytedance.android.ec.core.utils.ECFrescoHelper;
import com.bytedance.android.ec.core.utils.SharedUtils;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ecom.arch.slice.SlcContext;
import com.bytedance.android.ecom.arch.slice.action.IAction;
import com.bytedance.android.ecom.arch.slice.render.context.SlcRenderContext;
import com.bytedance.android.ecom.arch.slice.slices.SlcBaseViewHolderKt;
import com.bytedance.android.shopping.anchorv3.detail.widget.playerblock.PlayerBlock;
import com.bytedance.android.shopping.anchorv4.voavhs.head.ScrollMoreText;
import com.bytedance.android.shopping.anchorv4.voavhs.head.base.BaseHeadViewHolderBuilder$buildHeadViewHolders$2;
import com.bytedance.android.shopping.anchorv4.voavhs.head.base.BaseHeadViewHolderBuilder$buildHeadViewHoldersV2$1;
import com.bytedance.android.shopping.anchorv4.voavhs.head.base.BaseHeadViewHolderBuilder$buildHeadViewHoldersV2$2;
import com.bytedance.android.shopping.anchorv4.voavhs.head.base.HeadViewType;
import com.bytedance.android.shopping.anchorv4.voavhs.head.holder.VideoHolderBuilder;
import com.bytedance.android.shopping.anchorv4.voavhs.head.more.AnchorV4LoadMoreRecyclerView;
import com.bytedance.android.shopping.anchorv4.voavhs.head.view.AnchorV4VideoView;
import com.bytedance.android.shopping.events.ImagePosition;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.request.Postprocessor;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS153S0101000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0Cby, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public abstract class AbstractC321350Cby<T extends C0CWR> implements InterfaceC321470CcA<T>, C0CXC, C0CUR, InterfaceC325100Ci1 {
    public final /* synthetic */ C328270Cn8 a;
    public final Context b;
    public final InterfaceC321340Cbx c;
    public final List<C0CT0> d;
    public int e;
    public final List<Function0<Unit>> f;
    public final List<InterfaceC321520CcF> g;
    public C322170CdI h;

    public void LJFF(float f) {
    }

    @Override // X.C0CUR
    public void LJII() {
    }

    public boolean LJIILJJIL() {
        return false;
    }

    public View LJIJJLI(T t2) {
        return null;
    }

    public void LJJ(T nodeVO) {
        Intrinsics.checkNotNullParameter(nodeVO, "nodeVO");
    }

    public void LJJI(Context context, View rootView, T headNodeVO, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(headNodeVO, "headNodeVO");
    }

    @Override // X.InterfaceC325100Ci1
    public final Disposable add(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "disposable");
        this.a.add(disposable);
        return disposable;
    }

    @Override // X.C0CUR
    public void LIZIZ() {
        Iterator<C0CT0> it = this.d.iterator();
        while (it.hasNext()) {
            it.next().LIZIZ();
        }
    }

    @Override // X.C0CTM
    public final void onPause() {
        Iterator it = ((ArrayList) this.d).iterator();
        while (it.hasNext()) {
            ((C0CTM) it.next()).onPause();
        }
    }

    @Override // X.C0CTM
    public final void onResume() {
        Iterator it = ((ArrayList) this.d).iterator();
        while (it.hasNext()) {
            ((C0CTM) it.next()).onResume();
        }
    }

    @Override // X.C0CTM
    public final void onDestroy() {
        Iterator it = ((ArrayList) this.d).iterator();
        while (it.hasNext()) {
            ((C0CTM) it.next()).onDestroy();
        }
        this.a.LIZ();
        C322170CdI.LJFF.getClass();
        C322170CdI.LJI = null;
    }

    @Override // X.C0CXC
    public void LJIIIZ(C320660Car nodeVO) {
        Intrinsics.checkNotNullParameter(nodeVO, "nodeVO");
    }

    @Override // X.C0CUR
    public void LIZ(boolean z) {
        Iterator<C0CT0> it = this.d.iterator();
        while (it.hasNext()) {
            it.next().LIZ(z);
        }
    }

    @Override // X.C0CXC
    public final List<ECUrlModel> LIZLLL(C320660Car nodeVO) {
        Intrinsics.checkNotNullParameter(nodeVO, "nodeVO");
        List<ECUrlModel> listLIZIZ = LJIIJJI(nodeVO).LIZIZ();
        ArrayList arrayList = new ArrayList();
        C322130CdE.LIZ.getClass();
        if (C322130CdE.LIZIZ() && (!listLIZIZ.isEmpty())) {
            Iterator<T> it = listLIZIZ.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
        }
        return arrayList;
    }

    @Override // X.C0CXC
    public final List<ECUrlModel> LJ(C320660Car nodeVO) {
        Intrinsics.checkNotNullParameter(nodeVO, "nodeVO");
        List<ECUrlModel> listLIZIZ = LJIIJJI(nodeVO).LIZIZ();
        ArrayList arrayList = new ArrayList();
        if (!listLIZIZ.isEmpty()) {
            Iterator<T> it = listLIZIZ.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
        }
        return arrayList;
    }

    @Override // X.C0CUR
    public final void LJIIIIZZ(int i) {
        C0CT0 c0ct0 = (C0CT0) CollectionsKt___CollectionsKt.getOrNull(this.d, i);
        if (c0ct0 != null) {
            c0ct0.LIZJ();
        }
        InterfaceC321520CcF interfaceC321520CcF = (InterfaceC321520CcF) CollectionsKt___CollectionsKt.getOrNull(this.g, i);
        if (interfaceC321520CcF != null) {
            interfaceC321520CcF.LIZIZ();
        }
        C322170CdI c322170CdI = this.h;
        if (c322170CdI != null) {
            AnchorV4LoadMoreRecyclerView anchorV4LoadMoreRecyclerView = c322170CdI.LJ;
            if (anchorV4LoadMoreRecyclerView != null) {
                anchorV4LoadMoreRecyclerView.scrollToPosition(0);
            }
            InterfaceC321340Cbx interfaceC321340Cbx = c322170CdI.LIZIZ;
            if (interfaceC321340Cbx != null) {
                interfaceC321340Cbx.LIZJ(0.0f);
            }
            c322170CdI.LIZLLL = 0;
        }
        InterfaceC321340Cbx interfaceC321340Cbx2 = this.c;
        if (interfaceC321340Cbx2 != null) {
            interfaceC321340Cbx2.LIZIZ();
        }
    }

    public C0CSY LJIJI(T t2, Integer num) {
        return new C321480CcB(this.c, num);
    }

    @Override // X.C0CUR
    public final void LJI(int i, boolean z) {
        C0CT0 c0ct0 = (C0CT0) CollectionsKt___CollectionsKt.getOrNull(this.d, i);
        if (c0ct0 != null) {
            c0ct0.LJIIL(z);
        }
        InterfaceC321520CcF interfaceC321520CcF = (InterfaceC321520CcF) CollectionsKt___CollectionsKt.getOrNull(this.g, i);
        if (interfaceC321520CcF != null) {
            interfaceC321520CcF.LIZ();
        }
    }

    public AbstractC321350Cby(Context context, InterfaceC321340Cbx interfaceC321340Cbx) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new C328270Cn8();
        this.b = context;
        this.c = interfaceC321340Cbx;
        this.d = new ArrayList();
        this.f = new ArrayList();
        this.g = new ArrayList();
        new ArrayList();
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [com.bytedance.android.shopping.anchorv4.voavhs.head.base.BaseHeadViewHolderBuilder$buildHeadViewHoldersV2$2] */
    @Override // X.C0CXC
    public final BaseHeadViewHolderBuilder$buildHeadViewHoldersV2$2 LJIILIIL(final C320660Car nodeVO, final int i) {
        Intrinsics.checkNotNullParameter(nodeVO, "nodeVO");
        final T tLJIIJJI = LJIIJJI(nodeVO);
        final int i2 = this.e;
        this.e = i2 + 1;
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ((ArrayList) this.f).add((BaseHeadViewHolderBuilder$buildHeadViewHoldersV2$1) new Function0<Unit>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.head.base.BaseHeadViewHolderBuilder$buildHeadViewHoldersV2$1
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                return Unit.INSTANCE;
            }
        });
        LJJ(tLJIIJJI);
        final Context context = this.b;
        return new AbstractC321330Cbw(i2, this, nodeVO, tLJIIJJI, i, objectRef, context) { // from class: com.bytedance.android.shopping.anchorv4.voavhs.head.base.BaseHeadViewHolderBuilder$buildHeadViewHoldersV2$2
            public final /* synthetic */ int d;
            public final /* synthetic */ AbstractC321350Cby<C0CWR> e;
            public final /* synthetic */ C320660Car f;
            public final /* synthetic */ C0CWR g;
            public final /* synthetic */ int h;
            public final /* synthetic */ Ref.ObjectRef<View> i;

            @Override // X.AbstractC321670CcU
            public final void LJFF() {
                this.e.LJJIFFI(this.f, this.i.element);
            }

            @Override // X.AbstractC321670CcU
            public final void LJ() {
                C0CSY c0csyLJIJI = this.e.LJIJI(this.g, Integer.valueOf(this.h));
                if (c0csyLJIJI != null) {
                    c0csyLJIJI.LIZIZ(this.f.LJIILL);
                }
            }

            @Override // X.AbstractC321330Cbw
            public final C321320Cbv LJII() {
                String type = this.f.LIZ;
                if (type == null) {
                    type = HeadViewType.PICTURE.getType();
                }
                C321320Cbv c321320Cbv = new C321320Cbv(type, this.c);
                AbstractC321350Cby<C0CWR> abstractC321350Cby = this.e;
                Ref.ObjectRef<View> objectRef2 = this.i;
                PlayerBlock playerBlock = null;
                if ((abstractC321350Cby instanceof VideoHolderBuilder) && abstractC321350Cby != null) {
                    AnchorV4VideoView anchorV4VideoViewLJJII = VideoHolderBuilder.LJJII(objectRef2.element);
                    if (anchorV4VideoViewLJJII != null) {
                        playerBlock = anchorV4VideoViewLJJII.getPlayerBlock();
                    }
                    c321320Cbv.LIZJ = playerBlock;
                }
                return c321320Cbv;
            }

            @Override // X.AbstractC321330Cbw
            public final List<Pair<C322460Cdl, String>> LJI() {
                if (Intrinsics.areEqual(this.f.LJIILJJIL, Boolean.FALSE) && !this.f.LJJIIJZLJL) {
                    return CollectionsKt__CollectionsKt.emptyList();
                }
                List<C322460Cdl> listLJIJJ = this.e.LJIJJ(this.g, new ALambdaS838S0100000_7((Ref.ObjectRef) this.i, 443));
                C320660Car c320660Car = this.f;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJIJJ, 10));
                Iterator<T> it = listLJIJJ.iterator();
                while (it.hasNext()) {
                    arrayList.add(new Pair(C322460Cdl.LIZ((C322460Cdl) it.next(), c320660Car.LJIILIIL, c320660Car.LJJIJIIJI), c320660Car.LJIIL));
                }
                return arrayList;
            }

            @Override // X.AbstractC321330Cbw, X.InterfaceC328310CnC
            public final void g1(boolean z) {
                C322170CdI.LJFF.getClass();
                AnchorV4LoadMoreRecyclerView anchorV4LoadMoreRecyclerView = C322170CdI.LJI;
                if (anchorV4LoadMoreRecyclerView != null) {
                    anchorV4LoadMoreRecyclerView.setScrollState(z);
                }
            }

            /* JADX WARN: Type inference failed for: r2v2, types: [T, android.view.View, android.view.ViewGroup] */
            @Override // X.AbstractC321670CcU
            public final View LIZLLL(LayoutInflater layoutInflater) {
                Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
                View viewInflate = View.inflate(this.e.b, R.layout.__res_0x7f0d0d52, null);
                Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
                ?? r2 = (ViewGroup) viewInflate;
                ECDraweeView eCDraweeView = (ECDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r2, R.id.ata);
                this.e.LJIIZILJ(r2, this.f.LIZ, this.g, Integer.valueOf(this.h));
                AbstractC321350Cby<C0CWR> abstractC321350Cby = this.e;
                Intrinsics.checkNotNull(eCDraweeView);
                abstractC321350Cby.LJIILLIIL(eCDraweeView, this.g.LIZ(), new ALambdaS153S0101000_7(this.e, (AbstractC321350Cby<C0CWR>) this.h, 1));
                AbstractC321350Cby<C0CWR> abstractC321350Cby2 = this.e;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r2, R.id.as__res_0x7f0a099b);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                ECUrlModel eCUrlModel = this.f.LIZJ;
                abstractC321350Cby2.getClass();
                AbstractC321350Cby.LJIILL((SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, eCUrlModel);
                View viewLJIL = this.e.LJIL(this.g, Integer.valueOf(this.h), this.d);
                if (viewLJIL != null) {
                    r2.addView(viewLJIL, r2.getChildCount());
                }
                this.e.LJIJ(r2, this.f);
                AbstractC321350Cby<C0CWR> abstractC321350Cby3 = this.e;
                abstractC321350Cby3.LJJI(abstractC321350Cby3.b, r2, this.g, this.d);
                this.i.element = r2;
                Function0 function0 = (Function0) CollectionsKt___CollectionsKt.getOrNull(this.e.f, this.d);
                if (function0 != null) {
                    function0.invoke();
                }
                C320660Car c320660Car = this.f;
                if (c320660Car.LJIJI != null) {
                    List<ECUrlModel> list = c320660Car.LJJ;
                    boolean z = false;
                    if (list == null || list.isEmpty()) {
                        C322170CdI c322170CdI = new C322170CdI(r2, this.e.c);
                        AbstractC321350Cby<C0CWR> abstractC321350Cby4 = this.e;
                        abstractC321350Cby4.h = c322170CdI;
                        ScrollMoreText scrollMoreText = this.f.LJIJI;
                        InterfaceC321340Cbx interfaceC321340Cbx = abstractC321350Cby4.c;
                        if (interfaceC321340Cbx != null && interfaceC321340Cbx.LJIIJ()) {
                            z = true;
                        }
                        return c322170CdI.LIZ(scrollMoreText, z);
                    }
                    return r2;
                }
                return r2;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, i2);
                this.d = i2;
                this.e = this;
                this.f = nodeVO;
                this.g = tLJIIJJI;
                this.h = i;
                this.i = objectRef;
            }
        };
    }

    public List<C322460Cdl> LJIJJ(T t2, Function0<? extends View> rootView) {
        ECUrlModel eCUrlModelLIZ;
        String description;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        if (t2 != null) {
            eCUrlModelLIZ = t2.LIZ();
            description = t2.getDescription();
        } else {
            eCUrlModelLIZ = null;
            description = null;
        }
        return CollectionsKt__CollectionsJVMKt.listOf(new C322460Cdl(null, eCUrlModelLIZ, null, null, null, description, false, null, null, 1981));
    }

    public final void LJJIFFI(C320660Car c320660Car, View view) {
        Object objLIZ;
        SlcRenderContext slcRenderContext;
        IAction iActionLIZ;
        SlcContext slcContext;
        InterfaceC321340Cbx interfaceC321340Cbx = this.c;
        if (interfaceC321340Cbx != null) {
            objLIZ = interfaceC321340Cbx.LIZ();
        } else {
            objLIZ = null;
        }
        if (objLIZ instanceof SlcRenderContext) {
            slcRenderContext = (SlcRenderContext) objLIZ;
        } else {
            slcRenderContext = null;
        }
        C321380Cc1 c321380Cc1 = c320660Car.LJJIJIIJIL;
        if (c321380Cc1 != null && (iActionLIZ = c321380Cc1.LIZ()) != null && view != null && (slcRenderContext instanceof SlcContext) && (slcContext = (SlcContext) slcRenderContext) != null) {
            SlcBaseViewHolderKt.handleAction(slcContext, null, iActionLIZ, view, null);
        }
    }

    public static void LJIILL(SimpleDraweeView simpleDraweeView, ECUrlModel eCUrlModel) {
        int i;
        int screen_width = SharedUtils.Companion.getSCREEN_WIDTH();
        if (eCUrlModel != null) {
            simpleDraweeView.setVisibility(0);
            ImageExtensionsKt.LJJIIZ(simpleDraweeView, new C1886380z4z("ec_detail", "ec_product_header_image"));
            int height = -1;
            if (eCUrlModel.getWidth() == 0) {
                i = -1;
            } else {
                i = screen_width;
            }
            if (eCUrlModel.getWidth() != 0) {
                height = (screen_width * eCUrlModel.getHeight()) / eCUrlModel.getWidth();
            }
            ECFrescoHelper.bindImage(simpleDraweeView, eCUrlModel, i, height, (Postprocessor) null, new C331150Crm((List) eCUrlModel.getUrlList(), ImagePosition.GOODS_HEADER.getValue(), (Function0) null, false, 28));
            return;
        }
        simpleDraweeView.setVisibility(8);
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [com.bytedance.android.shopping.anchorv4.voavhs.head.base.BaseHeadViewHolderBuilder$buildHeadViewHolders$2] */
    @Override // X.C0CXC
    public final BaseHeadViewHolderBuilder$buildHeadViewHolders$2 LJIIJ(final C320660Car nodeVO, final int i) {
        Intrinsics.checkNotNullParameter(nodeVO, "nodeVO");
        final T tLJIIJJI = LJIIJJI(nodeVO);
        final int i2 = this.e;
        this.e = i2 + 1;
        View viewInflate = View.inflate(this.b, R.layout.__res_0x7f0d0d52, null);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        final ViewGroup viewGroup = (ViewGroup) viewInflate;
        ECDraweeView eCDraweeView = (ECDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.ata);
        LJIIZILJ(viewGroup, nodeVO.LIZ, tLJIIJJI, Integer.valueOf(i));
        Intrinsics.checkNotNull(eCDraweeView);
        LJIILLIIL(eCDraweeView, tLJIIJJI.LIZ(), new Function0<Unit>(this) { // from class: com.bytedance.android.shopping.anchorv4.voavhs.head.base.BaseHeadViewHolderBuilder$buildHeadViewHolders$1
            public final /* synthetic */ AbstractC321350Cby<C0CWR> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
                this.this$0 = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                int iIntValue;
                InterfaceC321340Cbx interfaceC321340Cbx;
                Integer defaultIndex;
                InterfaceC321340Cbx interfaceC321340Cbx2 = this.this$0.c;
                if (interfaceC321340Cbx2 != null && (defaultIndex = interfaceC321340Cbx2.getDefaultIndex()) != null) {
                    iIntValue = defaultIndex.intValue();
                } else {
                    iIntValue = 0;
                }
                if (i == iIntValue && (interfaceC321340Cbx = this.this$0.c) != null) {
                    interfaceC321340Cbx.LJIIZILJ();
                }
                return Unit.INSTANCE;
            }
        });
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.as__res_0x7f0a099b);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        LJIILL((SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, nodeVO.LIZJ);
        View viewLJIL = LJIL(tLJIIJJI, Integer.valueOf(i), i2);
        if (viewLJIL != null) {
            viewGroup.addView(viewLJIL, viewGroup.getChildCount());
        }
        LJIJ(viewGroup, nodeVO);
        LJJI(this.b, viewGroup, tLJIIJJI, i2);
        final Context context = this.b;
        return new AbstractC321330Cbw(i2, context) { // from class: com.bytedance.android.shopping.anchorv4.voavhs.head.base.BaseHeadViewHolderBuilder$buildHeadViewHolders$2
            @Override // X.AbstractC321670CcU
            public final void LJFF() {
                this.LJJIFFI(nodeVO, viewGroup);
            }

            @Override // X.AbstractC321670CcU
            public final void LJ() {
                C0CSY c0csyLJIJI = this.LJIJI(tLJIIJJI, Integer.valueOf(i));
                if (c0csyLJIJI != null) {
                    c0csyLJIJI.LIZIZ(nodeVO.LJIILL);
                }
            }

            @Override // X.AbstractC321330Cbw
            public final C321320Cbv LJII() {
                String type = nodeVO.LIZ;
                if (type == null) {
                    type = HeadViewType.PICTURE.getType();
                }
                return new C321320Cbv(type, this.c);
            }

            @Override // X.AbstractC321330Cbw
            public final List<Pair<C322460Cdl, String>> LJI() {
                if (!Intrinsics.areEqual(nodeVO.LJIILJJIL, Boolean.FALSE)) {
                    AbstractC321350Cby<C0CWR> abstractC321350Cby = this;
                    C0CWR c0cwr = tLJIIJJI;
                    final ViewGroup viewGroup2 = viewGroup;
                    List<C322460Cdl> listLJIJJ = abstractC321350Cby.LJIJJ(c0cwr, new Function0<View>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.head.base.BaseHeadViewHolderBuilder$buildHeadViewHolders$2$extractBrowseNodeWithType$browseNode$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ View invoke() {
                            return viewGroup2;
                        }
                    });
                    C320660Car c320660Car = nodeVO;
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJIJJ, 10));
                    Iterator<T> it = listLJIJJ.iterator();
                    while (it.hasNext()) {
                        arrayList.add(new Pair(C322460Cdl.LIZ((C322460Cdl) it.next(), c320660Car.LJIILIIL, c320660Car.LJJIJIIJI), c320660Car.LJIIL));
                    }
                    return arrayList;
                }
                return CollectionsKt__CollectionsKt.emptyList();
            }

            @Override // X.AbstractC321330Cbw, X.InterfaceC328310CnC
            public final void g1(boolean z) {
                C322170CdI.LJFF.getClass();
                AnchorV4LoadMoreRecyclerView anchorV4LoadMoreRecyclerView = C322170CdI.LJI;
                if (anchorV4LoadMoreRecyclerView != null) {
                    anchorV4LoadMoreRecyclerView.setScrollState(z);
                }
            }

            @Override // X.AbstractC321670CcU
            public final View LIZLLL(LayoutInflater layoutInflater) {
                Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
                C320660Car c320660Car = nodeVO;
                if (c320660Car.LJIJI != null) {
                    List<ECUrlModel> list = c320660Car.LJJ;
                    boolean z = false;
                    if (list == null || list.isEmpty()) {
                        C322170CdI c322170CdI = new C322170CdI(viewGroup, this.c);
                        ScrollMoreText scrollMoreText = nodeVO.LJIJI;
                        InterfaceC321340Cbx interfaceC321340Cbx = this.c;
                        if (interfaceC321340Cbx != null && interfaceC321340Cbx.LJIIJ()) {
                            z = true;
                        }
                        return c322170CdI.LIZ(scrollMoreText, z);
                    }
                }
                return viewGroup;
            }
        };
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJ(android.view.ViewGroup r6, X.C320660Car r7) {
        /*
            r5 = this;
            X.0Cbx r0 = r5.c
            r3 = 0
            if (r0 == 0) goto L85
            java.lang.Object r4 = r0.LIZ()
        L9:
            boolean r0 = r4 instanceof com.bytedance.android.ecom.arch.slice.render.context.SlcRenderContext
            if (r0 == 0) goto L83
            com.bytedance.android.ecom.arch.slice.render.context.SlcRenderContext r4 = (com.bytedance.android.ecom.arch.slice.render.context.SlcRenderContext) r4
        Lf:
            X.0Cc1 r0 = r7.LJJIJIIJIL
            if (r0 == 0) goto L80
            X.0Cc6 r0 = r0.LIZIZ()
            if (r0 == 0) goto L80
            com.bytedance.android.ecom.arch.slice.render.SlcElement r0 = r0.LIZ()
            if (r0 == 0) goto L80
            if (r4 == 0) goto L80
            com.bytedance.android.ecom.arch.slice.render.SliceRender r2 = com.bytedance.android.ecom.arch.slice.render.SliceRender.INSTANCE
            X.0Cc1 r0 = r7.LJJIJIIJIL
            X.0Cc6 r0 = r0.LIZIZ()
            com.bytedance.android.ecom.arch.slice.render.SlcElement r1 = r0.LIZ()
            r2.getClass()
            X.0zKp r0 = com.bytedance.android.ecom.arch.slice.render.SlcTemplateViewInfo.Companion
            com.bytedance.android.ecom.arch.slice.render.SlcTemplateViewInfo r3 = r0.LIZ(r4, r1, r3)
            X.0Cc1 r0 = r7.LJJIJIIJIL
            java.util.Map r0 = r0.LIZJ()
            if (r0 == 0) goto L68
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>()
            r2.putAll(r0)
            X.0Cbx r0 = r5.c
            if (r0 == 0) goto L81
            boolean r1 = r0.LJII()
            r0 = 1
            if (r1 != r0) goto L81
        L51:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)
            java.lang.String r0 = "special_size"
            r2.put(r0, r1)
            java.lang.String r0 = "data"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r2)
            java.util.Map r1 = kotlin.collections.MapsKt.mapOf(r0)
            r0 = 0
            r3.bindData(r1, r0)
        L68:
            X.0CWf r0 = new X.0CWf
            r0.<init>()
            r3.setActionHandler(r0)
            android.view.View r2 = r3.getView()
            android.view.ViewGroup$LayoutParams r1 = new android.view.ViewGroup$LayoutParams
            r0 = -1
            r1.<init>(r0, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r2, r1)
            r6.addView(r2)
        L80:
            return
        L81:
            r0 = 0
            goto L51
        L83:
            r4 = r3
            goto Lf
        L85:
            r4 = r3
            goto L9
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC321350Cby.LJIJ(android.view.ViewGroup, X.0Car):void");
    }

    public View LJIL(T t2, Integer num, int i) {
        return LJIJJLI(t2);
    }

    public final void LJIILLIIL(ECDraweeView eCDraweeView, ECUrlModel eCUrlModel, Function0<Unit> function0) {
        if (eCUrlModel != null) {
            ImageExtensionsKt.LJJIIZ(eCDraweeView, new C1886380z4z("ec_detail", "ec_product_header_image"));
            ECFrescoHelper.bindImage(eCDraweeView, eCUrlModel, new C331150Crm((List) eCUrlModel.getUrlList(), ImagePosition.GOODS_HEADER.getValue(), (Function0) function0, false, 24));
            InterfaceC321340Cbx interfaceC321340Cbx = this.c;
            if (interfaceC321340Cbx != null && interfaceC321340Cbx.LJII()) {
                ViewGroup.LayoutParams layoutParams = eCDraweeView.getLayoutParams();
                layoutParams.width = -1;
                layoutParams.height = -2;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(eCDraweeView, layoutParams);
                eCDraweeView.setAdjustMode(2);
            }
            eCDraweeView.setVisibility(0);
            return;
        }
        eCDraweeView.setVisibility(8);
    }

    public final void LJIIZILJ(View view, String str, final T t2, final Integer num) {
        view.setBackgroundColor(C333640Cvn.LIZIZ(R.color.__res_0x7f060acb));
        if (!Intrinsics.areEqual(str, HeadViewType.VIDEO.getType())) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new AbstractViewOnClickListenerC324150CgU() { // from class: X.0Cc4
                @Override // X.AbstractViewOnClickListenerC324150CgU
                public final void LIZ(View v) {
                    Intrinsics.checkNotNullParameter(v, "v");
                    C0CSY c0csyLJIJI = this.g.LJIJI(t2, num);
                    if (c0csyLJIJI != null) {
                        c0csyLJIJI.LIZ(0);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Incorrect types in method signature: (LX/0Cby<TT;>;TT;Ljava/lang/Integer;)V */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(null, 0 == true ? 1 : 0, 3);
                }
            });
        }
    }
}
