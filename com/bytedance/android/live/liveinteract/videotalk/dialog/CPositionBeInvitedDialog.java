package com.bytedance.android.live.liveinteract.videotalk.dialog;

import X.C05F3;
import X.C1621630sBy;
import X.C1631590sS2;
import X.C309360Bxj;
import X.C312800C7v;
import X.C313420CAf;
import X.C313820CBt;
import X.C313830CBu;
import X.C313850CBw;
import X.InterfaceC1162204Zt;
import X.InterfaceC309820ByT;
import X.InterfaceC309910Byc;
import X.InterfaceC309940Byf;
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
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.voicechat.IVoiceChatGuestService;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge;
import com.bytedance.android.livesdk.message.linker.ILinkerEnlargeGuestApplyContent;
import com.bytedance.android.livesdk.message.linker.LinkerEnlargeGuestInviteContent;
import com.bytedance.android.livesdk.message.linker.LinkerEnlargeGuestInviteContentKt;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class CPositionBeInvitedDialog extends LiveDialogFragment {
    public boolean isAnchor;
    public ILinkerMessageBridge linkerMsg;
    public boolean replied;
    public long roomId;
    public static final C313850CBw Companion = new C313850CBw();
    public static final String VIDEO_ICON_URL = "https://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/ttlive_ic_c_position_be_invite.png";
    public static final String AUDIO_ICON_URL = "https://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/ttlive_ic_c_position_audio_be_invite.png";
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public CompositeDisposable compositeDisposable = new CompositeDisposable();
    public String replyToUserId = "";
    public int mTimeDown = 9;
    public ShowType showType = ShowType.Invite;
    public RoomType mRoomType = RoomType.Video;

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class RoomType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ RoomType[] $VALUES;
        public static final RoomType Audio;
        public static final RoomType Video;

        public static EnumEntries<RoomType> getEntries() {
            return $ENTRIES;
        }

        public static RoomType[] values() {
            return (RoomType[]) $VALUES.clone();
        }

        static {
            RoomType roomType = new RoomType("Video", 0);
            Video = roomType;
            RoomType roomType2 = new RoomType("Audio", 1);
            Audio = roomType2;
            RoomType[] roomTypeArr = {roomType, roomType2};
            $VALUES = roomTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(roomTypeArr);
        }

        public static RoomType valueOf(String str) {
            return (RoomType) Enum.valueOf(RoomType.class, str);
        }

        public RoomType(String str, int i) {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ShowType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ShowType[] $VALUES;
        public static final ShowType Apply;
        public static final ShowType Invite;

        public static EnumEntries<ShowType> getEntries() {
            return $ENTRIES;
        }

        public static ShowType[] values() {
            return (ShowType[]) $VALUES.clone();
        }

        static {
            ShowType showType = new ShowType("Invite", 0);
            Invite = showType;
            ShowType showType2 = new ShowType("Apply", 1);
            Apply = showType2;
            ShowType[] showTypeArr = {showType, showType2};
            $VALUES = showTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(showTypeArr);
        }

        public static ShowType valueOf(String str) {
            return (ShowType) Enum.valueOf(ShowType.class, str);
        }

        public ShowType(String str, int i) {
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.compositeDisposable.dispose();
        if (!this.replied) {
            reply(false, false);
        }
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

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120c0d);
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        dialogOnCreateDialog.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: X.0CCy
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

    private final String findUserName(String str) {
        boolean z;
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter;
        ILinkPlayerInfoBridge iLinkPlayerInfoBridgeS;
        IBaseUser user;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return null;
        }
        if (this.isAnchor) {
            if (this.mRoomType == RoomType.Video) {
                InterfaceC309910Byc.n2.getClass();
                InterfaceC309910Byc interfaceC309910BycLIZ = C313420CAf.LIZ();
                if (interfaceC309910BycLIZ == null) {
                    return null;
                }
                linkUserInfoCenter = interfaceC309910BycLIZ.getLinkUserInfoCenter();
            } else {
                IVoiceChatGuestService.Companion.getClass();
                IVoiceChatGuestService iVoiceChatGuestServiceLIZ = C313820CBt.LIZ();
                if (iVoiceChatGuestServiceLIZ == null) {
                    return null;
                }
                linkUserInfoCenter = iVoiceChatGuestServiceLIZ.getLinkUserInfoCenter();
            }
        } else if (this.mRoomType == RoomType.Video) {
            InterfaceC309940Byf.o2.getClass();
            InterfaceC309940Byf interfaceC309940ByfLIZ = C312800C7v.LIZ();
            if (interfaceC309940ByfLIZ == null) {
                return null;
            }
            linkUserInfoCenter = interfaceC309940ByfLIZ.getLinkUserInfoCenter();
        } else {
            IVoiceChatGuestService.Companion.getClass();
            IVoiceChatGuestService iVoiceChatGuestServiceLIZ2 = C313820CBt.LIZ();
            if (iVoiceChatGuestServiceLIZ2 == null) {
                return null;
            }
            linkUserInfoCenter = iVoiceChatGuestServiceLIZ2.getLinkUserInfoCenter();
        }
        if (linkUserInfoCenter == null || (iLinkPlayerInfoBridgeS = linkUserInfoCenter.S(str, null)) == null || (user = iLinkPlayerInfoBridgeS.getUser()) == null) {
            return null;
        }
        return user.getNickName();
    }

    public final void reply(boolean z, boolean z2) {
        this.replied = true;
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter = null;
        if (this.isAnchor) {
            InterfaceC309910Byc.n2.getClass();
            InterfaceC309910Byc interfaceC309910BycLIZ = C313420CAf.LIZ();
            if (interfaceC309910BycLIZ != null) {
                linkUserInfoCenter = interfaceC309910BycLIZ.getLinkUserInfoCenter();
            }
            logReplyCPositionInvite(z, z2, linkUserInfoCenter, this.replyToUserId, this.showType);
            if (this.mRoomType == RoomType.Video) {
                InterfaceC309910Byc interfaceC309910BycLIZ2 = C313420CAf.LIZ();
                if (interfaceC309910BycLIZ2 != null) {
                    interfaceC309910BycLIZ2.replyCPosition(this.roomId, this.replyToUserId, z);
                    return;
                }
                return;
            }
            InterfaceC309820ByT.LJJJJL.getClass();
            InterfaceC309820ByT interfaceC309820ByTLIZ = C313830CBu.LIZ();
            if (interfaceC309820ByTLIZ == null) {
                return;
            }
            interfaceC309820ByTLIZ.replyCPosition(this.roomId, this.replyToUserId, z);
            return;
        }
        InterfaceC309940Byf.o2.getClass();
        InterfaceC309940Byf interfaceC309940ByfLIZ = C312800C7v.LIZ();
        if (interfaceC309940ByfLIZ != null) {
            linkUserInfoCenter = interfaceC309940ByfLIZ.getLinkUserInfoCenter();
        }
        logReplyCPositionInvite(z, z2, linkUserInfoCenter, this.replyToUserId, this.showType);
        if (this.mRoomType == RoomType.Video) {
            InterfaceC309940Byf interfaceC309940ByfLIZ2 = C312800C7v.LIZ();
            if (interfaceC309940ByfLIZ2 == null) {
                return;
            }
            interfaceC309940ByfLIZ2.replyCPosition(this.roomId, this.replyToUserId, z);
            return;
        }
        IVoiceChatGuestService.Companion.getClass();
        IVoiceChatGuestService iVoiceChatGuestServiceLIZ = C313820CBt.LIZ();
        if (iVoiceChatGuestServiceLIZ == null) {
            return;
        }
        iVoiceChatGuestServiceLIZ.replyCPosition(this.roomId, this.replyToUserId, z);
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        ILinkerEnlargeGuestApplyContent linkerEnlargeGuestApplyContent;
        ILinkerEnlargeGuestApplyContent linkerEnlargeGuestApplyContent2;
        LinkerEnlargeGuestInviteContent linkerEnlargeGuestInviteContent;
        LinkerEnlargeGuestInviteContent linkerEnlargeGuestInviteContent2;
        IImageModel uiImage;
        ILinkerEnlargeGuestApplyContent linkerEnlargeGuestApplyContent3;
        ILinkerEnlargeGuestApplyContent linkerEnlargeGuestApplyContent4;
        LinkerEnlargeGuestInviteContent linkerEnlargeGuestInviteContent3;
        LinkerEnlargeGuestInviteContent linkerEnlargeGuestInviteContent4;
        String fromUidStr;
        String applyPrompts;
        String ownerUserIdString;
        String fromUid;
        IRoom value;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        ILinkerMessageBridge iLinkerMessageBridge = this.linkerMsg;
        IImageModel uiImage2 = null;
        if (iLinkerMessageBridge != null) {
            if (this.showType == ShowType.Invite) {
                InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
                if (room != null && (value = room.getValue()) != null) {
                    ownerUserIdString = value.getOwnerUserIdString();
                } else {
                    ownerUserIdString = null;
                }
                LinkerEnlargeGuestInviteContent linkerEnlargeGuestInviteContent5 = iLinkerMessageBridge.getLinkerEnlargeGuestInviteContent();
                if (linkerEnlargeGuestInviteContent5 != null) {
                    fromUid = LinkerEnlargeGuestInviteContentKt.getFromUid(linkerEnlargeGuestInviteContent5);
                } else {
                    fromUid = null;
                }
                if (!Intrinsics.areEqual(ownerUserIdString, fromUid)) {
                    ((TextView) _$_findCachedViewById(R.id.l6__res_0x7f0a520e)).setText(R.string.__res_0x7f11b096);
                } else {
                    ((TextView) _$_findCachedViewById(R.id.l6__res_0x7f0a520e)).setText(R.string.__res_0x7f11b097);
                }
            } else {
                ILinkerEnlargeGuestApplyContent linkerEnlargeGuestApplyContent5 = iLinkerMessageBridge.getLinkerEnlargeGuestApplyContent();
                if (linkerEnlargeGuestApplyContent5 != null && (applyPrompts = linkerEnlargeGuestApplyContent5.getApplyPrompts()) != null && applyPrompts.length() != 0) {
                    ((TextView) _$_findCachedViewById(R.id.l6__res_0x7f0a520e)).setText(applyPrompts);
                } else {
                    ILinkerEnlargeGuestApplyContent linkerEnlargeGuestApplyContent6 = iLinkerMessageBridge.getLinkerEnlargeGuestApplyContent();
                    if (linkerEnlargeGuestApplyContent6 == null || (fromUidStr = linkerEnlargeGuestApplyContent6.getFromUidStr()) == null) {
                        fromUidStr = "";
                    }
                    String strFindUserName = findUserName(fromUidStr);
                    if (strFindUserName == null) {
                        strFindUserName = "用户";
                    }
                    ((TextView) _$_findCachedViewById(R.id.l6__res_0x7f0a520e)).setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f11b0a0, strFindUserName));
                }
            }
        }
        if (this.mRoomType == RoomType.Video) {
            ((ImageView) _$_findCachedViewById(R.id.l7l)).setVisibility(0);
            ILinkerMessageBridge iLinkerMessageBridge2 = this.linkerMsg;
            if (iLinkerMessageBridge2 != null && (linkerEnlargeGuestInviteContent4 = iLinkerMessageBridge2.getLinkerEnlargeGuestInviteContent()) != null) {
                uiImage = linkerEnlargeGuestInviteContent4.getUiImage();
            } else {
                uiImage = null;
            }
            if (uiImage != null) {
                ViewGroup.LayoutParams layoutParams = _$_findCachedViewById(R.id.l7l).getLayoutParams();
                layoutParams.width = -1;
                layoutParams.height = UtilityKotlinExtentionsKt.LJIIJ(188);
                ImageView imageView = (ImageView) _$_findCachedViewById(R.id.l7l);
                ILinkerMessageBridge iLinkerMessageBridge3 = this.linkerMsg;
                if (iLinkerMessageBridge3 != null && (linkerEnlargeGuestInviteContent3 = iLinkerMessageBridge3.getLinkerEnlargeGuestInviteContent()) != null) {
                    uiImage2 = linkerEnlargeGuestInviteContent3.getUiImage();
                }
                ImageUtil.LJFF(imageView, uiImage2, -1, -1, false, 0, ImageView.ScaleType.FIT_CENTER, null);
            } else {
                ILinkerMessageBridge iLinkerMessageBridge4 = this.linkerMsg;
                if (iLinkerMessageBridge4 != null && (linkerEnlargeGuestApplyContent3 = iLinkerMessageBridge4.getLinkerEnlargeGuestApplyContent()) != null && linkerEnlargeGuestApplyContent3.getUiImage() != null) {
                    ViewGroup.LayoutParams layoutParams2 = _$_findCachedViewById(R.id.l7l).getLayoutParams();
                    layoutParams2.width = -1;
                    layoutParams2.height = UtilityKotlinExtentionsKt.LJIIJ(188);
                    ImageView imageView2 = (ImageView) _$_findCachedViewById(R.id.l7l);
                    ILinkerMessageBridge iLinkerMessageBridge5 = this.linkerMsg;
                    if (iLinkerMessageBridge5 != null && (linkerEnlargeGuestApplyContent4 = iLinkerMessageBridge5.getLinkerEnlargeGuestApplyContent()) != null) {
                        uiImage2 = linkerEnlargeGuestApplyContent4.getUiImage();
                    }
                    ImageUtil.LJFF(imageView2, uiImage2, -1, -1, false, 0, ImageView.ScaleType.FIT_CENTER, null);
                } else {
                    ((SimpleDraweeView) _$_findCachedViewById(R.id.l7l)).setImageURI(VIDEO_ICON_URL);
                    ViewGroup.LayoutParams layoutParams3 = _$_findCachedViewById(R.id.l7l).getLayoutParams();
                    layoutParams3.width = UtilityKotlinExtentionsKt.LJIIJ(158);
                    layoutParams3.height = UtilityKotlinExtentionsKt.LJIIJ(134);
                }
            }
        } else {
            ((ImageView) _$_findCachedViewById(R.id.l7k)).setVisibility(0);
            ILinkerMessageBridge iLinkerMessageBridge6 = this.linkerMsg;
            if (iLinkerMessageBridge6 != null && (linkerEnlargeGuestInviteContent = iLinkerMessageBridge6.getLinkerEnlargeGuestInviteContent()) != null && linkerEnlargeGuestInviteContent.getUiImage() != null) {
                ImageView imageView3 = (ImageView) _$_findCachedViewById(R.id.l7k);
                ILinkerMessageBridge iLinkerMessageBridge7 = this.linkerMsg;
                if (iLinkerMessageBridge7 != null && (linkerEnlargeGuestInviteContent2 = iLinkerMessageBridge7.getLinkerEnlargeGuestInviteContent()) != null) {
                    uiImage2 = linkerEnlargeGuestInviteContent2.getUiImage();
                }
                ImageUtil.LJFF(imageView3, uiImage2, -1, -1, false, 0, ImageView.ScaleType.FIT_CENTER, null);
            } else {
                ILinkerMessageBridge iLinkerMessageBridge8 = this.linkerMsg;
                if (iLinkerMessageBridge8 != null && (linkerEnlargeGuestApplyContent = iLinkerMessageBridge8.getLinkerEnlargeGuestApplyContent()) != null && linkerEnlargeGuestApplyContent.getUiImage() != null) {
                    ImageView imageView4 = (ImageView) _$_findCachedViewById(R.id.l7k);
                    ILinkerMessageBridge iLinkerMessageBridge9 = this.linkerMsg;
                    if (iLinkerMessageBridge9 != null && (linkerEnlargeGuestApplyContent2 = iLinkerMessageBridge9.getLinkerEnlargeGuestApplyContent()) != null) {
                        uiImage2 = linkerEnlargeGuestApplyContent2.getUiImage();
                    }
                    ImageUtil.LJFF(imageView4, uiImage2, -1, -1, false, 0, ImageView.ScaleType.FIT_CENTER, null);
                } else {
                    ((SimpleDraweeView) _$_findCachedViewById(R.id.l7k)).setImageURI(AUDIO_ICON_URL);
                }
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.vui), C05F3.LIZ(500L, new ALambdaS890S0100000_6(this, 383)));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.qm), C05F3.LIZ(500L, new ALambdaS890S0100000_6(this, 384)));
        ((TextView) _$_findCachedViewById(R.id.vui)).setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f119cad, Integer.valueOf(this.mTimeDown)));
        this.compositeDisposable.add(C1631590sS2.LIZLLL(1L, TimeUnit.SECONDS).take(this.mTimeDown + 1).map(new AFunctionS440S0100000_6((Function1) new ALambdaS890S0100000_6(this, 385), 14)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 386), 182)));
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R.layout.__res_0x7f0d3ac5, viewGroup);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void logReplyCPositionInvite(boolean r7, boolean r8, com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter<com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge> r9, java.lang.String r10, com.bytedance.android.live.liveinteract.videotalk.dialog.CPositionBeInvitedDialog.ShowType r11) {
        /*
            r6 = this;
            com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils r0 = com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils.LIZ
            com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils.LJJIIZ()
            r3 = 1
            r2 = 0
            if (r9 == 0) goto L1f
            java.util.List r1 = r9.getOnlineUserList()
            if (r1 == 0) goto L1c
            boolean r0 = r1 instanceof java.util.Collection
            if (r0 == 0) goto L64
            r0 = r1
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L64
        L1c:
            X.C309430Bxq.LJIIIIZZ(r9)
        L1f:
            com.bytedance.android.live.liveinteract.videotalk.dialog.CPositionBeInvitedDialog$ShowType r0 = com.bytedance.android.live.liveinteract.videotalk.dialog.CPositionBeInvitedDialog.ShowType.Invite
            if (r11 != r0) goto L4a
            com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge r0 = r6.linkerMsg
            if (r0 == 0) goto L5d
            com.bytedance.android.livesdk.message.linker.LinkerEnlargeGuestInviteContent r0 = r0.getLinkerEnlargeGuestInviteContent()
            if (r0 == 0) goto L5d
            int r0 = r0.getTargetEnlargeGuestType()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L35:
            if (r0 == 0) goto L5d
            int r1 = r0.intValue()
        L3b:
            com.bytedance.android.livesdk.chatroom.model.interact.EnlargeGuestInfo$EnlargeGuestType r0 = com.bytedance.android.livesdk.chatroom.model.interact.EnlargeGuestInfo.EnlargeGuestType.EnlargeGuestType_Double
            int r0 = r0.ordinal()
            if (r1 == r0) goto L44
            r3 = 0
        L44:
            com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils r0 = com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils.LIZ
            com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils.LJJJZ(r7, r8, r10, r11, r3)
            return
        L4a:
            com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge r0 = r6.linkerMsg
            if (r0 == 0) goto L5d
            com.bytedance.android.livesdk.message.linker.ILinkerEnlargeGuestApplyContent r0 = r0.getLinkerEnlargeGuestApplyContent()
            if (r0 == 0) goto L5d
            int r0 = r0.getTargetEnlargeGuestType()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            goto L35
        L5d:
            com.bytedance.android.livesdk.chatroom.model.interact.EnlargeGuestInfo$EnlargeGuestType r0 = com.bytedance.android.livesdk.chatroom.model.interact.EnlargeGuestInfo.EnlargeGuestType.EnlargeGuestType_Unkown
            int r1 = r0.ordinal()
            goto L3b
        L64:
            java.util.Iterator r5 = r1.iterator()
        L68:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L1c
            java.lang.Object r1 = r5.next()
            com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge r1 = (com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge) r1
            boolean r0 = r1.isEnlarged()
            if (r0 == 0) goto L68
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r1.getUser()
            if (r0 == 0) goto Lac
            java.lang.String r4 = r0.getIdString()
        L84:
            long r0 = r6.roomId
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            X.0rPs r0 = X.C309360Bxj.LJIILJJIL(r0, r2)
            if (r0 == 0) goto Laa
            X.04Zt r0 = r0.getRoom()
            if (r0 == 0) goto Laa
            java.lang.Object r0 = r0.getValue()
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = (com.bytedance.android.livesdkapi.depend.model.live.IRoom) r0
            if (r0 == 0) goto Laa
            java.lang.String r0 = r0.getOwnerUserIdString()
        La2:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            if (r0 == 0) goto L68
            goto L1c
        Laa:
            r0 = r2
            goto La2
        Lac:
            r4 = r2
            goto L84
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.videotalk.dialog.CPositionBeInvitedDialog.logReplyCPositionInvite(boolean, boolean, com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter, java.lang.String, com.bytedance.android.live.liveinteract.videotalk.dialog.CPositionBeInvitedDialog$ShowType):void");
    }
}
