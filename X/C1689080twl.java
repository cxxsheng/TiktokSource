package X;

import Y.ACListenerS4S0300000_2;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.payment.PaymentService;
import com.ss.android.ugc.aweme.payment.api.IPaymentService;
import com.ss.android.ugc.aweme.payment.utils.PaymentStatusMonitorHelper;
import com.ss.ugc.aweme.EntertainmentButtonInfo;
import com.ss.ugc.aweme.EntertainmentUIConfig;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0twl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1689080twl extends LandscapeFragmentBasePresenter implements C1CZ5 {
    public volatile boolean A;
    public LandscapeFeedItem u;
    public DuxTextView v;
    public DuxTextView w;
    public LinearLayout x;
    public InterfaceC1685090tqK y;
    public InterfaceC1684530tpQ z;

    @Override // X.C1CZ5
    public final void LJI(Long l) {
    }

    @Override // X.C1CZ5
    public final void LJIJI() {
    }

    @Override // X.C1CZ5
    public final void LJLJJI(C1670160tSF params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter, com.ss.android.ugc.aweme.kiwi.viewpager.QLifecycleFragmentPresenter
    public final void LLJL() {
        super.LLJL();
        this.A = false;
        LLLILZJ();
        InterfaceC1685090tqK interfaceC1685090tqK = this.y;
        if (interfaceC1685090tqK != null) {
            interfaceC1685090tqK.onHide();
        }
    }

    public final String LLLIILIL() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LLJZ().p1);
        sb.append("_land");
        return StringBuilderCache.release(sb);
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter, com.ss.android.ugc.aweme.kiwi.viewpager.QLifecycleFragmentPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        super.onUnBind();
        InterfaceC1685090tqK interfaceC1685090tqK = this.y;
        if (interfaceC1685090tqK != null) {
            interfaceC1685090tqK.LJJII(this);
        }
        InterfaceC1685090tqK interfaceC1685090tqK2 = this.y;
        if (interfaceC1685090tqK2 != null) {
            interfaceC1685090tqK2.release();
        }
    }

    public final void LLLILZJ() {
        if (Intrinsics.areEqual(LLJZIJLIL().x2.getValue(), Boolean.TRUE)) {
            getQuery().gone();
            LLJZIJLIL().x2.setValue(Boolean.FALSE);
        }
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter, com.ss.android.ugc.aweme.kiwi.viewpager.QLifecycleFragmentPresenter
    public final void LLJJL() {
        String aid;
        String aid2;
        Aweme aweme;
        Aweme aweme2;
        Aweme aweme3;
        super.LLJJL();
        C1693260u3V c1693260u3V = C1693260u3V.LIZIZ;
        LandscapeFeedItem landscapeFeedItem = this.u;
        if (landscapeFeedItem == null || (aweme3 = landscapeFeedItem.getAweme()) == null || (aid = aweme3.getAid()) == null) {
            aid = "";
        }
        c1693260u3V.LJIIIIZZ(aid);
        LandscapeFeedItem landscapeFeedItem2 = this.u;
        String string = null;
        if (landscapeFeedItem2 != null && (aweme2 = landscapeFeedItem2.getAweme()) != null) {
            aid2 = aweme2.getAid();
        } else {
            aid2 = null;
        }
        FragmentActivity activity = getFragment().getActivity();
        if (activity != null) {
            string = Integer.valueOf(activity.hashCode()).toString();
        }
        c1693260u3V.LJIIZILJ(aid2, string);
        InterfaceC1685090tqK interfaceC1685090tqK = this.y;
        if (interfaceC1685090tqK != null) {
            interfaceC1685090tqK.onShow();
        }
        LandscapeFeedItem landscapeFeedItem3 = this.u;
        if (landscapeFeedItem3 != null && (aweme = landscapeFeedItem3.getAweme()) != null && C1693080u3D.LJ(aweme)) {
            return;
        }
        LLLIZZ();
    }

    public final void LLLIZZ() {
        Integer numValueOf;
        Aweme aweme;
        EntertainmentUIConfig entertainmentUIConfig;
        List<EntertainmentButtonInfo> list;
        EntertainmentButtonInfo entertainmentButtonInfo;
        Aweme aweme2;
        EntertainmentUIConfig entertainmentUIConfig2;
        List<EntertainmentButtonInfo> list2;
        EntertainmentButtonInfo entertainmentButtonInfo2;
        Aweme aweme3;
        EntertainmentUIConfig entertainmentUIConfig3;
        List<EntertainmentButtonInfo> list3;
        EntertainmentButtonInfo entertainmentButtonInfo3;
        Aweme aweme4;
        EntertainmentUIConfig entertainmentUIConfig4;
        List<EntertainmentButtonInfo> list4;
        Boolean value = LLJZIJLIL().x2.getValue();
        Boolean bool = Boolean.TRUE;
        if (!Intrinsics.areEqual(value, bool)) {
            getQuery().visible();
            LLJZIJLIL().x2.setValue(bool);
            if (!this.A) {
                LandscapeFeedItem landscapeFeedItem = this.u;
                if (landscapeFeedItem != null && (aweme4 = landscapeFeedItem.getAweme()) != null && (entertainmentUIConfig4 = aweme4.entertainmentUiConfig) != null && (list4 = entertainmentUIConfig4.landscapeBlockButtons) != null) {
                    numValueOf = Integer.valueOf(list4.size());
                } else {
                    numValueOf = null;
                }
                if (numValueOf != null) {
                    if (numValueOf.intValue() == 1) {
                        LandscapeFeedItem landscapeFeedItem2 = this.u;
                        if (landscapeFeedItem2 != null && (aweme3 = landscapeFeedItem2.getAweme()) != null && (entertainmentUIConfig3 = aweme3.entertainmentUiConfig) != null && (list3 = entertainmentUIConfig3.landscapeBlockButtons) != null && (entertainmentButtonInfo3 = (EntertainmentButtonInfo) CollectionsKt___CollectionsKt.first((List) list3)) != null) {
                            LLLIL(entertainmentButtonInfo3, true);
                        }
                    } else if (numValueOf.intValue() == 2) {
                        LandscapeFeedItem landscapeFeedItem3 = this.u;
                        if (landscapeFeedItem3 != null && (aweme2 = landscapeFeedItem3.getAweme()) != null && (entertainmentUIConfig2 = aweme2.entertainmentUiConfig) != null && (list2 = entertainmentUIConfig2.landscapeBlockButtons) != null && (entertainmentButtonInfo2 = (EntertainmentButtonInfo) CollectionsKt___CollectionsKt.first((List) list2)) != null) {
                            LLLIL(entertainmentButtonInfo2, false);
                        }
                        LandscapeFeedItem landscapeFeedItem4 = this.u;
                        if (landscapeFeedItem4 != null && (aweme = landscapeFeedItem4.getAweme()) != null && (entertainmentUIConfig = aweme.entertainmentUiConfig) != null && (list = entertainmentUIConfig.landscapeBlockButtons) != null && (entertainmentButtonInfo = list.get(1)) != null) {
                            LLLIL(entertainmentButtonInfo, true);
                        }
                    }
                }
                this.A = true;
            }
        }
    }

    @Override // X.C1CZ5
    public final void LJII(C960790b06 params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // X.C1CZ5
    public final void LJIILJJIL(C1695330u6q paymentData) {
        Intrinsics.checkNotNullParameter(paymentData, "paymentData");
    }

    @Override // X.C1CZ5
    public final void LJJ(C1694230u54 params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // X.C1CZ5
    public final void LJJI(C1694220u53 params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // X.C1CZ5
    public final void LJJJLZIJ(C964790b6Y params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1689080twl(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    @Override // X.C1CZ5
    public final void LJFF(C1694220u53 params) {
        Intrinsics.checkNotNullParameter(params, "params");
        LLLILZJ();
    }

    @Override // X.C1CZ5
    public final void LJIIJ(C960800b07 params) {
        Intrinsics.checkNotNullParameter(params, "params");
        LLLILZJ();
    }

    @Override // X.C1CZ5
    public final void LJIILIIL(C1684710tpi params) {
        Intrinsics.checkNotNullParameter(params, "params");
        LLLIZZ();
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
    public final void LLLFZ(View view, QModel qModel) {
        LandscapeFeedItem landscapeFeedItem;
        String string;
        InterfaceC1685090tqK interfaceC1685090tqKLJI;
        Aweme aweme;
        InterfaceC1685090tqK interfaceC1685090tqKLJIILIIL;
        String aid;
        Aweme aweme2;
        Aweme aweme3;
        EntertainmentUIConfig entertainmentUIConfig;
        List<EntertainmentButtonInfo> list;
        LandscapeFeedItem landscapeFeedItem2;
        Aweme aweme4;
        EntertainmentUIConfig entertainmentUIConfig2;
        List<EntertainmentButtonInfo> list2;
        EntertainmentButtonInfo entertainmentButtonInfo;
        Aweme aweme5;
        EntertainmentUIConfig entertainmentUIConfig3;
        List<EntertainmentButtonInfo> list3;
        EntertainmentButtonInfo entertainmentButtonInfo2;
        LandscapeFeedItem landscapeFeedItem3;
        Aweme aweme6;
        EntertainmentUIConfig entertainmentUIConfig4;
        List<EntertainmentButtonInfo> list4;
        EntertainmentButtonInfo entertainmentButtonInfo3;
        Aweme aweme7;
        EntertainmentUIConfig entertainmentUIConfig5;
        Intrinsics.checkNotNullParameter(view, "view");
        getQuery().gone();
        PaymentStatusMonitorHelper paymentStatusMonitorHelperLJIIL = null;
        Activity activity = null;
        if ((qModel instanceof LandscapeFeedItem) && (landscapeFeedItem = (LandscapeFeedItem) qModel) != null) {
            this.u = landscapeFeedItem;
            TextView textView = (TextView) getQuery().find(R.id.s6r).view();
            LandscapeFeedItem landscapeFeedItem4 = this.u;
            if (landscapeFeedItem4 == null || (aweme7 = landscapeFeedItem4.getAweme()) == null || (entertainmentUIConfig5 = aweme7.entertainmentUiConfig) == null || (string = entertainmentUIConfig5.maskText) == null) {
                string = getQContext().context().getString(R.string.__res_0x7f115571);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            }
            textView.setText(string);
            this.x = (LinearLayout) getQuery().find(R.id.s6n).view();
            this.v = (DuxTextView) getQuery().find(R.id.s6m).view();
            this.w = (DuxTextView) getQuery().find(R.id.s6q).view();
            LandscapeFeedItem landscapeFeedItem5 = this.u;
            if (landscapeFeedItem5 != null && (aweme3 = landscapeFeedItem5.getAweme()) != null && (entertainmentUIConfig = aweme3.entertainmentUiConfig) != null && (list = entertainmentUIConfig.landscapeBlockButtons) != null) {
                int size = list.size();
                if (size != 1) {
                    if (size != 2) {
                        LinearLayout linearLayout = this.x;
                        if (linearLayout != null) {
                            ViewExtensionsKt.makeGone(linearLayout);
                        }
                    } else {
                        LinearLayout linearLayout2 = this.x;
                        if (linearLayout2 != null) {
                            linearLayout2.setShowDividers(2);
                            ViewGroup.LayoutParams layoutParams = linearLayout2.getLayoutParams();
                            layoutParams.width = DuxUnitExtensionKt.dp2px(285);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout2, layoutParams);
                        }
                        DuxTextView duxTextView = this.v;
                        if (duxTextView != null && (landscapeFeedItem3 = this.u) != null && (aweme6 = landscapeFeedItem3.getAweme()) != null && (entertainmentUIConfig4 = aweme6.entertainmentUiConfig) != null && (list4 = entertainmentUIConfig4.landscapeBlockButtons) != null && (entertainmentButtonInfo3 = list4.get(1)) != null) {
                            duxTextView.setText(entertainmentButtonInfo3.text);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS4S0300000_2(duxTextView, this, entertainmentButtonInfo3, 112));
                        }
                        DuxTextView duxTextView2 = this.w;
                        if (duxTextView2 != null) {
                            ViewGroup.LayoutParams layoutParams2 = duxTextView2.getLayoutParams();
                            Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                            ((LinearLayout.LayoutParams) layoutParams2).weight = 1.0f;
                            LandscapeFeedItem landscapeFeedItem6 = this.u;
                            if (landscapeFeedItem6 != null && (aweme5 = landscapeFeedItem6.getAweme()) != null && (entertainmentUIConfig3 = aweme5.entertainmentUiConfig) != null && (list3 = entertainmentUIConfig3.landscapeBlockButtons) != null && (entertainmentButtonInfo2 = (EntertainmentButtonInfo) CollectionsKt___CollectionsKt.first((List) list3)) != null) {
                                duxTextView2.setText(entertainmentButtonInfo2.text);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView2, new ACListenerS4S0300000_2(duxTextView2, this, entertainmentButtonInfo2, 113));
                            }
                        }
                    }
                } else {
                    DuxTextView duxTextView3 = this.v;
                    if (duxTextView3 != null && (landscapeFeedItem2 = this.u) != null && (aweme4 = landscapeFeedItem2.getAweme()) != null && (entertainmentUIConfig2 = aweme4.entertainmentUiConfig) != null && (list2 = entertainmentUIConfig2.landscapeBlockButtons) != null && (entertainmentButtonInfo = (EntertainmentButtonInfo) CollectionsKt___CollectionsKt.first((List) list2)) != null) {
                        duxTextView3.setText(entertainmentButtonInfo.text);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView3, new ACListenerS4S0300000_2(duxTextView3, this, entertainmentButtonInfo, 111));
                    }
                }
            }
            IPaymentService iPaymentServiceLJIILJJIL = PaymentService.LJIILJJIL();
            if (iPaymentServiceLJIILJJIL != null) {
                LandscapeFeedItem landscapeFeedItem7 = this.u;
                if (landscapeFeedItem7 != null && (aweme2 = landscapeFeedItem7.getAweme()) != null) {
                    aid = aweme2.getAid();
                } else {
                    aid = null;
                }
                interfaceC1685090tqKLJI = iPaymentServiceLJIILJJIL.LJI(aid, LLLIILIL());
            } else {
                interfaceC1685090tqKLJI = null;
            }
            this.y = interfaceC1685090tqKLJI;
            LandscapeFeedItem landscapeFeedItem8 = this.u;
            if (landscapeFeedItem8 != null && (aweme = landscapeFeedItem8.getAweme()) != null) {
                C1695330u6q c1695330u6qLIZLLL = C1693430u3m.LIZIZ.LIZLLL(aweme);
                Map<String, String> mapLIZ = C778570UZg.LIZIZ.LIZ(aweme, LLJZ().g1, LLJZ().k4, LLJZ().P3, LLJZ().G2, true);
                if (this.y == null) {
                    if (c1695330u6qLIZLLL != null) {
                        IPaymentService iPaymentServiceLJIILJJIL2 = PaymentService.LJIILJJIL();
                        if (iPaymentServiceLJIILJJIL2 != null) {
                            C1693280u3X c1693280u3X = new C1693280u3X(c1695330u6qLIZLLL, LLLIILIL());
                            c1693280u3X.LIZJ = getQContext().context();
                            c1693280u3X.LJ = mapLIZ;
                            interfaceC1685090tqKLJIILIIL = iPaymentServiceLJIILJJIL2.LJIILIIL(c1693280u3X.LIZ());
                        } else {
                            interfaceC1685090tqKLJIILIIL = null;
                        }
                        this.y = interfaceC1685090tqKLJIILIIL;
                    }
                    InterfaceC1685090tqK interfaceC1685090tqK = this.y;
                    if (interfaceC1685090tqK != null) {
                        interfaceC1685090tqK.LJIIJJI();
                    }
                }
                IPaymentService iPaymentServiceLJIILJJIL3 = PaymentService.LJIILJJIL();
                if (iPaymentServiceLJIILJJIL3 != null) {
                    String strLLLIILIL = LLLIILIL();
                    Context context = getQContext().context();
                    if (context instanceof Activity) {
                        activity = (Activity) context;
                    }
                    paymentStatusMonitorHelperLJIIL = iPaymentServiceLJIILJJIL3.LJIIL(activity, c1695330u6qLIZLLL, strLLLIILIL, mapLIZ);
                }
                this.z = paymentStatusMonitorHelperLJIIL;
            }
            if (this.b) {
                InterfaceC1685090tqK interfaceC1685090tqK2 = this.y;
                if (interfaceC1685090tqK2 != null) {
                    interfaceC1685090tqK2.onShow();
                }
                InterfaceC1684530tpQ interfaceC1684530tpQ = this.z;
                if (interfaceC1684530tpQ != null) {
                    interfaceC1684530tpQ.LIZ();
                }
            }
            InterfaceC1685090tqK interfaceC1685090tqK3 = this.y;
            if (interfaceC1685090tqK3 != null) {
                interfaceC1685090tqK3.LIZLLL(this);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:157:0x0234  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLLIL(com.ss.ugc.aweme.EntertainmentButtonInfo r18, boolean r19) {
        /*
            Method dump skipped, instructions count: 616
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1689080twl.LLLIL(com.ss.ugc.aweme.EntertainmentButtonInfo, boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:200:0x030c  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0413  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0427  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x0438  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x043e  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x0491  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x0496  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x0498  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x049b  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x04c4  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x0576  */
    /* JADX WARN: Removed duplicated region for block: B:351:0x05a0  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x05b3  */
    /* JADX WARN: Removed duplicated region for block: B:355:0x05b8  */
    /* JADX WARN: Removed duplicated region for block: B:366:0x05df  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLLILZ(com.ss.ugc.aweme.EntertainmentButtonInfo r23, boolean r24) {
        /*
            Method dump skipped, instructions count: 1506
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1689080twl.LLLILZ(com.ss.ugc.aweme.EntertainmentButtonInfo, boolean):void");
    }
}
