package com.bytedance.android.livesdk.gift.platform.core.interceptor;

import X.C07VH;
import X.C1486650ogG;
import X.C1486800ogV;
import X.C15979067i;
import X.C1640340sg9;
import X.C1640780sgr;
import X.C1640980shB;
import X.C1641640siF;
import X.C1641650siG;
import X.C1641670siI;
import X.C1641680siJ;
import X.C1641710siM;
import X.C1641780siT;
import X.C1641900sif;
import X.C1643510slG;
import X.C1644670sn8;
import X.C1645240so3;
import X.C1646440spz;
import X.C1646460sq1;
import X.C1649330sue;
import X.C1650630swk;
import X.C21223317um;
import X.C406200FpX;
import X.C658270Pl8;
import X.C946800adX;
import X.InterfaceC1413680mmZ;
import X.InterfaceC1486810ogW;
import X.InterfaceC15980067j;
import X.InterfaceC1628180sMX;
import X.InterfaceC1639920sfT;
import X.InterfaceC1641580si9;
import X.InterfaceC1641700siL;
import X.InterfaceC1642330sjM;
import android.util.LongSparseArray;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.profit.privilege.model.ProfitCheckType;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.model.IGiftPage;
import com.bytedance.android.livesdk.gift.platform.core.GiftContext;
import com.bytedance.android.livesdk.gift.platform.core.interceptor.GiftInterceptorNew;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftScope;
import com.bytedance.android.livesdk.gift.platform.core.utils.GiftUtilsKt;
import com.bytedance.android.livesdk.message.model.IBindingGiftMessage;
import com.bytedance.android.livesdk.message.model.IGiftMessage;
import com.bytedance.android.livesdk.revenue.monitor.EventModule;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.utility.Lists;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.spongepreference.runtime.Preference;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IInterceptor;
import io.reactivex.disposables.CompositeDisposable;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import org.json.JSONException;

/* loaded from: classes27.dex */
public final class GiftInterceptorNew implements C07VH, IInterceptor {
    public final InterfaceC1641580si9 a;
    public final InterfaceC1642330sjM b;
    public final InterfaceC1641580si9 c;
    public final String d;
    public final Lazy e;
    public boolean f;
    public final LongSparseArray<ArrayList<IGiftMessage>> g;
    public final C1641640siF h;

    @Override // X.C07VH
    public final void onStart() {
        this.f = true;
        this.a.addInterceptor(this);
    }

