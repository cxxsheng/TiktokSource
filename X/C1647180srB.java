package X;

import android.text.TextUtils;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.IBaseUserBase;
import com.bytedance.android.live.revenue.model.extension.IMainRoom;
import com.bytedance.android.live.revenue.model.extension.main.IMainRoomOthersData;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.receiver.ChangeReceiverSource;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.receiver.GiftReceiverRepoService;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.receiver.GiftReceiverSwitchHelper;
import com.bytedance.android.livesdk.gift.platform.core.GiftContext;
import com.bytedance.android.livesdk.gift.platform.core.model.ReceiverType;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftPanelScope;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.GiftLogService;
import com.bytedance.android.livesdk.gift.platform.core.utils.GiftUtilsKt;
import com.bytedance.android.livesdk.user.LiveEmptyObserver;
import com.bytedance.android.livesdkapi.depend.model.live.IGroupLiveData;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomOthersData;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.tools.kcp.spongepreference.runtime.Preference;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* renamed from: X.0srB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1647180srB implements C07VH {
    public final InterfaceC1642330sjM a;
    public final GiftReceiverRepoService b;
    public final C1647370srU c;
    public final GiftLogService d;
    public String e;
    public IBaseUser f;

    @Override // X.C07VH
    public final void onStop() {
    }

    public final IBaseUser LIZLLL() {
        IBaseUser owner = this.a.getRoom().getOwner();
        if (owner == null) {
            return (IBaseUser) C21248617yr.LIZLLL(IBaseUser.class);
        }
        return owner;
    }

    public final boolean LJFF() {
        IMainRoomOthersData others;
        IGroupLiveData groupLiveData;
        IGroupLiveData groupData;
        Lazy lazy = GiftReceiverSwitchHelper.LIZ;
        if (((Boolean) GiftReceiverSwitchHelper.LIZ.getValue()).booleanValue()) {
            IRoomOthersData roomOthers = this.a.getRoom().getRoomOthers();
            if (roomOthers == null || (groupData = roomOthers.getGroupData()) == null) {
                return false;
            }
            return groupData.mo323isGroupLive();
        }
        IMainRoom iMainRoom = (IMainRoom) this.a.getRoom().castToOrNull(IMainRoom.class);
        if (iMainRoom == null || (others = iMainRoom.getOthers()) == null || (groupLiveData = others.getGroupLiveData()) == null) {
            return false;
        }
        return groupLiveData.mo323isGroupLive();
    }

    public final IBaseUser LJIIIIZZ() {
        String idString;
        String str = this.e;
        Object obj = null;
        if (str == null) {
            return null;
        }
        if (Intrinsics.areEqual(str, LIZLLL().getIdString())) {
            return LIZLLL();
        }
        IBaseUser iBaseUser = this.f;
        if (iBaseUser != null) {
            idString = iBaseUser.getIdString();
        } else {
            idString = null;
        }
        if (Intrinsics.areEqual(str, idString)) {
            return this.f;
        }
        Iterator<T> it = this.b.LJII().LIZ.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (Intrinsics.areEqual(((IBaseUserBase) next).getIdString(), str)) {
                obj = next;
                break;
            }
        }
        return (IBaseUser) obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C07VH
    public final void onStart() {
        if (!GiftReceiverSwitchHelper.LIZIZ() && !LJFF()) {
            return;
        }
        if (LJFF()) {
            String str = (String) ((C651402Zh) C1649330sue.LJJIJ.getValue(null, C1649330sue.LIZ[31])).get(LIZLLL().getIdString());
            if (str == null) {
                return;
            }
            this.e = str;
            return;
        }
        String idStr = this.a.getRoom().getIdStr();
        Intrinsics.checkNotNullExpressionValue(idStr, "<get-idStr>(...)");
        String str2 = (String) ((C651402Zh) C1649330sue.LJJIIZI.getValue(null, C1649330sue.LIZ[30])).get(idStr);
        if (str2 == null) {
            return;
        }
        if (Intrinsics.areEqual(LIZLLL().getIdString(), str2)) {
            this.e = LIZLLL().getIdString();
        }
        this.e = str2;
    }

    public final ReceiverType LJII(IBaseUser user) {
        Intrinsics.checkNotNullParameter(user, "user");
        if (this.b.LIZLLL(8)) {
            if (Intrinsics.areEqual(user.getIdString(), LIZLLL().getIdString())) {
                return ReceiverType.Anchor;
            }
            return ReceiverType.GroupLive;
        }
        if (GiftUtilsKt.LJIJJLI()) {
            return ReceiverType.Anchor;
        }
        if (this.c.LJIIIIZZ()) {
            return ReceiverType.AllMic;
        }
        if (Intrinsics.areEqual(user.getIdString(), LIZLLL().getIdString())) {
            return ReceiverType.Anchor;
        }
        if (this.b.LJJI(4, user)) {
            return ReceiverType.OtherAnchor;
        }
        if (this.b.LJJI(2, user)) {
            return ReceiverType.Guest;
        }
        if (this.b.LJJI(1024, user)) {
            return ReceiverType.Audience;
        }
        return ReceiverType.Audience;
    }

    public final void LIZ(String userId, ChangeReceiverSource source) {
        IRoom value;
        IBaseUser iBaseUserLJFF;
        Object objLJFF;
        String idString;
        boolean z;
        InterfaceC1162704Zy<IRoom> interfaceC1162704ZyFl1;
        IBaseUser iBaseUser;
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(source, "source");
        if (this.b.LJJII(userId) || TextUtils.equals(LIZLLL().getIdString(), userId)) {
            GiftReceiverRepoService giftReceiverRepoService = this.b;
            giftReceiverRepoService.getClass();
            Iterator<IBaseUser> it = giftReceiverRepoService.LJII().LIZ.iterator();
            while (true) {
                value = null;
                if (it.hasNext()) {
                    iBaseUserLJFF = it.next();
                    if (iBaseUserLJFF.getIdString().equals(userId)) {
                        break;
                    }
                } else if (!userId.equals(giftReceiverRepoService.LJFF().getIdString()) || (iBaseUserLJFF = giftReceiverRepoService.LJFF()) == null) {
                    return;
                }
            }
            C17ZK.j4.getClass();
            GiftPanelScope giftPanelScopeLIZ = C17ZJ.LIZ();
            if (giftPanelScopeLIZ != null) {
                ScopeManager.LIZ.getClass();
                objLJFF = ScopeManager.LJFF(giftPanelScopeLIZ, C1649250suW.class);
            } else {
                objLJFF = null;
            }
            C1649250suW c1649250suW = (C1649250suW) objLJFF;
            if (c1649250suW == null || (iBaseUser = c1649250suW.h) == null || (idString = iBaseUser.getIdString()) == null) {
                idString = "";
            }
            boolean zLJIIIIZZ = this.c.LJIIIIZZ();
            LIZIZ(iBaseUserLJFF, source);
            GiftReceiverRepoService giftReceiverRepoService2 = this.b;
            giftReceiverRepoService2.LJJIJIIJIL(iBaseUserLJFF, giftReceiverRepoService2.LJJIIJ(iBaseUserLJFF));
            String strChangeMode2String = ((InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class)).changeMode2String(C20866216eH.LIZ());
            GiftLogService giftLogService = this.d;
            String idString2 = iBaseUserLJFF.getIdString();
            int size = this.b.LJII().LIZ.size();
            GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
            if (giftContextLIZIZ != null && (interfaceC1162704ZyFl1 = giftContextLIZIZ.Fl1()) != null) {
                value = interfaceC1162704ZyFl1.getValue();
            }
            List<IBaseUser> list = this.b.LJII().LIZ;
            ReceiverType receiverTypeLJJIIJ = this.b.LJJIIJ(iBaseUserLJFF);
            if (!zLJIIIIZZ && Intrinsics.areEqual(idString, iBaseUserLJFF.getIdString())) {
                z = false;
            } else {
                z = true;
            }
            giftLogService.LJIIJ(idString, idString2, zLJIIIIZZ, size, value, strChangeMode2String, list, receiverTypeLJJIIJ, z, source, null);
        }
    }

    public final void LIZIZ(IBaseUser user, ChangeReceiverSource changeSource) throws Throwable {
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(changeSource, "changeSource");
        this.e = user.getIdString();
        this.c.LIZLLL();
        Object objLJFF = null;
        if (this.b.LJJIIJ(user) != ReceiverType.Audience && !this.b.LJJ(user.getIdString())) {
            this.f = null;
        } else {
            this.f = user;
        }
        C17ZK.j4.getClass();
        GiftPanelScope giftPanelScopeLIZ = C17ZJ.LIZ();
        if (giftPanelScopeLIZ != null) {
            ScopeManager.LIZ.getClass();
            objLJFF = ScopeManager.LJFF(giftPanelScopeLIZ, C1649250suW.class);
        }
        C1649250suW c1649250suW = (C1649250suW) objLJFF;
        if (c1649250suW != null) {
            c1649250suW.LIZIZ(user, changeSource);
        }
        if (!GiftReceiverSwitchHelper.LIZIZ() && !LJFF()) {
            return;
        }
        final String idStr = this.a.getRoom().getIdStr();
        Intrinsics.checkNotNullExpressionValue(idStr, "<get-idStr>(...)");
        final String anchorId = this.a.getRoom().getAnchorId();
        final String str = this.e;
        if (str == null) {
            return;
        }
        Single.create(new SingleOnSubscribe() { // from class: X.0srC
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(SingleEmitter<Object> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                if (GiftReceiverSwitchHelper.LIZIZ()) {
                    Preference preference = C1649330sue.LJJIIZI;
                    KProperty<?>[] kPropertyArr = C1649330sue.LIZ;
                    C651402Zh c651402Zh = (C651402Zh) preference.getValue(null, kPropertyArr[30]);
                    String str2 = idStr;
                    String str3 = str;
                    str3.toString();
                    c651402Zh.put(str2, str3);
                    preference.setValue(null, kPropertyArr[30], c651402Zh);
                }
                if (this.LJFF()) {
                    Preference preference2 = C1649330sue.LJJIJ;
                    KProperty<?>[] kPropertyArr2 = C1649330sue.LIZ;
                    C651402Zh c651402Zh2 = (C651402Zh) preference2.getValue(null, kPropertyArr2[31]);
                    c651402Zh2.put(anchorId, str);
                    preference2.setValue(null, kPropertyArr2[31], c651402Zh2);
                }
            }
        }).subscribeOn(Schedulers.io()).subscribe(new LiveEmptyObserver());
    }

    public C1647180srB(InterfaceC1642330sjM roomDataService, GiftReceiverRepoService giftReceiverRepoService, C1647370srU allMicService, GiftLogService logService) {
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        Intrinsics.checkNotNullParameter(giftReceiverRepoService, "giftReceiverRepoService");
        Intrinsics.checkNotNullParameter(allMicService, "allMicService");
        Intrinsics.checkNotNullParameter(logService, "logService");
        this.a = roomDataService;
        this.b = giftReceiverRepoService;
        this.c = allMicService;
        this.d = logService;
    }
}
