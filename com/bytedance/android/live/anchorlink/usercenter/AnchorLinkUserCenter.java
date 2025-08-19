package com.bytedance.android.live.anchorlink.usercenter;

import X.AbstractC19783912Ly;
import X.AbstractC20956016sl;
import X.C0AQ2;
import X.C0CIQ;
import X.C1637570sbg;
import X.C17IG;
import X.C17IX;
import X.C17JI;
import X.C17JX;
import X.C1920190zxW;
import X.C21051717Jo;
import X.C2572309vq;
import X.C280530AsK;
import X.C651402Zh;
import X.C941030aUE;
import X.C945080aal;
import X.InterfaceC21056017Lf;
import Y.AConsumerS125S0100000_38;
import android.text.TextUtils;
import androidx.lifecycle.LiveData;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.anchorlink.network.LinkCrossRoomApi;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.liveinteract.multianchor.model.AnchorLinkMicIdInfo;
import com.bytedance.android.live.liveinteract.multianchor.model.AnchorLinkUser;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.android.livesdk.message.model.LinkerMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.AFLambdaS402S0000000_43;
import kotlin.jvm.internal.ALambdaS30S1101000_43;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes39.dex */
public final class AnchorLinkUserCenter implements C17JI, OnMessageListener {
    public static final /* synthetic */ int q = 0;
    public final InterfaceC21056017Lf a;
    public final int b;
    public final List<AnchorLinkUser> c;
    public final List<AnchorLinkUser> d;
    public final CopyOnWriteArrayList<User> e;
    public final CopyOnWriteArrayList<User> f;
    public final ArrayList<AnchorLinkUser> g;
    public final ArrayList<AnchorLinkUser> h;
    public final C651402Zh<String, AnchorLinkUser> i;
    public final CompositeDisposable j;
    public final ArrayList<C17JX> k;
    public final IMessageManager l;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f5559m;
    public final Room n;
    public final C17IX o;
    public C1920190zxW p;

    @Override // X.C17J9
    public final List<AnchorLinkUser> LIZ() {
        return this.d;
    }

    @Override // X.C17JI
    public final List<User> LLILII() {
        return this.e;
    }

    @Override // X.C17J9
    public final List<AnchorLinkUser> getOnlineUserList() {
        return this.c;
    }

    public final long LJII() {
        return this.a.getChannelId();
    }

    @Override // X.C17JI
    public final List<AnchorLinkUser> LLILZIL() {
        return CollectionsKt___CollectionsKt.toList(this.g);
    }

    @Override // X.C17J9
    public final void LIZIZ() {
        IMessageManager iMessageManager = this.l;
        if (iMessageManager != null) {
            iMessageManager.addMessageListener(MessageType.LINKER.getIntType(), this);
        }
        IMessageManager iMessageManager2 = this.l;
        if (iMessageManager2 != null) {
            iMessageManager2.addMessageListener(MessageType.PIX_ACTIVITY_MESSAGE.getIntType(), this);
        }
    }

    @Override // X.C17JI
    public final int LLILZ() {
        if (!(!this.c.isEmpty())) {
            return 1;
        }
        return ((CopyOnWriteArrayList) this.c).size();
    }

    @Override // X.C17JI
    public final void LLIZ() {
        LJIIIIZZ(null, "CLEAR List", null);
        this.p = new C1920190zxW(ListUpdateType.CLEAR, "clearList", this.b, null, 0L, 56);
        this.g.clear();
        this.f.clear();
        ((CopyOnWriteArrayList) this.c).clear();
        this.e.clear();
    }

