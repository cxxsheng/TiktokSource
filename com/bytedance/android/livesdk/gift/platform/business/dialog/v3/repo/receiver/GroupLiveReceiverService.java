package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.receiver;

import X.C07VH;
import X.C1647180srB;
import X.C1647210srE;
import X.C1647250srI;
import X.C1649390suk;
import X.C1650630swk;
import X.C21248617yr;
import X.InterfaceC1642330sjM;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.revenue.model.extension.GroupLiveModeEnum;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftScope;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.spongepreference.runtime.Preference;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes27.dex */
public final class GroupLiveReceiverService implements C07VH {
    public final InterfaceC1642330sjM a;
    public final Lazy b;
    public boolean c;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    public final IBaseUser LIZJ() {
        IBaseUser owner = this.a.k6().getOwner();
        if (owner == null) {
            return (IBaseUser) ((FlexModel) C21248617yr.LIZLLL(IBaseUser.class));
        }
        return owner;
    }

    public final boolean LJII() {
        int iLIZIZ = C1647210srE.LIZIZ(this.a.k6());
        if (C1647210srE.LIZLLL(this.a.k6()) && iLIZIZ == GroupLiveModeEnum.GroupLiveModeFactionCompetition.getValue()) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final IBaseUser LIZLLL() {
        if (!LJII()) {
            return null;
        }
        Preference preference = C1649390suk.LIZIZ;
        KProperty<?>[] kPropertyArr = C1649390suk.LIZ;
        if (StringsKt__StringsKt.isBlank((CharSequence) ((Pair) preference.getValue(null, kPropertyArr[0])).getFirst())) {
            return null;
        }
        String idStr = this.a.k6().getIdStr();
        Intrinsics.checkNotNullExpressionValue(idStr, "<get-idStr>(...)");
        if (!Intrinsics.areEqual(idStr, ((Pair) preference.getValue(null, kPropertyArr[0])).getFirst())) {
            return null;
        }
        return (IBaseUser) ((Pair) preference.getValue(null, kPropertyArr[0])).getSecond();
    }

    public GroupLiveReceiverService(InterfaceC1642330sjM roomDataService) {
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        this.a = roomDataService;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 155));
    }

    public final String LJFF(String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        if (LJII()) {
            if (Intrinsics.areEqual(userId, LIZJ().getIdString())) {
                return "union_battle_room_owner";
            }
            return "union_battle_member";
        }
        if (Intrinsics.areEqual(userId, LIZJ().getIdString())) {
            return "group_room_owner";
        }
        return "group_member";
    }

    public final void LIZIZ(IBaseUser user, ChangeReceiverSource source) {
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(source, "source");
        if (!LJII()) {
            return;
        }
        String idStr = this.a.k6().getIdStr();
        Intrinsics.checkNotNullExpressionValue(idStr, "<get-idStr>(...)");
        Pair pair = new Pair(idStr, user);
        KProperty<Object>[] kPropertyArr = C1649390suk.LIZ;
        Object objLJFF = null;
        C1649390suk.LIZIZ.setValue(null, C1649390suk.LIZ[0], pair);
        GiftScope giftScopeLIZIZ = C1650630swk.LIZIZ();
        if (giftScopeLIZIZ != null) {
            ScopeManager.LIZ.getClass();
            objLJFF = ScopeManager.LJFF(giftScopeLIZIZ, C1647180srB.class);
        }
        C1647180srB c1647180srB = (C1647180srB) objLJFF;
        if (c1647180srB != null) {
            c1647180srB.LIZ(user.getIdString(), source);
        }
    }

    public final void LIZ(String toUserId, Boolean bool, Map param) {
        IRoom room;
        boolean zLJII;
        Object obj;
        String str;
        Object objLJFF;
        int size;
        List<IBaseUser> list;
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        if (bool != null) {
            room = (IRoom) this.b.getValue();
            zLJII = bool.booleanValue();
        } else {
            room = this.a.k6();
            zLJII = LJII();
        }
        boolean zLIZLLL = C1647210srE.LIZLLL((IRoom) this.b.getValue());
        String str2 = ProfileManager.VERSION;
        if (!zLIZLLL) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        param.put("is_grouped_lived", obj);
        if (!zLJII) {
            GiftScope giftScopeLIZIZ = C1650630swk.LIZIZ();
            Integer numValueOf = null;
            if (giftScopeLIZIZ != null) {
                ScopeManager.LIZ.getClass();
                objLJFF = ScopeManager.LJFF(giftScopeLIZIZ, GiftReceiverRepoService.class);
            } else {
                objLJFF = null;
            }
            GiftReceiverRepoService giftReceiverRepoService = (GiftReceiverRepoService) objLJFF;
            if (giftReceiverRepoService != null) {
                C1647250srI c1647250srI = (C1647250srI) ((LinkedHashMap) giftReceiverRepoService.i).get(7);
                if (c1647250srI != null && (list = c1647250srI.LIZ) != null) {
                    size = list.size();
                } else {
                    size = 0;
                }
                numValueOf = Integer.valueOf(size);
            }
            param.put("group_member_cnt", String.valueOf(numValueOf));
            str2 = "0";
        }
        param.put("is_union_battle", str2);
        if (C1647210srE.LIZLLL(room)) {
            if (C1647210srE.LIZIZ(room) == GroupLiveModeEnum.GroupLiveModeFactionCompetition.getValue()) {
                if (Intrinsics.areEqual(toUserId, room.getAnchorId())) {
                    str = "union_battle_room_owner";
                } else {
                    str = "union_battle_member";
                }
            } else if (Intrinsics.areEqual(toUserId, room.getAnchorId())) {
                str = "group_room_owner";
            } else {
                str = "group_member";
            }
        } else if (Intrinsics.areEqual(toUserId, room.getAnchorId())) {
            str = "anchor";
        } else {
            str = "guest";
        }
        param.put("to_user_type", str);
    }
}
