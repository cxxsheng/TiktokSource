package X;

import android.content.res.Resources;
import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.ExceptionUtils;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.liveinteract.multianchor.model.ILinkMicMessage;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfo;
import com.bytedance.android.live.liveinteract.plantform.core.AdminLinkManager;
import com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.interact.model.ILinkMultiInviteResponse;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicGuideMessageBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge;
import com.bytedance.android.livesdk.message.model.ILinkSettingNotifyMessage;
import com.bytedance.android.livesdk.message.model.ReplyType;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import com.ss.bytertc.engine.data.RemoteStreamKey;
import com.ss.bytertc.engine.data.StreamSycnInfoConfig;
import com.ss.bytertc.engine.data.VideoFrameInfo;
import com.ss.bytertc.engine.type.NetworkDetectionLinkType;
import com.ss.bytertc.engine.type.NetworkQualityStats;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import io.reactivex.disposables.CompositeDisposable;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0C7f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public abstract class AbstractC312640C7f<T extends ILinkUserInfo> extends BaseGuestLinkWidget<T> implements C0C9I {
    public boolean A;
    public C0C9E x;
    public AdminLinkManager y;
    public int z;

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget
    public /* bridge */ /* synthetic */ void C7() {
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget
    public /* bridge */ /* synthetic */ void E7(int i) {
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget
    public /* bridge */ /* synthetic */ void Ed(int i, int i2) {
    }

    @Override // X.C0C9I
    public void G1(ILinkMicMessageBridge message) {
        Intrinsics.checkNotNullParameter(message, "message");
    }

    @Override // X.C0C9I
    public void Kb(ILinkMicGuideMessageBridge message) {
        Intrinsics.checkNotNullParameter(message, "message");
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget, X.C0CL8
    public /* bridge */ /* synthetic */ void LJJJI(String str, ByteBuffer byteBuffer, int i) {
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget, X.C0C9D
    public void LLIIJLIL(ILinkerMessageBridge message) {
        Intrinsics.checkNotNullParameter(message, "message");
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget
    public /* bridge */ /* synthetic */ void LLIZLLLIL(String str, String str2) {
        C0PAR.LIZIZ(str, str2);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget, X.C0C9D
    public abstract /* synthetic */ void LLJJJJLIIL(ILinkSettingNotifyMessage iLinkSettingNotifyMessage);

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget, X.C0CL8
    public /* bridge */ /* synthetic */ void LLJLL(String str) {
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget
    public /* bridge */ /* synthetic */ void LLLI(String str, String str2) {
        C0PAR.LIZ(str, str2);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget, X.C0CL8
    public /* bridge */ /* synthetic */ void LLLJL(String str, int i) {
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget, X.C0CL8
    public /* bridge */ /* synthetic */ void LLLLLLZ(String str, VideoFrameInfo videoFrameInfo) {
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget
    public /* bridge */ /* synthetic */ void LLLLLZ(String str, String str2) {
        C0PAR.LIZJ(str, str2);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget
    public void Nb(int i, String deviceId, int i2) {
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
    }

    @Override // X.C0C9I
    public void Nf(ILinkMicMessageBridge message) {
        Intrinsics.checkNotNullParameter(message, "message");
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget
    public /* bridge */ /* synthetic */ void U5(RemoteStreamKey remoteStreamKey, StreamSycnInfoConfig.SyncInfoStreamType syncInfoStreamType, ByteBuffer byteBuffer) {
        C0PAR.LJ(remoteStreamKey, syncInfoStreamType, byteBuffer);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget, X.C0C9D
    public void U6(ILinkerMessageBridge message) {
        Intrinsics.checkNotNullParameter(message, "message");
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget
    public void Yd(int i, int i2, String taskId) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget
    public void eg(NetworkDetectionLinkType type, int i, int i2, double d, int i3, int i4) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget
    /* renamed from: if, reason: not valid java name */
    public /* bridge */ /* synthetic */ void mo6if(NetworkQualityStats networkQualityStats, NetworkQualityStats[] networkQualityStatsArr) {
        C0PAR.LIZLLL(networkQualityStats, networkQualityStatsArr);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget
    public void n6(String interactId, int i) {
        Intrinsics.checkNotNullParameter(interactId, "interactId");
    }

    @Override // X.C0C9I
    public void onPermitSuccess(String str) {
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget, X.C0C8D, X.C0C8F, com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget
    public C0C9E Ah() {
        return this.x;
    }

    public final int Hi() {
        return this.z;
    }

    public final AdminLinkManager Gi() {
        AdminLinkManager adminLinkManager = this.y;
        if (adminLinkManager != null) {
            return adminLinkManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mAdminManager");
        return null;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget, X.C0C8F, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public void onDestroy() {
        super.onDestroy();
        Gi().LJII(this);
        Gi().LIZIZ();
    }

    public final boolean Di() {
        boolean zIsTalkRoomAdmin = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().isTalkRoomAdmin();
        if (!zIsTalkRoomAdmin) {
            if (((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().isAdmin()) {
                ToastUtil.centerToast(R.string.__res_0x7f118dff);
            } else {
                ToastUtil.centerToast(R.string.__res_0x7f1199f6);
                return zIsTalkRoomAdmin;
            }
        }
        return zIsTalkRoomAdmin;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget, X.C0C8F, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public void onCreate() {
        super.onCreate();
        DataCenter dataCenter = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
        Ki(new AdminLinkManager(dataCenter, Ah()));
        AdminLinkManager adminLinkManagerGi = Gi();
        IMessageManager iMessageManager = adminLinkManagerGi.b;
        if (iMessageManager != null) {
            iMessageManager.addMessageListener(MessageType.LINK_MIC.getKey(), adminLinkManagerGi);
        }
        Gi().LIZ(this);
    }

    @Override // X.C0C9I
    public void C5(String str) {
        this.A = false;
    }

    public final void Li(int i) {
        this.z = i;
    }

    public final void Ki(AdminLinkManager adminLinkManager) {
        Intrinsics.checkNotNullParameter(adminLinkManager, "<set-?>");
        this.y = adminLinkManager;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget
    public void hi(C0C9E c0c9e) {
        Intrinsics.checkNotNullParameter(c0c9e, "<set-?>");
        this.x = c0c9e;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC312640C7f(C0C9E dataHolder) {
        super(dataHolder);
        Intrinsics.checkNotNullParameter(dataHolder, "dataHolder");
        this.x = dataHolder;
        new CompositeDisposable();
    }

    public final void LJJIJLIJ(IBaseUser targetUser) {
        Intrinsics.checkNotNullParameter(targetUser, "targetUser");
        if (Di()) {
            Gi().LJI(targetUser.getIdString(), targetUser.getSecUid());
        }
    }

    @Override // X.C0C9I
    public void s3(ILinkMicMessageBridge message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (((ILinkMicMessage) message.castTo(ILinkMicMessage.class)).getReplyType() == ReplyType.Reject.ordinal()) {
            if (!TextUtils.isEmpty(((ILinkMicMessage) message.castTo(ILinkMicMessage.class)).getReplyPrompts())) {
                ToastUtil.centerToast(((ILinkMicMessage) message.castTo(ILinkMicMessage.class)).getReplyPrompts());
            } else {
                ToastUtil.centerToast(R.string.__res_0x7f11a1d8);
            }
        }
    }

    @Override // X.C0C9I
    public void LJIILIIL(String str, Throwable th) throws Resources.NotFoundException {
        ExceptionUtils.handleException(this.context, th, R.string.__res_0x7f11a232);
    }

    @Override // X.C0C9I
    public void LLJJLIIIJLLLLLLLZ(String str, Throwable th) {
        if (th instanceof ApiServerException) {
            ToastUtil.centerToast(((ApiServerException) th).getPrompt());
        }
    }

    @Override // X.C0C9I
    public void LLLLIILL(String str, Throwable th) throws Resources.NotFoundException {
        this.A = false;
        ExceptionUtils.handleException(getContext(), th, R.string.__res_0x7f11a231);
    }

    public void C4(String userId, String secUid) throws JSONException {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        if (Di()) {
            Gi().LJI(userId, secUid);
        }
    }

    @Override // X.C0C9I
    public void D7(String str, IBaseUser user, ILinkMultiInviteResponse result) {
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(result, "result");
        ToastUtil.centerToast(R.string.__res_0x7f119cf7);
    }

    public void kickOut(String userId, String secUid, String reqFrom) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        Intrinsics.checkNotNullParameter(reqFrom, "reqFrom");
        if (!Di() || this.A) {
            return;
        }
        this.A = true;
        Gi().LJFF(userId, secUid, reqFrom);
    }

    public void Ii(long j, String uid, String secUid, int i, int i2) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        if (Di()) {
            AdminLinkManager.LIZLLL(Gi(), j, uid, secUid, i, i2, 0L, 448);
        }
    }
}
