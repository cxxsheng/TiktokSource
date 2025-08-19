package X;

import android.text.TextUtils;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.GiftListRepo;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0shE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1641010shE {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(int i, IRoom room, boolean z, int i2, long j, IBaseUser toUser, String str) {
        boolean z2;
        String anchorId;
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(toUser, "toUser");
        if (i == 17 && !TextUtils.isEmpty(str)) {
            z2 = true;
        } else {
            z2 = false;
        }
        Episode episodeUV0 = null;
        String secUid = "";
        if (C1641980sin.LJIIL(toUser)) {
            if (!z2) {
                C1648000ssV.LIZIZ(4, room.getId(), C1641980sin.LJ(toUser), toUser.getIdString());
            }
            long id = room.getId();
            long jLJ = C1641980sin.LJ(toUser);
            if (room.getOwner() != null) {
                IBaseUser owner = room.getOwner();
                Intrinsics.checkNotNull(owner);
                secUid = owner.getSecUid();
            }
            String secUid2 = toUser.getSecUid();
            InterfaceC15980067j.LJJLIL.getClass();
            InterfaceC1640640sgd interfaceC1640640sgd = (InterfaceC1640640sgd) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1640640sgd.class);
            if (interfaceC1640640sgd != null) {
                episodeUV0 = interfaceC1640640sgd.UV0();
            }
            GiftListRepo.LJIIJ(null, id, jLJ, i2, i, z, secUid, secUid2, episodeUV0, 0L, room.getRoomLayout(), null, Long.valueOf(j), null, 0L, str, null, false, 223232);
            return;
        }
        if (room.getOwner() != null) {
            IBaseUser owner2 = room.getOwner();
            Intrinsics.checkNotNull(owner2);
            secUid = owner2.getSecUid();
        }
        if (!CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{512, 1024}).contains(Integer.valueOf(i2)) && !z2) {
            long id2 = room.getId();
            if (C1646420spx.LIZJ()) {
                anchorId = toUser.getUserId();
            } else {
                anchorId = room.getAnchorId();
            }
            Intrinsics.checkNotNull(anchorId);
            C1648000ssV.LIZIZ(i2, id2, room.getId(), anchorId);
        }
        long id3 = room.getId();
        long id4 = room.getId();
        String secUid3 = toUser.getSecUid();
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1640640sgd interfaceC1640640sgd2 = (InterfaceC1640640sgd) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1640640sgd.class);
        if (interfaceC1640640sgd2 != null) {
            episodeUV0 = interfaceC1640640sgd2.UV0();
        }
        GiftListRepo.LJIIJ(null, id3, id4, i2, i, z, secUid, secUid3, episodeUV0, 0L, room.getRoomLayout(), null, Long.valueOf(j), null, 0L, str, null, false, 223232);
    }
}
