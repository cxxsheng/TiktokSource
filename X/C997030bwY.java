package X;

import Y.ACListenerS40S0100000_2;
import Y.ATListenerS613S0100000_2;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.util.Range;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.monitor.NearbyC2FmpManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.play.INearbyC2PlayStateListener;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.view.C2TextStyleLoader;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.basic.experiment.NearbyLargeFontModeCompat;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2CoverCropExp;
import com.ss.android.ugc.aweme.bizmodule.c2feed.feed.presenter.NearbyC2DiggPresenter;
import com.ss.android.ugc.aweme.bizmodule.c2feed.feed.presenter.NearbyC2FeedbackPresent;
import com.ss.android.ugc.aweme.bizmodule.common.tabmenu.base.NearbyTabPopupMenuManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.android.ugc.aweme.o.oseekbar.util.ExtKt;
import com.ss.android.ugc.aweme.profile.util.extensions.UtilityKotlinExtentionsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.NearbyVideoAttribute;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.greenrobot.eventbus.Subscribe;
import t.TimonTransmit;

/* renamed from: X.0bwY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C997030bwY extends AbstractC991990boQ {
    public final float r;
    public final C997520bxL s;

    @Override // X.AbstractC988070bi6, X.InterfaceC997190bwo
    public final InterfaceC997150bwk LLJILJILJ() {
        return this.s;
    }

    @Override // X.AbstractC988070bi6, X.InterfaceC997190bwo
    public final int T() {
        return getLayoutPosition();
    }

    @Override // X.AbstractC988070bi6, X.InterfaceC997190bwo
    public final NearbyPageType getPageType() {
        return this.h.LIZ.getPageType();
    }

    @Override // X.AbstractC988070bi6, com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder
    public final void bind() {
        super.bind();
        C1002590c5W.LIZ(this.h.LIZ.getPageType()).register(this);
        TimonTransmit.android_view_View_post(this.itemView, new Runnable() { // from class: X.0bwd
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C997060bwb c997060bwb = C997060bwb.LJ;
                if (c997060bwb != null && c997060bwb.LIZLLL) {
                    this.a.p2();
                }
            }
        });
    }

    @Override // X.AbstractC988070bi6, com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder
    public final void i2() {
        INearbyC2PlayStateListener iNearbyC2PlayStateListener;
        super.i2();
        C1002590c5W.LIZ(this.h.LIZ.getPageType()).unregister(this);
        C997520bxL c997520bxL = this.s;
        if (c997520bxL != null && (iNearbyC2PlayStateListener = this.h.LIZLLL) != null) {
            iNearbyC2PlayStateListener.LIZ(c997520bxL, new Range<>(Float.valueOf(0.0f), Float.valueOf(0.0f)));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v16, types: [X.0bwc, android.view.View$OnLayoutChangeListener] */
    /* JADX WARN: Type inference failed for: r2v3, types: [X.0bwf, java.lang.Runnable] */
    /* JADX WARN: Type inference failed for: r9v0, types: [X.0bwe, X.0bwg] */
    public final void p2() {
        Rect rectLIZIZ;
        NearbyC2CardData nearbyC2CardData;
        Aweme aweme;
        C997060bwb c997060bwb = C997060bwb.LJ;
        if (c997060bwb == null || c997060bwb.LIZJ) {
            return;
        }
        String awemeId = c997060bwb.LIZ.getAwemeId();
        C2Model mCurrentData = getMCurrentData();
        String aid = null;
        if (mCurrentData != null && (mCurrentData instanceof NearbyC2CardData) && (nearbyC2CardData = (NearbyC2CardData) mCurrentData) != null && (aweme = nearbyC2CardData.getAweme()) != null) {
            aid = aweme.getAid();
        }
        if (Intrinsics.areEqual(awemeId, aid) && !C997040bwZ.LIZ) {
            if (C980830bWQ.LIZJ(getPageType())) {
                View itemView = this.itemView;
                Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                final float f = this.r;
                final NearbyPageType pageType = this.h.LIZ.getPageType();
                final ?? r9 = new InterfaceC997110bwg() { // from class: X.0bwe
                    public DuxTextView LIZ;

                    @Override // X.InterfaceC997110bwg
                    public final void LIZIZ() {
                    }

                    @Override // X.InterfaceC997110bwg
                    public final void onHide() {
                        DuxTextView duxTextView = this.LIZ;
                        if (duxTextView != null) {
                            duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxTextView.getContext(), R.color.__res_0x7f0614ac));
                            duxTextView.setBackgroundResource(R.drawable.__res_0x7f0849f8);
                        }
                    }

                    @Override // X.InterfaceC997110bwg
                    public final void onShow() {
                        DuxTextView duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZIZ.itemView, R.id.r0i);
                        if (duxTextView != null) {
                            duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxTextView.getContext(), R.color.__res_0x7f0614ad));
                            duxTextView.setBackgroundResource(R.drawable.__res_0x7f0849f9);
                            this.LIZ = duxTextView;
                        }
                    }

                    @Override // X.InterfaceC997110bwg
                    public final void LIZ(boolean z) {
                        if (z) {
                            this.LIZIZ.itemView.performClick();
                        }
                    }
                };
                float showTime = c997060bwb.LIZ.getShowTime();
                Intrinsics.checkNotNullParameter(pageType, "pageType");
                if (!C997040bwZ.LIZ && itemView.isAttachedToWindow() && (rectLIZIZ = C997040bwZ.LIZIZ(itemView)) != null) {
                    Context context = itemView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    ViewGroup viewGroupLIZ = C997040bwZ.LIZ(context);
                    if (viewGroupLIZ != null) {
                        C997040bwZ.LIZIZ = r9;
                        View view = new View(itemView.getContext());
                        C997040bwZ.LIZLLL = new WeakReference<>(view);
                        C997040bwZ.LIZLLL(itemView, rectLIZIZ, f);
                        ?? r0 = new View.OnLayoutChangeListener(f) { // from class: X.0bwc
                            public final float a;

                            {
                                this.a = f;
                            }

                            @Override // android.view.View.OnLayoutChangeListener
                            public final void onLayoutChange(View view2, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                                Rect rectLIZIZ2;
                                if (view2 == null || (rectLIZIZ2 = C997040bwZ.LIZIZ(view2)) == null) {
                                    return;
                                }
                                Rect rect = C997040bwZ.LJI;
                                if (rect == null || !rectLIZIZ2.contains(rect)) {
                                    C997040bwZ.LIZLLL(view2, rectLIZIZ2, this.a);
                                }
                            }
                        };
                        itemView.addOnLayoutChangeListener(r0);
                        C997040bwZ.LIZJ = r0;
                        C058C c058c = new C058C() { // from class: X.0bwa
                            @Override // X.C058C
                            public final void LIZ(MotionEvent position, View view2) {
                                boolean zContains;
                                Intrinsics.checkNotNullParameter(view2, "view");
                                Intrinsics.checkNotNullParameter(position, "position");
                                InterfaceC997110bwg interfaceC997110bwg = r9;
                                if (interfaceC997110bwg != null) {
                                    Rect rect = C997040bwZ.LJI;
                                    if (rect != null) {
                                        zContains = rect.contains((int) position.getRawX(), (int) position.getRawY());
                                    } else {
                                        zContains = false;
                                    }
                                    interfaceC997110bwg.LIZ(zContains);
                                }
                                C997040bwZ.LIZJ(pageType);
                            }
                        };
                        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view, new ATListenerS613S0100000_2(c058c, 16));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(c058c, 4636));
                        viewGroupLIZ.addView(view, new ViewGroup.LayoutParams(-1, -1));
                        C997040bwZ.LIZ = true;
                        if (showTime > 0.0f) {
                            ?? r2 = new Runnable() { // from class: X.0bwf
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    if (C997040bwZ.LIZ) {
                                        C997040bwZ.LIZJ(pageType);
                                    }
                                }
                            };
                            TimonTransmit.android_view_View_postDelayed(view, r2, (long) (showTime * 1000));
                            C997040bwZ.LJFF = r2;
                        }
                        C997040bwZ.LJ = pageType;
                        InterfaceC997110bwg interfaceC997110bwg = C997040bwZ.LIZIZ;
                        if (interfaceC997110bwg != null) {
                            interfaceC997110bwg.onShow();
                        }
                    }
                }
            }
            c997060bwb.LIZJ = true;
        }
    }

    @Subscribe
    public final void onReceiveHighlightEvent(C997140bwj event) {
        Intrinsics.checkNotNullParameter(event, "event");
        p2();
    }

    @Override // X.AbstractC991990boQ, X.AbstractC988070bi6
    public final void o2(C988080bi7 group) {
        Intrinsics.checkNotNullParameter(group, "group");
        super.o2(group);
        group.LIZLLL(new C997820bxp(this));
        group.LIZLLL(new C997780bxl(this));
        group.LIZLLL(new AbstractC992160boh(this) { // from class: X.0bxn
            public LinearLayout n;
            public DuxTextView o;
            public SmartImageView p;
            public DuxTextView q;

            @Override // X.AbstractC992160boh, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
            }

            private final boolean LJJI() {
                C972830bJW<NearbyTabPopupMenuManager> c972830bJW = NearbyTabPopupMenuManager.LJIJI;
                NearbyTabPopupMenuManager nearbyTabPopupMenuManagerLIZ = C985030bdC.LIZ(this.c.getPageType());
                if (nearbyTabPopupMenuManagerLIZ != null && nearbyTabPopupMenuManagerLIZ.LJ()) {
                    return true;
                }
                return false;
            }

            public final NearbyVideoAttribute.GrouponExpressModule LJIJJ() {
                Aweme aweme;
                NearbyVideoAttribute nearbyVideoAttribute;
                NearbyC2CardData nearbyC2CardData = this.f;
                if (nearbyC2CardData != null && (aweme = nearbyC2CardData.getAweme()) != null && (nearbyVideoAttribute = aweme.nearbyVideoAttribute) != null) {
                    return nearbyVideoAttribute.grouponExpressModule;
                }
                return null;
            }

            public final NearbyVideoAttribute.NearbyTags LJJ() {
                List<NearbyVideoAttribute.NearbyTags> list;
                NearbyVideoAttribute.GrouponExpressModule grouponExpressModuleLJIJJ = LJIJJ();
                if (grouponExpressModuleLJIJJ != null && (list = grouponExpressModuleLJIJJ.c) != null) {
                    return (NearbyVideoAttribute.NearbyTags) CollectionsKt___CollectionsKt.firstOrNull((List) list);
                }
                return null;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this);
                Intrinsics.checkNotNullParameter(this, "videoContext");
            }

            @Override // X.AbstractC992160boh
            public final void LJIIJJI(View itemView) {
                ViewGroup.MarginLayoutParams marginLayoutParams;
                ViewGroup.LayoutParams layoutParams;
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                this.o = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.cxk);
                this.p = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.cv6);
                this.q = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.user_name);
                LinearLayout linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.cwq);
                this.n = linearLayout;
                C986050beq c986050beq = C982350bYs.LIZ;
                ViewGroup.LayoutParams layoutParams2 = null;
                if (c986050beq != null) {
                    if (linearLayout != null) {
                        layoutParams = linearLayout.getLayoutParams();
                    } else {
                        layoutParams = null;
                    }
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    int dpInt = UtilityKotlinExtentionsKt.getDpInt(c986050beq.LIZ());
                    ((ViewGroup.MarginLayoutParams) layoutParams).setMargins(dpInt, UtilityKotlinExtentionsKt.getDpInt(c986050beq.LIZ() - 2), dpInt, dpInt);
                }
                if (LJJI()) {
                    LinearLayout linearLayout2 = this.n;
                    if (linearLayout2 != null) {
                        layoutParams2 = linearLayout2.getLayoutParams();
                    }
                    if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                        marginLayoutParams.setMargins(UtilityKotlinExtentionsKt.getDpInt(8), UtilityKotlinExtentionsKt.getDpInt(8), UtilityKotlinExtentionsKt.getDpInt(8), UtilityKotlinExtentionsKt.getDpInt(10));
                    }
                }
                if (NearbyLargeFontModeCompat.LIZ()) {
                    DuxTextView duxTextView = this.o;
                    if (duxTextView != null) {
                        C1111104Gc.LIZJ(duxTextView, DuxUnitExtensionKt.LIZ(Float.valueOf(duxTextView.getTextSize())));
                    }
                    SmartImageView smartImageView = this.p;
                    if (smartImageView != null) {
                        C1111104Gc.LIZ(16, 16, smartImageView);
                    }
                    DuxTextView duxTextView2 = this.q;
                    if (duxTextView2 != null) {
                        C1111104Gc.LIZJ(duxTextView2, DuxUnitExtensionKt.LIZ(Float.valueOf(duxTextView2.getTextSize())));
                    }
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:117:0x01d2  */
            /* JADX WARN: Removed duplicated region for block: B:126:0x01e8  */
            /* JADX WARN: Removed duplicated region for block: B:127:0x01ea  */
            /* JADX WARN: Removed duplicated region for block: B:136:0x0202  */
            /* JADX WARN: Removed duplicated region for block: B:137:0x0204  */
            /* JADX WARN: Removed duplicated region for block: B:138:0x0209  */
            /* JADX WARN: Removed duplicated region for block: B:139:0x020c  */
            /* JADX WARN: Removed duplicated region for block: B:143:0x0239  */
            /* JADX WARN: Removed duplicated region for block: B:26:0x005a  */
            /* JADX WARN: Removed duplicated region for block: B:36:0x0081 A[PHI: r1
              0x0081: PHI (r1v20 java.lang.String) = (r1v17 java.lang.String), (r1v15 java.lang.String), (r1v13 java.lang.String) binds: [B:134:0x01fe, B:124:0x01e4, B:35:0x007f] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // X.AbstractC992160boh
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LJII(X.C988120biB r9) {
                /*
                    Method dump skipped, instructions count: 572
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C997800bxn.LJII(X.0biB):void");
            }
        });
        group.LIZLLL(new NearbyC2DiggPresenter(this) { // from class: X.0bxq
            public SmartImageView s;

            @Override // X.AbstractC992160boh, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
            }

            private final boolean LJJIII() {
                C972830bJW<NearbyTabPopupMenuManager> c972830bJW = NearbyTabPopupMenuManager.LJIJI;
                NearbyTabPopupMenuManager nearbyTabPopupMenuManagerLIZ = C985030bdC.LIZ(this.c.getPageType());
                if (nearbyTabPopupMenuManagerLIZ != null && nearbyTabPopupMenuManagerLIZ.LJ()) {
                    return true;
                }
                return false;
            }

            public final NearbyVideoAttribute.GrouponTagStruct LJJII() {
                Aweme aweme;
                NearbyVideoAttribute nearbyVideoAttribute;
                NearbyVideoAttribute.GrouponExpressModule grouponExpressModule;
                List<NearbyVideoAttribute.NearbyTags> list;
                NearbyVideoAttribute.NearbyTags nearbyTags;
                NearbyC2CardData nearbyC2CardData = this.f;
                if (nearbyC2CardData != null && (aweme = nearbyC2CardData.getAweme()) != null && (nearbyVideoAttribute = aweme.nearbyVideoAttribute) != null && (grouponExpressModule = nearbyVideoAttribute.grouponExpressModule) != null && (list = grouponExpressModule.c) != null && (nearbyTags = (NearbyVideoAttribute.NearbyTags) CollectionsKt___CollectionsKt.getOrNull(list, 1)) != null) {
                    return nearbyTags.e;
                }
                return null;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this);
                Intrinsics.checkNotNullParameter(this, "nearbyC2VideoContext");
            }

            @Override // com.ss.android.ugc.aweme.bizmodule.c2feed.feed.presenter.NearbyC2DiggPresenter
            public final String LJIJJ(boolean z) {
                NearbyVideoAttribute.GrouponTextStruct grouponTextStruct;
                String str;
                NearbyVideoAttribute.GrouponTextStruct grouponTextStruct2;
                String str2;
                NearbyVideoAttribute.GrouponTextStruct grouponTextStruct3 = null;
                if (z) {
                    NearbyVideoAttribute.GrouponTagStruct grouponTagStructLJJII = LJJII();
                    if (grouponTagStructLJJII != null) {
                        grouponTextStruct3 = grouponTagStructLJJII.d;
                    }
                    LJJIIJ(grouponTextStruct3);
                    NearbyVideoAttribute.GrouponTagStruct grouponTagStructLJJII2 = LJJII();
                    if (grouponTagStructLJJII2 != null && (grouponTextStruct2 = grouponTagStructLJJII2.d) != null && (str2 = grouponTextStruct2.a) != null) {
                        return str2;
                    }
                } else {
                    NearbyVideoAttribute.GrouponTagStruct grouponTagStructLJJII3 = LJJII();
                    if (grouponTagStructLJJII3 != null) {
                        grouponTextStruct3 = grouponTagStructLJJII3.b;
                    }
                    LJJIIJ(grouponTextStruct3);
                    NearbyVideoAttribute.GrouponTagStruct grouponTagStructLJJII4 = LJJII();
                    if (grouponTagStructLJJII4 != null && (grouponTextStruct = grouponTagStructLJJII4.b) != null && (str = grouponTextStruct.a) != null) {
                        return str;
                    }
                }
                return super.LJIJJ(z);
            }

            public final void LJJIIJ(NearbyVideoAttribute.GrouponTextStruct grouponTextStruct) {
                int i;
                DuxTextView duxTextView = this.n;
                if (duxTextView != null) {
                    if (LJJIII()) {
                        i = R.dimen.__res_0x7f07089d;
                    } else {
                        i = R.dimen.__res_0x7f070898;
                    }
                    C2TextStyleLoader.LIZ(duxTextView, grouponTextStruct, AbstractC992160boh.LJIIIIZZ(this, R.color.__res_0x7f0614a1, false, Integer.valueOf(i), 8), false, false);
                }
            }

            @Override // com.ss.android.ugc.aweme.bizmodule.c2feed.feed.presenter.NearbyC2DiggPresenter, X.AbstractC992160boh
            public final void LJIIJJI(View itemView) {
                int i;
                ViewGroup.MarginLayoutParams marginLayoutParams;
                SmartImageView smartImageView;
                ViewGroup.MarginLayoutParams marginLayoutParams2;
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                super.LJIIJJI(itemView);
                this.s = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.m_6_res_0x7f0a5956);
                ViewGroup.LayoutParams layoutParams = null;
                if (LJJIII()) {
                    SmartImageView smartImageView2 = this.s;
                    if (smartImageView2 != null) {
                        layoutParams = smartImageView2.getLayoutParams();
                    }
                    if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                        marginLayoutParams2.topMargin = 0;
                    }
                    i = 16;
                } else {
                    SmartImageView smartImageView3 = this.s;
                    if (smartImageView3 != null) {
                        layoutParams = smartImageView3.getLayoutParams();
                    }
                    if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                        marginLayoutParams.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (float) 1.5d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    }
                    i = 12;
                }
                if (NearbyLargeFontModeCompat.LIZ() && (smartImageView = this.s) != null) {
                    C1111104Gc.LIZ(i, i, smartImageView);
                }
            }

            @Override // com.ss.android.ugc.aweme.bizmodule.c2feed.feed.presenter.NearbyC2DiggPresenter
            public final void LJJIFFI(boolean z) {
                int i;
                UrlModel urlModel;
                this.p = z;
                DuxTextView duxTextView = this.n;
                if (duxTextView != null) {
                    duxTextView.setText(LJIJJ(z));
                }
                SmartImageView smartImageView = this.s;
                if (smartImageView != null) {
                    if (z) {
                        i = R.drawable.__res_0x7f084a1a;
                    } else if (LJJIII()) {
                        i = R.drawable.__res_0x7f084a1c;
                    } else {
                        i = R.drawable.__res_0x7f084a1d;
                    }
                    smartImageView.setImageResource(i);
                    if (z) {
                        NearbyVideoAttribute.GrouponTagStruct grouponTagStructLJJII = LJJII();
                        if (grouponTagStructLJJII != null) {
                            urlModel = grouponTagStructLJJII.c;
                        } else {
                            return;
                        }
                    } else {
                        NearbyVideoAttribute.GrouponTagStruct grouponTagStructLJJII2 = LJJII();
                        if (grouponTagStructLJJII2 == null) {
                            return;
                        } else {
                            urlModel = grouponTagStructLJJII2.a;
                        }
                    }
                    if (urlModel != null) {
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModel));
                        lightenImageRequestBuilderLoad.into(smartImageView);
                        lightenImageRequestBuilderLoad.display();
                    }
                }
            }
        });
        group.LIZLLL(new C997350bx4(this, this));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C997030bwY(AbsCard mDisplayListener, View itemView, final C985910bec vhContext, float f) {
        super(itemView, vhContext, mDisplayListener);
        Intrinsics.checkNotNullParameter(mDisplayListener, "mDisplayListener");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(vhContext, "vhContext");
        this.r = f;
        C997520bxL c997520bxL = new C997520bxL(this, vhContext);
        this.s = c997520bxL;
        C988080bi7 c988080bi7 = this.o;
        c988080bi7.LIZLLL(c997520bxL);
        c988080bi7.LIZLLL(new AbstractC992160boh(this, vhContext) { // from class: X.0bwL
            public final C985910bec n;
            public SmartImageView o;
            public int p;
            public final C985670beE q;

            @Override // X.AbstractC992160boh, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
            }

            @Override // X.AbstractC992160boh
            public final void LJIJ() {
                super.LJIJ();
            }

            @Override // X.AbstractC992160boh
            public final void LJIIJJI(View itemView2) {
                Intrinsics.checkNotNullParameter(itemView2, "itemView");
                this.o = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.r02);
            }

            @Override // X.AbstractC992160boh
            public final void LJII(C988120biB model) throws Resources.NotFoundException {
                Context contextRequireContext;
                Aweme aweme;
                int width;
                int height;
                int iLIZIZ;
                Aweme aweme2;
                Video video;
                Aweme aweme3;
                Video video2;
                int width2;
                Aweme aweme4;
                Video video3;
                int height2;
                Aweme aweme5;
                Video video4;
                Aweme aweme6;
                Video video5;
                UrlModel cover;
                Integer height3;
                Aweme aweme7;
                Video video6;
                UrlModel cover2;
                Integer width3;
                int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor;
                List<String> urlList;
                Boolean boolValueOf;
                Resources resources;
                int width4;
                int height4;
                Aweme aweme8;
                Video video7;
                Aweme aweme9;
                Video video8;
                Fragment fragment;
                Intrinsics.checkNotNullParameter(model, "model");
                C988120biB c988120biB = this.e;
                Boolean boolValueOf2 = null;
                if (c988120biB != null && (fragment = c988120biB.a) != null) {
                    contextRequireContext = fragment.requireContext();
                } else {
                    contextRequireContext = null;
                }
                this.p = (int) Math.ceil((UIUtils.getScreenWidth(contextRequireContext) - ExtKt.LJ(this.q.LJII)) / 2.0f);
                NearbyC2CardData nearbyC2CardData = this.f;
                if (nearbyC2CardData != null) {
                    aweme = nearbyC2CardData.getAweme();
                } else {
                    aweme = null;
                }
                C1006900cCT c1006900cCTLIZIZ = C996940bwP.LIZIZ(aweme);
                if (((Boolean) NearbyC2CoverCropExp.LIZ.getValue()).booleanValue()) {
                    int i = this.p;
                    NearbyC2CardData nearbyC2CardData2 = this.f;
                    if (nearbyC2CardData2 != null && (aweme9 = nearbyC2CardData2.getAweme()) != null && (video8 = aweme9.getVideo()) != null) {
                        width4 = video8.getWidth();
                    } else {
                        width4 = 0;
                    }
                    NearbyC2CardData nearbyC2CardData3 = this.f;
                    if (nearbyC2CardData3 != null && (aweme8 = nearbyC2CardData3.getAweme()) != null && (video7 = aweme8.getVideo()) != null) {
                        height4 = video7.getHeight();
                    } else {
                        height4 = 0;
                    }
                    iLIZIZ = C994190bry.LJ(i, width4, height4);
                } else {
                    C972830bJW<NearbyTabPopupMenuManager> c972830bJW = NearbyTabPopupMenuManager.LJIJI;
                    NearbyTabPopupMenuManager nearbyTabPopupMenuManagerLIZ = C985030bdC.LIZ(this.n.LIZ.getPageType());
                    if (nearbyTabPopupMenuManagerLIZ != null && nearbyTabPopupMenuManagerLIZ.LJ()) {
                        int i2 = this.p;
                        NearbyC2CardData nearbyC2CardData4 = this.f;
                        if (nearbyC2CardData4 != null && (aweme7 = nearbyC2CardData4.getAweme()) != null && (video6 = aweme7.getVideo()) != null && (cover2 = video6.getCover()) != null && (width3 = cover2.getWidth()) != null) {
                            width2 = width3.intValue();
                        } else {
                            NearbyC2CardData nearbyC2CardData5 = this.f;
                            if (nearbyC2CardData5 != null && (aweme4 = nearbyC2CardData5.getAweme()) != null && (video3 = aweme4.getVideo()) != null) {
                                width2 = video3.getWidth();
                            } else {
                                width2 = 0;
                            }
                        }
                        NearbyC2CardData nearbyC2CardData6 = this.f;
                        if (nearbyC2CardData6 != null && (aweme6 = nearbyC2CardData6.getAweme()) != null && (video5 = aweme6.getVideo()) != null && (cover = video5.getCover()) != null && (height3 = cover.getHeight()) != null) {
                            height2 = height3.intValue();
                        } else {
                            NearbyC2CardData nearbyC2CardData7 = this.f;
                            if (nearbyC2CardData7 != null && (aweme5 = nearbyC2CardData7.getAweme()) != null && (video4 = aweme5.getVideo()) != null) {
                                height2 = video4.getHeight();
                            } else {
                                height2 = 0;
                            }
                        }
                        iLIZIZ = C994190bry.LIZLLL(i2, width2, height2);
                    } else {
                        int i3 = this.p;
                        NearbyC2CardData nearbyC2CardData8 = this.f;
                        if (nearbyC2CardData8 != null && (aweme3 = nearbyC2CardData8.getAweme()) != null && (video2 = aweme3.getVideo()) != null) {
                            width = video2.getWidth();
                        } else {
                            width = 0;
                        }
                        NearbyC2CardData nearbyC2CardData9 = this.f;
                        if (nearbyC2CardData9 != null && (aweme2 = nearbyC2CardData9.getAweme()) != null && (video = aweme2.getVideo()) != null) {
                            height = video.getHeight();
                        } else {
                            height = 0;
                        }
                        iLIZIZ = C994190bry.LIZIZ(i3, width, height);
                    }
                }
                NearbyC2CardData nearbyC2CardData10 = this.f;
                if (nearbyC2CardData10 != null) {
                    nearbyC2CardData10.setProperWidth(Integer.valueOf(this.p));
                }
                NearbyC2CardData nearbyC2CardData11 = this.f;
                if (nearbyC2CardData11 != null) {
                    nearbyC2CardData11.setProperHeight(Integer.valueOf(iLIZIZ));
                }
                SmartImageView smartImageView = this.o;
                if (smartImageView != null) {
                    C1044620dBJ.LJJJLZIJ(this.p, iLIZIZ, smartImageView);
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(c1006900cCTLIZIZ.LIZ));
                    Context context = this.d;
                    if (context != null && (resources = context.getResources()) != null) {
                        iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.BGInputReverse);
                    } else {
                        iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = 0;
                    }
                    lightenImageRequestBuilderLoad.LJIIZILJ = new ColorDrawable(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
                    lightenImageRequestBuilderLoad.resize(this.p, iLIZIZ);
                    UrlModel urlModel = c1006900cCTLIZIZ.LIZ;
                    if (urlModel != null) {
                        urlList = urlModel.getUrlList();
                    } else {
                        urlList = null;
                    }
                    NearbyC2CardData nearbyC2CardData12 = this.f;
                    if (nearbyC2CardData12 != null) {
                        boolValueOf = Boolean.valueOf(nearbyC2CardData12.isCache());
                    } else {
                        boolValueOf = null;
                    }
                    NearbyC2CardData nearbyC2CardData13 = this.f;
                    if (nearbyC2CardData13 != null) {
                        boolValueOf2 = Boolean.valueOf(nearbyC2CardData13.isPreload());
                    }
                    LightenImageRequestBuilder lightenImageRequestBuilderLIZ = C1019340cWX.LIZ(lightenImageRequestBuilderLoad, urlList, boolValueOf, boolValueOf2);
                    lightenImageRequestBuilderLIZ.callerId("nearby_c2");
                    lightenImageRequestBuilderLIZ.into(this.o);
                    NearbyC2CardData nearbyC2CardData14 = this.f;
                    if (nearbyC2CardData14 != null && nearbyC2CardData14.isNearbyDisplayReport()) {
                        lightenImageRequestBuilderLIZ.display();
                    } else {
                        lightenImageRequestBuilderLIZ.display(new C997200bwp(this.n.LIZ.getPageType(), this.j, this.f));
                        NearbyC2CardData nearbyC2CardData15 = this.f;
                        if (nearbyC2CardData15 != null) {
                            nearbyC2CardData15.setNearbyDisplayReport(true);
                        }
                    }
                    C972830bJW<NearbyC2FmpManager> c972830bJW2 = NearbyC2FmpManager.LJJLIIIJJI;
                    NearbyC2FmpManager nearbyC2FmpManagerLIZIZ = C973550bKg.LIZIZ(this.n.LIZ.getPageType());
                    if (nearbyC2FmpManagerLIZIZ != null) {
                        nearbyC2FmpManagerLIZIZ.LJJIII();
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this);
                Intrinsics.checkNotNullParameter(this, "nearbyC2Context");
                Intrinsics.checkNotNullParameter(vhContext, "vhContext");
                this.n = vhContext;
                this.q = vhContext.LJ;
            }
        });
        c988080bi7.LIZLLL(new NearbyC2FeedbackPresent(this, this));
    }
}
