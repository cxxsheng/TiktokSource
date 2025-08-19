package com.bytedance.android.livesdk.gift.platform.business.tray2;

import X.AbstractC1638660sdR;
import X.C1638080scV;
import X.C1638530sdE;
import X.C1638570sdI;
import X.C1638650sdQ;
import X.C1638800sdf;
import X.C1638910sdq;
import X.C1639090se8;
import X.C1641790siU;
import X.C1644670sn8;
import X.C1646450sq0;
import X.C1650630swk;
import X.C21223317um;
import X.C946800adX;
import X.InterfaceC1638510sdC;
import X.InterfaceC1638630sdO;
import X.InterfaceC1639040se3;
import X.InterfaceC1702306eo;
import X.InterfaceC674670QRq;
import android.os.Message;
import android.os.SystemClock;
import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import com.bytedance.android.livesdk.gift.model.ILiteGiftProtocol;
import com.bytedance.android.livesdk.gift.model.SendTogetherInfo;
import com.bytedance.android.livesdk.gift.model.SeriesPlayGiftData;
import com.bytedance.android.livesdk.gift.platform.business.normal.model.NormalGiftMessage;
import com.bytedance.android.livesdk.gift.platform.core.GiftContext;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftScope;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.GiftDataStorageService;
import com.bytedance.android.livesdk.message.model.IGiftMessage;
import com.bytedance.android.livesdkapi.depend.handler.WeakHandler;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes27.dex */
public final class GiftTrayMessageManager implements WeakHandler.IHandler {
    public static GiftTrayMessageManager r;
    public final List<NormalGiftMessage> a = new ArrayList();
    public final Map<String, NormalGiftMessage> b = new HashMap();
    public final List<NormalGiftMessage> c;
    public final Map<String, NormalGiftMessage> d;
    public final Map<String, NormalGiftMessage> e;
    public final Map<String, HashSet<NormalGiftMessage>> f;
    public NormalGiftMessage g;
    public NormalGiftMessage h;
    public InterfaceC674670QRq i;
    public boolean j;
    public InterfaceC1638510sdC k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f6535m;
    public boolean n;
    public boolean o;
    public final boolean p;
    public final AbstractC1638660sdR q;

    @Override // com.bytedance.android.livesdkapi.depend.handler.WeakHandler.IHandler
    public final void handleMsg(Message message) {
    }

    public final int LJ() {
        return ((Number) C1638650sdQ.LIZIZ.getValue(null, C1638650sdQ.LIZ[0])).intValue();
    }

    public final int LJFF() {
        return ((ArrayList) this.a).size() + ((ArrayList) this.c).size();
    }

    public final void LIZJ() {
        ((HashMap) this.b).clear();
        ((ArrayList) this.a).clear();
        ((HashMap) this.d).clear();
        ((ArrayList) this.c).clear();
        this.q.LIZ();
        ((LinkedHashMap) this.e).clear();
        ((LinkedHashMap) this.f).clear();
        this.j = true;
    }

    public final NormalGiftMessage LIZLLL() {
        if (((ArrayList) this.a).size() > 0) {
            CollectionsKt__MutableCollectionsJVMKt.sort(this.a);
            return (NormalGiftMessage) CollectionsKt___CollectionsKt.first((List) this.a);
        }
        if (((ArrayList) this.c).size() > 0) {
            return this.q.LIZIZ();
        }
        return null;
    }

