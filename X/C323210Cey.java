package X;

import X.C323210Cey;
import X.C323220Cez;
import X.C323230Cf0;
import Y.ACListenerS42S0100000_4;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.ECFrescoHelper;
import com.bytedance.android.ec.core.utils.ScreenUtils;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv4.nav.AnchorV4SearchEditView;
import com.bytedance.android.shopping.anchorv4.voavhs.base.components.TagsScrollBoxComponentView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0Cey, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C323210Cey extends FrameLayout {
    public static int r;
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f1461m;
    public final Lazy n;
    public boolean o;
    public InterfaceC327280ClX p;
    public Function0<? extends InterfaceC328280Cn9> q;

    public final InterfaceC327280ClX getContainerAbility() {
        return this.p;
    }

    public final Function0<InterfaceC328280Cn9> getHeadViewAbility() {
        return this.q;
    }

    private final ImageView getCloseBtn() {
        return (ImageView) this.a.getValue();
    }

    private final ImageView getCloseShadowBtn() {
        return (ImageView) this.b.getValue();
    }

    private final View getDarkArea() {
        return (View) this.d.getValue();
    }

    private final C323220Cez getNavBlurHandler() {
        return (C323220Cez) this.n.getValue();
    }

    private final View getTopAreaMask() {
        return (View) this.l.getValue();
    }

    private final View getWhiteArea() {
        return (View) this.e.getValue();
    }

    public final TagsScrollBoxComponentView getDarkIcons() {
        Object value = this.g.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TagsScrollBoxComponentView) value;
    }

    public final ViewGroup getDarkIconsLayout() {
        Object value = this.f.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ViewGroup) value;
    }

    public final TagsScrollBoxComponentView getLightIcons() {
        Object value = this.i.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TagsScrollBoxComponentView) value;
    }

    public final ViewGroup getLightIconsLayout() {
        Object value = this.h.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ViewGroup) value;
    }

    public final TagsScrollBoxComponentView getOffscreenIcons() {
        Object value = this.j.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TagsScrollBoxComponentView) value;
    }

    public final AnchorV4SearchEditView getSearchEditView() {
        Object value = this.c.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (AnchorV4SearchEditView) value;
    }

    public final TextView getTitleView() {
        Object value = this.k.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    public final View getTopAreaMaskV2() {
        return (View) this.f1461m.getValue();
    }

    public final void LIZIZ() {
        View topAreaMaskV2;
        if (C323230Cf0.LIZIZ()) {
            return;
        }
        C322130CdE.LIZ.getClass();
        if (C322130CdE.LIZIZ() && (topAreaMaskV2 = getTopAreaMaskV2()) != null) {
            topAreaMaskV2.setVisibility(0);
        }
        C323220Cez navBlurHandler = getNavBlurHandler();
        if (navBlurHandler != null && C322130CdE.LIZ() && !navBlurHandler.LJI) {
            RecyclerView recyclerView = navBlurHandler.LIZJ;
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(recyclerView.getRootView().getContext());
            linearLayoutManager.setOrientation(0);
            recyclerView.setLayoutManager(linearLayoutManager);
            final Context context = recyclerView.getRootView().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            final Function0<InterfaceC328280Cn9> function0 = navBlurHandler.LIZIZ;
            recyclerView.setAdapter(new RecyclerView.Adapter<C323290Cf6>(context, function0) { // from class: X.0Cf5
                public final Function0<InterfaceC328280Cn9> a;
                public final int b;
                public List<? extends ECUrlModel> c;

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public final int getItemCount() {
                    List<ECUrlModel> listLJIIJJI;
                    InterfaceC328280Cn9 interfaceC328280Cn9Invoke;
                    if (this.c == null) {
                        Function0<InterfaceC328280Cn9> function02 = this.a;
                        if (function02 != null && (interfaceC328280Cn9Invoke = function02.invoke()) != null) {
                            listLJIIJJI = interfaceC328280Cn9Invoke.LJIIJJI();
                        } else {
                            listLJIIJJI = null;
                        }
                        this.c = listLJIIJJI;
                    }
                    List<? extends ECUrlModel> list = this.c;
                    if (list != null) {
                        return list.size();
                    }
                    return 0;
                }

                /* JADX WARN: Multi-variable type inference failed */
                {
                    Intrinsics.checkNotNullParameter(context, "ctx");
                    this.a = function0;
                    this.b = ScreenUtils.getScreenWidth2(context);
                }

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Context context2 = parent.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    View viewInflate = PluginResourcesKt.inflate(context2, R.layout.__res_0x7f0d34d8, parent, false);
                    C323290Cf6 c323290Cf6 = new C323290Cf6(viewInflate);
                    c323290Cf6.a = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ryz);
                    c323290Cf6.b = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ryy);
                    c323290Cf6.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ryx);
                    return c323290Cf6;
                }

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
                    Object orNull;
                    boolean z;
                    List<ECUrlModel> listLJIIJJI;
                    InterfaceC328280Cn9 interfaceC328280Cn9Invoke;
                    C323290Cf6 holder = (C323290Cf6) viewHolder;
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    ECUrlModel eCUrlModel = null;
                    if (this.c == null) {
                        Function0<InterfaceC328280Cn9> function02 = this.a;
                        if (function02 != null && (interfaceC328280Cn9Invoke = function02.invoke()) != null) {
                            listLJIIJJI = interfaceC328280Cn9Invoke.LJIIJJI();
                        } else {
                            listLJIIJJI = null;
                        }
                        this.c = listLJIIJJI;
                    }
                    List<? extends ECUrlModel> list = this.c;
                    if (list != null) {
                        orNull = CollectionsKt___CollectionsKt.getOrNull(list, i);
                    } else {
                        orNull = null;
                    }
                    if (orNull != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!z) {
                        SimpleDraweeView simpleDraweeView = holder.b;
                        if (simpleDraweeView != null) {
                            simpleDraweeView.setVisibility(8);
                        }
                        View view = holder.c;
                        if (view != null) {
                            view.setVisibility(0);
                            return;
                        }
                        return;
                    }
                    SimpleDraweeView simpleDraweeView2 = holder.b;
                    List<? extends ECUrlModel> list2 = this.c;
                    if (list2 != null) {
                        eCUrlModel = (ECUrlModel) CollectionsKt___CollectionsKt.getOrNull(list2, i);
                    }
                    ECFrescoHelper.bindImage(simpleDraweeView2, eCUrlModel);
                    SimpleDraweeView simpleDraweeView3 = holder.b;
                    if (simpleDraweeView3 != null) {
                        simpleDraweeView3.setVisibility(0);
                    }
                    View view2 = holder.c;
                    if (view2 != null) {
                        view2.setVisibility(8);
                    }
                    if (!holder.d) {
                        View view3 = holder.a;
                        if (view3 != null) {
                            view3.scrollBy(0, ((int) (this.b * 0.6f)) - C333640Cvn.LIZ(R.dimen.__res_0x7f0702c4));
                        }
                        holder.d = true;
                    }
                    SimpleDraweeView simpleDraweeView4 = holder.b;
                    if (simpleDraweeView4 == null) {
                        return;
                    }
                    ViewGroup.LayoutParams layoutParams = simpleDraweeView4.getLayoutParams();
                    int i2 = (int) (this.b * 1.6f);
                    layoutParams.width = i2;
                    layoutParams.height = i2;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(simpleDraweeView4, layoutParams);
                }
            });
            recyclerView.setAdapter(recyclerView.getAdapter());
            recyclerView.setVisibility(0);
            navBlurHandler.LJI = true;
        }
    }

    public final void setContainerAbility(InterfaceC327280ClX interfaceC327280ClX) {
        this.p = interfaceC327280ClX;
    }

    public final void setHeadViewAbility(Function0<? extends InterfaceC328280Cn9> function0) {
        this.q = function0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (this.o) {
            return super.dispatchTouchEvent(ev);
        }
        return false;
    }

    public final void LIZJ(int i) {
        C323220Cez navBlurHandler;
        if (!C323230Cf0.LIZIZ() && (navBlurHandler = getNavBlurHandler()) != null) {
            C322130CdE.LIZ.getClass();
            if (C322130CdE.LIZ()) {
                int i2 = navBlurHandler.LIZLLL;
                float fCoerceAtMost = 1.0f;
                if (i2 != 0) {
                    fCoerceAtMost = RangesKt___RangesKt.coerceAtMost(1.0f, i / i2);
                }
                navBlurHandler.LIZ.setAlpha(1 - ((float) Math.sqrt(fCoerceAtMost)));
            }
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.nav2.AnchorV4NavArea", "com_bytedance_android_shopping_anchorv4_nav_AnchorV4NavArea_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setupWithFullMode(boolean z) {
        int i;
        int i2;
        C333840Cw7.LIZ.getClass();
        if (C333840Cw7.LIZ() && !z) {
            setAlpha(0.0f);
            setVisibility(4);
        }
        ImageView closeBtn = getCloseBtn();
        if (z) {
            i = R.drawable.__res_0x7f081909;
        } else {
            i = R.drawable.__res_0x7f0810d6;
        }
        closeBtn.setImageResource(i);
        ImageView closeShadowBtn = getCloseShadowBtn();
        if (z) {
            i2 = R.drawable.__res_0x7f08190a;
        } else {
            i2 = R.drawable.__res_0x7f0810d8;
        }
        closeShadowBtn.setImageResource(i2);
    }

    public final void LIZLLL(float f) {
        String str;
        C333840Cw7.LIZ.getClass();
        if (C333840Cw7.LIZ()) {
            f = 1.0f;
        }
        for (View view : CollectionsKt__CollectionsKt.listOf((Object[]) new View[]{getDarkArea(), getCloseBtn()})) {
            view.setAlpha(1 - f);
            if (view.getAlpha() == 0.0f && ECSettingKeys.getEC_NON_BARRIER_OPT()) {
                Intrinsics.checkNotNull(view);
                view.setVisibility(8);
            } else if (ECSettingKeys.getEC_NON_BARRIER_OPT()) {
                Intrinsics.checkNotNull(view);
                view.setVisibility(0);
            }
        }
        for (View view2 : CollectionsKt__CollectionsKt.listOf((Object[]) new View[]{getSearchEditView(), getWhiteArea(), getCloseShadowBtn(), getTopAreaMask(), getTopAreaMaskV2()})) {
            if (view2 != null) {
                view2.setAlpha(f);
            }
        }
        AnchorV4SearchEditView searchEditView = getSearchEditView();
        InterfaceC323240Cf1 logAction = searchEditView.getLogAction();
        if (logAction != null) {
            C327540Clx searchParams = searchEditView.getSearchParams();
            if (searchParams != null) {
                str = searchParams.LIZJ;
            } else {
                str = null;
            }
            logAction.LIZIZ(str, searchEditView.getSearchInfo());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C323210Cey(Context context) {
        float f;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(new Function0<ImageView>() { // from class: com.bytedance.android.shopping.anchorv4.nav.AnchorV4NavArea$closeBtn$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ ImageView invoke() {
                return (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.this$0, R.id.at__res_0x7f0a09c2);
            }
        });
        this.b = LazyKt__LazyJVMKt.lazy(new Function0<ImageView>() { // from class: com.bytedance.android.shopping.anchorv4.nav.AnchorV4NavArea$closeShadowBtn$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ ImageView invoke() {
                return (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.this$0, R.id.at__res_0x7f0a09c3);
            }
        });
        this.c = LazyKt__LazyJVMKt.lazy(new Function0<AnchorV4SearchEditView>() { // from class: com.bytedance.android.shopping.anchorv4.nav.AnchorV4NavArea$searchEditView$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ AnchorV4SearchEditView invoke() {
                return (AnchorV4SearchEditView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.this$0, R.id.aum);
            }
        });
        this.d = LazyKt__LazyJVMKt.lazy(new Function0<View>() { // from class: com.bytedance.android.shopping.anchorv4.nav.AnchorV4NavArea$darkArea$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ View invoke() {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.this$0, R.id.aua);
            }
        });
        this.e = LazyKt__LazyJVMKt.lazy(new Function0<View>() { // from class: com.bytedance.android.shopping.anchorv4.nav.AnchorV4NavArea$whiteArea$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ View invoke() {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.this$0, R.id.aub);
            }
        });
        this.f = LazyKt__LazyJVMKt.lazy(new Function0<ViewGroup>() { // from class: com.bytedance.android.shopping.anchorv4.nav.AnchorV4NavArea$darkIconsLayout$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ ViewGroup invoke() {
                return (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.this$0, R.id._00f_res_0x7f0aafa3);
            }
        });
        this.g = LazyKt__LazyJVMKt.lazy(new Function0<TagsScrollBoxComponentView>() { // from class: com.bytedance.android.shopping.anchorv4.nav.AnchorV4NavArea$darkIcons$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ TagsScrollBoxComponentView invoke() {
                return (TagsScrollBoxComponentView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.this$0, R.id._00e_res_0x7f0aafa2);
            }
        });
        this.h = LazyKt__LazyJVMKt.lazy(new Function0<ViewGroup>() { // from class: com.bytedance.android.shopping.anchorv4.nav.AnchorV4NavArea$lightIconsLayout$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ ViewGroup invoke() {
                return (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.this$0, R.id._00h_res_0x7f0aafa5);
            }
        });
        this.i = LazyKt__LazyJVMKt.lazy(new Function0<TagsScrollBoxComponentView>() { // from class: com.bytedance.android.shopping.anchorv4.nav.AnchorV4NavArea$lightIcons$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ TagsScrollBoxComponentView invoke() {
                return (TagsScrollBoxComponentView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.this$0, R.id._00g_res_0x7f0aafa4);
            }
        });
        this.j = LazyKt__LazyJVMKt.lazy(new Function0<TagsScrollBoxComponentView>() { // from class: com.bytedance.android.shopping.anchorv4.nav.AnchorV4NavArea$offscreenIcons$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ TagsScrollBoxComponentView invoke() {
                return (TagsScrollBoxComponentView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.this$0, R.id._00i_res_0x7f0aafa6);
            }
        });
        this.k = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.bytedance.android.shopping.anchorv4.nav.AnchorV4NavArea$titleView$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ TextView invoke() {
                return (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.this$0, R.id.ave);
            }
        });
        this.l = LazyKt__LazyJVMKt.lazy(new Function0<View>() { // from class: com.bytedance.android.shopping.anchorv4.nav.AnchorV4NavArea$topAreaMask$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ View invoke() {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.this$0, R.id.avk);
            }
        });
        this.f1461m = LazyKt__LazyJVMKt.lazy(new Function0<View>() { // from class: com.bytedance.android.shopping.anchorv4.nav.AnchorV4NavArea$topAreaMaskV2$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ View invoke() {
                if (!C323230Cf0.LIZIZ()) {
                    return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.this$0, R.id.avl);
                }
                return null;
            }
        });
        this.n = LazyKt__LazyJVMKt.lazy(new Function0<C323220Cez>() { // from class: com.bytedance.android.shopping.anchorv4.nav.AnchorV4NavArea$navBlurHandler$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ C323220Cez invoke() {
                View topAreaMaskV2 = this.this$0.getTopAreaMaskV2();
                if (topAreaMaskV2 != null) {
                    C323210Cey c323210Cey = this.this$0;
                    if (!C323230Cf0.LIZIZ()) {
                        return new C323220Cez(topAreaMaskV2, c323210Cey.getHeadViewAbility());
                    }
                    return null;
                }
                return null;
            }
        });
        this.o = true;
        ShoppingAsyncInflater.Companion.get(context).getView(C323230Cf0.LIZ(), this, true);
        C333840Cw7.LIZ.getClass();
        if (C333840Cw7.LIZ()) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        setAlpha(f);
        if (C333840Cw7.LIZ()) {
            LIZLLL(1.0f);
            C322130CdE.LIZ.getClass();
            if (C322130CdE.LIZIZ()) {
                AnchorV4SearchEditView searchEditView = getSearchEditView();
                ViewGroup.LayoutParams layoutParams = searchEditView.getLayoutParams();
                if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                    marginLayoutParams2.leftMargin = 0;
                    marginLayoutParams2.rightMargin = 0;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(searchEditView, marginLayoutParams2);
                }
                ViewGroup lightIconsLayout = getLightIconsLayout();
                ViewGroup.LayoutParams layoutParams2 = lightIconsLayout.getLayoutParams();
                if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                    marginLayoutParams.leftMargin = 0;
                    marginLayoutParams.rightMargin = 0;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(lightIconsLayout, marginLayoutParams);
                }
                getCloseShadowBtn().setPadding(0, C357840Dtj.LIZIZ(5), 0, C357840Dtj.LIZIZ(5));
            }
        }
        Iterator it = CollectionsKt__CollectionsKt.listOf((Object[]) new ImageView[]{getCloseBtn(), getCloseShadowBtn()}).iterator();
        while (it.hasNext()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) it.next(), new ACListenerS42S0100000_4(this, 37));
        }
    }

    public final void LJ(Boolean bool, boolean z) {
        int i;
        if (bool != null && bool.booleanValue()) {
            ImageView closeBtn = getCloseBtn();
            if (z) {
                i = R.drawable.__res_0x7f08190a;
            } else {
                i = R.drawable.__res_0x7f0810d8;
            }
            closeBtn.setImageResource(i);
        }
    }

    public final void LIZ(boolean z, boolean z2, Integer num, Integer num2) {
        C323220Cez navBlurHandler;
        int iIntValue;
        int i;
        int iIntValue2;
        LinearLayoutManager linearLayoutManager;
        int iIntValue3;
        if (!C323230Cf0.LIZIZ() && (navBlurHandler = getNavBlurHandler()) != null) {
            C322130CdE.LIZ.getClass();
            if (C322130CdE.LIZ()) {
                int iIntValue4 = 0;
                if (z2) {
                    RecyclerView.LayoutManager layoutManager = navBlurHandler.LIZJ.getLayoutManager();
                    if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
                        if (num != null) {
                            iIntValue3 = num.intValue();
                        } else {
                            iIntValue3 = 0;
                        }
                        if (num2 != null) {
                            iIntValue4 = num2.intValue();
                        }
                        linearLayoutManager.scrollToPositionWithOffset(iIntValue3, iIntValue4);
                        return;
                    }
                    return;
                }
                RecyclerView recyclerView = navBlurHandler.LIZJ;
                if (z) {
                    if (num != null) {
                        iIntValue2 = (num.intValue() - navBlurHandler.LJ) * navBlurHandler.LIZLLL;
                    } else {
                        iIntValue2 = 0;
                    }
                } else if (num != null) {
                    if (num2 != null) {
                        iIntValue = (num.intValue() * navBlurHandler.LIZLLL) + num2.intValue();
                        i = (navBlurHandler.LJ * navBlurHandler.LIZLLL) + navBlurHandler.LJFF;
                        iIntValue2 = iIntValue - i;
                    }
                    iIntValue2 = 0;
                } else {
                    if (num2 != null) {
                        iIntValue = num2.intValue();
                        i = navBlurHandler.LJFF;
                        iIntValue2 = iIntValue - i;
                    }
                    iIntValue2 = 0;
                }
                recyclerView.scrollBy(iIntValue2, 0);
                if (num != null) {
                    navBlurHandler.LJ = num.intValue();
                }
                if (num2 == null || z) {
                    return;
                }
                navBlurHandler.LJFF = num2.intValue();
            }
        }
    }
}
