package com.bytedance.android.live.liveinteract.interact.audience.dialog;

import X.C1621630sBy;
import X.C1631590sS2;
import X.C294890BaO;
import X.C312740C7p;
import Y.ACListenerS43S0100000_6;
import Y.AConsumerS94S0100000_6;
import Y.AFunctionS440S0100000_6;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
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
import com.bytedance.android.live.liveinteract.interact.audience.dialog.InteractAudienceGuestInviteDialog;
import com.bytedance.android.live.liveinteract.plantform.model.IMessageBoardInfo;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge;
import com.bytedance.android.livesdk.message.model.IInvitorInfo;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.ss.android.ugc.aweme.R;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class InteractAudienceGuestInviteDialog extends LiveDialogFragment {
    public static final C312740C7p Companion = new Object() { // from class: X.0C7p
    };
    public static final String TAG = "InteractAudienceGuestInviteDialog";
    public Animation animation;
    public ILinkMicMessageBridge mLinkMicMessage;
    public IRoom mRoom;
    public Animation mUserAnimation;
    public Animation mUserAnimationOut;
    public IMessageBoardInfo messageBoardInfo;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public CompositeDisposable mCompositeDisposable = new CompositeDisposable();
    public int mTimeDown = 9;

    public final CompositeDisposable getMCompositeDisposable() {
        return this.mCompositeDisposable;
    }

    public final ILinkMicMessageBridge getMLinkMicMessage() {
        return this.mLinkMicMessage;
    }

    public final IRoom getMRoom() {
        return this.mRoom;
    }

    public final int getMTimeDown() {
        return this.mTimeDown;
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    private final void setAnimation() {
        View view_$_findCachedViewById;
        View view_$_findCachedViewById2;
        Animation animation = this.mUserAnimation;
        if (animation != null) {
            animation.setAnimationListener(new Animation.AnimationListener() { // from class: X.0C7q
                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationRepeat(Animation animation2) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationStart(Animation animation2) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationEnd(Animation animation2) {
                    View view_$_findCachedViewById3;
                    InteractAudienceGuestInviteDialog interactAudienceGuestInviteDialog = this.a;
                    Animation animation3 = interactAudienceGuestInviteDialog.mUserAnimationOut;
                    if (animation3 != null && (view_$_findCachedViewById3 = interactAudienceGuestInviteDialog._$_findCachedViewById(R.id.kjk)) != null) {
                        view_$_findCachedViewById3.startAnimation(animation3);
                    }
                }
            });
        }
        Animation animation2 = this.mUserAnimationOut;
        if (animation2 != null) {
            animation2.setAnimationListener(new Animation.AnimationListener() { // from class: X.0C7r
                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationRepeat(Animation animation3) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationStart(Animation animation3) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationEnd(Animation animation3) {
                    View view_$_findCachedViewById3;
                    InteractAudienceGuestInviteDialog interactAudienceGuestInviteDialog = this.a;
                    Animation animation4 = interactAudienceGuestInviteDialog.mUserAnimation;
                    if (animation4 != null && (view_$_findCachedViewById3 = interactAudienceGuestInviteDialog._$_findCachedViewById(R.id.kjk)) != null) {
                        view_$_findCachedViewById3.startAnimation(animation4);
                    }
                }
            });
        }
        Animation animation3 = this.animation;
        if (animation3 != null && (view_$_findCachedViewById2 = _$_findCachedViewById(R.id.awc)) != null) {
            view_$_findCachedViewById2.startAnimation(animation3);
        }
        Animation animation4 = this.mUserAnimation;
        if (animation4 != null && (view_$_findCachedViewById = _$_findCachedViewById(R.id.kjk)) != null) {
            view_$_findCachedViewById.startAnimation(animation4);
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

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.mCompositeDisposable.dispose();
        Animation animation = this.mUserAnimation;
        if (animation != null) {
            animation.cancel();
        }
        Animation animation2 = this.mUserAnimationOut;
        if (animation2 != null) {
            animation2.cancel();
        }
        Animation animation3 = this.animation;
        if (animation3 != null) {
            animation3.cancel();
        }
        _$_clearFindViewByIdCache();
    }

    public final void setMLinkMicMessage(ILinkMicMessageBridge iLinkMicMessageBridge) {
        this.mLinkMicMessage = iLinkMicMessageBridge;
    }

    public final void setMRoom(IRoom iRoom) {
        this.mRoom = iRoom;
    }

    public final void setMTimeDown(int i) {
        this.mTimeDown = i;
    }

    public final void setMCompositeDisposable(CompositeDisposable compositeDisposable) {
        Intrinsics.checkNotNullParameter(compositeDisposable, "<set-?>");
        this.mCompositeDisposable = compositeDisposable;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        dialogOnCreateDialog.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: X.0C7s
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
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120c0d);
        this.animation = AnimationUtils.loadAnimation(getContext(), R.anim.__res_0x7f010367);
        this.mUserAnimation = AnimationUtils.loadAnimation(getContext(), R.anim.__res_0x7f010368);
        this.mUserAnimationOut = AnimationUtils.loadAnimation(getContext(), R.anim.__res_0x7f010369);
        Animation animation = this.mUserAnimation;
        if (animation != null) {
            animation.setRepeatCount(-1);
        }
        Animation animation2 = this.animation;
        if (animation2 != null) {
            animation2.setInterpolator(new LinearInterpolator());
        }
        Animation animation3 = this.mUserAnimation;
        if (animation3 != null) {
            animation3.setInterpolator(new LinearInterpolator());
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        String ownerUserIdString;
        int i;
        IImageModel invitorAvatar;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        ILinkMicMessageBridge iLinkMicMessageBridge = this.mLinkMicMessage;
        if (iLinkMicMessageBridge != null) {
            IRoom iRoom = this.mRoom;
            if (iRoom == null || (ownerUserIdString = iRoom.getOwnerUserIdString()) == null) {
                ownerUserIdString = "";
            }
            if (!iLinkMicMessageBridge.isFromUser(ownerUserIdString)) {
                ((TextView) _$_findCachedViewById(R.id.l6__res_0x7f0a520e)).setText(R.string.__res_0x7f119ce7);
            } else {
                TextView textView = (TextView) _$_findCachedViewById(R.id.l6__res_0x7f0a520e);
                if (C294890BaO.LJIIIIZZ()) {
                    i = R.string.__res_0x7f119cec;
                } else {
                    i = R.string.__res_0x7f119ceb;
                }
                textView.setText(i);
            }
            ImageView imageView = (ImageView) _$_findCachedViewById(R.id.kjk);
            IInvitorInfo invitorInfo = iLinkMicMessageBridge.getInvitorInfo();
            String invitorNickName = null;
            if (invitorInfo != null) {
                invitorAvatar = invitorInfo.getInvitorAvatar();
            } else {
                invitorAvatar = null;
            }
            LiveImageUtils.LJIJJLI(imageView, invitorAvatar, R.drawable.__res_0x7f086d28);
            TextView textView2 = (TextView) _$_findCachedViewById(R.id.ob2);
            IInvitorInfo invitorInfo2 = iLinkMicMessageBridge.getInvitorInfo();
            if (invitorInfo2 != null) {
                invitorNickName = invitorInfo2.getInvitorNickName();
            }
            textView2.setText(invitorNickName);
            this.messageBoardInfo = iLinkMicMessageBridge.getMessageBoardInfo();
        }
        setAnimation();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.vui), new ACListenerS43S0100000_6(this, 113));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.qm), new ACListenerS43S0100000_6(this, 114));
        ((TextView) _$_findCachedViewById(R.id.vui)).setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f119cad, Integer.valueOf(this.mTimeDown)));
        this.mCompositeDisposable.add(C1631590sS2.LIZLLL(1L, TimeUnit.SECONDS).take(this.mTimeDown + 1).map(new AFunctionS440S0100000_6((Function1) new ALambdaS890S0100000_6(this, 137), 2)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 138), 70)));
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d399e, viewGroup, false);
    }
}
