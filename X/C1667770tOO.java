package X;

import Y.ACListenerS40S0100000_2;
import Y.ACListenerS42S0100000_4;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.widget.AutoRTLImageView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.InteractSceneType;
import com.ss.android.ugc.aweme.base.InteractStickerContainer;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.poi.widget.BubbleLayout;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.sticker.IInteractStickerService;
import com.ss.android.ugc.aweme.sticker.InteractStickerParams;
import com.ss.android.ugc.aweme.sticker.InteractStickerServiceImpl;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.data.NormalTrackTimeStamp;
import com.ss.android.ugc.aweme.sticker.data.OptionsBean;
import com.ss.android.ugc.aweme.sticker.data.StickerAttrStruct;
import com.ss.android.ugc.aweme.sticker.data.VoteStruct;
import com.ss.android.ugc.aweme.sticker.vote.DispathTouchEventView;
import com.ss.android.ugc.aweme.sticker.vote.VoteApi;
import com.ss.android.ugc.aweme.sticker.vote.VoteBottomSheetDialogFragment;
import com.ss.android.ugc.aweme.sticker.vote.VoteResponse;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0tOO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1667770tOO extends FrameLayout implements InterfaceC1665500tKj {
    public InteractStickerStruct a;
    public InteractSceneType b;
    public InteractStickerParams c;
    public boolean d;
    public Aweme e;
    public int f;
    public PopupWindow g;
    public final FrameLayout h;
    public final Lazy i;
    public final Lazy j;
    public final List<C1667800tOR> k;
    public VoteBottomSheetDialogFragment l;

    /* renamed from: m, reason: collision with root package name */
    public final VoteApi f3604m;
    public final CompositeDisposable n;
    public long o;
    public InterfaceC1666970tN6 p;
    public final C1667720tOJ q;

    @Override // X.InterfaceC1665500tKj
    public final void T9() {
    }

    @Override // X.InterfaceC1665500tKj
    public final void U9(boolean z) {
    }

    @Override // X.InterfaceC1665500tKj
    public final void X9(boolean z) {
    }

    @Override // X.InterfaceC1665500tKj
    public final ViewGroup.LayoutParams Z9() {
        return null;
    }

    @Override // X.InterfaceC1665500tKj
    public final void aa(boolean z) {
    }

    @Override // X.InterfaceC1665500tKj
    public final void clearData() {
    }

    @Override // X.InterfaceC1665500tKj
    public final void onPause() {
    }

    @Override // X.InterfaceC1665500tKj
    public final void onRenderFirstFrame(String str) {
    }

    @Override // X.InterfaceC1665500tKj
    public final void LJIILLIIL() {
        C1338990kq6.LIZIZ(this);
    }

    public final InterfaceC1667730tOK getAnimEndListener() {
        return this.q;
    }

    public final Aweme getAweme() {
        return this.e;
    }

    public final PopupWindow getBubbleWindow() {
        return this.g;
    }

    public final InterfaceC1666970tN6 getCallback() {
        return this.p;
    }

    public final InteractStickerStruct getData() {
        return this.a;
    }

    public final InteractSceneType getInteractSceneType() {
        return this.b;
    }

    public final InteractStickerParams getInteractStickerParams() {
        return this.c;
    }

    public final int getStatus() {
        return this.f;
    }

    @Override // X.InterfaceC1665500tKj
    public InteractStickerStruct getStruct() {
        return this.a;
    }

    @Override // X.InterfaceC1665500tKj
    public final void S9() {
        PopupWindow popupWindow = this.g;
        if (popupWindow != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(popupWindow);
        }
    }

    @Override // X.InterfaceC1665500tKj
    public final void onDestroy() {
        this.n.dispose();
    }

    private final LinearLayout getOptionLinearLayout() {
        Object value = this.j.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (LinearLayout) value;
    }

    private final DmtTextView getTitleTv() {
        Object value = this.i.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DmtTextView) value;
    }

    private final int getVoteStatus() {
        VoteStruct voteStruct;
        List<OptionsBean> options;
        VoteStruct voteStruct2;
        InteractStickerStruct interactStickerStruct;
        VoteStruct voteStruct3;
        List<OptionsBean> options2;
        if (this.d) {
            return -1;
        }
        InteractStickerStruct interactStickerStruct2 = this.a;
        if (interactStickerStruct2 != null && (voteStruct = interactStickerStruct2.getVoteStruct()) != null && (options = voteStruct.getOptions()) != null) {
            for (Object obj : options) {
                OptionsBean optionsBean = (OptionsBean) obj;
                InteractStickerStruct interactStickerStruct3 = this.a;
                if (interactStickerStruct3 != null && (voteStruct2 = interactStickerStruct3.getVoteStruct()) != null && optionsBean.getOptionId() == voteStruct2.getSelectOptionId()) {
                    if (obj != null && (interactStickerStruct = this.a) != null && (voteStruct3 = interactStickerStruct.getVoteStruct()) != null && (options2 = voteStruct3.getOptions()) != null) {
                        return options2.indexOf(obj) + 1;
                    }
                    return 0;
                }
            }
            return 0;
        }
        return 0;
    }

    public final void LIZJ() {
        String str;
        String str2;
        String str3;
        String str4;
        String pollStickerId;
        InterfaceC1667750tOM interfaceC1667750tOM;
        VoteStruct voteStruct;
        String str5;
        C1665280tKN c1665280tKN;
        C1665280tKN c1665280tKN2;
        C1665280tKN c1665280tKN3;
        C1665280tKN c1665280tKN4;
        C1665280tKN c1665280tKN5;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        InteractStickerParams interactStickerParams = this.c;
        Long lValueOf = null;
        if (interactStickerParams != null && (c1665280tKN5 = interactStickerParams.LJIJI) != null) {
            str = c1665280tKN5.LIZJ;
        } else {
            str = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", str);
        InteractStickerParams interactStickerParams2 = this.c;
        if (interactStickerParams2 != null && (c1665280tKN4 = interactStickerParams2.LJIJI) != null) {
            str2 = c1665280tKN4.LIZIZ;
        } else {
            str2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", str2);
        InteractStickerParams interactStickerParams3 = this.c;
        if (interactStickerParams3 != null && (c1665280tKN3 = interactStickerParams3.LJIJI) != null) {
            str3 = c1665280tKN3.LIZLLL;
        } else {
            str3 = null;
        }
        eventMapBuilderNewBuilder.appendParam("log_pb", str3);
        InteractStickerParams interactStickerParams4 = this.c;
        if (interactStickerParams4 != null && (c1665280tKN2 = interactStickerParams4.LJIJI) != null) {
            str4 = c1665280tKN2.LIZ;
        } else {
            str4 = null;
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str4);
        StickerAttrStruct stickerAttrStructLIZJ = C1338670kpa.LIZJ(this.a);
        if (stickerAttrStructLIZJ == null || (pollStickerId = stickerAttrStructLIZJ.getPollStickerId()) == null) {
            pollStickerId = "";
        }
        eventMapBuilderNewBuilder.appendParam("prop_id", pollStickerId);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_poll_detail", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sticker.vote.VoteInteractStickerView", "com.ss.android.ugc.aweme.sticker.vote.VoteInteractStickerView", "mobOpenPollDetail", "()V", "0");
        if (this.l == null) {
            C1324370kSW c1324370kSW = VoteBottomSheetDialogFragment.Companion;
            InteractStickerStruct interactStickerStruct = this.a;
            if (interactStickerStruct != null) {
                voteStruct = interactStickerStruct.getVoteStruct();
            } else {
                voteStruct = null;
            }
            Aweme aweme = this.e;
            InteractStickerParams interactStickerParams5 = this.c;
            if (interactStickerParams5 != null && (c1665280tKN = interactStickerParams5.LJIJI) != null) {
                str5 = c1665280tKN.LIZ;
            } else {
                str5 = null;
                if (interactStickerParams5 != null) {
                }
                c1324370kSW.getClass();
                this.l = C1324370kSW.LIZ(voteStruct, aweme, str5, lValueOf);
            }
            lValueOf = Long.valueOf(interactStickerParams5.LJFF);
            c1324370kSW.getClass();
            this.l = C1324370kSW.LIZ(voteStruct, aweme, str5, lValueOf);
        }
        Context context = getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        ((FragmentActivity) context).getSupportFragmentManager().executePendingTransactions();
        VoteBottomSheetDialogFragment voteBottomSheetDialogFragment = this.l;
        if (voteBottomSheetDialogFragment != null && voteBottomSheetDialogFragment.isAdded()) {
            return;
        }
        VoteBottomSheetDialogFragment voteBottomSheetDialogFragment2 = this.l;
        if (voteBottomSheetDialogFragment2 != null && voteBottomSheetDialogFragment2.isVisible()) {
            return;
        }
        VoteBottomSheetDialogFragment voteBottomSheetDialogFragment3 = this.l;
        if (voteBottomSheetDialogFragment3 != null && voteBottomSheetDialogFragment3.isRemoving()) {
            return;
        }
        VoteBottomSheetDialogFragment voteBottomSheetDialogFragment4 = this.l;
        if (voteBottomSheetDialogFragment4 != null) {
            Context context2 = getContext();
            Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            FragmentManager supportFragmentManager = ((FragmentActivity) context2).getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            voteBottomSheetDialogFragment4.show(supportFragmentManager, "VoteBottomSheetDialogFragment");
        }
        VoteBottomSheetDialogFragment voteBottomSheetDialogFragment5 = this.l;
        if (voteBottomSheetDialogFragment5 != null) {
            voteBottomSheetDialogFragment5.setDismissListener(new InterfaceC1324410kSa() { // from class: X.0tON
                @Override // X.InterfaceC1324410kSa
                public final void onDismiss() {
                    InterfaceC1667750tOM interfaceC1667750tOM2;
                    InteractStickerParams interactStickerParams6 = this.LIZ.getInteractStickerParams();
                    if (interactStickerParams6 != null && (interfaceC1667750tOM2 = interactStickerParams6.LJIILL) != null) {
                        interfaceC1667750tOM2.LIZ();
                    }
                }
            });
        }
        InteractStickerParams interactStickerParams6 = this.c;
        if (interactStickerParams6 == null || (interfaceC1667750tOM = interactStickerParams6.LJIILL) == null) {
            return;
        }
        interfaceC1667750tOM.LJ();
    }

    public final void setAweme(Aweme aweme) {
        this.e = aweme;
    }

    public final void setBubbleWindow(PopupWindow popupWindow) {
        this.g = popupWindow;
    }

    public final void setCallback(InterfaceC1666970tN6 interfaceC1666970tN6) {
        this.p = interfaceC1666970tN6;
    }

    public final void setData(InteractStickerStruct interactStickerStruct) {
        this.a = interactStickerStruct;
    }

    public void setDefaultPosition(InteractStickerContainer interactStickerContainer) {
        C1338990kq6.LIZ(this, interactStickerContainer);
    }

    public final void setInteractStickerParams(InteractStickerParams interactStickerParams) {
        this.c = interactStickerParams;
    }

    public final void setSelf(boolean z) {
        this.d = z;
    }

    public final void setStatus(int i) {
        this.f = i;
    }

    @Override // X.InterfaceC1665500tKj
    public final void ba(InteractStickerContainer container) {
        Intrinsics.checkNotNullParameter(container, "container");
    }

    public final void setInteractSceneType(InteractSceneType interactSceneType) {
        Intrinsics.checkNotNullParameter(interactSceneType, "<set-?>");
        this.b = interactSceneType;
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        InterfaceC1666970tN6 interfaceC1666970tN6;
        super.setVisibility(i);
        if (i != 0 && (interfaceC1666970tN6 = this.p) != null) {
            interfaceC1666970tN6.LIZ();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v19, types: [X.0tOJ] */
    public C1667770tOO(Context context) throws Throwable {
        super(context, null, -1);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = InteractSceneType.VIEW;
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 1045));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 1044));
        this.k = new ArrayList();
        VoteApi.LIZ.getClass();
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(VoteApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        this.f3604m = (VoteApi) objCreate;
        this.n = new CompositeDisposable();
        Object systemService = context.getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate((LayoutInflater) systemService, R.layout.__res_0x7f0d1d7f, this, true);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.widget.FrameLayout");
        this.h = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        this.q = new InterfaceC1667730tOK() { // from class: X.0tOJ
            @Override // X.InterfaceC1667730tOK
            public final void onAnimEnd() {
                String str;
                IInteractStickerService iInteractStickerServiceLJII = InteractStickerServiceImpl.LJII();
                InteractStickerParams interactStickerParams = this.LIZ.getInteractStickerParams();
                if (interactStickerParams == null || (str = interactStickerParams.LIZLLL) == null) {
                    str = "";
                }
                iInteractStickerServiceLJII.LIZJ(this.LIZ.o, str);
            }
        };
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent;
        InterfaceC1666960tN5 interfaceC1666960tN5;
        InterfaceC1666960tN5 interfaceC1666960tN52;
        if (this.b != InteractSceneType.VIEW && this.d) {
            zOnTouchEvent = true;
            if (motionEvent != null && motionEvent.getAction() == 1) {
                final float rawX = motionEvent.getRawX();
                final float rawY = motionEvent.getRawY();
                PopupWindow popupWindow = this.g;
                if (popupWindow != null && popupWindow.isShowing()) {
                    InteractStickerParams interactStickerParams = this.c;
                    if (interactStickerParams != null && (interfaceC1666960tN52 = interactStickerParams.LJIILJJIL) != null) {
                        InteractStickerStruct interactStickerStruct = this.a;
                        if (interactStickerStruct != null) {
                            interactStickerStruct.getType();
                        }
                        interfaceC1666960tN52.LIZIZ(this, this.a, false);
                    }
                    PopupWindow popupWindow2 = this.g;
                    if (popupWindow2 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(popupWindow2);
                    }
                } else {
                    InteractStickerParams interactStickerParams2 = this.c;
                    if (interactStickerParams2 != null && (interfaceC1666960tN5 = interactStickerParams2.LJIILJJIL) != null) {
                        InteractStickerStruct interactStickerStruct2 = this.a;
                        if (interactStickerStruct2 != null) {
                            interactStickerStruct2.getType();
                        }
                        interfaceC1666960tN5.LIZIZ(this, this.a, true);
                    }
                    InterfaceC1666970tN6 interfaceC1666970tN6 = this.p;
                    if (interfaceC1666970tN6 != null) {
                        interfaceC1666970tN6.LIZ();
                    }
                    final BubbleLayout bubbleLayout = new BubbleLayout(getContext());
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                    LinearLayout linearLayout = new LinearLayout(getContext());
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, layoutParams);
                    linearLayout.setOrientation(0);
                    DmtTextView dmtTextView = new DmtTextView(getContext());
                    dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.ConstTextInverse));
                    dmtTextView.setTextSize(13.0f);
                    LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams2.topMargin = (int) UIUtils.dip2Px(getContext(), 1.0f);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtTextView, layoutParams2);
                    dmtTextView.setMaxLines(1);
                    dmtTextView.setGravity(16);
                    dmtTextView.setText(getContext().getString(R.string.__res_0x7f117a61));
                    TextPaint paint = dmtTextView.getPaint();
                    if (paint != null) {
                        paint.setFakeBoldText(true);
                    }
                    AutoRTLImageView autoRTLImageView = new AutoRTLImageView(getContext(), null);
                    autoRTLImageView.setImageResource(R.drawable.__res_0x7f084dfd);
                    linearLayout.addView(dmtTextView);
                    linearLayout.addView(autoRTLImageView);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, new ACListenerS42S0100000_4(this, 534));
                    bubbleLayout.addView(linearLayout);
                    bubbleLayout.measure(0, 0);
                    bubbleLayout.o = (bubbleLayout.getMeasuredWidth() / 2.0f) + UIUtils.dip2Px(getContext(), 7.0f);
                    bubbleLayout.p = 3;
                    final PopupWindow popupWindow3 = new PopupWindow(bubbleLayout, -2, -2);
                    TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0lea
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(popupWindow3, this, 51, (int) (((int) rawX) - (bubbleLayout.getMeasuredWidth() / 2.0f)), (int) ((((int) rawY) - bubbleLayout.getMeasuredHeight()) - UIUtils.dip2Px(this.getContext(), 56.0f)));
                        }
                    });
                    this.g = popupWindow3;
                }
            }
        } else {
            zOnTouchEvent = super.onTouchEvent(motionEvent);
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.vot2.VoteInteractStickerView", "com_ss_android_ugc_aweme_sticker_vote_VoteInteractStickerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, 0);
    }

    public final float LIZIZ(int i, int i2, boolean z) {
        float f;
        VoteStruct voteStruct;
        List<OptionsBean> options;
        OptionsBean optionsBean;
        VoteStruct voteStruct2;
        List<OptionsBean> options2;
        InteractStickerStruct interactStickerStruct = this.a;
        if (interactStickerStruct != null && (voteStruct2 = interactStickerStruct.getVoteStruct()) != null && (options2 = voteStruct2.getOptions()) != null) {
            Iterator<T> it = options2.iterator();
            long voteCount = 0;
            while (it.hasNext()) {
                voteCount += ((OptionsBean) it.next()).getVoteCount();
            }
            f = voteCount + i2;
        } else {
            f = i2;
        }
        float voteCount2 = 0.0f;
        if (f == 0.0f) {
            if (this.d) {
                return 101.0f;
            }
            return 50.0f;
        }
        InteractStickerStruct interactStickerStruct2 = this.a;
        if (interactStickerStruct2 != null && (voteStruct = interactStickerStruct2.getVoteStruct()) != null && (options = voteStruct.getOptions()) != null && (optionsBean = (OptionsBean) CollectionsKt___CollectionsKt.getOrNull(options, i)) != null) {
            voteCount2 = optionsBean.getVoteCount();
        }
        if (!z) {
            i2 = 0;
        }
        return ((voteCount2 + i2) / f) * 100;
    }

    public final void LIZ(DispathTouchEventView dispathTouchEventView, DmtTextView dmtTextView, DmtTextView dmtTextView2, int i, final boolean z) {
        float width = ((dispathTouchEventView.getWidth() - dmtTextView.getWidth()) / 2) - UIUtils.dip2Px(getContext(), 20.0f);
        if (C1069280dp5.LIZ(getContext())) {
            width = -width;
        }
        ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(dispathTouchEventView, "progress", 0, i);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(dmtTextView2, "alpha", 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(dmtTextView, "translationX", 0.0f, -width);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfInt);
        animatorSet.setDuration(300L);
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new Animator.AnimatorListener() { // from class: X.0tOL
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                InteractStickerParams interactStickerParams;
                InterfaceC1667750tOM interfaceC1667750tOM;
                Intrinsics.checkNotNullParameter(animation, "animation");
                if (z && (interactStickerParams = this.getInteractStickerParams()) != null && (interfaceC1667750tOM = interactStickerParams.LJIILL) != null) {
                    interfaceC1667750tOM.LIZIZ();
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                InterfaceC1667750tOM interfaceC1667750tOM;
                Intrinsics.checkNotNullParameter(animation, "animation");
                if (z) {
                    InteractStickerParams interactStickerParams = this.getInteractStickerParams();
                    if (interactStickerParams != null && (interfaceC1667750tOM = interactStickerParams.LJIILL) != null) {
                        interfaceC1667750tOM.LIZJ();
                    }
                    InterfaceC1667730tOK animEndListener = this.getAnimEndListener();
                    if (animEndListener != null) {
                        animEndListener.onAnimEnd();
                    }
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                InterfaceC1667750tOM interfaceC1667750tOM;
                Intrinsics.checkNotNullParameter(animation, "animation");
                if (z) {
                    InteractStickerParams interactStickerParams = this.getInteractStickerParams();
                    if (interactStickerParams != null && (interfaceC1667750tOM = interactStickerParams.LJIILL) != null) {
                        interfaceC1667750tOM.LIZJ();
                    }
                    InterfaceC1667730tOK animEndListener = this.getAnimEndListener();
                    if (animEndListener != null) {
                        animEndListener.onAnimEnd();
                    }
                }
            }
        });
        animatorSet.start();
    }

    @Override // X.InterfaceC1665500tKj
    public final void W9(InteractStickerStruct data, InteractStickerParams interactStickerParams, InteractSceneType interactSceneType, Aweme aweme, InterfaceC1666970tN6 callback) {
        User user;
        InterfaceC1667750tOM interfaceC1667750tOM;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(interactSceneType, "interactSceneType");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.a = data;
        this.b = interactSceneType;
        this.c = interactStickerParams;
        if (interactStickerParams != null) {
            user = interactStickerParams.LIZJ;
        } else {
            user = null;
        }
        this.d = C10W6.LJIL(user);
        this.e = aweme;
        this.p = callback;
        VoteStruct voteStruct = data.getVoteStruct();
        if (voteStruct != null) {
            if (TextUtils.isEmpty(voteStruct.getQuestion())) {
                getTitleTv().setVisibility(8);
            } else {
                getTitleTv().setText(voteStruct.getQuestion());
                getTitleTv().setVisibility(0);
            }
            Iterator it = ((ArrayList) this.k).iterator();
            while (it.hasNext()) {
                View view = ((C1667800tOR) it.next()).LIZIZ;
                Intrinsics.checkNotNullExpressionValue(view, "<get-itemView>(...)");
                ViewExtensionsKt.LJIIIZ(view);
            }
            ((ArrayList) this.k).clear();
            List<OptionsBean> options = voteStruct.getOptions();
            if (options != null) {
                for (final OptionsBean optionsBean : options) {
                    LinearLayout optionLinearLayout = getOptionLinearLayout();
                    LinearLayout optionLinearLayout2 = getOptionLinearLayout();
                    Intrinsics.checkNotNull(optionsBean);
                    Context context = getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    final C1667800tOR c1667800tOR = new C1667800tOR(context, optionLinearLayout2, optionsBean);
                    c1667800tOR.LJ.setAlpha(0.0f);
                    c1667800tOR.LIZJ.setClickListener(new InterfaceC1361505Ek() { // from class: X.0tOP
                        @Override // X.InterfaceC1361505Ek
                        public final void onClick() {
                            String str;
                            String str2;
                            String str3;
                            String str4;
                            String pollStickerId;
                            C1665280tKN c1665280tKN;
                            C1665280tKN c1665280tKN2;
                            C1665280tKN c1665280tKN3;
                            C1665280tKN c1665280tKN4;
                            String str5;
                            VoteStruct voteStruct2;
                            List<OptionsBean> options2;
                            OptionsBean optionsBean2;
                            VoteStruct voteStruct3;
                            InteractStickerStruct interactStickerStruct;
                            VoteStruct voteStruct4;
                            long voteId;
                            VoteStruct voteStruct5;
                            boolean z;
                            InterfaceC1667750tOM interfaceC1667750tOM2;
                            String str6;
                            C1665280tKN c1665280tKN5;
                            if (this.LIZ.getStatus() != 0) {
                                return;
                            }
                            final C1667770tOO c1667770tOO = this.LIZ;
                            int iIndexOf = ((ArrayList) c1667770tOO.k).indexOf(c1667800tOR);
                            OptionsBean optionsBean3 = optionsBean;
                            String str7 = "";
                            if (!AccountProxyService.userService().isLogin()) {
                                Context context2 = c1667770tOO.getContext();
                                Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type android.app.Activity");
                                InteractStickerParams interactStickerParams2 = c1667770tOO.c;
                                if (interactStickerParams2 == null || (c1665280tKN5 = interactStickerParams2.LJIJI) == null || (str6 = c1665280tKN5.LIZ) == null) {
                                    str6 = "";
                                }
                                AccountProxyService.showLogin(context2, str6, "");
                                return;
                            }
                            c1667770tOO.o = optionsBean3.getOptionId();
                            InteractStickerParams interactStickerParams3 = c1667770tOO.c;
                            if (interactStickerParams3 != null && (interfaceC1667750tOM2 = interactStickerParams3.LJIILL) != null) {
                                InteractStickerStruct interactStickerStruct2 = c1667770tOO.a;
                                if (interactStickerStruct2 != null) {
                                    interactStickerStruct2.getVoteStruct();
                                }
                                interfaceC1667750tOM2.LJFF(optionsBean3);
                            }
                            Iterator it2 = ((ArrayList) c1667770tOO.k).iterator();
                            int i = 0;
                            while (it2.hasNext()) {
                                Object next = it2.next();
                                int i2 = i + 1;
                                if (i < 0) {
                                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                                }
                                C1667800tOR c1667800tOR2 = (C1667800tOR) next;
                                if (i == iIndexOf) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                float fLIZIZ = c1667770tOO.LIZIZ(i, 1, z);
                                DmtTextView dmtTextView = c1667800tOR2.LJ;
                                StringBuilder sb = StringBuilderCache.get();
                                String str8 = String.format("%.0f", Arrays.copyOf(new Object[]{Float.valueOf(fLIZIZ)}, 1));
                                Intrinsics.checkNotNullExpressionValue(str8, "format(...)");
                                sb.append(str8);
                                sb.append('%');
                                dmtTextView.setText(StringBuilderCache.release(sb));
                                if (i == iIndexOf) {
                                    DispathTouchEventView dispathTouchEventView = c1667800tOR2.LIZJ;
                                    Intrinsics.checkNotNullExpressionValue(dispathTouchEventView, "<get-pbQuestionView>(...)");
                                    DmtTextView dmtTextView2 = c1667800tOR2.LIZLLL;
                                    Intrinsics.checkNotNullExpressionValue(dmtTextView2, "<get-questionTextView>(...)");
                                    DmtTextView dmtTextView3 = c1667800tOR2.LJ;
                                    Intrinsics.checkNotNullExpressionValue(dmtTextView3, "<get-questionPercentTextView>(...)");
                                    dispathTouchEventView.setProgressDrawable(c1667770tOO.getResources().getDrawable(R.drawable.__res_0x7f087491));
                                    c1667770tOO.LIZ(dispathTouchEventView, dmtTextView2, dmtTextView3, (int) fLIZIZ, true);
                                } else {
                                    DispathTouchEventView dispathTouchEventView2 = c1667800tOR2.LIZJ;
                                    Intrinsics.checkNotNullExpressionValue(dispathTouchEventView2, "<get-pbQuestionView>(...)");
                                    DmtTextView dmtTextView4 = c1667800tOR2.LIZLLL;
                                    Intrinsics.checkNotNullExpressionValue(dmtTextView4, "<get-questionTextView>(...)");
                                    DmtTextView dmtTextView5 = c1667800tOR2.LJ;
                                    Intrinsics.checkNotNullExpressionValue(dmtTextView5, "<get-questionPercentTextView>(...)");
                                    dispathTouchEventView2.setProgressDrawable(c1667770tOO.getResources().getDrawable(R.drawable.__res_0x7f087493));
                                    c1667770tOO.LIZ(dispathTouchEventView2, dmtTextView4, dmtTextView5, (int) fLIZIZ, false);
                                }
                                i = i2;
                            }
                            c1667770tOO.f = iIndexOf + 1;
                            Long lValueOf = Long.valueOf(optionsBean3.getOptionId());
                            String str9 = null;
                            if (lValueOf != null && (interactStickerStruct = c1667770tOO.a) != null && (voteStruct4 = interactStickerStruct.getVoteStruct()) != null && Long.valueOf(voteStruct4.getVoteId()) != null) {
                                VoteApi voteApi = c1667770tOO.f3604m;
                                InteractStickerStruct interactStickerStruct3 = c1667770tOO.a;
                                if (interactStickerStruct3 != null && (voteStruct5 = interactStickerStruct3.getVoteStruct()) != null) {
                                    voteId = voteStruct5.getVoteId();
                                } else {
                                    voteId = 0;
                                }
                                voteApi.vote(voteId, lValueOf.longValue()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<VoteResponse>() { // from class: X.0tOS
                                    @Override // io.reactivex.Observer
                                    public final void onComplete() {
                                    }

                                    @Override // io.reactivex.Observer
                                    public final void onError(Throwable e) {
                                        Intrinsics.checkNotNullParameter(e, "e");
                                    }

                                    @Override // io.reactivex.Observer
                                    public final void onNext(VoteResponse t2) {
                                        Intrinsics.checkNotNullParameter(t2, "t");
                                    }

                                    @Override // io.reactivex.Observer
                                    public final void onSubscribe(Disposable d) {
                                        Intrinsics.checkNotNullParameter(d, "d");
                                        c1667770tOO.n.add(d);
                                    }
                                });
                            }
                            InteractStickerStruct interactStickerStruct4 = c1667770tOO.a;
                            if (interactStickerStruct4 != null && (voteStruct3 = interactStickerStruct4.getVoteStruct()) != null) {
                                voteStruct3.setSelectOptionId(optionsBean3.getOptionId());
                            }
                            InteractStickerStruct interactStickerStruct5 = c1667770tOO.a;
                            if (interactStickerStruct5 != null && (voteStruct2 = interactStickerStruct5.getVoteStruct()) != null && (options2 = voteStruct2.getOptions()) != null && (optionsBean2 = (OptionsBean) CollectionsKt___CollectionsKt.getOrNull(options2, iIndexOf)) != null) {
                                optionsBean2.setVoteCount(optionsBean3.getVoteCount() + 1);
                            }
                            if (iIndexOf != 0) {
                                if (iIndexOf != 1) {
                                    if (iIndexOf != 2) {
                                        if (iIndexOf != 3) {
                                            str = "";
                                        } else {
                                            str = "D";
                                        }
                                    } else {
                                        str = "C";
                                    }
                                } else {
                                    str = "B";
                                }
                            } else {
                                str = "A";
                            }
                            InteractStickerParams interactStickerParams4 = c1667770tOO.c;
                            if (interactStickerParams4 != null && (str5 = interactStickerParams4.LJI) != null && str5.length() != 0) {
                                IInteractStickerService iInteractStickerServiceLJII = InteractStickerServiceImpl.LJII();
                                Context context3 = c1667770tOO.getContext();
                                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                                iInteractStickerServiceLJII.LIZIZ(context3, str, c1667770tOO.c);
                            }
                            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                            InteractStickerParams interactStickerParams5 = c1667770tOO.c;
                            if (interactStickerParams5 != null && (c1665280tKN4 = interactStickerParams5.LJIJI) != null) {
                                str2 = c1665280tKN4.LIZJ;
                            } else {
                                str2 = null;
                            }
                            eventMapBuilderNewBuilder.appendParam("group_id", str2);
                            InteractStickerParams interactStickerParams6 = c1667770tOO.c;
                            if (interactStickerParams6 != null && (c1665280tKN3 = interactStickerParams6.LJIJI) != null) {
                                str3 = c1665280tKN3.LIZIZ;
                            } else {
                                str3 = null;
                            }
                            eventMapBuilderNewBuilder.appendParam("author_id", str3);
                            InteractStickerParams interactStickerParams7 = c1667770tOO.c;
                            if (interactStickerParams7 != null && (c1665280tKN2 = interactStickerParams7.LJIJI) != null) {
                                str4 = c1665280tKN2.LIZLLL;
                            } else {
                                str4 = null;
                            }
                            eventMapBuilderNewBuilder.appendParam("log_pb", str4);
                            InteractStickerParams interactStickerParams8 = c1667770tOO.c;
                            if (interactStickerParams8 != null && (c1665280tKN = interactStickerParams8.LJIJI) != null) {
                                str9 = c1665280tKN.LIZ;
                            }
                            eventMapBuilderNewBuilder.appendParam("enter_from", str9);
                            StickerAttrStruct stickerAttrStructLIZJ = C1338670kpa.LIZJ(c1667770tOO.a);
                            if (stickerAttrStructLIZJ != null && (pollStickerId = stickerAttrStructLIZJ.getPollStickerId()) != null) {
                                str7 = pollStickerId;
                            }
                            eventMapBuilderNewBuilder.appendParam("prop_id", str7);
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("guest_poll_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sticker.vote.VoteInteractStickerView", "com.ss.android.ugc.aweme.sticker.vote.VoteInteractStickerView", "mobClick", "()V", "0");
                        }
                    });
                    ViewCompat.setElevation(c1667800tOR.LIZIZ, UIUtils.dip2Px(getContext(), 4.0f));
                    ((ArrayList) this.k).add(c1667800tOR);
                    optionLinearLayout.addView(c1667800tOR.LIZIZ);
                }
            }
            Iterator it2 = ((ArrayList) this.k).iterator();
            while (it2.hasNext()) {
                C1667800tOR c1667800tOR2 = (C1667800tOR) it2.next();
                DmtTextView dmtTextView = c1667800tOR2.LIZLLL;
                String optionText = c1667800tOR2.LIZ.getOptionText();
                if (optionText == null) {
                    optionText = c1667800tOR2.LIZ.getPostOption();
                }
                dmtTextView.setText(optionText);
            }
        }
        this.f = getVoteStatus();
        if (interactSceneType != InteractSceneType.VIEW) {
            TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0tOQ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws Resources.NotFoundException {
                    Drawable drawable;
                    C1667770tOO c1667770tOO = this.a;
                    int status = c1667770tOO.getStatus();
                    int i = R.drawable.__res_0x7f087493;
                    float f = 0.0f;
                    if (status != -1) {
                        if (status != 0) {
                            int i2 = status - 1;
                            Iterator it3 = ((ArrayList) c1667770tOO.k).iterator();
                            int i3 = 0;
                            while (it3.hasNext()) {
                                Object next = it3.next();
                                int i4 = i3 + 1;
                                if (i3 < 0) {
                                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                                }
                                C1667800tOR c1667800tOR3 = (C1667800tOR) next;
                                DispathTouchEventView dispathTouchEventView = c1667800tOR3.LIZJ;
                                if (i3 == i2) {
                                    drawable = c1667770tOO.getResources().getDrawable(R.drawable.__res_0x7f087491);
                                } else {
                                    drawable = c1667770tOO.getResources().getDrawable(i);
                                }
                                dispathTouchEventView.setProgressDrawable(drawable);
                                float fLIZIZ = c1667770tOO.LIZIZ(i3, 0, true);
                                DmtTextView dmtTextView2 = c1667800tOR3.LJ;
                                StringBuilder sb = StringBuilderCache.get();
                                String str = String.format("%.0f", Arrays.copyOf(new Object[]{Float.valueOf(fLIZIZ)}, 1));
                                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                                sb.append(str);
                                sb.append('%');
                                dmtTextView2.setText(StringBuilderCache.release(sb));
                                DispathTouchEventView dispathTouchEventView2 = c1667800tOR3.LIZJ;
                                Intrinsics.checkNotNullExpressionValue(dispathTouchEventView2, "<get-pbQuestionView>(...)");
                                DmtTextView dmtTextView3 = c1667800tOR3.LJ;
                                Intrinsics.checkNotNullExpressionValue(dmtTextView3, "<get-questionPercentTextView>(...)");
                                dispathTouchEventView2.setProgress((int) fLIZIZ);
                                dmtTextView3.setAlpha(1.0f);
                                i3 = i4;
                                i = R.drawable.__res_0x7f087493;
                            }
                            return;
                        }
                        Iterator it4 = ((ArrayList) c1667770tOO.k).iterator();
                        while (it4.hasNext()) {
                            C1667800tOR c1667800tOR4 = (C1667800tOR) it4.next();
                            DispathTouchEventView dispathTouchEventView3 = c1667800tOR4.LIZJ;
                            Intrinsics.checkNotNullExpressionValue(dispathTouchEventView3, "<get-pbQuestionView>(...)");
                            DmtTextView dmtTextView4 = c1667800tOR4.LIZLLL;
                            Intrinsics.checkNotNullExpressionValue(dmtTextView4, "<get-questionTextView>(...)");
                            DmtTextView dmtTextView5 = c1667800tOR4.LJ;
                            Intrinsics.checkNotNullExpressionValue(dmtTextView5, "<get-questionPercentTextView>(...)");
                            dispathTouchEventView3.setProgress(0);
                            dmtTextView5.setAlpha(0.0f);
                            dmtTextView4.setTranslationX(0.0f);
                        }
                        return;
                    }
                    Iterator it5 = ((ArrayList) c1667770tOO.k).iterator();
                    int i5 = 0;
                    while (it5.hasNext()) {
                        Object next2 = it5.next();
                        int i6 = i5 + 1;
                        if (i5 < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        C1667800tOR c1667800tOR5 = (C1667800tOR) next2;
                        c1667800tOR5.LIZLLL.setVisibility(0);
                        c1667800tOR5.LIZJ.setProgressDrawable(c1667770tOO.getResources().getDrawable(R.drawable.__res_0x7f087493));
                        float fLIZIZ2 = c1667770tOO.LIZIZ(i5, 0, true);
                        if (fLIZIZ2 == 101.0f) {
                            DmtTextView dmtTextView6 = c1667800tOR5.LJ;
                            StringBuilder sb2 = StringBuilderCache.get();
                            String str2 = String.format("%.0f", Arrays.copyOf(new Object[]{Float.valueOf(f)}, 1));
                            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                            sb2.append(str2);
                            sb2.append('%');
                            dmtTextView6.setText(StringBuilderCache.release(sb2));
                            DispathTouchEventView dispathTouchEventView4 = c1667800tOR5.LIZJ;
                            Intrinsics.checkNotNullExpressionValue(dispathTouchEventView4, "<get-pbQuestionView>(...)");
                            DmtTextView dmtTextView7 = c1667800tOR5.LJ;
                            Intrinsics.checkNotNullExpressionValue(dmtTextView7, "<get-questionPercentTextView>(...)");
                            dispathTouchEventView4.setProgress(0);
                            dmtTextView7.setAlpha(1.0f);
                        } else {
                            DmtTextView dmtTextView8 = c1667800tOR5.LJ;
                            StringBuilder sb3 = StringBuilderCache.get();
                            String str3 = String.format("%.0f", Arrays.copyOf(new Object[]{Float.valueOf(fLIZIZ2)}, 1));
                            Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                            sb3.append(str3);
                            sb3.append('%');
                            dmtTextView8.setText(StringBuilderCache.release(sb3));
                            DispathTouchEventView dispathTouchEventView5 = c1667800tOR5.LIZJ;
                            Intrinsics.checkNotNullExpressionValue(dispathTouchEventView5, "<get-pbQuestionView>(...)");
                            DmtTextView dmtTextView9 = c1667800tOR5.LJ;
                            Intrinsics.checkNotNullExpressionValue(dmtTextView9, "<get-questionPercentTextView>(...)");
                            dispathTouchEventView5.setProgress((int) fLIZIZ2);
                            dmtTextView9.setAlpha(1.0f);
                        }
                        i5 = i6;
                        f = 0.0f;
                    }
                }
            });
            if (!this.d) {
                Iterator it3 = ((ArrayList) this.k).iterator();
                while (it3.hasNext()) {
                    C1667800tOR c1667800tOR3 = (C1667800tOR) it3.next();
                    DispathTouchEventView dispathTouchEventView = c1667800tOR3.LIZJ;
                    dispathTouchEventView.getClass();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dispathTouchEventView, new ACListenerS40S0100000_2(dispathTouchEventView, 4079));
                    DispathTouchEventView dispathTouchEventView2 = c1667800tOR3.LIZJ;
                    if (interactStickerParams != null) {
                        interfaceC1667750tOM = interactStickerParams.LJIILL;
                    } else {
                        interfaceC1667750tOM = null;
                    }
                    dispathTouchEventView2.setListener(interfaceC1667750tOM);
                }
            }
            if (interactStickerParams != null && interactStickerParams.LJ) {
                LIZJ();
            }
        }
    }

    @Override // X.InterfaceC1665500tKj
    public final void Y9(InteractStickerStruct struct, NormalTrackTimeStamp location, C1665620tKv containerPosition, InteractStickerContainer container, int i, int i2, Integer num) {
        Intrinsics.checkNotNullParameter(struct, "struct");
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(containerPosition, "containerPosition");
        Intrinsics.checkNotNullParameter(container, "container");
        C1338990kq6.LIZJ(this, struct, location, containerPosition, container, i, i2);
        containerPosition.LJ.getClass();
    }
}
