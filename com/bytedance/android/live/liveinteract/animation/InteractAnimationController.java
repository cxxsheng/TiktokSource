package com.bytedance.android.live.liveinteract.animation;

import X.C0AD5;
import X.C0CIP;
import X.C0Q6W;
import X.C0QFO;
import X.C0QFP;
import X.C0QG7;
import X.C0QGB;
import X.C0QGC;
import X.C0QGD;
import X.C0QGG;
import X.C0QGT;
import X.C0QGU;
import X.C0QGZ;
import X.C0QHI;
import X.C1683506bm;
import X.C1895140zJ7;
import X.C1895240zJH;
import X.C309360Bxj;
import X.C671670QGc;
import X.C671740QGj;
import X.C671750QGk;
import X.C671780QGn;
import X.C671830QGs;
import X.C671870QGw;
import X.C671890QGy;
import X.InterfaceC1162204Zt;
import X.InterfaceC1604770rkm;
import X.InterfaceC1702406ep;
import X.InterfaceC1891990zE2;
import X.InterfaceC212618182j;
import X.InterfaceC671650QGa;
import X.InterfaceC671700QGf;
import X.InterfaceC671790QGo;
import Y.AComparatorS57S0000000_3;
import android.graphics.PointF;
import android.text.TextUtils;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.broadcastgame.api.interactgame.IGameDataService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.utils.EPointF;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.GiftMetaInfo;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomInteractEmoji;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.MultiLinkScriptInfo;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.TalkRoomInteractEmoji;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.TaskState;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.InteractGiftEmojiConfig;
import com.bytedance.android.livesdk.config.InteractGiftScoreLimitConfig;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.message.model.ILinkMicDynamicEmojiMessage;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes8.dex */
public final class InteractAnimationController implements OnMessageListener, InterfaceC671700QGf, InterfaceC671650QGa, Observer<KVData> {
    public final DataCenter a;
    public InterfaceC1891990zE2 b;
    public final ConcurrentHashMap<String, C0QGU> c;
    public ArrayList<ILinkPlayerInfoBridge> d;
    public boolean e;
    public final CompositeDisposable f;

