package com.bytedance.android.live.livepkaudience.base;

import X.AbstractC19783912Ly;
import X.C04YG;
import X.C0ATB;
import X.C0AZ7;
import X.C0AZ8;
import X.C0AZA;
import X.C0C58;
import X.C0CIQ;
import X.C1637570sbg;
import X.C21080117Um;
import X.C2572309vq;
import X.C267220ASn;
import X.C273610AhA;
import X.C280530AsK;
import X.C941030aUE;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import X.InterfaceC317180COr;
import Y.AConsumerS93S0100000_5;
import android.text.TextUtils;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.anchorlink.network.LinkCrossRoomApi;
import com.bytedance.android.live.api.KtExtFunsKt;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxCompatKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.liveinteract.multianchor.model.AnchorLinkUser;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.liveinteract.plantform.model.LinkPlayerInfo;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.config.LIST_USER_VERSION_CONFIG;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.linker.CityEffect;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerEnterContent;
import com.bytedance.common.utility.Lists;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS357S0000000_5;
import kotlin.jvm.internal.ALambdaS2S0110100_5;
import kotlin.jvm.internal.ALambdaS34S0100100_5;
import kotlin.jvm.internal.ALambdaS7S0101100_5;
import kotlin.jvm.internal.ALambdaS889S0100000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class LinkPkUserInfoCenter implements InterfaceC317180COr, OnMessageListener {
    public final DataCenter a;
    public final String b;
    public final int c;
    public final CopyOnWriteArrayList<LinkPlayerInfo> d;
    public final CopyOnWriteArrayList<LinkPlayerInfo> e;
    public final CopyOnWriteArrayList<LinkPlayerInfo> f;
    public final CopyOnWriteArrayList<LinkPlayerInfo> g;
    public final CopyOnWriteArrayList<LinkPlayerInfo> h;
    public final CopyOnWriteArrayList<LinkPlayerInfo> i;
    public final CopyOnWriteArrayList<LinkPlayerInfo> j;
    public final IMessageManager k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f5981m;
    public boolean n;
    public final List<C0AZ8> o;
    public final CompositeDisposable p;
    public final Map<Long, Long> q;
    public final Boolean r;
    public final Set<Integer> s;

    /* renamed from: t, reason: collision with root package name */
    public C0AZ7 f5982t;
    public long u;
    public long v;
    public final C0AZA w;
    public final boolean x;
    public final C0ATB y;
    public boolean z;

    /* JADX WARN: Code restructure failed: missing block: B:100:0x01ca, code lost:
    
        LIZIZ(r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:271:0x05eb, code lost:
    
        LIZIZ(r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:302:0x074b, code lost:
    
        kotlin.jvm.internal.Intrinsics.checkNotNull(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:303:0x0756, code lost:
    
        if (r34.h.size() < r34.c) goto L305;
     */
    /* JADX WARN: Code restructure failed: missing block: B:304:0x0758, code lost:
    
        r34.h.remove(0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:305:0x075e, code lost:
    
        r34.h.add(r4);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0127  */
    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMessage(com.ss.ugc.live.sdk.message.data.IMessage r35) {
        /*
            Method dump skipped, instructions count: 2388
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.livepkaudience.base.LinkPkUserInfoCenter.onMessage(com.ss.ugc.live.sdk.message.data.IMessage):void");
    }

    public static String LJIIJ() {
        return ((ILinkServiceExternal) ServiceManager.LJIIJ(ILinkServiceExternal.class)).getMultiDataHolder().LJJJJZ();
    }

    public final int LJIIL() {
        if (this.e.size() > 0) {
            return this.e.size() - 1;
        }
        return 0;
    }

    public final Room LJIILJJIL() {
        InterfaceC1162204Zt<Room> room;
        Room value;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL == null || (room = roomContextLIZLLL.getRoom()) == null || (value = room.getValue()) == null) {
            return new Room();
        }
        return value;
    }

    public final List<LinkPlayerInfo> LJIILLIIL() {
        CopyOnWriteArrayList<LinkPlayerInfo> copyOnWriteArrayList = this.f;
        ArrayList arrayList = new ArrayList();
        Iterator<LinkPlayerInfo> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            LinkPlayerInfo next = it.next();
            CopyOnWriteArrayList<LinkPlayerInfo> copyOnWriteArrayList2 = this.g;
            Intrinsics.checkNotNull(next);
            if (!LJI(copyOnWriteArrayList2, r1)) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    public final void LJFF() {
        ALogger.w(this.b, "attach");
        IMessageManager iMessageManager = this.k;
        if (iMessageManager != null) {
            iMessageManager.addMessageListener(MessageType.LINK_MIC.getIntType(), this);
            this.k.addMessageListener(MessageType.LINKER.getIntType(), this);
            this.k.addMessageListener(MessageType.LINK_MIC_SIGNAL.getIntType(), this);
            this.k.addMessageListener(MessageType.LINKER_CONTRIBUTE_MESSAGE.getIntType(), this);
            this.k.addMessageListener(MessageType.LINK_MIC_POSITION.getIntType(), this);
        }
        this.n = true;
        LJJIJIIJIL("interactiveModeStart", false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x002a, code lost:
    
        r2 = new com.bytedance.android.live.liveinteract.plantform.model.LinkPlayerInfo();
        r2.setInteractId(((com.bytedance.android.live.link.ILinkServiceExternal) com.bytedance.android.live.utility.ServiceManager.LJIIJ(com.bytedance.android.live.link.ILinkServiceExternal.class)).getMultiDataHolder().LJJJLL());
        r1 = new com.bytedance.android.live.base.model.user.User();
        r1.setIdStr(LJIIJ());
        r2.mUser = r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.bytedance.android.live.liveinteract.plantform.model.LinkPlayerInfo> LJIIIIZZ() {
        /*
            r4 = this;
            java.util.concurrent.CopyOnWriteArrayList<com.bytedance.android.live.liveinteract.plantform.model.LinkPlayerInfo> r0 = r4.e
            java.util.Iterator r3 = r0.iterator()
        L6:
            boolean r0 = r3.hasNext()
            r1 = 0
            if (r0 == 0) goto L2a
            java.lang.Object r2 = r3.next()
            r0 = r2
            com.bytedance.android.live.liveinteract.plantform.model.LinkPlayerInfo r0 = (com.bytedance.android.live.liveinteract.plantform.model.LinkPlayerInfo) r0
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r0.getUser()
            if (r0 == 0) goto L1e
            java.lang.String r1 = r0.getIdString()
        L1e:
            java.lang.String r0 = LJIIJ()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L6
            if (r2 != 0) goto L50
        L2a:
            com.bytedance.android.live.liveinteract.plantform.model.LinkPlayerInfo r2 = new com.bytedance.android.live.liveinteract.plantform.model.LinkPlayerInfo
            r2.<init>()
            java.lang.Class<com.bytedance.android.live.link.ILinkServiceExternal> r0 = com.bytedance.android.live.link.ILinkServiceExternal.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.LJIIJ(r0)
            com.bytedance.android.live.link.ILinkServiceExternal r0 = (com.bytedance.android.live.link.ILinkServiceExternal) r0
            X.0CNd r0 = r0.getMultiDataHolder()
            java.lang.String r0 = r0.LJJJLL()
            r2.setInteractId(r0)
            com.bytedance.android.live.base.model.user.User r1 = new com.bytedance.android.live.base.model.user.User
            r1.<init>()
            java.lang.String r0 = LJIIJ()
            r1.setIdStr(r0)
            r2.mUser = r1
        L50:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.concurrent.CopyOnWriteArrayList<com.bytedance.android.live.liveinteract.plantform.model.LinkPlayerInfo> r0 = r4.d
            r1.addAll(r0)
            r1.add(r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.livepkaudience.base.LinkPkUserInfoCenter.LJIIIIZZ():java.util.List");
    }

    public final void LJII() {
        ALogger.w(this.b, "detach");
        if (this.r.booleanValue() && C273610AhA.LIZ.getValue().booleanValue()) {
            String str = this.b;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("detach  guestOnlineCount = ");
            sb.append(LJIIL());
            sb.append(", mGuestOnlineUserList = ");
            sb.append(this.e);
            sb.append(", mOnlineUserList = ");
            sb.append(this.d);
            sb.append(", guestAnchorId = ");
            sb.append(LJIIJ());
            sb.append(", mRoom.ownerUserId = ");
            sb.append(LJIILJJIL().getOwnerUserIdString());
            sb.append(", ");
            ALogger.w(str, StringBuilderCache.release(sb));
        }
        this.n = false;
        this.p.clear();
        this.d.clear();
        this.e.clear();
        this.h.clear();
        this.i.clear();
        ((ArrayList) this.o).clear();
        ((HashMap) this.q).clear();
        IMessageManager iMessageManager = this.k;
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(this);
        }
    }

    public final Pair<List<LinkPlayerInfo>, List<LinkPlayerInfo>> LJIIIZ() {
        String idString;
        String idString2;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        CopyOnWriteArrayList<LinkPlayerInfo> copyOnWriteArrayList = this.d;
        if (!copyOnWriteArrayList.isEmpty()) {
            Iterator<LinkPlayerInfo> it = copyOnWriteArrayList.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                LinkPlayerInfo next = it.next();
                IBaseUser user = next.getUser();
                if (user != null && (idString2 = user.getIdString()) != null && C280530AsK.LIZIZ(idString2) && LJJIII(idString2)) {
                    Intrinsics.checkNotNull(next);
                    arrayList.add(next);
                }
            }
        }
        CopyOnWriteArrayList<LinkPlayerInfo> copyOnWriteArrayList2 = this.e;
        if (!copyOnWriteArrayList2.isEmpty()) {
            Iterator<LinkPlayerInfo> it2 = copyOnWriteArrayList2.iterator();
            Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
            while (it2.hasNext()) {
                LinkPlayerInfo next2 = it2.next();
                IBaseUser user2 = next2.getUser();
                if (user2 != null && (idString = user2.getIdString()) != null && C280530AsK.LIZIZ(idString) && !Intrinsics.areEqual(idString, LJIIJ()) && LJJ(idString)) {
                    Intrinsics.checkNotNull(next2);
                    arrayList2.add(next2);
                }
            }
        }
        return new Pair<>(arrayList, arrayList2);
    }

    public final void LJJIIJ() {
        C0CIQ c0ciq = new C0CIQ();
        c0ciq.LJIIIIZZ = 100101;
        String currentUserIdStr = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr();
        currentUserIdStr.toString();
        c0ciq.LJ = currentUserIdStr;
        c0ciq.LJI = C0C58.LJIIL().LJFF;
        c0ciq.LIZIZ = "0";
        c0ciq.LIZJ = "0";
        c0ciq.LIZLLL = "0";
        String str = this.b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendSignalV1 onEnterBackground ");
        sb.append(C0C58.LJIIL().LJFF);
        sb.append(' ');
        sb.append("");
        ALogger.w(str, StringBuilderCache.release(sb));
        this.p.add(((LinkApi) LiveClient.get().getService(LinkApi.class)).sendSignalV1(LJIILJJIL().getId(), GsonProtectorUtils.toJson(GsonHelper.get(), c0ciq), null, null, "").subscribeOn(Schedulers.io()).subscribe(new AConsumerS93S0100000_5((Function1) AFLambdaS357S0000000_5.get$arr$(29), 9), new AConsumerS93S0100000_5((Function1) new ALambdaS889S0100000_5(this, 69), 9)));
    }

    public final void LJJIIJZLJL() {
        C0CIQ c0ciq = new C0CIQ();
        c0ciq.LJIIIIZZ = 100102;
        String currentUserIdStr = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr();
        currentUserIdStr.toString();
        c0ciq.LJ = currentUserIdStr;
        c0ciq.LJI = C0C58.LJIIL().LJFF;
        c0ciq.LIZIZ = "0";
        c0ciq.LIZJ = "0";
        c0ciq.LIZLLL = "0";
        String str = this.b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendSignalV1 onEnterForeground ");
        sb.append(C0C58.LJIIL().LJFF);
        sb.append(' ');
        sb.append("");
        ALogger.w(str, StringBuilderCache.release(sb));
        CompositeDisposable compositeDisposable = this.p;
        Observable<AbstractC19783912Ly> observable = ((LinkApi) LiveClient.get().getService(LinkApi.class)).sendSignalV1(LJIILJJIL().getId(), GsonProtectorUtils.toJson(GsonHelper.get(), c0ciq), null, null, "").toObservable();
        Intrinsics.checkNotNullExpressionValue(observable, "toObservable(...)");
        compositeDisposable.add(RxCompatKt.LIZJ(observable, new C21080117Um(5, PageSessionHandleDelay.DEFAULT)).subscribeOn(Schedulers.io()).subscribe(new AConsumerS93S0100000_5((Function1) AFLambdaS357S0000000_5.get$arr$(30), 9), new AConsumerS93S0100000_5((Function1) new ALambdaS889S0100000_5(this, 70), 9)));
    }

    @Override // X.InterfaceC317180COr
    public final int LIZJ() {
        String idString;
        IBaseUser user;
        int i = 0;
        if (Lists.isEmpty(this.d)) {
            return 0;
        }
        Iterator<LinkPlayerInfo> it = this.d.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        String strRelease = "";
        while (it.hasNext()) {
            LinkPlayerInfo next = it.next();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strRelease);
            if (next == null || (user = next.getUser()) == null || (idString = user.getIdString()) == null) {
                idString = "null";
            }
            sb.append(idString);
            sb.append(' ');
            strRelease = StringBuilderCache.release(sb);
            String idString2 = null;
            if (next != null) {
                IBaseUser user2 = next.getUser();
                if (user2 != null) {
                    idString2 = user2.getIdString();
                }
                if (!Intrinsics.areEqual(idString2, LJIILJJIL().getOwnerUserIdString())) {
                    i++;
                }
                if (next.getUser() == null) {
                }
            }
            String str = this.b;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("user null getOnLineCount count=");
            sb2.append(i);
            sb2.append(", guestOnlineCount = ");
            sb2.append(LJIIL());
            sb2.append(", info=");
            sb2.append(next);
            ALogger.w(str, StringBuilderCache.release(sb2));
        }
        int iLJIIL = i - LJIIL();
        if (this.r.booleanValue() && C273610AhA.LIZ.getValue().booleanValue() && iLJIIL > 0) {
            String str2 = this.b;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("getOnLineCount count=");
            sb3.append(i);
            sb3.append(", guestOnlineCount = ");
            sb3.append(LJIIL());
            sb3.append(", mGuestOnlineUserList = ");
            sb3.append(this.e);
            sb3.append(", mOnlineUserList = ");
            sb3.append(this.d);
            sb3.append(", guestAnchorId = ");
            sb3.append(LJIIJ());
            sb3.append(", mRoom.ownerUserId = ");
            sb3.append(LJIILJJIL().getOwnerUserIdString());
            sb3.append(", checkUserIdStr = ");
            sb3.append(strRelease);
            ALogger.w(str2, StringBuilderCache.release(sb3));
        }
        return iLJIIL;
    }

    public final void LIZ(C0AZ8 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (((ArrayList) this.o).contains(callback)) {
            return;
        }
        ((ArrayList) this.o).add(callback);
    }

    public final void LIZIZ(LinkPlayerInfo linkPlayerInfo) {
        if (this.i.size() >= 3) {
            this.i.remove(0);
        }
        this.i.add(linkPlayerInfo);
    }

    public final String LJIILIIL(String userId) {
        String interactId;
        Intrinsics.checkNotNullParameter(userId, "userId");
        LinkPlayerInfo guestInfo = getGuestInfo(userId, "");
        if (guestInfo == null || guestInfo.getUser() == null || (interactId = guestInfo.getInteractId()) == null) {
            return "";
        }
        return interactId;
    }

    public final String LJIJ(String str) {
        IBaseUser user;
        String idString;
        LinkPlayerInfo guestInfo = getGuestInfo("0", str);
        if (guestInfo == null || guestInfo.getUser() == null || (user = guestInfo.getUser()) == null || (idString = user.getIdString()) == null) {
            return "0";
        }
        return idString;
    }

    public final void LJJIJL(C0AZ8 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!((ArrayList) this.o).contains(callback)) {
            return;
        }
        ((ArrayList) this.o).remove(callback);
    }

    @Override // X.InterfaceC317180COr
    public final boolean LJ(String userId) {
        String idString;
        LinkPlayerInfo next;
        Intrinsics.checkNotNullParameter(userId, "userId");
        Iterator<LinkPlayerInfo> it = this.d.iterator();
        do {
            idString = null;
            if (it.hasNext()) {
                next = it.next();
                IBaseUser user = next.getUser();
                if (user != null) {
                    idString = user.getIdString();
                }
            } else {
                return false;
            }
        } while (!Intrinsics.areEqual(idString, userId));
        if (next != null) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC317180COr
    public final int LIZLLL(String userId) {
        LinkPlayerInfo linkPlayerInfo;
        LinkPlayerInfo next;
        String idString;
        String idString2;
        Intrinsics.checkNotNullParameter(userId, "userId");
        Iterator<LinkPlayerInfo> it = this.d.iterator();
        while (true) {
            linkPlayerInfo = null;
            if (it.hasNext()) {
                next = it.next();
                IBaseUser user = next.getUser();
                if (user != null) {
                    idString2 = user.getIdString();
                } else {
                    idString2 = null;
                }
                if (Intrinsics.areEqual(idString2, userId)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        LinkPlayerInfo linkPlayerInfo2 = next;
        if (linkPlayerInfo2 == null) {
            Iterator<LinkPlayerInfo> it2 = this.e.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                LinkPlayerInfo next2 = it2.next();
                IBaseUser user2 = next2.getUser();
                if (user2 != null) {
                    idString = user2.getIdString();
                } else {
                    idString = null;
                }
                if (Intrinsics.areEqual(idString, userId)) {
                    linkPlayerInfo = next2;
                    break;
                }
            }
            linkPlayerInfo2 = linkPlayerInfo;
            if (linkPlayerInfo2 == null) {
                return -1;
            }
        }
        return linkPlayerInfo2.userPosition;
    }

    public final int LJIJI(String str) {
        LinkPlayerInfo linkPlayerInfo;
        LinkPlayerInfo next;
        Iterator<LinkPlayerInfo> it = this.d.iterator();
        while (true) {
            linkPlayerInfo = null;
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(next.getInteractId(), str)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        LinkPlayerInfo linkPlayerInfo2 = next;
        if (linkPlayerInfo2 == null) {
            Iterator<LinkPlayerInfo> it2 = this.e.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                LinkPlayerInfo next2 = it2.next();
                if (Intrinsics.areEqual(next2.getInteractId(), str)) {
                    linkPlayerInfo = next2;
                    break;
                }
            }
            linkPlayerInfo2 = linkPlayerInfo;
            if (linkPlayerInfo2 == null) {
                return -1;
            }
        }
        return linkPlayerInfo2.userPosition;
    }

    public final boolean LJJII(String str) {
        String interactId;
        String interactId2;
        String idString;
        Iterator<LinkPlayerInfo> it = this.e.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        do {
            interactId = null;
            if (it.hasNext()) {
                LinkPlayerInfo next = it.next();
                if (next != null) {
                    interactId = next.getInteractId();
                }
            } else {
                Iterator<LinkPlayerInfo> it2 = this.d.iterator();
                Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                while (it2.hasNext()) {
                    LinkPlayerInfo next2 = it2.next();
                    if (next2 != null) {
                        interactId2 = next2.getInteractId();
                    } else {
                        interactId2 = null;
                    }
                    if (Intrinsics.areEqual(interactId2, str) && next2.getUser() != null) {
                        IBaseUser user = next2.getUser();
                        if (user != null) {
                            idString = user.getIdString();
                        } else {
                            idString = null;
                        }
                        if (!Intrinsics.areEqual(idString, LJIILJJIL().getOwnerUserIdString())) {
                            return true;
                        }
                    }
                }
                return false;
            }
        } while (!Intrinsics.areEqual(interactId, str));
        return false;
    }

    public final boolean LJJIII(String str) {
        String idString;
        String idString2;
        String idString3;
        Iterator<LinkPlayerInfo> it = this.e.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        do {
            idString = null;
            if (it.hasNext()) {
                IBaseUser user = it.next().getUser();
                if (user != null) {
                    idString = user.getIdString();
                }
            } else {
                Iterator<LinkPlayerInfo> it2 = this.d.iterator();
                Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                while (it2.hasNext()) {
                    LinkPlayerInfo next = it2.next();
                    IBaseUser user2 = next.getUser();
                    if (user2 != null) {
                        idString2 = user2.getIdString();
                    } else {
                        idString2 = null;
                    }
                    if (Intrinsics.areEqual(idString2, str) && next.getUser() != null) {
                        IBaseUser user3 = next.getUser();
                        if (user3 != null) {
                            idString3 = user3.getIdString();
                        } else {
                            idString3 = null;
                        }
                        if (!Intrinsics.areEqual(idString3, LJIILJJIL().getOwnerUserIdString())) {
                            return true;
                        }
                    }
                }
                return false;
            }
        } while (!Intrinsics.areEqual(idString, str));
        return false;
    }

    public final void LJJIJIIJI(long j) {
        if (!this.f5981m && j != 0 && !this.r.booleanValue()) {
            this.f5981m = true;
            long jCurrentTimeMillis = System.currentTimeMillis();
            Single<C941030aUE<C2572309vq>> linkAnchorList = ((LinkCrossRoomApi) LiveClient.get().getService(LinkCrossRoomApi.class)).getLinkAnchorList(j, 2, 0L, -1L, 1, !this.r.booleanValue(), "audience_enter_room", LJIILJJIL().getId());
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            this.p.add(linkAnchorList.compose(new C945080aal()).subscribe(new AConsumerS93S0100000_5((Function1) new ALambdaS7S0101100_5(this, 2, jCurrentTimeMillis, 2), 9), new AConsumerS93S0100000_5((Function1) new ALambdaS889S0100000_5(this, 71), 9)));
        }
    }

    public LinkPkUserInfoCenter(DataCenter mDataCenter) {
        Intrinsics.checkNotNullParameter(mDataCenter, "mDataCenter");
        this.a = mDataCenter;
        this.b = "ttlive_link_list_pk";
        this.c = 6;
        this.d = new CopyOnWriteArrayList<>();
        this.e = new CopyOnWriteArrayList<>();
        new CopyOnWriteArrayList();
        this.f = new CopyOnWriteArrayList<>();
        this.g = new CopyOnWriteArrayList<>();
        this.h = new CopyOnWriteArrayList<>();
        this.i = new CopyOnWriteArrayList<>();
        this.j = new CopyOnWriteArrayList<>();
        this.k = (IMessageManager) mDataCenter.get("data_message_manager");
        this.o = new ArrayList();
        this.p = new CompositeDisposable();
        this.q = new HashMap();
        this.r = (Boolean) mDataCenter.get("data_is_anchor", (String) Boolean.FALSE);
        this.s = SetsKt__SetsKt.setOf((Object[]) new Integer[]{4, 8});
        C0AZA value = LIST_USER_VERSION_CONFIG.INSTANCE.getValue();
        this.w = value;
        this.x = value.LIZ;
        this.y = new C0ATB();
    }

    public final User LJIIZILJ(String userId) {
        String idString;
        IBaseUser user;
        String idString2;
        IBaseUser user2;
        IBaseUser user3;
        String idString3;
        IBaseUser user4;
        IBaseUser user5;
        String idString4;
        IBaseUser user6;
        IBaseUser user7;
        Intrinsics.checkNotNullParameter(userId, "userId");
        Iterator<LinkPlayerInfo> it = this.d.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            LinkPlayerInfo next = it.next();
            if (next != null && (user7 = next.getUser()) != null) {
                idString4 = user7.getIdString();
            } else {
                idString4 = null;
            }
            if (Intrinsics.areEqual(idString4, userId)) {
                if (next == null || (user6 = next.getUser()) == null) {
                    return null;
                }
                return (User) ModelXCastToKt.toModel(user6);
            }
        }
        Iterator<LinkPlayerInfo> it2 = this.f.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            LinkPlayerInfo next2 = it2.next();
            if (next2 != null && (user5 = next2.getUser()) != null) {
                idString3 = user5.getIdString();
            } else {
                idString3 = null;
            }
            if (Intrinsics.areEqual(idString3, userId)) {
                if (next2 == null || (user4 = next2.getUser()) == null) {
                    return null;
                }
                return (User) ModelXCastToKt.toModel(user4);
            }
        }
        Iterator<LinkPlayerInfo> it3 = this.h.iterator();
        Intrinsics.checkNotNullExpressionValue(it3, "iterator(...)");
        while (it3.hasNext()) {
            LinkPlayerInfo next3 = it3.next();
            if (next3 != null && (user3 = next3.getUser()) != null) {
                idString2 = user3.getIdString();
            } else {
                idString2 = null;
            }
            if (Intrinsics.areEqual(idString2, userId)) {
                if (next3 == null || (user2 = next3.getUser()) == null) {
                    return null;
                }
                return (User) ModelXCastToKt.toModel(user2);
            }
        }
        Iterator<LinkPlayerInfo> it4 = this.j.iterator();
        Intrinsics.checkNotNullExpressionValue(it4, "iterator(...)");
        while (it4.hasNext()) {
            LinkPlayerInfo next4 = it4.next();
            if (next4 != null && (user = next4.getUser()) != null) {
                idString = user.getIdString();
            } else {
                idString = null;
            }
            if (Intrinsics.areEqual(idString, userId)) {
                IBaseUser user8 = next4.getUser();
                if (user8 == null) {
                    return null;
                }
                return (User) ModelXCastToKt.toModel(user8);
            }
        }
        return null;
    }

    public final User LJIJJ(String str) {
        String interactId;
        IBaseUser user;
        String interactId2;
        IBaseUser user2;
        String interactId3;
        IBaseUser user3;
        Iterator<LinkPlayerInfo> it = this.d.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            LinkPlayerInfo next = it.next();
            if (next != null) {
                interactId3 = next.getInteractId();
            } else {
                interactId3 = null;
            }
            if (Intrinsics.areEqual(interactId3, str)) {
                if (next == null || (user3 = next.getUser()) == null) {
                    return null;
                }
                return (User) ModelXCastToKt.toModel(user3);
            }
        }
        Iterator<LinkPlayerInfo> it2 = this.e.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            LinkPlayerInfo next2 = it2.next();
            if (next2 != null) {
                interactId2 = next2.getInteractId();
            } else {
                interactId2 = null;
            }
            if (Intrinsics.areEqual(interactId2, str)) {
                if (next2 == null || (user2 = next2.getUser()) == null) {
                    return null;
                }
                return (User) ModelXCastToKt.toModel(user2);
            }
        }
        Iterator<LinkPlayerInfo> it3 = this.f.iterator();
        Intrinsics.checkNotNullExpressionValue(it3, "iterator(...)");
        while (it3.hasNext()) {
            LinkPlayerInfo next3 = it3.next();
            if (next3 != null) {
                interactId = next3.getInteractId();
            } else {
                interactId = null;
            }
            if (Intrinsics.areEqual(interactId, str)) {
                if (next3 == null || (user = next3.getUser()) == null) {
                    return null;
                }
                return (User) ModelXCastToKt.toModel(user);
            }
        }
        return null;
    }

    public final boolean LJIJJLI(String str) {
        String interactId;
        IBaseUser user;
        String interactId2;
        String idString;
        String interactId3;
        Iterator<LinkPlayerInfo> it = this.e.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (true) {
            String idString2 = null;
            if (it.hasNext()) {
                LinkPlayerInfo next = it.next();
                if (next != null) {
                    interactId3 = next.getInteractId();
                } else {
                    interactId3 = null;
                }
                if (Intrinsics.areEqual(interactId3, str)) {
                    IBaseUser user2 = next.getUser();
                    if (user2 != null) {
                        idString2 = user2.getIdString();
                    }
                    if (!Intrinsics.areEqual(idString2, LJIIJ())) {
                        return true;
                    }
                }
            } else {
                Iterator<LinkPlayerInfo> it2 = this.i.iterator();
                Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                while (it2.hasNext()) {
                    LinkPlayerInfo next2 = it2.next();
                    if (next2 != null) {
                        interactId2 = next2.getInteractId();
                    } else {
                        interactId2 = null;
                    }
                    if (Intrinsics.areEqual(interactId2, str)) {
                        IBaseUser user3 = next2.getUser();
                        if (user3 != null) {
                            idString = user3.getIdString();
                        } else {
                            idString = null;
                        }
                        if (!Intrinsics.areEqual(idString, LJIIJ())) {
                            return true;
                        }
                    }
                }
                Iterator<LinkPlayerInfo> it3 = this.h.iterator();
                Intrinsics.checkNotNullExpressionValue(it3, "iterator(...)");
                while (it3.hasNext()) {
                    LinkPlayerInfo next3 = it3.next();
                    if (next3 != null) {
                        interactId = next3.getInteractId();
                    } else {
                        interactId = null;
                    }
                    if (Intrinsics.areEqual(interactId, str) && ((user = next3.getUser()) == null || user.getLiveRoomId() != LJIILJJIL().getId())) {
                        return true;
                    }
                }
                return false;
            }
        }
    }

    public final boolean LJIL(String str) {
        String interactId;
        String idString;
        String interactId2;
        String idString2;
        String interactId3;
        Iterator<LinkPlayerInfo> it = this.e.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (true) {
            String idString3 = null;
            if (it.hasNext()) {
                LinkPlayerInfo next = it.next();
                if (next != null) {
                    interactId3 = next.getInteractId();
                } else {
                    interactId3 = null;
                }
                if (Intrinsics.areEqual(interactId3, str)) {
                    IBaseUser user = next.getUser();
                    if (user != null) {
                        idString3 = user.getIdString();
                    }
                    if (!Intrinsics.areEqual(idString3, LJIIJ())) {
                        return true;
                    }
                }
            } else {
                Iterator<LinkPlayerInfo> it2 = this.d.iterator();
                Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                while (it2.hasNext()) {
                    LinkPlayerInfo next2 = it2.next();
                    if (next2 != null) {
                        interactId2 = next2.getInteractId();
                    } else {
                        interactId2 = null;
                    }
                    if (Intrinsics.areEqual(interactId2, str)) {
                        IBaseUser user2 = next2.getUser();
                        if (user2 != null) {
                            idString2 = user2.getIdString();
                        } else {
                            idString2 = null;
                        }
                        if (!Intrinsics.areEqual(idString2, LJIILJJIL().getOwnerUserIdString())) {
                            return false;
                        }
                    }
                }
                Iterator<LinkPlayerInfo> it3 = this.i.iterator();
                Intrinsics.checkNotNullExpressionValue(it3, "iterator(...)");
                while (it3.hasNext()) {
                    LinkPlayerInfo next3 = it3.next();
                    if (next3 != null) {
                        interactId = next3.getInteractId();
                    } else {
                        interactId = null;
                    }
                    if (Intrinsics.areEqual(interactId, str)) {
                        IBaseUser user3 = next3.getUser();
                        if (user3 != null) {
                            idString = user3.getIdString();
                        } else {
                            idString = null;
                        }
                        if (!Intrinsics.areEqual(idString, LJIIJ())) {
                            return true;
                        }
                    }
                }
                return false;
            }
        }
    }

    public final boolean LJJ(String str) {
        String idString;
        String idString2;
        String idString3;
        String idString4;
        String idString5;
        Iterator<LinkPlayerInfo> it = this.e.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (true) {
            String idString6 = null;
            if (it.hasNext()) {
                LinkPlayerInfo next = it.next();
                IBaseUser user = next.getUser();
                if (user != null) {
                    idString5 = user.getIdString();
                } else {
                    idString5 = null;
                }
                if (Intrinsics.areEqual(idString5, str)) {
                    IBaseUser user2 = next.getUser();
                    if (user2 != null) {
                        idString6 = user2.getIdString();
                    }
                    if (!Intrinsics.areEqual(idString6, LJIIJ())) {
                        return true;
                    }
                }
            } else {
                Iterator<LinkPlayerInfo> it2 = this.d.iterator();
                Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                while (it2.hasNext()) {
                    LinkPlayerInfo next2 = it2.next();
                    IBaseUser user3 = next2.getUser();
                    if (user3 != null) {
                        idString3 = user3.getIdString();
                    } else {
                        idString3 = null;
                    }
                    if (Intrinsics.areEqual(idString3, str)) {
                        IBaseUser user4 = next2.getUser();
                        if (user4 != null) {
                            idString4 = user4.getIdString();
                        } else {
                            idString4 = null;
                        }
                        if (!Intrinsics.areEqual(idString4, LJIILJJIL().getOwnerUserIdString())) {
                            return false;
                        }
                    }
                }
                Iterator<LinkPlayerInfo> it3 = this.i.iterator();
                Intrinsics.checkNotNullExpressionValue(it3, "iterator(...)");
                while (it3.hasNext()) {
                    LinkPlayerInfo next3 = it3.next();
                    IBaseUser user5 = next3.getUser();
                    if (user5 != null) {
                        idString = user5.getIdString();
                    } else {
                        idString = null;
                    }
                    if (Intrinsics.areEqual(idString, str)) {
                        IBaseUser user6 = next3.getUser();
                        if (user6 != null) {
                            idString2 = user6.getIdString();
                        } else {
                            idString2 = null;
                        }
                        if (!Intrinsics.areEqual(idString2, LJIIJ())) {
                            return true;
                        }
                    }
                }
                return false;
            }
        }
    }

    public final void LJJIIZI(String str) {
        String idString;
        if (new SSettingKey<Boolean>() { // from class: X.0Ah9
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            Iterator<LinkPlayerInfo> it = this.d.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                LinkPlayerInfo next = it.next();
                if (TextUtils.equals(next.getInteractId(), str)) {
                    if (next != null) {
                        this.d.remove(next);
                    }
                }
            }
            Iterator<LinkPlayerInfo> it2 = this.e.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                LinkPlayerInfo next2 = it2.next();
                LinkPlayerInfo linkPlayerInfo = next2;
                if (TextUtils.equals(linkPlayerInfo.getInteractId(), str)) {
                    IBaseUser user = linkPlayerInfo.getUser();
                    if (user != null) {
                        idString = user.getIdString();
                    } else {
                        idString = null;
                    }
                    if (!Intrinsics.areEqual(idString, LJIIJ())) {
                        if (next2 != null) {
                            this.e.remove(next2);
                        }
                    }
                }
            }
            if (this.r.booleanValue() && C273610AhA.LIZ.getValue().booleanValue()) {
                String str2 = this.b;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onUserLeave  mGuestOnlineUserList = ");
                sb.append(this.e);
                sb.append(", mOnlineUserList = ");
                sb.append(this.d);
                sb.append(", getGuestAnchorId = ");
                sb.append(LJIIJ());
                sb.append(", interactId = ");
                sb.append(str);
                ALogger.w(str2, StringBuilderCache.release(sb));
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x0109, code lost:
    
        LIZIZ(r3);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIJLIJ(java.util.Map<java.lang.Long, ? extends com.bytedance.android.live.liveinteract.plantform.model.RoomLinkerContent> r13) {
        /*
            Method dump skipped, instructions count: 377
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.livepkaudience.base.LinkPkUserInfoCenter.LJJIJLIJ(java.util.Map):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:206:0x04a7, code lost:
    
        LIZIZ(r13);
     */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01f7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJJIIZ(com.bytedance.android.livesdk.message.model.LinkerMessage r23) {
        /*
            Method dump skipped, instructions count: 1477
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.livepkaudience.base.LinkPkUserInfoCenter.LJJIIZ(com.bytedance.android.livesdk.message.model.LinkerMessage):boolean");
    }

    public final boolean LJJIJ(long j, String str) {
        if (!this.x) {
            return false;
        }
        if (j > 0 && j < this.v) {
            return false;
        }
        this.v = j;
        String str2 = this.b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("processOppoSiteListWithVersion ");
        sb.append(str);
        sb.append(" list_version=");
        sb.append(j);
        ALogger.i(str2, StringBuilderCache.release(sb));
        return true;
    }

    public static boolean LJI(List list, LinkPlayerInfo linkPlayerInfo) {
        Long lValueOf;
        String idString;
        String idString2;
        Iterator it = ((CopyOnWriteArrayList) list).iterator();
        while (it.hasNext()) {
            LinkPlayerInfo linkPlayerInfo2 = (LinkPlayerInfo) it.next();
            if (linkPlayerInfo2.getUser() != null) {
                IBaseUser user = linkPlayerInfo2.getUser();
                Long lValueOf2 = null;
                if (user != null && (idString2 = user.getIdString()) != null) {
                    lValueOf = Long.valueOf(KtExtFunsKt.parseLong(idString2));
                } else {
                    lValueOf = null;
                }
                IBaseUser user2 = linkPlayerInfo.getUser();
                if (user2 != null && (idString = user2.getIdString()) != null) {
                    lValueOf2 = Long.valueOf(KtExtFunsKt.parseLong(idString));
                }
                if (Intrinsics.areEqual(lValueOf, lValueOf2)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean LJJI(LinkPlayerInfo linkPlayerInfo, LinkPlayerInfo linkPlayerInfo2) {
        Long lValueOf;
        Long lValueOf2;
        String idString;
        String idString2;
        String idString3;
        if (linkPlayerInfo != null && linkPlayerInfo.getUser() != null && linkPlayerInfo2 != null && linkPlayerInfo2.getUser() != null) {
            if (TextUtils.isEmpty(linkPlayerInfo.getInteractId()) || !TextUtils.equals(linkPlayerInfo.getInteractId(), linkPlayerInfo2.getInteractId())) {
                IBaseUser user = linkPlayerInfo.getUser();
                Long lValueOf3 = null;
                if (user != null && (idString3 = user.getIdString()) != null) {
                    lValueOf = Long.valueOf(KtExtFunsKt.parseLong(idString3));
                } else {
                    lValueOf = null;
                }
                Intrinsics.checkNotNull(lValueOf);
                if (lValueOf.longValue() > 0) {
                    IBaseUser user2 = linkPlayerInfo.getUser();
                    if (user2 != null && (idString2 = user2.getIdString()) != null) {
                        lValueOf2 = Long.valueOf(KtExtFunsKt.parseLong(idString2));
                    } else {
                        lValueOf2 = null;
                    }
                    IBaseUser user3 = linkPlayerInfo2.getUser();
                    if (user3 != null && (idString = user3.getIdString()) != null) {
                        lValueOf3 = Long.valueOf(KtExtFunsKt.parseLong(idString));
                    }
                    if (Intrinsics.areEqual(lValueOf2, lValueOf3)) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC317180COr
    /* renamed from: LJIIJJI, reason: merged with bridge method [inline-methods] */
    public final LinkPlayerInfo getGuestInfo(String userId, String str) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Iterator<LinkPlayerInfo> it = this.d.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            LinkPlayerInfo next = it.next();
            if (LJJIFFI(userId, str, next)) {
                return next;
            }
        }
        Iterator<LinkPlayerInfo> it2 = this.e.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            LinkPlayerInfo next2 = it2.next();
            if (LJJIFFI(userId, str, next2)) {
                return next2;
            }
        }
        Iterator<LinkPlayerInfo> it3 = this.f.iterator();
        Intrinsics.checkNotNullExpressionValue(it3, "iterator(...)");
        while (it3.hasNext()) {
            LinkPlayerInfo next3 = it3.next();
            if (LJJIFFI(userId, str, next3)) {
                return next3;
            }
        }
        return null;
    }

    public final LinkPlayerInfo LJIILL(String userId, String str) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Iterator<LinkPlayerInfo> it = this.d.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            LinkPlayerInfo next = it.next();
            if (LJJIFFI(userId, str, next)) {
                return next;
            }
        }
        Iterator<LinkPlayerInfo> it2 = this.e.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            LinkPlayerInfo next2 = it2.next();
            if (LJJIFFI(userId, str, next2)) {
                return next2;
            }
        }
        return null;
    }

    public final void LJJIJIIJIL(String str, boolean z) {
        if (!this.l) {
            if (!this.r.booleanValue() && !C267220ASn.LIZLLL()) {
                return;
            }
            this.l = true;
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.p.add(((PkAudienceApi) LiveClient.get().getService(PkAudienceApi.class)).getLinkWaitingList(LJIILJJIL().getId(), 50L, "").subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS93S0100000_5((Function1) new ALambdaS2S0110100_5(jCurrentTimeMillis, this, false, 0), 9), new AConsumerS93S0100000_5((Function1) new ALambdaS34S0100100_5(jCurrentTimeMillis, this, 34), 9)));
        }
    }

    public static void LJJIL(LinkerEnterContent linkerEnterContent, List list) {
        ArrayList arrayList;
        String idString;
        String idString2;
        String idString3;
        List<Long> list2;
        CityEffect cityEffect = linkerEnterContent.mCityEffect;
        Object obj = null;
        if (cityEffect != null && (list2 = cityEffect.showEffectUserIdList) != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(((Long) it.next()).toString());
            }
        } else {
            arrayList = null;
        }
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            AnchorLinkUser anchorLinkUser = (AnchorLinkUser) it2.next();
            UserIdCompat.Companion companion = UserIdCompat.Companion;
            User user = anchorLinkUser.getUser();
            if (user != null) {
                idString2 = user.getIdString();
            } else {
                idString2 = null;
            }
            if (companion.compareEqual(idString2, linkerEnterContent.getUserIdString())) {
                anchorLinkUser.setMatchEffect(linkerEnterContent.mMatchEffect);
                anchorLinkUser.setJoinUser(true);
            }
            if (arrayList != null && !arrayList.isEmpty()) {
                User user2 = anchorLinkUser.getUser();
                if (user2 != null) {
                    idString3 = user2.getIdString();
                } else {
                    idString3 = null;
                }
                if (CollectionsKt___CollectionsKt.contains(arrayList, idString3)) {
                    anchorLinkUser.setShowCityEffect(true);
                    anchorLinkUser.setCityEffect(linkerEnterContent.mCityEffect);
                }
            }
        }
        Iterator it3 = list.iterator();
        while (true) {
            if (!it3.hasNext()) {
                break;
            }
            Object next = it3.next();
            UserIdCompat.Companion companion2 = UserIdCompat.Companion;
            String userIdString = linkerEnterContent.getUserIdString();
            User user3 = ((AnchorLinkUser) next).getUser();
            if (user3 != null) {
                idString = user3.getIdString();
            } else {
                idString = null;
            }
            if (companion2.compareEqual(userIdString, idString)) {
                obj = next;
                break;
            }
        }
        AnchorLinkUser anchorLinkUser2 = (AnchorLinkUser) obj;
        if (anchorLinkUser2 != null) {
            anchorLinkUser2.setApplyType(linkerEnterContent.mApplyType);
        }
    }

    public final void LJJJI(int i, String targetUserId, String str) {
        Intrinsics.checkNotNullParameter(targetUserId, "targetUserId");
        Iterator<LinkPlayerInfo> it = this.d.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            LinkPlayerInfo next = it.next();
            if (LJJIFFI(targetUserId, str, next)) {
                next.silenceStatus = 3;
                return;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJJIFFI(java.lang.String r3, java.lang.String r4, com.bytedance.android.live.liveinteract.plantform.model.LinkPlayerInfo r5) {
        /*
            boolean r0 = com.bytedance.android.live.api.KtExtFunsKt.isValidUserId(r3)
            r2 = 0
            if (r0 != 0) goto Le
            boolean r0 = android.text.TextUtils.isEmpty(r4)
            if (r0 == 0) goto Le
            return r2
        Le:
            if (r5 == 0) goto L3f
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r5.getUser()
            if (r0 == 0) goto L3f
            boolean r0 = com.bytedance.android.live.api.KtExtFunsKt.isValidUserId(r3)
            if (r0 == 0) goto L2e
            com.bytedance.android.live.base.model.user.UserIdCompat$Companion r1 = com.bytedance.android.live.base.model.user.UserIdCompat.Companion
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r5.getUser()
            if (r0 == 0) goto L40
            java.lang.String r0 = r0.getIdString()
        L28:
            boolean r0 = r1.compareEqual(r0, r3)
            if (r0 != 0) goto L3e
        L2e:
            boolean r0 = android.text.TextUtils.isEmpty(r4)
            if (r0 != 0) goto L3f
            java.lang.String r0 = r5.getInteractId()
            boolean r0 = android.text.TextUtils.equals(r0, r4)
            if (r0 == 0) goto L3f
        L3e:
            r2 = 1
        L3f:
            return r2
        L40:
            r0 = 0
            goto L28
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.livepkaudience.base.LinkPkUserInfoCenter.LJJIFFI(java.lang.String, java.lang.String, com.bytedance.android.live.liveinteract.plantform.model.LinkPlayerInfo):boolean");
    }

    public final void LJJIJIL(long j, String api, List newOnlineList, Map map) {
        Intrinsics.checkNotNullParameter(newOnlineList, "newOnlineList");
        Intrinsics.checkNotNullParameter(api, "api");
        if (newOnlineList.isEmpty()) {
            String str = this.b;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("refreshOnlineUserList list is empty! version=");
            sb.append(j);
            sb.append(" from=");
            sb.append(api);
            sb.append(", linkerContentMap=");
            sb.append(map);
            ALogger.e(str, StringBuilderCache.release(sb));
            return;
        }
        if (!LJJIZ(newOnlineList, j, api, map, false)) {
            String str2 = this.b;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("list not updated, from=");
            sb2.append(api);
            sb2.append(" version=");
            sb2.append(j);
            sb2.append(" current=");
            sb2.append(this.u);
            ALogger.e(str2, StringBuilderCache.release(sb2));
            return;
        }
        String str3 = this.b;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("refreshList from=");
        sb3.append(api);
        sb3.append(" version=");
        sb3.append(j);
        sb3.append(" onOnlineListChanged callback");
        ALogger.w(str3, StringBuilderCache.release(sb3));
        this.f5982t = new C0AZ7(System.currentTimeMillis(), api, "", null);
        Iterator it = ((ArrayList) this.o).iterator();
        while (it.hasNext()) {
            ((C0AZ8) it.next()).LJIIJ(this.d);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:155:0x050a  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01f6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJJIZ(java.util.List<? extends com.bytedance.android.live.liveinteract.multianchor.model.AnchorLinkUser> r33, long r34, java.lang.String r36, java.util.Map<java.lang.Long, ? extends com.bytedance.android.live.liveinteract.plantform.model.RoomLinkerContent> r37, boolean r38) {
        /*
            Method dump skipped, instructions count: 1983
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.livepkaudience.base.LinkPkUserInfoCenter.LJJIZ(java.util.List, long, java.lang.String, java.util.Map, boolean):boolean");
    }
}
