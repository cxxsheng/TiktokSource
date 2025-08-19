package X;

import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.base.service.ECServiceManager;
import com.bytedance.android.ec.common.api.ILiveCommerceService;
import com.bytedance.android.ec.core.legacy.StatusBarUtils;
import com.bytedance.android.ec.model.response.ECHotAtmosphere;
import com.bytedance.android.ecom.arch.slice.ISlice;
import com.bytedance.android.ecom.arch.slice.SlcContext;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv4.dto.meta.CommonMeta;
import com.bytedance.android.shopping.anchorv4.helper.SlcTemplateViewHelper;
import com.bytedance.android.shopping.anchorv4.params.AnchorV4Param;
import com.bytedance.android.shopping.anchorv4.params.V4NativeParams;
import com.bytedance.android.shopping.anchorv4.topbanner.TopBannerVO;
import com.bytedance.android.shopping.anchorv4.tracker.AnchorV4TrackerImpl;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.android.ui.ec.widget.photodraweeview.ExtensionsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.internal.LinkedTreeMap;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.ALambdaS87S0400000_7;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cmv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C328140Cmv extends AbstractC333690Cvs implements InterfaceC328160Cmx {
    public final AnchorV4VM c;
    public final Context d;
    public final FrameLayout e;
    public final SlcContext f;
    public final int g;
    public C331800Csp h;
    public SlcTemplateViewHelper i;
    public ISlice j;
    public boolean k;
    public C327960Cmd l;

    /* renamed from: m, reason: collision with root package name */
    public C327530Clw f1467m;
    public TopBannerVO n;
    public boolean o;
    public ECHotAtmosphere p;
    public C328150Cmw q;
    public boolean r;

    @Override // X.InterfaceC328160Cmx
    public final C327960Cmd LIZLLL() {
        return this.l;
    }

    @Override // X.InterfaceC328160Cmx
    public final C327530Clw LJIILL() {
        return this.f1467m;
    }

    @Override // X.InterfaceC328160Cmx
    public final void LIZ() {
        if (this.r) {
            return;
        }
        this.r = true;
        FrameLayout frameLayout = this.e;
        if (frameLayout != null) {
            ExtensionsKt.gone(frameLayout);
        }
    }

    @Override // X.AbstractC333690Cvs, X.InterfaceC333860Cw9
    public final void onDestroy() {
        ILiveCommerceService iLiveCommerceService;
        clearDisposable();
        C328150Cmw c328150Cmw = this.q;
        if (c328150Cmw != null && (iLiveCommerceService = (ILiveCommerceService) ECServiceManager.INSTANCE.getService(ILiveCommerceService.class)) != null) {
            iLiveCommerceService.unregisterLiveCommerceMessageListener(c328150Cmw.LIZ, c328150Cmw);
        }
    }

    @Override // X.AbstractC333690Cvs, X.InterfaceC333860Cw9
    public final void onCreate() {
        V4NativeParams nativeParams;
        AnchorV4Param anchorV4Param;
        V4NativeParams nativeParams2;
        String liveRoomId;
        AnchorV4Param anchorV4Param2 = this.c.e;
        if (anchorV4Param2 != null && (nativeParams = anchorV4Param2.getNativeParams()) != null && nativeParams.getFromLive() && (anchorV4Param = this.c.e) != null && (nativeParams2 = anchorV4Param.getNativeParams()) != null && (liveRoomId = nativeParams2.getLiveRoomId()) != null) {
            C328150Cmw c328150Cmw = new C328150Cmw(liveRoomId, this);
            this.q = c328150Cmw;
            ILiveCommerceService iLiveCommerceService = (ILiveCommerceService) ECServiceManager.INSTANCE.getService(ILiveCommerceService.class);
            if (iLiveCommerceService != null) {
                iLiveCommerceService.registerLiveCommerceMessageListener(liveRoomId, c328150Cmw);
            }
        }
    }

    @Override // X.InterfaceC328160Cmx
    public final void LIZJ(C331800Csp sharedUIVariables) {
        Intrinsics.checkNotNullParameter(sharedUIVariables, "sharedUIVariables");
        this.h = sharedUIVariables;
    }

    @Override // X.InterfaceC328160Cmx
    public final void LJ(float f) {
        if (this.r) {
            return;
        }
        if (f < 0.0f) {
            FrameLayout frameLayout = this.e;
            if (frameLayout != null) {
                ExtensionsKt.gone(frameLayout);
                return;
            }
            return;
        }
        FrameLayout frameLayout2 = this.e;
        if (frameLayout2 == null) {
            return;
        }
        ExtensionsKt.visible(frameLayout2);
    }

    public static void LJJJZ(View view, int i) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            if (layoutParams instanceof CoordinatorLayout.LayoutParams) {
                ((CoordinatorLayout.LayoutParams) layoutParams).gravity = i;
            } else if (layoutParams instanceof FrameLayout.LayoutParams) {
                ((FrameLayout.LayoutParams) layoutParams).gravity = i;
            }
        } else {
            layoutParams = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x00dc A[PHI: r1
      0x00dc: PHI (r1v5 com.bytedance.android.ec.model.response.ECHotAtmosphere) = 
      (r1v4 com.bytedance.android.ec.model.response.ECHotAtmosphere)
      (r1v16 com.bytedance.android.ec.model.response.ECHotAtmosphere)
     binds: [B:21:0x0067, B:53:0x00da] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.InterfaceC328160Cmx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIZ(X.C327960Cmd r10, com.bytedance.android.shopping.anchorv4.topbanner.TopBannerVO r11) {
        /*
            Method dump skipped, instructions count: 354
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C328140Cmv.LJJIZ(X.0Cmd, com.bytedance.android.shopping.anchorv4.topbanner.TopBannerVO):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v3, types: [X.0Cmt, android.view.View] */
    @Override // X.InterfaceC328160Cmx
    public final void LJJJJ(C327960Cmd c327960Cmd, boolean z) {
        Boolean boolValueOf;
        Boolean boolValueOf2;
        String productId;
        String string;
        String sourcePage;
        String searchPageSchema;
        Map<String, Object> searchPageParams;
        Object parent;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int i;
        View view;
        String productId2;
        String productId3;
        Object obj;
        if (c327960Cmd != null && this.c.hm1() && !z) {
            FrameLayout frameLayout = this.e;
            if (frameLayout != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
            }
            LinkedTreeMap<String, Object> linkedTreeMapIm1 = this.c.im1();
            CommonMeta commonMetaBl1 = this.c.bl1();
            if (commonMetaBl1 != null) {
                boolValueOf = Boolean.valueOf(commonMetaBl1.isLuban());
            } else {
                boolValueOf = null;
            }
            CommonMeta commonMetaBl12 = this.c.bl1();
            if (commonMetaBl12 != null) {
                boolValueOf2 = Boolean.valueOf(commonMetaBl12.getThirdParty());
            } else {
                boolValueOf2 = null;
            }
            CommonMeta commonMetaBl13 = this.c.bl1();
            if (commonMetaBl13 != null) {
                productId = commonMetaBl13.getProductId();
            } else {
                productId = null;
            }
            Boolean boolValueOf3 = Boolean.valueOf(this.c.pl1().LJFF);
            StringBuilder sb = StringBuilderCache.get();
            if (linkedTreeMapIm1 == null || (obj = linkedTreeMapIm1.get("page_name")) == null || (string = obj.toString()) == null) {
                string = "";
            }
            sb.append(string);
            sb.append('_');
            CommonMeta commonMetaBl14 = this.c.bl1();
            if (commonMetaBl14 != null) {
                sourcePage = commonMetaBl14.getSourcePage();
            } else {
                sourcePage = null;
            }
            sb.append(sourcePage);
            String strRelease = StringBuilderCache.release(sb);
            CommonMeta commonMetaBl15 = this.c.bl1();
            if (commonMetaBl15 != null) {
                searchPageSchema = commonMetaBl15.getSearchPageSchema();
            } else {
                searchPageSchema = null;
            }
            CommonMeta commonMetaBl16 = this.c.bl1();
            if (commonMetaBl16 != null) {
                searchPageParams = commonMetaBl16.getSearchPageParams();
            } else {
                searchPageParams = null;
            }
            C327540Clx c327540Clx = new C327540Clx(boolValueOf, boolValueOf2, productId, boolValueOf3, "search_order_center_search_product_detail_half_screen", "half_screen_recom_search", strRelease, searchPageSchema, searchPageParams, 32);
            C326810Ckm c326810Ckm = C326810Ckm.LIZ;
            AnchorV4VM anchorV4VM = this.c;
            c326810Ckm.getClass();
            AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
            if (anchorV4TrackerImplLIZIZ != null) {
                anchorV4TrackerImplLIZIZ.LIZ("product_detail_trending_show", false, "", true, null);
            }
            AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ2 = C326810Ckm.LIZIZ(this.c);
            if (anchorV4TrackerImplLIZIZ2 != null) {
                Pair[] pairArr = new Pair[8];
                pairArr[0] = TuplesKt.to("words_source", "search_product_detail_half_screen");
                pairArr[1] = TuplesKt.to("words_content", c327960Cmd.LIZ);
                pairArr[2] = TuplesKt.to("impr_id", c327960Cmd.LIZJ);
                pairArr[3] = TuplesKt.to("enter_from", "search_order_center_search_product_detail_half_screen");
                pairArr[4] = TuplesKt.to("enter_from_second", c327540Clx.LJII);
                pairArr[5] = TuplesKt.to("group_id", c327960Cmd.LIZIZ);
                CommonMeta commonMetaBl17 = this.c.bl1();
                if (commonMetaBl17 != null) {
                    productId2 = commonMetaBl17.getProductId();
                } else {
                    productId2 = null;
                }
                pairArr[6] = TuplesKt.to("from_gid", productId2);
                CommonMeta commonMetaBl18 = this.c.bl1();
                if (commonMetaBl18 != null) {
                    productId3 = commonMetaBl18.getProductId();
                } else {
                    productId3 = null;
                }
                pairArr[7] = TuplesKt.to("enter_group_id", productId3);
                anchorV4TrackerImplLIZIZ2.LIZLLL = MapsKt__MapsKt.mapOf(pairArr);
                anchorV4TrackerImplLIZIZ2.LIZ("trending_words_show", false, "", false, null);
            }
            final Context context = this.d;
            Intrinsics.checkNotNullParameter(context, "context");
            ?? r3 = new RelativeLayout(context) { // from class: X.0Cmt
                public static final /* synthetic */ int c = 0;
                public final Lazy a;
                public final Lazy b;

                private final LinearLayout getSearchArea() {
                    return (LinearLayout) this.b.getValue();
                }

                private final TextView getSearchWordTv() {
                    return (TextView) this.a.getValue();
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(context, null, 0);
                    Intrinsics.checkNotNullParameter(context, "context");
                    C2162908Sq.LIZ(context, R.layout.__res_0x7f0d0d56, this, true);
                    this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 210));
                    this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 209));
                }

                @Override // android.view.View
                public final boolean onTouchEvent(MotionEvent motionEvent) {
                    Boolean boolValueOf4 = Boolean.valueOf(super.onTouchEvent(motionEvent));
                    if (boolValueOf4 != null) {
                        boolean zBooleanValue = boolValueOf4.booleanValue();
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                v2.LIZJ(zBooleanValue, motionEvent, this);
                                return zBooleanValue;
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.v.AnchorV4SearchEntryView", "com_bytedance_android_shopping_anchorv3_view_AnchorV4SearchEntryView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        return zBooleanValue;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }

                public final void LIZ(C327960Cmd searchInfo, Function1<? super View, Unit> onClick) {
                    Intrinsics.checkNotNullParameter(searchInfo, "searchInfo");
                    Intrinsics.checkNotNullParameter(onClick, "onClick");
                    getSearchWordTv().setText(searchInfo.LIZ);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getSearchArea(), new ACListenerS16S0200000_2(onClick, this, 154));
                }
            };
            r3.LIZ(c327960Cmd, new ALambdaS87S0400000_7((C328120Cmt) r3, c327960Cmd, c327540Clx, this, 4));
            FrameLayout frameLayout2 = this.e;
            if (frameLayout2 != 0) {
                frameLayout2.addView((View) r3, -1, -1);
            }
            int[] iArr = new int[2];
            FrameLayout frameLayout3 = this.e;
            if (frameLayout3 != null) {
                parent = frameLayout3.getParent();
            } else {
                parent = null;
            }
            if ((parent instanceof View) && (view = (View) parent) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(view, iArr);
            }
            int i2 = iArr[1] - this.g;
            FrameLayout frameLayout4 = this.e;
            if (frameLayout4 != null) {
                LJJJZ(frameLayout4, 48);
            }
            FrameLayout frameLayout5 = this.e;
            if (frameLayout5 != null) {
                ViewGroup.LayoutParams layoutParams = frameLayout5.getLayoutParams();
                if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                    C331800Csp c331800Csp = this.h;
                    if (c331800Csp != null) {
                        i = c331800Csp.LIZJ;
                    } else {
                        i = 0;
                    }
                    marginLayoutParams.topMargin = (i - C357840Dtj.LIZIZ(40)) - i2;
                    marginLayoutParams.bottomMargin = 0;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout5, marginLayoutParams);
                }
            }
            FrameLayout frameLayout6 = this.e;
            if (frameLayout6 != null) {
                frameLayout6.requestLayout();
            }
        }
    }

    public C328140Cmv(AnchorV4VM viewModel, Context context, FrameLayout frameLayout, SlcContext slcContext) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = viewModel;
        this.d = context;
        this.e = frameLayout;
        this.f = slcContext;
        this.g = StatusBarUtils.getStatusBarHeight(context);
        viewModel.V1 = this;
    }
}
