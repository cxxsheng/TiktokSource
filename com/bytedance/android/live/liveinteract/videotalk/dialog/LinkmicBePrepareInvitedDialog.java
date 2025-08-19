package com.bytedance.android.live.liveinteract.videotalk.dialog;

import X.C0C3E;
import X.C292570BSa;
import X.C312160C5j;
import X.C668970Q5s;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.chatroom.model.LinkerPrepareInviteContent;
import com.bytedance.android.livesdk.chatroom.model.LinkerPrepareInviteContentKt;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import com.ss.android.ugc.aweme.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class LinkmicBePrepareInvitedDialog extends VideoTalkBeInvitedDialogV2 {
    public static final C312160C5j Companion = new Object() { // from class: X.0C5j
    };
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();

    @Override // com.bytedance.android.live.liveinteract.videotalk.dialog.VideoTalkBeInvitedDialogV2, com.bytedance.android.live.liveinteract.linkpanel.dialog.GuestTalkBeInvitedDialog
    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // com.bytedance.android.live.liveinteract.linkpanel.dialog.GuestTalkBeInvitedDialog
    public void acceptInvite() {
        prepareReply(1);
        dismiss();
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.dialog.VideoTalkBeInvitedDialogV2, com.bytedance.android.live.liveinteract.linkpanel.dialog.GuestTalkBeInvitedDialog, com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.bytedance.android.live.liveinteract.linkpanel.dialog.GuestTalkBeInvitedDialog
    public void refuseInvite(String refuseType) {
        Intrinsics.checkNotNullParameter(refuseType, "refuseType");
        prepareReply(2);
        dismiss();
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.dialog.VideoTalkBeInvitedDialogV2, com.bytedance.android.live.liveinteract.linkpanel.dialog.GuestTalkBeInvitedDialog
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

    private final void prepareReply(int i) {
        long fromRoomId;
        String fromUserId;
        C0C3E c0c3eLIZ;
        LinkerPrepareInviteContent linkerPrepareInviteContent;
        String source;
        LinkerPrepareInviteContent linkerPrepareInviteContent2;
        LinkerPrepareInviteContent linkerPrepareInviteContent3;
        ILinkerMessageBridge mLinkerMessage = getMLinkerMessage();
        if (mLinkerMessage != null && (linkerPrepareInviteContent3 = mLinkerMessage.getLinkerPrepareInviteContent()) != null) {
            fromRoomId = linkerPrepareInviteContent3.getFromRoomId();
        } else {
            fromRoomId = 0;
        }
        ILinkerMessageBridge mLinkerMessage2 = getMLinkerMessage();
        String str = "";
        if (mLinkerMessage2 == null || (linkerPrepareInviteContent2 = mLinkerMessage2.getLinkerPrepareInviteContent()) == null || (fromUserId = LinkerPrepareInviteContentKt.getFromUserId(linkerPrepareInviteContent2)) == null) {
            fromUserId = "";
        }
        ILinkerMessageBridge mLinkerMessage3 = getMLinkerMessage();
        if (mLinkerMessage3 != null && (linkerPrepareInviteContent = mLinkerMessage3.getLinkerPrepareInviteContent()) != null && (source = linkerPrepareInviteContent.getSource()) != null) {
            str = source;
        }
        if (fromRoomId != 0 && IsNotNullOrEmptyKt.isNotNullOrEmpty(fromUserId) && (c0c3eLIZ = C292570BSa.LIZ()) != null) {
            c0c3eLIZ.jh(i, fromRoomId, fromUserId, str);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.dialog.VideoTalkBeInvitedDialogV2, com.bytedance.android.live.liveinteract.linkpanel.dialog.GuestTalkBeInvitedDialog, com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        LinkerPrepareInviteContent linkerPrepareInviteContent;
        IImageModel avatarThumb;
        TextView textView;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        ILinkerMessageBridge mLinkerMessage = getMLinkerMessage();
        if (mLinkerMessage != null && (linkerPrepareInviteContent = mLinkerMessage.getLinkerPrepareInviteContent()) != null) {
            ImageView imageView = (ImageView) _$_findCachedViewById(R.id.kjk);
            IBaseUser invitorUser = linkerPrepareInviteContent.getInvitorUser();
            String defaultPattern = null;
            if (invitorUser != null) {
                avatarThumb = invitorUser.getAvatarThumb();
            } else {
                avatarThumb = null;
            }
            LiveImageUtils.LJIJJLI(imageView, avatarThumb, R.drawable.__res_0x7f086d28);
            TextView textView2 = (TextView) _$_findCachedViewById(R.id.ob2);
            IText content = linkerPrepareInviteContent.getContent();
            if (content != null) {
                defaultPattern = content.getDefaultPattern();
            }
            textView2.setText(defaultPattern);
            String subtitle = linkerPrepareInviteContent.getSubtitle();
            if (subtitle != null && (textView = (TextView) _$_findCachedViewById(R.id.uwp)) != null) {
                textView.setVisibility(0);
                textView.setText(subtitle);
            }
        }
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.dialog.VideoTalkBeInvitedDialogV2, com.bytedance.android.live.liveinteract.linkpanel.dialog.GuestTalkBeInvitedDialog, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (C668970Q5s.LJJJJJ().LIZ()) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d39b1, viewGroup, false);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d39b0, viewGroup, false);
    }
}
