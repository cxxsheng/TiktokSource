package com.bytedance.android.livesdk.interactivity.asr;

import X.AbstractC1587520rIx;
import X.C07TL;
import X.C0A8H;
import X.C1577600r2x;
import X.C1578820r4v;
import X.C1621690sC4;
import X.C1905807Rt;
import X.C1950207dh;
import X.C2500209kD;
import X.C2553109sk;
import X.C259880A0h;
import X.InterfaceC1579380r5p;
import X.InterfaceC2424709Vi;
import Y.AConsumerS119S0100000_32;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.message.IRoomMessage;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.gift.model.Gift;
import com.bytedance.android.livesdk.gift.model.ILiteGiftProtocol;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.utils.PublicScreenABHelper;
import com.bytedance.android.livesdk.message.model.FansclubMessage;
import com.bytedance.android.livesdk.message.model.GiftMessage;
import com.bytedance.android.livesdk.message.model.RoomMessage;
import com.bytedance.android.livesdk.message.model.RoomMessageExtra;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.vivo.push.BuildConfig;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes27.dex */
public final class UserActionCollector implements InterfaceC1579380r5p {
    public final CacheMode LIZ;
    public final long LIZIZ;
    public final int LIZJ;
    public final boolean LIZLLL;
    public final ReentrantLock LJ;
    public volatile boolean LJFF;
    public final LinkedList<Pair<C1578820r4v, AbstractC1587520rIx<?>>> LJI;
    public Disposable LJII;
    public Disposable LJIIIIZZ;
    public C07TL LJIIIZ;

    @Override // X.InterfaceC1579380r5p
    public final void release() {
        if (!this.LJFF) {
            return;
        }
        C1950207dh.LIZJ("UserActionCollector release");
        this.LJFF = false;
        Disposable disposable = this.LJII;
        if (disposable != null) {
            disposable.dispose();
        }
        this.LJII = null;
        Disposable disposable2 = this.LJIIIIZZ;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        this.LJIIIIZZ = null;
        this.LJIIIZ = null;
        ReentrantLock reentrantLock = this.LJ;
        reentrantLock.lock();
        try {
            this.LJI.clear();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // X.InterfaceC1579380r5p
    public final void init() {
        if (this.LIZLLL && !this.LJFF) {
            C1950207dh.LIZJ("UserActionCollector init");
            this.LJFF = true;
            this.LJII = C1905807Rt.LIZLLL(new ALambdaS916S0100000_32(this, 503), true);
            if (this.LIZ == CacheMode.TIME) {
                this.LJIIIIZZ = Observable.interval(this.LIZIZ, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, BuildConfig.VERSION_CODE), 268));
            }
        }
    }

    public final void LJ(long j) {
        Pair<C1578820r4v, AbstractC1587520rIx<?>> pairPeek;
        C1578820r4v first;
        while ((!this.LJI.isEmpty()) && (pairPeek = this.LJI.peek()) != null && (first = pairPeek.getFirst()) != null && j - first.LIZIZ >= this.LIZIZ) {
            this.LJI.poll();
        }
    }