    @Override // X.C07VH
    public final void onStop() {
        this.g.clear();
        this.f = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.ugc.live.sdk.message.interfaces.IInterceptor
    public final boolean onMessage(IMessage iMessage) throws JSONException {
        boolean z;
        IRoom room;
        Object objLJFF;
        Object next;
        List<IGift> gifts;
        String idString;
        String idString2;
        Object objLJFF2;
        String idString3;
        String idString4;
        IMessage msg = iMessage;
        Intrinsics.checkNotNullParameter(msg, "msg");
        String idString5 = ((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).getCurrentUser().getIdString();
        if (msg instanceof IBindingGiftMessage) {
            IBindingGiftMessage iBindingGiftMessage = (IBindingGiftMessage) msg;
            if (iBindingGiftMessage.getGiftMessage() != null) {
                IGiftMessage giftMessage = iBindingGiftMessage.getGiftMessage();
                Intrinsics.checkNotNull(giftMessage);
                giftMessage.setDisplayForSelf(false);
                IGiftMessage giftMessage2 = iBindingGiftMessage.getGiftMessage();
                if (giftMessage2 != null) {
                    giftMessage2.setGroupCount(1L);
                }
            }
            if (iBindingGiftMessage.getGiftMessage() instanceof IMessage) {
                msg = iBindingGiftMessage.getGiftMessage();
                Intrinsics.checkNotNull(msg, "null cannot be cast to non-null type com.ss.ugc.live.sdk.message.data.IMessage");
            }
        }
        if (idString5 != null && idString5.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z && (msg instanceof IGiftMessage)) {
            IGiftMessage iGiftMessage = (IGiftMessage) msg;
            if (iGiftMessage.getDisplayForSelf()) {
                IBaseUser fromUser = iGiftMessage.getFromUser();
                if (fromUser != null) {
                    idString4 = fromUser.getIdString();
                } else {
                    idString4 = null;
                }
                if (Intrinsics.areEqual(idString5, idString4)) {
                    iGiftMessage.setLocal(true);
                }
            }
            if (!iGiftMessage.isLocal()) {
                IBaseUser fromUser2 = iGiftMessage.getFromUser();
                if (fromUser2 != null) {
                    idString3 = fromUser2.getIdString();
                } else {
                    idString3 = null;
                }
                if (Intrinsics.areEqual(idString5, idString3) && !iGiftMessage.getDisplayForSelf() && iGiftMessage.getRepeatEnd() != 1) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    IGift iGiftLJI = GiftUtilsKt.LJI(iGiftMessage);
                    if (iGiftLJI != null) {
                        linkedHashMap.put("gift_id", Long.valueOf(iGiftLJI.getId()));
                        linkedHashMap.put("asset_id", Long.valueOf(iGiftLJI.getPrimaryEffectId()));
                    }
                    ((InterfaceC1413680mmZ) C1486650ogG.LIZJ(InterfaceC1413680mmZ.class)).z(ProfitCheckType.GIFT_EFFECT_SELF_IM, linkedHashMap, null);
                    return true;
                }
            }
            if (iGiftMessage.isLocal()) {
                IBaseUser fromUser3 = iGiftMessage.getFromUser();
                if (fromUser3 != null) {
                    idString2 = fromUser3.getIdString();
                } else {
                    idString2 = null;
                }
                if (Intrinsics.areEqual(idString5, idString2)) {
                    KProperty<Object>[] kPropertyArr = C1641900sif.LIZ;
                    GiftScope giftScopeLIZIZ = C1650630swk.LIZIZ();
                    if (giftScopeLIZIZ != null) {
                        ScopeManager.LIZ.getClass();
                        objLJFF2 = ScopeManager.LJFF(giftScopeLIZIZ, C1640340sg9.class);
                    } else {
                        objLJFF2 = null;
                    }
                    C1640340sg9 c1640340sg9 = (C1640340sg9) objLJFF2;
                    if (c1640340sg9 != null) {
                        String logId = iGiftMessage.getLogId();
                        if (logId == null) {
                            logId = "";
                        }
                        c1640340sg9.LIZ(2, System.currentTimeMillis(), logId);
                    }
                }
            }
        }
        if (!(msg instanceof IGiftMessage)) {
            return false;
        }
        IGiftMessage iGiftMessage2 = (IGiftMessage) msg;
        if (!iGiftMessage2.isLocal() && this.b.isAnchor() && iGiftMessage2.getRepeatEnd() != 1) {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            IGift iGiftLJI2 = GiftUtilsKt.LJI(iGiftMessage2);
            if (iGiftLJI2 != null) {
                linkedHashMap2.put("gift_id", Long.valueOf(iGiftLJI2.getId()));
                linkedHashMap2.put("asset_id", Long.valueOf(iGiftLJI2.getPrimaryEffectId()));
            }
            IBaseUser fromUser4 = iGiftMessage2.getFromUser();
            if (fromUser4 != null && (idString = fromUser4.getIdString()) != null) {
                linkedHashMap2.put("from_user_id", idString);
            }
            ((InterfaceC1413680mmZ) C1486650ogG.LIZJ(InterfaceC1413680mmZ.class)).z(ProfitCheckType.ANCHOR_GIFT_IM, linkedHashMap2, null);
        }
        IGift gift = iGiftMessage2.getGift();
        if (gift != null && iGiftMessage2.getRepeatEnd() != 1 && this.b.isAnchor()) {
            GiftScope giftScopeLIZIZ2 = C1650630swk.LIZIZ();
            if (giftScopeLIZIZ2 != null) {
                ScopeManager.LIZ.getClass();
                objLJFF = ScopeManager.LJFF(giftScopeLIZIZ2, C1641650siG.class);
            } else {
                objLJFF = null;
            }
            C1641650siG c1641650siG = (C1641650siG) objLJFF;
            if (c1641650siG != null) {
                IRoom room2 = this.b.getRoom();
                long messageId = iGiftMessage2.getMessageId();
                Intrinsics.checkNotNullParameter(room2, "room");
                if (c1641650siG.g && c1641650siG.d && c1641650siG.f != 0) {
                    Iterator<T> it = c1641650siG.c.b().LIZ.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (((IGiftPage) next).getPageType() == 15) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    IGiftPage iGiftPage = (IGiftPage) next;
                    if (iGiftPage != null && (gifts = iGiftPage.getGifts()) != null) {
                        Iterator<T> it2 = gifts.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                break;
                            }
                            Object next2 = it2.next();
                            if (((IGift) next2).getId() == gift.getId()) {
                                if (next2 != null) {
                                    Preference preference = C1649330sue.LJLJLLL;
                                    KProperty<?>[] kPropertyArr2 = C1649330sue.LIZ;
                                    if (((Number) preference.getValue(null, kPropertyArr2[86])).intValue() >= c1641650siG.e) {
                                        c1641650siG.g = false;
                                    } else {
                                        c1641650siG.f--;
                                        preference.setValue(null, kPropertyArr2[86], Integer.valueOf(((Number) preference.getValue(null, kPropertyArr2[86])).intValue() + 1));
                                        InterfaceC1628180sMX interfaceC1628180sMXLJIIL = c1641650siG.b.LJIIL();
                                        if (interfaceC1628180sMXLJIIL != null) {
                                            C1641710siM.LIZ.getClass();
                                            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                                            linkedHashMap3.put("anchor_id", room2.getAnchorId());
                                            linkedHashMap3.put("room_id", String.valueOf(room2.getRoomId()));
                                            linkedHashMap3.put("event_page", "live");
                                            linkedHashMap3.put("gift_id", String.valueOf(gift.getId()));
                                            C1641710siM.LIZJ("livesdk_interactive_gift_message_show", linkedHashMap3);
                                            c1641650siG.a.LIZ(interfaceC1628180sMXLJIIL, room2.getRoomId(), messageId + System.currentTimeMillis() + new SecureRandom().nextInt(), gift.getName(), gift.getId(), C1643510slG.LIZLLL().LIZLLL(), C1643510slG.LIZLLL().LJ());
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        iGiftMessage2.setTimeStampMap(0, C946800adX.LIZIZ());
        if (iGiftMessage2.getFromUser() == null) {
            String str = this.d;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("giftMessage#fromUser is null! messageId = ");
            sb.append(iGiftMessage2.getMessageId());
            C21223317um.LIZIZ(str, StringBuilderCache.release(sb), null);
            return true;
        }
        IGift iGiftLJI3 = GiftUtilsKt.LJI(iGiftMessage2);
        if (iGiftMessage2.getClientGiftSource() == 0 && ((Boolean) C1646460sq1.LJIIIZ.getValue(null, C1646460sq1.LIZ[7])).booleanValue()) {
            if (iGiftLJI3 != null) {
                if (C1645240so3.LIZLLL(iGiftLJI3)) {
                    String str2 = this.d;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("收到 IGiftMessage: giftId = ");
                    sb2.append(iGiftMessage2.getGiftId());
                    C21223317um.LIZLLL(str2, StringBuilderCache.release(sb2));
                    return false;
                }
                return false;
            }
        } else if (iGiftLJI3 != null) {
            if (C1645240so3.LIZLLL(iGiftLJI3)) {
                String str3 = this.d;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("收到 IGiftMessage: giftId = ");
                sb3.append(iGiftMessage2.getGiftId());
                C21223317um.LIZLLL(str3, StringBuilderCache.release(sb3));
                return false;
            }
            return false;
        }
        String str4 = this.d;
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("收到 未找到礼物的GiftMessage: giftId = ");
        sb4.append(iGiftMessage2.getGiftId());
        C21223317um.LIZLLL(str4, StringBuilderCache.release(sb4));
        long giftId = iGiftMessage2.getGiftId();
        String strLIZIZ = C1640780sgr.LIZIZ("ttlive_gift_id_not_found");
        C1640980shB c1640980shB = new C1640980shB();
        C1641780siT c1641780siT = c1640980shB.LIZLLL;
        c1641780siT.LIZ(EventModule.LIVE_GIFT);
        c1641780siT.LIZJ(1);
        C406200FpX c406200FpX = new C406200FpX(c1640980shB.LIZJ);
        c406200FpX.LIZ("gift_id", Long.valueOf(giftId));
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        if (interfaceC1642330sjM != null && (room = interfaceC1642330sjM.getRoom()) != null) {
            c406200FpX.LIZ("room_type", Integer.valueOf(room.getOrientation()));
            c406200FpX.LIZ("room_id", Long.valueOf(room.getId()));
            String anchorId = room.getAnchorId();
            Intrinsics.checkNotNullExpressionValue(anchorId, "getAnchorId(...)");
            c406200FpX.LIZ("anchor_id", anchorId);
        }
        GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
        if (giftContextLIZIZ != null) {
            c406200FpX.LIZ("log_id", giftContextLIZIZ.ml1().getValue());
        }
        InterfaceC1639920sfT interfaceC1639920sfT = (InterfaceC1639920sfT) C658270Pl8.LIZ(InterfaceC1639920sfT.class);
        C1641780siT c1641780siT2 = c1640980shB.LIZLLL;
        interfaceC1639920sfT.vi(strLIZIZ, c1641780siT2.LIZLLL, c1640980shB.LIZ, c1640980shB.LIZIZ, c1640980shB.LIZJ, c1641780siT2.LIZJ);
        if (((Boolean) C1646440spz.LJIIIZ.getValue(null, C1646440spz.LIZ[8])).booleanValue()) {
            ArrayList<IGiftMessage> arrayList = this.g.get(iGiftMessage2.getGiftId());
            if (arrayList == null) {
                arrayList = new ArrayList<>();
            }
            arrayList.add(iGiftMessage2);
            this.g.put(iGiftMessage2.getGiftId(), arrayList);
            C1641680siJ c1641680siJ = (C1641680siJ) this.e.getValue();
            long giftId2 = iGiftMessage2.getGiftId();
            long roomId = this.b.getRoom().getRoomId();
            C1641670siI c1641670siI = new C1641670siI(giftId2, roomId, this.h);
            List<C1641670siI> arrayList2 = c1641680siJ.LIZIZ.get(Long.valueOf(roomId));
            if (arrayList2 == null) {
                arrayList2 = new ArrayList<>();
                c1641680siJ.LIZIZ.put(Long.valueOf(roomId), arrayList2);
                c1641680siJ.LIZ.put(Long.valueOf(roomId), 0);
            }
            if (!arrayList2.contains(c1641670siI)) {
                arrayList2.add(c1641670siI);
            }
            c1641680siJ.LIZ();
            return true;
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.0siF] */
    public GiftInterceptorNew(InterfaceC1641580si9 messageService, InterfaceC1642330sjM roomDataService, InterfaceC1641580si9 roomMessageService) {
        Intrinsics.checkNotNullParameter(messageService, "messageService");
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        Intrinsics.checkNotNullParameter(roomMessageService, "roomMessageService");
        this.a = messageService;
        this.b = roomDataService;
        this.c = roomMessageService;
        this.d = "GiftInterceptorNew";
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 175));
        new CompositeDisposable();
        this.g = new LongSparseArray<>();
        this.h = new InterfaceC1641700siL() { // from class: X.0siF
            @Override // X.InterfaceC1641700siL
            public final void LIZ(long j) {
                GiftInterceptorNew giftInterceptorNew = this.LIZ;
                if (!giftInterceptorNew.f) {
                    return;
                }
                ArrayList<IGiftMessage> arrayList = giftInterceptorNew.g.get(j);
                if (arrayList != null) {
                    arrayList.clear();
                }
                String str = this.LIZ.d;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("can't find giftId = ");
                sb.append(j);
                C21223317um.LIZIZ(str, StringBuilderCache.release(sb), null);
            }

            @Override // X.InterfaceC1641700siL
            public final void LIZIZ(IGift iGift) {
                if (iGift == null) {
                    return;
                }
                GiftInterceptorNew giftInterceptorNew = this.LIZ;
                if (!giftInterceptorNew.f) {
                    return;
                }
                ArrayList<IGiftMessage> arrayListEmptyList = giftInterceptorNew.g.get(iGift.getId());
                if (arrayListEmptyList == null) {
                    arrayListEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                if (Lists.isEmpty(arrayListEmptyList)) {
                    return;
                }
                Iterator it = CollectionsKt___CollectionsKt.filterNotNull(arrayListEmptyList).iterator();
                while (it.hasNext()) {
                    this.LIZ.a.n6((InterfaceC1638720sdX) it.next(), true);
                }
                GiftInterceptorNew giftInterceptorNew2 = this.LIZ;
                ArrayList<IGiftMessage> arrayList = giftInterceptorNew2.g.get(iGift.getId());
                if (arrayList != null) {
                    arrayList.clear();
                }
            }
        };
    }
}