    public GiftTrayMessageManager() {
        AbstractC1638660sdR abstractC1638660sdR;
        final ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        this.d = new HashMap();
        this.e = new LinkedHashMap();
        this.f = new LinkedHashMap();
        this.j = true;
        QmiHandler.setName2(new WeakHandler(this), "GiftTrayMessageManager_<init>_mHandler");
        ReadOnlyProperty readOnlyProperty = C1638650sdQ.LJJIIZI;
        KProperty<?>[] kPropertyArr = C1638650sdQ.LIZ;
        this.p = ((Boolean) readOnlyProperty.getValue(null, kPropertyArr[30])).booleanValue();
        if (((Boolean) C1638650sdQ.LIZJ.getValue(null, kPropertyArr[1])).booleanValue()) {
            ((Boolean) C1638650sdQ.LJII.getValue(null, kPropertyArr[6])).booleanValue();
            final int iLJ = LJ();
            abstractC1638660sdR = new AbstractC1638660sdR(arrayList, iLJ) { // from class: X.0sdS
                public final boolean LIZJ;
                public long LIZLLL;
                public NormalGiftMessage LJ;
                public long LJFF;
                public long LJI;
                public long LJII;

                @Override // X.AbstractC1638660sdR
                public final void LIZJ() {
                    this.LIZLLL = SystemClock.uptimeMillis();
                }

                @Override // X.AbstractC1638660sdR
                public final void LIZ() {
                    this.LJ = null;
                    this.LJFF = 0L;
                    this.LIZLLL = 0L;
                    this.LJII = 0L;
                    this.LJI = 0L;
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.AbstractC1638660sdR
                public final NormalGiftMessage LIZIZ() {
                    NormalGiftMessage normalGiftMessage;
                    String str;
                    if (this.LJFF <= this.LIZLLL || (normalGiftMessage = this.LJ) == null) {
                        normalGiftMessage = null;
                    }
                    int i = 1;
                    if (normalGiftMessage == null) {
                        if (this.LIZJ && this.LIZ.size() < this.LIZIZ - 2) {
                            List<NormalGiftMessage> list = this.LIZ;
                            Intrinsics.checkNotNullParameter(list, "list");
                            if (!list.isEmpty() && list.size() != 1) {
                                Object objFirst = CollectionsKt___CollectionsKt.first((List<? extends Object>) list);
                                CollectionsKt___CollectionsKt.first((List<? extends Object>) list);
                                int size = list.size();
                                int i2 = 0;
                                while (i < size) {
                                    Comparable comparable = (Comparable) list.get(i);
                                    if (comparable.compareTo(objFirst) < 0) {
                                        i2 = i;
                                        objFirst = comparable;
                                    }
                                    i++;
                                }
                                if (i2 != 0) {
                                    Object objFirst2 = CollectionsKt___CollectionsKt.first((List<? extends Object>) list);
                                    list.set(0, objFirst);
                                    list.set(i2, objFirst2);
                                }
                            }
                        } else {
                            CollectionsKt__MutableCollectionsJVMKt.sort(this.LIZ);
                        }
                        normalGiftMessage = (NormalGiftMessage) CollectionsKt___CollectionsKt.first((List) this.LIZ);
                        this.LJ = normalGiftMessage;
                        this.LJFF = SystemClock.uptimeMillis();
                        i = 0;
                    } else {
                        this.LJII++;
                    }
                    this.LJI++;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("getHighMessage cache ");
                    if (i != 0) {
                        str = "success";
                    } else {
                        str = "failed";
                    }
                    sb.append(str);
                    sb.append(" size=");
                    sb.append(this.LIZ.size());
                    sb.append(" rate:");
                    sb.append(this.LJII);
                    sb.append('/');
                    sb.append(this.LJI);
                    String msg = StringBuilderCache.release(sb);
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    return normalGiftMessage;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(arrayList, iLJ);
                    Intrinsics.checkNotNullParameter(arrayList, "list");
                    this.LIZJ = true;
                }
            };
        } else {
            abstractC1638660sdR = new AbstractC1638660sdR(arrayList) { // from class: X.0sdT
                @Override // X.AbstractC1638660sdR
                public final void LIZ() {
                }

                @Override // X.AbstractC1638660sdR
                public final void LIZJ() {
                }

                @Override // X.AbstractC1638660sdR
                public final NormalGiftMessage LIZIZ() {
                    CollectionsKt__MutableCollectionsJVMKt.sort(this.LIZ);
                    return (NormalGiftMessage) CollectionsKt___CollectionsKt.first((List) this.LIZ);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(arrayList, LivePhotoEditExperiments.DEFAULT);
                    Intrinsics.checkNotNullParameter(arrayList, "list");
                }
            };
        }
        this.q = abstractC1638660sdR;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LJIILIIL() {
        /*
            r10 = this;
            com.bytedance.android.livesdk.gift.platform.business.normal.model.NormalGiftMessage r5 = r10.LIZLLL()
            r9 = 0
            if (r5 == 0) goto La2
            com.bytedance.android.livesdk.gift.platform.business.normal.model.NormalGiftMessage r1 = r10.g
            r6 = 1
            if (r1 == 0) goto L60
            boolean r0 = r1.v
            if (r0 != r6) goto L60
            r0 = 1
        L11:
            r7 = 0
            if (r0 == 0) goto L2a
            com.bytedance.android.livesdk.gift.platform.business.normal.model.NormalGiftMessage r0 = r10.h
            if (r0 == 0) goto L2a
            boolean r0 = r0.v
            if (r0 != 0) goto L2a
        L1d:
            boolean r0 = r5.v
            if (r0 == 0) goto L62
            com.bytedance.android.livesdk.gift.platform.business.normal.model.NormalGiftMessage r0 = r10.h
            if (r0 == 0) goto La2
            boolean r0 = r0.v
            if (r0 != 0) goto La2
            return r6
        L2a:
            r2 = 0
            if (r1 == 0) goto L5e
            boolean r0 = r1.v
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)
        L33:
            com.bytedance.android.livesdk.gift.platform.business.normal.model.NormalGiftMessage r0 = r10.h
            if (r0 == 0) goto L3d
            boolean r0 = r0.v
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r0)
        L3d:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r0 == 0) goto L7b
            com.bytedance.android.livesdk.gift.platform.business.normal.model.NormalGiftMessage r0 = r10.g
            if (r0 == 0) goto L5b
            long r3 = r0.getTotalMoney()
        L4b:
            com.bytedance.android.livesdk.gift.platform.business.normal.model.NormalGiftMessage r0 = r10.h
            if (r0 == 0) goto L58
            long r1 = r0.getTotalMoney()
        L53:
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 <= 0) goto L7b
            goto L1d
        L58:
            r1 = 0
            goto L53
        L5b:
            r3 = 0
            goto L4b
        L5e:
            r1 = r2
            goto L33
        L60:
            r0 = 0
            goto L11
        L62:
            com.bytedance.android.livesdk.gift.platform.business.normal.model.NormalGiftMessage r0 = r10.h
            if (r0 == 0) goto La2
            boolean r0 = r0.v
            if (r0 != 0) goto La2
            long r1 = r5.getTotalMoney()
            com.bytedance.android.livesdk.gift.platform.business.normal.model.NormalGiftMessage r0 = r10.h
            if (r0 == 0) goto L76
            long r7 = r0.getTotalMoney()
        L76:
            int r0 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1))
            if (r0 <= 0) goto La2
            return r6
        L7b:
            boolean r0 = r5.v
            if (r0 == 0) goto L89
            com.bytedance.android.livesdk.gift.platform.business.normal.model.NormalGiftMessage r0 = r10.g
            if (r0 == 0) goto La2
            boolean r0 = r0.v
            if (r0 != 0) goto La2
        L87:
            r0 = 2
            return r0
        L89:
            com.bytedance.android.livesdk.gift.platform.business.normal.model.NormalGiftMessage r0 = r10.g
            if (r0 == 0) goto La2
            boolean r0 = r0.v
            if (r0 != 0) goto La2
            long r1 = r5.getTotalMoney()
            com.bytedance.android.livesdk.gift.platform.business.normal.model.NormalGiftMessage r0 = r10.g
            if (r0 == 0) goto L9d
            long r7 = r0.getTotalMoney()
        L9d:
            int r0 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1))
            if (r0 <= 0) goto La2
            goto L87
        La2:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.tray2.GiftTrayMessageManager.LJIILIIL():int");
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x0139, code lost:
    
        if (r5 != null) goto L40;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIL() {
        /*
            Method dump skipped, instructions count: 352
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.tray2.GiftTrayMessageManager.LJIIL():void");
    }

    public static void LJIIJ(NormalGiftMessage normalGiftMessage) {
        if (normalGiftMessage == null || normalGiftMessage.v) {
            return;
        }
        normalGiftMessage.LJIL(normalGiftMessage.f6519m + normalGiftMessage.n);
        normalGiftMessage.n = 0;
    }

    public final void LJII(InterfaceC1638630sdO interfaceC1638630sdO) {
        NormalGiftMessage normalGiftMessageLIZ;
        InterfaceC1702306eo<C1638800sdf> interfaceC1702306eoZl1;
        C1638800sdf value;
        GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
        if (giftContextLIZIZ != null && (interfaceC1702306eoZl1 = giftContextLIZIZ.zl1()) != null && (value = interfaceC1702306eoZl1.getValue()) != null) {
            normalGiftMessageLIZ = value.LIZ(interfaceC1638630sdO);
        } else {
            normalGiftMessageLIZ = null;
        }
        LJI(normalGiftMessageLIZ);
    }

    public final void LIZIZ(NormalGiftMessage normalGiftMessage) {
        Long lValueOf;
        if (normalGiftMessage != null) {
            HashSet hashSet = (HashSet) ((LinkedHashMap) this.f).get(normalGiftMessage.LJIJJ());
            if (hashSet != null) {
                Iterator it = hashSet.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    NormalGiftMessage normalGiftMessage2 = (NormalGiftMessage) it.next();
                    if (normalGiftMessage2 != null) {
                        if (!Intrinsics.areEqual(this.g, normalGiftMessage2) && !Intrinsics.areEqual(this.h, normalGiftMessage2)) {
                            if (!((HashMap) this.b).containsKey(normalGiftMessage2.LJIJI())) {
                                if (((HashMap) this.d).containsKey(normalGiftMessage2.LJIJI())) {
                                }
                            }
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("can't remove since wait groupId: ");
                        sb.append(normalGiftMessage2.l);
                        sb.append(" + giftId: ");
                        ILiteGiftProtocol iLiteGiftProtocol = normalGiftMessage2.w;
                        if (iLiteGiftProtocol != null) {
                            lValueOf = Long.valueOf(iLiteGiftProtocol.getId());
                        } else {
                            lValueOf = null;
                        }
                        sb.append(lValueOf);
                        C21223317um.LIZ("GiftTrayMessageManager", StringBuilderCache.release(sb));
                        return;
                    }
                }
                Iterator it2 = hashSet.iterator();
                Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                while (it2.hasNext()) {
                    NormalGiftMessage normalGiftMessage3 = (NormalGiftMessage) it2.next();
                    if (this.e.containsKey(normalGiftMessage3.LJIJI())) {
                        this.e.remove(normalGiftMessage3.LJIJI());
                    }
                }
                this.f.remove(normalGiftMessage.LJIJJ());
            }
        }
    }

    public final void LJIIIZ(NormalGiftMessage normalGiftMessage) {
        if (Intrinsics.areEqual(this.h, normalGiftMessage)) {
            this.h = null;
        } else if (Intrinsics.areEqual(this.g, normalGiftMessage)) {
            this.g = null;
        }
        if (normalGiftMessage != null) {
            if ((normalGiftMessage instanceof C1638530sdE) && !C1638080scV.LIZIZ(normalGiftMessage)) {
                return;
            }
            if (normalGiftMessage.n == 0) {
                if (!normalGiftMessage.p && (this.e.size() <= LJ() || !((Boolean) C1646450sq0.LJJJJ.getValue(null, C1646450sq0.LIZ[42])).booleanValue())) {
                    this.e.put(normalGiftMessage.LJIJI(), normalGiftMessage);
                }
                LIZIZ(normalGiftMessage);
                return;
            }
            if (normalGiftMessage.v) {
                ((ArrayList) this.a).add(normalGiftMessage);
                ((HashMap) this.b).put(normalGiftMessage.LJIJI(), normalGiftMessage);
                return;
            }
            ((ArrayList) this.c).add(normalGiftMessage);
            ((HashMap) this.d).put(normalGiftMessage.LJIJI(), normalGiftMessage);
            this.q.LIZJ();
        }
    }

    public final void LIZ(NormalGiftMessage normalGiftMessage) {
        normalGiftMessage.h = System.currentTimeMillis();
        InterfaceC1639040se3 interfaceC1639040se3 = C1639090se8.LJ.LIZIZ;
        Long lValueOf = Long.valueOf(normalGiftMessage.a);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GiftTrayMessageManager");
        sb.append("  addMessage ");
        interfaceC1639040se3.LJFF(lValueOf, StringBuilderCache.release(sb));
        if (normalGiftMessage.v) {
            if (LJ() != -1 && ((ArrayList) this.a).size() >= LJ()) {
                NormalGiftMessage normalGiftMessage2 = (NormalGiftMessage) CollectionsKt___CollectionsKt.last((List) this.a);
                if (normalGiftMessage2.compareTo(normalGiftMessage) == 1) {
                    LJIIIIZZ(normalGiftMessage2, true);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("remove one message self size:");
                    sb2.append(((ArrayList) this.a).size());
                    C1638910sdq.LIZJ("GiftTrayMessageManager", StringBuilderCache.release(sb2));
                } else {
                    return;
                }
            }
            ((ArrayList) this.a).add(normalGiftMessage);
            if (!(normalGiftMessage instanceof C1638530sdE) || C1638080scV.LIZIZ(normalGiftMessage)) {
                ((HashMap) this.b).put(normalGiftMessage.LJIJI(), normalGiftMessage);
            }
        } else {
            if (this.o) {
                return;
            }
            if (LJ() != -1 && ((ArrayList) this.c).size() >= LJ()) {
                NormalGiftMessage normalGiftMessage3 = (NormalGiftMessage) CollectionsKt___CollectionsKt.last((List) this.c);
                if (normalGiftMessage3.compareTo(normalGiftMessage) == 1) {
                    LJIIIIZZ(normalGiftMessage3, true);
                } else {
                    return;
                }
            }
            ((ArrayList) this.c).add(normalGiftMessage);
            this.q.LIZJ();
            if (!(normalGiftMessage instanceof C1638530sdE) || C1638080scV.LIZIZ(normalGiftMessage)) {
                ((HashMap) this.d).put(normalGiftMessage.LJIJI(), normalGiftMessage);
            }
        }
        if (!this.f.containsKey(normalGiftMessage.LJIJJ())) {
            this.f.put(normalGiftMessage.LJIJJ(), new HashSet<>());
        }
        HashSet hashSet = (HashSet) ((LinkedHashMap) this.f).get(normalGiftMessage.LJIJJ());
        if (hashSet != null) {
            hashSet.add(normalGiftMessage);
        }
    }

    public final void LJI(NormalGiftMessage normalGiftMessage) {
        String strLJIJI;
        String strLJIJI2;
        SendTogetherInfo sendTogetherInfo;
        Object objLJFF;
        InterfaceC674670QRq interfaceC674670QRq;
        if (normalGiftMessage != null) {
            C1639090se8 c1639090se8 = C1639090se8.LJ;
            InterfaceC1639040se3 interfaceC1639040se3 = c1639090se8.LIZIZ;
            Long lValueOf = Long.valueOf(normalGiftMessage.a);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("GiftTrayMessageManager");
            sb.append(" newMessage run");
            interfaceC1639040se3.LJFF(lValueOf, StringBuilderCache.release(sb));
            if ((normalGiftMessage.f6520t instanceof IGiftMessage) && normalGiftMessage.LJIILLIIL().isBannedInTray()) {
                if (!normalGiftMessage.LJIILLIIL().isBannedInChat() && normalGiftMessage.p && !(normalGiftMessage instanceof C1638530sdE) && (interfaceC674670QRq = this.i) != null) {
                    interfaceC674670QRq.onGiftEndEvent(normalGiftMessage.e, normalGiftMessage.q, normalGiftMessage.b, normalGiftMessage.LJIILLIIL(), normalGiftMessage.f6519m);
                    return;
                }
                return;
            }
            Object objLJIJI = null;
            if (!C1638080scV.LIZIZ(normalGiftMessage) && (normalGiftMessage instanceof C1638530sdE)) {
                if (normalGiftMessage.p) {
                    return;
                }
                GiftScope giftScopeLIZIZ = C1650630swk.LIZIZ();
                if (giftScopeLIZIZ != null) {
                    ScopeManager.LIZ.getClass();
                    objLJFF = ScopeManager.LJFF(giftScopeLIZIZ, GiftDataStorageService.class);
                } else {
                    objLJFF = null;
                }
                GiftDataStorageService giftDataStorageService = (GiftDataStorageService) objLJFF;
                if (giftDataStorageService != null) {
                    giftDataStorageService.e += normalGiftMessage.k * normalGiftMessage.f6519m;
                }
                GiftScope giftScopeLIZIZ2 = C1650630swk.LIZIZ();
                if (giftScopeLIZIZ2 != null) {
                    ScopeManager.LIZ.getClass();
                    objLJIJI = ScopeManager.LJFF(giftScopeLIZIZ2, GiftDataStorageService.class);
                }
                GiftDataStorageService giftDataStorageService2 = (GiftDataStorageService) objLJIJI;
                if (giftDataStorageService2 != null) {
                    giftDataStorageService2.d += normalGiftMessage.k * normalGiftMessage.f6519m;
                }
                LIZ(normalGiftMessage);
            } else if (normalGiftMessage instanceof C1638570sdI) {
                LIZ(normalGiftMessage);
            } else {
                List<SeriesPlayGiftData> list = normalGiftMessage.F;
                if (list != null && !list.isEmpty()) {
                    if (!normalGiftMessage.p || LiveInfraSettingKeys.FORCE_ALLOW_REPEAT_END_SHOW_TRAY.getValue().booleanValue()) {
                        LIZ(normalGiftMessage);
                    }
                } else if (!normalGiftMessage.p && (sendTogetherInfo = normalGiftMessage.D) != null && sendTogetherInfo.getEndTime() < C946800adX.LIZIZ() / 1000) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("消息过期丢弃，message id is ");
                    sb2.append(normalGiftMessage.f6520t.getCommonData().getMessageId());
                    sb2.append(", isLocal is ");
                    sb2.append(normalGiftMessage.v);
                    C1638910sdq.LIZ("GiftTrayMessageManager", StringBuilderCache.release(sb2));
                } else if (((Boolean) C1638650sdQ.LJJIJIIJI.getValue(null, C1638650sdQ.LIZ[32])).booleanValue()) {
                    NormalGiftMessage normalGiftMessage2 = this.g;
                    if (normalGiftMessage2 != null) {
                        strLJIJI2 = normalGiftMessage2.LJIJI();
                    } else {
                        strLJIJI2 = null;
                    }
                    NormalGiftMessage normalGiftMessage3 = this.h;
                    if (normalGiftMessage3 != null) {
                        objLJIJI = normalGiftMessage3.LJIJI();
                    }
                    String strLJIJI3 = normalGiftMessage.LJIJI();
                    if (Intrinsics.areEqual(strLJIJI2, strLJIJI3)) {
                        NormalGiftMessage normalGiftMessage4 = this.g;
                        Intrinsics.checkNotNull(normalGiftMessage4);
                        LJIILJJIL(normalGiftMessage4, normalGiftMessage);
                    } else if (Intrinsics.areEqual(objLJIJI, strLJIJI3)) {
                        NormalGiftMessage normalGiftMessage5 = this.h;
                        Intrinsics.checkNotNull(normalGiftMessage5);
                        LJIILJJIL(normalGiftMessage5, normalGiftMessage);
                    } else if (((HashMap) this.b).containsKey(strLJIJI3)) {
                        NormalGiftMessage normalGiftMessage6 = (NormalGiftMessage) ((HashMap) this.b).get(strLJIJI3);
                        if (normalGiftMessage6 != null) {
                            LJIILJJIL(normalGiftMessage6, normalGiftMessage);
                        }
                    } else if (((HashMap) this.d).containsKey(strLJIJI3)) {
                        NormalGiftMessage normalGiftMessage7 = (NormalGiftMessage) ((HashMap) this.d).get(strLJIJI3);
                        if (normalGiftMessage7 != null) {
                            LJIILJJIL(normalGiftMessage7, normalGiftMessage);
                        }
                        this.q.LIZJ();
                    } else if (this.e.containsKey(strLJIJI3)) {
                        NormalGiftMessage normalGiftMessage8 = (NormalGiftMessage) ((LinkedHashMap) this.e).get(strLJIJI3);
                        if (normalGiftMessage.p) {
                            if (normalGiftMessage8 != null) {
                                LJIIJJI(normalGiftMessage8, normalGiftMessage);
                            }
                            this.e.remove(strLJIJI3);
                        } else if (normalGiftMessage8 != null) {
                            LJIILJJIL(normalGiftMessage8, normalGiftMessage);
                            this.e.remove(strLJIJI3);
                            LIZ(normalGiftMessage8);
                        }
                    } else {
                        if (normalGiftMessage.p && !(normalGiftMessage instanceof C1638530sdE)) {
                            InterfaceC674670QRq interfaceC674670QRq2 = this.i;
                            if (interfaceC674670QRq2 != null) {
                                interfaceC674670QRq2.onGiftEndEvent(normalGiftMessage.e, normalGiftMessage.q, normalGiftMessage.b, normalGiftMessage.LJIILLIIL(), normalGiftMessage.f6519m);
                            }
                            c1639090se8.LIZIZ.LJI(Long.valueOf(normalGiftMessage.a), "is IGift End");
                            return;
                        }
                        LIZ(normalGiftMessage);
                    }
                } else {
                    NormalGiftMessage normalGiftMessage9 = this.g;
                    if (normalGiftMessage9 != null) {
                        strLJIJI = normalGiftMessage9.LJIJI();
                    } else {
                        strLJIJI = null;
                    }
                    if (Intrinsics.areEqual(strLJIJI, normalGiftMessage.LJIJI())) {
                        NormalGiftMessage normalGiftMessage10 = this.g;
                        Intrinsics.checkNotNull(normalGiftMessage10);
                        LJIILJJIL(normalGiftMessage10, normalGiftMessage);
                    } else {
                        NormalGiftMessage normalGiftMessage11 = this.h;
                        if (normalGiftMessage11 != null) {
                            objLJIJI = normalGiftMessage11.LJIJI();
                        }
                        if (Intrinsics.areEqual(objLJIJI, normalGiftMessage.LJIJI())) {
                            NormalGiftMessage normalGiftMessage12 = this.h;
                            Intrinsics.checkNotNull(normalGiftMessage12);
                            LJIILJJIL(normalGiftMessage12, normalGiftMessage);
                        } else if (((HashMap) this.b).containsKey(normalGiftMessage.LJIJI())) {
                            NormalGiftMessage normalGiftMessage13 = (NormalGiftMessage) ((HashMap) this.b).get(normalGiftMessage.LJIJI());
                            if (normalGiftMessage13 != null) {
                                LJIILJJIL(normalGiftMessage13, normalGiftMessage);
                            }
                        } else if (((HashMap) this.d).containsKey(normalGiftMessage.LJIJI())) {
                            NormalGiftMessage normalGiftMessage14 = (NormalGiftMessage) ((HashMap) this.d).get(normalGiftMessage.LJIJI());
                            if (normalGiftMessage14 != null) {
                                LJIILJJIL(normalGiftMessage14, normalGiftMessage);
                            }
                            this.q.LIZJ();
                        } else if (this.e.containsKey(normalGiftMessage.LJIJI())) {
                            NormalGiftMessage normalGiftMessage15 = (NormalGiftMessage) ((LinkedHashMap) this.e).get(normalGiftMessage.LJIJI());
                            if (normalGiftMessage.p) {
                                if (normalGiftMessage15 != null) {
                                    LJIIJJI(normalGiftMessage15, normalGiftMessage);
                                }
                                this.e.remove(normalGiftMessage.LJIJI());
                            } else if (normalGiftMessage15 != null) {
                                LJIILJJIL(normalGiftMessage15, normalGiftMessage);
                                this.e.remove(normalGiftMessage.LJIJI());
                                LIZ(normalGiftMessage15);
                            }
                        } else {
                            if (normalGiftMessage.p && !(normalGiftMessage instanceof C1638530sdE)) {
                                InterfaceC674670QRq interfaceC674670QRq3 = this.i;
                                if (interfaceC674670QRq3 != null) {
                                    interfaceC674670QRq3.onGiftEndEvent(normalGiftMessage.e, normalGiftMessage.q, normalGiftMessage.b, normalGiftMessage.LJIILLIIL(), normalGiftMessage.f6519m);
                                }
                                c1639090se8.LIZIZ.LJI(Long.valueOf(normalGiftMessage.a), "is IGift End");
                                return;
                            }
                            LIZ(normalGiftMessage);
                        }
                    }
                }
            }
        } else {
            C1638910sdq.LIZJ("GiftTrayMessageManager", "newMessage is null");
        }
        if (this.j) {
            LJIIL();
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("mHasIdleTray is false,skip.. queue size:");
        sb3.append(LJFF());
        C1638910sdq.LIZJ("GiftTrayMessageManager", StringBuilderCache.release(sb3));
    }

    public final void LJIILJJIL(NormalGiftMessage normalGiftMessage, NormalGiftMessage normalGiftMessage2) {
        InterfaceC1639040se3 interfaceC1639040se3 = C1639090se8.LJ.LIZIZ;
        Long lValueOf = Long.valueOf(normalGiftMessage2.a);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GiftTrayMessageManager");
        sb.append("  updateMessage ");
        interfaceC1639040se3.LJI(lValueOf, StringBuilderCache.release(sb));
        normalGiftMessage.h = System.currentTimeMillis();
        if (normalGiftMessage.p) {
            if (!normalGiftMessage2.p) {
                normalGiftMessage.p = false;
                normalGiftMessage.q = "";
                normalGiftMessage.LJIJJLI(normalGiftMessage2);
                return;
            }
            return;
        }
        if (normalGiftMessage2.p) {
            LJIIJJI(normalGiftMessage, normalGiftMessage2);
            return;
        }
        if (normalGiftMessage2.p) {
            return;
        }
        normalGiftMessage.LJIILLIIL().setTrayInfo(normalGiftMessage2.LJIILLIIL().getTrayInfo());
        if (!Intrinsics.areEqual(normalGiftMessage, this.g) && !Intrinsics.areEqual(normalGiftMessage, this.h) && !normalGiftMessage.v) {
            normalGiftMessage.LJIL(normalGiftMessage.f6519m + normalGiftMessage.n);
            normalGiftMessage.n = 0;
            normalGiftMessage.LJIJJLI(normalGiftMessage2);
            return;
        }
        normalGiftMessage.LJIJJLI(normalGiftMessage2);
    }

    public final void LJIIIIZZ(NormalGiftMessage normalGiftMessage, boolean z) {
        if (normalGiftMessage != null) {
            C1639090se8.LJ.LIZIZ.LJFF(Long.valueOf(normalGiftMessage.a), "removeOneMessage");
            if (z && this.p) {
                int iLastIndexOf = ((ArrayList) this.a).lastIndexOf(normalGiftMessage);
                if (iLastIndexOf != -1 && iLastIndexOf < ((ArrayList) this.a).size()) {
                    ((ArrayList) this.a).remove(iLastIndexOf);
                }
                int iLastIndexOf2 = ((ArrayList) this.c).lastIndexOf(normalGiftMessage);
                if (iLastIndexOf2 != -1 && iLastIndexOf2 < ((ArrayList) this.c).size()) {
                    ((ArrayList) this.c).remove(iLastIndexOf2);
                    this.q.LIZJ();
                }
            } else {
                if (((ArrayList) this.a).contains(normalGiftMessage)) {
                    ((ArrayList) this.a).remove(normalGiftMessage);
                }
                if (((ArrayList) this.c).contains(normalGiftMessage)) {
                    ((ArrayList) this.c).remove(normalGiftMessage);
                    this.q.LIZJ();
                }
            }
            if (((HashMap) this.b).containsKey(normalGiftMessage.LJIJI())) {
                ((HashMap) this.b).remove(normalGiftMessage.LJIJI());
            }
            if (((HashMap) this.d).containsKey(normalGiftMessage.LJIJI())) {
                ((HashMap) this.d).remove(normalGiftMessage.LJIJI());
            }
        }
        LIZIZ(normalGiftMessage);
    }

    public final void LJIIJJI(NormalGiftMessage normalGiftMessage, NormalGiftMessage normalGiftMessage2) {
        Object objLJFF;
        C1639090se8.LJ.LIZIZ.LJI(Long.valueOf(normalGiftMessage2.a), "tag end");
        normalGiftMessage.p = true;
        normalGiftMessage.q = normalGiftMessage2.q;
        HashSet hashSet = (HashSet) ((LinkedHashMap) this.f).get(normalGiftMessage2.LJIJJ());
        if (hashSet != null) {
            Iterator it = hashSet.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                ((NormalGiftMessage) it.next()).p = true;
            }
        }
        LIZIZ(normalGiftMessage);
        GiftScope giftScopeLIZIZ = C1650630swk.LIZIZ();
        if (giftScopeLIZIZ != null) {
            ScopeManager.LIZ.getClass();
            objLJFF = ScopeManager.LJFF(giftScopeLIZIZ, GiftDataStorageService.class);
        } else {
            objLJFF = null;
        }
        GiftDataStorageService giftDataStorageService = (GiftDataStorageService) objLJFF;
        if (giftDataStorageService != null) {
            giftDataStorageService.d += normalGiftMessage2.k * normalGiftMessage2.f6519m;
        }
        if (!(normalGiftMessage2 instanceof C1638530sdE)) {
            InterfaceC674670QRq interfaceC674670QRq = this.i;
            if (interfaceC674670QRq != null) {
                interfaceC674670QRq.onGiftEndEvent(normalGiftMessage2.e, normalGiftMessage2.q, normalGiftMessage2.b, normalGiftMessage2.LJIILLIIL(), normalGiftMessage2.f6519m);
            }
            if (normalGiftMessage.v) {
                C1641790siU.LJIIL(normalGiftMessage2);
            }
        }
    }
}