    @Override // X.InterfaceC671650QGa
    public final boolean LIZ() {
        return ((InteractGiftEmojiConfig) C0Q6W.H1.getValue(null, C0Q6W.LIZ[369])).getSupportScenes().contains(Integer.valueOf(((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene()));
    }

    @Override // X.InterfaceC671650QGa
    public final boolean LIZIZ() {
        boolean z;
        IGameDataService iGameDataServiceLIZ;
        InterfaceC1162204Zt<Boolean> clearScreen;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtBl1;
        C0QFP.f.getClass();
        C0QFP c0qfpLIZ = C0QFO.LIZ();
        if (c0qfpLIZ != null && (interfaceC1162204ZtBl1 = c0qfpLIZ.bl1()) != null && interfaceC1162204ZtBl1.getValue().booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        C0QGB.LJJJI.getClass();
        C0QGB c0qgbLIZ = C0QGC.LIZ();
        if (this.b == null || (z && (iGameDataServiceLIZ = C309360Bxj.LIZ()) != null && (clearScreen = iGameDataServiceLIZ.getClearScreen()) != null && clearScreen.getValue().booleanValue())) {
            return false;
        }
        if (c0qgbLIZ != null && c0qgbLIZ.P3("")) {
            return false;
        }
        return true;
    }

    public final void LJIIJJI() {
        InterfaceC1702406ep<IMessageManager> interfaceC1702406epLJIIL;
        for (C0QGU c0qgu : this.c.values()) {
            if (c0qgu != null) {
                c0qgu.LIZJ();
            }
        }
        ((ArrayList) C1895140zJ7.LIZ).clear();
        C0CIP c0cipLIZIZ = C309360Bxj.LIZIZ();
        if (c0cipLIZIZ != null && (interfaceC1702406epLJIIL = c0cipLIZIZ.LJIIL()) != null) {
            interfaceC1702406epLJIIL.LIZ(new ALambdaS899S0100000_15(this, 105));
        }
        this.b = null;
        this.c.clear();
    }

    public final void LJIIL() {
        this.e = true;
        Iterator<C0QGU> it = this.c.values().iterator();
        while (true) {
            Integer numValueOf = null;
            if (!it.hasNext()) {
                break;
            }
            C0QGU next = it.next();
            if (next != null) {
                C671740QGj c671740QGj = next.LIZIZ;
                synchronized (c671740QGj) {
                    Iterator<InterfaceC671790QGo> it2 = c671740QGj.LIZIZ.iterator();
                    Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                    while (it2.hasNext()) {
                        it2.next().recycle();
                    }
                    c671740QGj.LIZIZ.clear();
                    Set<Integer> setKeySet = c671740QGj.LIZJ.LIZ.keySet();
                    Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
                    Object objClone = CollectionsKt___CollectionsKt.toHashSet(setKeySet).clone();
                    Intrinsics.checkNotNull(objClone, "null cannot be cast to non-null type java.util.HashSet<kotlin.Int>");
                    c671740QGj.LJI = (HashSet) objClone;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("InteractAnimation.InteractionAnimationExecutor_");
                    sb.append(c671740QGj.LJFF);
                    String strRelease = StringBuilderCache.release(sb);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("stop waitingTaskType size : ");
                    HashSet<Integer> hashSet = c671740QGj.LJI;
                    if (hashSet != null) {
                        numValueOf = Integer.valueOf(hashSet.size());
                    }
                    sb2.append(numValueOf);
                    ALogger.d(strRelease, StringBuilderCache.release(sb2));
                    HashSet<Integer> hashSet2 = c671740QGj.LJI;
                    if (hashSet2 != null) {
                        Iterator<Integer> it3 = hashSet2.iterator();
                        Intrinsics.checkNotNullExpressionValue(it3, "iterator(...)");
                        while (it3.hasNext()) {
                            Integer next2 = it3.next();
                            Intrinsics.checkNotNullExpressionValue(next2, "next(...)");
                            int iIntValue = next2.intValue();
                            TransmitHandler transmitHandler = c671740QGj.LJ;
                            if (transmitHandler != null) {
                                QmiHandler.removeMessages2(transmitHandler, iIntValue | 256);
                            }
                        }
                    }
                }
            }
        }
        this.b = null;
        for (C0QGU c0qgu : this.c.values()) {
            if (c0qgu != null) {
                c0qgu.LIZLLL();
            }
        }
    }

    @Override // X.InterfaceC671650QGa
    public final PointF LIZJ(String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        InterfaceC1891990zE2 interfaceC1891990zE2 = this.b;
        if (interfaceC1891990zE2 != null) {
            return interfaceC1891990zE2.Ud(userId);
        }
        return null;
    }

    @Override // X.InterfaceC671700QGf
    public final void LJ(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        C0QGU c0qgu = this.c.get(id);
        if (c0qgu != null) {
            c0qgu.LIZJ();
        }
        this.c.remove(id);
        if (this.c.size() == 0) {
            ((InterfaceC1604770rkm) ServiceManager.LJIIJ(InterfaceC1604770rkm.class)).LJIIZILJ(false);
        }
    }

    public final C0QGU LJIIIZ(String animationId) {
        Intrinsics.checkNotNullParameter(animationId, "animationId");
        if (this.c.get(animationId) != null) {
            C0QGU c0qgu = this.c.get(animationId);
            Intrinsics.checkNotNull(c0qgu);
            return c0qgu;
        }
        C0QGU c0qgu2 = new C0QGU(animationId, this);
        c0qgu2.LIZ(this.b);
        this.c.put(animationId, c0qgu2);
        return c0qgu2;
    }

    public final boolean LJIIJ(int i) {
        for (C0QGU c0qgu : this.c.values()) {
            if (c0qgu != null && c0qgu.LIZIZ.LIZ(i)) {
                return true;
            }
        }
        return false;
    }

    public InteractAnimationController(DataCenter dataCenter) {
        InterfaceC1702406ep<IMessageManager> interfaceC1702406epLJIIL;
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.a = dataCenter;
        this.c = new ConcurrentHashMap<>();
        this.f = new CompositeDisposable();
        C0CIP c0cipLIZIZ = C309360Bxj.LIZIZ();
        if (c0cipLIZIZ != null && (interfaceC1702406epLJIIL = c0cipLIZIZ.LJIIL()) != null) {
            interfaceC1702406epLJIIL.LIZ(new ALambdaS899S0100000_15(this, 104));
        }
        dataCenter.observe("data_online_changed_list", this);
        ArrayList<ILinkPlayerInfoBridge> arrayList = (ArrayList) dataCenter.get("data_online_changed_list", (String) new ArrayList());
        if (arrayList != null && arrayList.size() > 1) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new AComparatorS57S0000000_3(5));
        }
        this.d = arrayList;
    }

    @Override // X.InterfaceC671650QGa
    public final void LIZLLL(int i) {
        for (C0QGU c0qgu : this.c.values()) {
            if (c0qgu != null) {
                C671740QGj c671740QGj = c0qgu.LIZIZ;
                Iterator<InterfaceC671790QGo> it = c671740QGj.LIZIZ.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    InterfaceC671790QGo next = it.next();
                    if (next.getType() == i) {
                        next.recycle();
                        c671740QGj.LIZIZ.remove(next);
                    }
                }
                for (CopyOnWriteArrayList<InterfaceC671790QGo> copyOnWriteArrayList : c671740QGj.LIZJ.LIZ.values()) {
                    if (copyOnWriteArrayList != null) {
                        Iterator<InterfaceC671790QGo> it2 = copyOnWriteArrayList.iterator();
                        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                        while (it2.hasNext()) {
                            InterfaceC671790QGo next2 = it2.next();
                            if (next2.getType() == i) {
                                next2.recycle();
                                copyOnWriteArrayList.remove(next2);
                            }
                        }
                    }
                }
            }
        }
    }

