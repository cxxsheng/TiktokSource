package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.message.RoomChannelInteractivityEmojiChatMessage;

/* renamed from: X.0r7O, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1580350r7O extends AbstractViewOnClickListenerC1579690r6K {
    public static final int n = UtilityKotlinExtentionsKt.LJIIJ(36);
    public final RoomChannelInteractivityEmojiChatMessage c;
    public final long d;
    public final long e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final String i;
    public final boolean j;
    public final C1586890rHw k;
    public final ImageModel l;

    /* renamed from: m, reason: collision with root package name */
    public final String f3448m;

    @Override // X.InterfaceC1579640r6F
    public final boolean LIZLLL() {
        return false;
    }

    @Override // X.InterfaceC1579640r6F
    public final boolean LIZIZ() {
        return this.g;
    }

    @Override // X.InterfaceC1579640r6F
    public final boolean LIZJ() {
        return this.f;
    }

    @Override // X.AbstractViewOnClickListenerC1579690r6K
    public final String LJ() {
        return this.i;
    }

    @Override // X.AbstractViewOnClickListenerC1579690r6K
    public final boolean LJFF() {
        return this.j;
    }

    @Override // X.InterfaceC1579640r6F
    public final long getChannelId() {
        return this.e;
    }

    @Override // X.InterfaceC1579640r6F
    public final long getId() {
        return this.d;
    }

    @Override // X.InterfaceC1579640r6F
    public final boolean isFromFirstRequest() {
        return this.h;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C1580350r7O(com.bytedance.android.livesdk.interactivity.api.chatchannel.message.RoomChannelInteractivityEmojiChatMessage r7) {
        /*
            r6 = this;
            java.lang.String r0 = "message"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            com.bytedance.android.live.base.model.user.User r0 = r7.b
            r6.<init>(r0)
            r6.c = r7
            long r0 = r7.getMessageId()
            r6.d = r0
            long r0 = X.C1579100r5N.LIZ(r7)
            r6.e = r0
            boolean r0 = r7.f
            r6.f = r0
            r7.getReceiveTime()
            boolean r0 = r7.isFromFirstRequest()
            r0 = r0 ^ 1
            r6.g = r0
            boolean r0 = r7.isFromFirstRequest()
            r6.h = r0
            java.lang.String r0 = r7.c
            r6.i = r0
            boolean r0 = r7.f
            r6.j = r0
            com.bytedance.android.live.base.model.user.User r0 = r7.b
            r5 = 0
            if (r0 == 0) goto La4
            com.bytedance.android.live.base.model.ImageModel r0 = r0.getAvatarThumb()
        L3e:
            r6.l = r0
            java.lang.String r4 = r7.c
            java.lang.String r0 = r7.d
            if (r4 == 0) goto L8f
            X.04YG r3 = com.bytedance.android.livesdk.chatroom.RoomContext.R9
            r1 = 0
            r0 = 3
            com.bytedance.android.livesdk.chatroom.RoomContext r0 = X.C04YG.LIZLLL(r3, r5, r1, r0)
            X.0r5D r0 = com.bytedance.android.livesdk.interactivity.api.chatchannel.utils.ChatChannelUtils.LIZIZ(r0)
            if (r0 == 0) goto L9e
            X.0r5I r0 = r0.ee()
            if (r0 == 0) goto L9e
            com.bytedance.android.livehostapi.platform.depend.im.IMEmoji r0 = r0.LIZ(r4)
            if (r0 == 0) goto L9e
            com.bytedance.android.live.api.IImageModel r3 = r0.getStaticUrl()
            if (r3 == 0) goto L9e
            X.0rHw r2 = new X.0rHw
            r2.<init>()
            java.lang.String r1 = "0.0"
            int r0 = X.C1580350r7O.n
            com.bytedance.android.livesdk.interactivity.service.textrender.data.RenderPiece r0 = X.C1596190rWw.LIZJ(r1, r3, r0, r0)
            r2.LIZIZ(r0)
        L77:
            r6.k = r2
            boolean r0 = r6.b
            if (r0 == 0) goto L82
            java.lang.String r0 = "我"
        L7f:
            r6.f3448m = r0
            return
        L82:
            com.bytedance.android.live.base.model.user.User r0 = r7.b
            if (r0 == 0) goto L8c
            java.lang.String r0 = r0.getNickName()
            if (r0 != 0) goto L7f
        L8c:
            java.lang.String r0 = "未知用户"
            goto L7f
        L8f:
            if (r0 == 0) goto L9e
            X.0rHw r2 = new X.0rHw
            r2.<init>()
            com.bytedance.android.livesdk.interactivity.service.textrender.data.RenderPiece r0 = X.C1596190rWw.LJFF(r0)
            r2.LIZIZ(r0)
            goto L77
        L9e:
            X.0rHw r2 = new X.0rHw
            r2.<init>()
            goto L77
        La4:
            r0 = r5
            goto L3e
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1580350r7O.<init>(com.bytedance.android.livesdk.interactivity.api.chatchannel.message.RoomChannelInteractivityEmojiChatMessage):void");
    }
}
