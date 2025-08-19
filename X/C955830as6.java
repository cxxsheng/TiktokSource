package X;

import com.bytedance.android.live.base.model.user.BaseProfileInfo;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.NewProfileUser;
import com.bytedance.android.live.base.model.user.ProfileOwnRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IOfficialChannelInfo;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0as6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C955830as6 {
    public final InterfaceC955840as7 LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public final boolean LJI;
    public final boolean LJII;
    public boolean LJIIIIZZ;

    public final boolean LIZIZ() {
        IOfficialChannelInfo officialChannelInfo;
        IBaseUser channelUser;
        if (!this.LIZ.LIZ()) {
            return false;
        }
        IRoom iRoomLIZIZ = this.LIZ.LIZIZ();
        String idString = null;
        if (!(iRoomLIZIZ instanceof IRoom)) {
            iRoomLIZIZ = null;
        }
        String str = this.LIZIZ;
        if (iRoomLIZIZ != null && (officialChannelInfo = iRoomLIZIZ.getOfficialChannelInfo()) != null && (channelUser = officialChannelInfo.getChannelUser()) != null) {
            idString = channelUser.getIdString();
        }
        return Intrinsics.areEqual(str, idString);
    }

    public final C955220ar7 LIZ(NewProfileUser newProfileUser) {
        int i;
        int i2;
        ProfileOwnRoom profileOwnRoom;
        List<Long> roomIdList;
        BaseProfileInfo baseProfileInfo;
        String idStr;
        String playerUgcRoomUser;
        int i3 = 1;
        if (this.LIZ.getOwner() != null && this.LJFF) {
            i = 1;
        } else {
            i = 0;
        }
        if (LIZIZ()) {
            i2 = 4;
        } else if (this.LIZLLL) {
            i2 = 2;
        } else if (this.LJ) {
            i2 = 1;
        } else if (this.LJI || this.LJII || ((newProfileUser != null && (baseProfileInfo = newProfileUser.baseProfileInfo) != null && (idStr = baseProfileInfo.getIdStr()) != null && (playerUgcRoomUser = C0BZY.LIZJ().getPlayerUgcRoomUser()) != null && Intrinsics.areEqual(idStr, playerUgcRoomUser)) || ((this.LIZ.LLFZ() && newProfileUser != null && (profileOwnRoom = newProfileUser.ownRoom) != null && (roomIdList = profileOwnRoom.getRoomIdList()) != null && (!roomIdList.isEmpty())) || this.LIZJ))) {
            i2 = 3;
        } else {
            i2 = 0;
        }
        this.LJIIIIZZ = this.LIZ.LIZ();
        if (newProfileUser == null || newProfileUser.isVcdContentAuthorized()) {
            if (this.LIZ.isMediaRoom()) {
                i3 = 2;
            } else if (this.LJIIIIZZ) {
                i3 = 3;
            } else {
                InterfaceC956550atG iInteractService = C0BZY.LIZJ().getIInteractService();
                if (iInteractService != null && iInteractService.getCurrentScene() == 10) {
                    i3 = 4;
                } else {
                    i3 = 0;
                }
            }
        }
        return new C955220ar7(i, i2, i3);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00ab  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C955830as6(com.bytedance.android.live.profile.model.ProfileRoomProxy r5, java.lang.String r6, java.lang.String r7, boolean r8) {
        /*
            r4 = this;
            java.lang.String r0 = "mRoom"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "selfUserId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "mTargetUserId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            r4.<init>()
            r4.LIZ = r5
            r4.LIZIZ = r7
            r4.LIZJ = r8
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r7)
            r4.LIZLLL = r0
            java.lang.String r0 = r5.getOwnerUserIdStr()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
            r4.LJFF = r0
            java.lang.Class<com.bytedance.android.live.revlink.api.ILinkService> r0 = com.bytedance.android.live.revlink.api.ILinkService.class
            X.06Cg r0 = X.C1486650ogG.LIZJ(r0)
            com.bytedance.android.live.revlink.api.ILinkService r0 = (com.bytedance.android.live.revlink.api.ILinkService) r0
            X.0o0e r0 = r0.getRevenueLinkDataHolder()
            r1 = 0
            if (r0 == 0) goto Lc0
            java.lang.String r0 = r0.LJJJJZ()
        L3b:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r7)
            r3 = 1
            r2 = 0
            if (r0 != 0) goto L61
            com.bytedance.android.live.profile.api.service.ILiveProfileProxyService r0 = X.C0BZY.LIZJ()
            X.0aqM r0 = r0.getMultiAnchorOutService()
            boolean r0 = r0.LIZ(r7)
            if (r0 != 0) goto L61
            com.bytedance.android.live.profile.api.service.ILiveProfileProxyService r0 = X.C0BZY.LIZJ()
            X.0aqK r0 = r0.getIMediaLinkOutService()
            if (r0 == 0) goto Lad
            boolean r0 = r0.isUserInMediaLink(r7)
            if (r0 != r3) goto Lad
        L61:
            r0 = 1
        L62:
            r4.LJI = r0
            com.bytedance.android.live.profile.api.service.ILiveProfileProxyService r0 = X.C0BZY.LIZJ()
            X.0atG r0 = r0.getIInteractService()
            if (r0 == 0) goto Lab
            X.0oT9 r0 = r0.getVideoTalkService()
            if (r0 == 0) goto Lab
            r7.toString()
            kotlin.Pair r0 = r0.LJIIIZ(r7)
            if (r0 == 0) goto Lab
            java.lang.Object r0 = r0.getFirst()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != r3) goto Lab
        L89:
            r4.LJII = r3
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r5.getOwner()
            if (r0 == 0) goto La2
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r5.getOwner()
            if (r0 == 0) goto L9b
            java.lang.String r1 = r0.getIdString()
        L9b:
            r7.toString()
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r7)
        La2:
            r4.LJ = r2
            boolean r0 = r5.LIZ()
            r4.LJIIIIZZ = r0
            return
        Lab:
            r3 = 0
            goto L89
        Lad:
            com.bytedance.android.live.profile.api.service.ILiveProfileProxyService r0 = X.C0BZY.LIZJ()
            X.0aqO r0 = r0.getIBroadcastService()
            if (r0 == 0) goto Lbe
            boolean r0 = r0.isUserInAnchorLink(r7)
            if (r0 != r3) goto Lbe
            goto L61
        Lbe:
            r0 = 0
            goto L62
        Lc0:
            r0 = r1
            goto L3b
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C955830as6.<init>(com.bytedance.android.live.profile.model.ProfileRoomProxy, java.lang.String, java.lang.String, boolean):void");
    }
}
