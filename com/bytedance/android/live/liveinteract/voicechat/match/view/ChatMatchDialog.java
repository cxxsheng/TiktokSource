package com.bytedance.android.live.liveinteract.voicechat.match.view;

import O.O;
import X.C0C7G;
import X.C0C7H;
import X.C0Q6W;
import X.C0XNL;
import X.C1058203yD;
import X.C1472005il;
import X.C1596160rWt;
import X.C1621630sBy;
import X.C1777606qx;
import X.C274780Aj3;
import X.C302750Bn4;
import X.C302780Bn7;
import X.C302800Bn9;
import X.C302840BnD;
import X.C302860BnF;
import X.C302890BnI;
import X.C668970Q5s;
import X.InterfaceC1461790o2A;
import X.InterfaceC1698806eF;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS43S0100000_6;
import Y.AObjectS146S0100000_6;
import Y.AObjectS97S0101000_6;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.api.chatroom.model.LinkMatchType;
import com.bytedance.android.live.liveinteract.plantform.model.ListUserTag;
import com.bytedance.android.live.liveinteract.voicechat.match.logger.ChatMatchFailReason;
import com.bytedance.android.live.liveinteract.voicechat.match.logger.JumpType;
import com.bytedance.android.live.liveinteract.voicechat.match.view.ChatMatchDialog;
import com.bytedance.android.live.liveinteract.voicechat.match.viewmodel.ChatMatchViewModel;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.chatroom.model.IFastMatchData;
import com.bytedance.android.livesdk.chatroom.model.IFastMatchResultTag;
import com.bytedance.android.livesdk.config.link.VideoTalkIntegrationUtils;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import com.bytedance.android.livesdk.utils.StringLimitUtils;
import com.bytedance.android.livesdk.widget.desc.CountDownWithDescTextView;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS531S0200000_6;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes52.dex */
public final class ChatMatchDialog extends LiveDialogFragment {
    public static final C302780Bn7 Companion = new C302780Bn7();
    public InterfaceC1698806eF<Integer> applyStateObserver;
    public HSImageView avatarAnim;
    public final String avatarAnimUrl;
    public HSImageView avatarGenderView;
    public LinearLayout avatarListView;
    public TextView avatarNameView;
    public TextView avatarTag;
    public LinearLayout avatarTopicListView;
    public ConstraintLayout body;
    public FrameLayout bodyWithRematch;
    public CountDownWithDescTextView btn;
    public TextView cancelBtn;
    public View centerGuideline;
    public ConstraintLayout chatMatchContainer;
    public C302860BnF chatMatchController;
    public DataCenter dataCenter;
    public ValueAnimator dialogHeightAnim;
    public TextView fastMatchTipTv;
    public boolean fromApplyReason;
    public C302840BnD guestAvatarAdapter;
    public RecyclerView guestAvatarRv;
    public boolean isAnchor;
    public boolean isPrepareApplyMode;
    public ImageView ivGender;
    public HSImageView ivHead;
    public ImageView ivSuccess;
    public TextView linkGuestNum;
    public C302750Bn4 logger;
    public CountDownWithDescTextView matchGoBtn;
    public TextView moreRoomBtn;
    public boolean needVibratorAfterViewCreated;
    public TextView rematchBtn;
    public IRoom room;
    public View splitLine;
    public IText titleText;
    public LinearLayout topView;
    public LinearLayout topicListBody;
    public HSImageView ttliveAvatarView;
    public TextView tvBodyDes;
    public TextView tvBodyTitle;
    public TextView tvCancel;
    public TextView tvMatchTitle;
    public ChatMatchViewModel vm;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public final int male = 1;
    public final int female = 2;
    public final C302800Bn9 vibratorUtils = new C302800Bn9();
    public final String fastMatchIconUrl = "https://lf3-webcastcdn-tos.douyinstatic.com/obj/live-android/fast_match_icon_style_v2.webp";

    public final InterfaceC1698806eF<Integer> getApplyStateObserver() {
        return this.applyStateObserver;
    }

    public final DataCenter getDataCenter() {
        return this.dataCenter;
    }

    public final int getFemale() {
        return this.female;
    }

    public final boolean getFromApplyReason() {
        return this.fromApplyReason;
    }

    public final C302750Bn4 getLogger() {
        return this.logger;
    }

    public final int getMale() {
        return this.male;
    }

    public final IRoom getRoom() {
        return this.room;
    }

    public final IText getTitleText() {
        return this.titleText;
    }

    public final ChatMatchViewModel getVm() {
        return this.vm;
    }

