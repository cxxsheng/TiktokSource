package com.bytedance.android.livesdk.interactivity.comment.newinput;

import X.AbstractC1581920r9v;
import X.AbstractC1582200rAN;
import X.C0C7H;
import X.C0WW3;
import X.C1483580obJ;
import X.C1575350qzK;
import X.C1575360qzL;
import X.C1575450qzU;
import X.C1576230r0k;
import X.C1577110r2A;
import X.C1577820r3J;
import X.C1578250r40;
import X.C1581520r9H;
import X.C1581770r9g;
import X.C1581820r9l;
import X.C1582230rAQ;
import X.C1582350rAc;
import X.C1582450rAm;
import X.C1582560rAx;
import X.C1582720rBD;
import X.C1582730rBE;
import X.C1582920rBX;
import X.C1583200rBz;
import X.C1584180rDZ;
import X.C1584190rDa;
import X.C1585050rEy;
import X.C1591070rOg;
import X.C1621630sBy;
import X.C1635900sYz;
import X.C21244117y8;
import X.C944170aZI;
import X.InterfaceC1162204Zt;
import X.InterfaceC1575990r0M;
import X.InterfaceC1582240rAR;
import X.InterfaceC1582650rB6;
import X.InterfaceC1582660rB7;
import X.InterfaceC1584170rDY;
import X.InterfaceC1635730sYi;
import X.ViewOnClickListenerC1575330qzI;
import Y.ACListenerS69S0100000_32;
import Y.AConsumerS119S0100000_32;
import Y.AUListenerS225S0200000_32;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.common.keyboard.KeyBoardObservable;
import com.bytedance.android.live.common.keyboard.LiveKeyBoardObservable;
import com.bytedance.android.live.common.keyboard.MeasureLinearLayout;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.AnimatorUtilsKt;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.profit.privilege.model.danmu.ITabItem;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.SecretChatApi;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.model.GetSecretChatMsgResponse;
import com.bytedance.android.livesdk.interactivity.api.comment.event.DefaultLandingPanel;
import com.bytedance.android.livesdk.interactivity.api.comment.plugin.CommentBusinessType;
import com.bytedance.android.livesdk.interactivity.api.comment.plugin.CommentContentType;
import com.bytedance.android.livesdk.interactivity.api.comment.plugin.CommentFlowContext;
import com.bytedance.android.livesdk.interactivity.api.comment.plugin.CommentInputConfig;
import com.bytedance.android.livesdk.interactivity.api.comment.plugin.CommentScene;
import com.bytedance.android.livesdk.interactivity.api.input.AbsLiveInputSecondaryFragment;
import com.bytedance.android.livesdk.interactivity.api.input.InputDialogFragmentSwitchType;
import com.bytedance.android.livesdk.interactivity.api.monitorV2.business.InputValueNode;
import com.bytedance.android.livesdk.interactivity.api.quickcomment.IQuickCommentShowWord;
import com.bytedance.android.livesdk.interactivity.comment.frequentchat.util.FrequentChatABHelper;
import com.bytedance.android.livesdk.interactivity.comment.highlight.GetHighlightResponse;
import com.bytedance.android.livesdk.interactivity.comment.highlight.MarkHighlightApi;
import com.bytedance.android.livesdk.interactivity.comment.mention.MentionSectionController;
import com.bytedance.android.livesdk.interactivity.comment.newinput.LivePortraitInputDialogV3;
import com.bytedance.android.livesdk.interactivity.comment.newinput.framework.InputFunctionEnum;
import com.bytedance.android.livesdk.interactivity.comment.newinput.framework.InputPanelSectionContainer;
import com.bytedance.android.livesdk.interactivity.comment.newinput.framework.InputSectionType;
import com.bytedance.android.livesdk.interactivity.comment.newinput.framework.LiveInputDialogV3;
import com.bytedance.android.livesdk.interactivity.comment.newinput.provider.ContentSectionProvider;
import com.bytedance.android.livesdk.interactivity.comment.newinput.provider.DanmakuSectionProvider;
import com.bytedance.android.livesdk.interactivity.comment.newinput.provider.FrequentCommentSectionProvider;
import com.bytedance.android.livesdk.interactivity.comment.newinput.provider.InteractivityShareSectionProvider;
import com.bytedance.android.livesdk.interactivity.comment.newinput.view.HighlightPreviewDialog;
import com.bytedance.android.livesdk.interactivity.common.InterceptLinearLayout;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdk.user.LiveEmptyObserver;
import com.bytedance.android.livesdk.user.LiveInteractFunction;
import com.bytedance.android.livesdk.user.MiddlewareLoginParams;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashSet;
import java.util.LinkedList;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS369S0000000_15;
import kotlin.jvm.internal.ALambdaS151S0400000_32;
import kotlin.jvm.internal.ALambdaS505S0200000_32;
import kotlin.jvm.internal.ALambdaS557S0200000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONException;

/* loaded from: classes27.dex */
public final class LivePortraitInputDialogV3 extends LiveInputDialogV3 implements Observer<KVData> {
    public static final C1576230r0k Companion = new C1576230r0k();
    public InterceptLinearLayout baseFunctionContainer;
    public InputPanelSectionContainer bottomSectionContainer;
    public InputPanelSectionContainer contentSectionContainer;
    public InputPanelSectionContainer controlSectionContainer;
    public ValueAnimator dialogHeightAnimator;
    public FrameLayout fragmentContainer;
    public FrameLayout pageContainer;
    public InputPanelSectionContainer quickCommentSectionContainer;
    public boolean secondPageShowing;
    public InputPanelSectionContainer secretChatSectionContainer;
    public InputPanelSectionContainer sendSectionContainer;
    public InputPanelSectionContainer shadowSectionContainer;
    public InputPanelSectionContainer wordAssociateSectionContainer;
    public final long DELAY_TIME_100 = 100;
    public final long DELAY_TIME_200 = 200;
    public InputSectionType bottomLastSectionType = InputSectionType.NONE;
    public final boolean keyboardOptEnable = getKeyboardOptConfig().LIZIZ();

    @Override // com.bytedance.android.livesdk.interactivity.comment.newinput.framework.LiveInputDialogV3
    public int getLayoutId() {
        return R.layout.__res_0x7f0d3bb9;
    }

