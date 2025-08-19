package com.bytedance.android.live.recharge;

import X.C1139804Rd;
import X.C1486680ogJ;
import X.C1486800ogV;
import X.C15979067i;
import X.C1621630sBy;
import X.C1638160scd;
import X.C1641000shD;
import X.C1641770siS;
import X.C1645230so2;
import X.C17G4;
import X.C17QG;
import X.C21046517Ho;
import X.C21066017Pb;
import X.C21066117Pc;
import X.C21105217bj;
import X.C21146617iP;
import X.C21155217jn;
import X.C21155417jp;
import X.C21155817jt;
import X.C21156417jz;
import X.C21157217k7;
import X.C21158317kI;
import X.C21160617kf;
import X.C21163117l4;
import X.C21163917lC;
import X.C21164417lH;
import X.C21165317lQ;
import X.C21166017lX;
import X.C21179117ne;
import X.C21181417o1;
import X.C21183117oI;
import X.C21185317oe;
import X.C21198317qk;
import X.C633220Olp;
import X.C791620Uuj;
import X.C791650Uum;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1487320ohL;
import X.InterfaceC15980067j;
import X.InterfaceC1640640sgd;
import X.InterfaceC21156717k2;
import X.InterfaceC21191117pa;
import X.InterfaceC791640Uul;
import X.InterfaceC824070WEg;
import Y.ACListenerS80S0100000_43;
import Y.AObjectS32S0210000_43;
import Y.AObjectS46S0000000_43;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.ToggleButton;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.screen.FoldScreenUtils;
import com.bytedance.android.live.recharge.CustomRechargeDialogFragment;
import com.bytedance.android.live.recharge.model.ExchangeInfo;
import com.bytedance.android.live.recharge.order.Order;
import com.bytedance.android.live.recharge.platform.core.keyboard.LiveRechargeKeyBoardView;
import com.bytedance.android.live.recharge.platform.core.scope.RechargePanelScope;
import com.bytedance.android.live.recharge.trace.RechargeTraceStep;
import com.bytedance.android.live.recharge.utils.RechargeMonitorService;
import com.bytedance.android.live.recharge.view.BalanceExchangeView;
import com.bytedance.android.live.uikit.recyclerview.LoadingStatusView;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.utils.LiveCoinConfigUtils;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Lists;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.videoshop.context.VideoContext;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes39.dex */
public final class CustomRechargeDialogFragment extends LiveDialogFragment implements InterfaceC791640Uul {
    public static final C21163117l4 Companion = new Object() { // from class: X.17l4
    };
    public String mChargeReason;
    public String mChargeScene;
    public View mCloseView;
    public Context mContext;
    public long mCurrentMoney;
    public EditText mCustomInputText;
    public TextView mCustomInputTipText;
    public C791620Uuj mCustomRecommendPriceAdapter;
    public C21183117oI mCustomViewModel;
    public TextView mDiamondTitle;
    public DialogInterface.OnDismissListener mDismissListener;
    public int mExchangePrice;
    public BalanceExchangeView mExchangeView;
    public boolean mIsVs;
    public LiveRechargeKeyBoardView mKeyBoard;
    public LoadingStatusView mLoadingStatusView;
    public long mMaxCustomPrice;
    public long mMinCustomPrice;
    public ImageView mOtherPayImage;
    public TextView mOtherWayToPay;
    public TextView mProtocolView;
    public C21157217k7 mRechargeDialogContext;
    public C21164417lH mRechargeInputAdapter;
    public TextView mRechargeUnitDesc;
    public String mRequestPage;
    public IRoom mRoom;
    public View mRootView;
    public LinearLayoutCompat mSecurityContainer;
    public TextView mSecurityProtocol;
    public ToggleButton mSecurityToggleBtn;
    public boolean mShowFastPay;
    public String mShowType;
    public RecyclerView mSuggestionRecyclerView;
    public C21155217jn mRechargeEntranceParams = C21155217jn.LJIILL;
    public final String mDefaultRechargeDesc = C633220Olp.LIZ();

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/live/recharge/CustomRechargeDialogFragment";
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "CustomRechargeDialogFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.mDismissListener = null;
    }

    private final void dismissSilent() {
        this.mDismissListener = null;
        setOnDismissListener(null);
        dismissAllowingStateLoss();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final int getCurrentIsFirstRecharge() {
        C21156417jz c21156417jz;
        PropertyOwner propertyOwner;
        C21157217k7 c21157217k7 = this.mRechargeDialogContext;
        if (c21157217k7 != null && (c21156417jz = c21157217k7.f) != null && (propertyOwner = c21156417jz.LJJI) != null && ((Boolean) propertyOwner.c).booleanValue()) {
            return 1;
        }
        return 0;
    }

    private final void initEntranceParams() {
        C21155217jn c21155217jn = this.mRechargeEntranceParams;
        this.mRequestPage = c21155217jn.LIZJ;
        this.mChargeReason = c21155217jn.LIZIZ;
        this.mChargeScene = c21155217jn.LJII;
        this.mShowType = c21155217jn.LJIIIIZZ;
    }

    private final boolean isVsDataContextExist() {
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1640640sgd interfaceC1640640sgd = (InterfaceC1640640sgd) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1640640sgd.class);
        if (interfaceC1640640sgd != null && interfaceC1640640sgd.wh()) {
            return true;
        }
        return false;
    }

    private final void reduceRecommendViewWidth() {
        ViewGroup.LayoutParams layoutParams;
        RecyclerView recyclerView = this.mSuggestionRecyclerView;
        if (recyclerView != null && (layoutParams = recyclerView.getLayoutParams()) != null) {
            layoutParams.width = C1621630sBy.LIZJ(231.0f);
            RecyclerView recyclerView2 = this.mSuggestionRecyclerView;
            if (recyclerView2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(recyclerView2, layoutParams);
            }
        }
    }

    private final void adjustWindowParams() {
        Dialog dialog;
        Window window;
        if (!PadConfigUtils.LIZJ() && (dialog = getDialog()) != null && (window = dialog.getWindow()) != null) {
            if (isVertical()) {
                window.setGravity(80);
                window.setLayout(-1, -2);
                WindowManager.LayoutParams attributes = window.getAttributes();
                attributes.width = C1621630sBy.LJJI();
                attributes.height = C1621630sBy.LJIL() - C1621630sBy.LJJII();
                window.setAttributes(attributes);
                View view = getView();
                if (view != null && (view.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    marginLayoutParams.height = C1621630sBy.LJIL() - C1621630sBy.LJJII();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
                    return;
                }
                return;
            }
            int iLJIL = C1621630sBy.LJIL();
            WindowManager.LayoutParams attributes2 = window.getAttributes();
            attributes2.gravity = 8388693;
            window.setLayout(iLJIL, iLJIL);
            window.setAttributes(attributes2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void reConstructKeyboard() {
        /*
            r8 = this;
            com.bytedance.android.live.recharge.platform.core.keyboard.LiveRechargeKeyBoardView r7 = r8.mKeyBoard
            android.content.Context r0 = r8.getContext()
            if (r7 == 0) goto L6f
            if (r0 == 0) goto L6f
            android.view.LayoutInflater r1 = android.view.LayoutInflater.from(r0)
            r0 = 2131574948(0x7f0d40a4, float:1.8775678E38)
            r6 = 0
            android.view.View r5 = r1.inflate(r0, r6)
            boolean r0 = r5 instanceof com.bytedance.android.live.recharge.platform.core.keyboard.LiveRechargeKeyBoardView
            if (r0 == 0) goto L75
            com.bytedance.android.live.recharge.platform.core.keyboard.LiveRechargeKeyBoardView r5 = (com.bytedance.android.live.recharge.platform.core.keyboard.LiveRechargeKeyBoardView) r5
        L1c:
            android.view.View r4 = r8.mRootView
            if (r4 != 0) goto L26
            java.lang.String r0 = "mRootView"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r4 = r6
        L26:
            boolean r0 = r4 instanceof android.view.ViewGroup
            if (r0 == 0) goto L72
            android.view.ViewGroup r4 = (android.view.ViewGroup) r4
            if (r4 == 0) goto L73
            int r0 = r4.indexOfChild(r7)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
        L36:
            androidx.constraintlayout.widget.ConstraintLayout$LayoutParams r2 = new androidx.constraintlayout.widget.ConstraintLayout$LayoutParams
            android.view.ViewGroup$LayoutParams r1 = r7.getLayoutParams()
            java.lang.String r0 = "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            androidx.constraintlayout.widget.ConstraintLayout$LayoutParams r1 = (androidx.constraintlayout.widget.ConstraintLayout.LayoutParams) r1
            r2.<init>(r1)
            if (r4 == 0) goto L4b
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(r4, r7)
        L4b:
            if (r5 == 0) goto L57
            java.lang.String r0 = r7.f
            r5.setDoneLabel(r0)
            boolean r0 = r7.i
            r5.setShowFastPayment(r0)
        L57:
            r7.h = r6
            if (r4 == 0) goto L64
            if (r3 == 0) goto L70
            int r0 = r3.intValue()
        L61:
            r4.addView(r5, r0, r2)
        L64:
            r8.mKeyBoard = r5
            X.17lH r1 = r8.mRechargeInputAdapter
            if (r1 == 0) goto L6f
            android.widget.EditText r0 = r8.mCustomInputText
            r1.LIZIZ(r5, r0)
        L6f:
            return
        L70:
            r0 = -1
            goto L61
        L72:
            r4 = r6
        L73:
            r3 = r6
            goto L36
        L75:
            r5 = r6
            goto L1c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.recharge.CustomRechargeDialogFragment.reConstructKeyboard():void");
    }

    private final void setupFastPayView() {
        if (!this.mShowFastPay) {
            return;
        }
        reduceRecommendViewWidth();
        LiveRechargeKeyBoardView liveRechargeKeyBoardView = this.mKeyBoard;
        if (liveRechargeKeyBoardView != null) {
            liveRechargeKeyBoardView.setShowFastPayment(true);
        }
        LiveRechargeKeyBoardView liveRechargeKeyBoardView2 = this.mKeyBoard;
        if (liveRechargeKeyBoardView2 != null) {
            String strLJJIIJ = C1621630sBy.LJJIIJ(R.string.__res_0x7f119695, C633220Olp.LIZ());
            Intrinsics.checkNotNullExpressionValue(strLJJIIJ, "getString(...)");
            liveRechargeKeyBoardView2.setDoneLabel(strLJJIIJ);
        }
        TextView textView = this.mOtherWayToPay;
        if (textView != null) {
            textView.setVisibility(0);
        }
        ImageView imageView = this.mOtherPayImage;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        TextView textView2 = this.mOtherWayToPay;
        if (textView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS80S0100000_43(this, 131));
        }
    }

    private final void setupProtocolView() {
        LinearLayoutCompat linearLayoutCompat = this.mSecurityContainer;
        if (linearLayoutCompat != null) {
            linearLayoutCompat.setVisibility(8);
        }
        TextView textView = this.mProtocolView;
        if (textView != null) {
            textView.setAlpha(1.0f);
        }
        String strLJJIIJ = C1621630sBy.LJJIIJ(R.string.__res_0x7f1192ea, this.mDefaultRechargeDesc);
        String strLJJIIJ2 = C1621630sBy.LJJIIJ(R.string.__res_0x7f1192ec, this.mDefaultRechargeDesc);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strLJJIIJ);
        sb.append(strLJJIIJ2);
        SpannableStringBuilder spannableStringBuilderValueOf = SpannableStringBuilder.valueOf(StringBuilderCache.release(sb));
        spannableStringBuilderValueOf.setSpan(new ForegroundColorSpan(C1621630sBy.LJ(R.color.__res_0x7f062099)), strLJJIIJ.length(), strLJJIIJ.length() + strLJJIIJ2.length(), 18);
        TextView textView2 = this.mProtocolView;
        if (textView2 != null) {
            textView2.setText(spannableStringBuilderValueOf);
        }
        TextView textView3 = this.mProtocolView;
        if (textView3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView3, new ACListenerS80S0100000_43(this, 130));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void setExchangeView() {
        boolean z;
        C21156417jz c21156417jz;
        PropertyOwner propertyOwner;
        ExchangeInfo exchangeInfo;
        BalanceExchangeView balanceExchangeView;
        C21156417jz c21156417jz2;
        PropertyOwner propertyOwner2;
        C21157217k7 c21157217k7 = this.mRechargeDialogContext;
        if (c21157217k7 != null && (c21156417jz2 = c21157217k7.f) != null && (propertyOwner2 = c21156417jz2.LJ) != null && ((Boolean) propertyOwner2.c).booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            BalanceExchangeView balanceExchangeView2 = this.mExchangeView;
            if (balanceExchangeView2 != null) {
                balanceExchangeView2.setVisibility(0);
            }
            BalanceExchangeView balanceExchangeView3 = this.mExchangeView;
            if (balanceExchangeView3 != null) {
                balanceExchangeView3.setOnSelectListener(new InterfaceC21191117pa() { // from class: X.17ni
                    @Override // X.InterfaceC21191117pa
                    public final void LIZ(boolean z2) {
                        CustomRechargeDialogFragment customRechargeDialogFragment = this.LIZ;
                        customRechargeDialogFragment.updateRechargeText(customRechargeDialogFragment.mCurrentMoney, z2);
                        RxBus.LIZJ().LIZ(new C17OC(Boolean.valueOf(z2)));
                    }
                });
            }
            BalanceExchangeView balanceExchangeView4 = this.mExchangeView;
            if (balanceExchangeView4 != null) {
                String str = this.mRequestPage;
                String str2 = this.mChargeReason;
                balanceExchangeView4.g = str;
                balanceExchangeView4.h = str2;
                balanceExchangeView4.LIZ(this.mExchangePrice, "custom_recharge");
            }
            C21157217k7 c21157217k72 = this.mRechargeDialogContext;
            if (c21157217k72 != null && (c21156417jz = c21157217k72.f) != null && (propertyOwner = c21156417jz.LJIIL) != null && (exchangeInfo = (ExchangeInfo) propertyOwner.c) != null && (balanceExchangeView = this.mExchangeView) != null) {
                int rebateLimit = exchangeInfo.getRebateLimit();
                int giftAmount = exchangeInfo.getGiftAmount();
                if (rebateLimit > 0 && giftAmount > 0) {
                    TextView textView = balanceExchangeView.d;
                    if (textView != null) {
                        textView.setVisibility(0);
                    }
                    TextView textView2 = balanceExchangeView.d;
                    if (textView2 != null) {
                        Intrinsics.checkNotNull(Integer.valueOf(rebateLimit), "null cannot be cast to non-null type kotlin.Long");
                        textView2.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f1190eb, C791650Uum.LIZ(((Long) Integer.valueOf(rebateLimit)).longValue() * 10), String.valueOf(giftAmount)));
                        return;
                    }
                    return;
                }
                TextView textView3 = balanceExchangeView.d;
                if (textView3 == null) {
                    return;
                }
                textView3.setVisibility(8);
                return;
            }
            return;
        }
        BalanceExchangeView balanceExchangeView5 = this.mExchangeView;
        if (balanceExchangeView5 == null) {
            return;
        }
        balanceExchangeView5.setVisibility(8);
    }

    private final void setupSecurityProtocolView() {
        PropertyOwner<Boolean> propertyOwner;
        TextView textView = this.mProtocolView;
        if (textView != null) {
            textView.setAlpha(0.0f);
        }
        TextView textView2 = this.mProtocolView;
        View view = null;
        if (textView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, null);
        }
        View view2 = this.mRootView;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            view2 = null;
        }
        LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.vkg);
        this.mSecurityContainer = linearLayoutCompat;
        boolean z = false;
        if (linearLayoutCompat != null) {
            linearLayoutCompat.setVisibility(0);
        }
        View view3 = this.mRootView;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            view3 = null;
        }
        TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.vkh);
        this.mSecurityProtocol = textView3;
        if (textView3 != null) {
            textView3.setVisibility(0);
        }
        TextView textView4 = this.mSecurityProtocol;
        if (textView4 != null) {
            textView4.setMovementMethod(LinkMovementMethod.getInstance());
        }
        View view4 = this.mRootView;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
        } else {
            view = view4;
        }
        ToggleButton toggleButton = (ToggleButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vki);
        this.mSecurityToggleBtn = toggleButton;
        if (toggleButton != null) {
            toggleButton.setVisibility(0);
        }
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f1192fe);
        String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f1192ff);
        String strLJJIIJ = C1621630sBy.LJJIIJ(R.string.__res_0x7f119300, LiveCoinConfigUtils.INSTANCE.getCurrencyDesc(), this.mDefaultRechargeDesc);
        String strLJJIII3 = C1621630sBy.LJJIII(R.string.__res_0x7f119301);
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        Intrinsics.checkNotNull(strLJJIII);
        Intrinsics.checkNotNull(strLJJIII2);
        Intrinsics.checkNotNull(strLJJIIJ);
        Intrinsics.checkNotNull(strLJJIII3);
        SpannableStringBuilder spannableStringBuilderLIZIZ = C21166017lX.LIZIZ(contextRequireContext, strLJJIII, strLJJIII2, strLJJIIJ, strLJJIII3);
        TextView textView5 = this.mSecurityProtocol;
        if (textView5 != null) {
            textView5.setText(spannableStringBuilderLIZIZ);
        }
        ToggleButton toggleButton2 = this.mSecurityToggleBtn;
        if (toggleButton2 != null) {
            C21157217k7 c21157217k7 = this.mRechargeDialogContext;
            if (c21157217k7 != null && (propertyOwner = c21157217k7.A) != null && propertyOwner.c.booleanValue()) {
                z = true;
            }
            toggleButton2.setChecked(z);
        }
        ToggleButton toggleButton3 = this.mSecurityToggleBtn;
        if (toggleButton3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(toggleButton3, new ACListenerS80S0100000_43(this, 129));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01c6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void initEvents() {
        /*
            Method dump skipped, instructions count: 460
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.recharge.CustomRechargeDialogFragment.initEvents():void");
    }

    private final void initView() {
        View view = this.mRootView;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            view = null;
        }
        this.mCloseView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.dkl);
        View view3 = this.mRootView;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            view3 = null;
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.ri8);
        this.mRechargeUnitDesc = textView;
        if (textView != null) {
            textView.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f11a433, C633220Olp.LIZ()));
        }
        View view4 = this.mRootView;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            view4 = null;
        }
        this.mCustomInputText = (EditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.fio);
        View view5 = this.mRootView;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            view5 = null;
        }
        this.mCustomInputTipText = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.zon);
        View view6 = this.mRootView;
        if (view6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            view6 = null;
        }
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.f5r);
        this.mDiamondTitle = textView2;
        if (textView2 != null) {
            textView2.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f119a88, LiveCoinConfigUtils.INSTANCE.getCurrencyDesc()));
        }
        View view7 = this.mRootView;
        if (view7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            view7 = null;
        }
        this.mSuggestionRecyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view7, R.id.ziz);
        View view8 = this.mRootView;
        if (view8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            view8 = null;
        }
        this.mKeyBoard = (LiveRechargeKeyBoardView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view8, R.id.fir);
        View view9 = this.mRootView;
        if (view9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            view9 = null;
        }
        this.mProtocolView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view9, R.id.t4__res_0x7f0a8400);
        View view10 = this.mRootView;
        if (view10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            view10 = null;
        }
        this.mLoadingStatusView = (LoadingStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view10, R.id.uje);
        View view11 = this.mRootView;
        if (view11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            view11 = null;
        }
        this.mOtherWayToPay = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view11, R.id.sr2);
        View view12 = this.mRootView;
        if (view12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            view12 = null;
        }
        this.mOtherPayImage = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view12, R.id.ibm);
        View view13 = this.mRootView;
        if (view13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
        } else {
            view2 = view13;
        }
        this.mExchangeView = (BalanceExchangeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.fh0);
        setupFastPayView();
        setupSecurityProtocolView();
        setExchangeView();
        updateRechargeText(0L, C21158317kI.LIZ());
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        DialogInterface.OnDismissListener onDismissListener = this.mDismissListener;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(dialog);
        }
    }

    private final void updateInputTextStyleByInput(long j) {
        if (j > 0) {
            EditText editText = this.mCustomInputText;
            if (editText != null) {
                editText.setTypeface(Typeface.DEFAULT_BOLD);
                return;
            }
            return;
        }
        EditText editText2 = this.mCustomInputText;
        if (editText2 == null) {
            return;
        }
        editText2.setTypeface(Typeface.DEFAULT);
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCanceledOnTouchOutside(true);
        }
        adjustWindowParams();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateCustomRecommendPrice(List<Long> list) {
        if (list != null && !list.isEmpty()) {
            RecyclerView recyclerView = this.mSuggestionRecyclerView;
            if (recyclerView != null) {
                C1638160scd.LJ(recyclerView);
            }
            C791620Uuj c791620Uuj = this.mCustomRecommendPriceAdapter;
            if (c791620Uuj != null && !Lists.isEmpty(list)) {
                c791620Uuj.a = list;
            }
            C791620Uuj c791620Uuj2 = this.mCustomRecommendPriceAdapter;
            if (c791620Uuj2 != null) {
                c791620Uuj2.notifyDataSetChanged();
                return;
            }
            return;
        }
        RecyclerView recyclerView2 = this.mSuggestionRecyclerView;
        if (recyclerView2 != null) {
            C1638160scd.LJ(recyclerView2);
        }
    }

    @Override // X.InterfaceC791640Uul
    public void onItemSelected(long j) {
        int length;
        int i = (int) (j / 100.0f);
        EditText editText = this.mCustomInputText;
        if (editText != null) {
            editText.setText(Editable.Factory.getInstance().newEditable(String.valueOf(i)));
        }
        EditText editText2 = this.mCustomInputText;
        if (editText2 != null) {
            Editable text = editText2.getText();
            if (text != null) {
                length = text.length();
            } else {
                length = 0;
            }
            editText2.setSelection(length);
        }
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        if (FoldScreenUtils.LJFF() && ((Boolean) C21105217bj.LJFF.getValue(null, C21105217bj.LIZ[4])).booleanValue()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("custom recharge panel adapt for fold screen, device : ");
            sb.append(FoldScreenUtils.LIZLLL());
            ALogger.i("RechargeDialogFragmentV2", StringBuilderCache.release(sb));
            adjustWindowParams();
            reConstructKeyboard();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0075 A[PHI: r1
      0x0075: PHI (r1v2 int) = (r1v1 int), (r1v9 int), (r1v9 int) binds: [B:35:0x0072, B:20:0x002b, B:22:0x002f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void handleCustomKeyboardDoneText(long r9) {
        /*
            r8 = this;
            X.17k7 r0 = r8.mRechargeDialogContext
            if (r0 == 0) goto L78
            X.17jn r0 = r0.n
            if (r0 == 0) goto L78
            X.17o1 r0 = r0.LJIIJ
            if (r0 == 0) goto L78
            int r0 = r0.LIZJ
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            if (r0 == 0) goto L78
            int r0 = r0.intValue()
            r5 = 1
            if (r0 != r5) goto L78
            X.17k7 r2 = r8.mRechargeDialogContext
            if (r2 == 0) goto L71
            X.17jn r0 = r2.n
            if (r0 == 0) goto L71
            X.17o1 r0 = r0.LJIIJ
            if (r0 == 0) goto L71
            int r1 = r0.LIZ
        L29:
            X.17jz r0 = r2.f
            if (r0 == 0) goto L75
            com.bytedance.android.live.core.arch.mvvm.PropertyOwner r0 = r0.LJIILJJIL
            if (r0 == 0) goto L75
            T r0 = r0.c
            java.lang.Number r0 = (java.lang.Number) r0
            long r6 = r0.longValue()
        L39:
            r3 = 10
            long r6 = r6 * r3
            long r6 = r6 + r9
            long r1 = (long) r1
            long r1 = r1 * r3
            int r0 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r0 < 0) goto L67
            com.bytedance.android.live.recharge.platform.core.keyboard.LiveRechargeKeyBoardView r3 = r8.mKeyBoard
            if (r3 == 0) goto L66
            r0 = 2
            java.lang.Object[] r2 = new java.lang.Object[r0]
            java.lang.String r1 = X.C633220Olp.LIZ()
            r0 = 0
            r2[r0] = r1
            java.lang.String r0 = X.C791650Uum.LIZIZ(r9)
            r2[r5] = r0
            r0 = 2131858670(0x7f1194ee, float:1.9351135E38)
            java.lang.String r1 = X.C1621630sBy.LJJIIJ(r0, r2)
            java.lang.String r0 = "getString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            r3.setDoneLabel(r1)
        L66:
            return
        L67:
            com.bytedance.android.live.recharge.platform.core.keyboard.LiveRechargeKeyBoardView r1 = r8.mKeyBoard
            if (r1 == 0) goto L66
            java.lang.String r0 = r8.mDefaultRechargeDesc
            r1.setDoneLabel(r0)
            return
        L71:
            r1 = -1
            if (r2 == 0) goto L75
            goto L29
        L75:
            r6 = 0
            goto L39
        L78:
            com.bytedance.android.live.recharge.platform.core.keyboard.LiveRechargeKeyBoardView r1 = r8.mKeyBoard
            if (r1 == 0) goto L81
            java.lang.String r0 = r8.mDefaultRechargeDesc
            r1.setDoneLabel(r0)
        L81:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.recharge.CustomRechargeDialogFragment.handleCustomKeyboardDoneText(long):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onInputMoney(Long l) {
        long jLongValue;
        float f;
        String strRelease;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        updateInputTextStyleByInput(jLongValue);
        if (l != null && l.longValue() >= this.mMinCustomPrice) {
            if (l.longValue() >= this.mMaxCustomPrice) {
                Object[] objArr = new Object[2];
                objArr[0] = C633220Olp.LIZ();
                long j = this.mMaxCustomPrice;
                if (j <= 0) {
                    f = 0.0f;
                } else {
                    f = j / 100.0f;
                }
                long j2 = (long) f;
                if (j < ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
                    strRelease = String.valueOf(j2);
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(j2 / 10000);
                    sb.append((char) 19975);
                    strRelease = StringBuilderCache.release(sb);
                }
                objArr[1] = strRelease;
                C21198317qk.LIZIZ(C1621630sBy.LJJIIJ(R.string.__res_0x7f1194ec, objArr), 0);
            }
            this.mCurrentMoney = l.longValue();
            updateTipTextByInput(l.longValue());
            updateRechargeText(l.longValue(), C21158317kI.LIZ());
            return;
        }
        String strLJJIIJ = C1621630sBy.LJJIIJ(R.string.__res_0x7f1194ed, C633220Olp.LIZ(), Long.valueOf((long) (this.mMinCustomPrice / 100.0f)));
        Intrinsics.checkNotNullExpressionValue(strLJJIIJ, "getString(...)");
        updateTipText(strLJJIIJ, C1621630sBy.LJ(R.color.__res_0x7f061e66), false);
        updateRechargeText(0L, C21158317kI.LIZ());
    }

    private final void updateTipTextByInput(long j) {
        boolean z;
        long j2;
        int i;
        C21156417jz c21156417jz;
        PropertyOwner propertyOwner;
        InterfaceC21156717k2 interfaceC21156717k2;
        C21165317lQ c21165317lQLIZ;
        long j3 = this.mMinCustomPrice;
        if (j >= j3) {
            z = true;
        } else {
            z = false;
            j = j3;
        }
        C21157217k7 c21157217k7 = this.mRechargeDialogContext;
        if (c21157217k7 != null && (c21156417jz = c21157217k7.f) != null && (propertyOwner = c21156417jz.LJJIIJ) != null && (interfaceC21156717k2 = (InterfaceC21156717k2) propertyOwner.c) != null && (c21165317lQLIZ = C21160617kf.LIZ(interfaceC21156717k2, j, false, 6)) != null) {
            j2 = (long) (c21165317lQLIZ.LJIIIIZZ * j);
            i = c21165317lQLIZ.LIZLLL;
        } else {
            j2 = 0;
            i = 0;
        }
        if (z) {
            if (i > 0) {
                String strLJJIIJ = C1621630sBy.LJJIIJ(R.string.__res_0x7f1194d5, Long.valueOf(i + j2), LiveCoinConfigUtils.INSTANCE.getCurrency(), Integer.valueOf(i));
                Intrinsics.checkNotNullExpressionValue(strLJJIIJ, "getString(...)");
                updateTipText(strLJJIIJ, C1621630sBy.LJ(R.color.__res_0x7f061e67), true);
                return;
            } else {
                String strLJJIIJ2 = C1621630sBy.LJJIIJ(R.string.__res_0x7f1194d4, Long.valueOf(j2), LiveCoinConfigUtils.INSTANCE.getCurrency());
                Intrinsics.checkNotNullExpressionValue(strLJJIIJ2, "getString(...)");
                updateTipText(strLJJIIJ2, C1621630sBy.LJ(R.color.__res_0x7f061e67), true);
                return;
            }
        }
        String strLJJIIJ3 = C1621630sBy.LJJIIJ(R.string.__res_0x7f1194d6, C633220Olp.LIZ(), Long.valueOf((long) (this.mMinCustomPrice / 100.0f)), Long.valueOf(j2 + i), LiveCoinConfigUtils.INSTANCE.getCurrency());
        Intrinsics.checkNotNullExpressionValue(strLJJIIJ3, "getString(...)");
        updateTipText(strLJJIIJ3, C1621630sBy.LJ(R.color.__res_0x7f061e66), false);
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        boolean z;
        int i;
        super.onCreate(bundle);
        C21157217k7 c21157217k7 = this.mRechargeDialogContext;
        if (c21157217k7 != null) {
            z = c21157217k7.c;
        } else {
            z = true;
        }
        setVertical(z);
        if (isVertical()) {
            i = R.style.__res_0x7f120b77;
        } else {
            i = R.style.__res_0x7f120b7d;
        }
        setStyle(1, i);
        if (!isVertical()) {
            InterfaceC15980067j.LJJLIL.getClass();
            InterfaceC1640640sgd interfaceC1640640sgd = (InterfaceC1640640sgd) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1640640sgd.class);
            if ((interfaceC1640640sgd != null && (interfaceC1640640sgd.Cs() || interfaceC1640640sgd.ar0())) || isVsDataContextExist()) {
                this.mIsVs = true;
            }
            if (interfaceC1640640sgd != null && (interfaceC1640640sgd.ye1() || interfaceC1640640sgd.n9())) {
                VideoContext.getVideoContext(getContext()).exitFullScreen();
            }
            RxBus.LIZJ().LIZ(new C1139804Rd("source_for_live_recharge", new C1645230so2(this.mChargeReason, this.mChargeScene)));
            dismissSilent();
        }
        C21066117Pc c21066117Pc = C21066017Pb.LIZ;
        C21066017Pb.LIZ(RechargeTraceStep.STEP_CUSTOM_RECHARGE, new HashMap());
    }

    public static final void initEvents$lambda$9(CustomRechargeDialogFragment customRechargeDialogFragment, C21165317lQ c21165317lQ) {
        customRechargeDialogFragment.preBuyDiamond(c21165317lQ, customRechargeDialogFragment.mShowFastPay);
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initEntranceParams();
        initView();
        initEvents();
    }

    private final void preBuyDiamond(C21165317lQ c21165317lQ, boolean z) {
        ToggleButton toggleButton = this.mSecurityToggleBtn;
        if (toggleButton != null && toggleButton.isChecked()) {
            toPaySelectedDeal(c21165317lQ, z);
            return;
        }
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(C21166017lX.LIZLLL(contextRequireContext, new AObjectS32S0210000_43(this, c21165317lQ, z, 0), new AObjectS46S0000000_43(328)));
    }

    public static final void setupProtocolView$lambda$6(CustomRechargeDialogFragment customRechargeDialogFragment, View view) {
        if (C1641000shD.LIZ()) {
            InterfaceC824070WEg interfaceC824070WEg = (InterfaceC824070WEg) C1486800ogV.LIZ(InterfaceC824070WEg.class);
            Context contextRequireContext = customRechargeDialogFragment.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            interfaceC824070WEg.S(contextRequireContext, (String) C21146617iP.LJII.getValue(null, C21146617iP.LIZ[6]));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void updateRechargeText(long j, boolean z) {
        C21156417jz c21156417jz;
        PropertyOwner propertyOwner;
        C21156417jz c21156417jz2;
        PropertyOwner propertyOwner2;
        ExchangeInfo exchangeInfo;
        C21157217k7 c21157217k7 = this.mRechargeDialogContext;
        int exchangeBalance = 0;
        if (c21157217k7 != null && (c21156417jz = c21157217k7.f) != null && (propertyOwner = c21156417jz.LJ) != null && ((Boolean) propertyOwner.c).booleanValue()) {
            LiveRechargeKeyBoardView liveRechargeKeyBoardView = this.mKeyBoard;
            if (liveRechargeKeyBoardView != null) {
                C21157217k7 c21157217k72 = this.mRechargeDialogContext;
                if (c21157217k72 != null && (c21156417jz2 = c21157217k72.f) != null && (propertyOwner2 = c21156417jz2.LJIIL) != null && (exchangeInfo = (ExchangeInfo) propertyOwner2.c) != null) {
                    exchangeBalance = exchangeInfo.getExchangeBalance();
                }
                liveRechargeKeyBoardView.setDoneLabel(getCombinePayKeyboardDoneText(z, exchangeBalance, j));
                return;
            }
            return;
        }
        handleCustomKeyboardDoneText(j);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void setupFastPayView$lambda$15(CustomRechargeDialogFragment customRechargeDialogFragment, View view) {
        long j;
        C21156417jz c21156417jz;
        PropertyOwner propertyOwner;
        C21156417jz c21156417jz2;
        PropertyOwner propertyOwner2;
        InterfaceC21156717k2 interfaceC21156717k2;
        String string;
        EditText editText = customRechargeDialogFragment.mCustomInputText;
        if (editText != null && !TextUtils.isEmpty(editText.getText())) {
            Editable text = editText.getText();
            if (text != null && (string = text.toString()) != null) {
                j = (long) (Long.parseLong(string) * 100.0f);
            } else {
                j = 0;
            }
            C21157217k7 c21157217k7 = customRechargeDialogFragment.mRechargeDialogContext;
            C21165317lQ c21165317lQLIZ = null;
            if (c21157217k7 != null && (c21156417jz2 = c21157217k7.f) != null && (propertyOwner2 = c21156417jz2.LJJIIJ) != null && (interfaceC21156717k2 = (InterfaceC21156717k2) propertyOwner2.c) != null) {
                c21165317lQLIZ = C21160617kf.LIZ(interfaceC21156717k2, j, false, 6);
            }
            C21157217k7 c21157217k72 = customRechargeDialogFragment.mRechargeDialogContext;
            if (c21157217k72 != null && (c21156417jz = c21157217k72.f) != null && (propertyOwner = c21156417jz.LJJIJLIJ) != null && ((Boolean) propertyOwner.c).booleanValue()) {
                ToggleButton toggleButton = customRechargeDialogFragment.mSecurityToggleBtn;
                if (toggleButton != null) {
                    toggleButton.setVisibility(0);
                }
                ToggleButton toggleButton2 = customRechargeDialogFragment.mSecurityToggleBtn;
                if (toggleButton2 != null) {
                    toggleButton2.setChecked(false);
                }
            } else {
                ToggleButton toggleButton3 = customRechargeDialogFragment.mSecurityToggleBtn;
                if (toggleButton3 != null) {
                    toggleButton3.setVisibility(8);
                }
            }
            customRechargeDialogFragment.preBuyDiamond(c21165317lQLIZ, false);
        }
    }

    public static final void setupSecurityProtocolView$lambda$4(CustomRechargeDialogFragment customRechargeDialogFragment, View view) {
        PropertyOwner<Boolean> propertyOwner;
        PropertyOwner<Boolean> propertyOwner2;
        ToggleButton toggleButton;
        C21157217k7 c21157217k7 = customRechargeDialogFragment.mRechargeDialogContext;
        boolean z = true;
        if (c21157217k7 != null && (propertyOwner2 = c21157217k7.A) != null && !propertyOwner2.c.booleanValue() && (toggleButton = customRechargeDialogFragment.mSecurityToggleBtn) != null && toggleButton.isChecked()) {
            C21155417jp.LJIIJJI(0L, "livesdk_recharge_homepage_check_safe_agreement_click", false);
        }
        C21157217k7 c21157217k72 = customRechargeDialogFragment.mRechargeDialogContext;
        if (c21157217k72 != null && (propertyOwner = c21157217k72.A) != null) {
            ToggleButton toggleButton2 = customRechargeDialogFragment.mSecurityToggleBtn;
            if (toggleButton2 == null || !toggleButton2.isChecked()) {
                z = false;
            }
            propertyOwner.LIZJ(Boolean.valueOf(z));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void toPaySelectedDeal(C21165317lQ c21165317lQ, boolean z) {
        Map<String, String> mapEmptyMap;
        String anchorId;
        int height;
        long jLongValue;
        boolean z2;
        Object obj;
        String strAl1;
        Map<String, String> mapEmptyMap2;
        InterfaceC1162704Zy<RechargePanelScope> interfaceC1162704ZyEl1;
        RechargePanelScope value;
        String str;
        C21156417jz c21156417jz;
        PropertyOwner propertyOwner;
        boolean z3;
        int exchangeBalance;
        C21156417jz c21156417jz2;
        PropertyOwner propertyOwner2;
        ExchangeInfo exchangeInfo;
        C21156417jz c21156417jz3;
        PropertyOwner propertyOwner3;
        InterfaceC1162704Zy<Order> interfaceC1162704ZyCl1;
        C21156417jz c21156417jz4;
        PropertyOwner propertyOwner4;
        LoadingStatusView loadingStatusView;
        C17G4 roomContext;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value2;
        if (c21165317lQ == null) {
            String strLJJIIJ = C1621630sBy.LJJIIJ(R.string.__res_0x7f1194ed, C633220Olp.LIZ(), Long.valueOf((long) (this.mMinCustomPrice / 100.0f)));
            Intrinsics.checkNotNullExpressionValue(strLJJIIJ, "getString(...)");
            updateTipText(strLJJIIJ, C1621630sBy.LJ(R.color.__res_0x7f061e68), false);
            return;
        }
        HashMap map = new HashMap();
        C21155417jp.LIZIZ(map, this.mRechargeEntranceParams, C17QG.class);
        map.put("event_module", "customized");
        C21157217k7 c21157217k7 = this.mRechargeDialogContext;
        if (c21157217k7 == null || (mapEmptyMap = c21157217k7.fl1("livesdk_recharge_page_pay_click")) == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        map.putAll(mapEmptyMap);
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1487320ohL interfaceC1487320ohL = (InterfaceC1487320ohL) C1486680ogJ.LIZJ(C15979067i.LIZ(), InterfaceC1487320ohL.class);
        if (interfaceC1487320ohL == null || (roomContext = interfaceC1487320ohL.getRoomContext()) == null || (room = roomContext.getRoom()) == null || (value2 = room.getValue()) == null || (anchorId = value2.getAnchorId()) == null) {
            anchorId = "0";
        }
        map.put("anchor_id", anchorId);
        map.put("room_type", String.valueOf(C21046517Ho.LIZIZ()));
        Context context = getContext();
        C21157217k7 c21157217k72 = this.mRechargeDialogContext;
        C21155217jn c21155217jn = null;
        if (c21157217k72 != null) {
            c21155217jn = c21157217k72.n;
        }
        if (z && (loadingStatusView = this.mLoadingStatusView) != null) {
            height = loadingStatusView.getHeight();
        } else {
            height = 0;
        }
        boolean zLIZ = C21158317kI.LIZ();
        C21157217k7 c21157217k73 = this.mRechargeDialogContext;
        if (c21157217k73 != null && (c21156417jz4 = c21157217k73.f) != null && (propertyOwner4 = c21156417jz4.LIZJ) != null) {
            jLongValue = ((Number) propertyOwner4.c).longValue();
        } else {
            jLongValue = -1;
        }
        Order orderLIZ = C21163917lC.LIZ(c21165317lQ, context, map, c21155217jn, z, height, true, zLIZ, jLongValue, null, null, "", new JSONObject());
        C21157217k7 c21157217k74 = this.mRechargeDialogContext;
        if (c21157217k74 != null && (interfaceC1162704ZyCl1 = c21157217k74.cl1()) != null) {
            interfaceC1162704ZyCl1.setValue(orderLIZ);
        }
        int iLJIIIIZZ = c21165317lQ.LJIIIIZZ();
        HashMap map2 = new HashMap();
        map2.put("is_first_recharge", String.valueOf(getCurrentIsFirstRecharge()));
        map2.put("given_scores", String.valueOf(c21165317lQ.LIZLLL));
        C21157217k7 c21157217k75 = this.mRechargeDialogContext;
        if (c21157217k75 != null && (c21156417jz3 = c21157217k75.f) != null && (propertyOwner3 = c21156417jz3.LJIJJ) != null && ((Boolean) propertyOwner3.c).booleanValue()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        map2.put("is_integration_recharge", obj);
        C21157217k7 c21157217k76 = this.mRechargeDialogContext;
        String str2 = "";
        if (c21157217k76 == null || (strAl1 = c21157217k76.al1(c21165317lQ)) == null) {
            strAl1 = "";
        }
        map2.put("deal_badge", strAl1);
        C21155417jp.LIZIZ(map2, this.mRechargeEntranceParams, C17QG.class, C21155817jt.class);
        C21157217k7 c21157217k77 = this.mRechargeDialogContext;
        if (c21157217k77 == null || (mapEmptyMap2 = c21157217k77.fl1("livesdk_recharge_page_pay_click")) == null) {
            mapEmptyMap2 = MapsKt__MapsKt.emptyMap();
        }
        map2.putAll(mapEmptyMap2);
        C21157217k7 c21157217k78 = this.mRechargeDialogContext;
        if (c21157217k78 != null && (c21156417jz = c21157217k78.f) != null && (propertyOwner = c21156417jz.LJ) != null && ((Boolean) propertyOwner.c).booleanValue()) {
            BalanceExchangeView balanceExchangeView = this.mExchangeView;
            if (balanceExchangeView != null && balanceExchangeView.getSelectStatus()) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3) {
                map2.put("if_deduction", ProfileManager.VERSION);
                long j = c21165317lQ.LIZJ;
                C21157217k7 c21157217k79 = this.mRechargeDialogContext;
                if (c21157217k79 != null && (c21156417jz2 = c21157217k79.f) != null && (propertyOwner2 = c21156417jz2.LJIIL) != null && (exchangeInfo = (ExchangeInfo) propertyOwner2.c) != null) {
                    exchangeBalance = exchangeInfo.getExchangeBalance();
                } else {
                    exchangeBalance = 0;
                }
                if (exchangeBalance >= j) {
                    map2.put("deduction_amt", String.valueOf(j / 10));
                } else {
                    map2.put("deduction_amt", String.valueOf(exchangeBalance / 10));
                }
            } else {
                map2.put("if_deduction", "0");
            }
        }
        map2.put("accept_recharge_agreement", ProfileManager.VERSION);
        C21157217k7 c21157217k710 = this.mRechargeDialogContext;
        if (c21157217k710 != null && (str = c21157217k710.D) != null) {
            str2 = str;
        }
        map2.put("two_factory_auth_verify_info", str2);
        C21157217k7 c21157217k711 = this.mRechargeDialogContext;
        if (c21157217k711 != null) {
            c21157217k711.D = null;
        }
        C21155417jp.LJIIL(String.valueOf(iLJIIIIZZ), "customized", String.valueOf(c21165317lQ.LIZJ), map2, this.mRechargeEntranceParams);
        C1641770siS.LIZIZ(true, RechargeMonitorService.TTLIVE_CHARGE_PAGE_CLICK, MapsKt__MapsKt.toMutableMap(MapsKt__MapsKt.mapOf(TuplesKt.to("event_module", "customized"), TuplesKt.to("request_page", "live_detail"))), null);
        C21157217k7 c21157217k712 = this.mRechargeDialogContext;
        if (c21157217k712 != null && (interfaceC1162704ZyEl1 = c21157217k712.el1()) != null && (value = interfaceC1162704ZyEl1.getValue()) != null) {
            ScopeManager.LIZ.getClass();
            C21179117ne c21179117ne = (C21179117ne) ScopeManager.LJFF(value, C21179117ne.class);
            if (c21179117ne != null) {
                c21179117ne.e = System.currentTimeMillis();
            }
        }
        this.mDismissListener = null;
        dismiss();
    }

    public static final Unit preBuyDiamond$lambda$2(CustomRechargeDialogFragment customRechargeDialogFragment, C21165317lQ c21165317lQ, boolean z) {
        PropertyOwner<Boolean> propertyOwner;
        ToggleButton toggleButton = customRechargeDialogFragment.mSecurityToggleBtn;
        if (toggleButton != null) {
            toggleButton.setChecked(true);
        }
        C21157217k7 c21157217k7 = customRechargeDialogFragment.mRechargeDialogContext;
        if (c21157217k7 != null && (propertyOwner = c21157217k7.A) != null) {
            propertyOwner.LIZJ(Boolean.TRUE);
        }
        customRechargeDialogFragment.toPaySelectedDeal(c21165317lQ, z);
        return Unit.INSTANCE;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3a7a, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        this.mRootView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    private final void updateTipText(String str, int i, boolean z) {
        TextView textView = this.mCustomInputTipText;
        if (textView != null) {
            textView.setTextColor(i);
        }
        TextView textView2 = this.mCustomInputTipText;
        if (textView2 != null) {
            textView2.setText(str);
        }
        if (z) {
            TextView textView3 = this.mCustomInputTipText;
            if (textView3 != null) {
                textView3.setTypeface(Typeface.DEFAULT_BOLD);
                return;
            }
            return;
        }
        TextView textView4 = this.mCustomInputTipText;
        if (textView4 == null) {
            return;
        }
        textView4.setTypeface(Typeface.DEFAULT);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final String getCombinePayKeyboardDoneText(boolean z, int i, long j) {
        Integer numValueOf;
        int i2;
        C21156417jz c21156417jz;
        PropertyOwner propertyOwner;
        ExchangeInfo exchangeInfo;
        C21155217jn c21155217jn;
        C21181417o1 c21181417o1;
        C21155217jn c21155217jn2;
        C21181417o1 c21181417o12;
        C21157217k7 c21157217k7 = this.mRechargeDialogContext;
        if (c21157217k7 != null && (c21155217jn2 = c21157217k7.n) != null && (c21181417o12 = c21155217jn2.LJIIJ) != null) {
            numValueOf = Integer.valueOf(c21181417o12.LIZJ);
        } else {
            numValueOf = null;
        }
        C21157217k7 c21157217k72 = this.mRechargeDialogContext;
        if (c21157217k72 != null && (c21155217jn = c21157217k72.n) != null && (c21181417o1 = c21155217jn.LJIIJ) != null) {
            i2 = c21181417o1.LIZ;
        } else {
            i2 = -1;
        }
        if (z) {
            if (c21157217k72 != null && (c21156417jz = c21157217k72.f) != null && (propertyOwner = c21156417jz.LJIIL) != null && (exchangeInfo = (ExchangeInfo) propertyOwner.c) != null) {
                if (((int) j) == 0) {
                    return this.mDefaultRechargeDesc;
                }
                if (exchangeInfo.getExchangeBalance() >= j) {
                    C21185317oe c21185317oe = (C21185317oe) C21146617iP.LJIILL.getValue(null, C21146617iP.LIZ[13]);
                    if (c21185317oe.LIZIZ() == 0) {
                        if (numValueOf != null && numValueOf.intValue() == 1 && j >= i2 * 10) {
                            String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f1194dd);
                            Intrinsics.checkNotNull(strLJJIII);
                            return strLJJIII;
                        }
                        String strLJJIIJ = C1621630sBy.LJJIIJ(R.string.__res_0x7f11acee, C633220Olp.LIZ(), C791650Uum.LIZIZ(j));
                        Intrinsics.checkNotNull(strLJJIIJ);
                        return strLJJIIJ;
                    }
                    if (c21185317oe.LIZIZ() == 1) {
                        String strLJJIIJ2 = C1621630sBy.LJJIIJ(R.string.__res_0x7f11acf0, C791650Uum.LIZIZ(1L), C791650Uum.LIZIZ(j - 1));
                        Intrinsics.checkNotNullExpressionValue(strLJJIIJ2, "getString(...)");
                        return strLJJIIJ2;
                    }
                    if (c21185317oe.LIZIZ() == 2) {
                        if (j / 10 > c21185317oe.LIZ()) {
                            String strLJJIIJ3 = C1621630sBy.LJJIIJ(R.string.__res_0x7f11acf0, C791650Uum.LIZIZ(1L), C791650Uum.LIZIZ(j - 1));
                            Intrinsics.checkNotNullExpressionValue(strLJJIIJ3, "getString(...)");
                            return strLJJIIJ3;
                        }
                        String strLJJIIJ4 = C1621630sBy.LJJIIJ(R.string.__res_0x7f11acee, C633220Olp.LIZ(), C791650Uum.LIZIZ(j));
                        Intrinsics.checkNotNullExpressionValue(strLJJIIJ4, "getString(...)");
                        return strLJJIIJ4;
                    }
                    return this.mDefaultRechargeDesc;
                }
                if (exchangeInfo.getExchangeBalance() > 0 && exchangeInfo.getExchangeBalance() < j) {
                    if (numValueOf != null && numValueOf.intValue() == 1 && j >= i2 * 10) {
                        String strLJJIIJ5 = C1621630sBy.LJJIIJ(R.string.__res_0x7f1194d7, C791650Uum.LIZIZ(j - i));
                        Intrinsics.checkNotNull(strLJJIIJ5);
                        return strLJJIIJ5;
                    }
                    String strLJJIIJ6 = C1621630sBy.LJJIIJ(R.string.__res_0x7f1194d3, C633220Olp.LIZ(), C791650Uum.LIZIZ(j), C791650Uum.LIZIZ(exchangeInfo.getExchangeBalance()));
                    Intrinsics.checkNotNull(strLJJIIJ6);
                    return strLJJIIJ6;
                }
                return this.mDefaultRechargeDesc;
            }
            return this.mDefaultRechargeDesc;
        }
        if (numValueOf != null && numValueOf.intValue() == 1 && i + j >= i2 * 10) {
            String strLJJIIJ7 = C1621630sBy.LJJIIJ(R.string.__res_0x7f1194ee, C633220Olp.LIZ(), C791650Uum.LIZIZ(j));
            Intrinsics.checkNotNull(strLJJIIJ7);
            return strLJJIIJ7;
        }
        return this.mDefaultRechargeDesc;
    }
}
