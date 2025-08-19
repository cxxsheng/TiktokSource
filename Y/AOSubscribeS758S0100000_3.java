package Y;

import X.AbstractC904960ZVj;
import X.C07P7;
import X.C0ZKL;
import X.InterfaceC18559078o;
import android.net.Uri;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.room.RoomSession;
import com.bytedance.android.livesdk.vscore_impl.paidlive.NewPaidLiveUtils;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomSession;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.pay.PaidLiveData;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.internal.LinkedTreeMap;
import com.ss.android.common.util.NetworkUtils;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.lang.reflect.Type;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes34.dex */
public class AOSubscribeS758S0100000_3 implements ObservableOnSubscribe {
    public final int $t;
    public Object l0;

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter<Boolean> observableEmitter) throws NumberFormatException {
        switch (this.$t) {
            case 0:
                subscribe$0(this, observableEmitter);
                break;
            case 1:
                subscribe$1(this, observableEmitter);
                break;
        }
    }

    public AOSubscribeS758S0100000_3(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void subscribe$1(AOSubscribeS758S0100000_3 aOSubscribeS758S0100000_3, ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        String strExecuteGet = NetworkUtils.executeGet(0, (String) ((List) aOSubscribeS758S0100000_3.l0).get(0));
        if (strExecuteGet != null && strExecuteGet.length() != 0) {
            it.onNext(strExecuteGet);
            it.onComplete();
        } else {
            it.onError(new Exception());
        }
    }

    public static final void subscribe$0(AOSubscribeS758S0100000_3 aOSubscribeS758S0100000_3, ObservableEmitter emitter) throws NumberFormatException {
        boolean z;
        String string;
        PaidLiveData paidLiveData;
        boolean z2;
        boolean z3;
        long jLJIIIIZZ;
        boolean z4;
        C07P7 c07p7PaidLiveUtils;
        String pullStreamData;
        Object obj;
        Object obj2;
        String string2;
        LinkedTreeMap linkedTreeMap;
        Object obj3;
        LinkedTreeMap linkedTreeMap2;
        LinkedTreeMap linkedTreeMap3;
        C07P7 c07p7PaidLiveUtils2;
        PaidLiveData paidLiveData2;
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("share pull streamData not null=");
        String str = ((AbstractC904960ZVj) ((IRoomSession) aOSubscribeS758S0100000_3.l0)).LJJJJL;
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            z = false;
        } else {
            z = true;
        }
        sb.append(z);
        sb.append(", paidLiveData=");
        Room room = ((RoomSession) ((IRoomSession) aOSubscribeS758S0100000_3.l0)).LJLLLLLL;
        if (room != null && (paidLiveData2 = room.paidLiveData) != null) {
            string = paidLiveData2.toString();
        } else {
            string = null;
        }
        sb.append(string);
        ALogger.i("PaidLiveTraceMonitorPaidRefreshStreamAbility", StringBuilderCache.release(sb));
        String str2 = ((AbstractC904960ZVj) ((IRoomSession) aOSubscribeS758S0100000_3.l0)).LJJJJL;
        if (str2 != null && !StringsKt__StringsKt.isBlank(str2)) {
            emitter.onNext(Boolean.FALSE);
            return;
        }
        Room room2 = ((RoomSession) ((IRoomSession) aOSubscribeS758S0100000_3.l0)).LJLLLLLL;
        if (room2 != null && (paidLiveData = room2.paidLiveData) != null) {
            IRoomSession iRoomSession = (IRoomSession) aOSubscribeS758S0100000_3.l0;
            Long lNeedRefreshStream = paidLiveData.needRefreshStream();
            if (lNeedRefreshStream != null && lNeedRefreshStream.longValue() == 1) {
                if (paidLiveData.getPaidType() == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (paidLiveData.getViewRight() == 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z2 && z3) {
                    InterfaceC18559078o interfaceC18559078o = (InterfaceC18559078o) ServiceManager.getService(InterfaceC18559078o.class);
                    if (interfaceC18559078o != null && (c07p7PaidLiveUtils2 = interfaceC18559078o.paidLiveUtils()) != null) {
                        jLJIIIIZZ = c07p7PaidLiveUtils2.LJIIIIZZ(((RoomSession) iRoomSession).LJLLLLLL);
                    } else {
                        jLJIIIIZZ = 0;
                    }
                    C0ZKL c0zkl = (C0ZKL) iRoomSession;
                    NewPaidLiveUtils.LIZ.getClass();
                    long j = c0zkl.LIZIZ.getLong("paid_keep_alive_time", -1L);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("get keepalivetime: default value=");
                    sb2.append(j);
                    ALogger.i("PaidLiveTraceMonitorPaidRefreshStreamAbility", StringBuilderCache.release(sb2));
                    ILivePlayerClient iLivePlayerClientLJJIJ = c0zkl.LJJIJ();
                    if (iLivePlayerClientLJJIJ != null && (pullStreamData = iLivePlayerClientLJJIJ.getPullStreamData()) != null) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("get keepalivetime: streamData=");
                        sb3.append(pullStreamData);
                        ALogger.i("PaidLiveTraceMonitorPaidRefreshStreamAbility", StringBuilderCache.release(sb3));
                        try {
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            Object obj4 = ((Map) GsonHelper.get().fromJson(pullStreamData, (Type) Map.class)).get("data");
                            if ((obj4 instanceof LinkedTreeMap) && (linkedTreeMap3 = (LinkedTreeMap) obj4) != null) {
                                obj = linkedTreeMap3.get("origin");
                            } else {
                                obj = null;
                            }
                            if ((obj instanceof LinkedTreeMap) && (linkedTreeMap2 = (LinkedTreeMap) obj) != null) {
                                obj2 = linkedTreeMap2.get("main");
                            } else {
                                obj2 = null;
                            }
                            if (!(obj2 instanceof LinkedTreeMap) || (linkedTreeMap = (LinkedTreeMap) obj2) == null || ((obj3 = linkedTreeMap.get("flv")) == null && (obj3 = linkedTreeMap.get("hls")) == null && (linkedTreeMap == null || (obj3 = linkedTreeMap.get("tsl")) == null))) {
                                string2 = null;
                            } else {
                                string2 = obj3.toString();
                            }
                            String queryParameter = Uri.parse(string2).getQueryParameter("keepalivetime");
                            if (queryParameter == null) {
                                queryParameter = GeckoXAdapter.INVALID_BUCKET_ID;
                            }
                            long j2 = Long.parseLong(queryParameter);
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("keepAliveTime=");
                            sb4.append(j2);
                            sb4.append(", duration=");
                            sb4.append(System.currentTimeMillis() - jCurrentTimeMillis);
                            sb4.append(", startTS=");
                            sb4.append(jCurrentTimeMillis);
                            ALogger.i("PaidLiveTraceMonitorPaidRefreshStreamAbility", StringBuilderCache.release(sb4));
                            j = j2;
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.li.vsc.pai.new70", "gkeealitiinstr1d", "java/lang/Exception", ProfileManager.VERSION);
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("get keepalivetime in stream data fail: ");
                            sb5.append(e.getMessage());
                            sb5.append("， keepAliveTime=");
                            sb5.append(j);
                            ALogger.i("PaidLiveTraceMonitorPaidRefreshStreamAbility", StringBuilderCache.release(sb5));
                        }
                    }
                    Long lNeedRefreshStream2 = paidLiveData.needRefreshStream();
                    if (lNeedRefreshStream2 != null && lNeedRefreshStream2.longValue() == 1 && j == -1) {
                        emitter.onNext(Boolean.TRUE);
                        return;
                    }
                    InterfaceC18559078o interfaceC18559078o2 = (InterfaceC18559078o) ServiceManager.getService(InterfaceC18559078o.class);
                    if (interfaceC18559078o2 != null && (c07p7PaidLiveUtils = interfaceC18559078o2.paidLiveUtils()) != null && !c07p7PaidLiveUtils.LJIJI(paidLiveData.needRefreshStream(), Long.valueOf(j), null, null, Long.valueOf(jLJIIIIZZ), Long.valueOf(c0zkl.LJIIL), paidLiveData.mo328getMaxViewDuration()) && jLJIIIIZZ > 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    emitter.onNext(Boolean.valueOf(z4));
                    return;
                }
                emitter.onNext(Boolean.FALSE);
                return;
            }
            emitter.onNext(Boolean.FALSE);
            return;
        }
        emitter.onNext(Boolean.FALSE);
    }
}