    @Override // com.bytedance.android.livesdk.interactivity.comment.newinput.framework.LiveInputDialogV3
    public void hideSoftKeyBoard() {
        EditText editText;
        InputPanelSectionContainer inputPanelSectionContainer;
        AbstractC1582200rAN inputPanelBridges = getInputPanelBridges();
        if (inputPanelBridges != null && (editText = inputPanelBridges.LJIIIZ) != null && (inputPanelSectionContainer = this.bottomSectionContainer) != null) {
            InputPanelSectionContainer.LJ(inputPanelSectionContainer, InputSectionType.NONE, editText, false, 4);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() throws NoSuchMethodException, SecurityException {
        MeasureLinearLayout rootView;
        KeyBoardObservable keyBoardObservable;
        super.onPause();
        InputPanelSectionContainer inputPanelSectionContainer = this.bottomSectionContainer;
        if (inputPanelSectionContainer != null && (rootView = getRootView()) != null && (keyBoardObservable = rootView.getKeyBoardObservable()) != null) {
            keyBoardObservable.unRegister(inputPanelSectionContainer);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        ValueAnimator valueAnimator = this.dialogHeightAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        RxBus.LIZJ().LIZ(new C1483580obJ(0, false));
        DataCenter innerDataCenter = getInnerDataCenter();
        if (innerDataCenter != null) {
            innerDataCenter.removeObserver(this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x00bb  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onResume() throws java.lang.NoSuchMethodException, java.lang.SecurityException {
        /*
            Method dump skipped, instructions count: 261
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.comment.newinput.LivePortraitInputDialogV3.onResume():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00e6  */
    @Override // com.bytedance.android.livesdk.interactivity.comment.newinput.framework.LiveInputDialogV3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void sendLiveInputEvent() {
        /*
            Method dump skipped, instructions count: 301
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.comment.newinput.LivePortraitInputDialogV3.sendLiveInputEvent():void");
    }

    @Override // androidx.lifecycle.Observer
    public void onChanged(KVData kVData) {
        if (kVData != null && TextUtils.equals(kVData.getKey(), "live_common_input_dialog_dismiss")) {
            dismissInputDialog();
        }
    }

    @Override // com.bytedance.android.livesdk.interactivity.comment.newinput.framework.LiveInputDialogV3
    public void findViewByIds(ViewGroup layout) {
        MeasureLinearLayout rootView;
        Intrinsics.checkNotNullParameter(layout, "layout");
        this.pageContainer = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(layout, R.id.ozw);
        setRootView((MeasureLinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(layout, R.id.root_view));
        if (this.keyboardOptEnable && (rootView = getRootView()) != null) {
            rootView.setKeyBoardObservable(new LiveKeyBoardObservable(getKeyboardCheckDuration(), rootView, getEnableTargetCheck(), C1578250r40.LIZ.LJI));
        }
        this.shadowSectionContainer = (InputPanelSectionContainer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(layout, R.id.lx_);
        this.secretChatSectionContainer = (InputPanelSectionContainer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(layout, R.id.lx9);
        this.wordAssociateSectionContainer = (InputPanelSectionContainer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(layout, R.id.lx7);
        this.contentSectionContainer = (InputPanelSectionContainer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(layout, R.id.lx4);
        this.controlSectionContainer = (InputPanelSectionContainer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(layout, R.id.lx5);
        this.bottomSectionContainer = (InputPanelSectionContainer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(layout, R.id.lx2);
        this.sendSectionContainer = (InputPanelSectionContainer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(layout, R.id.lx__res_0x7f0a509f);
        this.fragmentContainer = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(layout, R.id.hkp);
        this.baseFunctionContainer = (InterceptLinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(layout, R.id.bp8);
        this.quickCommentSectionContainer = (InputPanelSectionContainer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(layout, R.id.lx8);
        InputPanelSectionContainer inputPanelSectionContainer = this.shadowSectionContainer;
        if (inputPanelSectionContainer != null) {
            getContainerList().add(inputPanelSectionContainer);
        }
        InputPanelSectionContainer inputPanelSectionContainer2 = this.shadowSectionContainer;
        if (inputPanelSectionContainer2 != null) {
            getContainerList().add(inputPanelSectionContainer2);
        }
        InputPanelSectionContainer inputPanelSectionContainer3 = this.wordAssociateSectionContainer;
        if (inputPanelSectionContainer3 != null) {
            getContainerList().add(inputPanelSectionContainer3);
        }
        InputPanelSectionContainer inputPanelSectionContainer4 = this.contentSectionContainer;
        if (inputPanelSectionContainer4 != null) {
            getContainerList().add(inputPanelSectionContainer4);
        }
        InputPanelSectionContainer inputPanelSectionContainer5 = this.controlSectionContainer;
        if (inputPanelSectionContainer5 != null) {
            getContainerList().add(inputPanelSectionContainer5);
        }
        InputPanelSectionContainer inputPanelSectionContainer6 = this.bottomSectionContainer;
        if (inputPanelSectionContainer6 != null) {
            getContainerList().add(inputPanelSectionContainer6);
        }
        InputPanelSectionContainer inputPanelSectionContainer7 = this.sendSectionContainer;
        if (inputPanelSectionContainer7 != null) {
            getContainerList().add(inputPanelSectionContainer7);
        }
        InputPanelSectionContainer inputPanelSectionContainer8 = this.quickCommentSectionContainer;
        if (inputPanelSectionContainer8 != null) {
            getContainerList().add(inputPanelSectionContainer8);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.livesdk.interactivity.comment.newinput.framework.LiveInputDialogV3
    public void initFramework(ViewGroup layout) {
        CommentScene commentScene;
        Integer num;
        InputPanelSectionContainer inputPanelSectionContainer;
        IRoom iRoomMiddlewareRoom;
        CommentInputConfig.State state;
        C1575360qzL c1575360qzL;
        String str;
        CommentInputConfig commentInputConfig;
        InputPanelSectionContainer inputPanelSectionContainer2;
        InputPanelSectionContainer inputPanelSectionContainer3;
        InputPanelSectionContainer inputPanelSectionContainer4;
        C1575360qzL c1575360qzL2;
        LinkedList<IQuickCommentShowWord> linkedList;
        InputPanelSectionContainer inputPanelSectionContainer5;
        InputPanelSectionContainer inputPanelSectionContainer6;
        Intrinsics.checkNotNullParameter(layout, "layout");
        ContentSectionProvider contentSectionProvider = new ContentSectionProvider();
        C1582730rBE c1582730rBE = new C1582730rBE();
        C1581520r9H c1581520r9H = new C1581520r9H();
        DanmakuSectionProvider danmakuSectionProvider = new DanmakuSectionProvider();
        InterfaceC1582650rB6<AbstractC1581920r9v, Object> interfaceC1582650rB6 = new InterfaceC1582650rB6<AbstractC1581920r9v, Object>() { // from class: X.0r9I
            public final InputSectionType LIZ = InputSectionType.EMPTY;

            @Override // X.InterfaceC1582650rB6
            public final void LIZ() {
            }

            @Override // X.InterfaceC1582650rB6
            public final AbstractC1581920r9v LIZJ() {
                return null;
            }

            @Override // X.InterfaceC1582650rB6
            public final void LIZLLL() {
            }

            @Override // X.InterfaceC1582650rB6
            public final void LJ() {
            }

            @Override // X.InterfaceC1582650rB6
            public final void LJFF() {
            }

            @Override // X.InterfaceC1582650rB6
            public final void LJI(boolean z) {
            }

            @Override // X.InterfaceC1582650rB6
            public final InputSectionType LIZIZ() {
                return this.LIZ;
            }

            @Override // X.InterfaceC1582650rB6
            public final View LJII(AbstractC1582200rAN panelBridge) {
                Intrinsics.checkNotNullParameter(panelBridge, "panelBridge");
                FragmentActivity fragmentActivityLJJIJIIJIL = panelBridge.LJJIJIIJIL();
                if (fragmentActivityLJJIJIIJIL == null) {
                    return null;
                }
                return LayoutInflater.from(fragmentActivityLJJIJIIJIL).inflate(R.layout.__res_0x7f0d425f, (ViewGroup) null);
            }
        };
        C1584180rDZ c1584180rDZ = new C1584180rDZ();
        C1584190rDa c1584190rDa = new C1584190rDa();
        C1582920rBX c1582920rBX = new C1582920rBX();
        C1582450rAm c1582450rAm = new C1582450rAm();
        InteractivityShareSectionProvider interactivityShareSectionProvider = new InteractivityShareSectionProvider();
        FrequentCommentSectionProvider frequentCommentSectionProvider = new FrequentCommentSectionProvider();
        C1582720rBD c1582720rBD = new C1582720rBD(getInnerDataCenter(), this);
        C1581820r9l c1581820r9l = new C1581820r9l();
        C1582230rAQ c1582230rAQ = new C1582230rAQ();
        InterfaceC1582650rB6<C1581770r9g, Object> interfaceC1582650rB62 = new InterfaceC1582650rB6<C1581770r9g, Object>() { // from class: X.0r9h
            public final InputSectionType LIZ = InputSectionType.SECRET_CHAT;
            public AbstractC1582200rAN LIZIZ;
            public C1581770r9g LIZJ;

            @Override // X.InterfaceC1582650rB6
            public final void LIZ() {
            }

            @Override // X.InterfaceC1582650rB6
            public final void LJ() {
            }

            @Override // X.InterfaceC1582650rB6
            public final void LJFF() {
            }

            @Override // X.InterfaceC1582650rB6
            public final void LJI(boolean z) {
            }

            @Override // X.InterfaceC1582650rB6
            public final InputSectionType LIZIZ() {
                return this.LIZ;
            }

            @Override // X.InterfaceC1582650rB6
            public final AbstractC1581920r9v LIZJ() {
                return this.LIZJ;
            }

            @Override // X.InterfaceC1582650rB6
            public final void LIZLLL() {
                Disposable disposable;
                C1581770r9g c1581770r9g = this.LIZJ;
                if (c1581770r9g != null && (disposable = c1581770r9g.g) != null) {
                    disposable.dispose();
                }
            }

            @Override // X.InterfaceC1582650rB6
            public final View LJII(AbstractC1582200rAN panelBridge) {
                Long lValueOf;
                Long lValueOf2;
                Observable<C941030aUE<GetSecretChatMsgResponse>> historySecretChat;
                Observable<C941030aUE<GetSecretChatMsgResponse>> observableSubscribeOn;
                Observable<C941030aUE<GetSecretChatMsgResponse>> observableObserveOn;
                String idString;
                Context contextLJJIJL;
                String nickName;
                TextView textView;
                IImageModel avatarThumb;
                Intrinsics.checkNotNullParameter(panelBridge, "panelBridge");
                FragmentActivity fragmentActivityLJJIJIIJIL = panelBridge.LJJIJIIJIL();
                Disposable disposableSubscribe = null;
                if (fragmentActivityLJJIJIIJIL == null) {
                    return null;
                }
                this.LIZIZ = panelBridge;
                View viewInflate = LayoutInflater.from(fragmentActivityLJJIJIIJIL).inflate(R.layout.__res_0x7f0d42dc, (ViewGroup) null);
                Intrinsics.checkNotNull(viewInflate);
                C1581770r9g c1581770r9g = new C1581770r9g(this, viewInflate, panelBridge);
                c1581770r9g.c = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1581770r9g.a, R.id.user_avatar);
                c1581770r9g.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1581770r9g.a, R.id.user_name);
                IBaseUser iBaseUser = c1581770r9g.f;
                if (iBaseUser != null && (avatarThumb = iBaseUser.getAvatarThumb()) != null) {
                    ImageUtil.LJ(c1581770r9g.c, avatarThumb, 0);
                }
                IBaseUser iBaseUser2 = c1581770r9g.f;
                if (iBaseUser2 != null && (nickName = iBaseUser2.getNickName()) != null && (textView = c1581770r9g.d) != null) {
                    textView.setText(nickName);
                }
                RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1581770r9g.a, R.id.history_secret_chat);
                c1581770r9g.e = recyclerView;
                if (recyclerView != null) {
                    recyclerView.setAdapter(c1581770r9g.h);
                }
                RecyclerView recyclerView2 = c1581770r9g.e;
                if (recyclerView2 != null) {
                    AbstractC1582200rAN abstractC1582200rAN = c1581770r9g.j.LIZIZ;
                    if (abstractC1582200rAN != null) {
                        contextLJJIJL = abstractC1582200rAN.LJJIJL();
                    } else {
                        contextLJJIJL = null;
                    }
                    LinearLayoutManager linearLayoutManager = new LinearLayoutManager(contextLJJIJL, 1, false);
                    linearLayoutManager.setStackFromEnd(true);
                    recyclerView2.setLayoutManager(linearLayoutManager);
                }
                if (!c1581770r9g.i.booleanValue()) {
                    RecyclerView recyclerView3 = c1581770r9g.e;
                    if (recyclerView3 != null) {
                        recyclerView3.setVerticalFadingEdgeEnabled(false);
                    }
                    RecyclerView recyclerView4 = c1581770r9g.e;
                    if (recyclerView4 != null) {
                        recyclerView4.setHorizontalFadingEdgeEnabled(false);
                    }
                }
                RecyclerView recyclerView5 = c1581770r9g.e;
                if (recyclerView5 != null) {
                    recyclerView5.addItemDecoration(new C1472090oIm(1, C1621630sBy.LIZJ(6.0f), true));
                }
                AbstractC1582200rAN abstractC1582200rAN2 = c1581770r9g.j.LIZIZ;
                if (abstractC1582200rAN2 != null) {
                    lValueOf = Long.valueOf(abstractC1582200rAN2.LJJJJIZL());
                } else {
                    lValueOf = null;
                }
                IBaseUser iBaseUser3 = c1581770r9g.f;
                if (iBaseUser3 != null && (idString = iBaseUser3.getIdString()) != null) {
                    lValueOf2 = Long.valueOf(Long.parseLong(idString));
                } else {
                    lValueOf2 = null;
                }
                SecretChatApi.LIZ.getClass();
                SecretChatApi secretChatApi = (SecretChatApi) LiveClient.get().getService(SecretChatApi.class);
                if (secretChatApi != null && (historySecretChat = secretChatApi.getHistorySecretChat(lValueOf, lValueOf2)) != null && (observableSubscribeOn = historySecretChat.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null) {
                    disposableSubscribe = observableObserveOn.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(c1581770r9g, 700), 310), new AConsumerS119S0100000_32((Function1) AFLambdaS369S0000000_15.get$arr$(136), 310));
                }
                c1581770r9g.g = disposableSubscribe;
                this.LIZJ = c1581770r9g;
                return viewInflate;
            }
        };
        InterfaceC1582650rB6<C1585050rEy, Object> interfaceC1582650rB63 = new InterfaceC1582650rB6<C1585050rEy, Object>() { // from class: X.0rEw
            public AbstractC1582200rAN LIZ;
            public C1585050rEy LIZIZ;
            public View LIZJ;

            @Override // X.InterfaceC1582650rB6
            public final void LJFF() {
            }

            @Override // X.InterfaceC1582650rB6
            public final void LJI(boolean z) {
            }

            @Override // X.InterfaceC1582650rB6
            public final InputSectionType LIZIZ() {
                return InputSectionType.MARK_HIGHLIGHT;
            }

            @Override // X.InterfaceC1582650rB6
            public final AbstractC1581920r9v LIZJ() {
                return this.LIZIZ;
            }

            @Override // X.InterfaceC1582650rB6
            public final void LIZ() {
                C1585050rEy c1585050rEy = this.LIZIZ;
                if (c1585050rEy != null) {
                    HighlightPreviewDialog highlightPreviewDialog = c1585050rEy.q;
                    if (highlightPreviewDialog != null) {
                        highlightPreviewDialog.dismissAllowingStateLoss();
                    }
                    c1585050rEy.q = null;
                    Disposable disposable = c1585050rEy.o;
                    if (disposable != null) {
                        disposable.dispose();
                    }
                    C0HR4.LIZ(c1585050rEy.f3464t);
                    c1585050rEy.LJIIIZ(false);
                }
            }

            @Override // X.InterfaceC1582650rB6
            public final void LJ() {
                View view = this.LIZJ;
                if (view != null) {
                    AbstractC1582200rAN abstractC1582200rAN = this.LIZ;
                    int iLJJJIL = 0;
                    if (abstractC1582200rAN != null && abstractC1582200rAN.LJJJIL() == 0) {
                        int i = InputPanelSectionContainer.f6609m;
                        iLJJJIL = InputPanelSectionContainer.f6609m;
                    } else {
                        AbstractC1582200rAN abstractC1582200rAN2 = this.LIZ;
                        if (abstractC1582200rAN2 != null) {
                            iLJJJIL = abstractC1582200rAN2.LJJJIL();
                        }
                    }
                    LayoutParamExtensionsKt.LJIIJ(view, iLJJJIL);
                }
            }

            @Override // X.InterfaceC1582650rB6
            public final void LIZLLL() {
                C1585050rEy c1585050rEy = this.LIZIZ;
                if (c1585050rEy != null) {
                    HighlightPreviewDialog highlightPreviewDialog = c1585050rEy.q;
                    if (highlightPreviewDialog != null) {
                        highlightPreviewDialog.dismissAllowingStateLoss();
                    }
                    c1585050rEy.q = null;
                    c1585050rEy.LJIIIZ(false);
                    C0HR4.LIZ(c1585050rEy.f3464t);
                    Disposable disposable = c1585050rEy.n;
                    if (disposable != null) {
                        disposable.dispose();
                    }
                    c1585050rEy.n = null;
                    Disposable disposable2 = c1585050rEy.o;
                    if (disposable2 != null) {
                        disposable2.dispose();
                    }
                    c1585050rEy.o = null;
                    c1585050rEy.p.dispose();
                    c1585050rEy.j.clearAnimation();
                }
            }

            @Override // X.InterfaceC1582650rB6
            public final View LJII(AbstractC1582200rAN panelBridge) {
                Observable<C941030aUE<GetHighlightResponse>> highlightData;
                Observable<C941030aUE<GetHighlightResponse>> observableSubscribeOn;
                Observable<C941030aUE<GetHighlightResponse>> observableObserveOn;
                Intrinsics.checkNotNullParameter(panelBridge, "panelBridge");
                FragmentActivity fragmentActivityLJJIJIIJIL = panelBridge.LJJIJIIJIL();
                Disposable disposableSubscribe = null;
                if (fragmentActivityLJJIJIIJIL == null) {
                    return null;
                }
                this.LIZ = panelBridge;
                View viewInflate = LayoutInflater.from(fragmentActivityLJJIJIIJIL).inflate(R.layout.__res_0x7f0d4262, (ViewGroup) null);
                this.LIZJ = viewInflate;
                Intrinsics.checkNotNull(viewInflate);
                C1585050rEy c1585050rEy = new C1585050rEy(viewInflate, panelBridge);
                c1585050rEy.f.setAdapter(c1585050rEy.f3463m);
                c1585050rEy.f.addItemDecoration(new RecyclerView.ItemDecoration(UtilityKotlinExtentionsKt.LJIIJ(8)) { // from class: X.05TX
                    public final int a;

                    {
                        this.a = i;
                    }

                    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                    public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state2) {
                        Intrinsics.checkNotNullParameter(outRect, "outRect");
                        Intrinsics.checkNotNullParameter(view, "view");
                        Intrinsics.checkNotNullParameter(parent, "parent");
                        Intrinsics.checkNotNullParameter(state2, "state");
                        int childAdapterPosition = parent.getChildAdapterPosition(view);
                        int itemCount = state2.getItemCount();
                        if (childAdapterPosition == 0) {
                            outRect.left = UtilityKotlinExtentionsKt.LJIIJ(16);
                        } else {
                            outRect.left = this.a;
                        }
                        if (childAdapterPosition == itemCount - 1) {
                            outRect.right = UtilityKotlinExtentionsKt.LJIIJ(16);
                        }
                    }
                });
                RecyclerView recyclerView = c1585050rEy.f;
                recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 0, false));
                c1585050rEy.LJIIJ(c1585050rEy.d);
                long jLJJJJIZL = c1585050rEy.c.LJJJJIZL();
                long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                MarkHighlightApi.LIZ.getClass();
                MarkHighlightApi markHighlightApi = (MarkHighlightApi) LiveClient.get().getService(MarkHighlightApi.class);
                if (markHighlightApi != null && (highlightData = markHighlightApi.getHighlightData(jLJJJJIZL, jCurrentTimeMillis)) != null && (observableSubscribeOn = highlightData.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null) {
                    disposableSubscribe = observableObserveOn.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(c1585050rEy, 698), 312), new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(c1585050rEy, 699), 312));
                }
                c1585050rEy.n = disposableSubscribe;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1585050rEy.l, new ACListenerS69S0100000_32(c1585050rEy, 16));
                this.LIZIZ = c1585050rEy;
                return this.LIZJ;
            }
        };
        C1583200rBz c1583200rBz = new C1583200rBz();
        HashSet hashSet = new HashSet();
        InputSectionType inputSectionType = InputSectionType.SHADOW;
        hashSet.add(inputSectionType);
        InputPanelSectionContainer inputPanelSectionContainer7 = this.shadowSectionContainer;
        if (inputPanelSectionContainer7 != null) {
            inputPanelSectionContainer7.setSupportSections(hashSet);
        }
        InputPanelSectionContainer inputPanelSectionContainer8 = this.secretChatSectionContainer;
        if (inputPanelSectionContainer8 != null) {
            inputPanelSectionContainer8.setSupportSections(SetsKt__SetsJVMKt.setOf(InputSectionType.SECRET_CHAT));
        }
        HashSet hashSet2 = new HashSet();
        InputSectionType inputSectionType2 = InputSectionType.WORD_ASSOCIATE;
        hashSet2.add(inputSectionType2);
        InputSectionType inputSectionType3 = InputSectionType.DANMAKU;
        hashSet2.add(inputSectionType3);
        hashSet2.add(InputSectionType.MENTION);
        InputPanelSectionContainer inputPanelSectionContainer9 = this.wordAssociateSectionContainer;
        if (inputPanelSectionContainer9 != null) {
            inputPanelSectionContainer9.setSupportSections(hashSet2);
        }
        HashSet hashSet3 = new HashSet();
        InputSectionType inputSectionType4 = InputSectionType.CONTENT;
        hashSet3.add(inputSectionType4);
        InputSectionType inputSectionType5 = InputSectionType.EMPTY;
        hashSet3.add(inputSectionType5);
        InputPanelSectionContainer inputPanelSectionContainer10 = this.contentSectionContainer;
        if (inputPanelSectionContainer10 != null) {
            inputPanelSectionContainer10.setSupportSections(hashSet3);
        }
        HashSet hashSet4 = new HashSet();
        InputSectionType inputSectionType6 = InputSectionType.CONTROL_PORTRAIT;
        hashSet4.add(inputSectionType6);
        hashSet4.add(inputSectionType3);
        hashSet4.add(inputSectionType5);
        InputPanelSectionContainer inputPanelSectionContainer11 = this.controlSectionContainer;
        if (inputPanelSectionContainer11 != null) {
            inputPanelSectionContainer11.setSupportSections(hashSet4);
        }
        HashSet hashSet5 = new HashSet();
        hashSet5.add(InputSectionType.EMOJI);
        hashSet5.add(InputSectionType.KEYBOARD);
        hashSet5.add(InputSectionType.AUDIO);
        hashSet5.add(InputSectionType.AUDIO2TEXT);
        hashSet5.add(InputSectionType.AUDIO_COMPOSE);
        hashSet5.add(InputSectionType.VIDEO);
        hashSet5.add(InputSectionType.INTERACTIVITY_SHARE);
        hashSet5.add(InputSectionType.FREQUENT_CHAT);
        hashSet5.add(InputSectionType.MARK_HIGHLIGHT);
        InputPanelSectionContainer inputPanelSectionContainer12 = this.bottomSectionContainer;
        if (inputPanelSectionContainer12 != null) {
            inputPanelSectionContainer12.setSupportSections(hashSet5);
        }
        HashSet hashSet6 = new HashSet();
        InputSectionType inputSectionType7 = InputSectionType.SEND_PORTRAIT;
        hashSet6.add(inputSectionType7);
        hashSet6.add(inputSectionType5);
        InputPanelSectionContainer inputPanelSectionContainer13 = this.sendSectionContainer;
        if (inputPanelSectionContainer13 != null) {
            inputPanelSectionContainer13.setSupportSections(hashSet6);
        }
        InputPanelSectionContainer inputPanelSectionContainer14 = this.quickCommentSectionContainer;
        if (inputPanelSectionContainer14 != null) {
            HashSet hashSet7 = new HashSet();
            hashSet7.add(InputSectionType.QUICK_COMMENT);
            inputPanelSectionContainer14.setSupportSections(hashSet7);
        }
        setInputPanelBridges(new AbstractC1582200rAN(contentSectionProvider.LJFF, c1581520r9H.LIZJ, danmakuSectionProvider.LJII, c1584190rDa.LIZJ, c1582450rAm.LIZJ, c1582730rBE.LIZJ, c1584180rDZ.LIZLLL, c1582920rBX.LIZJ, this, danmakuSectionProvider, c1582230rAQ, c1582920rBX, c1582230rAQ.LIZJ) { // from class: com.bytedance.android.livesdk.interactivity.comment.newinput.LivePortraitInputDialogV3.initFramework.2
            public int LJIILJJIL;
            public final /* synthetic */ InterfaceC1582240rAR LJIILL;
            public final /* synthetic */ LivePortraitInputDialogV3 LJIILLIIL;
            public final /* synthetic */ DanmakuSectionProvider LJIIZILJ;
            public final /* synthetic */ C1582230rAQ LJIJ;
            public final /* synthetic */ C1582920rBX LJIJI;

            @Override // X.AbstractC1582200rAN
            public final boolean LJJLI() {
                return true;
            }

            @Override // X.AbstractC1582200rAN
            public final Fragment LJJIZ() {
                return this.LJIILLIIL;
            }

            @Override // X.AbstractC1582200rAN
            public final int LJJJJ() {
                return this.LJIILJJIL;
            }

            @Override // X.AbstractC1582200rAN
            public final void LJJIII() {
                this.LJIILLIIL.dismissInputDialog();
            }

            @Override // X.AbstractC1582200rAN
            public final void LJJIIJ() {
                this.LJIILLIIL.dismissInputDialogWith(1);
            }

            @Override // X.AbstractC1582200rAN
            public final FragmentActivity LJJIJIIJIL() {
                return this.LJIILLIIL.getActivity();
            }

            @Override // X.AbstractC1582200rAN
            public final Context LJJIJL() {
                return this.LJIILLIIL.getContext();
            }

            @Override // X.AbstractC1582200rAN
            public final DataCenter LJJIJLIJ() {
                return this.LJIILLIIL.getInnerDataCenter();
            }

            @Override // X.AbstractC1582200rAN
            public final CommentFlowContext LJJIL() {
                return this.LJIILLIIL.getCommentFlowContext();
            }

            @Override // X.AbstractC1582200rAN
            public final InterfaceC1575990r0M LJJJ() {
                return this.LJIILLIIL.getInnerInputListener();
            }

            @Override // X.AbstractC1582200rAN
            public final C1575450qzU LJJJI() {
                return this.LJIILLIIL.getInputAttrs();
            }

            @Override // X.AbstractC1582200rAN
            public final MeasureLinearLayout LJJJJJ() {
                return this.LJIILLIIL.getRootView();
            }

            @Override // X.AbstractC1582200rAN
            public final void LJJLIIIJLJLI() {
                this.LJIILLIIL.sendLiveInputEvent();
            }

            @Override // X.AbstractC1582200rAN
            public final boolean LJJIFFI() {
                MentionSectionController mentionSectionController = this.LJIJ.LIZIZ;
                if (mentionSectionController != null) {
                    return mentionSectionController.l.LIZIZ;
                }
                return false;
            }

            @Override // X.AbstractC1582200rAN
            public final InputSectionType LJJIJIL() {
                InputPanelSectionContainer inputPanelSectionContainer15 = this.LJIILLIIL.bottomSectionContainer;
                if (inputPanelSectionContainer15 != null) {
                    return inputPanelSectionContainer15.getCurrentSectionType();
                }
                return null;
            }

            @Override // X.AbstractC1582200rAN
            public final void LJJLIIJ() {
                InputPanelSectionContainer inputPanelSectionContainer15 = this.LJIILLIIL.bottomSectionContainer;
                if (inputPanelSectionContainer15 != null) {
                    InputPanelSectionContainer.LJ(inputPanelSectionContainer15, InputSectionType.AUDIO2TEXT, null, false, 6);
                }
            }

            @Override // X.AbstractC1582200rAN
            public final void LJJLIL() {
                InputPanelSectionContainer inputPanelSectionContainer15 = this.LJIILLIIL.bottomSectionContainer;
                if (inputPanelSectionContainer15 != null) {
                    InputPanelSectionContainer.LJ(inputPanelSectionContainer15, InputSectionType.AUDIO_COMPOSE, null, false, 6);
                }
            }

            @Override // X.AbstractC1582200rAN
            public final void LJJLL() {
                InputPanelSectionContainer inputPanelSectionContainer15 = this.LJIILLIIL.bottomSectionContainer;
                if (inputPanelSectionContainer15 != null) {
                    InputPanelSectionContainer.LJ(inputPanelSectionContainer15, InputSectionType.FREQUENT_CHAT, null, false, 6);
                }
            }

            @Override // X.AbstractC1582200rAN
            public final void LJJZ() {
                InputPanelSectionContainer inputPanelSectionContainer15 = this.LJIILLIIL.bottomSectionContainer;
                if (inputPanelSectionContainer15 != null) {
                    InputPanelSectionContainer.LJ(inputPanelSectionContainer15, InputSectionType.MARK_HIGHLIGHT, null, false, 6);
                }
            }

            @Override // X.AbstractC1582200rAN
            public final void LJJZZI() {
                InputPanelSectionContainer inputPanelSectionContainer15 = this.LJIILLIIL.bottomSectionContainer;
                if (inputPanelSectionContainer15 != null) {
                    InputPanelSectionContainer.LJ(inputPanelSectionContainer15, InputSectionType.INTERACTIVITY_SHARE, null, false, 6);
                }
            }

            @Override // X.AbstractC1582200rAN
            public final void LJJZZIII() {
                InputPanelSectionContainer inputPanelSectionContainer15 = this.LJIILLIIL.bottomSectionContainer;
                if (inputPanelSectionContainer15 != null) {
                    InputPanelSectionContainer.LJ(inputPanelSectionContainer15, InputSectionType.KEYBOARD, null, false, 6);
                }
            }

            @Override // X.AbstractC1582200rAN
            public final void LJL() {
                InputPanelSectionContainer inputPanelSectionContainer15 = this.LJIILLIIL.bottomSectionContainer;
                if (inputPanelSectionContainer15 != null) {
                    InputPanelSectionContainer.LJ(inputPanelSectionContainer15, InputSectionType.VIDEO, null, false, 6);
                }
            }

            @Override // X.AbstractC1582200rAN
            public final void LJJII() {
                InputPanelSectionContainer inputPanelSectionContainer15 = this.LJIILLIIL.controlSectionContainer;
                if (inputPanelSectionContainer15 != null) {
                    inputPanelSectionContainer15.setCanBlockTouchEvent(true);
                }
                InputPanelSectionContainer inputPanelSectionContainer16 = this.LJIILLIIL.contentSectionContainer;
                if (inputPanelSectionContainer16 != null) {
                    inputPanelSectionContainer16.setCanBlockTouchEvent(true);
                }
            }

            @Override // X.AbstractC1582200rAN
            public final void LJJIIJZLJL() {
                InputPanelSectionContainer inputPanelSectionContainer15 = this.LJIILLIIL.controlSectionContainer;
                if (inputPanelSectionContainer15 != null) {
                    inputPanelSectionContainer15.setCanBlockTouchEvent(false);
                }
                InputPanelSectionContainer inputPanelSectionContainer16 = this.LJIILLIIL.contentSectionContainer;
                if (inputPanelSectionContainer16 != null) {
                    inputPanelSectionContainer16.setCanBlockTouchEvent(false);
                }
            }

            @Override // X.AbstractC1582200rAN
            public final IBaseUser LJJJJJL() {
                DataCenter dataCenterLJJIJLIJ = LJJIJLIJ();
                if (dataCenterLJJIJLIJ != null) {
                    return (IBaseUser) dataCenterLJJIJLIJ.get("data_user_in_room");
                }
                return null;
            }

            @Override // X.AbstractC1582200rAN
            public final boolean LJJJLZIJ() {
                Boolean bool;
                DataCenter dataCenterLJJIJLIJ = LJJIJLIJ();
                if (dataCenterLJJIJLIJ != null && (bool = (Boolean) dataCenterLJJIJLIJ.get("data_is_anchor", (String) Boolean.FALSE)) != null) {
                    return bool.booleanValue();
                }
                return false;
            }

            @Override // X.AbstractC1582200rAN
            public final boolean LJJJZ() {
                C1575360qzL c1575360qzL3;
                C1575450qzU inputAttrs = this.LJIILLIIL.getInputAttrs();
                if (inputAttrs == null || (c1575360qzL3 = inputAttrs.LJI) == null || !c1575360qzL3.LIZIZ) {
                    return false;
                }
                return true;
            }

            @Override // X.AbstractC1582200rAN
            public final boolean LJJL() {
                InterfaceC1162204Zt<Boolean> interfaceC1162204ZtCZ0;
                InterfaceC1635730sYi interfaceC1635730sYiLJIIIIZZ = C1635900sYz.LJIIIIZZ();
                if (interfaceC1635730sYiLJIIIIZZ == null || (interfaceC1162204ZtCZ0 = interfaceC1635730sYiLJIIIIZZ.CZ0()) == null || !interfaceC1162204ZtCZ0.getValue().booleanValue()) {
                    return false;
                }
                return true;
            }

            @Override // X.AbstractC1582200rAN
            public final void LJJLIIIJILLIZJL() throws JSONException {
                C1575360qzL c1575360qzL3;
                C1575450qzU c1575450qzULJJJI = LJJJI();
                if (c1575450qzULJJJI != null && (c1575360qzL3 = c1575450qzULJJJI.LJI) != null && c1575360qzL3.LJIIZILJ) {
                    C1591070rOg.LIZIZ(InputValueNode.ClickSend);
                    C1591070rOg.LIZIZ(InputValueNode.PortraitClickSendCount);
                }
                this.LJIILLIIL.sendComment();
            }

            @Override // X.AbstractC1582200rAN
            public final void LJJLJLI() {
                InputPanelSectionContainer inputPanelSectionContainer15 = this.LJIILLIIL.bottomSectionContainer;
                if (inputPanelSectionContainer15 != null) {
                    InputPanelSectionContainer.LJ(inputPanelSectionContainer15, InputSectionType.EMOJI, null, false, 6);
                }
                C1577110r2A.LJFF("comment_keyboard_emoji", LJJJJLI());
            }

            @Override // X.AbstractC1582200rAN
            public final int LJJJIL() {
                InputPanelSectionContainer inputPanelSectionContainer15 = this.LJIILLIIL.bottomSectionContainer;
                if (inputPanelSectionContainer15 != null && inputPanelSectionContainer15.getKeyboardHeight() == 0) {
                    Integer numLIZ = InterfaceC1584170rDY.LJIIJJI.LIZ();
                    Intrinsics.checkNotNull(numLIZ);
                    return numLIZ.intValue();
                }
                InputPanelSectionContainer inputPanelSectionContainer16 = this.LJIILLIIL.bottomSectionContainer;
                if (inputPanelSectionContainer16 == null) {
                    return 0;
                }
                return inputPanelSectionContainer16.getKeyboardHeight();
            }

            @Override // X.AbstractC1582200rAN
            public final void LJJLIIIJLLLLLLLZ(int i) {
                this.LJIILJJIL = i;
            }

            @Override // X.AbstractC1582200rAN
            public final void LJJIIZI(boolean z) {
                InputPanelSectionContainer inputPanelSectionContainer15 = this.LJIILLIIL.controlSectionContainer;
                if (inputPanelSectionContainer15 != null) {
                    inputPanelSectionContainer15.LIZJ(InputSectionType.EMPTY, this.LJIIIZ, z);
                }
            }

            @Override // X.AbstractC1582200rAN
            public final void LJJLIIIJ(ITabItem tabItem) {
                Intrinsics.checkNotNullParameter(tabItem, "tabItem");
                this.LJIILL.LJIIJJI(tabItem);
            }

            @Override // X.AbstractC1582200rAN
            public final void LJJIIZ(boolean z) {
                InputPanelSectionContainer inputPanelSectionContainer15 = this.LJIILLIIL.contentSectionContainer;
                if (inputPanelSectionContainer15 != null) {
                    inputPanelSectionContainer15.LIZJ(InputSectionType.EMPTY, this.LJIIIZ, z);
                }
                InputPanelSectionContainer inputPanelSectionContainer16 = this.LJIILLIIL.sendSectionContainer;
                if (inputPanelSectionContainer16 != null) {
                    inputPanelSectionContainer16.LIZJ(InputSectionType.EMPTY, this.LJIIIZ, z);
                }
            }

            @Override // X.AbstractC1582200rAN
            public final void LJJLIIIJJI(InterfaceC1582660rB7 listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                InputPanelSectionContainer inputPanelSectionContainer15 = this.LJIILLIIL.bottomSectionContainer;
                if (inputPanelSectionContainer15 != null) {
                    inputPanelSectionContainer15.k.add(listener);
                }
            }

            @Override // X.AbstractC1582200rAN
            public final void LJJIJ(boolean z) {
                C1575360qzL c1575360qzL3;
                C1575360qzL c1575360qzL4;
                C1575450qzU inputAttrs = this.LJIILLIIL.getInputAttrs();
                if (inputAttrs != null && (c1575360qzL4 = inputAttrs.LJI) != null && c1575360qzL4.LIZ) {
                    InputPanelSectionContainer inputPanelSectionContainer15 = this.LJIILLIIL.controlSectionContainer;
                    if (inputPanelSectionContainer15 != null) {
                        inputPanelSectionContainer15.LIZJ(InputSectionType.DANMAKU, this.LJIIIZ, z);
                    }
                } else if (z) {
                    InputPanelSectionContainer inputPanelSectionContainer16 = this.LJIILLIIL.wordAssociateSectionContainer;
                    if (inputPanelSectionContainer16 != null) {
                        InputPanelSectionContainer.LJ(inputPanelSectionContainer16, InputSectionType.DANMAKU, null, true, 2);
                    }
                } else {
                    this.LJIIZILJ.LJIIIIZZ(new ALambdaS151S0400000_32(this.LJIJ, this, this.LJIJI, this.LJIILLIIL, 4));
                }
                C1575450qzU c1575450qzULJJJI = LJJJI();
                if (c1575450qzULJJJI != null && (c1575360qzL3 = c1575450qzULJJJI.LJI) != null) {
                    c1575360qzL3.LIZIZ = z;
                }
            }

            @Override // X.AbstractC1582200rAN
            public final void LJJIJIIJI(boolean z) {
                MentionSectionController mentionSectionController;
                InputSectionType currentSectionType;
                InputSectionType currentSectionType2 = null;
                if (z) {
                    if (!LJJJZ() && (mentionSectionController = this.LJIJ.LIZIZ) != null && mentionSectionController.l.LIZIZ) {
                        InputPanelSectionContainer inputPanelSectionContainer15 = this.LJIILLIIL.wordAssociateSectionContainer;
                        if (inputPanelSectionContainer15 != null) {
                            currentSectionType = inputPanelSectionContainer15.getCurrentSectionType();
                        } else {
                            currentSectionType = null;
                        }
                        InputSectionType inputSectionType8 = InputSectionType.MENTION;
                        if (currentSectionType == inputSectionType8) {
                            MentionSectionController mentionSectionController2 = this.LJIJ.LIZIZ;
                            if (mentionSectionController2 != null) {
                                mentionSectionController2.LJIIIZ();
                                return;
                            }
                            return;
                        }
                        InputPanelSectionContainer inputPanelSectionContainer16 = this.LJIILLIIL.wordAssociateSectionContainer;
                        if (inputPanelSectionContainer16 == null) {
                            return;
                        }
                        InputPanelSectionContainer.LJ(inputPanelSectionContainer16, inputSectionType8, null, true, 2);
                        return;
                    }
                    return;
                }
                InputPanelSectionContainer inputPanelSectionContainer17 = this.LJIILLIIL.wordAssociateSectionContainer;
                if (inputPanelSectionContainer17 != null) {
                    currentSectionType2 = inputPanelSectionContainer17.getCurrentSectionType();
                }
                if (currentSectionType2 != InputSectionType.MENTION) {
                    return;
                }
                C1582230rAQ c1582230rAQ2 = this.LJIJ;
                ALambdaS557S0200000_32 aLambdaS557S0200000_32 = new ALambdaS557S0200000_32(this.LJIJI, this.LJIILLIIL, 41);
                c1582230rAQ2.getClass();
                MentionSectionController mentionSectionController3 = c1582230rAQ2.LIZIZ;
                if (mentionSectionController3 == null) {
                    return;
                }
                mentionSectionController3.LJII(aLambdaS557S0200000_32);
            }

            @Override // X.AbstractC1582200rAN
            public final void LJJLIIIJJIZ(TokenCert cert) {
                Intrinsics.checkNotNullParameter(cert, "cert");
                FragmentActivity fragmentActivityRequireActivity = this.LJIILLIIL.requireActivity();
                SettingKey<Boolean> settingKey = C0WW3.LIZ;
                new C21244117y8(fragmentActivityRequireActivity).LIZIZ(new C1582350rAc(), null, cert, "android.permission.RECORD_AUDIO");
                this.LJIILLIIL.hideSoftKeyBoard();
                try {
                    this.LJIILLIIL.dismissAllowingStateLoss();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.int.com4.new18.LivePortraitInputDialogV3$initFramework$2", "requestAudioRecordPermission", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("dismiss input dialog exception: ");
                    sb.append(e.getMessage());
                    C944170aZI.LIZJ(StringBuilderCache.release(sb));
                }
            }

            @Override // X.AbstractC1582200rAN
            public final void LJJI(InputDialogFragmentSwitchType switchType, AbsLiveInputSecondaryFragment fragment) {
                Intrinsics.checkNotNullParameter(switchType, "switchType");
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                this.LJIILLIIL.innerBackToMainPage(switchType, fragment, 250L);
            }

            @Override // X.AbstractC1582200rAN
            public final void LJJLIIIIJ(InputDialogFragmentSwitchType switchType, AbsLiveInputSecondaryFragment fragment) {
                Intrinsics.checkNotNullParameter(switchType, "switchType");
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                this.LJIILLIIL.innerLoadSecondaryPage(switchType, fragment, 250L);
            }

            @Override // X.AbstractC1582200rAN
            public final void LJJLIIIJL(long j, String str2) {
                IMiddlewareUserCenter iMiddlewareUserCenterUser;
                C1575360qzL c1575360qzL3;
                CommentFlowContext commentFlowContextLJJIL = LJJIL();
                boolean z = false;
                if (commentFlowContextLJJIL != null) {
                    CommentContentType contentType = CommentContentType.Audio;
                    CommentBusinessType businessType = CommentBusinessType.Normal;
                    new Object() { // from class: X.0rAs
                    };
                    Intrinsics.checkNotNullParameter(contentType, "contentType");
                    Intrinsics.checkNotNullParameter(businessType, "businessType");
                    commentFlowContextLJJIL.LIZJ = CommentFlowContext.State.Send;
                    commentFlowContextLJJIL.LJI = contentType;
                    commentFlowContextLJJIL.LJII = businessType;
                    if (commentFlowContextLJJIL.LIZ()) {
                        this.LJIILLIIL.dismissInputDialog();
                        return;
                    }
                }
                InterfaceC1575990r0M innerInputListener = this.LJIILLIIL.getInnerInputListener();
                if (innerInputListener != null) {
                    C1575450qzU c1575450qzULJJJI = LJJJI();
                    if (c1575450qzULJJJI != null && (c1575360qzL3 = c1575450qzULJJJI.LJI) != null) {
                        z = c1575360qzL3.LJIIZILJ;
                    }
                    ViewOnClickListenerC1575330qzI viewOnClickListenerC1575330qzI = ((C1575350qzK) innerInputListener).LIZ;
                    viewOnClickListenerC1575330qzI.getClass();
                    IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
                    if (iMiddlewareUserService != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null) {
                        if (!iMiddlewareUserCenterUser.isLogin()) {
                            Context context = viewOnClickListenerC1575330qzI.context;
                            MiddlewareLoginParams.Builder builder = MiddlewareLoginParams.builder();
                            builder.setMsg(C1621630sBy.LJJIII(R.string.__res_0x7f11946d));
                            builder.setSource("comment_live");
                            builder.setFromType(-1);
                            iMiddlewareUserCenterUser.login(context, builder.build()).compose(viewOnClickListenerC1575330qzI.getAutoUnbindTransformer()).subscribe(new LiveEmptyObserver());
                        } else if (!iMiddlewareUserCenterUser.interceptOperation(LiveInteractFunction.COMMENT)) {
                            viewOnClickListenerC1575330qzI.x.LJJJJZ(j, str2, false, z);
                        }
                    }
                }
                this.LJIILLIIL.dismissInputDialog();
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c1581960r9z, null, c1582750rBG, c1582040rA7, c1584200rDb, c1582470rAo, c1582790rBK, c1582550rAw, c1582930rBY, c1582250rAS, 2);
                this.LJIILL = c1581960r9z;
                this.LJIILLIIL = this;
                this.LJIIZILJ = danmakuSectionProvider;
                this.LJIJ = c1582230rAQ;
                this.LJIJI = c1582920rBX;
            }
        });
        AbstractC1582200rAN inputPanelBridges = getInputPanelBridges();
        if (inputPanelBridges == null) {
            return;
        }
        inputPanelBridges.LJIIJ = System.currentTimeMillis();
        InputPanelSectionContainer inputPanelSectionContainer15 = this.contentSectionContainer;
        if (inputPanelSectionContainer15 != null) {
            inputPanelSectionContainer15.LIZ(inputPanelBridges, contentSectionProvider);
        }
        InputPanelSectionContainer inputPanelSectionContainer16 = this.contentSectionContainer;
        if (inputPanelSectionContainer16 != null) {
            inputPanelSectionContainer16.LIZ(inputPanelBridges, interfaceC1582650rB6);
        }
        InputPanelSectionContainer inputPanelSectionContainer17 = this.contentSectionContainer;
        if (inputPanelSectionContainer17 != null) {
            InputPanelSectionContainer.LJ(inputPanelSectionContainer17, inputSectionType4, null, false, 6);
        }
        InputPanelSectionContainer inputPanelSectionContainer18 = this.controlSectionContainer;
        if (inputPanelSectionContainer18 != null) {
            inputPanelSectionContainer18.LIZ(inputPanelBridges, c1582730rBE);
        }
        if (inputPanelBridges.LJJJJZ() && (inputPanelSectionContainer6 = this.wordAssociateSectionContainer) != null) {
            inputPanelSectionContainer6.LIZ(inputPanelBridges, danmakuSectionProvider);
        }
        InputPanelSectionContainer inputPanelSectionContainer19 = this.controlSectionContainer;
        if (inputPanelSectionContainer19 != null) {
            inputPanelSectionContainer19.LIZ(inputPanelBridges, interfaceC1582650rB6);
        }
        InputPanelSectionContainer inputPanelSectionContainer20 = this.controlSectionContainer;
        if (inputPanelSectionContainer20 != null) {
            InputPanelSectionContainer.LJ(inputPanelSectionContainer20, inputSectionType6, null, false, 6);
        }
        InputPanelSectionContainer inputPanelSectionContainer21 = this.bottomSectionContainer;
        if (inputPanelSectionContainer21 != null) {
            inputPanelSectionContainer21.LIZ(inputPanelBridges, c1581520r9H);
        }
        InputPanelSectionContainer inputPanelSectionContainer22 = this.quickCommentSectionContainer;
        if (inputPanelSectionContainer22 != null) {
            inputPanelSectionContainer22.LIZ(inputPanelBridges, c1581820r9l);
        }
        C1575450qzU c1575450qzULJJJI = inputPanelBridges.LJJJI();
        if (c1575450qzULJJJI != null && (c1575360qzL2 = c1575450qzULJJJI.LJI) != null && (linkedList = c1575360qzL2.LJIILIIL) != null && !linkedList.isEmpty() && (inputPanelSectionContainer5 = this.quickCommentSectionContainer) != null) {
            InputPanelSectionContainer.LJ(inputPanelSectionContainer5, InputSectionType.QUICK_COMMENT, null, false, 6);
        }
        CommentFlowContext commentFlowContextLJJIL = inputPanelBridges.LJJIL();
        if (commentFlowContextLJJIL != null) {
            commentScene = commentFlowContextLJJIL.LJ;
        } else {
            commentScene = null;
        }
        if (commentScene == CommentScene.SecretChat) {
            InputPanelSectionContainer inputPanelSectionContainer23 = this.secretChatSectionContainer;
            if (inputPanelSectionContainer23 != null) {
                inputPanelSectionContainer23.LIZ(inputPanelBridges, interfaceC1582650rB62);
            }
            InputPanelSectionContainer inputPanelSectionContainer24 = this.secretChatSectionContainer;
            if (inputPanelSectionContainer24 != null) {
                InputPanelSectionContainer.LJ(inputPanelSectionContainer24, InputSectionType.SECRET_CHAT, null, false, 6);
            }
        }
        if ((inputPanelBridges.LJJJJLL() || inputPanelBridges.LJJJJL()) && (((num = (Integer) C0C7H.LJIIJ().LIZIZ) == null || num.intValue() != 2) && (inputPanelSectionContainer = this.bottomSectionContainer) != null)) {
            inputPanelSectionContainer.LIZ(inputPanelBridges, c1584190rDa);
        }
        if (inputPanelBridges.LJJJLL() && (inputPanelSectionContainer4 = this.bottomSectionContainer) != null) {
            inputPanelSectionContainer4.LIZ(inputPanelBridges, c1582720rBD);
        }
        if (inputPanelBridges.LJJJJZI() && (inputPanelSectionContainer3 = this.bottomSectionContainer) != null) {
            inputPanelSectionContainer3.LIZ(inputPanelBridges, interfaceC1582650rB63);
        }
        InputPanelSectionContainer inputPanelSectionContainer25 = this.bottomSectionContainer;
        if (inputPanelSectionContainer25 != null) {
            inputPanelSectionContainer25.LIZ(inputPanelBridges, interactivityShareSectionProvider);
        }
        InputPanelSectionContainer inputPanelSectionContainer26 = this.bottomSectionContainer;
        if (inputPanelSectionContainer26 != null) {
            inputPanelSectionContainer26.LIZ(inputPanelBridges, frequentCommentSectionProvider);
        }
        InputPanelSectionContainer inputPanelSectionContainer27 = this.bottomSectionContainer;
        if (inputPanelSectionContainer27 != null) {
            inputPanelSectionContainer27.k.add(new InterfaceC1582660rB7() { // from class: X.0rAP
                @Override // X.InterfaceC1582660rB7
                public final void LIZ(InputSectionType previousType, InputSectionType currentSectionType) {
                    InterfaceC1162204Zt<Boolean> interfaceC1162204ZtQH0;
                    boolean z;
                    Intrinsics.checkNotNullParameter(previousType, "previousType");
                    Intrinsics.checkNotNullParameter(currentSectionType, "currentSectionType");
                    InterfaceC1576830r1i interfaceC1576830r1iLJIIJJI = C1635900sYz.LJIIJJI();
                    boolean z2 = true;
                    if (interfaceC1576830r1iLJIIJJI != null && (interfaceC1162204ZtQH0 = interfaceC1576830r1iLJIIJJI.QH0()) != null) {
                        if (currentSectionType == InputSectionType.EMOJI) {
                            z = true;
                        } else {
                            z = false;
                        }
                        interfaceC1162204ZtQH0.setValue(Boolean.valueOf(z));
                    }
                    if (currentSectionType == InputSectionType.NONE && !this.LIZ.getConfirmDialogShowing()) {
                        if (previousType == InputSectionType.KEYBOARD) {
                            this.LIZ.setDismissFrom(3);
                        }
                        this.LIZ.dismissInputDialog();
                    }
                    LivePortraitInputDialogV3 livePortraitInputDialogV3 = this.LIZ;
                    if (currentSectionType != InputSectionType.KEYBOARD) {
                        z2 = false;
                    }
                    livePortraitInputDialogV3.setMKeyboardShown(z2);
                    Handler handlerLIZIZ = GlobalHandler.LIZIZ();
                    final LivePortraitInputDialogV3 livePortraitInputDialogV32 = this.LIZ;
                    handlerLIZIZ.post(new Runnable() { // from class: X.0rAX
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            livePortraitInputDialogV32.sendLiveInputEvent();
                        }
                    });
                }
            });
        }
        InputPanelSectionContainer inputPanelSectionContainer28 = this.shadowSectionContainer;
        if (inputPanelSectionContainer28 != null) {
            inputPanelSectionContainer28.LIZ(inputPanelBridges, c1583200rBz);
        }
        InputPanelSectionContainer inputPanelSectionContainer29 = this.shadowSectionContainer;
        if (inputPanelSectionContainer29 != null) {
            InputPanelSectionContainer.LJ(inputPanelSectionContainer29, inputSectionType, null, false, 6);
        }
        DataCenter dataCenterLJJIJLIJ = inputPanelBridges.LJJIJLIJ();
        if (dataCenterLJJIJLIJ != null) {
            iRoomMiddlewareRoom = DataCenterMiddlewareExKt.middlewareRoom(dataCenterLJJIJLIJ);
        } else {
            iRoomMiddlewareRoom = null;
        }
        if (C1577820r3J.LIZ(inputPanelBridges, iRoomMiddlewareRoom) && (inputPanelSectionContainer2 = this.wordAssociateSectionContainer) != null) {
            inputPanelSectionContainer2.LIZ(inputPanelBridges, c1582230rAQ);
        }
        CommentFlowContext commentFlowContextLJJIL2 = inputPanelBridges.LJJIL();
        if (commentFlowContextLJJIL2 != null && (commentInputConfig = commentFlowContextLJJIL2.LJFF) != null) {
            state = commentInputConfig.LJJ;
        } else {
            state = null;
        }
        if (state == CommentInputConfig.State.ForceOpen || (state != CommentInputConfig.State.ForeClose && inputPanelBridges.LJJJI() != null)) {
            InputPanelSectionContainer inputPanelSectionContainer30 = this.wordAssociateSectionContainer;
            if (inputPanelSectionContainer30 != null) {
                inputPanelSectionContainer30.LIZ(inputPanelBridges, c1582920rBX);
            }
            InputPanelSectionContainer inputPanelSectionContainer31 = this.wordAssociateSectionContainer;
            if (inputPanelSectionContainer31 != null) {
                InputPanelSectionContainer.LJ(inputPanelSectionContainer31, inputSectionType2, null, false, 2);
            }
        }
        C1575450qzU c1575450qzULJJJI2 = inputPanelBridges.LJJJI();
        if (c1575450qzULJJJI2 != null && (c1575360qzL = c1575450qzULJJJI2.LJI) != null && (str = c1575360qzL.LJIILJJIL) != null) {
            handleDefaultPanel(str, inputPanelBridges);
        }
        InputPanelSectionContainer inputPanelSectionContainer32 = this.sendSectionContainer;
        if (inputPanelSectionContainer32 != null) {
            inputPanelSectionContainer32.LIZ(inputPanelBridges, c1582450rAm);
        }
        InputPanelSectionContainer inputPanelSectionContainer33 = this.sendSectionContainer;
        if (inputPanelSectionContainer33 != null) {
            inputPanelSectionContainer33.LIZ(inputPanelBridges, interfaceC1582650rB6);
        }
        InputPanelSectionContainer inputPanelSectionContainer34 = this.sendSectionContainer;
        if (inputPanelSectionContainer34 != null) {
            InputPanelSectionContainer.LJ(inputPanelSectionContainer34, inputSectionType7, null, false, 6);
        }
    }

    @JvmStatic
    public static final LivePortraitInputDialogV3 newInstance(C1575450qzU attrs, CommentFlowContext commentFlowContext) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        LivePortraitInputDialogV3 livePortraitInputDialogV3 = new LivePortraitInputDialogV3();
        livePortraitInputDialogV3.setInputAttrs(attrs);
        livePortraitInputDialogV3.setCommentFlowContext(commentFlowContext);
        return livePortraitInputDialogV3;
    }

    @Override // com.bytedance.android.livesdk.interactivity.comment.newinput.framework.LiveInputDialogV3, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        DataCenter innerDataCenter = getInnerDataCenter();
        if (innerDataCenter != null) {
            innerDataCenter.observe("live_common_input_dialog_dismiss", this);
        }
    }