    public static C0A8H LJI(AbstractC1587520rIx abstractC1587520rIx) throws NumberFormatException {
        long jLongValue;
        String nickName;
        C2553109sk c2553109sk;
        int i;
        String name;
        String name2;
        T t2 = abstractC1587520rIx.LIZIZ;
        if (t2 == 0) {
            return null;
        }
        C0A8H c0a8h = new C0A8H();
        String strLJJII = abstractC1587520rIx.LJJII();
        Intrinsics.checkNotNullExpressionValue(strLJJII, "getUserId(...)");
        Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(strLJJII);
        long j = 0;
        if (longOrNull != null) {
            jLongValue = longOrNull.longValue();
        } else {
            jLongValue = 0;
        }
        c0a8h.a = jLongValue;
        IBaseUser iBaseUserLJJIFFI = abstractC1587520rIx.LJJIFFI();
        if (iBaseUserLJJIFFI != null) {
            nickName = iBaseUserLJJIFFI.getNickName();
        } else {
            nickName = null;
        }
        c0a8h.b = nickName;
        if (t2 instanceof C1621690sC4) {
            c0a8h.c = 1;
        } else {
            String str = "";
            int i2 = 4;
            if (t2 instanceof GiftMessage) {
                c0a8h.c = 4;
                GiftMessage giftMessage = (GiftMessage) t2;
                long repeatCount = giftMessage.getRepeatCount();
                Gift gift = giftMessage.getGift();
                if (gift != null && (name2 = gift.getName()) != null) {
                    str = name2;
                }
                c0a8h.d = LJFF(repeatCount, str);
                return c0a8h;
            }
            if (t2 instanceof C1577600r2x) {
                c0a8h.c = 4;
                C1577600r2x c1577600r2x = (C1577600r2x) t2;
                long j2 = c1577600r2x.g;
                ILiteGiftProtocol realGift = c1577600r2x.getRealGift();
                if (realGift != null && (name = realGift.getName()) != null) {
                    str = name;
                }
                c0a8h.d = LJFF(j2, str);
                return c0a8h;
            }
            if (t2 instanceof C259880A0h) {
                c0a8h.c = 5;
                return c0a8h;
            }
            if (t2 instanceof C2500209kD) {
                int action = (int) ((C2500209kD) t2).getAction();
                if (action != 1) {
                    i = 3;
                    if (action != 3) {
                        return null;
                    }
                } else {
                    i = 2;
                }
                c0a8h.c = i;
                return c0a8h;
            }
            if (t2 instanceof FansclubMessage) {
                c0a8h.c = 6;
                return c0a8h;
            }
            if (t2 instanceof RoomMessage) {
                RoomMessage roomMessage = (RoomMessage) t2;
                String bizScene = roomMessage.getBizScene();
                if (bizScene != null) {
                    int iHashCode = bizScene.hashCode();
                    if (iHashCode != -895171796) {
                        if (iHashCode != 26331015) {
                            if (iHashCode == 1483949304 && bizScene.equals("level_up_msg")) {
                                i2 = 7;
                                c0a8h.c = i2;
                                return c0a8h;
                            }
                        } else if (bizScene.equals("send_gift")) {
                            RoomMessageExtra roomMessageExtra = roomMessage.extra;
                            if (roomMessageExtra != null && (c2553109sk = roomMessageExtra.b) != null) {
                                String strLIZLLL = c2553109sk.LIZLLL();
                                if (strLIZLLL != null) {
                                    j = Long.parseLong(strLIZLLL);
                                }
                                String strLJFF = c2553109sk.LJFF();
                                if (strLJFF != null) {
                                    str = strLJFF;
                                }
                                c0a8h.d = LJFF(j, str);
                            }
                            c0a8h.c = i2;
                            return c0a8h;
                        }
                    } else if (bizScene.equals("sound_waves_msg")) {
                        i2 = 8;
                        c0a8h.c = i2;
                        return c0a8h;
                    }
                }
                return null;
            }
        }
        return c0a8h;
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0092  */
    @Override // X.InterfaceC1579390r5q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(X.AbstractC1587520rIx<?> r10) {
        /*
            Method dump skipped, instructions count: 330
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.asr.UserActionCollector.LIZIZ(X.0rIx):void");
    }

    public static String LJFF(long j, String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("gift_num", j);
            jSONObject.put("gift_name", str);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.asr.use90", "ggiex", "org/json/JSONException", ProfileManager.VERSION);
            C1950207dh.LIZIZ("getGiftExtra error", e);
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    @Override // X.InterfaceC1579380r5p
    public final List<C0A8H> LIZJ(long j, long j2) {
        C0A8H c0a8hLJI;
        if (this.LJFF && j <= j2) {
            ReentrantLock reentrantLock = this.LJ;
            reentrantLock.lock();
            try {
                LinkedList<Pair<C1578820r4v, AbstractC1587520rIx<?>>> linkedList = this.LJI;
                ArrayList arrayList = new ArrayList();
                Iterator<Pair<C1578820r4v, AbstractC1587520rIx<?>>> it = linkedList.iterator();
                while (it.hasNext()) {
                    Pair<C1578820r4v, AbstractC1587520rIx<?>> next = it.next();
                    if (next.getFirst().LIZIZ >= j && next.getFirst().LIZIZ <= j2) {
                        c0a8hLJI = LJI(next.getSecond());
                    } else {
                        c0a8hLJI = null;
                    }
                    if (c0a8hLJI != null) {
                        arrayList.add(c0a8hLJI);
                    }
                }
                return arrayList;
            } finally {
                reentrantLock.unlock();
            }
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // X.InterfaceC1579380r5p
    public final List LIZLLL(int i, long j) {
        C0A8H c0a8hLJI;
        if (this.LJFF && i > 0) {
            ReentrantLock reentrantLock = this.LJ;
            reentrantLock.lock();
            try {
                LinkedList linkedList = new LinkedList();
                for (int lastIndex = CollectionsKt__CollectionsKt.getLastIndex(this.LJI); -1 < lastIndex; lastIndex--) {
                    if (this.LJI.get(lastIndex).getFirst().LIZIZ <= j && (c0a8hLJI = LJI(this.LJI.get(lastIndex).getSecond())) != null) {
                        linkedList.addFirst(c0a8hLJI);
                    }
                    if (linkedList.size() >= i) {
                        break;
                    }
                }
                return linkedList;
            } finally {
                reentrantLock.unlock();
            }
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // X.InterfaceC1579380r5p
    public final List<String> LIZ(long j, long j2) {
        boolean z;
        IRoomMessage iRoomMessage;
        InterfaceC2424709Vi roomMessageExtra;
        C2553109sk c2553109sk;
        String strLJFF;
        String name;
        ILiteGiftProtocol realGift;
        String name2;
        if (this.LJFF && j <= j2) {
            ArrayList arrayList = new ArrayList();
            ReentrantLock reentrantLock = this.LJ;
            reentrantLock.lock();
            try {
                Iterator<Pair<C1578820r4v, AbstractC1587520rIx<?>>> it = this.LJI.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    Pair<C1578820r4v, AbstractC1587520rIx<?>> next = it.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    Pair<C1578820r4v, AbstractC1587520rIx<?>> pair = next;
                    C1578820r4v first = pair.getFirst();
                    AbstractC1587520rIx<?> second = pair.getSecond();
                    long j3 = first.LIZIZ;
                    if (j3 >= j) {
                        if (j3 > j2) {
                            break;
                        }
                        String nickName = first.LIZ.getNickName();
                        if (nickName != null) {
                            arrayList.add(nickName);
                        }
                        T t2 = second.LIZIZ;
                        Intrinsics.checkNotNull(t2);
                        if (PublicScreenABHelper.LJ() && (t2 instanceof IRoomMessage) && ((IRoomMessage) t2).isGiftTypeMessage()) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            if (t2 instanceof IRoomMessage) {
                                iRoomMessage = (IRoomMessage) t2;
                            } else {
                                iRoomMessage = null;
                            }
                            if (iRoomMessage != null && (roomMessageExtra = iRoomMessage.getRoomMessageExtra()) != null && (c2553109sk = ((RoomMessageExtra) roomMessageExtra).b) != null && (strLJFF = c2553109sk.LJFF()) != null) {
                                arrayList.add(strLJFF);
                            }
                        } else if (t2 instanceof GiftMessage) {
                            Gift gift = ((GiftMessage) t2).getGift();
                            if (gift != null && (name = gift.getName()) != null) {
                                arrayList.add(name);
                            }
                        } else if ((t2 instanceof C1577600r2x) && (realGift = ((C1577600r2x) t2).getRealGift()) != null && (name2 = realGift.getName()) != null) {
                            arrayList.add(name2);
                        }
                    }
                }
                return arrayList;
            } finally {
                reentrantLock.unlock();
            }
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public UserActionCollector(CacheMode cacheMode, long j, int i, int i2) {
        j = (i2 & 2) != 0 ? 0L : j;
        boolean z = false;
        i = (i2 & 4) != 0 ? 0 : i;
        Intrinsics.checkNotNullParameter(cacheMode, "cacheMode");
        this.LIZ = cacheMode;
        this.LIZIZ = j;
        this.LIZJ = i;
        if (cacheMode == CacheMode.TIME && j <= 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("timeWindow ");
            sb.append(j);
            sb.append(" is negative");
            C1950207dh.LIZ(StringBuilderCache.release(sb));
        } else if (cacheMode == CacheMode.NUM && i <= 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("cacheCnt ");
            sb2.append(i);
            sb2.append(" is negative");
            C1950207dh.LIZ(StringBuilderCache.release(sb2));
        } else {
            z = true;
        }
        this.LIZLLL = z;
        this.LJ = new ReentrantLock();
        this.LJI = new LinkedList<>();
    }
}