    public final boolean isPrepareApplyMode() {
        return this.isPrepareApplyMode;
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    private final void initObserver() {
        matchingStateObserver();
        matchDataObserver();
        displayTextObserver();
        prepareApplyObserver();
        prepareApplyCancelObserver();
    }

    public final void dismissChatMatchDialog() {
        if (isShowing()) {
            dismiss();
        }
    }

    public final void prepareApply() {
        ChatMatchViewModel chatMatchViewModel;
        IRoom iRoom = this.room;
        if (iRoom != null && (chatMatchViewModel = this.vm) != null) {
            chatMatchViewModel.bl1(iRoom);
        }
    }

    public final void prepareApplyCancel() {
        ChatMatchViewModel chatMatchViewModel;
        IRoom iRoom = this.room;
        if (iRoom != null && (chatMatchViewModel = this.vm) != null) {
            chatMatchViewModel.cl1(iRoom);
        }
    }

    private final void displayTextObserver() {
        MutableLiveData<IText> mutableLiveData;
        ChatMatchViewModel chatMatchViewModel = this.vm;
        if (chatMatchViewModel != null && (mutableLiveData = chatMatchViewModel.j) != null) {
            mutableLiveData.observe(this, new AObjectS146S0100000_6(this, 38));
        }
    }

    private final void matchDataObserver() {
        MutableLiveData<IFastMatchData> mutableLiveData;
        ChatMatchViewModel chatMatchViewModel = this.vm;
        if (chatMatchViewModel != null && (mutableLiveData = chatMatchViewModel.d) != null) {
            IFastMatchData value = mutableLiveData.getValue();
            if (value != null) {
                updateMatchedStyleV2(value);
            }
            mutableLiveData.observe(this, new AObjectS146S0100000_6(this, 39));
        }
    }

    private final void prepareApplyCancelObserver() {
        MutableLiveData<Boolean> mutableLiveData;
        ChatMatchViewModel chatMatchViewModel = this.vm;
        if (chatMatchViewModel != null && (mutableLiveData = chatMatchViewModel.l) != null) {
            mutableLiveData.observe(this, new AObjectS146S0100000_6(this, 41));
        }
    }

    private final void prepareApplyObserver() {
        MutableLiveData<Boolean> mutableLiveData;
        ChatMatchViewModel chatMatchViewModel = this.vm;
        if (chatMatchViewModel != null && (mutableLiveData = chatMatchViewModel.k) != null) {
            mutableLiveData.observe(this, new AObjectS146S0100000_6(this, 42));
        }
    }

    private final boolean shouldHideTopView() {
        boolean zLJIILJJIL = C0C7H.LJIIJ().LJIILJJIL();
        if (!this.fromApplyReason && zLJIILJJIL) {
            return false;
        }
        return true;
    }

    public ChatMatchDialog() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append("lf1-webcastcdn-tos.douyinstatic.com");
        sb.append("/obj/live-android/ttlive_multi_link_fast_match_avatar_animation.webp");
        this.avatarAnimUrl = StringBuilderCache.release(sb);
        this.applyStateObserver = new InterfaceC1698806eF() { // from class: X.0Bn3
            @Override // X.InterfaceC1698806eF
            public final void onChanged(Object obj) {
                MutableLiveData<Boolean> mutableLiveData;
                ChatMatchViewModel vm;
                C302750Bn4 logger;
                Integer num = (Integer) obj;
                if (num != null) {
                    ChatMatchDialog chatMatchDialog = this.a;
                    int iIntValue = num.intValue();
                    if (iIntValue == 2) {
                        ChatMatchViewModel vm2 = chatMatchDialog.getVm();
                        if (vm2 != null && (mutableLiveData = vm2.e) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE) && (vm = chatMatchDialog.getVm()) != null && (logger = chatMatchDialog.getLogger()) != null) {
                            logger.LIZIZ(C302890BnI.LIZIZ(vm.h.getValue(), vm.i.getValue()).getValue(), ChatMatchFailReason.OCCUPATION.getValue());
                        }
                        ChatMatchViewModel vm3 = chatMatchDialog.getVm();
                        if (vm3 != null) {
                            vm3.release();
                        }
                        chatMatchDialog.dismissChatMatchDialog();
                    }
                    chatMatchDialog.updateApplyText(iIntValue);
                }
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void adjustApplyText() {
        Integer num;
        if (this.isPrepareApplyMode) {
            updateApplyText(VideoTalkIntegrationUtils.INSTANCE.isAudienceHasPrepareApplyed(this.dataCenter) ? 1 : 0);
            return;
        }
        if (C0C7H.LJIIJ().LJIILJJIL()) {
            num = (Integer) C0C7H.LJIIJ().LIZIZ;
        } else {
            num = -1;
        }
        Intrinsics.checkNotNull(num);
        updateApplyText(num.intValue());
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void getUserWaitingRankPosition() {
        IRoom iRoom = this.room;
        if (iRoom != null && this.titleText == null) {
            Integer num = (Integer) C0C7H.LJIIJ().LIZIZ;
            if (num == null || num.intValue() != 2) {
                ImageView imageView = this.ivSuccess;
                if (imageView != null) {
                    imageView.setVisibility(8);
                }
                ChatMatchViewModel chatMatchViewModel = this.vm;
                if (chatMatchViewModel != null) {
                    chatMatchViewModel.Zk1(iRoom);
                }
            }
        }
    }

    private final void initMatchResultStyle() {
        if (C668970Q5s.LJJJJJ().getFastMatchRecommendRoomOpt()) {
            LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d38dd, (ViewGroup) _$_findCachedViewById(R.id.b2f));
        } else {
            LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d38dc, (ViewGroup) _$_findCachedViewById(R.id.b2f));
        }
    }

    public final void hideKeyBoard() {
        Dialog dialog;
        View currentFocus;
        InputMethodManager inputMethodManager;
        Dialog dialog2 = getDialog();
        Context context = getContext();
        if (dialog2 != null && context != null && (dialog = getDialog()) != null && (currentFocus = dialog.getCurrentFocus()) != null && (inputMethodManager = (InputMethodManager) context.getSystemService("input_method")) != null && inputMethodManager.isActive()) {
            inputMethodManager.hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        ValueAnimator valueAnimator = this.dialogHeightAnim;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            valueAnimator.removeAllListeners();
            valueAnimator.removeAllUpdateListeners();
            valueAnimator.cancel();
        }
        C0C7H.LJIIJ().LJIIIZ(this.applyStateObserver);
        C302800Bn9 c302800Bn9 = this.vibratorUtils;
        Vibrator vibrator = c302800Bn9.LIZ;
        if (vibrator != null) {
            vibrator.cancel();
            c302800Bn9.LIZ = null;
        }
        ChatMatchViewModel chatMatchViewModel = this.vm;
        if (chatMatchViewModel != null) {
            chatMatchViewModel.release();
        }
    }

    public final void openMatchRoomAnchorProfile() {
        MutableLiveData<IFastMatchData> mutableLiveData;
        IFastMatchData value;
        IBaseUser matchedUser;
        ChatMatchViewModel chatMatchViewModel = this.vm;
        if (chatMatchViewModel != null && (mutableLiveData = chatMatchViewModel.d) != null && (value = mutableLiveData.getValue()) != null && (matchedUser = value.getMatchedUser()) != null) {
            UserProfileEvent userProfileEvent = new UserProfileEvent(matchedUser.getIdString());
            userProfileEvent.user = matchedUser;
            DataCenter dataCenter = this.dataCenter;
            if (dataCenter != null) {
                dataCenter.lambda$put$1("cmd_show_user_profile", userProfileEvent);
            }
        }
    }

    public final void setFastMatchIcon() {
        if (C0Q6W.LJ().totalOptEnable()) {
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(this.fastMatchIconUrl);
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
            AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build();
            HSImageView hSImageView = this.ivHead;
            if (hSImageView != null) {
                hSImageView.setController(abstractDraweeControllerBuild);
                return;
            }
            return;
        }
        HSImageView hSImageView2 = this.ivHead;
        if (hSImageView2 == null) {
            return;
        }
        hSImageView2.setImageResource(R.drawable.__res_0x7f086d8d);
    }

    private final void initOnClickListener() {
        TextView textView = this.tvCancel;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS43S0100000_6(this, 183));
        }
        CountDownWithDescTextView countDownWithDescTextView = this.btn;
        if (countDownWithDescTextView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(countDownWithDescTextView, new ACListenerS43S0100000_6(this, 184));
        }
        TextView textView2 = this.cancelBtn;
        if (textView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS43S0100000_6(this, 185));
        }
        TextView textView3 = this.rematchBtn;
        if (textView3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView3, new View.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.voicechat.match.view.ChatMatchDialog.initOnClickListener.4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, AnonymousClass4.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(AnonymousClass4 anonymousClass4, View view) {
                    C302750Bn4 logger;
                    ChatMatchViewModel vm = ChatMatchDialog.this.getVm();
                    if (vm != null && (logger = ChatMatchDialog.this.getLogger()) != null) {
                        logger.LIZ(C302890BnI.LIZIZ(vm.h.getValue(), vm.i.getValue()).getValue(), LinkMatchType.TRY_AGAIN.getValue());
                    }
                    Dialog dialog = ChatMatchDialog.this.getDialog();
                    if (dialog != null) {
                        dialog.setCanceledOnTouchOutside(true);
                    }
                    ChatMatchDialog chatMatchDialog = ChatMatchDialog.this;
                    String simpleName = null;
                    chatMatchDialog.adjustDialogHeightWithAnim(null, new ALambdaS837S0100000_6(chatMatchDialog, 131));
                    C302750Bn4 logger2 = ChatMatchDialog.this.getLogger();
                    if (logger2 != null) {
                        logger2.LIZLLL(0, true);
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(anonymousClass4.toString());
                            sb.append(',');
                            if (view != null) {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.voi1.mat3.v.ChatMatchDialog$initOnClickListener$4", "com_bytedance_android_live_liveinteract_voicechat_match_view_ChatMatchDialog$initOnClickListener$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        if (C668970Q5s.LJJJJJ().getFastMatchRecommendRoomOpt()) {
            TextView textView4 = this.moreRoomBtn;
            if (textView4 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView4, new ACListenerS43S0100000_6(this, 186));
            }
            HSImageView hSImageView = this.ttliveAvatarView;
            if (hSImageView != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(hSImageView, new ACListenerS40S0100000_2(this, 426));
            }
        }
        CountDownWithDescTextView countDownWithDescTextView2 = this.matchGoBtn;
        if (countDownWithDescTextView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(countDownWithDescTextView2, new ACListenerS43S0100000_6(this, 187));
        }
    }

    private final void matchingStateObserver() {
        MutableLiveData<Boolean> mutableLiveData;
        C302750Bn4 c302750Bn4;
        ChatMatchViewModel chatMatchViewModel = this.vm;
        if (chatMatchViewModel != null && (mutableLiveData = chatMatchViewModel.e) != null) {
            if (Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.FALSE) && (c302750Bn4 = this.logger) != null) {
                c302750Bn4.LIZJ(LinkMatchType.MATCH.getValue());
            }
            Boolean value = mutableLiveData.getValue();
            Boolean bool = Boolean.TRUE;
            updateMatching(Intrinsics.areEqual(value, bool));
            if (Intrinsics.areEqual(mutableLiveData.getValue(), bool)) {
                ImageView imageView = this.ivSuccess;
                if (imageView != null) {
                    imageView.setVisibility(8);
                }
            } else {
                ImageView imageView2 = this.ivSuccess;
                if (imageView2 != null) {
                    imageView2.setVisibility(0);
                }
            }
            mutableLiveData.observe(this, new AObjectS146S0100000_6(this, 40));
        }
    }

    private final void updateMatchingUIVisibility() {
        LinearLayout linearLayout = this.topView;
        if (linearLayout != null) {
            UtilityKotlinExtentionsKt.LJIJI(linearLayout);
        }
        View view = this.splitLine;
        if (view != null) {
            UtilityKotlinExtentionsKt.LJIJI(view);
        }
        ConstraintLayout constraintLayout = this.body;
        if (constraintLayout != null) {
            UtilityKotlinExtentionsKt.LJIL(constraintLayout);
        }
        ConstraintLayout constraintLayout2 = this.body;
        if (constraintLayout2 != null) {
            constraintLayout2.setBackgroundResource(0);
        }
        UIUtils.updateLayoutMargin(this.body, -3, C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070b6d), -3, C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070b6d));
        HSImageView hSImageView = this.ivHead;
        if (hSImageView != null) {
            UtilityKotlinExtentionsKt.LJIL(hSImageView);
        }
        TextView textView = this.fastMatchTipTv;
        if (textView != null) {
            UtilityKotlinExtentionsKt.LJIL(textView);
        }
        CountDownWithDescTextView countDownWithDescTextView = this.btn;
        if (countDownWithDescTextView != null) {
            UtilityKotlinExtentionsKt.LJIL(countDownWithDescTextView);
        }
        ImageView imageView = this.ivGender;
        if (imageView != null) {
            UtilityKotlinExtentionsKt.LJIJI(imageView);
        }
        TextView textView2 = this.tvBodyTitle;
        if (textView2 != null) {
            UtilityKotlinExtentionsKt.LJIJI(textView2);
        }
        TextView textView3 = this.tvBodyDes;
        if (textView3 != null) {
            UtilityKotlinExtentionsKt.LJIJI(textView3);
        }
        LinearLayout linearLayout2 = this.topicListBody;
        if (linearLayout2 != null) {
            UtilityKotlinExtentionsKt.LJIJI(linearLayout2);
        }
        FrameLayout frameLayout = this.bodyWithRematch;
        if (frameLayout != null) {
            UtilityKotlinExtentionsKt.LJIJI(frameLayout);
        }
    }

    public final void openMoreRoomDialog() {
        MutableLiveData<IFastMatchData> mutableLiveData;
        IFastMatchData value;
        String fastMatchRecommendRoomSchema = C668970Q5s.LJJJJJ().getFastMatchRecommendRoomSchema();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ChatMatchViewModel chatMatchViewModel = this.vm;
        if (chatMatchViewModel != null && (mutableLiveData = chatMatchViewModel.d) != null && (value = mutableLiveData.getValue()) != null) {
            linkedHashMap.put("matched_room_id", String.valueOf(value.getMatchedRoomId()));
        }
        String strLIZIZ = C1472005il.LIZIZ(fastMatchRecommendRoomSchema, linkedHashMap);
        IBaseLiveActionHandler iBaseLiveActionHandler = (IBaseLiveActionHandler) ServiceManager.getService(IBaseLiveActionHandler.class);
        if (iBaseLiveActionHandler != null) {
            iBaseLiveActionHandler.handle(getContext(), strLIZIZ);
        }
        dismissChatMatchDialog();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void startMatch() {
        Integer num;
        if (C0C7H.LJIIJ().LJIILJJIL()) {
            num = (Integer) C0C7H.LJIIJ().LIZIZ;
        } else {
            num = -1;
        }
        Intrinsics.checkNotNull(num);
        updateApplyText(num.intValue());
        final ChatMatchViewModel chatMatchViewModel = this.vm;
        if (chatMatchViewModel == null || Intrinsics.areEqual(chatMatchViewModel.e.getValue(), Boolean.TRUE)) {
            return;
        }
        if (chatMatchViewModel.g.getValue() != null) {
            View view = getView();
            if (view != null) {
                TimonTransmit.android_view_View_post(view, new Runnable() { // from class: com.bytedance.android.live.liveinteract.voicechat.match.view.ChatMatchDialog$startMatch$1$1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ChatMatchDialog chatMatchDialog = this;
                        chatMatchDialog.adjustDialogHeightWithAnim(null, new ALambdaS531S0200000_6(chatMatchViewModel, chatMatchDialog, 19));
                    }
                });
                return;
            }
            return;
        }
        chatMatchViewModel.fl1(0, this.room, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void startMatchForShake() {
        Integer num;
        if (C0C7H.LJIIJ().LJIILJJIL()) {
            num = (Integer) C0C7H.LJIIJ().LIZIZ;
        } else {
            num = -1;
        }
        Intrinsics.checkNotNull(num);
        updateApplyText(num.intValue());
        final ChatMatchViewModel chatMatchViewModel = this.vm;
        if (chatMatchViewModel == null || Intrinsics.areEqual(chatMatchViewModel.e.getValue(), Boolean.TRUE)) {
            return;
        }
        if (getContext() != null) {
            startVibratorForMatch(0);
        } else {
            this.needVibratorAfterViewCreated = true;
        }
        if (chatMatchViewModel.g.getValue() != null) {
            View view = getView();
            if (view != null) {
                TimonTransmit.android_view_View_post(view, new Runnable() { // from class: com.bytedance.android.live.liveinteract.voicechat.match.view.ChatMatchDialog$startMatchForShake$1$1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ChatMatchDialog chatMatchDialog = this;
                        chatMatchDialog.adjustDialogHeightWithAnim(null, new ALambdaS531S0200000_6(chatMatchViewModel, chatMatchDialog, 20));
                    }
                });
                return;
            }
            return;
        }
        chatMatchViewModel.fl1(1, this.room, false);
    }

    public final void setDataCenter(DataCenter dataCenter) {
        this.dataCenter = dataCenter;
    }

    public final void setFromApplyReason(boolean z) {
        this.fromApplyReason = z;
    }

    public final void setLogger(C302750Bn4 c302750Bn4) {
        this.logger = c302750Bn4;
    }

    public final void setPrepareApplyMode(boolean z) {
        this.isPrepareApplyMode = z;
    }

    public final void setRoom(IRoom iRoom) {
        this.room = iRoom;
    }

    public final void setTitleText(IText iText) {
        this.titleText = iText;
    }

    public final void setVm(ChatMatchViewModel chatMatchViewModel) {
        this.vm = chatMatchViewModel;
    }

    public final void setApplyStateObserver(InterfaceC1698806eF<Integer> interfaceC1698806eF) {
        Intrinsics.checkNotNullParameter(interfaceC1698806eF, "<set-?>");
        this.applyStateObserver = interfaceC1698806eF;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
    }

    private final void updateAvatarAnim(HSImageView hSImageView) {
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(this.avatarAnimUrl);
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
        hSImageView.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
    }

    public final void jumpIfNeed(Integer num) {
        C302860BnF c302860BnF;
        if (num != null && num.intValue() <= 0 && (c302860BnF = this.chatMatchController) != null) {
            C302860BnF.LIZ(c302860BnF, JumpType.WAITING_TIMEOUT.getValue());
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        dialogOnCreateDialog.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: X.0Bn8
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                this.a.hideKeyBoard();
            }
        });
        dialogOnCreateDialog.setCanceledOnTouchOutside(true);
        return dialogOnCreateDialog;
    }

    public final void updateTitleText(IText iText) {
        TextView textView;
        this.titleText = iText;
        if (iText != null && (textView = this.tvMatchTitle) != null) {
            textView.setText(C1596160rWt.LJII(iText, "", false));
        }
    }

    private final void updateTopView(int i) {
        if (i == 8) {
            UIUtils.updateLayoutMargin(this.body, -3, 0, -3, 0);
        } else {
            UIUtils.updateLayoutMargin(this.body, -3, C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070b6d), -3, C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070b6d));
        }
        LinearLayout linearLayout = this.topView;
        if (linearLayout != null) {
            linearLayout.setVisibility(i);
        }
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this._$_findViewCache.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this._$_findViewCache.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Window window;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.height = -1;
            window.setAttributes(attributes);
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setGravity(80);
        }
        setBottomSheetSlideProcessor(new InterfaceC1461790o2A() { // from class: X.0BnB
            @Override // X.InterfaceC1461790o2A
            public final /* synthetic */ boolean LIZ(int i) {
                return true;
            }

            @Override // X.InterfaceC1461790o2A
            public final boolean LIZIZ() {
                return true;
            }
        });
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        boolean zAreEqual;
        super.onCreate(bundle);
        IRoom iRoom = this.room;
        if (iRoom != null) {
            this.logger = new C302750Bn4(iRoom);
        }
        ChatMatchViewModel chatMatchViewModel = this.vm;
        if (chatMatchViewModel != null) {
            this.chatMatchController = new C302860BnF(getContext(), this.dataCenter, chatMatchViewModel);
        }
        setStyle(1, R.style.__res_0x7f120c0d);
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            zAreEqual = Intrinsics.areEqual(dataCenter.get("data_is_anchor", (String) Boolean.FALSE), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        this.isAnchor = zAreEqual;
    }

    private final void bindWaitCount(IBaseUser iBaseUser) {
        MutableLiveData<Integer> mutableLiveData;
        TextView textView = this.tvBodyTitle;
        Long lValueOf = null;
        if (textView != null) {
            String nickName = iBaseUser.getNickName();
            Intrinsics.checkNotNullExpressionValue(nickName, "<get-nickName>(...)");
            textView.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f119cda, StringLimitUtils.ellipsisString$default(nickName, 7, null, 4, null)));
        }
        TextView textView2 = this.tvBodyDes;
        if (textView2 != null) {
            Object[] objArr = new Object[1];
            ChatMatchViewModel chatMatchViewModel = this.vm;
            if (chatMatchViewModel != null) {
                lValueOf = Long.valueOf(chatMatchViewModel.p);
            }
            objArr[0] = lValueOf;
            textView2.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f119d11, objArr));
        }
        ChatMatchViewModel chatMatchViewModel2 = this.vm;
        if (chatMatchViewModel2 != null && (mutableLiveData = chatMatchViewModel2.g) != null) {
            mutableLiveData.observe(this, new AObjectS146S0100000_6(this, 37));
        }
    }

    public final void startVibratorForMatch(int i) {
        int i2;
        long j;
        if (C668970Q5s.LJJJLIIL().getNeedVibrator() != 1) {
            return;
        }
        C302800Bn9 c302800Bn9 = this.vibratorUtils;
        Context context = getContext();
        c302800Bn9.getClass();
        if (i == 2) {
            j = 400;
            i2 = 255;
        } else if (i == 1) {
            i2 = 120;
            j = 250;
        } else {
            i2 = 10;
            j = 110;
        }
        if (context != null) {
            if (c302800Bn9.LIZ == null) {
                Object systemService = context.getSystemService("vibrator");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.os.Vibrator");
                c302800Bn9.LIZ = (Vibrator) systemService;
            }
            Vibrator vibrator = c302800Bn9.LIZ;
            if (vibrator != null) {
                vibrator.cancel();
            }
            if (Build.VERSION.SDK_INT < 26) {
                Vibrator vibrator2 = c302800Bn9.LIZ;
                if (vibrator2 != null) {
                    vibrator2.vibrate(j);
                    return;
                }
                return;
            }
            if (j <= 0) {
                j = 1;
            }
            VibrationEffect vibrationEffectCreateOneShot = VibrationEffect.createOneShot(j, i2);
            Vibrator vibrator3 = c302800Bn9.LIZ;
            if (vibrator3 == null) {
                return;
            }
            vibrator3.vibrate(vibrationEffectCreateOneShot);
        }
    }

    public final void updateApplyText(int i) {
        TextView textView;
        if (!isViewValid()) {
            return;
        }
        if (this.fromApplyReason) {
            updateTopView(8);
            ConstraintLayout constraintLayout = this.body;
            if (constraintLayout != null) {
                constraintLayout.setBackgroundResource(0);
                return;
            }
            return;
        }
        if (i != 0) {
            if (i != 1) {
                updateTopView(8);
                ConstraintLayout constraintLayout2 = this.body;
                if (constraintLayout2 != null) {
                    constraintLayout2.setBackgroundResource(0);
                    return;
                }
                return;
            }
            updateTopView(0);
            TextView textView2 = this.tvCancel;
            if (textView2 != null) {
                textView2.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119aa9));
            }
            IText iText = this.titleText;
            if (iText != null && (textView = this.tvMatchTitle) != null) {
                textView.setText(C1596160rWt.LJII(iText, "", false));
            }
            ImageView imageView = this.ivSuccess;
            if (imageView == null) {
                return;
            }
            imageView.setVisibility(0);
            return;
        }
        updateTopView(0);
        TextView textView3 = this.tvCancel;
        if (textView3 != null) {
            textView3.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119abd));
        }
        TextView textView4 = this.tvMatchTitle;
        if (textView4 != null) {
            textView4.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119abc));
        }
        ImageView imageView2 = this.ivSuccess;
        if (imageView2 == null) {
            return;
        }
        imageView2.setVisibility(8);
    }

    private final void initMatchResultView(FrameLayout frameLayout) {
        if (C668970Q5s.LJJJJJ().getFastMatchRecommendRoomOpt()) {
            this.cancelBtn = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id.cancel_btn);
            this.ttliveAvatarView = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id._08__res_0x7f0ab104);
            this.avatarAnim = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id._088_res_0x7f0ab100);
            this.avatarNameView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id.bfm);
            this.avatarTag = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id.bf__res_0x7f0a0ddc);
            this.avatarListView = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id.bfa);
            this.linkGuestNum = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id.ov3);
            this.moreRoomBtn = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id.rks);
            this.matchGoBtn = (CountDownWithDescTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id.qkh);
            this.guestAvatarRv = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id.bf1);
            return;
        }
        this.cancelBtn = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id.cancel_btn);
        this.ttliveAvatarView = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id._08__res_0x7f0ab104);
        this.avatarGenderView = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id.bd6);
        this.avatarNameView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id.bfm);
        this.avatarTopicListView = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id.bgf);
        this.centerGuideline = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id.c_y_res_0x7f0a195c);
        this.rematchBtn = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id.vyt);
        this.matchGoBtn = (CountDownWithDescTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id.qkh);
        this.avatarListView = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id.bfa);
        this.linkGuestNum = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id.ov3);
    }

    private final void initView(View view) {
        this.chatMatchContainer = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.df1);
        this.topView = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0vf_res_0x7f0aaed6);
        this.splitLine = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.t_t_res_0x7f0a852c);
        this.ivSuccess = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mie);
        this.tvMatchTitle = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1j0_res_0x7f0ab350);
        this.tvCancel = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1ij_res_0x7f0ab317);
        this.body = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.a_b_res_0x7f0a0c4b);
        this.ivHead = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mg__res_0x7f0a544d);
        this.fastMatchTipTv = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ia4);
        this.ivGender = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mg8);
        this.btn = (CountDownWithDescTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.b_0);
        this.tvBodyTitle = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1ig_res_0x7f0ab314);
        this.tvBodyDes = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1if_res_0x7f0ab313);
        this.topicListBody = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._02j_res_0x7f0aaff7);
        FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.b2f);
        this.bodyWithRematch = frameLayout;
        if (frameLayout != null) {
            initMatchResultView(frameLayout);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void updateMatching(boolean z) {
        TextView textView = this.tvBodyDes;
        if (textView != null) {
            UtilityKotlinExtentionsKt.LJIL(textView);
        }
        LinearLayout linearLayout = this.topicListBody;
        if (linearLayout != null) {
            UtilityKotlinExtentionsKt.LJIJI(linearLayout);
        }
        if (z) {
            TextView textView2 = this.tvBodyTitle;
            if (textView2 != null) {
                textView2.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119b17));
            }
            TextView textView3 = this.tvBodyDes;
            if (textView3 != null) {
                textView3.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119b18));
            }
            String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11921e);
            Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
            updateBtnStyle(strLJJIII, R.drawable.__res_0x7f086637, C1621630sBy.LJ(R.color.__res_0x7f061cef));
            Dialog dialog = getDialog();
            if (dialog != null) {
                dialog.setCanceledOnTouchOutside(!this.isAnchor);
                return;
            }
            return;
        }
        Integer num = (Integer) C0C7H.LJIIJ().LIZIZ;
        if (num != null && num.intValue() == 2) {
            TextView textView4 = this.tvBodyTitle;
            if (textView4 != null) {
                textView4.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119bcd));
            }
            TextView textView5 = this.tvBodyDes;
            if (textView5 != null) {
                textView5.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119bcc));
            }
        } else {
            TextView textView6 = this.tvBodyTitle;
            if (textView6 != null) {
                textView6.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119bca));
            }
            TextView textView7 = this.tvBodyDes;
            if (textView7 != null) {
                textView7.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119bcb));
            }
        }
        String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f119bcf);
        Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getString(...)");
        updateBtnStyle(strLJJIII2, R.drawable.__res_0x7f086633, C1621630sBy.LJ(R.color.__res_0x7f0623a8));
    }

    public final void updateMatchedStyleV2(IFastMatchData iFastMatchData) {
        String idString;
        Integer value;
        String str;
        MutableLiveData<Integer> mutableLiveData;
        HSImageView hSImageView = this.ttliveAvatarView;
        if (hSImageView != null) {
            hSImageView.setVisibility(0);
        }
        HSImageView hSImageView2 = this.avatarGenderView;
        if (hSImageView2 != null) {
            hSImageView2.setVisibility(0);
        }
        if (iFastMatchData.getMatchedRoomId() > 0 && iFastMatchData.getMatchedUser() != null) {
            ImageUtil.LJIIL(this.ttliveAvatarView, iFastMatchData.getMatchedUser().getAvatarThumb());
            HSImageView hSImageView3 = this.avatarGenderView;
            if (hSImageView3 != null) {
                hSImageView3.setVisibility(0);
            }
            int gender = iFastMatchData.getMatchedUser().getGender();
            if (gender == this.male) {
                HSImageView hSImageView4 = this.avatarGenderView;
                if (hSImageView4 != null) {
                    hSImageView4.setImageResource(R.drawable.__res_0x7f086828);
                }
            } else if (gender == this.female) {
                HSImageView hSImageView5 = this.avatarGenderView;
                if (hSImageView5 != null) {
                    hSImageView5.setImageResource(R.drawable.__res_0x7f086827);
                }
            } else {
                HSImageView hSImageView6 = this.avatarGenderView;
                if (hSImageView6 != null) {
                    hSImageView6.setVisibility(4);
                }
            }
            LiveMode streamType = null;
            if (((Boolean) C668970Q5s.y1.getValue(null, C668970Q5s.LIZ[361])).booleanValue()) {
                IBaseUser matchedUser = iFastMatchData.getMatchedUser();
                Intrinsics.checkNotNullExpressionValue(matchedUser, "getMatchedUser(...)");
                bindWaitCountStyleV2(matchedUser, iFastMatchData.getRoomTitle());
            } else {
                IBaseUser matchedUser2 = iFastMatchData.getMatchedUser();
                Intrinsics.checkNotNullExpressionValue(matchedUser2, "getMatchedUser(...)");
                bindMatchGoStyle(matchedUser2, iFastMatchData.getRoomTitle());
            }
            if (C668970Q5s.LJJJJJ().getFastMatchRecommendRoomOpt()) {
                HSImageView hSImageView7 = this.avatarAnim;
                if (hSImageView7 != null) {
                    updateAvatarAnim(hSImageView7);
                }
                RecyclerView recyclerView = this.guestAvatarRv;
                if (recyclerView != null) {
                    updateMatchedGuestsAvatarV5(recyclerView, iFastMatchData);
                }
                TextView textView = this.avatarTag;
                if (textView != null) {
                    updateMatchedAvatarTag(textView, iFastMatchData);
                }
            } else {
                LinearLayout linearLayout = this.avatarTopicListView;
                if (linearLayout != null) {
                    updateTagList(linearLayout, iFastMatchData);
                }
                LinearLayout linearLayout2 = this.avatarListView;
                if (linearLayout2 != null) {
                    updateMatchedGuestsAvatarV4(linearLayout2, iFastMatchData);
                }
            }
            C302750Bn4 c302750Bn4 = this.logger;
            if (c302750Bn4 != null) {
                c302750Bn4.LIZJ(LinkMatchType.TRY_AGAIN.getValue());
            }
            HashMap map = new HashMap();
            map.put("room_id", String.valueOf(iFastMatchData.getMatchedRoomId()));
            IBaseUser matchedUser3 = iFastMatchData.getMatchedUser();
            if (matchedUser3 == null || (idString = matchedUser3.getIdString()) == null) {
                idString = "";
            }
            map.put("anchor_id", idString);
            map.put("enter_from_merge", "live_detail");
            ChatMatchViewModel chatMatchViewModel = this.vm;
            if (chatMatchViewModel != null && (mutableLiveData = chatMatchViewModel.i) != null) {
                value = mutableLiveData.getValue();
            } else {
                value = null;
            }
            if (value != null && value.intValue() == 1) {
                str = "shake";
            } else {
                str = "match";
            }
            map.put("enter_method", str);
            map.put("action_type", "click");
            IRoom iRoom = this.room;
            if (iRoom != null) {
                streamType = iRoom.getStreamType();
            }
            map.put("live_type", C0C7G.LIZ(streamType));
            MiddlewareLiveLogger.inst().sendLog("livesdk_live_show", map, C274780Aj3.class, C1777606qx.class);
        }
    }

    private final void filterAnchor(IFastMatchData iFastMatchData, List<IAnchorLinkUserBridge> list) {
        String idString;
        Iterator<IAnchorLinkUserBridge> it = list.iterator();
        while (it.hasNext()) {
            IAnchorLinkUserBridge next = it.next();
            String idString2 = iFastMatchData.getMatchedUser().getIdString();
            IBaseUser user = next.getUser();
            if (user != null) {
                idString = user.getIdString();
            } else {
                idString = null;
            }
            if (Intrinsics.areEqual(idString2, idString)) {
                it.remove();
            }
        }
    }

    private final void bindWaitCountStyleV2(IBaseUser iBaseUser, String str) {
        int scene;
        MutableLiveData<Integer> mutableLiveData;
        MutableLiveData<IFastMatchData> mutableLiveData2;
        IFastMatchData value;
        if (C668970Q5s.LJJJJJ().getFastMatchRecommendRoomOpt() && IsNotNullOrEmptyKt.isNotNullOrEmpty(str)) {
            ((TextView) _$_findCachedViewById(R.id.bfm)).setText(str);
        } else {
            TextView textView = (TextView) _$_findCachedViewById(R.id.bfm);
            Object[] objArr = new Object[1];
            String realNickName = iBaseUser.getRealNickName();
            if (realNickName == null) {
                realNickName = "";
            }
            objArr[0] = StringLimitUtils.ellipsisString$default(realNickName, 12, null, 4, null);
            textView.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f119cda, objArr));
        }
        CountDownWithDescTextView countDownWithDescTextView = this.matchGoBtn;
        if (countDownWithDescTextView != null) {
            countDownWithDescTextView.setCountDownViewWidth(C1621630sBy.LIZJ(36.0f));
        }
        ChatMatchViewModel chatMatchViewModel = this.vm;
        if (chatMatchViewModel != null && (mutableLiveData2 = chatMatchViewModel.d) != null && (value = mutableLiveData2.getValue()) != null) {
            scene = value.getScene();
        } else {
            scene = 5;
        }
        ChatMatchViewModel chatMatchViewModel2 = this.vm;
        if (chatMatchViewModel2 != null && (mutableLiveData = chatMatchViewModel2.g) != null) {
            mutableLiveData.observe(this, new AObjectS97S0101000_6(scene, this, 0));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [X.0BnD, androidx.recyclerview.widget.RecyclerView$Adapter] */
    private final void updateMatchedGuestsAvatarV5(RecyclerView recyclerView, IFastMatchData iFastMatchData) {
        TextView textView;
        TextView textView2;
        List<IAnchorLinkUserBridge> linkedUser = iFastMatchData.getLinkedUser();
        Intrinsics.checkNotNullExpressionValue(linkedUser, "getLinkedUser(...)");
        final List<IAnchorLinkUserBridge> listCastToRealModelMutableList = ModelXCastToKt.castToRealModelMutableList(linkedUser);
        filterAnchor(iFastMatchData, listCastToRealModelMutableList);
        if (listCastToRealModelMutableList != null && !listCastToRealModelMutableList.isEmpty()) {
            UtilityKotlinExtentionsKt.LJIL(recyclerView);
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
            linearLayoutManager.setOrientation(0);
            recyclerView.setLayoutManager(linearLayoutManager);
            final Context contextLJI = C1621630sBy.LJI();
            Intrinsics.checkNotNullExpressionValue(contextLJI, "getContext(...)");
            ?? r2 = new RecyclerView.Adapter<RecyclerView.ViewHolder>(contextLJI, listCastToRealModelMutableList) { // from class: X.0BnD
                public final Context a;
                public final List<? extends IAnchorLinkUserBridge> b;

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public final int getItemCount() {
                    if (this.b.size() > 3) {
                        return 3;
                    }
                    return this.b.size();
                }

                {
                    Intrinsics.checkNotNullParameter(contextLJI, "context");
                    Intrinsics.checkNotNullParameter(listCastToRealModelMutableList, "guestList");
                    this.a = contextLJI;
                    this.b = listCastToRealModelMutableList;
                }

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a), R.layout.__res_0x7f0d3c98, parent, false);
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    return new C302850BnE(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                }

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
                    IImageModel avatarThumb;
                    Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                    IAnchorLinkUserBridge user = this.b.get(i);
                    if (viewHolder instanceof C302850BnE) {
                        C302850BnE c302850BnE = (C302850BnE) viewHolder;
                        c302850BnE.getClass();
                        Intrinsics.checkNotNullParameter(user, "user");
                        HSImageView hSImageView = c302850BnE.a;
                        IBaseUser baseUser = user.getBaseUser();
                        if (baseUser != null) {
                            avatarThumb = baseUser.getAvatarThumb();
                        } else {
                            avatarThumb = null;
                        }
                        ImageUtil.LJIIL(hSImageView, avatarThumb);
                    }
                    if (i > 0) {
                        View itemView = viewHolder.itemView;
                        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                        int i2 = -C1621630sBy.LIZJ(5.0f);
                        if (itemView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                            ViewGroup.LayoutParams layoutParams = itemView.getLayoutParams();
                            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                            ((ViewGroup.MarginLayoutParams) layoutParams).setMargins(i2, 0, 0, 0);
                            itemView.requestLayout();
                        }
                    }
                }
            };
            this.guestAvatarAdapter = r2;
            recyclerView.setAdapter(r2);
            TextView textView3 = this.linkGuestNum;
            if (textView3 != null) {
                UtilityKotlinExtentionsKt.LJIL(textView3);
            }
            if (IsNotNullOrEmptyKt.isNotNullOrEmpty(iFastMatchData.getText()) && (textView2 = this.linkGuestNum) != null) {
                textView2.setText(iFastMatchData.getText());
                return;
            }
            return;
        }
        UtilityKotlinExtentionsKt.LJIJI(recyclerView);
        TextView textView4 = this.linkGuestNum;
        if (textView4 != null) {
            UtilityKotlinExtentionsKt.LJIJI(textView4);
        }
        if (IsNotNullOrEmptyKt.isNotNullOrEmpty(iFastMatchData.getText()) && (textView = this.linkGuestNum) != null) {
            textView.setVisibility(0);
            textView.setText(iFastMatchData.getText());
        }
    }

    private final void updateTagList(LinearLayout linearLayout, IFastMatchData iFastMatchData) {
        TextView textView = this.tvBodyDes;
        if (textView != null) {
            UtilityKotlinExtentionsKt.LJIJI(textView);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(linearLayout);
        List<IFastMatchResultTag> resultTagList = iFastMatchData.getResultTagList();
        if (resultTagList != null && !resultTagList.isEmpty()) {
            UtilityKotlinExtentionsKt.LJIL(linearLayout);
            Iterator<IFastMatchResultTag> it = iFastMatchData.getResultTagList().iterator();
            while (it.hasNext()) {
                String value = it.next().getValue();
                if (!TextUtils.isEmpty(value)) {
                    Context contextLJI = C1621630sBy.LJI();
                    Intrinsics.checkNotNullExpressionValue(contextLJI, "getContext(...)");
                    C1058203yD c1058203yD = new C1058203yD(contextLJI);
                    Intrinsics.checkNotNull(value);
                    c1058203yD.LIZ(value);
                    linearLayout.addView(c1058203yD);
                }
            }
            return;
        }
        UtilityKotlinExtentionsKt.LJIJI(linearLayout);
    }

    private final void updateTopicList(LinearLayout linearLayout, List<String> list) {
        TextView textView = this.tvBodyDes;
        if (textView != null) {
            UtilityKotlinExtentionsKt.LJIJI(textView);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(linearLayout);
        if (list != null && !list.isEmpty()) {
            UtilityKotlinExtentionsKt.LJIL(linearLayout);
            for (String str : list) {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                Context contextLJI = C1621630sBy.LJI();
                Intrinsics.checkNotNullExpressionValue(contextLJI, "getContext(...)");
                C1058203yD c1058203yD = new C1058203yD(contextLJI);
                c1058203yD.LIZ(str);
                linearLayout.addView(c1058203yD);
            }
            return;
        }
        UtilityKotlinExtentionsKt.LJIJI(linearLayout);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Integer num = (Integer) C0C7H.LJIIJ().LIZIZ;
        if (num == null || num.intValue() != 2) {
            C0C7H.LJIIJ().LJI(this.applyStateObserver);
        }
        initMatchResultStyle();
        initView(view);
        adjustApplyText();
        initObserver();
        setFastMatchIcon();
        getUserWaitingRankPosition();
        initOnClickListener();
        if (this.needVibratorAfterViewCreated) {
            this.needVibratorAfterViewCreated = false;
            startVibratorForMatch(0);
        }
    }

    private final void bindMatchGoStyle(IBaseUser iBaseUser, String str) {
        int scene;
        MutableLiveData<IFastMatchData> mutableLiveData;
        IFastMatchData value;
        if (C668970Q5s.LJJJJJ().getFastMatchRecommendRoomOpt() && IsNotNullOrEmptyKt.isNotNullOrEmpty(str)) {
            ((TextView) _$_findCachedViewById(R.id.bfm)).setText(str);
        } else {
            TextView textView = (TextView) _$_findCachedViewById(R.id.bfm);
            Object[] objArr = new Object[1];
            String realNickName = iBaseUser.getRealNickName();
            if (realNickName == null) {
                realNickName = "";
            }
            objArr[0] = StringLimitUtils.ellipsisString$default(realNickName, 12, null, 4, null);
            textView.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f119cda, objArr));
        }
        ChatMatchViewModel chatMatchViewModel = this.vm;
        if (chatMatchViewModel != null && (mutableLiveData = chatMatchViewModel.d) != null && (value = mutableLiveData.getValue()) != null) {
            scene = value.getScene();
        } else {
            scene = 5;
        }
        if (scene == 9) {
            CountDownWithDescTextView countDownWithDescTextView = this.matchGoBtn;
            if (countDownWithDescTextView != null) {
                String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119bce);
                Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                countDownWithDescTextView.setDescText(strLJJIII);
                return;
            }
            return;
        }
        CountDownWithDescTextView countDownWithDescTextView2 = this.matchGoBtn;
        if (countDownWithDescTextView2 == null) {
            return;
        }
        String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f119bc5);
        Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getString(...)");
        countDownWithDescTextView2.setDescText(strLJJIII2);
    }

    private final void updateMatchedAvatarTag(TextView textView, IFastMatchData iFastMatchData) {
        String bgColor;
        float fIntValue;
        float fIntValue2;
        try {
            ListUserTag tag = iFastMatchData.getTag();
            if (tag != null) {
                textView.setVisibility(0);
                String textColor = tag.getTextColor();
                if (textColor == null) {
                    textColor = "#80161823";
                }
                Integer bgRadius = tag.getBgRadius();
                if (bgRadius != null) {
                    fIntValue = bgRadius.intValue();
                } else {
                    fIntValue = 2.0f;
                }
                String bgColor2 = tag.getBgColor();
                if (bgColor2 == null) {
                    bgColor2 = "#0D161823";
                }
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setCornerRadius(fIntValue);
                gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(bgColor2));
                textView.setBackground(gradientDrawable);
                textView.setText(tag.getContent());
                Integer textSize = tag.getTextSize();
                if (textSize != null) {
                    fIntValue2 = textSize.intValue();
                } else {
                    fIntValue2 = 9.0f;
                }
                textView.setTextSize(fIntValue2);
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(textColor));
                return;
            }
            textView.setVisibility(8);
        } catch (IllegalArgumentException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.voi1.mat3.v.cha45", "umat4avtag", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
            ListUserTag tag2 = iFastMatchData.getTag();
            String textColor2 = null;
            if (tag2 != null) {
                bgColor = tag2.getBgColor();
            } else {
                bgColor = null;
            }
            ListUserTag tag3 = iFastMatchData.getTag();
            if (tag3 != null) {
                textColor2 = tag3.getTextColor();
            }
            ALogger.i("ChatMatchDialog", O.C("Invalid color, bgColor=", bgColor, ", textColor=", textColor2));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void updateMatchedGuestsAvatarV4(android.widget.LinearLayout r13, com.bytedance.android.livesdk.chatroom.model.IFastMatchData r14) {
        /*
            r12 = this;
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(r13)
            java.util.List r1 = r14.getLinkedUser()
            java.lang.String r0 = "getLinkedUser(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.util.List r8 = com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt.castToRealModelMutableList(r1)
            r12.filterAnchor(r14, r8)
            r9 = 1
            r7 = 0
            if (r8 == 0) goto Lde
            boolean r0 = r8.isEmpty()
            if (r0 != 0) goto Lde
            com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt.LJIL(r13)
            int r6 = r8.size()
            r5 = 0
        L25:
            if (r5 >= r6) goto Lbc
            r0 = 3
            if (r5 >= r0) goto Lbc
            com.bytedance.android.live.core.widget.HSImageView r4 = new com.bytedance.android.live.core.widget.HSImageView
            android.content.Context r0 = X.C1621630sBy.LJI()
            r4.<init>(r0)
            android.widget.LinearLayout$LayoutParams r3 = new android.widget.LinearLayout$LayoutParams
            r2 = 1101004800(0x41a00000, float:20.0)
            float r0 = X.C1621630sBy.LIZIZ(r2)
            int r1 = (int) r0
            float r0 = X.C1621630sBy.LIZIZ(r2)
            int r0 = (int) r0
            r3.<init>(r1, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r4, r3)
            r0 = 1082130432(0x40800000, float:4.0)
            float r0 = X.C1621630sBy.LIZIZ(r0)
            int r0 = (int) r0
            r4.setPadding(r7, r7, r0, r7)
            java.lang.Object r0 = r8.get(r5)
            com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge r0 = (com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge) r0
            com.bytedance.android.live.base.model.user.IBaseUser r11 = r0.getUser()
            r10 = 0
            if (r11 == 0) goto Lba
            com.bytedance.android.live.api.IImageModel r0 = r11.getAvatarThumb()
        L62:
            r3 = 2131258664(0x7f086d28, float:1.8134178E38)
            if (r0 == 0) goto Lb5
            if (r11 == 0) goto Lb3
            com.bytedance.android.live.api.IImageModel r0 = r11.getAvatarThumb()
            if (r0 == 0) goto Lb3
            java.util.List r0 = r0.getUrls()
        L73:
            boolean r0 = com.bytedance.common.utility.collection.CollectionUtils.isEmpty(r0)
            if (r0 != 0) goto Lb5
            r2 = 2131407475(0x7f0ab273, float:1.8436002E38)
            java.lang.Object r0 = r4.getTag(r2)
            if (r0 == 0) goto L96
            java.lang.Object r1 = r4.getTag(r2)
            com.bytedance.android.live.api.IImageModel r0 = r11.getAvatarThumb()
            if (r0 == 0) goto Lb1
            java.util.List r0 = r0.getUrls()
        L90:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto Laa
        L96:
            com.bytedance.android.live.api.IImageModel r0 = r11.getAvatarThumb()
            if (r0 == 0) goto La0
            java.util.List r10 = r0.getUrls()
        La0:
            r4.setTag(r2, r10)
            com.bytedance.android.live.api.IImageModel r0 = r11.getAvatarThumb()
            com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils.LJIJJLI(r4, r0, r3)
        Laa:
            r13.addView(r4)
            int r5 = r5 + 1
            goto L25
        Lb1:
            r0 = r10
            goto L90
        Lb3:
            r0 = r10
            goto L73
        Lb5:
            r0 = -1
            com.bytedance.android.live.core.utils.ImageUtil.LJIILL(r4, r3, r0, r0)
            goto Laa
        Lba:
            r0 = r10
            goto L62
        Lbc:
            android.widget.TextView r0 = r12.linkGuestNum
            if (r0 == 0) goto Lc3
            com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt.LJIL(r0)
        Lc3:
            android.widget.TextView r2 = r12.linkGuestNum
            if (r2 == 0) goto Ldd
            java.lang.Object[] r1 = new java.lang.Object[r9]
            int r0 = r8.size()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1[r7] = r0
            r0 = 2131859089(0x7f119691, float:1.9351984E38)
            java.lang.String r0 = X.C1621630sBy.LJJIIJ(r0, r1)
            r2.setText(r0)
        Ldd:
            return
        Lde:
            com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt.LJIJI(r13)
            android.widget.TextView r0 = r12.linkGuestNum
            if (r0 == 0) goto Le8
            com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt.LJIJI(r0)
        Le8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.voicechat.match.view.ChatMatchDialog.updateMatchedGuestsAvatarV4(android.widget.LinearLayout, com.bytedance.android.livesdk.chatroom.model.IFastMatchData):void");
    }

    public final void adjustDialogHeightWithAnim(final IFastMatchData iFastMatchData, final Function0<Unit> function0) {
        final int iLJIIIIZZ;
        final int iLJIIIIZZ2;
        List<String> topicStrList;
        ValueAnimator valueAnimatorOfFloat;
        if (!C0Q6W.LJ().matchResultSupportStyleV2()) {
            function0.invoke();
            return;
        }
        final boolean zShouldHideTopView = shouldHideTopView();
        if (zShouldHideTopView) {
            iLJIIIIZZ = C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070b6c);
        } else {
            iLJIIIIZZ = (C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070b6d) * 2) + C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070b6e) + C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070b6c);
        }
        if (C668970Q5s.LJJJJJ().getFastMatchRecommendRoomOpt()) {
            iLJIIIIZZ2 = C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070b6b);
        } else if (iFastMatchData != null && (topicStrList = iFastMatchData.getTopicStrList()) != null && (!topicStrList.isEmpty())) {
            iLJIIIIZZ2 = C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070b69);
        } else {
            iLJIIIIZZ2 = C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070b6a);
        }
        ValueAnimator valueAnimator = this.dialogHeightAnim;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            valueAnimator.cancel();
        }
        float[] fArr = {1.0f, 0.0f};
        if (iFastMatchData != null) {
            // fill-array-data instruction
            fArr[0] = 0.0f;
            fArr[1] = 1.0f;
            valueAnimatorOfFloat = ValueAnimator.ofFloat(fArr);
        } else {
            valueAnimatorOfFloat = ValueAnimator.ofFloat(fArr);
        }
        this.dialogHeightAnim = valueAnimatorOfFloat;
        if (valueAnimatorOfFloat != null) {
            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0Bn6
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator it) {
                    LinearLayout linearLayout;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Object animatedValue = it.getAnimatedValue();
                    Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                    float fFloatValue = ((Float) animatedValue).floatValue();
                    View view_$_findCachedViewById = this.a._$_findCachedViewById(R.id.df1);
                    if (view_$_findCachedViewById != null) {
                        int i = iLJIIIIZZ2;
                        int i2 = iLJIIIIZZ;
                        ViewGroup.LayoutParams layoutParams = view_$_findCachedViewById.getLayoutParams();
                        layoutParams.height = (int) (((i - i2) * fFloatValue) + i2);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view_$_findCachedViewById, layoutParams);
                    }
                    ConstraintLayout constraintLayout = this.a.body;
                    if (constraintLayout != null) {
                        constraintLayout.setAlpha(1 - fFloatValue);
                    }
                    if (!zShouldHideTopView && (linearLayout = this.a.topView) != null) {
                        linearLayout.setAlpha(1 - fFloatValue);
                    }
                    View view_$_findCachedViewById2 = this.a._$_findCachedViewById(R.id.b2f);
                    if (view_$_findCachedViewById2 != null) {
                        view_$_findCachedViewById2.setAlpha(fFloatValue);
                    }
                }
            });
        }
        ValueAnimator valueAnimator2 = this.dialogHeightAnim;
        if (valueAnimator2 != null) {
            TimonTransmit.android_animation_Animator_addListener(valueAnimator2, new AnimatorListenerAdapter() { // from class: X.0Bn5
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    if (iFastMatchData != null) {
                        ConstraintLayout constraintLayout = this.body;
                        if (constraintLayout != null) {
                            UtilityKotlinExtentionsKt.LJIJI(constraintLayout);
                        }
                        LinearLayout linearLayout = this.topView;
                        if (linearLayout != null) {
                            UtilityKotlinExtentionsKt.LJIJI(linearLayout);
                        }
                    } else {
                        View view_$_findCachedViewById = this._$_findCachedViewById(R.id.b2f);
                        if (view_$_findCachedViewById != null) {
                            UtilityKotlinExtentionsKt.LJIJI(view_$_findCachedViewById);
                        }
                    }
                    function0.invoke();
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    LinearLayout linearLayout;
                    ViewGroup.LayoutParams layoutParams;
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    if (iFastMatchData != null) {
                        View view_$_findCachedViewById = this._$_findCachedViewById(R.id.b2f);
                        if (view_$_findCachedViewById != null) {
                            UtilityKotlinExtentionsKt.LJIL(view_$_findCachedViewById);
                        }
                        View view_$_findCachedViewById2 = this._$_findCachedViewById(R.id.b2f);
                        if (view_$_findCachedViewById2 != null) {
                            layoutParams = view_$_findCachedViewById2.getLayoutParams();
                            if (layoutParams != null) {
                                layoutParams.height = iLJIIIIZZ2;
                            }
                        } else {
                            layoutParams = null;
                        }
                        View view_$_findCachedViewById3 = this._$_findCachedViewById(R.id.b2f);
                        if (view_$_findCachedViewById3 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view_$_findCachedViewById3, layoutParams);
                        }
                        ImageUtil.LJIILL(this.ttliveAvatarView, R.drawable.__res_0x7f086941, -1, -1);
                        return;
                    }
                    ConstraintLayout constraintLayout = this.body;
                    TransmitHandler transmitHandler = UtilityKotlinExtentionsKt.LIZ;
                    UIUtils.setViewVisibility(constraintLayout, 0);
                    if (zShouldHideTopView || (linearLayout = this.topView) == null) {
                        return;
                    }
                    UtilityKotlinExtentionsKt.LJIL(linearLayout);
                }
            });
        }
        ValueAnimator valueAnimator3 = this.dialogHeightAnim;
        if (valueAnimator3 != null) {
            valueAnimator3.setDuration(200L);
        }
        ValueAnimator valueAnimator4 = this.dialogHeightAnim;
        if (valueAnimator4 != null) {
            valueAnimator4.start();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R.layout.__res_0x7f0d394e, viewGroup);
    }

    private final void updateBtnStyle(String str, int i, int i2) {
        CountDownWithDescTextView countDownWithDescTextView = this.btn;
        if (countDownWithDescTextView != null) {
            countDownWithDescTextView.setDescText(str);
        }
        CountDownWithDescTextView countDownWithDescTextView2 = this.btn;
        if (countDownWithDescTextView2 != null) {
            countDownWithDescTextView2.setContainerBackgroundResource(i);
        }
        CountDownWithDescTextView countDownWithDescTextView3 = this.btn;
        if (countDownWithDescTextView3 != null) {
            countDownWithDescTextView3.setTextColor(i2);
        }
    }
}
