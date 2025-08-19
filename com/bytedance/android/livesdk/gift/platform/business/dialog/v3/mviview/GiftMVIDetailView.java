package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.mviview;

import X.C06SV;
import X.C1148580fsz;
import X.C1148680ft9;
import X.C1438100nPx;
import X.C1486800ogV;
import X.C1487180oh7;
import X.C1621630sBy;
import X.C1635900sYz;
import X.C1637570sbg;
import X.C1638160scd;
import X.C1641610siC;
import X.C1643510slG;
import X.C1646450sq0;
import X.C1649330sue;
import X.C20936016pX;
import X.C21108817cJ;
import X.C21108917cK;
import X.C21111217ch;
import X.C21229317vk;
import X.C658270Pl8;
import X.C945080aal;
import X.C966470b9G;
import X.InterfaceC1162204Zt;
import X.InterfaceC1438110nPy;
import X.InterfaceC1479650oUy;
import X.InterfaceC1486810ogW;
import X.InterfaceC1615550s2A;
import X.InterfaceC1635730sYi;
import X.InterfaceC1639050se4;
import X.InterfaceC1642330sjM;
import X.InterfaceC1951207dr;
import X.InterfaceC20867216eR;
import X.InterfaceC21118517ds;
import X.InterfaceC824070WEg;
import X.RunnableC21228617vd;
import Y.ACListenerS17S0200000_3;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS130S0100000_43;
import Y.AUListenerS1S0202000_4;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.net.Uri;
import android.text.Spannable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.live.api.IBaseUseHonor;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.profit.privilege.model.touch.PrivilegeEntranceInfo;
import com.bytedance.android.live.profit.privilege.model.touch.TouchPositionData;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.livesdk.gift.framework.base.BaseGiftMVIViewChildNode;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.mviview.GiftMVIDetailView;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftAction;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftDetailViewState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftPanelState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ShowDetail;
import com.bytedance.android.livesdk.gift.platform.core.utils.GiftUtilsKt;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdk.revenue.text.RevRenderConfig;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS458S0000000_43;
import kotlin.jvm.internal.ALambdaS516S0200000_43;
import kotlin.jvm.internal.ALambdaS874S0100000_43;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes39.dex */
public final class GiftMVIDetailView extends BaseGiftMVIViewChildNode<GiftPanelState, GiftDetailViewState, GiftAction> {
    public final DataCenter LJIIL;
    public final Lazy LJIILIIL;
    public TextView LJIILJJIL;
    public TextView LJIILL;
    public TextView LJIILLIIL;
    public ConstraintLayout LJIIZILJ;
    public View LJIJ;
    public ImageView LJIJI;
    public HSImageView LJIJJ;
    public C1438100nPx LJIJJLI;
    public final Interpolator LJIL;
    public IRoom LJJ;
    public final CompositeDisposable LJJI;
    public Disposable LJJIFFI;
    public final List<Animator> LJJII;
    public PrivilegeEntranceInfo LJJIII;
    public C21229317vk LJJIIJ;
    public boolean LJJIIJZLJL;
    public boolean LJJIIZ;

    @Override // com.bytedance.android.livesdk.gift.framework.base.BaseGiftMVIViewChildNode
    public final int LJIJ() {
        return R.layout.__res_0x7f0d3abc;
    }

    public final FrameLayout LJIJJLI() {
        Object value = this.LJIILIIL.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (FrameLayout) value;
    }

