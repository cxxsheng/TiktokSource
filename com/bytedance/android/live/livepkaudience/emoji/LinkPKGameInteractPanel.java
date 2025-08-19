package com.bytedance.android.live.livepkaudience.emoji;

import X.C05F4;
import X.C07KC;
import X.C0AZ9;
import X.C0C58;
import X.C0CNE;
import X.C0CNG;
import X.C0CNJ;
import X.C0CNK;
import X.C0CNM;
import X.C0CNT;
import X.C0CNU;
import X.C0CNV;
import X.C0CNW;
import X.C0CNX;
import X.C0CNY;
import X.C1621630sBy;
import X.C2359291HGy;
import X.C267220ASn;
import X.C297250BeC;
import X.C310310BzG;
import X.C312600C7b;
import X.C316590CMk;
import X.C316600CMl;
import X.C316690CMu;
import X.InterfaceC316610CMm;
import X.InterfaceC316670CMs;
import Y.ACListenerS535S0100000_6;
import Y.AConsumerS94S0100000_6;
import android.content.Context;
import android.content.DialogInterface;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.liveinteract.multianchor.model.AnchorLinkUser;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.liveinteract.plantform.model.LinkPlayerInfo;
import com.bytedance.android.live.livepkaudience.base.LinkPkUserInfoCenter;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.model.interact.SilenceResponse;
import com.bytedance.android.livesdk.chatroom.model.interact.UnSilenceResponse;
import com.bytedance.android.livesdk.config.INTERACT_AUDIENCE_SWITCH_CAMERA;
import com.bytedance.android.livesdk.config.OtherwiseKt;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS132S1100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class LinkPKGameInteractPanel extends BaseInteractEmojiPanel {
    public static final C0CNJ Companion = new C0CNJ();
    public final CompositeDisposable compositeDisposable;
    public boolean mIsSilencing;
    public boolean mIsUnSilencing;
    public LinkPkUserInfoCenter mUserInfoCenter;

    private final boolean isSupportCamera(boolean z, boolean z2) {
        return false;
    }

    @JvmStatic
    public static final LinkPKGameInteractPanel newInstance(Context context, DataCenter dataCenter, LinkPlayerInfo linkPlayerInfo, String str) {
        Companion.getClass();
        return C0CNJ.LIZ(context, dataCenter, linkPlayerInfo, str);
    }

    @Override // com.bytedance.android.live.livepkaudience.emoji.BaseInteractEmojiPanel
    public int getEmojiCategories() {
        return 1;
    }

    @Override // com.bytedance.android.live.livepkaudience.emoji.BaseInteractEmojiPanel
    public String obtainTitleFore() {
        return "我方控制者:";
    }

    @Override // com.bytedance.android.live.livepkaudience.emoji.BaseInteractEmojiPanel, X.InterfaceC316800CNf
    public void changeController() {
        C0CNM.w2.getClass();
        C0CNM c0cnmLIZ = C316690CMu.LIZ();
        if (c0cnmLIZ != null) {
            c0cnmLIZ.handleInteractClick();
        }
    }

    @Override // com.bytedance.android.live.livepkaudience.emoji.BaseInteractEmojiPanel, com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.compositeDisposable.clear();
    }

    private final void unSilenceForGuest() {
        long roomId;
        C297250BeC.LJI(getRequestPage(), C267220ASn.LJ());
        Room room = getRoom();
        if (room != null) {
            roomId = room.getRoomId();
        } else {
            roomId = 0;
        }
        unSilenceReq(roomId, C267220ASn.LJ());
    }

    @Override // com.bytedance.android.live.livepkaudience.emoji.BaseInteractEmojiPanel
    public String obtainTitle() {
        String nickName;
        IBaseUser user = getUserInfo().getUser();
        if (user == null || (nickName = user.getNickName()) == null) {
            return "";
        }
        return nickName;
    }

    private final boolean isSelf() {
        String idString;
        User targetUser = getTargetUser();
        if (targetUser != null) {
            idString = targetUser.getIdString();
        } else {
            idString = null;
        }
        if (Intrinsics.areEqual(idString, ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUser().getIdString())) {
            return true;
        }
        return false;
    }

    private final void silenceForGuest() {
        Integer numValueOf;
        long roomId;
        String requestPage = getRequestPage();
        LinkPkUserInfoCenter linkPkUserInfoCenter = this.mUserInfoCenter;
        if (linkPkUserInfoCenter != null) {
            numValueOf = Integer.valueOf(C0AZ9.LIZ(linkPkUserInfoCenter));
        } else {
            numValueOf = null;
        }
        C297250BeC.LJII(numValueOf, requestPage, C267220ASn.LJ());
        Room room = getRoom();
        if (room != null) {
            roomId = room.getRoomId();
        } else {
            roomId = 0;
        }
        silenceReq(roomId, C267220ASn.LJ());
    }

    @Override // com.bytedance.android.live.livepkaudience.emoji.BaseInteractEmojiPanel
    public List<C05F4> getPanelItems() {
        C05F4 c0cnw;
        C05F4 c0cnv;
        C05F4 c0cnw2;
        ArrayList arrayList = new ArrayList();
        if (isAnchor()) {
            arrayList.add(new C05F4(this) { // from class: X.0CNl
                @Override // X.C05F4
                public final int LIZJ() {
                    return R.drawable.__res_0x7f086ce9;
                }

                @Override // X.C05F4
                public final String LIZLLL() {
                    return "切换控制者";
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(this);
                    Intrinsics.checkNotNullParameter(this, "action");
                }

                @Override // X.C05F4
                public final void LJ(View v) {
                    Intrinsics.checkNotNullParameter(v, "v");
                    this.LIZ.changeController();
                }
            });
            arrayList.add(new C0CNK(this, "资料卡"));
            User targetUser = getTargetUser();
            if (targetUser != null && targetUser.isFollowing()) {
                c0cnv = new C0CNX(this);
            } else {
                c0cnv = new C0CNV(this);
            }
            arrayList.add(c0cnv);
            if (isSilence()) {
                c0cnw2 = new C0CNY(this);
            } else {
                c0cnw2 = new C0CNW(this);
            }
            arrayList.add(c0cnw2);
            arrayList.add(new C0CNU(this));
            return arrayList;
        }
        if (isSilence()) {
            c0cnw = new C0CNY(this);
        } else {
            c0cnw = new C0CNW(this);
        }
        arrayList.add(c0cnw);
        arrayList.add(new C0CNU(this));
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0067  */
    @Override // com.bytedance.android.live.livepkaudience.emoji.BaseInteractEmojiPanel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean isTargetUserOnline() {
        /*
            r6 = this;
            boolean r0 = r6.isAnchor()
            r5 = 0
            if (r0 == 0) goto L53
            X.0CMk r0 = X.InterfaceC316670CMs.r2
            r0.getClass()
            X.0CMs r0 = X.C316590CMk.LIZ()
            if (r0 == 0) goto L67
            com.bytedance.android.live.livepkaudience.base.LinkPkUserInfoCenter r0 = r0.getLinkUserCenter()
            if (r0 == 0) goto L67
            java.util.concurrent.CopyOnWriteArrayList<com.bytedance.android.live.liveinteract.plantform.model.LinkPlayerInfo> r1 = r0.d
        L1a:
            r4 = 1
            r3 = 0
            if (r1 == 0) goto L6a
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto L6a
            java.util.Iterator r2 = r1.iterator()
        L28:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L69
            java.lang.Object r0 = r2.next()
            com.bytedance.android.live.liveinteract.plantform.model.LinkPlayerInfo r0 = (com.bytedance.android.live.liveinteract.plantform.model.LinkPlayerInfo) r0
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r0.getUser()
            if (r0 == 0) goto L51
            java.lang.String r1 = r0.getIdString()
        L3e:
            com.bytedance.android.live.base.model.user.User r0 = r6.getTargetUser()
            if (r0 == 0) goto L4f
            java.lang.String r0 = r0.getIdString()
        L48:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L28
            return r4
        L4f:
            r0 = r5
            goto L48
        L51:
            r1 = r5
            goto L3e
        L53:
            X.0CMl r0 = X.InterfaceC316610CMm.t2
            r0.getClass()
            X.0CMm r0 = X.C316600CMl.LIZ()
            if (r0 == 0) goto L67
            com.bytedance.android.live.livepkaudience.base.LinkPkUserInfoCenter r0 = r0.getLinkUserCenter()
            if (r0 == 0) goto L67
            java.util.concurrent.CopyOnWriteArrayList<com.bytedance.android.live.liveinteract.plantform.model.LinkPlayerInfo> r1 = r0.d
            goto L1a
        L67:
            r1 = r5
            goto L1a
        L69:
            return r3
        L6a:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.livepkaudience.emoji.LinkPKGameInteractPanel.isTargetUserOnline():boolean");
    }

    @Override // com.bytedance.android.live.livepkaudience.emoji.BaseInteractEmojiPanel, X.InterfaceC316800CNf
    public void silence() {
        String idString;
        String idString2;
        if (!isAnchor() && isSelf()) {
            silenceForGuest();
            return;
        }
        if (!isTargetUserOnline()) {
            ToastUtil.centerToast(R.string.__res_0x7f11b0c2);
            dismiss();
            return;
        }
        if (isAnchor()) {
            IBaseUser user = getUserInfo().getUser();
            if (user != null && (idString2 = user.getIdString()) != null) {
                InterfaceC316670CMs.r2.getClass();
                InterfaceC316670CMs interfaceC316670CMsLIZ = C316590CMk.LIZ();
                if (interfaceC316670CMsLIZ != null) {
                    interfaceC316670CMsLIZ.t1(idString2, false);
                }
            }
            IBaseUser user2 = getUserInfo().getUser();
            if (user2 == null || (idString = user2.getIdString()) == null) {
                idString = "0";
            }
            C312600C7b.LJFF(idString, true);
        }
        dismiss();
    }

    @Override // com.bytedance.android.live.livepkaudience.emoji.BaseInteractEmojiPanel, X.InterfaceC316800CNf
    public void unSilence() {
        String idString;
        String idString2;
        if (!isAnchor() && isSelf()) {
            unSilenceForGuest();
            return;
        }
        if (!isTargetUserOnline()) {
            ToastUtil.centerToast(R.string.__res_0x7f11b0c2);
            dismiss();
            return;
        }
        if (isAnchor()) {
            IBaseUser user = getUserInfo().getUser();
            if (user != null && (idString2 = user.getIdString()) != null) {
                InterfaceC316670CMs.r2.getClass();
                InterfaceC316670CMs interfaceC316670CMsLIZ = C316590CMk.LIZ();
                if (interfaceC316670CMsLIZ != null) {
                    interfaceC316670CMsLIZ.s1(idString2, false);
                }
            }
            IBaseUser user2 = getUserInfo().getUser();
            if (user2 == null || (idString = user2.getIdString()) == null) {
                idString = "0";
            }
            C312600C7b.LJFF(idString, false);
        }
        dismiss();
    }

    @Override // com.bytedance.android.live.livepkaudience.emoji.BaseInteractEmojiPanel, X.InterfaceC316800CNf
    public void disconnect() {
        String nickName;
        if (!isAnchor() && isSelf()) {
            String requestPage = getRequestPage();
            if (!Intrinsics.areEqual(requestPage, "bottom")) {
                Intrinsics.areEqual(requestPage, "seat");
            }
            InterfaceC316610CMm.t2.getClass();
            InterfaceC316610CMm interfaceC316610CMmLIZ = C316600CMl.LIZ();
            if (interfaceC316610CMmLIZ != null) {
                interfaceC316610CMmLIZ.disconnect("leave_normally");
            }
            String str = C0C58.LJIIL().LJJIJ;
            if (str == null) {
                str = "";
            }
            C310310BzG.LIZJ(str);
            return;
        }
        if (!isTargetUserOnline()) {
            ToastUtil.centerToast(R.string.__res_0x7f11b0c2);
            dismiss();
            return;
        }
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a1f1);
        String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11921e);
        Object[] objArr = new Object[1];
        IBaseUser user = getUserInfo().getUser();
        if (user != null) {
            nickName = user.getNickName();
        } else {
            nickName = null;
        }
        objArr[0] = LinkPlayerInfo.getUserNameWithCut(nickName);
        String strLJJIIJ = C1621630sBy.LJJIIJ(R.string.__res_0x7f11a412, objArr);
        if (isAnchor()) {
            ACListenerS535S0100000_6 aCListenerS535S0100000_6 = new ACListenerS535S0100000_6(this, 57);
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C07KC c07kc = new C07KC(context);
            c07kc.LIZIZ = strLJJIIJ;
            Intrinsics.checkNotNull(strLJJIII2);
            c07kc.LIZIZ(strLJJIII2, new DialogInterface.OnClickListener() { // from class: X.0COB
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    dialogInterface.dismiss();
                }
            });
            Intrinsics.checkNotNull(strLJJIII);
            c07kc.LIZ(strLJJIII, aCListenerS535S0100000_6);
            c07kc.LIZJ();
        }
    }

    public final boolean tryShowServerToast(Throwable th) {
        if (th instanceof ApiServerException) {
            ApiServerException apiServerException = (ApiServerException) th;
            if (!TextUtils.isEmpty(apiServerException.getPrompt())) {
                ToastUtil.centerToast(apiServerException.getPrompt());
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002b  */
    @Override // com.bytedance.android.live.livepkaudience.emoji.BaseInteractEmojiPanel, com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onCreate(android.os.Bundle r2) {
        /*
            r1 = this;
            super.onCreate(r2)
            boolean r0 = r1.isAnchor()
            if (r0 == 0) goto L1b
            X.0CMk r0 = X.InterfaceC316670CMs.r2
            r0.getClass()
            X.0CMs r0 = X.C316590CMk.LIZ()
            if (r0 == 0) goto L2b
            com.bytedance.android.live.livepkaudience.base.LinkPkUserInfoCenter r0 = r0.getLinkUserCenter()
        L18:
            r1.mUserInfoCenter = r0
            return
        L1b:
            X.0CMl r0 = X.InterfaceC316610CMm.t2
            r0.getClass()
            X.0CMm r0 = X.C316600CMl.LIZ()
            if (r0 == 0) goto L2b
            com.bytedance.android.live.livepkaudience.base.LinkPkUserInfoCenter r0 = r0.getLinkUserCenter()
            goto L18
        L2b:
            r0 = 0
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.livepkaudience.emoji.LinkPKGameInteractPanel.onCreate(android.os.Bundle):void");
    }

    private final void addGuestCameraOperation(List<C05F4> list) {
        if (isSupportCamera(isAnchor(), C0C58.LJIIL().LJJIIZ) && INTERACT_AUDIENCE_SWITCH_CAMERA.INSTANCE.getValue().booleanValue()) {
            C0CNT.LJJJJLL.getClass();
            C0CNT c0cntLIZ = C0CNG.LIZ();
            String str = "";
            boolean zLIZLLL = false;
            if (c0cntLIZ != null) {
                String interactId = getUserInfo().getInteractId();
                if (interactId == null) {
                    interactId = "";
                }
                if (c0cntLIZ.LIZJ(interactId) == 3) {
                    return;
                }
            }
            C0CNT c0cntLIZ2 = C0CNG.LIZ();
            if (c0cntLIZ2 != null) {
                String interactId2 = getUserInfo().getInteractId();
                if (interactId2 != null) {
                    str = interactId2;
                }
                zLIZLLL = c0cntLIZ2.LIZLLL(str);
            }
            list.add(new C0CNE(this, zLIZLLL));
        }
    }

    public final void realSilence(SilenceResponse silenceResponse) {
        List<? extends AnchorLinkUser> listEmptyList;
        List<? extends AnchorLinkUser> listEmptyList2;
        ToastUtil.centerToast(R.string.__res_0x7f11a20f);
        if (isAnchor()) {
            InterfaceC316670CMs.r2.getClass();
            InterfaceC316670CMs interfaceC316670CMsLIZ = C316590CMk.LIZ();
            if (interfaceC316670CMsLIZ != null) {
                List<IAnchorLinkUserBridge> list = silenceResponse.linkedUsers;
                if (list == null || (listEmptyList2 = ModelXCastToKt.castToRealModelMutableList(list)) == null) {
                    listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
                }
                interfaceC316670CMsLIZ.switchAudioByClient(true, listEmptyList2, silenceResponse.version, silenceResponse.linkerContentMap);
            }
        } else {
            InterfaceC316610CMm.t2.getClass();
            InterfaceC316610CMm interfaceC316610CMmLIZ = C316600CMl.LIZ();
            if (interfaceC316610CMmLIZ != null) {
                List<IAnchorLinkUserBridge> list2 = silenceResponse.linkedUsers;
                if (list2 == null || (listEmptyList = ModelXCastToKt.castToRealModelMutableList(list2)) == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                interfaceC316610CMmLIZ.switchAudioByClient(true, listEmptyList, silenceResponse.version, silenceResponse.linkerContentMap);
            }
        }
        dismiss();
    }

    public final void realUnSilence(UnSilenceResponse unSilenceResponse) {
        ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f11b25e));
        if (isAnchor()) {
            InterfaceC316670CMs.r2.getClass();
            InterfaceC316670CMs interfaceC316670CMsLIZ = C316590CMk.LIZ();
            if (interfaceC316670CMsLIZ != null) {
                List<AnchorLinkUser> listEmptyList = unSilenceResponse.linkedUsers;
                if (listEmptyList == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                interfaceC316670CMsLIZ.switchAudioByClient(false, listEmptyList, unSilenceResponse.version, unSilenceResponse.linkerContentMap);
            }
        } else {
            InterfaceC316610CMm.t2.getClass();
            InterfaceC316610CMm interfaceC316610CMmLIZ = C316600CMl.LIZ();
            if (interfaceC316610CMmLIZ != null) {
                List<AnchorLinkUser> listEmptyList2 = unSilenceResponse.linkedUsers;
                if (listEmptyList2 == null) {
                    listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
                }
                interfaceC316610CMmLIZ.switchAudioByClient(false, listEmptyList2, unSilenceResponse.version, unSilenceResponse.linkerContentMap);
            }
        }
        dismiss();
    }

    private final void silenceReq(long j, String str) {
        String str2 = (String) OtherwiseKt.otherwise(str, "0");
        if (this.mIsSilencing) {
            return;
        }
        this.mIsSilencing = true;
        this.compositeDisposable.add(((LinkApi) LiveClient.get().getService(LinkApi.class)).silence(j, str2, str2).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS132S1100000_6(str2, this, 11), 233), new AConsumerS94S0100000_6((Function1) new ALambdaS132S1100000_6(this, str2, 12), 233)));
    }

    private final void unSilenceReq(long j, String str) {
        if (this.mIsUnSilencing) {
            return;
        }
        this.mIsUnSilencing = true;
        LinkApi linkApi = (LinkApi) LiveClient.get().getService(LinkApi.class);
        str.toString();
        this.compositeDisposable.add(linkApi.unSilence(j, str, str).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS132S1100000_6(this, str, 13), 233), new AConsumerS94S0100000_6((Function1) new ALambdaS132S1100000_6(this, str, 14), 233)));
    }

    @Override // com.bytedance.android.live.livepkaudience.emoji.BaseInteractEmojiPanel, X.InterfaceC316800CNf
    public void switchCamera(boolean z, boolean z2) {
        String idString;
        String idString2;
        String str;
        if (!isTargetUserOnline()) {
            ToastUtil.centerToast(R.string.__res_0x7f11b0c2);
            dismiss();
            return;
        }
        C0CNT.LJJJJLL.getClass();
        C0CNT c0cntLIZ = C0CNG.LIZ();
        if (c0cntLIZ != null) {
            IBaseUser user = getUserInfo().getUser();
            String str2 = "0";
            if (user == null || (idString = user.getIdString()) == null) {
                idString = "0";
            }
            String interactId = getUserInfo().getInteractId();
            String strLJ = "";
            if (interactId == null) {
                interactId = "";
            }
            c0cntLIZ.LIZIZ(idString, !c0cntLIZ.LIZLLL(interactId));
            HashMap map = new HashMap();
            map.put("live_type", "video_live");
            IBaseUser user2 = getUserInfo().getUser();
            if (user2 == null || (idString2 = user2.getIdString()) == null) {
                idString2 = "";
            }
            map.put("to_user_id", idString2);
            String interactId2 = getUserInfo().getInteractId();
            if (interactId2 == null) {
                interactId2 = "";
            }
            if (c0cntLIZ.LIZLLL(interactId2)) {
                str = "on";
            } else {
                str = "off";
            }
            map.put("button_type", str);
            map.put("pk_id", String.valueOf(((ILinkServiceExternal) ServiceManager.LJIIJ(ILinkServiceExternal.class)).getMultiDataHolder().LJJJJLL()));
            map.put("is_in_pk", ProfileManager.VERSION);
            if (C267220ASn.LIZLLL()) {
                str2 = ProfileManager.VERSION;
            }
            map.put("is_admin", str2);
            if (C267220ASn.LIZLLL()) {
                strLJ = C267220ASn.LJ();
            }
            map.put("admin_id", strLJ);
            C2359291HGy.LIZLLL().sendLog("livesdk_anchor_audience_connection_user_camera_open_click", map, Room.class);
            dismiss();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LinkPKGameInteractPanel(Context context, DataCenter dataCenter, LinkPlayerInfo userInfo) {
        super(context, dataCenter, userInfo, false);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(userInfo, "userInfo");
        this.compositeDisposable = new CompositeDisposable();
    }
}