    private final void handleDefaultPanel(String str, AbstractC1582200rAN abstractC1582200rAN) {
        InputPanelSectionContainer inputPanelSectionContainer;
        InputPanelSectionContainer inputPanelSectionContainer2;
        InputPanelSectionContainer inputPanelSectionContainer3;
        InputPanelSectionContainer inputPanelSectionContainer4;
        if (!Intrinsics.areEqual(str, DefaultLandingPanel.Video.getPanel()) && !Intrinsics.areEqual(str, InputFunctionEnum.ChatInputCarrier_Video.getLogValue())) {
            if (Intrinsics.areEqual(str, DefaultLandingPanel.Audio.getPanel())) {
                if ((abstractC1582200rAN.LJJJJL() || abstractC1582200rAN.LJJJJLL()) && (inputPanelSectionContainer4 = this.bottomSectionContainer) != null) {
                    InputPanelSectionContainer.LJ(inputPanelSectionContainer4, InputSectionType.AUDIO_COMPOSE, null, false, 6);
                    return;
                }
                return;
            }
            if (Intrinsics.areEqual(str, DefaultLandingPanel.Collection.getPanel())) {
                if (abstractC1582200rAN.LJJJLIIL() && (inputPanelSectionContainer3 = this.bottomSectionContainer) != null) {
                    InputPanelSectionContainer.LJ(inputPanelSectionContainer3, InputSectionType.INTERACTIVITY_SHARE, null, false, 6);
                    return;
                }
                return;
            }
            if (Intrinsics.areEqual(str, DefaultLandingPanel.FastComment.getPanel())) {
                if (FrequentChatABHelper.LIZIZ(abstractC1582200rAN) && (inputPanelSectionContainer2 = this.bottomSectionContainer) != null) {
                    InputPanelSectionContainer.LJ(inputPanelSectionContainer2, InputSectionType.FREQUENT_CHAT, null, false, 6);
                    return;
                }
                return;
            }
            if (Intrinsics.areEqual(str, DefaultLandingPanel.Emoji.getPanel())) {
                InputPanelSectionContainer inputPanelSectionContainer5 = this.bottomSectionContainer;
                if (inputPanelSectionContainer5 != null) {
                    InputPanelSectionContainer.LJ(inputPanelSectionContainer5, InputSectionType.EMOJI, null, false, 6);
                }
                C1577110r2A.LJFF("live_emoji", abstractC1582200rAN.LJJJJLI());
                return;
            }
            return;
        }
        if (abstractC1582200rAN.LJJJLL() && (inputPanelSectionContainer = this.bottomSectionContainer) != null) {
            InputPanelSectionContainer.LJ(inputPanelSectionContainer, InputSectionType.VIDEO, null, false, 6);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x00df  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void innerBackToMainPage(com.bytedance.android.livesdk.interactivity.api.input.InputDialogFragmentSwitchType r12, com.bytedance.android.livesdk.interactivity.api.input.AbsLiveInputSecondaryFragment r13, long r14) {
        /*
            Method dump skipped, instructions count: 246
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.comment.newinput.LivePortraitInputDialogV3.innerBackToMainPage(com.bytedance.android.livesdk.interactivity.api.input.InputDialogFragmentSwitchType, com.bytedance.android.livesdk.interactivity.api.input.AbsLiveInputSecondaryFragment, long):void");
    }

    public final void innerLoadSecondaryPage(InputDialogFragmentSwitchType inputDialogFragmentSwitchType, AbsLiveInputSecondaryFragment absLiveInputSecondaryFragment, long j) {
        InputSectionType currentSectionType;
        InputSectionType currentSectionType2;
        int iLJJJJ;
        int height;
        InterceptLinearLayout interceptLinearLayout;
        ValueAnimator duration;
        ValueAnimator valueAnimator;
        int height2;
        int iLJJJIL;
        InputPanelSectionContainer inputPanelSectionContainer;
        KeyBoardObservable keyBoardObservable;
        MeasureLinearLayout rootView;
        int height3;
        int iLJJJIL2;
        InputPanelSectionContainer inputPanelSectionContainer2 = this.bottomSectionContainer;
        if (inputPanelSectionContainer2 == null || (currentSectionType = inputPanelSectionContainer2.getCurrentSectionType()) == null) {
            currentSectionType = InputSectionType.NONE;
        }
        this.bottomLastSectionType = currentSectionType;
        InputPanelSectionContainer inputPanelSectionContainer3 = this.bottomSectionContainer;
        ViewGroup.LayoutParams layoutParams = null;
        if (inputPanelSectionContainer3 != null) {
            currentSectionType2 = inputPanelSectionContainer3.getCurrentSectionType();
        } else {
            currentSectionType2 = null;
        }
        InputSectionType inputSectionType = InputSectionType.KEYBOARD;
        if (currentSectionType2 == inputSectionType) {
            hideSoftKeyBoard();
            setMKeyboardShown(false);
        }
        if (!absLiveInputSecondaryFragment.getNeedControlHeight() && (rootView = getRootView()) != null) {
            if (this.bottomLastSectionType == inputSectionType) {
                int height4 = rootView.getHeight();
                AbstractC1582200rAN inputPanelBridges = getInputPanelBridges();
                if (inputPanelBridges != null) {
                    iLJJJIL2 = inputPanelBridges.LJJJIL();
                } else {
                    iLJJJIL2 = 0;
                }
                height3 = height4 + iLJJJIL2;
            } else {
                height3 = rootView.getHeight();
            }
            ViewGroup.LayoutParams layoutParams2 = rootView.getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams2.height = height3;
            } else {
                layoutParams2 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(rootView, layoutParams2);
        }
        MeasureLinearLayout rootView2 = getRootView();
        if (rootView2 != null && (inputPanelSectionContainer = this.bottomSectionContainer) != null && (keyBoardObservable = rootView2.getKeyBoardObservable()) != null) {
            keyBoardObservable.unRegister(inputPanelSectionContainer);
        }
        this.secondPageShowing = true;
        InterceptLinearLayout interceptLinearLayout2 = this.baseFunctionContainer;
        if (interceptLinearLayout2 != null) {
            interceptLinearLayout2.setIsIntercept(true);
        }
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        FragmentTransaction fragmentTransactionBeginTransaction = childFragmentManager.beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        int i = C1582560rAx.LIZ[inputDialogFragmentSwitchType.ordinal()];
        if (i != 1 && i != 2) {
            if (i == 3) {
                fragmentTransactionBeginTransaction.setCustomAnimations(R.anim.__res_0x7f010327, R.anim.__res_0x7f010328);
            }
        } else {
            fragmentTransactionBeginTransaction.setCustomAnimations(R.anim.__res_0x7f010329, R.anim.__res_0x7f01032a);
        }
        fragmentTransactionBeginTransaction.add(R.id.hkp, absLiveInputSecondaryFragment);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        int pageHeight = absLiveInputSecondaryFragment.getPageHeight();
        AbstractC1582200rAN inputPanelBridges2 = getInputPanelBridges();
        if (inputPanelBridges2 != null) {
            iLJJJJ = inputPanelBridges2.LJJJJ();
        } else {
            iLJJJJ = 0;
        }
        int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(pageHeight, iLJJJJ);
        if (this.bottomLastSectionType == inputSectionType) {
            FrameLayout frameLayout = this.pageContainer;
            if (frameLayout != null) {
                height2 = frameLayout.getHeight();
            } else {
                height2 = 0;
            }
            AbstractC1582200rAN inputPanelBridges3 = getInputPanelBridges();
            if (inputPanelBridges3 != null) {
                iLJJJIL = inputPanelBridges3.LJJJIL();
            } else {
                iLJJJIL = 0;
            }
            height = height2 + iLJJJIL;
        } else {
            FrameLayout frameLayout2 = this.pageContainer;
            if (frameLayout2 != null) {
                height = frameLayout2.getHeight();
            } else {
                height = 0;
            }
        }
        FrameLayout frameLayout3 = this.fragmentContainer;
        if (frameLayout3 != null) {
            layoutParams = frameLayout3.getLayoutParams();
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(height, iCoerceAtLeast);
        this.dialogHeightAnimator = valueAnimatorOfInt;
        if (valueAnimatorOfInt != null) {
            valueAnimatorOfInt.addUpdateListener(new AUListenerS225S0200000_32(layoutParams, this, 17));
        }
        if (absLiveInputSecondaryFragment.getNeedControlHeight() && (valueAnimator = this.dialogHeightAnimator) != null) {
            AnimatorUtilsKt.doOnEnd(valueAnimator, new ALambdaS505S0200000_32(layoutParams, this, 197));
        }
        ValueAnimator valueAnimator2 = this.dialogHeightAnimator;
        if (valueAnimator2 != null && (duration = valueAnimator2.setDuration(j)) != null) {
            duration.start();
        }
        if (absLiveInputSecondaryFragment.getNeedControlHeight() && (interceptLinearLayout = this.baseFunctionContainer) != null) {
            UtilityKotlinExtentionsKt.LJIJI(interceptLinearLayout);
        }
    }
}
