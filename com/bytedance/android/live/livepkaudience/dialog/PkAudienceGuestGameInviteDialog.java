package com.bytedance.android.live.livepkaudience.dialog;

import X.C0CP6;
import X.C1621630sBy;
import X.C1631590sS2;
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
import android.view.inputmethod.InputMethodManager;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.liveinteract.multianchor.model.LinkmicBizExtra;
import com.bytedance.android.live.liveinteract.plantform.model.MessageBoardInfo;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.link.model.bridge.IOpenGameConfigBridge;
import com.bytedance.android.livesdk.message.model.InvitorInfo;
import com.bytedance.android.livesdk.message.model.LinkMicMessage;
import com.bytedance.android.livesdkapi.depend.model.live.LinkerGame;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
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
public final class PkAudienceGuestGameInviteDialog extends LiveDialogFragment {
    public static final C0CP6 Companion = new Object() { // from class: X.0CP6
    };
    public static final String TAG = "PkAudienceGuestGameInviteDialog";
    public LinkMicMessage mLinkMicMessage;
    public Room mRoom;
    public MessageBoardInfo messageBoardInfo;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public CompositeDisposable mCompositeDisposable = new CompositeDisposable();
    public int mTimeDown = 9;

    public final CompositeDisposable getMCompositeDisposable() {
        return this.mCompositeDisposable;
    }

    public final LinkMicMessage getMLinkMicMessage() {
        return this.mLinkMicMessage;
    }

    public final Room getMRoom() {
        return this.mRoom;
    }

    public final int getMTimeDown() {
        return this.mTimeDown;
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.mCompositeDisposable.dispose();
        _$_clearFindViewByIdCache();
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

    public final void setMLinkMicMessage(LinkMicMessage linkMicMessage) {
        this.mLinkMicMessage = linkMicMessage;
    }

    public final void setMRoom(Room room) {
        this.mRoom = room;
    }

    public final void setMTimeDown(int i) {
        this.mTimeDown = i;
    }

    public final void setMCompositeDisposable(CompositeDisposable compositeDisposable) {
        Intrinsics.checkNotNullParameter(compositeDisposable, "<set-?>");
        this.mCompositeDisposable = compositeDisposable;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120c0d);
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        dialogOnCreateDialog.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: X.0CP4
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

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        String str;
        ImageModel imageModel;
        LinkmicBizExtra linkmicBizExtra;
        IOpenGameConfigBridge openGameConfig;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        LinkMicMessage linkMicMessage = this.mLinkMicMessage;
        if (linkMicMessage != null) {
            TextView textView = (TextView) _$_findCachedViewById(R.id._2ha_res_0x7f0ab92f);
            Object[] objArr = new Object[1];
            InvitorInfo invitorInfo = linkMicMessage.invitorInfo;
            if (invitorInfo == null || (str = invitorInfo.invitorNickName) == null) {
                str = "";
            }
            objArr[0] = str;
            textView.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f118e9f, objArr));
            ImageView imageView = (ImageView) _$_findCachedViewById(R.id.iv_avatar);
            InvitorInfo invitorInfo2 = linkMicMessage.invitorInfo;
            if (invitorInfo2 != null) {
                imageModel = invitorInfo2.invitorAvatar;
            } else {
                imageModel = null;
            }
            LiveImageUtils.LJJ(imageView, imageModel, _$_findCachedViewById(R.id.iv_avatar).getWidth(), _$_findCachedViewById(R.id.iv_avatar).getHeight(), R.drawable.__res_0x7f086d28);
            this.messageBoardInfo = linkMicMessage.messageBoardInfo;
            LinkerGame linkerGame = linkMicMessage.gameInfo;
            if (linkerGame != null && (linkmicBizExtra = linkerGame.bizExtra) != null && (openGameConfig = linkmicBizExtra.getOpenGameConfig()) != null) {
                IImageModel iconImage = openGameConfig.getIconImage();
                if (iconImage != null) {
                    ImageUtil.loadImageWithRadius((ImageView) _$_findCachedViewById(R.id.jrp), iconImage, 0, 8);
                }
                String gameTitle = openGameConfig.getGameTitle();
                if (gameTitle != null) {
                    ((TextView) _$_findCachedViewById(R.id._2g__res_0x7f0ab92e)).setText(gameTitle);
                }
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.cc2), new ACListenerS43S0100000_6(this, 197));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.cb5), new ACListenerS43S0100000_6(this, 198));
        ((TextView) _$_findCachedViewById(R.id.cc2)).setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f119cad, Integer.valueOf(this.mTimeDown)));
        this.mCompositeDisposable.add(C1631590sS2.LIZLLL(1L, TimeUnit.SECONDS).take(this.mTimeDown + 1).map(new AFunctionS440S0100000_6((Function1) new ALambdaS890S0100000_6(this, 458), 25)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 459), 226)));
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3c16, viewGroup, false);
    }
}
