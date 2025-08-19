package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.gift.model.GiftPanelUserExtraInfo;
import com.bytedance.android.livesdk.gift.model.NewGroupMemberInfo;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftMVICarnivalDataStore;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.receiver.ChangeReceiverSource;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.receiver.GiftReceiverRepoService;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.receiver.GiftReceiverSwitchHelper;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ChangeReceiver;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.UpdateCurrentReceiverList;
import com.bytedance.android.livesdk.gift.platform.core.model.ReceiverType;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftScope;
import io.reactivex.subjects.BehaviorSubject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0suW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1649250suW implements C07VH, InterfaceC1647360srT {
    public final C1645850sp2 a;
    public final C1647180srB b;
    public final GiftReceiverRepoService c;
    public final C1647460srd d;
    public final InterfaceC1642330sjM e;
    public final GiftScope f;
    public final GiftMVICarnivalDataStore g;
    public IBaseUser h;
    public ReceiverType i;
    public final Map<String, String> j;
    public List<C1647260srJ> k;
    public final BehaviorSubject<C1649290sua> l;

    /* renamed from: m, reason: collision with root package name */
    public final BehaviorSubject<C1649280suZ> f3541m;

    public final IBaseUser LIZJ() {
        return this.h;
    }

    public final ReceiverType LJFF() {
        return this.i;
    }

    @Override // X.C07VH
    public final void onStop() {
        GiftReceiverRepoService giftReceiverRepoService = this.c;
        giftReceiverRepoService.getClass();
        ((ArrayList) giftReceiverRepoService.n).remove(this);
    }

    public final int LIZLLL() {
        Iterator<C1647260srJ> it = this.k.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (!Intrinsics.areEqual(it.next().LIZ.getIdString(), this.h.getIdString())) {
                i++;
            } else {
                return i;
            }
        }
        return -1;
    }

    public final void LJII() {
        if (this.b.LJIIIIZZ() != null) {
            Map<String, String> map = this.j;
            C1647180srB c1647180srB = this.b;
            c1647180srB.getClass();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("to_user_st", "memory");
            if (c1647180srB.LJFF()) {
                linkedHashMap.put("group_live_to_user_st", "memory");
            }
            map.putAll(linkedHashMap);
            return;
        }
        this.j.putAll(this.a.e);
    }

    @Override // X.C07VH
    public final void onStart() {
        this.c.LJIJI();
        IBaseUser iBaseUserLJIIIIZZ = this.b.LJIIIIZZ();
        if (iBaseUserLJIIIIZZ == null) {
            iBaseUserLJIIIIZZ = this.a.LIZIZ();
        }
        LJIIIZ(iBaseUserLJIIIIZZ);
        LJIIIIZZ(this.c.LJIIZILJ(this.h));
        GiftReceiverRepoService giftReceiverRepoService = this.c;
        giftReceiverRepoService.getClass();
        ((ArrayList) giftReceiverRepoService.n).add(this);
        BehaviorSubject<C1649280suZ> behaviorSubject = this.f3541m;
        C1649280suZ c1649280suZ = new C1649280suZ();
        c1649280suZ.LIZ(this.h);
        c1649280suZ.LIZIZ(Integer.valueOf(this.i.getValue()));
        behaviorSubject.onNext(c1649280suZ);
        LJII();
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0041, code lost:
    
        r4.add(0, new X.C1647260srJ(r7.h, null));
        r2 = 0;
     */
    @Override // X.InterfaceC1647360srT
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ() {
        /*
            r7 = this;
            boolean r0 = com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.receiver.GiftReceiverSwitchHelper.LIZ()
            if (r0 != 0) goto L7
            return
        L7:
            com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.receiver.GiftReceiverRepoService r0 = r7.c
            java.util.List r0 = r0.LJIILLIIL()
            java.util.List r4 = kotlin.collections.CollectionsKt.toMutableList(r0)
            java.util.List<X.0srJ> r0 = r7.k
            boolean r0 = X.C1647230srG.LIZ(r0, r4)
            if (r0 != 0) goto L1a
            return
        L1a:
            java.util.Iterator r6 = r4.iterator()
            r3 = 0
            r2 = 0
        L20:
            boolean r0 = r6.hasNext()
            r5 = -1
            if (r0 == 0) goto L41
            java.lang.Object r0 = r6.next()
            X.0srJ r0 = (X.C1647260srJ) r0
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r0.LIZ
            java.lang.String r1 = r0.getIdString()
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r7.h
            java.lang.String r0 = r0.getIdString()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L8a
            if (r2 != r5) goto L4d
        L41:
            X.0srJ r2 = new X.0srJ
            com.bytedance.android.live.base.model.user.IBaseUser r1 = r7.h
            r0 = 0
            r2.<init>(r1, r0)
            r4.add(r3, r2)
            r2 = 0
        L4d:
            int r0 = r7.LIZLLL()
            if (r2 == r0) goto L6a
            java.lang.Object r2 = r4.remove(r2)
            int r1 = r7.LIZLLL()
            int r0 = r4.size()
            if (r1 >= r0) goto L86
            int r0 = r7.LIZLLL()
            if (r0 != r5) goto L7e
            r4.add(r3, r2)
        L6a:
            r7.LJIIIIZZ(r4)
            X.0sjz r2 = X.C1641900sif.LIZLLL()
            if (r2 == 0) goto L7d
            com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.UpdateCurrentReceiverList r1 = new com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.UpdateCurrentReceiverList
            java.util.List<X.0srJ> r0 = r7.k
            r1.<init>(r0, r3)
            r2.LIZ(r1)
        L7d:
            return
        L7e:
            int r0 = r7.LIZLLL()
            r4.add(r0, r2)
            goto L6a
        L86:
            r4.add(r2)
            goto L6a
        L8a:
            int r2 = r2 + 1
            goto L20
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1649250suW.LIZ():void");
    }

    public final void LJIIIIZZ(List<C1647260srJ> list) {
        String str;
        List<String> urls;
        boolean zLIZ = C1647230srG.LIZ(this.k, list);
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.k = list;
        if (zLIZ) {
            BehaviorSubject<C1649290sua> behaviorSubject = this.l;
            C1649290sua c1649290sua = new C1649290sua();
            List<C1647260srJ> list2 = this.k;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
            for (C1647260srJ c1647260srJ : list2) {
                C1649270suY c1649270suY = new C1649270suY();
                c1649270suY.LIZJ(c1647260srJ.LIZ.getUserId());
                c1649270suY.LIZLLL(c1647260srJ.LIZ.getRealNickName());
                IImageModel avatarThumb = c1647260srJ.LIZ.getAvatarThumb();
                GiftPanelUserExtraInfo giftPanelUserExtraInfo = null;
                if (avatarThumb != null && (urls = avatarThumb.getUrls()) != null) {
                    str = (String) CollectionsKt___CollectionsKt.getOrNull(urls, 0);
                } else {
                    str = null;
                }
                c1649270suY.LIZ(str);
                NewGroupMemberInfo newGroupMemberInfo = c1647260srJ.LIZIZ;
                if (newGroupMemberInfo != null) {
                    giftPanelUserExtraInfo = newGroupMemberInfo.d;
                }
                c1649270suY.LIZIZ(giftPanelUserExtraInfo);
                arrayList.add(c1649270suY);
            }
            c1649290sua.LIZIZ(arrayList);
            behaviorSubject.onNext(c1649290sua);
        }
    }

    public final void LJIIIZ(IBaseUser value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.h = value;
        Iterator it = ((ArrayList) this.d.e).iterator();
        while (it.hasNext()) {
            ((InterfaceC1648860stt) it.next()).LJFF();
        }
        Iterator it2 = ((ArrayList) this.d.e).iterator();
        while (it2.hasNext()) {
            ((InterfaceC1648860stt) it2.next()).LJFF();
        }
        this.i = this.b.LJII(this.h);
        BehaviorSubject<C1649280suZ> behaviorSubject = this.f3541m;
        C1649280suZ c1649280suZ = new C1649280suZ();
        c1649280suZ.LIZ(this.h);
        c1649280suZ.LIZIZ(Integer.valueOf(this.i.getValue()));
        behaviorSubject.onNext(c1649280suZ);
    }

    public final void LIZIZ(IBaseUser user, ChangeReceiverSource changeReceiverSource) {
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(changeReceiverSource, "changeReceiverSource");
        IBaseUser iBaseUser = this.h;
        LJIIIZ(user);
        LJII();
        C1642720sjz c1642720sjzLIZLLL = C1641900sif.LIZLLL();
        if (c1642720sjzLIZLLL != null) {
            c1642720sjzLIZLLL.LIZ(new ChangeReceiver(user, iBaseUser));
        }
        if (changeReceiverSource == ChangeReceiverSource.ReceiverPanel && GiftReceiverSwitchHelper.LIZ()) {
            LJIIIIZZ(this.c.LJIIZILJ(this.h));
            C1642720sjz c1642720sjzLIZLLL2 = C1641900sif.LIZLLL();
            if (c1642720sjzLIZLLL2 != null) {
                c1642720sjzLIZLLL2.LIZ(new UpdateCurrentReceiverList(this.k, true));
            }
        }
        GiftMVICarnivalDataStore giftMVICarnivalDataStore = this.g;
        IBaseUser currentReceiver = this.h;
        giftMVICarnivalDataStore.getClass();
        Intrinsics.checkNotNullParameter(currentReceiver, "currentReceiver");
        giftMVICarnivalDataStore.f.onNext(C1579790r6U.LIZ(giftMVICarnivalDataStore.e.getGiftPanelTopBar()));
    }

    public C1649250suW(C1645850sp2 recommendReceiverService, C1647180srB selectReceiverService, GiftReceiverRepoService giftReceiverRepoService, C1647370srU giftAllMicService, C1647460srd internalScopeService, InterfaceC1642330sjM roomDataService, GiftScope scope, GiftMVICarnivalDataStore carnivalDataStore) {
        Intrinsics.checkNotNullParameter(recommendReceiverService, "recommendReceiverService");
        Intrinsics.checkNotNullParameter(selectReceiverService, "selectReceiverService");
        Intrinsics.checkNotNullParameter(giftReceiverRepoService, "giftReceiverRepoService");
        Intrinsics.checkNotNullParameter(giftAllMicService, "giftAllMicService");
        Intrinsics.checkNotNullParameter(internalScopeService, "internalScopeService");
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(carnivalDataStore, "carnivalDataStore");
        this.a = recommendReceiverService;
        this.b = selectReceiverService;
        this.c = giftReceiverRepoService;
        this.d = internalScopeService;
        this.e = roomDataService;
        this.f = scope;
        this.g = carnivalDataStore;
        IBaseUser owner = roomDataService.getRoom().getOwner();
        this.h = owner == null ? (IBaseUser) C21248617yr.LIZLLL(IBaseUser.class) : owner;
        this.i = ReceiverType.Anchor;
        this.j = new LinkedHashMap();
        this.k = new ArrayList();
        BehaviorSubject<C1649290sua> behaviorSubjectCreate = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate, "create(...)");
        this.l = behaviorSubjectCreate;
        BehaviorSubject<C1649280suZ> behaviorSubjectCreate2 = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate2, "create(...)");
        this.f3541m = behaviorSubjectCreate2;
    }
}
