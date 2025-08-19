package X;

import android.content.res.Resources;
import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.ExceptionUtils;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfo;
import com.bytedance.android.live.livepkaudience.base.BasePkInteractGuestWidget;
import com.bytedance.android.live.livepkaudience.base.PkAdminLinkManager;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.interact.model.LinkInviteResult;
import com.bytedance.android.livesdk.message.model.LinkMicMessage;
import com.bytedance.android.livesdk.message.model.LinkerMessage;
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

/* renamed from: X.0CAC, reason: invalid class name */
/* loaded from: classes52.dex */
public abstract class C0CAC<T extends ILinkUserInfo> extends BasePkInteractGuestWidget<T> implements C0CAA {
    public PkAdminLinkManager n;
    public int o;
    public boolean p;

    @Override // com.bytedance.android.live.livepkaudience.base.BasePkInteractGuestWidget
    public /* bridge */ /* synthetic */ void C7() {
    }

    @Override // com.bytedance.android.live.livepkaudience.base.BasePkInteractGuestWidget
    public /* bridge */ /* synthetic */ void E7(int i) {
    }

    @Override // com.bytedance.android.live.livepkaudience.base.BasePkInteractGuestWidget
    public /* bridge */ /* synthetic */ void Ed(int i, int i2) {
    }

    @Override // com.bytedance.android.live.livepkaudience.base.BasePkInteractGuestWidget, X.C0CMN
    public void Ie(LinkerMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
    }

    @Override // com.bytedance.android.live.livepkaudience.base.BasePkInteractGuestWidget, X.C0CL8
    public /* bridge */ /* synthetic */ void LJJJI(String str, ByteBuffer byteBuffer, int i) {
    }

    @Override // com.bytedance.android.live.livepkaudience.base.BasePkInteractGuestWidget
    public /* bridge */ /* synthetic */ void LLIZLLLIL(String str, String str2) {
        C0PAR.LIZIZ(str, str2);
    }

    @Override // com.bytedance.android.live.livepkaudience.base.BasePkInteractGuestWidget, X.C0CL8
    public /* bridge */ /* synthetic */ void LLJLL(String str) {
    }

    @Override // com.bytedance.android.live.livepkaudience.base.BasePkInteractGuestWidget
    public /* bridge */ /* synthetic */ void LLLI(String str, String str2) {
        C0PAR.LIZ(str, str2);
    }

    @Override // com.bytedance.android.live.livepkaudience.base.BasePkInteractGuestWidget, X.C0CL8
    public /* bridge */ /* synthetic */ void LLLJL(String str, int i) {
    }

    @Override // com.bytedance.android.live.livepkaudience.base.BasePkInteractGuestWidget, X.C0CL8
    public /* bridge */ /* synthetic */ void LLLLLLZ(String str, VideoFrameInfo videoFrameInfo) {
    }

    @Override // com.bytedance.android.live.livepkaudience.base.BasePkInteractGuestWidget
    public /* bridge */ /* synthetic */ void LLLLLZ(String str, String str2) {
        C0PAR.LIZJ(str, str2);
    }

    @Override // X.C0CAA
    public void M5(LinkMicMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
    }

    @Override // com.bytedance.android.live.livepkaudience.base.BasePkInteractGuestWidget
    public void Nb(int i, String deviceId, int i2) {
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
    }

    @Override // com.bytedance.android.live.livepkaudience.base.BasePkInteractGuestWidget
    public /* bridge */ /* synthetic */ void U5(RemoteStreamKey remoteStreamKey, StreamSycnInfoConfig.SyncInfoStreamType syncInfoStreamType, ByteBuffer byteBuffer) {
        C0PAR.LJ(remoteStreamKey, syncInfoStreamType, byteBuffer);
    }

