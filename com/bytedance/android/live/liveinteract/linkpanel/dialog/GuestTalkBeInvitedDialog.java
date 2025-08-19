package com.bytedance.android.live.liveinteract.linkpanel.dialog;

import X.C05F3;
import X.C0B3X;
import X.C1465640o8N;
import X.C1596160rWt;
import X.C1621630sBy;
import X.C1631590sS2;
import X.C274780Aj3;
import X.C294920BaR;
import X.C295180Bar;
import X.C309360Bxj;
import X.C312820C7x;
import X.InterfaceC1162204Zt;
import Y.AConsumerS94S0100000_6;
import Y.AFunctionS440S0100000_6;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.LinearInterpolator;
import android.view.inputmethod.InputMethodManager;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.linkpanel.dialog.GuestTalkBeInvitedDialog;
import com.bytedance.android.live.liveinteract.linkpanel.util.LinkPanelUtilKt;
import com.bytedance.android.live.liveinteract.plantform.model.GameInviteInfo;
import com.bytedance.android.live.liveinteract.plantform.model.IMessageBoardInfo;
import com.bytedance.android.live.liveinteract.plantform.model.ITeamFightJoinTeamInfo;
import com.bytedance.android.live.liveinteract.service.LinkPanelTransitService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.message.model.IInvitorInfo;
import com.bytedance.android.livesdk.message.model.ReplyType;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.ss.android.ugc.aweme.R;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public class GuestTalkBeInvitedDialog extends LiveDialogFragment {
    public static final C312820C7x Companion = new C312820C7x();
    public Animation animation;
    public boolean hasAgreed;
    public Integer inviteTeamId;
    public boolean isGameInvite;
    public boolean isKtvOn;
    public ILinkMicMessageBridge linkMicMessage;
    public ILinkerMessageBridge mLinkerMessage;
    public IMessageBoardInfo messageBoardInfo;
    public Function0<Unit> replyCallback;
    public IRoom room;
    public Animation userAnimation;
    public Animation userAnimationOut;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public CompositeDisposable compositeDisposable = new CompositeDisposable();
    public int countDown = 9;

    @JvmStatic
    public static final GuestTalkBeInvitedDialog newInstance(IRoom iRoom, ILinkMicMessageBridge iLinkMicMessageBridge) {
        Companion.getClass();
        return C312820C7x.LIZ(iRoom, iLinkMicMessageBridge);
    }

    public final CompositeDisposable getCompositeDisposable() {
        return this.compositeDisposable;
    }

    public final Integer getInviteTeamId() {
        return this.inviteTeamId;
    }

    public final ILinkMicMessageBridge getLinkMicMessage() {
        return this.linkMicMessage;
    }

    public final ILinkerMessageBridge getMLinkerMessage() {
        return this.mLinkerMessage;
    }

    public final Function0<Unit> getReplyCallback() {
        return this.replyCallback;
    }

    public final IRoom getRoom() {
        return this.room;
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    public final void onReplySuccess() {
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.dismiss();
        }
        this.compositeDisposable.dispose();
    }

    public void handleAnim() {
        View view_$_findCachedViewById;
        View view_$_findCachedViewById2;
        Animation animation = this.animation;
        if (animation != null && (view_$_findCachedViewById2 = _$_findCachedViewById(R.id.ssp)) != null) {
            view_$_findCachedViewById2.startAnimation(animation);
        }
        Animation animation2 = this.userAnimation;
        if (animation2 != null && (view_$_findCachedViewById = _$_findCachedViewById(R.id.kjk)) != null) {
            view_$_findCachedViewById.startAnimation(animation2);
        }
        Animation animation3 = this.userAnimation;
        if (animation3 != null) {
            animation3.setAnimationListener(new Animation.AnimationListener() { // from class: X.0C80
                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationRepeat(Animation animation4) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationStart(Animation animation4) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationEnd(Animation animation4) {
                    View view_$_findCachedViewById3;
                    GuestTalkBeInvitedDialog guestTalkBeInvitedDialog = this.a;
                    Animation animation5 = guestTalkBeInvitedDialog.userAnimationOut;
                    if (animation5 != null && (view_$_findCachedViewById3 = guestTalkBeInvitedDialog._$_findCachedViewById(R.id.kjk)) != null) {
                        view_$_findCachedViewById3.startAnimation(animation5);
                    }
                }
            });
        }
        Animation animation4 = this.userAnimationOut;
        if (animation4 != null) {
            animation4.setAnimationListener(new Animation.AnimationListener() { // from class: X.0C81
                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationRepeat(Animation animation5) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationStart(Animation animation5) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationEnd(Animation animation5) {
                    View view_$_findCachedViewById3;
                    GuestTalkBeInvitedDialog guestTalkBeInvitedDialog = this.a;
                    Animation animation6 = guestTalkBeInvitedDialog.userAnimation;
                    if (animation6 != null && (view_$_findCachedViewById3 = guestTalkBeInvitedDialog._$_findCachedViewById(R.id.kjk)) != null) {
                        view_$_findCachedViewById3.startAnimation(animation6);
                    }
                }
            });
        }
    }

    public final void hideKeyBoard() {
        InputMethodManager inputMethodManager;
        Dialog dialog = getDialog();
        View currentFocus = null;
        if (dialog != null) {
            currentFocus = dialog.getCurrentFocus();
        }
        Context context = getContext();
        if (currentFocus != null && context != null) {
            Object systemService = context.getSystemService("input_method");
            if ((systemService instanceof InputMethodManager) && (inputMethodManager = (InputMethodManager) systemService) != null && inputMethodManager.isActive()) {
                inputMethodManager.hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
            }
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        if (!this.compositeDisposable.isDisposed()) {
            this.compositeDisposable.dispose();
        }
        Animation animation = this.userAnimation;
        if (animation != null) {
            animation.cancel();
        }
        Animation animation2 = this.userAnimationOut;
        if (animation2 != null) {
            animation2.cancel();
        }
        Animation animation3 = this.animation;
        if (animation3 != null) {
            animation3.cancel();
        }
        _$_clearFindViewByIdCache();
    }

    private final void autoRefuseForOverseasUser() {
        String secFromUserId;
        String fromUserIdStr;
        IRoom iRoom = this.room;
        if (iRoom != null) {
            Function0<Unit> function0 = this.replyCallback;
            if (function0 != null) {
                function0.invoke();
            }
            ILinkMicMessageBridge iLinkMicMessageBridge = this.linkMicMessage;
            String str = "";
            if (iLinkMicMessageBridge == null || (secFromUserId = iLinkMicMessageBridge.getSecFromUserId()) == null) {
                secFromUserId = "";
            }
            ILinkMicMessageBridge iLinkMicMessageBridge2 = this.linkMicMessage;
            if (iLinkMicMessageBridge2 != null && (fromUserIdStr = iLinkMicMessageBridge2.getFromUserIdStr()) != null) {
                str = fromUserIdStr;
            }
            C0B3X linkPanelTransitService = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkPanelTransitService();
            if (linkPanelTransitService != null) {
                ((LinkPanelTransitService) linkPanelTransitService).LJIIIIZZ(ReplyType.Reject.ordinal(), iRoom.getId(), secFromUserId, str);
            }
        }
    }

    public void acceptInvite() {
        String secFromUserId;
        String fromUserIdStr;
        IRoom iRoom = this.room;
        if (iRoom != null) {
            Function0<Unit> function0 = this.replyCallback;
            if (function0 != null) {
                function0.invoke();
            }
            ILinkMicMessageBridge iLinkMicMessageBridge = this.linkMicMessage;
            String str = "";
            if (iLinkMicMessageBridge == null || (secFromUserId = iLinkMicMessageBridge.getSecFromUserId()) == null) {
                secFromUserId = "";
            }
            ILinkMicMessageBridge iLinkMicMessageBridge2 = this.linkMicMessage;
            if (iLinkMicMessageBridge2 != null && (fromUserIdStr = iLinkMicMessageBridge2.getFromUserIdStr()) != null) {
                str = fromUserIdStr;
            }
            C0B3X linkPanelTransitService = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkPanelTransitService();
            if (linkPanelTransitService != null) {
                ((LinkPanelTransitService) linkPanelTransitService).LJIIIIZZ(ReplyType.Agree.ordinal(), iRoom.getId(), secFromUserId, str);
            }
            dismiss();
        }
    }

    public final void refuseInvite() {
        String secFromUserId;
        String fromUserIdStr;
        IRoom iRoom = this.room;
        if (iRoom != null) {
            ILinkMicMessageBridge iLinkMicMessageBridge = this.linkMicMessage;
            String str = "";
            if (iLinkMicMessageBridge == null || (secFromUserId = iLinkMicMessageBridge.getSecFromUserId()) == null) {
                secFromUserId = "";
            }
            ILinkMicMessageBridge iLinkMicMessageBridge2 = this.linkMicMessage;
            if (iLinkMicMessageBridge2 != null && (fromUserIdStr = iLinkMicMessageBridge2.getFromUserIdStr()) != null) {
                str = fromUserIdStr;
            }
            C0B3X linkPanelTransitService = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkPanelTransitService();
            if (linkPanelTransitService != null) {
                ((LinkPanelTransitService) linkPanelTransitService).LJIIIIZZ(ReplyType.Reject.ordinal(), iRoom.getId(), secFromUserId, str);
            }
            C295180Bar.LJI("oneself", this.messageBoardInfo, str);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        String fromUserIdStr;
        String ownerUserIdString;
        String str;
        IRoom value;
        super.onResume();
        int currentScene = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene();
        Integer num = this.inviteTeamId;
        boolean z = this.isGameInvite;
        IMessageBoardInfo iMessageBoardInfo = this.messageBoardInfo;
        ILinkMicMessageBridge iLinkMicMessageBridge = this.linkMicMessage;
        String str2 = "";
        if (iLinkMicMessageBridge == null || (fromUserIdStr = iLinkMicMessageBridge.getFromUserIdStr()) == null) {
            fromUserIdStr = "";
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (num != null) {
            int iIntValue = num.intValue();
            if (iIntValue == 1) {
                str2 = "red";
            } else if (iIntValue == 2) {
                str2 = "blue";
            }
            linkedHashMap.put("grouppk_group", str2);
        }
        if (iMessageBoardInfo != null) {
            linkedHashMap.put("request_page", "gift_message_panel");
            linkedHashMap.put("message_text", iMessageBoardInfo.getMsgBoardContent());
        }
        C295180Bar.LJJIII(Integer.valueOf(currentScene), null, linkedHashMap);
        if (z) {
            linkedHashMap.put("request_page", "game_invite");
        }
        linkedHashMap.put("from_user_id", fromUserIdStr);
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null && (value = room.getValue()) != null) {
            ownerUserIdString = value.getOwnerUserIdString();
        } else {
            ownerUserIdString = null;
        }
        if (Intrinsics.areEqual(fromUserIdStr, ownerUserIdString)) {
            str = "anchor";
        } else {
            str = "admin";
        }
        linkedHashMap.put("from_user_type", str);
        MiddlewareLiveLogger.inst().sendLog("livesdk_guest_connection_invited", linkedHashMap, IRoom.class, C274780Aj3.class, C1465640o8N.class);
    }

    public final void setInviteTeamId(Integer num) {
        this.inviteTeamId = num;
    }

    public final void setLinkMicMessage(ILinkMicMessageBridge iLinkMicMessageBridge) {
        this.linkMicMessage = iLinkMicMessageBridge;
    }

    public final void setMLinkerMessage(ILinkerMessageBridge iLinkerMessageBridge) {
        this.mLinkerMessage = iLinkerMessageBridge;
    }

    public final void setReplyCallback(Function0<Unit> function0) {
        this.replyCallback = function0;
    }

    public final void setRoom(IRoom iRoom) {
        this.room = iRoom;
    }

    public final void setCompositeDisposable(CompositeDisposable compositeDisposable) {
        Intrinsics.checkNotNullParameter(compositeDisposable, "<set-?>");
        this.compositeDisposable = compositeDisposable;
    }

    public void setNameContent(String str) {
        ((TextView) _$_findCachedViewById(R.id.ob2)).setText(str);
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        dialogOnCreateDialog.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: X.0C82
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                this.a.hideKeyBoard();
            }
        });
        dialogOnCreateDialog.setCanceledOnTouchOutside(false);
        return dialogOnCreateDialog;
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
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        boolean zBooleanValue;
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120c0d);
        this.animation = AnimationUtils.loadAnimation(getContext(), R.anim.__res_0x7f010367);
        this.userAnimation = AnimationUtils.loadAnimation(getContext(), R.anim.__res_0x7f010368);
        this.userAnimationOut = AnimationUtils.loadAnimation(getContext(), R.anim.__res_0x7f010369);
        Animation animation = this.userAnimation;
        if (animation != null) {
            animation.setRepeatCount(-1);
        }
        Animation animation2 = this.animation;
        if (animation2 != null) {
            animation2.setInterpolator(new LinearInterpolator());
        }
        Animation animation3 = this.userAnimation;
        if (animation3 != null) {
            animation3.setInterpolator(new LinearInterpolator());
        }
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtKa = C309360Bxj.LJFF().Ka();
        if (interfaceC1162204ZtKa != null) {
            zBooleanValue = interfaceC1162204ZtKa.getValue().booleanValue();
        } else {
            zBooleanValue = false;
        }
        this.isKtvOn = zBooleanValue;
    }

    public void refuseInvite(String refuseType) {
        String secFromUserId;
        String fromUserIdStr;
        Intrinsics.checkNotNullParameter(refuseType, "refuseType");
        IRoom iRoom = this.room;
        if (iRoom != null) {
            ILinkMicMessageBridge iLinkMicMessageBridge = this.linkMicMessage;
            String str = "";
            if (iLinkMicMessageBridge == null || (secFromUserId = iLinkMicMessageBridge.getSecFromUserId()) == null) {
                secFromUserId = "";
            }
            ILinkMicMessageBridge iLinkMicMessageBridge2 = this.linkMicMessage;
            if (iLinkMicMessageBridge2 != null && (fromUserIdStr = iLinkMicMessageBridge2.getFromUserIdStr()) != null) {
                str = fromUserIdStr;
            }
            C0B3X linkPanelTransitService = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkPanelTransitService();
            if (linkPanelTransitService != null) {
                ((LinkPanelTransitService) linkPanelTransitService).LJIIIIZZ(ReplyType.Reject.ordinal(), iRoom.getId(), secFromUserId, str);
            }
            C295180Bar.LJI(refuseType, this.messageBoardInfo, str);
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        String ownerUserIdString;
        IImageModel invitorAvatar;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        ILinkMicMessageBridge iLinkMicMessageBridge = this.linkMicMessage;
        if (iLinkMicMessageBridge != null) {
            IRoom iRoom = this.room;
            String invitorNickName = null;
            if (iRoom != null) {
                ownerUserIdString = iRoom.getOwnerUserIdString();
            } else {
                ownerUserIdString = null;
            }
            boolean z = !Intrinsics.areEqual(ownerUserIdString, iLinkMicMessageBridge.getFromUserIdStr());
            GameInviteInfo gameInviteInfo = iLinkMicMessageBridge.getGameInviteInfo();
            if (gameInviteInfo != null && gameInviteInfo.isGameInvite()) {
                this.isGameInvite = true;
            }
            handleDialogTitle(iLinkMicMessageBridge, z);
            ImageView imageView = (ImageView) _$_findCachedViewById(R.id.kjk);
            IInvitorInfo invitorInfo = iLinkMicMessageBridge.getInvitorInfo();
            if (invitorInfo != null) {
                invitorAvatar = invitorInfo.getInvitorAvatar();
            } else {
                invitorAvatar = null;
            }
            LiveImageUtils.LJIJJLI(imageView, invitorAvatar, R.drawable.__res_0x7f086d28);
            IInvitorInfo invitorInfo2 = iLinkMicMessageBridge.getInvitorInfo();
            if (invitorInfo2 != null) {
                invitorNickName = invitorInfo2.getInvitorNickName();
            }
            setNameContent(invitorNickName);
            this.messageBoardInfo = iLinkMicMessageBridge.getMessageBoardInfo();
        }
        handleAnim();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.vui), C05F3.LIZ(500L, new ALambdaS890S0100000_6(this, 173)));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.qm), C05F3.LIZ(500L, new ALambdaS890S0100000_6(this, 174)));
        ((TextView) _$_findCachedViewById(R.id.vui)).setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f119cad, Integer.valueOf(this.countDown)));
        this.compositeDisposable.add(C1631590sS2.LIZLLL(1L, TimeUnit.SECONDS).take(this.countDown + 1).map(new AFunctionS440S0100000_6((Function1) new ALambdaS890S0100000_6(this, 175), 3)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 176), 94)));
    }

    public void handleDialogTitle(ILinkMicMessageBridge msg, boolean z) {
        String str;
        SpannableStringBuilder spannableStringBuilder;
        String strLJJIII;
        String strLJJIII2;
        String strLJJIII3;
        Intrinsics.checkNotNullParameter(msg, "msg");
        IText inviteMsg = msg.getInviteMsg();
        boolean z2 = false;
        int i = R.string.__res_0x7f119ceb;
        if (inviteMsg != null) {
            if (z) {
                strLJJIII3 = C1621630sBy.LJJIII(R.string.__res_0x7f119ce7);
            } else {
                strLJJIII3 = C1621630sBy.LJJIII(R.string.__res_0x7f119ceb);
            }
            ((TextView) _$_findCachedViewById(R.id.l6__res_0x7f0a520e)).setText(C1596160rWt.LJII(msg.getInviteMsg(), strLJJIII3, false));
            return;
        }
        if (LinkPanelUtilKt.LJJIII() && msg.getJoinTeamFightInfo() != null) {
            ITeamFightJoinTeamInfo joinTeamFightInfo = msg.getJoinTeamFightInfo();
            Intrinsics.checkNotNull(joinTeamFightInfo);
            if (joinTeamFightInfo.getTeamId() > 0) {
                ITeamFightJoinTeamInfo joinTeamFightInfo2 = msg.getJoinTeamFightInfo();
                Intrinsics.checkNotNull(joinTeamFightInfo2);
                Intrinsics.checkNotNullParameter(joinTeamFightInfo2, "<this>");
                if (((int) joinTeamFightInfo2.getTeamId()) == 1) {
                    z2 = true;
                }
                ITeamFightJoinTeamInfo joinTeamFightInfo3 = msg.getJoinTeamFightInfo();
                Intrinsics.checkNotNull(joinTeamFightInfo3);
                this.inviteTeamId = Integer.valueOf((int) joinTeamFightInfo3.getTeamId());
                if (z2) {
                    str = "#FE2C55";
                } else {
                    str = "#27A4FF";
                }
                int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str);
                if (z) {
                    spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) C1621630sBy.LJJIII(R.string.__res_0x7f11b0d3));
                    if (z2) {
                        strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11b0f8);
                    } else {
                        strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11b0dc);
                    }
                    spannableStringBuilder.append((CharSequence) strLJJIII2);
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor), 5, 9, 33);
                } else {
                    spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) C1621630sBy.LJJIII(R.string.__res_0x7f11b0d6));
                    if (z2) {
                        strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11b0f8);
                    } else {
                        strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11b0dc);
                    }
                    spannableStringBuilder.append((CharSequence) strLJJIII);
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor), 4, 8, 33);
                }
                ((TextView) _$_findCachedViewById(R.id.l6__res_0x7f0a520e)).setText(spannableStringBuilder);
                return;
            }
        }
        if (z) {
            ((TextView) _$_findCachedViewById(R.id.l6__res_0x7f0a520e)).setText(R.string.__res_0x7f119ce7);
            return;
        }
        TextView textView = (TextView) _$_findCachedViewById(R.id.l6__res_0x7f0a520e);
        if (C294920BaR.LIZ().LIZJ) {
            i = R.string.__res_0x7f119cec;
        }
        textView.setText(i);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d39a5, viewGroup, false);
    }
}
