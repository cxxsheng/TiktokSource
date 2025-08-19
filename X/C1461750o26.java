package X;

import android.content.Context;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.bl.PlatformMessageHelper;
import com.bytedance.android.livesdk.message.model.VSShowChatMessageCommentRoleConfig;
import com.bytedance.android.livesdk.utils.RoomMessageParams;
import com.bytedance.android.livesdk.vscore_api.IEpisodeInteractiveService;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.wrsc.WRDSManager;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0o26, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1461750o26 implements AnonymousClass0756, C07VH {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.AnonymousClass0756
    public final AnonymousClass0757 LIZLLL() {
        return new VSShowChatMessageCommentRoleConfig();
    }

    @Override // X.AnonymousClass0756
    public final void LJIIJ() {
        PlatformMessageHelper.INSTANCE.stop();
    }

    @Override // X.AnonymousClass0756
    public final C07SE LIZJ() {
        C0A6W c0a6w = new C0A6W();
        c0a6w.setMessageMethod("WebcastShowChatMessage");
        return c0a6w;
    }

    @Override // X.AnonymousClass0756
    public final void LJII() {
        PlatformMessageHelper.INSTANCE.start(new InterfaceC1546505um() { // from class: X.05xr
            public final /* synthetic */ Function0<Unit> a = null;

            @Override // X.InterfaceC1546505um
            public final void onPlatformMessage(AbstractC1602990rhu abstractC1602990rhu) {
                if (abstractC1602990rhu == null) {
                    Function0<Unit> function0 = this.a;
                    if (function0 != null) {
                        function0.invoke();
                    }
                    PlatformMessageHelper.INSTANCE.onMessageFinish();
                }
            }
        });
    }

    @Override // X.AnonymousClass0756
    public final WRDSManager LIZ(long j) {
        return C1461740o25.LIZ(j);
    }

    @Override // X.AnonymousClass0756
    public final IMessageManager LJIIJJI(DataCenter dataCenter) {
        return C1461740o25.LJ(dataCenter);
    }

    @Override // X.AnonymousClass0756
    public final void LJIIIIZZ(IMessageManager messageManager) {
        Intrinsics.checkNotNullParameter(messageManager, "messageManager");
        C1601010rei.LIZIZ(messageManager);
    }

    @Override // X.AnonymousClass0756
    public final void LJFF(IMessageManager messageManager, String cursor) {
        Intrinsics.checkNotNullParameter(messageManager, "messageManager");
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        C1601010rei.LIZ(messageManager, cursor);
    }

    @Override // X.AnonymousClass0756
    public final void LJIIIZ(IMessageManager messageManager, Map<String, String> customParams) {
        Intrinsics.checkNotNullParameter(messageManager, "messageManager");
        Intrinsics.checkNotNullParameter(customParams, "customParams");
        C1611380rvR.LJI(messageManager, customParams);
    }

    @Override // X.AnonymousClass0756
    public final IMessageManager LIZIZ(Context context, long j, String roomTag, WRDSManager wrdsManager, String anchorId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(roomTag, "roomTag");
        Intrinsics.checkNotNullParameter(wrdsManager, "wrdsManager");
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        RoomMessageParams.Builder builder = new RoomMessageParams.Builder();
        builder.setRoomId(j);
        builder.setRoomTag(roomTag);
        builder.setWrdsManager(wrdsManager);
        builder.LIZIZ = anchorId;
        UserIdCompat.CC.toAwemeUserId(anchorId);
        C1DHJ c1dhjLIZ = C1407680mct.LIZ(context, builder.build());
        Intrinsics.checkNotNullExpressionValue(c1dhjLIZ, "config(...)");
        return c1dhjLIZ;
    }

    @Override // X.AnonymousClass0756
    public final IMessageManager provideSeekMessageManager(Context context, DataCenter dataCenter, boolean z, long j, long j2, int i, long j3) {
        Intrinsics.checkNotNullParameter(context, "context");
        IMessageManager iMessageManagerProvideSeekMessageManager = ((IEpisodeInteractiveService) ServiceManager.LJIIJ(IEpisodeInteractiveService.class)).provideSeekMessageManager(context, dataCenter, false, j, j2, 4, j3);
        Intrinsics.checkNotNullExpressionValue(iMessageManagerProvideSeekMessageManager, "provideSeekMessageManager(...)");
        return iMessageManagerProvideSeekMessageManager;
    }
}