    public final void LJIL() {
        String strLJJIII;
        TextView textView = this.LJIILJJIL;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDetailBtn");
            textView = null;
        }
        C21229317vk c21229317vk = this.LJJIIJ;
        if (c21229317vk == null || (strLJJIII = c21229317vk.LIZLLL) == null) {
            strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119a3f);
        }
        textView.setText(strLJJIII);
        textView.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f061fb0));
    }

    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LJIIIIZZ() {
        InterfaceC1162204Zt<Long> interfaceC1162204ZtWL0;
        if (!this.LJJI.isDisposed()) {
            this.LJJI.dispose();
        }
        Disposable disposable = this.LJJIFFI;
        if (disposable != null && !disposable.isDisposed()) {
            Disposable disposable2 = this.LJJIFFI;
            if (disposable2 != null) {
                disposable2.dispose();
            }
            C1438100nPx c1438100nPx = this.LJIJJLI;
            if (c1438100nPx != null) {
                c1438100nPx.LIZLLL();
            }
        }
        if (!this.LJJII.isEmpty()) {
            Iterator it = ((ArrayList) this.LJJII).iterator();
            while (it.hasNext()) {
                ((Animator) it.next()).cancel();
            }
        }
        HSImageView hSImageView = this.LJIJJ;
        if (hSImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBtnSweepWebp");
            hSImageView = null;
        }
        hSImageView.setController(null);
        InterfaceC1635730sYi interfaceC1635730sYiLJIIIIZZ = C1635900sYz.LJIIIIZZ();
        if (interfaceC1635730sYiLJIIIIZZ != null && (interfaceC1162204ZtWL0 = interfaceC1635730sYiLJIIIIZZ.WL0()) != null) {
            interfaceC1162204ZtWL0.setValue(0L);
        }
        this.LJJIII = null;
    }

    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LJI() {
        InterfaceC1162204Zt<? extends TouchPositionData> interfaceC1162204ZtGO0;
        Observable<? extends TouchPositionData> observableOnValueChanged;
        Disposable disposableSubscribe;
        InterfaceC1162204Zt<? extends TouchPositionData> interfaceC1162204ZtGO02;
        TouchPositionData value;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIZILJ(), R.id._0xv_res_0x7f0aaf39);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LJIILJJIL = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIZILJ(), R.id._0xu_res_0x7f0aaf38);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.LJIILL = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIZILJ(), R.id._0x1_res_0x7f0aaf3f);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.LJIILLIIL = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIZILJ(), R.id._0xw_res_0x7f0aaf3a);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.LJIIZILJ = (ConstraintLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIZILJ(), R.id._0xx_res_0x7f0aaf3b);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.LJIJI = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIZILJ(), R.id._0xz_res_0x7f0aaf3d);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.LJIJJ = (HSImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIZILJ(), R.id.fyd);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.LJIJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        PrivilegeEntranceInfo privilegeEntranceInfo = null;
        this.LJJIIJ = (C21229317vk) C1646450sq0.LJIIIZ.getValue(null, C1646450sq0.LIZ[8]);
        TextView textView = this.LJIILJJIL;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDetailBtn");
            textView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS40S0100000_2(this, 706));
        this.LJJIIJZLJL = false;
        LJIL();
        this.LJJ = (IRoom) this.LJIIL.get("data_room", (String) null);
        InterfaceC1635730sYi interfaceC1635730sYiLJIIIIZZ = C1635900sYz.LJIIIIZZ();
        if (interfaceC1635730sYiLJIIIIZZ != null && (interfaceC1162204ZtGO02 = interfaceC1635730sYiLJIIIIZZ.GO0()) != null && (value = interfaceC1162204ZtGO02.getValue()) != null) {
            privilegeEntranceInfo = value.getPrivilegeEntranceInfo();
        }
        this.LJJIII = privilegeEntranceInfo;
        InterfaceC1635730sYi interfaceC1635730sYiLJIIIIZZ2 = C1635900sYz.LJIIIIZZ();
        if (interfaceC1635730sYiLJIIIIZZ2 != null && (interfaceC1162204ZtGO0 = interfaceC1635730sYiLJIIIIZZ2.GO0()) != null && (observableOnValueChanged = interfaceC1162204ZtGO0.onValueChanged()) != null) {
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            Observable<R> observableCompose = observableOnValueChanged.compose(new C945080aal());
            if (observableCompose != 0 && (disposableSubscribe = observableCompose.subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 321), 169))) != null) {
                RxUtilKt.LIZIZ(disposableSubscribe, this.LJJI);
            }
        }
    }

    @Override // X.InterfaceC21107417c5
    public final void LIZ(C21108917cK<GiftPanelState> c21108917cK) {
        Intrinsics.checkNotNullParameter(c21108917cK, "<this>");
        AFLambdaS458S0000000_43 aFLambdaS458S0000000_43 = AFLambdaS458S0000000_43.get$arr$(29);
        ((ArrayList) c21108917cK.LIZ).add(new C21108817cJ(this, aFLambdaS458S0000000_43));
    }

    @Override // com.bytedance.android.anya.BaseMVIView
    public final boolean LIZLLL(InterfaceC1479650oUy e) {
        Intrinsics.checkNotNullParameter(e, "e");
        if (e instanceof ShowDetail) {
            ShowDetail showDetail = (ShowDetail) e;
            this.LJJIIZ = showDetail.getVisible();
            LJJIIJ(showDetail.getVisible());
            return false;
        }
        return false;
    }

    public final void LJJIIJ(boolean z) {
        if (!z) {
            Disposable disposable = this.LJJIFFI;
            if (disposable != null) {
                disposable.dispose();
            }
            C1438100nPx c1438100nPx = this.LJIJJLI;
            if (c1438100nPx != null) {
                c1438100nPx.LIZLLL();
            }
            if (LJIJJLI().getVisibility() == 0) {
                LJIJJLI().setVisibility(8);
                return;
            }
            return;
        }
        if (LJIJJLI().getVisibility() != 8) {
            return;
        }
        LJIJJLI().setVisibility(0);
    }

    public final void LJJII(Spannable spannable) {
        TextView textView = null;
        View viewInflate = LayoutInflater.from(this.LJII).inflate(R.layout.__res_0x7f0d3c2c, (ViewGroup) null);
        if (C1487180oh7.LIZ()) {
            ViewGroup.LayoutParams layoutParams = viewInflate.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = (int) C06SV.LIZ(this.LJII, 43.0f);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewInflate, layoutParams);
            } else {
                return;
            }
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.f0k);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS17S0200000_3(this, spannable, 37));
            int measuredWidth = LJIJJLI().getMeasuredWidth();
            TextView textView2 = this.LJIILJJIL;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDetailBtn");
            } else {
                textView = textView2;
            }
            C1638160scd.LIZJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, measuredWidth + textView.getPaddingLeft());
        }
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.f0l)).setText(spannable);
        Intrinsics.checkNotNull(viewInflate);
        LJIJI(spannable, viewInflate);
    }

    public final void LJIJJ(final View view) {
        TextView textView = this.LJIILJJIL;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDetailBtn");
            textView = null;
        }
        int measuredWidth = textView.getMeasuredWidth();
        int measuredWidth2 = LJIJJLI().getMeasuredWidth();
        ViewGroup.LayoutParams layoutParams = LJIJJLI().getLayoutParams();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat.setDuration(200L);
        objectAnimatorOfFloat.addUpdateListener(new AUListenerS1S0202000_4(objectAnimatorOfFloat, layoutParams, measuredWidth2, measuredWidth, this, 0));
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.04X1
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                view.setVisibility(8);
            }
        });
        objectAnimatorOfFloat.start();
        TextView textView3 = this.LJIILJJIL;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDetailBtn");
        } else {
            textView2 = textView3;
        }
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(textView2, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat2.setDuration(50L);
        objectAnimatorOfFloat2.setStartDelay(150L);
        objectAnimatorOfFloat2.start();
        List<Animator> list = this.LJJII;
        Intrinsics.checkNotNull(objectAnimatorOfFloat);
        ((ArrayList) list).add(objectAnimatorOfFloat);
        List<Animator> list2 = this.LJJII;
        Intrinsics.checkNotNull(objectAnimatorOfFloat2);
        ((ArrayList) list2).add(objectAnimatorOfFloat2);
    }

    public final void LJJI(int i) {
        String str;
        int level;
        String string;
        Map<String, String> extra;
        IText panelDetail;
        String defaultPattern;
        String strReplace;
        IBaseUseHonor userHonor;
        try {
            IBaseUser currentUser = ((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).getCurrentUser();
            if (i == 2) {
                str = "livesdk_limitedprivilege_entrance_click";
            } else {
                str = "livesdk_limitedprivilege_entrance_show";
            }
            Pair[] pairArr = new Pair[3];
            if (currentUser != null && (userHonor = currentUser.getUserHonor()) != null) {
                level = userHonor.getLevel();
            } else {
                level = 0;
            }
            pairArr[0] = TuplesKt.to("privilege_level", String.valueOf(level));
            pairArr[1] = TuplesKt.to("privilege_from", ProfileManager.VERSION);
            PrivilegeEntranceInfo privilegeEntranceInfo = this.LJJIII;
            if (privilegeEntranceInfo == null || (panelDetail = privilegeEntranceInfo.getPanelDetail()) == null || (defaultPattern = panelDetail.getDefaultPattern()) == null || (strReplace = new Regex("\\{\\d+:image\\}").replace(defaultPattern, "")) == null || (string = StringsKt__StringsKt.trim((CharSequence) strReplace).toString()) == null) {
                TextView textView = this.LJIILJJIL;
                if (textView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mDetailBtn");
                    textView = null;
                }
                CharSequence text = textView.getText();
                Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
                string = StringsKt__StringsKt.trim(text).toString();
            }
            pairArr[2] = TuplesKt.to("entrance_content", string);
            Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
            PrivilegeEntranceInfo privilegeEntranceInfo2 = this.LJJIII;
            if (privilegeEntranceInfo2 != null && (extra = privilegeEntranceInfo2.getExtra()) != null) {
                for (Map.Entry<String, String> entry : extra.entrySet()) {
                    mapMutableMapOf.put(entry.getKey(), entry.getValue());
                }
            }
            C1148580fsz c1148580fsz = new C1148580fsz();
            new C1148680ft9(c1148580fsz.LIZ).LIZIZ(mapMutableMapOf);
            C20936016pX c20936016pX = new C20936016pX();
            c20936016pX.LIZIZ(LogCommon.ROOM);
            c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
            ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
            RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
            ScopeManager.LIZ.getClass();
            Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
            if (objLJFF != null) {
                ((InterfaceC20867216eR) objLJFF).LLIZLLLIL(str, c1148580fsz.LIZIZ, c1148580fsz.LIZ);
                Result.m1866constructorimpl(Unit.INSTANCE);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.gi.pla.bu.di.v3.mvi.gif25", "lentsandcl", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final void LJJIFFI(int i) {
        String panelUrl;
        C21229317vk c21229317vk;
        String panelUrl2;
        PrivilegeEntranceInfo privilegeEntranceInfo;
        int iBW0;
        String string;
        String requestId;
        String logPb;
        Long metaId = null;
        C1649330sue.LJIJI.setValue(null, C1649330sue.LIZ[18], Boolean.TRUE);
        if (this.LJJ == null) {
            return;
        }
        String currentUserId = ((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).getCurrentUserId();
        HashMap map = new HashMap();
        map.put("user_id", currentUserId);
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("privilege_click", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            String str = "";
            if (i != 0) {
                panelUrl2 = i != 1 ? "" : "";
            } else {
                PrivilegeEntranceInfo privilegeEntranceInfo2 = this.LJJIII;
                if (privilegeEntranceInfo2 != null) {
                    panelUrl = privilegeEntranceInfo2.getPanelUrl();
                } else {
                    panelUrl = null;
                }
                if (TextUtils.isEmpty(panelUrl) ? (c21229317vk = this.LJJIIJ) == null || (panelUrl2 = c21229317vk.LIZIZ) == null : (privilegeEntranceInfo = this.LJJIII) == null || (panelUrl2 = privilegeEntranceInfo.getPanelUrl()) == null) {
                }
            }
            Uri.Builder builderBuildUpon = Uri.parse(panelUrl2).buildUpon();
            Intrinsics.checkNotNullExpressionValue(builderBuildUpon, "buildUpon(...)");
            InterfaceC1951207dr interfaceC1951207drLJI = C1635900sYz.LJI();
            if (interfaceC1951207drLJI != null) {
                iBW0 = interfaceC1951207drLJI.bW0();
            } else {
                iBW0 = 0;
            }
            IRoom iRoom = this.LJJ;
            if (iRoom == null || (string = Long.valueOf(iRoom.getId()).toString()) == null) {
                string = "0L";
            }
            Uri.Builder builderAppendQueryParameter = builderBuildUpon.appendQueryParameter("com.ss.android.ugc.live.intent.extra.ROOM_ID", string);
            IRoom iRoom2 = this.LJJ;
            if (iRoom2 == null || (requestId = iRoom2.getRequestId()) == null) {
                requestId = "";
            }
            Uri.Builder builderAppendQueryParameter2 = builderAppendQueryParameter.appendQueryParameter("com.ss.android.ugc.live.intent.extra.REQUEST_ID", requestId);
            InterfaceC1642330sjM interfaceC1642330sjMLJIIIZ = GiftUtilsKt.LJIIIZ();
            if (interfaceC1642330sjMLJIIIZ != null && (logPb = interfaceC1642330sjMLJIIIZ.getLogPb()) != null) {
                str = logPb;
            }
            String string2 = builderAppendQueryParameter2.appendQueryParameter("com.ss.android.ugc.live.intent.extra.LOG_PB", str).appendQueryParameter("user_id", currentUserId).appendQueryParameter("request_page", "privilege_click").build().toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            C1641610siC c1641610siC = new C1641610siC(string2);
            c1641610siC.LIZLLL("url").LIZIZ("live_scene", String.valueOf(iBW0));
            String string3 = c1641610siC.toString();
            LJJI(2);
            InterfaceC1635730sYi interfaceC1635730sYiLJIIIIZZ = C1635900sYz.LJIIIIZZ();
            if (interfaceC1635730sYiLJIIIIZZ != null) {
                PrivilegeEntranceInfo privilegeEntranceInfo3 = this.LJJIII;
                if (privilegeEntranceInfo3 != null) {
                    metaId = privilegeEntranceInfo3.getMetaId();
                }
                interfaceC1635730sYiLJIIIIZZ.Wa1(metaId);
            }
            ((InterfaceC824070WEg) C1486800ogV.LIZ(InterfaceC824070WEg.class)).S(this.LJII, string3);
            Disposable disposable = this.LJJIFFI;
            if (disposable != null && !disposable.isDisposed()) {
                Disposable disposable2 = this.LJJIFFI;
                if (disposable2 != null) {
                    disposable2.dispose();
                }
                C1438100nPx c1438100nPx = this.LJIJJLI;
                if (c1438100nPx != null) {
                    c1438100nPx.LIZLLL();
                    return;
                }
                return;
            }
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LIZIZ(C21111217ch c21111217ch, MVIState mVIState) {
        GiftDetailViewState state = (GiftDetailViewState) mVIState;
        Intrinsics.checkNotNullParameter(c21111217ch, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        InterfaceC21118517ds<GiftDetailViewState, Boolean> needShowTopDetail = state.getNeedShowTopDetail();
        Object objLIZ = c21111217ch.LIZJ.LIZ(needShowTopDetail);
        if (objLIZ != null) {
            c21111217ch.LIZIZ.LIZ.invoke(needShowTopDetail);
            boolean zBooleanValue = ((Boolean) objLIZ).booleanValue();
            this.LJJIIZ = zBooleanValue;
            LJJIIJ(zBooleanValue);
        }
    }

    public final void LJIJI(final Spannable spannable, View view) {
        if (!this.LIZ) {
            return;
        }
        C1438100nPx c1438100nPx = new C1438100nPx(this.LJII);
        c1438100nPx.d = view;
        c1438100nPx.e = 0;
        c1438100nPx.f6901m = 3L;
        c1438100nPx.o = 2;
        c1438100nPx.l = true;
        c1438100nPx.x = new InterfaceC1438110nPy() { // from class: X.06yd
            @Override // X.InterfaceC1438110nPy
            public final void LIZ(C1438100nPx c1438100nPx2, View view2) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS17S0200000_3(this.LIZ, spannable, 38));
            }
        };
        c1438100nPx.LIZ();
        if (this.LJJIIZ) {
            c1438100nPx.a.setAnimationStyle(R.style.__res_0x7f120c83);
            ConstraintLayout constraintLayout = this.LJIIZILJ;
            if (constraintLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDetailBtnContainer");
                constraintLayout = null;
            }
            c1438100nPx.LJIIIIZZ(constraintLayout, 0, 2, 0, 0);
            LJJ(spannable, "show");
        }
        this.LJIJJLI = c1438100nPx;
        if (!((Boolean) C1643510slG.LJFF.getValue(null, C1643510slG.LIZ[4])).booleanValue()) {
            this.LJJIFFI = Single.timer(PageSessionHandleDelay.DEFAULT, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS887S0100000_3(this, 767), 169));
        }
    }

    public final void LJJ(Spannable spannable, String str) {
        int level;
        Map<String, String> extra;
        HashMap map = new HashMap();
        IBaseUser currentUser = ((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).getCurrentUser();
        map.put("user_id", currentUser.getIdString());
        map.put("action_type", str);
        IBaseUseHonor userHonor = currentUser.getUserHonor();
        if (userHonor != null) {
            level = userHonor.getLevel();
        } else {
            level = 0;
        }
        map.put("privilege_level", String.valueOf(level));
        map.put("bubble_content", spannable.toString());
        PrivilegeEntranceInfo privilegeEntranceInfo = this.LJJIII;
        if (privilegeEntranceInfo != null && (extra = privilegeEntranceInfo.getExtra()) != null) {
            for (Map.Entry<String, String> entry : extra.entrySet()) {
                map.put(entry.getKey(), entry.getValue());
            }
        }
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_gift_top_bubble", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public final void LJJIII(IText iText, final IText iText2) {
        C966470b9G lightInfo;
        IImageModel iImageModel;
        List<String> urls;
        long j;
        if (iText == null) {
            if (iText2 == null) {
                return;
            }
            FrameLayout frameLayoutLJIJJLI = LJIJJLI();
            RunnableC21228617vd runnableC21228617vd = new RunnableC21228617vd(iText2, this);
            if (PadConfigUtils.LIZJ()) {
                j = 2000;
            } else {
                j = 50;
            }
            TimonTransmit.android_view_View_postDelayed(frameLayoutLJIJJLI, runnableC21228617vd, j);
        } else {
            ((InterfaceC1639050se4) C658270Pl8.LIZ(InterfaceC1639050se4.class)).Oy0(iText, RevRenderConfig.SyncDecodeContext, new InterfaceC1615550s2A() { // from class: X.17vZ
                @Override // X.InterfaceC1615550s2A
                public final void LIZ(IImageModel image) {
                    Intrinsics.checkNotNullParameter(image, "image");
                }

                @Override // X.InterfaceC1615550s2A
                public final void LIZIZ(Spannable spannable, C1615560s2B info) {
                    long j2;
                    Intrinsics.checkNotNullParameter(spannable, "spannable");
                    Intrinsics.checkNotNullParameter(info, "info");
                    TextView textView = this.LJIILJJIL;
                    if (textView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mDetailBtn");
                        textView = null;
                    }
                    textView.setText(spannable);
                    GiftMVIDetailView giftMVIDetailView = this;
                    IText iText3 = iText2;
                    if (iText3 != null) {
                        FrameLayout frameLayoutLJIJJLI2 = giftMVIDetailView.LJIJJLI();
                        RunnableC21228617vd runnableC21228617vd2 = new RunnableC21228617vd(iText3, giftMVIDetailView);
                        if (PadConfigUtils.LIZJ()) {
                            j2 = 2000;
                        } else {
                            j2 = 50;
                        }
                        TimonTransmit.android_view_View_postDelayed(frameLayoutLJIJJLI2, runnableC21228617vd2, j2);
                        return;
                    }
                    giftMVIDetailView.getClass();
                }
            });
        }
        if (!this.LJJIIJZLJL) {
            this.LJJIIJZLJL = true;
            LJJI(1);
        }
        PrivilegeEntranceInfo privilegeEntranceInfo = this.LJJIII;
        TextView textView = null;
        if (privilegeEntranceInfo != null) {
            lightInfo = privilegeEntranceInfo.getLightInfo();
        } else {
            lightInfo = null;
        }
        PrivilegeEntranceInfo privilegeEntranceInfo2 = this.LJJIII;
        if (privilegeEntranceInfo2 != null && privilegeEntranceInfo2.getAwardTips() != null) {
            TextView textView2 = this.LJIILL;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAwardDetailBtn");
                textView2 = null;
            }
            if (textView2.getVisibility() == 0) {
                TextView textView3 = this.LJIILJJIL;
                if (textView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mDetailBtn");
                } else {
                    textView = textView3;
                }
                textView.setAlpha(0.0f);
                this.LJJI.add(Single.timer(1700L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 322), 169)));
                return;
            }
        }
        if (lightInfo == null || !lightInfo.LIZ || (iImageModel = lightInfo.LIZIZ) == null || (urls = iImageModel.getUrls()) == null || urls.size() <= 0) {
            return;
        }
        this.LJJI.add(Single.timer(100L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS516S0200000_43(this, lightInfo, 75), 169)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GiftMVIDetailView(Context context, ViewGroup containerView, DataCenter dataCenter) {
        super(context, containerView);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.LJIIL = dataCenter;
        this.LJIILIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS874S0100000_43(this, 56));
        Interpolator interpolatorCreate = PathInterpolatorCompat.create(0.65f, 0.0f, 0.35f, 1.0f);
        Intrinsics.checkNotNullExpressionValue(interpolatorCreate, "create(...)");
        this.LJIL = interpolatorCreate;
        this.LJJI = new CompositeDisposable();
        this.LJJII = new ArrayList();
        this.LJJIIZ = true;
    }
}