    public final void LJIIIIZZ(int i) {
        for (C0QGU c0qgu : this.c.values()) {
            if (c0qgu != null) {
                C671740QGj c671740QGj = c0qgu.LIZIZ;
                Iterator<InterfaceC671790QGo> it = c671740QGj.LIZIZ.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    InterfaceC671790QGo next = it.next();
                    if (next.getType() == i) {
                        next.recycle();
                        c671740QGj.LIZIZ.remove(next);
                    }
                }
            }
        }
    }

    public final void LJI(InterfaceC1891990zE2 provider) {
        Integer numValueOf;
        HashSet<Integer> hashSet;
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.b = provider;
        for (C0QGU c0qgu : this.c.values()) {
            if (c0qgu != null) {
                c0qgu.LIZ(this.b);
            }
        }
        if (this.e) {
            this.e = false;
            for (C0QGU c0qgu2 : this.c.values()) {
                if (c0qgu2 != null) {
                    C671740QGj c671740QGj = c0qgu2.LIZIZ;
                    c671740QGj.getClass();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("InteractAnimation.InteractionAnimationExecutor_");
                    sb.append(c671740QGj.LJFF);
                    String strRelease = StringBuilderCache.release(sb);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("resume waitingTaskType size : ");
                    HashSet<Integer> hashSet2 = c671740QGj.LJI;
                    if (hashSet2 != null) {
                        numValueOf = Integer.valueOf(hashSet2.size());
                    } else {
                        numValueOf = null;
                    }
                    sb2.append(numValueOf);
                    ALogger.d(strRelease, StringBuilderCache.release(sb2));
                    if (c671740QGj.LIZJ.LIZIZ() > 0 && (hashSet = c671740QGj.LJI) != null && !hashSet.isEmpty()) {
                        HashSet<Integer> hashSet3 = c671740QGj.LJI;
                        Intrinsics.checkNotNull(hashSet3);
                        Iterator<Integer> it = hashSet3.iterator();
                        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                        while (it.hasNext()) {
                            Integer next = it.next();
                            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                            int iIntValue = next.intValue();
                            TransmitHandler transmitHandler = c671740QGj.LJ;
                            if (transmitHandler != null) {
                                transmitHandler.sendEmptyMessage(iIntValue | 256);
                            }
                        }
                        c671740QGj.LJI = null;
                    }
                }
            }
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        IBaseUser fromUser;
        String idString;
        IBaseUser toUser;
        String idString2;
        C0AD5 dynamicEmoji;
        String idString3;
        String idString4;
        String idString5;
        IBaseUser toUser2;
        String idString6;
        C0AD5 dynamicEmoji2;
        if (LJIIJ(3)) {
            return;
        }
        InterfaceC1162204Zt<Integer> cleanMode = C309360Bxj.LJIIJ().getCleanMode();
        if ((cleanMode == null || cleanMode.getValue().intValue() == 0) && (iMessage instanceof ILinkMicDynamicEmojiMessage)) {
            ILinkMicDynamicEmojiMessage iLinkMicDynamicEmojiMessage = (ILinkMicDynamicEmojiMessage) iMessage;
            if (iLinkMicDynamicEmojiMessage.isInteractEmoji()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("consumeInteractEmojiMessage fromUser ");
                IBaseUser fromUser2 = iLinkMicDynamicEmojiMessage.getFromUser();
                Boolean boolValueOf = null;
                if (fromUser2 != null) {
                    idString3 = fromUser2.getIdString();
                } else {
                    idString3 = null;
                }
                sb.append(idString3);
                sb.append(" toUserId ");
                IBaseUser toUser3 = iLinkMicDynamicEmojiMessage.getToUser();
                if (toUser3 != null) {
                    idString4 = toUser3.getIdString();
                } else {
                    idString4 = null;
                }
                sb.append(idString4);
                C671670QGc.LIZ("InteractAnimation.InteractAnimationController", StringBuilderCache.release(sb));
                IBaseUser fromUser3 = iLinkMicDynamicEmojiMessage.getFromUser();
                if (fromUser3 != null && (idString5 = fromUser3.getIdString()) != null && (toUser2 = iLinkMicDynamicEmojiMessage.getToUser()) != null && (idString6 = toUser2.getIdString()) != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("consumeInteractEmojiMessage isCanConsume : ");
                    InterfaceC1891990zE2 interfaceC1891990zE2 = this.b;
                    if (interfaceC1891990zE2 != null) {
                        boolValueOf = Boolean.valueOf(interfaceC1891990zE2.x7(idString5, idString6));
                    }
                    sb2.append(boolValueOf);
                    C671670QGc.LIZ("InteractAnimation.InteractAnimationController", StringBuilderCache.release(sb2));
                    InterfaceC1891990zE2 interfaceC1891990zE22 = this.b;
                    if (interfaceC1891990zE22 != null && interfaceC1891990zE22.x7(idString5, idString6) && (dynamicEmoji2 = iLinkMicDynamicEmojiMessage.getDynamicEmoji()) != null) {
                        C671750QGk c671750QGkLIZIZ = LJIIIZ(idString5).LIZIZ(dynamicEmoji2);
                        c671750QGkLIZIZ.LJFF = 1;
                        c671750QGkLIZIZ.LIZIZ = idString5;
                        c671750QGkLIZIZ.LIZJ = idString6;
                        c671750QGkLIZIZ.LIZ();
                        return;
                    }
                    return;
                }
                return;
            }
            if (iLinkMicDynamicEmojiMessage.isFriendTreeInteractEmoji() && (fromUser = iLinkMicDynamicEmojiMessage.getFromUser()) != null && (idString = fromUser.getIdString()) != null && (toUser = iLinkMicDynamicEmojiMessage.getToUser()) != null && (idString2 = toUser.getIdString()) != null && (dynamicEmoji = iLinkMicDynamicEmojiMessage.getDynamicEmoji()) != null) {
                C671750QGk c671750QGkLIZIZ2 = LJIIIZ(idString).LIZIZ(dynamicEmoji);
                c671750QGkLIZIZ2.LJFF = 2;
                c671750QGkLIZIZ2.LIZIZ = idString;
                c671750QGkLIZIZ2.LIZJ = idString2;
                c671750QGkLIZIZ2.LIZ();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [T, java.util.ArrayList] */
    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String key;
        boolean z;
        String idString;
        String idString2;
        KVData kVData = (KVData) obj;
        if (kVData != null) {
            key = kVData.getKey();
        } else {
            key = null;
        }
        if (Intrinsics.areEqual(key, "data_online_changed_list")) {
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            Object data = kVData.getData();
            T arrayList = data;
            if (data == null) {
                arrayList = new ArrayList();
            }
            objectRef.element = arrayList;
            final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            objectRef2.element = new ArrayList();
            ArrayList arrayList2 = (ArrayList) objectRef.element;
            if (arrayList2 != null && arrayList2.size() > 1) {
                CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList2, new AComparatorS57S0000000_3(6));
            }
            ArrayList<ILinkPlayerInfoBridge> arrayList3 = this.d;
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                ArrayList<ILinkPlayerInfoBridge> arrayList4 = this.d;
                Intrinsics.checkNotNull(arrayList4);
                Iterator<ILinkPlayerInfoBridge> it = arrayList4.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    ILinkPlayerInfoBridge next = it.next();
                    Iterable iterable = (Iterable) objectRef.element;
                    ArrayList arrayList5 = new ArrayList();
                    for (Object obj2 : iterable) {
                        ILinkPlayerInfoBridge iLinkPlayerInfoBridge = (ILinkPlayerInfoBridge) obj2;
                        if (iLinkPlayerInfoBridge.getUserPosition() == next.getUserPosition()) {
                            IBaseUser user = iLinkPlayerInfoBridge.getUser();
                            if (user != null) {
                                idString = user.getIdString();
                            } else {
                                idString = null;
                            }
                            IBaseUser user2 = next.getUser();
                            if (user2 != null) {
                                idString2 = user2.getIdString();
                            } else {
                                idString2 = null;
                            }
                            if (Intrinsics.areEqual(idString, idString2)) {
                                arrayList5.add(obj2);
                            }
                        }
                    }
                    if (arrayList5.isEmpty()) {
                        ((ArrayList) objectRef2.element).add(next);
                    }
                }
            }
            ALogger.d("InteractAnimation.InteractAnimationController", new InterfaceC212618182j() { // from class: X.0QGW
                @Override // X.InterfaceC212618182j
                public final String generate() {
                    ArrayList<String> arrayListLIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onlineListChanged new : ");
                    sb.append(C1683506bm.LIZ(objectRef.element));
                    sb.append("  old : ");
                    ArrayList<ILinkPlayerInfoBridge> arrayList6 = this.d;
                    if (arrayList6 != null) {
                        arrayListLIZ = C1683506bm.LIZ(arrayList6);
                    } else {
                        arrayListLIZ = null;
                    }
                    sb.append(arrayListLIZ);
                    sb.append("  offline : ");
                    sb.append(C1683506bm.LIZ(objectRef2.element));
                    return StringBuilderCache.release(sb);
                }
            });
            for (C0QGU c0qgu : this.c.values()) {
                Iterator<String> it2 = C1683506bm.LIZ((ArrayList) objectRef2.element).iterator();
                Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                while (it2.hasNext()) {
                    String next2 = it2.next();
                    Intrinsics.checkNotNullExpressionValue(next2, "next(...)");
                    if (c0qgu != null) {
                        C671740QGj c671740QGj = c0qgu.LIZIZ;
                        c671740QGj.getClass();
                        Iterator<InterfaceC671790QGo> it3 = c671740QGj.LIZIZ.iterator();
                        Intrinsics.checkNotNullExpressionValue(it3, "iterator(...)");
                        while (it3.hasNext()) {
                            InterfaceC671790QGo next3 = it3.next();
                            if (Intrinsics.areEqual(next3.getToUserId(), next2)) {
                                next3.recycle();
                            }
                        }
                        C671780QGn c671780QGn = c671740QGj.LIZJ;
                        c671780QGn.getClass();
                        ArrayList arrayList6 = new ArrayList();
                        for (CopyOnWriteArrayList<InterfaceC671790QGo> copyOnWriteArrayList : c671780QGn.LIZ.values()) {
                            if (copyOnWriteArrayList != null) {
                                Iterator<InterfaceC671790QGo> it4 = copyOnWriteArrayList.iterator();
                                Intrinsics.checkNotNullExpressionValue(it4, "iterator(...)");
                                while (it4.hasNext()) {
                                    InterfaceC671790QGo next4 = it4.next();
                                    if (Intrinsics.areEqual(next4.getToUserId(), next2)) {
                                        copyOnWriteArrayList.remove(next4);
                                        arrayList6.add(next4);
                                    }
                                }
                            }
                        }
                        Iterator it5 = arrayList6.iterator();
                        Intrinsics.checkNotNullExpressionValue(it5, "iterator(...)");
                        while (it5.hasNext()) {
                            Object next5 = it5.next();
                            Intrinsics.checkNotNullExpressionValue(next5, "next(...)");
                            ((InterfaceC671790QGo) next5).recycle();
                        }
                    }
                }
            }
            this.d = (ArrayList) objectRef.element;
        }
    }

    public final void LJII(GiftMetaInfo giftMetaInfo, ITalkRoomInteractEmoji iTalkRoomInteractEmoji, C0QHI c0qhi, C671870QGw c671870QGw, C671830QGs c671830QGs, int i) {
        iTalkRoomInteractEmoji.setRevenueData(new C671890QGy(c0qhi, giftMetaInfo, c671870QGw, c671830QGs));
        C671750QGk c671750QGkLIZIZ = LJIIIZ(giftMetaInfo.LIZ).LIZIZ(iTalkRoomInteractEmoji);
        List<String> userIDs = c671830QGs.LIZIZ;
        Intrinsics.checkNotNullParameter(userIDs, "userIDs");
        ((ArrayList) c671750QGkLIZIZ.LIZLLL).clear();
        ((ArrayList) c671750QGkLIZIZ.LIZLLL).addAll(userIDs);
        c671750QGkLIZIZ.LJIIIIZZ = c671830QGs.LIZJ;
        if (i != 1) {
            if (i == 2) {
                c671750QGkLIZIZ.LJFF = 4;
            }
        } else {
            c671750QGkLIZIZ.LJFF = 3;
        }
        c671750QGkLIZIZ.LIZ();
    }

    @Override // X.InterfaceC671650QGa
    public final void LJFF(final C0QGT c0qgt, final GiftMetaInfo giftInfo, final C671870QGw c671870QGw, TalkRoomInteractEmoji talkRoomInteractEmoji, String str, MultiLinkScriptInfo multiLinkScriptInfo, C671830QGs positionInfo) {
        int iFe;
        C0QGZ c0qgz;
        String str2;
        String str3;
        Intrinsics.checkNotNullParameter(giftInfo, "giftInfo");
        Intrinsics.checkNotNullParameter(positionInfo, "positionInfo");
        if (new SSettingKey<List<? extends Integer>>() { // from class: X.01jB
            {
                CollectionsKt__CollectionsKt.arrayListOf(62, 61);
                CollectionsKt__CollectionsKt.arrayListOf(62, 61);
            }
        }.getValue().contains(Integer.valueOf(((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentUiLayout()))) {
            C671670QGc.LIZ("InteractAnimation.InteractAnimationController", "executeFlyMicAnimation#animation not support");
            return;
        }
        final int i = giftInfo.LIZLLL;
        if (i == 2 && !((InteractGiftScoreLimitConfig) C0Q6W.n3.getValue(null, C0Q6W.LIZ[452])).getScenes().contains(Integer.valueOf(((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene()))) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("executeFlyMicAnimation#animation not enable,gift:");
            sb.append(giftInfo);
            C671670QGc.LIZ("InteractAnimation.InteractAnimationController", StringBuilderCache.release(sb));
            c0qgt.LIZJ(giftInfo, TaskState.CANCEL);
            C0QGG c0qgg = new C0QGG();
            c0qgg.LIZ = "performance_ban";
            c0qgg.LIZIZ = giftInfo.getGift();
            c0qgg.LJ = giftInfo;
            C0QG7.LIZIZ(new C0QGD(c0qgg));
            return;
        }
        Object obj = this.a.get("data_online_changed_list", (String) new ArrayList());
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        ArrayList<String> arrayListLIZ = C1683506bm.LIZ((ArrayList) obj);
        InterfaceC1891990zE2 interfaceC1891990zE2 = this.b;
        if (interfaceC1891990zE2 != null) {
            String str4 = (String) CollectionsKt___CollectionsKt.getOrNull(giftInfo.getReceiverUids(), 0);
            if (str4 == null) {
                str4 = "0";
            }
            iFe = interfaceC1891990zE2.Fe(str4);
        } else {
            iFe = 0;
        }
        InterfaceC1891990zE2 interfaceC1891990zE22 = this.b;
        if (interfaceC1891990zE22 != null && !interfaceC1891990zE22.D6(iFe)) {
            c0qgt.LIZJ(giftInfo, TaskState.CANCEL);
            return;
        }
        C0QGZ.LIZ.getClass();
        ReadOnlyProperty readOnlyProperty = C0Q6W.o3;
        KProperty<?>[] kPropertyArr = C0Q6W.LIZ;
        if (((Boolean) readOnlyProperty.getValue(null, kPropertyArr[453])).booleanValue()) {
            c0qgz = new C0QGZ() { // from class: X.0QGV
                @Override // X.C0QGZ
                public final C671830QGs LIZ(InterfaceC1891990zE2 interfaceC1891990zE23, GiftMetaInfo giftInfo2, C671830QGs positionInfo2, ArrayList<String> onlineList) {
                    EPointF ePointFUd;
                    Intrinsics.checkNotNullParameter(giftInfo2, "giftInfo");
                    Intrinsics.checkNotNullParameter(positionInfo2, "positionInfo");
                    Intrinsics.checkNotNullParameter(onlineList, "onlineList");
                    String senderUid = giftInfo2.getSenderUid();
                    if (senderUid == null) {
                        return positionInfo2;
                    }
                    C671830QGs c671830QGs = new C671830QGs(positionInfo2.LIZ, positionInfo2.LIZIZ, positionInfo2.LIZJ);
                    if (onlineList.contains(senderUid)) {
                        if (interfaceC1891990zE23 != null) {
                            ePointFUd = interfaceC1891990zE23.Ud(senderUid);
                        } else {
                            ePointFUd = null;
                        }
                        c671830QGs.LIZ = ePointFUd;
                        c671830QGs.LIZLLL = true;
                    }
                    return c671830QGs;
                }
            };
        } else {
            c0qgz = new C0QGZ() { // from class: X.0QGY
                @Override // X.C0QGZ
                public final C671830QGs LIZ(InterfaceC1891990zE2 interfaceC1891990zE23, GiftMetaInfo giftInfo2, C671830QGs positionInfo2, ArrayList<String> onlineList) {
                    Intrinsics.checkNotNullParameter(giftInfo2, "giftInfo");
                    Intrinsics.checkNotNullParameter(positionInfo2, "positionInfo");
                    Intrinsics.checkNotNullParameter(onlineList, "onlineList");
                    return positionInfo2;
                }
            };
        }
        final C671830QGs c671830QGsLIZ = c0qgz.LIZ(this.b, giftInfo, positionInfo, arrayListLIZ);
        List<String> list = c671830QGsLIZ.LIZIZ;
        List<String> list2 = CollectionsKt___CollectionsKt.toList(CollectionsKt___CollectionsKt.intersect(list, CollectionsKt___CollectionsKt.toSet(arrayListLIZ)));
        if (list2.isEmpty()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("executeFlyMicAnimation#no receiver.gift:");
            sb2.append(giftInfo);
            sb2.append(".onlineList:");
            sb2.append(arrayListLIZ);
            sb2.append(",receiverList:");
            sb2.append(list);
            C671670QGc.LIZ("InteractAnimation.InteractAnimationController", StringBuilderCache.release(sb2));
            c0qgt.LIZJ(giftInfo, TaskState.CANCEL);
            C0QGG c0qgg2 = new C0QGG();
            c0qgg2.LIZ = "no_receiver";
            c0qgg2.LJ = giftInfo;
            c0qgg2.LIZIZ = giftInfo.getGift();
            C0QG7.LIZIZ(new C0QGD(c0qgg2));
            return;
        }
        giftInfo.setReceiverUids(list2);
        if (IsNotNullOrEmptyKt.isNotNullOrEmpty(giftInfo.getSchema()) && (IsNotNullOrEmptyKt.isNotNullOrEmpty(giftInfo.getScript()) || (str3 = giftInfo.LJII) == null || str3.length() == 0)) {
            if (((Boolean) C0Q6W.m3.getValue(null, kPropertyArr[451])).booleanValue() && ((str2 = giftInfo.LJII) == null || str2.length() == 0)) {
                c0qgt.LIZJ(giftInfo, TaskState.COMPLETE);
                C0QGG c0qgg3 = new C0QGG();
                c0qgg3.LIZ = "doulite_ban";
                c0qgg3.LJ = giftInfo;
                c0qgg3.LIZIZ = giftInfo.getGift();
                C0QG7.LIZIZ(new C0QGD(c0qgg3));
                return;
            }
            C0QGB.LJJJI.getClass();
            C0QGB c0qgbLIZ = C0QGC.LIZ();
            if (c0qgbLIZ != null) {
                c0qgbLIZ.Ee(c0qgt, giftInfo, c671870QGw, talkRoomInteractEmoji, str, c671830QGsLIZ, multiLinkScriptInfo, this.b);
                return;
            }
            c0qgt.LIZJ(giftInfo, TaskState.COMPLETE);
            C0QGG c0qgg4 = new C0QGG();
            c0qgg4.LIZ = "service_empty";
            c0qgg4.LJ = giftInfo;
            c0qgg4.LIZIZ = giftInfo.getGift();
            C0QG7.LIZIZ(new C0QGD(c0qgg4));
            return;
        }
        String str5 = giftInfo.LJII;
        if (str5 != null && str5.length() > 0) {
            ALogger.e("InteractAnimation.InteractAnimationController", "buildAndExecuteTask.start InteractEffect");
            if (LJIIJ(1)) {
                ALogger.d("InteractAnimation.InteractAnimationController", "cancel emoji animation when play 3D gift");
                LJIIIIZZ(1);
            }
            if (LJIIJ(2)) {
                ALogger.d("InteractAnimation.InteractAnimationController", "cancel reward emoji animation when play 3D gift");
                LJIIIIZZ(2);
            }
            ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).start3DAnim(c0qgt, giftInfo, c671870QGw, talkRoomInteractEmoji, str, c671830QGsLIZ, multiLinkScriptInfo, this.b);
            return;
        }
        if (TextUtils.isEmpty(str)) {
            if (talkRoomInteractEmoji == null) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("executeFlyMicAnimation#no resources.gift:");
                sb3.append(giftInfo);
                C671670QGc.LIZ("InteractAnimation.InteractAnimationController", StringBuilderCache.release(sb3));
                c0qgt.LIZJ(giftInfo, TaskState.CANCEL);
                C0QGG c0qgg5 = new C0QGG();
                c0qgg5.LIZ = "no_resource";
                c0qgg5.LJ = giftInfo;
                c0qgg5.LIZIZ = giftInfo.getGift();
                C0QG7.LIZIZ(new C0QGD(c0qgg5));
                return;
            }
        } else if (talkRoomInteractEmoji == null) {
            C1895240zJH c1895240zJH = new C1895240zJH();
            Intrinsics.checkNotNull(str);
            c1895240zJH.LIZ(str, this.f, new Function2<Boolean, ITalkRoomInteractEmoji, Unit>() { // from class: com.bytedance.android.live.liveinteract.animation.InteractAnimationController$executeFlyMicAnimation$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, ITalkRoomInteractEmoji iTalkRoomInteractEmoji) {
                    ITalkRoomInteractEmoji iTalkRoomInteractEmoji2 = iTalkRoomInteractEmoji;
                    if (bool.booleanValue() && iTalkRoomInteractEmoji2 != null) {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("executeFlyMicAnimation#exe async success.gift:");
                        sb4.append(giftInfo);
                        sb4.append(",data:");
                        sb4.append(iTalkRoomInteractEmoji2);
                        C671670QGc.LIZ("InteractAnimation.InteractAnimationController", StringBuilderCache.release(sb4));
                        this.LJII(giftInfo, iTalkRoomInteractEmoji2, c0qgt, c671870QGw, c671830QGsLIZ, i);
                    } else {
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("executeFlyMicAnimation#exe async no data or failed.gift:");
                        sb5.append(giftInfo);
                        C671670QGc.LIZ("InteractAnimation.InteractAnimationController", StringBuilderCache.release(sb5));
                    }
                    return Unit.INSTANCE;
                }
            });
            return;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("executeFlyMicAnimation#exe sync success.gift:");
        sb4.append(giftInfo);
        sb4.append(",data:");
        sb4.append(talkRoomInteractEmoji);
        C671670QGc.LIZ("InteractAnimation.InteractAnimationController", StringBuilderCache.release(sb4));
        LJII(giftInfo, talkRoomInteractEmoji, c0qgt, c671870QGw, c671830QGsLIZ, i);
    }
}
