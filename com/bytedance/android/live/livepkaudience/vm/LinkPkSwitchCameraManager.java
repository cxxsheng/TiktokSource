package com.bytedance.android.live.livepkaudience.vm;

import X.AbstractC1602990rhu;
import X.C0C58;
import X.C0C7H;
import X.C0CMZ;
import X.C0CNT;
import X.C0COK;
import X.C0COR;
import X.C0COV;
import X.C0CPD;
import X.C1295704vQ;
import X.C12M5;
import X.C1448910nhO;
import X.C1448920nhP;
import X.C1451820nm5;
import X.C1621630sBy;
import X.C1627510sLS;
import X.C1637570sbg;
import X.C183P;
import X.C183Q;
import X.C2359291HGy;
import X.C274780Aj3;
import X.C315810CJk;
import X.C316620CMn;
import X.C945080aal;
import X.InterfaceC1448940nhR;
import X.InterfaceC1702506eq;
import Y.AConsumerS94S0100000_6;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.BaseMonitor;
import com.bytedance.android.live.core.setting.LiveInfraPluginProperties;
import com.bytedance.android.live.core.utils.ExceptionUtils;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.liveinteract.plantform.api.LinkCameraApi;
import com.bytedance.android.live.liveinteract.plantform.model.LinkPlayerInfo;
import com.bytedance.android.live.livepkaudience.base.LinkPkUserInfoCenter;
import com.bytedance.android.live.livepkaudience.dialog.PkAudienceInviteOpenCameraDialog;
import com.bytedance.android.live.livepkaudience.linksecurity.LinkSecurityManager;
import com.bytedance.android.live.livepkaudience.vm.LinkPkSwitchCameraManager;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.model.interact.UpdateLinkTypeReplyResponse;
import com.bytedance.android.livesdk.config.INTERACT_AUDIENCE_SWITCH_CAMERA;
import com.bytedance.android.livesdk.message.model.LinkerMessage;
import com.bytedance.android.livesdk.message.model.ReplyType;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerUpdateLinkTypeApplyContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerUpdateLinkTypeReplyContent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS10S1100100_6;
import kotlin.jvm.internal.ALambdaS4S1101100_6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public final class LinkPkSwitchCameraManager implements C0CNT, OnMessageListener {
    public final Context a;
    public final DataCenter b;
    public final LinkPkUserInfoCenter c;
    public final C0COK d;
    public final CompositeDisposable e;
    public IMessageManager f;
    public PkAudienceInviteOpenCameraDialog g;
    public Room h;
    public boolean i;
    public boolean j;
    public final C315810CJk k;

    @Override // X.C0CNT
    public final boolean LJ() {
        return this.j;
    }

    @Override // X.C0CNT
    public final boolean LIZ() {
        if (!INTERACT_AUDIENCE_SWITCH_CAMERA.INSTANCE.getValue().booleanValue() || !LiveInfraPluginProperties.LINK_MIC_SUPPORT_CAMERA.LIZ().booleanValue() || this.j) {
            return false;
        }
        return true;
    }

    public final void LJIIIZ() {
        this.h = (Room) this.b.get("data_room", (String) new Room());
        Object obj = this.b.get("data_is_anchor", (String) Boolean.FALSE);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        this.i = ((Boolean) obj).booleanValue();
        IMessageManager iMessageManager = (IMessageManager) this.b.get("data_message_manager");
        this.f = iMessageManager;
        if (iMessageManager != null) {
            iMessageManager.addMessageListener(MessageType.LINKER.getIntType(), this);
        }
        IMessageManager iMessageManager2 = this.f;
        if (iMessageManager2 != null) {
            iMessageManager2.addMessageListener(MessageType.LINK_MIC.getIntType(), this);
        }
        Pair pairLIZ = C183P.LIZ(LinkPkSwitchCameraManager$start$pair$1.INSTANCE);
        LinkPkSwitchCameraContext linkPkSwitchCameraContext = (LinkPkSwitchCameraContext) pairLIZ.getFirst();
        ((InterfaceC1702506eq) linkPkSwitchCameraContext.b.LIZ(linkPkSwitchCameraContext, LinkPkSwitchCameraContext.c[0])).LIZLLL(this);
        C183Q.LIZ("ILinkPkSwitchCameraManager", (C1627510sLS) pairLIZ.getFirst());
        this.e.add((Disposable) pairLIZ.getSecond());
    }

    public static void LJI(HashMap map) {
        map.put("pk_id", String.valueOf(((ILinkServiceExternal) ServiceManager.LJIIJ(ILinkServiceExternal.class)).getMultiDataHolder().LJJJJLL()));
        map.put("is_in_pk", ProfileManager.VERSION);
    }

    @Override // X.C0CNT
    public final boolean LIZLLL(String str) {
        CopyOnWriteArrayList<LinkPlayerInfo> copyOnWriteArrayList;
        if (Intrinsics.areEqual(str, C0C58.LJIIL().LJFF)) {
            return this.d.LLLLIILLL();
        }
        LinkPkUserInfoCenter linkPkUserInfoCenter = this.c;
        if (linkPkUserInfoCenter == null || (copyOnWriteArrayList = linkPkUserInfoCenter.d) == null) {
            return false;
        }
        Iterator<LinkPlayerInfo> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            LinkPlayerInfo next = it.next();
            if (Intrinsics.areEqual(next.getInteractId(), str)) {
                if (next.getLinkType() != 1) {
                    return false;
                }
                return true;
            }
        }
        return false;
    }

    public final void LJII(String str) {
        HashMap map = new HashMap();
        map.put("selection", str);
        LJI(map);
        C2359291HGy.LIZLLL().sendLog("livesdk_anchor_audience_connection_open_popup_click", map, C274780Aj3.class, Room.class);
    }

    @Override // X.C0CNT
    public final int LIZJ(String interactId) {
        CopyOnWriteArrayList<LinkPlayerInfo> copyOnWriteArrayList;
        Intrinsics.checkNotNullParameter(interactId, "interactId");
        if (Intrinsics.areEqual(interactId, C0C58.LJIIL().LJFF)) {
            return C0C7H.LJIIJ().LJI;
        }
        LinkPkUserInfoCenter linkPkUserInfoCenter = this.c;
        if (linkPkUserInfoCenter != null && (copyOnWriteArrayList = linkPkUserInfoCenter.d) != null) {
            Iterator<LinkPlayerInfo> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                LinkPlayerInfo next = it.next();
                if (Intrinsics.areEqual(next.getInteractId(), interactId)) {
                    return next.getLinkType();
                }
            }
            return 2;
        }
        return 2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerUpdateLinkTypeApplyContent] */
    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) throws JSONException {
        Boolean boolValueOf;
        FragmentManager supportFragmentManager;
        PkAudienceInviteOpenCameraDialog pkAudienceInviteOpenCameraDialog;
        String str;
        if (iMessage != null && (iMessage instanceof LinkerMessage)) {
            LinkerMessage linkerMessage = (LinkerMessage) iMessage;
            int i = linkerMessage.mScene;
            if (i != 4 && i != 8) {
                return;
            }
            int i2 = linkerMessage.mType;
            if (i2 != 18) {
                if (i2 == 19) {
                    C316620CMn.LJJIIJZLJL((AbstractC1602990rhu) iMessage, linkerMessage.mLinkerId, i2, System.currentTimeMillis(), new JSONObject());
                    LinkerUpdateLinkTypeReplyContent linkerUpdateLinkTypeReplyContent = linkerMessage.mUpdateLinkTypeReplyContent;
                    if (linkerUpdateLinkTypeReplyContent != null && (str = linkerUpdateLinkTypeReplyContent.prompts) != null) {
                        ToastUtil.centerToast(str);
                        return;
                    }
                    return;
                }
                return;
            }
            C316620CMn.LJJIIJZLJL((AbstractC1602990rhu) iMessage, linkerMessage.mLinkerId, i2, System.currentTimeMillis(), new JSONObject());
            StringBuilder sb = StringBuilderCache.get();
            sb.append("LinkPkSwitchCameraManager onMessage LinkerMessage_18: isShowing = ");
            PkAudienceInviteOpenCameraDialog pkAudienceInviteOpenCameraDialog2 = this.g;
            Integer numValueOf = null;
            if (pkAudienceInviteOpenCameraDialog2 != null) {
                boolValueOf = Boolean.valueOf(pkAudienceInviteOpenCameraDialog2.isShowing());
            } else {
                boolValueOf = null;
            }
            sb.append(boolValueOf);
            sb.append(", linkType = ");
            LinkerUpdateLinkTypeApplyContent linkerUpdateLinkTypeApplyContent = linkerMessage.mUpdateLinkTypeApplyContent;
            if (linkerUpdateLinkTypeApplyContent != null) {
                numValueOf = Integer.valueOf(linkerUpdateLinkTypeApplyContent.linkType);
            }
            sb.append(numValueOf);
            sb.append(", isCameraOn = ");
            sb.append(this.d.LLLLIILLL());
            sb.append(", ");
            String strRelease = StringBuilderCache.release(sb);
            ALogger.i("LinkPkInteract", strRelease);
            C316620CMn.LJJIJIIJIL("LinkPkSwitchCameraManager_onMessage", strRelease);
            PkAudienceInviteOpenCameraDialog pkAudienceInviteOpenCameraDialog3 = this.g;
            if ((pkAudienceInviteOpenCameraDialog3 != null && pkAudienceInviteOpenCameraDialog3.isShowing()) || this.h == null) {
                return;
            }
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            ?? r0 = linkerMessage.mUpdateLinkTypeApplyContent;
            objectRef.element = r0;
            String toUserIdString = r0.getToUserIdString();
            Intrinsics.checkNotNullExpressionValue(toUserIdString, "<get-toUserIdString>(...)");
            LinkSecurityManager.LIZIZ(toUserIdString, ((LinkerUpdateLinkTypeApplyContent) objectRef.element).ackMessage, LinkSecurityManager.AckFromSource.PK_WITH_AUDIENCE_CAMERA_MESSAGE);
            LinkerUpdateLinkTypeApplyContent linkerUpdateLinkTypeApplyContent2 = (LinkerUpdateLinkTypeApplyContent) objectRef.element;
            if (linkerUpdateLinkTypeApplyContent2 != null && linkerUpdateLinkTypeApplyContent2.linkType == 1) {
                this.j = false;
                if (this.d.LLLLIILLL() || !INTERACT_AUDIENCE_SWITCH_CAMERA.INSTANCE.getValue().booleanValue()) {
                    return;
                }
                C0COV c0cov = PkAudienceInviteOpenCameraDialog.Companion;
                Room room = this.h;
                c0cov.getClass();
                PkAudienceInviteOpenCameraDialog pkAudienceInviteOpenCameraDialog4 = new PkAudienceInviteOpenCameraDialog();
                pkAudienceInviteOpenCameraDialog4.setMRoom(room);
                this.g = pkAudienceInviteOpenCameraDialog4;
                pkAudienceInviteOpenCameraDialog4.setMOnSelectListener(new C0CPD() { // from class: X.0CMg
                    @Override // X.C0CPD
                    public final void LIZ() {
                        LinkPkSwitchCameraManager linkPkSwitchCameraManager = this.LIZ;
                        String fromUserIdString = objectRef.element.getFromUserIdString();
                        Intrinsics.checkNotNullExpressionValue(fromUserIdString, "<get-fromUserIdString>(...)");
                        linkPkSwitchCameraManager.LJIIIIZZ(ReplyType.Agree.ordinal(), fromUserIdString);
                        this.LIZ.LJII("accept");
                    }

                    @Override // X.C0CPD
                    public final void LIZIZ() {
                        LinkPkSwitchCameraManager linkPkSwitchCameraManager = this.LIZ;
                        String fromUserIdString = objectRef.element.getFromUserIdString();
                        Intrinsics.checkNotNullExpressionValue(fromUserIdString, "<get-fromUserIdString>(...)");
                        linkPkSwitchCameraManager.LJIIIIZZ(ReplyType.Reject.ordinal(), fromUserIdString);
                        this.LIZ.LJII("reject");
                    }
                });
                FragmentActivity fragmentActivityLIZIZ = C1295704vQ.LIZIZ(this.a);
                if (fragmentActivityLIZIZ != null && (supportFragmentManager = fragmentActivityLIZIZ.getSupportFragmentManager()) != null && (pkAudienceInviteOpenCameraDialog = this.g) != null) {
                    pkAudienceInviteOpenCameraDialog.show(supportFragmentManager, "PkAudienceInviteOpenCameraDialog");
                }
                HashMap map = new HashMap();
                LJI(map);
                C2359291HGy.LIZLLL().sendLog("livesdk_anchor_audience_connection_open_popup_show", map, Room.class, C274780Aj3.class);
                return;
            }
            if (!Intrinsics.areEqual(linkerUpdateLinkTypeApplyContent2.getToUserIdString(), ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr())) {
                return;
            }
            LJFF(false, false, false, true, false, false, null);
            C0CMZ c0cmz = C0CMZ.LIZJ;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            InterfaceC1448940nhR.LIZ.getClass();
            C1448910nhO callback = C1448920nhP.LIZIZ;
            C1451820nm5 config = C1451820nm5.LIZLLL;
            c0cmz.getClass();
            Intrinsics.checkNotNullParameter(callback, "callback");
            Intrinsics.checkNotNullParameter(config, "config");
            c0cmz.LJ("close_camera_by_other", linkedHashMap, callback, config);
            this.j = true;
        }
    }

    @Override // X.C0CNT
    public final void LIZIZ(String targetUid, boolean z) {
        int i;
        long id;
        Intrinsics.checkNotNullParameter(targetUid, "targetUid");
        if (!this.k.LIZ()) {
            ToastUtil.centerToast(R.string.__res_0x7f119b0e);
            return;
        }
        Ref.IntRef intRef = new Ref.IntRef();
        if (z) {
            i = 1;
        } else {
            i = 2;
        }
        intRef.element = i;
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkCameraApi linkCameraApi = (LinkCameraApi) LiveClient.get().getService(LinkCameraApi.class);
        Room room = this.h;
        if (room != null) {
            id = room.getId();
        } else {
            id = 0;
        }
        this.e.add(linkCameraApi.updateLinkTypeApply(id, targetUid, targetUid, intRef.element, false).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS10S1100100_6(targetUid, intRef, jCurrentTimeMillis, 35), 241), new AConsumerS94S0100000_6((Function1) new ALambdaS10S1100100_6(targetUid, intRef, jCurrentTimeMillis, 36), 241)));
    }

    public final void LJIIIIZZ(final int i, final String targetUid) {
        long id;
        Intrinsics.checkNotNullParameter(targetUid, "targetUid");
        final long jCurrentTimeMillis = System.currentTimeMillis();
        LinkCameraApi linkCameraApi = (LinkCameraApi) LiveClient.get().getService(LinkCameraApi.class);
        Room room = this.h;
        if (room != null) {
            id = room.getId();
        } else {
            id = 0;
        }
        targetUid.toString();
        Single<C12M5<UpdateLinkTypeReplyResponse>> singleUpdateLinkTypeReply = linkCameraApi.updateLinkTypeReply(id, targetUid, targetUid, i);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.e.add(singleUpdateLinkTypeReply.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS4S1101100_6(targetUid, i, jCurrentTimeMillis, this, 5), 241), new AConsumerS94S0100000_6((Function1) new Function1<Throwable, Unit>() { // from class: com.bytedance.android.live.livepkaudience.vm.LinkPkSwitchCameraManager$replyCamera$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) throws JSONException {
                String strRelease;
                Throwable th2 = th;
                String toUserId = targetUid;
                int i2 = i;
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                Intrinsics.checkNotNullParameter(toUserId, "toUserId");
                JSONObject jSONObject = new JSONObject();
                BaseMonitor.LJIILJJIL(jSONObject, "to_user_id", toUserId);
                if (i2 == ReplyType.Agree.ordinal()) {
                    strRelease = "agree";
                } else if (i2 == ReplyType.Reject.ordinal()) {
                    strRelease = "reject";
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("unknown: ");
                    sb.append(i2);
                    strRelease = StringBuilderCache.release(sb);
                }
                BaseMonitor.LJIILJJIL(jSONObject, "reply_type", strRelease);
                if (th2 != null) {
                    if (th2 instanceof ApiServerException) {
                        ApiServerException apiServerException = (ApiServerException) th2;
                        int errorCode = apiServerException.getErrorCode();
                        String errorMsg = apiServerException.getErrorMsg();
                        if (errorMsg == null) {
                            errorMsg = "";
                        }
                        C316620CMn.LJJIIZI(jCurrentTimeMillis2, "audience_update_link_type_reply", errorMsg, jSONObject, errorCode);
                    } else {
                        C316620CMn.LJJIIZI(jCurrentTimeMillis2, "audience_update_link_type_reply", th2.toString(), jSONObject, 1);
                    }
                }
                ExceptionUtils.handleException(C1621630sBy.LJI(), th2);
                return Unit.INSTANCE;
            }
        }, 241)));
    }

    public LinkPkSwitchCameraManager(Context mContext, DataCenter mDataCenter, LinkPkUserInfoCenter linkPkUserInfoCenter, C0COK mSwitchCamera) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(mDataCenter, "mDataCenter");
        Intrinsics.checkNotNullParameter(mSwitchCamera, "mSwitchCamera");
        this.a = mContext;
        this.b = mDataCenter;
        this.c = linkPkUserInfoCenter;
        this.d = mSwitchCamera;
        this.e = new CompositeDisposable();
        this.k = new C315810CJk();
    }

    @Override // X.C0CNT
    public final void LJFF(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, C0COR c0cor) throws JSONException {
        if (this.i) {
            if (c0cor != null) {
                c0cor.onSuccess();
                return;
            }
            return;
        }
        if (!this.k.LIZ() && !z3 && !z4) {
            ToastUtil.centerToast(R.string.__res_0x7f119b0e);
            if (c0cor != null) {
                c0cor.onError("");
                return;
            }
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LinkPkSwitchCameraManager switchSelfCamera openCamera: ");
        sb.append(z);
        sb.append(", switchCamera: ");
        sb.append(z2);
        sb.append(", skipServer: ");
        sb.append(z3);
        sb.append(", skipFrequncy: ");
        sb.append(z4);
        sb.append(", skipShowBeauty: ");
        sb.append(z5);
        sb.append(", agreeOpen: ");
        sb.append(z6);
        sb.append(' ');
        String strRelease = StringBuilderCache.release(sb);
        ALogger.i("LinkPkInteract", strRelease);
        C316620CMn.LJJIJIIJIL("LinkPkSwitchCameraManager_switchSelfCamera", strRelease);
        this.d.x8(z, z2, z3, z4, z5, z6, c0cor);
    }
}
