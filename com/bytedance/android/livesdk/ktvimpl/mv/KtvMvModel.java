package com.bytedance.android.livesdk.ktvimpl.mv;

import X.AbstractC650090PVc;
import X.AbstractC650230PVq;
import X.AbstractC650250PVs;
import X.C0PV8;
import X.C0PVZ;
import X.C0PX7;
import X.C12M5;
import X.C1637570sbg;
import X.C264810AJg;
import X.C268820AYr;
import X.C268840AYt;
import X.C268860AYv;
import X.C650240PVr;
import X.C652010Pb2;
import X.C668970Q5s;
import X.C909610ZfY;
import X.C945080aal;
import Y.AConsumerS93S0100000_5;
import android.text.TextUtils;
import com.bytedance.android.live.api.KtExtFunsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.ktv.common.model.api.FetchAtmosphereVideoInfoResponse;
import com.bytedance.android.live.ktv.common.model.api.GetAtmosphereVideoResponse;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.ktvimpl.base.api.KtvRoomApi;
import com.bytedance.android.livesdk.message.model.KtvAtmosphereVideoContent;
import com.bytedance.android.livesdk.message.model.KtvAtmosphereVideoMessage;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import com.bytedance.android.livesdkapi.depend.message.KtvStreamSingSyncData;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.AFLambdaS470S0000000_5;
import kotlin.jvm.internal.ALambdaS131S1100000_5;
import kotlin.jvm.internal.ALambdaS228S0300000_5;
import kotlin.jvm.internal.ALambdaS39S1300000_5;
import kotlin.jvm.internal.ALambdaS478S0200000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class KtvMvModel implements OnMessageListener, C0PX7 {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f6776m = 0;
    public Long a;
    public DataCenter b;
    public String c;
    public final CompositeDisposable d = new CompositeDisposable();
    public final ArrayList<C268840AYt> e = new ArrayList<>();
    public final ArrayList<C268860AYv> f = new ArrayList<>();
    public final String g = (String) C668970Q5s.F.getValue(null, C668970Q5s.LIZ[264]);
    public Function3<? super String, ? super Long, ? super String, Unit> h;
    public Function3<? super String, ? super Long, ? super String, Boolean> i;
    public final ArrayList<C268820AYr> j;
    public C268840AYt k;
    public final Lazy l;

    public final void LJ() {
        IMessageManager iMessageManager;
        this.e.clear();
        DataCenter dataCenter = this.b;
        if (dataCenter != null && (iMessageManager = (IMessageManager) dataCenter.get("data_message_manager", (String) null)) != null) {
            iMessageManager.removeMessageListener(this);
        }
    }

    @Override // X.C0PX7
    public final void Hb1(C909610ZfY<? extends C0PVZ, ? extends AbstractC650090PVc, ? extends AbstractC650250PVs> transition) {
        Intrinsics.checkNotNullParameter(transition, "transition");
    }

    @Override // X.C0PX7
    public final void mJ(KtvStreamSingSyncData syncData) {
        Intrinsics.checkNotNullParameter(syncData, "syncData");
    }

    @Override // X.C0PX7
    public final void mT0(Function0<Unit> clearListener) {
        Intrinsics.checkNotNullParameter(clearListener, "clearListener");
    }

    public final C268840AYt LIZ(C268840AYt other) {
        C268840AYt next;
        Iterator<C268840AYt> it = this.e.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                C268840AYt c268840AYt = next;
                c268840AYt.getClass();
                Intrinsics.checkNotNullParameter(other, "other");
                if (c268840AYt.LIZJ == other.LIZJ && Intrinsics.areEqual(c268840AYt.LIZLLL, other.LIZLLL)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        return next;
    }

    public final C268840AYt LIZIZ(C268820AYr c268820AYr) {
        Iterator<C268840AYt> it = this.e.iterator();
        while (it.hasNext()) {
            C268840AYt next = it.next();
            if (Intrinsics.areEqual(c268820AYr.LIZJ, next.LIZLLL) && c268820AYr.LIZ == next.LIZJ) {
                return next;
            }
        }
        return null;
    }

    public final void LJIIIIZZ(DataCenter dataCenter) {
        IMessageManager iMessageManager;
        IMessageManager iMessageManager2;
        DataCenter dataCenter2 = this.b;
        if (dataCenter2 != null && (iMessageManager2 = (IMessageManager) dataCenter2.get("data_message_manager", (String) null)) != null) {
            iMessageManager2.removeMessageListener(this);
        }
        this.b = dataCenter;
        if (dataCenter != null && (iMessageManager = (IMessageManager) dataCenter.get("data_message_manager", (String) null)) != null) {
            iMessageManager.addMessageListener(MessageType.KTV_MV_VIDEO_MESSAGE.getIntType(), this);
        }
    }

    public final void LIZLLL(C268840AYt c268840AYt) {
        HashSet hashSet = new HashSet();
        Iterator<C268860AYv> it = this.f.iterator();
        while (it.hasNext()) {
            C268860AYv next = it.next();
            Function1<C268840AYt, Boolean> function1 = next.LIZIZ;
            C268820AYr c268820AYr = next.LIZ;
            if (c268820AYr == null) {
                if (function1.invoke(c268840AYt).booleanValue()) {
                    hashSet.add(next);
                }
            } else if (c268840AYt.LIZJ == c268820AYr.LIZ && Intrinsics.areEqual(c268840AYt.LIZLLL, c268820AYr.LIZJ) && function1.invoke(c268840AYt).booleanValue()) {
                hashSet.add(next);
            }
        }
        this.f.removeAll(hashSet);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        KtvAtmosphereVideoMessage ktvAtmosphereVideoMessage;
        KtvAtmosphereVideoContent ktvAtmosphereVideoContent;
        C264810AJg videoInfo;
        String str;
        String str2 = null;
        if ((iMessage instanceof KtvAtmosphereVideoMessage) && (ktvAtmosphereVideoMessage = (KtvAtmosphereVideoMessage) iMessage) != null && (ktvAtmosphereVideoContent = ktvAtmosphereVideoMessage.videoContent) != null) {
            C652010Pb2.LIZLLL(ktvAtmosphereVideoContent.toString());
            Long songId = ktvAtmosphereVideoContent.getSongId();
            if (songId != null) {
                long jLongValue = songId.longValue();
                String idString = ktvAtmosphereVideoContent.getIdString();
                if (idString == null || (videoInfo = ktvAtmosphereVideoContent.getVideoInfo()) == null || (str = videoInfo.b) == null) {
                    return;
                }
                C268840AYt c268840AYt = new C268840AYt(str, videoInfo.c, jLongValue, idString, videoInfo.e, null, videoInfo.d, "message");
                List<String> list = videoInfo.f;
                if (list != null) {
                    Iterator<T> it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        if (!TextUtils.isEmpty((String) next)) {
                            str2 = next;
                            break;
                        }
                    }
                    str2 = str2;
                }
                c268840AYt.LJIIL = str2;
                LJII(c268840AYt, false);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0091, code lost:
    
        r9.add(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00f9, code lost:
    
        r8.add(r9);
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0049  */
    @Override // X.C0PX7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Ir(java.util.List<com.bytedance.android.livesdk.message.model.MusicPanel> r13) {
        /*
            Method dump skipped, instructions count: 330
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.mv.KtvMvModel.Ir(java.util.List):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0PX7
    public final void ad(C650240PVr result) {
        C0PV8 c0pv8;
        Intrinsics.checkNotNullParameter(result, "result");
        AbstractC650230PVq abstractC650230PVq = result.LIZIZ;
        C268840AYt c268840AYt = null;
        if ((abstractC650230PVq instanceof C0PV8) && (c0pv8 = (C0PV8) abstractC650230PVq) != null) {
            if (!Intrinsics.areEqual(this.c, c0pv8.LJJIIJZLJL()) && c0pv8.LJJIIJZLJL() == null && c0pv8.LJIJJLI() == 2 && ((c0pv8.LIZLLL() == 3 || c0pv8.LIZLLL() == 0) && c0pv8.LJIIIZ() > 0)) {
                Function3<? super String, ? super Long, ? super String, Boolean> function3 = this.i;
                if (function3 != null && Intrinsics.areEqual(function3.invoke(null, Long.valueOf(c0pv8.LJIIIZ()), c0pv8.LJJII()), Boolean.TRUE)) {
                    this.c = null;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onSeiResult , vid is null：");
                sb.append(c0pv8.LJIIIZ());
                C652010Pb2.LIZJ(StringBuilderCache.release(sb));
                return;
            }
            if (c0pv8.LJJIIJZLJL() == null || Intrinsics.areEqual(this.c, c0pv8.LJJIIJZLJL())) {
                return;
            }
            C652010Pb2.LIZLLL(c0pv8.toString());
            long jLJIIIZ = c0pv8.LJIIIZ();
            String strLJJII = c0pv8.LJJII();
            if (IsNotNullOrEmptyKt.isNotNullOrEmpty(strLJJII) && strLJJII != null) {
                String strLJJIIJZLJL = c0pv8.LJJIIJZLJL();
                this.c = strLJJIIJZLJL;
                Iterator<C268840AYt> it = this.e.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    C268840AYt next = it.next();
                    C268840AYt c268840AYt2 = next;
                    if (c268840AYt2.LIZJ == jLJIIIZ && Intrinsics.areEqual(strLJJII, c268840AYt2.LIZLLL)) {
                        c268840AYt = next;
                        break;
                    }
                }
                C268840AYt c268840AYt3 = c268840AYt;
                long jLJJI = (long) ((c0pv8.LJJI() + c0pv8.LJIIL()) * 1000.0f);
                if (c268840AYt3 != null && Intrinsics.areEqual(c268840AYt3.LIZ, strLJJIIJZLJL)) {
                    c268840AYt3.LJIIIIZZ = "sei_result";
                    LJII(c268840AYt3, true);
                } else {
                    LJFF(new C268820AYr(jLJIIIZ, null, strLJJII, Long.valueOf(jLJJI), 0 == true ? 1 : 0, 18), strLJJIIJZLJL, "sei_result", AFLambdaS470S0000000_5.get$arr$(5));
                }
            }
        }
    }

    public KtvMvModel(Long l, DataCenter dataCenter) {
        this.a = l;
        this.b = dataCenter;
        LJIIIIZZ(this.b);
        this.j = new ArrayList<>();
        this.l = LazyKt__LazyJVMKt.lazy(AFLambdaS301S0000000_5.get$arr$(1167));
    }

    public final void LJI(String vId, Function1<? super C268840AYt, Unit> function1) {
        Intrinsics.checkNotNullParameter(vId, "vId");
        Long l = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("requestMvInfoByVid:");
        sb.append(vId);
        sb.append("---");
        sb.append(l);
        C652010Pb2.LIZLLL(StringBuilderCache.release(sb));
        if (l != null) {
            l.longValue();
            Observable<C12M5<GetAtmosphereVideoResponse>> atmosphereVideoInfoByVid = ((KtvRoomApi) LiveClient.get().getService(KtvRoomApi.class)).getAtmosphereVideoInfoByVid(l, vId, null, null, null);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            RxUtilKt.LIZIZ(atmosphereVideoInfoByVid.compose(new C945080aal()).subscribe(new AConsumerS93S0100000_5((Function1) new ALambdaS478S0200000_5(this, (KtvMvModel) function1, (Function1<? super C268840AYt, Unit>) 42), 50), new AConsumerS93S0100000_5((Function1) new ALambdaS131S1100000_5(this, vId, 3), 50)), this.d);
        }
    }

    public final void LIZJ(C268820AYr songParam, Function3 cb) {
        Intrinsics.checkNotNullParameter(songParam, "songParam");
        Intrinsics.checkNotNullParameter(cb, "cb");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getMvInfo songParam: ");
        sb.append(songParam);
        C652010Pb2.LIZLLL(StringBuilderCache.release(sb));
        C268840AYt c268840AYtLIZIZ = LIZIZ(songParam);
        C268820AYr c268820AYr = null;
        if (c268840AYtLIZIZ != null) {
            cb.invoke(c268840AYtLIZIZ, 0, null);
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("requestMvInfoBySong");
        sb2.append(songParam);
        C652010Pb2.LIZLLL(StringBuilderCache.release(sb2));
        if (this.j.contains(songParam)) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("requestMvInfoBySong:in requesting ");
            sb3.append(songParam);
            C652010Pb2.LIZLLL(StringBuilderCache.release(sb3));
            Iterator<C268820AYr> it = this.j.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                C268820AYr next = it.next();
                if (Intrinsics.areEqual(next, songParam)) {
                    c268820AYr = next;
                    break;
                }
            }
            C268820AYr c268820AYr2 = c268820AYr;
            if (c268820AYr2 != null) {
                if (c268820AYr2.LJFF == null) {
                    c268820AYr2.LJFF = new ArrayList<>();
                }
                ArrayList<Function3<C268840AYt, Integer, String, Unit>> arrayList = c268820AYr2.LJFF;
                if (arrayList != null) {
                    arrayList.add(cb);
                    return;
                }
                return;
            }
            return;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("requestAndNotifyAllMvInfoBySong:");
        sb4.append(songParam.LIZ);
        sb4.append("--");
        sb4.append(songParam.LIZIZ);
        C652010Pb2.LJI(StringBuilderCache.release(sb4));
        this.j.add(songParam);
        Observable<C12M5<FetchAtmosphereVideoInfoResponse>> observableFetchAtmosphereVideoInfo = ((KtvRoomApi) LiveClient.get().getService(KtvRoomApi.class)).fetchAtmosphereVideoInfo(this.a, Long.valueOf(songParam.LIZ), songParam.LIZIZ, songParam.LJ);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        RxUtilKt.LIZIZ(observableFetchAtmosphereVideoInfo.compose(new C945080aal()).subscribe(new AConsumerS93S0100000_5((Function1) new ALambdaS228S0300000_5(this, (KtvMvModel) songParam, (C268820AYr) cb, (Function3<? super C268840AYt, ? super Integer, ? super String, Unit>) 5), 50), new AConsumerS93S0100000_5((Function1) new ALambdaS478S0200000_5(this, songParam, 41), 50)), this.d);
    }

    public final void LJII(C268840AYt other, boolean z) {
        C268840AYt c268840AYtLIZ = LIZ(other);
        if (c268840AYtLIZ != null) {
            if (Intrinsics.areEqual(c268840AYtLIZ.LIZ, other.LIZ)) {
                if (z) {
                    LIZLLL(other);
                    return;
                }
                return;
            }
            this.e.remove(c268840AYtLIZ);
        }
        Iterator<C268840AYt> it = this.e.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            C268840AYt next = it.next();
            C268840AYt c268840AYt = next;
            c268840AYt.getClass();
            Intrinsics.checkNotNullParameter(other, "other");
            if (c268840AYt.LIZJ == other.LIZJ && Intrinsics.areEqual(c268840AYt.LIZLLL, other.LIZLLL)) {
                if (next != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("相同歌曲和演唱者id:");
                    sb.append(other.LIZ);
                    sb.append("。old:");
                    sb.append(LIZ(other));
                    sb.append("=====new:");
                    sb.append(other);
                    C652010Pb2.LIZJ(StringBuilderCache.release(sb));
                }
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("saveMvInfo:");
        sb2.append(other);
        C652010Pb2.LIZJ(StringBuilderCache.release(sb2));
        this.e.add(other);
        LIZLLL(other);
    }

    public final void LJFF(C268820AYr c268820AYr, String str, String str2, Function3<? super C268840AYt, ? super Integer, ? super String, Unit> function3) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("requestMvInfo");
        sb.append(c268820AYr);
        C652010Pb2.LIZLLL(StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("requestMvInfo:");
        sb2.append(c268820AYr);
        sb2.append("--");
        sb2.append(str);
        sb2.append("----");
        sb2.append(str2);
        C652010Pb2.LJI(StringBuilderCache.release(sb2));
        Observable<C12M5<GetAtmosphereVideoResponse>> atmosphereVideoInfoByVid = ((KtvRoomApi) LiveClient.get().getService(KtvRoomApi.class)).getAtmosphereVideoInfoByVid(this.a, str, Long.valueOf(c268820AYr.LIZ), Long.valueOf(KtExtFunsKt.parseLong(c268820AYr.LIZJ)), c268820AYr.LIZJ);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        RxUtilKt.LIZIZ(atmosphereVideoInfoByVid.compose(new C945080aal()).subscribe(new AConsumerS93S0100000_5((Function1) new ALambdaS39S1300000_5(this, (KtvMvModel) c268820AYr, (C268820AYr) str2, (String) function3, (Function3<? super C268840AYt, ? super Integer, ? super String, Unit>) 1), 50), new AConsumerS93S0100000_5((Function1) new ALambdaS228S0300000_5((Function3) function3, (Function3<? super C268840AYt, ? super Integer, ? super String, Unit>) this, (KtvMvModel) c268820AYr, (C268820AYr) 6), 50)), this.d);
    }
}