    @Override // com.bytedance.android.live.livepkaudience.base.BasePkInteractGuestWidget
    public void Yd(int i, int i2, String taskId) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
    }

    @Override // com.bytedance.android.live.livepkaudience.base.BasePkInteractGuestWidget
    public void eg(NetworkDetectionLinkType type, int i, int i2, double d, int i3, int i4) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // com.bytedance.android.live.livepkaudience.base.BasePkInteractGuestWidget
    /* renamed from: if, reason: not valid java name */
    public /* bridge */ /* synthetic */ void mo8if(NetworkQualityStats networkQualityStats, NetworkQualityStats[] networkQualityStatsArr) {
        C0PAR.LIZLLL(networkQualityStats, networkQualityStatsArr);
    }

    @Override // com.bytedance.android.live.livepkaudience.base.BasePkInteractGuestWidget
    public void n6(String interactId, int i) {
        Intrinsics.checkNotNullParameter(interactId, "interactId");
    }

    @Override // X.C0CAA
    public void onPermitSuccess(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
    }

    @Override // com.bytedance.android.live.livepkaudience.base.BasePkInteractGuestWidget, X.AbstractC316530CMe, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final int bi() {
        return this.o;
    }

    public C0CAC() {
        new CompositeDisposable();
    }

    public final PkAdminLinkManager ai() {
        PkAdminLinkManager pkAdminLinkManager = this.n;
        if (pkAdminLinkManager != null) {
            return pkAdminLinkManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mAdminManager");
        return null;
    }

    @Override // com.bytedance.android.live.livepkaudience.base.BasePkInteractGuestWidget, X.AbstractC316530CMe, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public void onDestroy() {
        super.onDestroy();
        ai().LJFF(this);
        ai().LIZIZ();
    }

    private final boolean Zh() {
        boolean zIsTalkRoomAdmin = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().isTalkRoomAdmin();
        if (!zIsTalkRoomAdmin) {
            if (((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().isAdmin()) {
                ToastUtil.centerToast(R.string.__res_0x7f118dff);
            } else {
                ToastUtil.centerToast(R.string.__res_0x7f1199f6);
                return zIsTalkRoomAdmin;
            }
        }
        return zIsTalkRoomAdmin;
    }

    @Override // com.bytedance.android.live.livepkaudience.base.BasePkInteractGuestWidget, X.AbstractC316530CMe, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public void onCreate() {
        super.onCreate();
        DataCenter dataCenter = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
        gi(new PkAdminLinkManager(dataCenter));
        PkAdminLinkManager pkAdminLinkManagerAi = ai();
        IMessageManager iMessageManager = pkAdminLinkManagerAi.b;
        if (iMessageManager != null) {
            iMessageManager.addMessageListener(MessageType.LINK_MIC.getIntType(), pkAdminLinkManagerAi);
        }
        ai().LIZ(this);
    }

    public final void hi(int i) {
        this.o = i;
    }

    public final void gi(PkAdminLinkManager pkAdminLinkManager) {
        Intrinsics.checkNotNullParameter(pkAdminLinkManager, "<set-?>");
        this.n = pkAdminLinkManager;
    }

    public final void ei(User targetUser) {
        Intrinsics.checkNotNullParameter(targetUser, "targetUser");
        if (Zh()) {
            PkAdminLinkManager pkAdminLinkManagerAi = ai();
            String idStr = targetUser.getIdStr();
            Intrinsics.checkNotNullExpressionValue(idStr, "getIdStr(...)");
            pkAdminLinkManagerAi.LJ(idStr, targetUser.getSecUid());
        }
    }

    @Override // X.C0CAA
    public void Q5(LinkMicMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (message.replyType == ReplyType.Reject.ordinal()) {
            if (!TextUtils.isEmpty(message.replyPrompts)) {
                ToastUtil.centerToast(message.replyPrompts);
            } else {
                ToastUtil.centerToast(R.string.__res_0x7f11a1d8);
            }
        }
    }

    @Override // X.C0CAA
    public void LJIILIIL(String uid, Throwable th) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(uid, "uid");
        ExceptionUtils.handleException(this.context, th, R.string.__res_0x7f11a232);
    }

    @Override // X.C0CAA
    public void s0(String uid, String str) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        this.p = false;
    }

    @Override // X.C0CAA
    public void LLJJLIIIJLLLLLLLZ(String uid, Throwable th) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        if (th instanceof ApiServerException) {
            ToastUtil.centerToast(((ApiServerException) th).getPrompt());
        }
    }

    @Override // X.C0CAA
    public void LLLLIILL(String uid, Throwable th) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(uid, "uid");
        this.p = false;
        ExceptionUtils.handleException(getContext(), th, R.string.__res_0x7f11a231);
    }

    @Override // X.C0CAA
    public void Q7(String uid, LinkInviteResult result) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(result, "result");
        ToastUtil.centerToast(R.string.__res_0x7f119cf7);
    }

    public void kickOut(String userId, String str, String reqFrom) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(reqFrom, "reqFrom");
        if (!Zh() || this.p) {
            return;
        }
        this.p = true;
        ai().LIZLLL(userId, str, reqFrom);
    }

    public void ci(long j, String uid, String str, int i, int i2) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        if (Zh()) {
            PkAdminLinkManager.LIZJ(ai(), j, uid, str, i, i2, 0L, 96);
        }
    }
}