    @Override // X.C17J9
    public final void detach() {
        IMessageManager iMessageManager = this.l;
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(this);
        }
        this.j.dispose();
        this.k.clear();
        ((CopyOnWriteArrayList) this.c).clear();
        ((CopyOnWriteArrayList) this.d).clear();
        this.g.clear();
        this.e.clear();
        this.f.clear();
    }

    @Override // X.C17J9
    public final void onEnterBackground() {
        AbstractC20956016sl abstractC20956016sl;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onEnterBackground channelId=");
        sb.append(LJII());
        sb.append(' ');
        sb.append(this.p);
        ALogger.e("ttlive_anchor_link_users", StringBuilderCache.release(sb));
        C0CIQ c0ciq = new C0CIQ();
        if (LJII() == 0) {
            return;
        }
        LiveData liveDataLIZ = C17IG.LIZ();
        String str = null;
        if (liveDataLIZ != null) {
            abstractC20956016sl = (AbstractC20956016sl) liveDataLIZ.getValue();
        } else {
            abstractC20956016sl = null;
        }
        c0ciq.LJIIIIZZ = 100101;
        String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
        currentUserIdStr.toString();
        c0ciq.LJ = currentUserIdStr;
        if (abstractC20956016sl != null) {
            str = abstractC20956016sl.LJ;
        }
        c0ciq.LJI = str;
        c0ciq.LIZIZ = "0";
        c0ciq.LIZJ = "0";
        c0ciq.LIZLLL = "0";
        Observable<AbstractC19783912Ly> observableSendSignalV3 = ((LinkCrossRoomApi) LiveClient.get().getService(LinkCrossRoomApi.class)).sendSignalV3(LJII(), GsonProtectorUtils.toJson(GsonHelper.get(), c0ciq), null, this.b);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.j.add(observableSendSignalV3.compose(new C945080aal()).subscribe(new AConsumerS125S0100000_38((Function1) AFLambdaS402S0000000_43.get$arr$(7), 2), new AConsumerS125S0100000_38((Function1) AFLambdaS356S0000000_4.get$arr$(43), 2)));
    }

    @Override // X.C17J9
    public final void onEnterForeground() {
        String str;
        AbstractC20956016sl abstractC20956016sl;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onEnterForeground channelId=");
        sb.append(LJII());
        sb.append(' ');
        sb.append(this.p);
        ALogger.e("ttlive_anchor_link_users", StringBuilderCache.release(sb));
        C0CIQ c0ciq = new C0CIQ();
        if (LJII() == 0) {
            return;
        }
        c0ciq.LJIIIIZZ = 100102;
        c0ciq.LJ = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
        LiveData liveDataLIZ = C17IG.LIZ();
        if (liveDataLIZ == null || (abstractC20956016sl = (AbstractC20956016sl) liveDataLIZ.getValue()) == null || (str = abstractC20956016sl.LJ) == null) {
            str = "";
        }
        c0ciq.LJI = str;
        c0ciq.LIZIZ = "0";
        c0ciq.LIZJ = "0";
        c0ciq.LIZLLL = "0";
        Observable<AbstractC19783912Ly> observableSendSignalV3 = ((LinkCrossRoomApi) LiveClient.get().getService(LinkCrossRoomApi.class)).sendSignalV3(LJII(), GsonProtectorUtils.toJson(GsonHelper.get(), c0ciq), null, this.b);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.j.add(observableSendSignalV3.compose(new C945080aal()).subscribe(new AConsumerS125S0100000_38((Function1) AFLambdaS402S0000000_43.get$arr$(8), 2), new AConsumerS125S0100000_38((Function1) AFLambdaS356S0000000_4.get$arr$(44), 2)));
    }

    @Override // X.C17J9
    public final void LIZLLL(C21051717Jo c21051717Jo) {
        TypeIntrinsics.asMutableCollection(this.k).remove(c21051717Jo);
    }

    @Override // X.C17J9
    public final void LJ(C17JX callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.k.add(callback);
    }

    @Override // X.C17JI
    public final boolean LLILLJJLI(String uid) {
        String idString;
        User user;
        Intrinsics.checkNotNullParameter(uid, "uid");
        AnchorLinkUser anchorLinkUserLIZ = C0AQ2.LIZ(this.c);
        if (anchorLinkUserLIZ != null && (user = anchorLinkUserLIZ.getUser()) != null) {
            idString = user.getIdString();
        } else {
            idString = null;
        }
        return Intrinsics.areEqual(uid, idString);
    }

    public final void LJIIIZ(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        this.f.remove(user);
        Iterator<C17JX> it = this.k.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            C17JX next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            next.LIZ();
        }
    }

    @Override // X.C17JI
    public final AnchorLinkUser LLIZLLLIL(String str) {
        String str2;
        String str3;
        if (str == null) {
            return null;
        }
        for (AnchorLinkUser anchorLinkUser : this.c) {
            if (anchorLinkUser.getAnchorLinkMicIdInfo() != null) {
                AnchorLinkMicIdInfo anchorLinkMicIdInfo = anchorLinkUser.getAnchorLinkMicIdInfo();
                if (anchorLinkMicIdInfo != null) {
                    str2 = anchorLinkMicIdInfo.mainLinkMicId;
                } else {
                    str2 = null;
                }
                if (!TextUtils.equals(str, str2)) {
                    AnchorLinkMicIdInfo anchorLinkMicIdInfo2 = anchorLinkUser.getAnchorLinkMicIdInfo();
                    if (anchorLinkMicIdInfo2 != null) {
                        str3 = anchorLinkMicIdInfo2.backupLinkMicId;
                    } else {
                        str3 = null;
                    }
                    if (TextUtils.equals(str, str3)) {
                    }
                }
                return anchorLinkUser;
            }
        }
        return null;
    }

    @Override // X.C17JI
    public final void LLJ(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        this.e.remove(user);
        Iterator<C17JX> it = this.k.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            C17JX next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            next.LIZIZ(this.b, this.e);
        }
    }

    public final void LJFF(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        Iterator<User> it = this.f.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            User next = it.next();
            if (!TextUtils.isEmpty(user.getSecUid()) && TextUtils.equals(next.getSecUid(), user.getSecUid())) {
                return;
            }
            if (C280530AsK.LIZIZ(user.getIdString()) && Intrinsics.areEqual(next.getIdString(), user.getIdString())) {
                return;
            }
        }
        this.f.add(user);
        Iterator<C17JX> it2 = this.k.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            C17JX next2 = it2.next();
            Intrinsics.checkNotNullExpressionValue(next2, "next(...)");
            next2.LIZ();
        }
    }

    @Override // X.C17JI
    public final void clear(boolean z) {
        LJIIIIZZ(null, "CLEAR and callback", null);
        this.p = new C1920190zxW(ListUpdateType.CLEAR, "clear", this.b, null, 0L, 56);
        ((CopyOnWriteArrayList) this.d).clear();
        ((CopyOnWriteArrayList) this.c).clear();
        this.g.clear();
        Iterator<C17JX> it = this.k.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            C17JX next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            C17JX c17jx = next;
            c17jx.LIZLLL(this.b, this.d);
            c17jx.LIZJ(this.b, this.c);
            c17jx.LJ(this.b, this.g);
        }
    }

    @Override // X.C17JI
    public final void LLILZLL(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        Iterator<User> it = this.e.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            User next = it.next();
            if (!TextUtils.isEmpty(user.getSecUid()) && TextUtils.equals(next.getSecUid(), user.getSecUid())) {
                return;
            }
            if (C280530AsK.LIZIZ(user.getIdString()) && Intrinsics.areEqual(next.getIdString(), user.getIdString())) {
                return;
            }
        }
        this.e.add(user);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("scene=");
        sb.append(this.b);
        sb.append(" addInvitee ");
        sb.append(user);
        ALogger.i("ttlive_anchor_link_users", StringBuilderCache.release(sb));
        Iterator<C17JX> it2 = this.k.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            C17JX next2 = it2.next();
            Intrinsics.checkNotNullExpressionValue(next2, "next(...)");
            next2.LIZIZ(this.b, this.e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0077 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0081  */
    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMessage(com.ss.ugc.live.sdk.message.data.IMessage r21) {
        /*
            Method dump skipped, instructions count: 1015
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.anchorlink.usercenter.AnchorLinkUserCenter.onMessage(com.ss.ugc.live.sdk.message.data.IMessage):void");
    }

    @Override // X.C17J9
    public final void LIZJ(int i, String reqSrc) {
        long id;
        Intrinsics.checkNotNullParameter(reqSrc, "reqSrc");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("queryLinkList channelId:");
        sb.append(LJII());
        sb.append(" status:");
        sb.append(i);
        sb.append(" reqSrc:");
        sb.append(reqSrc);
        sb.append(" scene=");
        sb.append(this.b);
        ALogger.w("ttlive_anchor_link_users", StringBuilderCache.release(sb));
        if (LJII() == 0) {
            return;
        }
        System.currentTimeMillis();
        LinkCrossRoomApi linkCrossRoomApi = (LinkCrossRoomApi) LiveClient.get().getService(LinkCrossRoomApi.class);
        long jLJII = LJII();
        long j = i;
        int i2 = this.b;
        boolean z = !this.f5559m;
        Room room = this.n;
        if (room != null) {
            id = room.getId();
        } else {
            id = 0;
        }
        Single<C941030aUE<C2572309vq>> linkAnchorList = linkCrossRoomApi.getLinkAnchorList(jLJII, j, 0L, -1L, i2, z, reqSrc, id);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.j.add(linkAnchorList.compose(new C945080aal()).subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS30S1101000_43(this, reqSrc, i, 0), 2), new AConsumerS125S0100000_38((Function1) new ALambdaS30S1101000_43(reqSrc, this, i, 1), 2)));
    }

    public final boolean LJI(Long l, List list) {
        Integer numValueOf;
        if (this.f5559m && l != null && l.longValue() != 0 && this.p.LIZ.isVersionMsg() && this.p.LJ > l.longValue()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(((CopyOnWriteArrayList) this.c).size());
            sb.append("->");
            if (list != null) {
                numValueOf = Integer.valueOf(list.size());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            String strRelease = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(this.p.LJ);
            sb2.append("->");
            sb2.append(l);
            StringBuilderCache.release(sb2);
            if (list == null || list.size() != ((CopyOnWriteArrayList) this.c).size()) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("not consume old version list ");
                sb3.append(strRelease);
                ALogger.e("ttlive_anchor_link_users", StringBuilderCache.release(sb3));
                return false;
            }
        }
        return true;
    }

    @Override // X.C17JI
    public final AnchorLinkUser LLILLL(String str, boolean z) {
        String str2;
        String str3;
        AnchorLinkUser anchorLinkUser;
        String str4;
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        while (true) {
            String str5 = null;
            if (it.hasNext()) {
                anchorLinkUser = (AnchorLinkUser) it.next();
                if (TextUtils.equals(str, anchorLinkUser.getInteractId())) {
                    FlexModel flexOriginInstance = ModelXCastToKt.getFlexOriginInstance(anchorLinkUser);
                    Intrinsics.checkNotNull(flexOriginInstance, "null cannot be cast to non-null type com.bytedance.android.live.liveinteract.multianchor.model.AnchorLinkUser");
                    return (AnchorLinkUser) flexOriginInstance;
                }
                if (z && anchorLinkUser.getAnchorLinkMicIdInfo() != null && str != null && str.length() != 0) {
                    AnchorLinkMicIdInfo anchorLinkMicIdInfo = anchorLinkUser.getAnchorLinkMicIdInfo();
                    if (anchorLinkMicIdInfo != null) {
                        str4 = anchorLinkMicIdInfo.mainLinkMicId;
                    } else {
                        str4 = null;
                    }
                    if (TextUtils.equals(str, str4)) {
                        break;
                    }
                    AnchorLinkMicIdInfo anchorLinkMicIdInfo2 = anchorLinkUser.getAnchorLinkMicIdInfo();
                    if (anchorLinkMicIdInfo2 != null) {
                        str5 = anchorLinkMicIdInfo2.backupLinkMicId;
                    }
                    if (TextUtils.equals(str, str5)) {
                        break;
                    }
                }
            } else {
                Iterator it2 = ((CopyOnWriteArrayList) this.d).iterator();
                while (it2.hasNext()) {
                    AnchorLinkUser anchorLinkUser2 = (AnchorLinkUser) it2.next();
                    if (TextUtils.equals(str, anchorLinkUser2.getInteractId())) {
                        return anchorLinkUser2;
                    }
                    if (z && anchorLinkUser2.getAnchorLinkMicIdInfo() != null && str != null && str.length() != 0) {
                        AnchorLinkMicIdInfo anchorLinkMicIdInfo3 = anchorLinkUser2.getAnchorLinkMicIdInfo();
                        if (anchorLinkMicIdInfo3 != null) {
                            str2 = anchorLinkMicIdInfo3.mainLinkMicId;
                        } else {
                            str2 = null;
                        }
                        if (!TextUtils.equals(str, str2)) {
                            AnchorLinkMicIdInfo anchorLinkMicIdInfo4 = anchorLinkUser2.getAnchorLinkMicIdInfo();
                            if (anchorLinkMicIdInfo4 != null) {
                                str3 = anchorLinkMicIdInfo4.backupLinkMicId;
                            } else {
                                str3 = null;
                            }
                            if (TextUtils.equals(str, str3)) {
                            }
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("getLinkUserByInteractId from waitingList ");
                        sb.append(anchorLinkUser2.toSimpleString());
                        ALogger.e("ttlive_anchor_link_users", StringBuilderCache.release(sb));
                        C17IX c17ix = this.o;
                        String simpleString = anchorLinkUser2.toSimpleString();
                        Intrinsics.checkNotNullExpressionValue(simpleString, "toSimpleString(...)");
                        c17ix.getClass();
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        if (str == null) {
                            str = "null";
                        }
                        linkedHashMap.put("link_mic_id", str);
                        linkedHashMap.put("link_user", simpleString);
                        linkedHashMap.putAll(c17ix.LJIJ());
                        linkedHashMap.put("channel_id", Long.valueOf(c17ix.LIZLLL.getChannelId()));
                        c17ix.LJIJJ("get_link_user_from_waiting_list_link_mic_id", linkedHashMap);
                        return anchorLinkUser2;
                    }
                }
                return null;
            }
        }
        FlexModel flexOriginInstance2 = ModelXCastToKt.getFlexOriginInstance(anchorLinkUser);
        Intrinsics.checkNotNull(flexOriginInstance2, "null cannot be cast to non-null type com.bytedance.android.live.liveinteract.multianchor.model.AnchorLinkUser");
        return (AnchorLinkUser) flexOriginInstance2;
    }

    @Override // X.C17J9
    public final AnchorLinkUser getGuestInfo(String userId, String str) {
        String idString;
        User user;
        String idString2;
        User user2;
        User user3;
        Intrinsics.checkNotNullParameter(userId, "userId");
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        while (true) {
            String idString3 = null;
            if (it.hasNext()) {
                AnchorLinkUser anchorLinkUser = (AnchorLinkUser) it.next();
                if (!TextUtils.isEmpty(str) && TextUtils.equals(str, anchorLinkUser.getInteractId())) {
                    return anchorLinkUser;
                }
                if (userId.length() > 0) {
                    if (anchorLinkUser != null && (user3 = anchorLinkUser.getUser()) != null) {
                        idString3 = user3.getIdString();
                    }
                    if (Intrinsics.areEqual(userId, idString3)) {
                        return anchorLinkUser;
                    }
                }
            } else {
                Iterator it2 = ((CopyOnWriteArrayList) this.d).iterator();
                while (it2.hasNext()) {
                    AnchorLinkUser anchorLinkUser2 = (AnchorLinkUser) it2.next();
                    if (!TextUtils.isEmpty(str) && TextUtils.equals(str, anchorLinkUser2.getInteractId())) {
                        return anchorLinkUser2;
                    }
                    if (userId.length() > 0) {
                        if (anchorLinkUser2 != null && (user2 = anchorLinkUser2.getUser()) != null) {
                            idString2 = user2.getIdString();
                        } else {
                            idString2 = null;
                        }
                        if (Intrinsics.areEqual(userId, idString2)) {
                            return anchorLinkUser2;
                        }
                    }
                }
                Map<String, AnchorLinkUser> mapLIZIZ = this.i.LIZIZ();
                ArrayList arrayList = new ArrayList(mapLIZIZ.size());
                Iterator it3 = ((LinkedHashMap) mapLIZIZ).entrySet().iterator();
                while (it3.hasNext()) {
                    arrayList.add(((Map.Entry) it3.next()).getValue());
                }
                Iterator it4 = arrayList.iterator();
                while (it4.hasNext()) {
                    AnchorLinkUser anchorLinkUser3 = (AnchorLinkUser) it4.next();
                    if (!TextUtils.isEmpty(str) && TextUtils.equals(str, anchorLinkUser3.getInteractId())) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("get linkUser ");
                        sb.append(str);
                        sb.append(" from cacheList ");
                        sb.append(anchorLinkUser3);
                        sb.append(' ');
                        sb.append(C0AQ2.LIZIZ(arrayList));
                        ALogger.w("ttlive_anchor_link_users", StringBuilderCache.release(sb));
                        return anchorLinkUser3;
                    }
                    if (userId.length() > 0) {
                        if (anchorLinkUser3 != null && (user = anchorLinkUser3.getUser()) != null) {
                            idString = user.getIdString();
                        } else {
                            idString = null;
                        }
                        if (Intrinsics.areEqual(userId, idString)) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("get linkUser ");
                            sb2.append(userId);
                            sb2.append(" from cacheList ");
                            sb2.append(anchorLinkUser3);
                            sb2.append(' ');
                            sb2.append(C0AQ2.LIZIZ(arrayList));
                            ALogger.w("ttlive_anchor_link_users", StringBuilderCache.release(sb2));
                            return anchorLinkUser3;
                        }
                    }
                }
                return null;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIIZZ(com.bytedance.android.livesdk.message.model.LinkerMessage r6, java.lang.String r7, java.util.List r8) {
        /*
            r5 = this;
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            r2.append(r7)
            java.lang.String r3 = ""
            if (r6 == 0) goto L3a
            java.lang.StringBuilder r4 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "(msgId="
            r4.append(r0)
            long r0 = r6.getMessageId()
            r4.append(r0)
            java.lang.String r0 = " linkerId="
            r4.append(r0)
            long r0 = r6.mLinkerId
            r4.append(r0)
            java.lang.String r0 = " scene="
            r4.append(r0)
            int r0 = r6.mScene
            r4.append(r0)
            r0 = 41
            r4.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r4)
            if (r0 != 0) goto L3b
        L3a:
            r0 = r3
        L3b:
            r2.append(r0)
            java.lang.String r0 = "  "
            r2.append(r0)
            if (r8 == 0) goto L4c
            java.lang.String r0 = X.C0AQ2.LIZIZ(r8)
            if (r0 == 0) goto L4c
            r3 = r0
        L4c:
            r2.append(r3)
            java.lang.String r0 = " last:"
            r2.append(r0)
            X.0zxW r0 = r5.p
            r2.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            java.lang.String r0 = "ttlive_anchor_link_users"
            com.bytedance.android.live.core.log.ALogger.w(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.anchorlink.usercenter.AnchorLinkUserCenter.LJIIIIZZ(com.bytedance.android.livesdk.message.model.LinkerMessage, java.lang.String, java.util.List):void");
    }

    public AnchorLinkUserCenter(DataCenter mDataCenter, InterfaceC21056017Lf channelIdGetter, int i) {
        Intrinsics.checkNotNullParameter(mDataCenter, "mDataCenter");
        Intrinsics.checkNotNullParameter(channelIdGetter, "channelIdGetter");
        this.a = channelIdGetter;
        this.b = i;
        this.c = new CopyOnWriteArrayList();
        this.d = new CopyOnWriteArrayList();
        this.e = new CopyOnWriteArrayList<>();
        this.f = new CopyOnWriteArrayList<>();
        this.g = new ArrayList<>();
        this.h = new ArrayList<>();
        this.i = new C651402Zh<>(15);
        this.j = new CompositeDisposable();
        this.k = new ArrayList<>();
        this.l = (IMessageManager) mDataCenter.get("data_message_manager");
        Object obj = mDataCenter.get("data_is_anchor", (String) Boolean.FALSE);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        this.f5559m = zBooleanValue;
        Object obj2 = mDataCenter.get("data_room", (String) new Room());
        Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
        Room room = (Room) obj2;
        this.n = room;
        this.o = new C17IX(room, zBooleanValue, i, channelIdGetter);
        this.p = new C1920190zxW(ListUpdateType.NONE, null, 0, null, 0L, 62);
    }

    public final void LJIIJ(LinkerMessage linkerMessage, String str, List list) {
        String string;
        String idString;
        String idString2;
        ((CopyOnWriteArrayList) this.c).clear();
        if (list != null) {
            ((CopyOnWriteArrayList) this.c).addAll(list);
        }
        Iterator<C17JX> it = this.k.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            C17JX next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            next.LIZJ(this.b, this.c);
        }
        List<AnchorLinkUser> list2 = this.d;
        ArrayList arrayList = new ArrayList();
        Iterator it2 = ((CopyOnWriteArrayList) list2).iterator();
        while (it2.hasNext()) {
            Object next2 = it2.next();
            AnchorLinkUser anchorLinkUser = (AnchorLinkUser) next2;
            if (list != null) {
                Iterator it3 = list.iterator();
                while (true) {
                    if (it3.hasNext()) {
                        Object next3 = it3.next();
                        User user = ((AnchorLinkUser) next3).getUser();
                        if (user != null) {
                            idString = user.getIdString();
                        } else {
                            idString = null;
                        }
                        User user2 = anchorLinkUser.getUser();
                        if (user2 != null) {
                            idString2 = user2.getIdString();
                        } else {
                            idString2 = null;
                        }
                        if (Intrinsics.areEqual(idString, idString2)) {
                            if (next3 != null) {
                                arrayList.add(next2);
                            }
                        }
                    }
                }
            }
        }
        if (!arrayList.isEmpty()) {
            ((CopyOnWriteArrayList) this.d).removeAll(arrayList);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(" ALREADY linkedUserInWaitingList: ");
            sb.append(C0AQ2.LIZIZ(arrayList));
            ALogger.w("ttlive_anchor_link_users", StringBuilderCache.release(sb));
        }
        this.g.clear();
        this.g.addAll(this.c);
        this.g.addAll(this.d);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("updateList ");
        sb2.append(str);
        sb2.append(" waiting: ");
        sb2.append(C0AQ2.LIZIZ(this.d));
        sb2.append(" online:");
        sb2.append(C0AQ2.LIZIZ(this.c));
        ALogger.w("ttlive_anchor_link_users", StringBuilderCache.release(sb2));
        C17IX c17ix = this.o;
        List<AnchorLinkUser> list3 = this.c;
        if (linkerMessage == null || (string = linkerMessage.toString()) == null) {
            string = "";
        }
        c17ix.LJIIZILJ(str, string, list3);
        Iterator<C17JX> it4 = this.k.iterator();
        Intrinsics.checkNotNullExpressionValue(it4, "iterator(...)");
        while (it4.hasNext()) {
            C17JX next4 = it4.next();
            Intrinsics.checkNotNullExpressionValue(next4, "next(...)");
            next4.LJ(this.b, this.g);
        }
    }
}
