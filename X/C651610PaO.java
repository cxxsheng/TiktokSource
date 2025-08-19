package X;

import Y.AConsumerS102S0100000_15;
import android.content.Context;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.liveinteract.wrds.LinkWRDSHelper;
import com.bytedance.android.livesdk.interactivity.service.wrds.WRDSSettingItem;
import com.bytedance.android.livesdk.link.model.ILinkerDetail;
import com.bytedance.android.livesdkapi.depend.message.IRoomLinkMicSyncData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0PaO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C651610PaO {
    public final InterfaceC307540Bun LIZ;
    public final boolean LIZIZ;
    public C0CHJ LIZJ;
    public final CompositeDisposable LIZLLL;
    public Long LJ;

    public final boolean LIZJ() {
        C307970BvU c307970BvULJLZ = this.LIZ.LJLZ();
        if (c307970BvULJLZ != null) {
            return Intrinsics.areEqual(c307970BvULJLZ.LIZ("danmu_game_is_on"), Boolean.TRUE);
        }
        return false;
    }

    public final String LIZIZ() {
        Long l = this.LJ;
        C652680Pc7 c652680Pc7 = InterfaceC658630Pli.LIZ;
        c652680Pc7.getClass();
        if (l != null && l.longValue() == 2) {
            return "seat_collapse";
        }
        c652680Pc7.getClass();
        if (l != null && l.longValue() == 1) {
            return "seat_expand";
        }
        return null;
    }

    public final void LIZ(boolean z) {
        String str;
        String str2;
        Integer numValueOf;
        ILinkerDetail linkerDetail;
        ILinkerDetail linkerDetail2;
        WRDSSettingItem<IRoomLinkMicSyncData> wRDSSettingItemAl1;
        Observable<IRoomLinkMicSyncData> observable;
        Disposable disposableSubscribe;
        long j = 0;
        long jValueOf = 0L;
        String str3 = "";
        if (!LIZJ() && z) {
            if (!this.LIZIZ) {
                ALogger.d("DanmuGameController", "startObserveMicSeatStatus");
                this.LJ = 0L;
                C0CHJ c0chj = this.LIZJ;
                if (c0chj != null && c0chj.LJII == 15) {
                    int i = c0chj.LJIIIIZZ;
                    long j2 = 1;
                    if (i != 0) {
                        if (i == 1) {
                            if (c0chj.LJII == 15) {
                                InterfaceC658630Pli.LIZ.getClass();
                                jValueOf = 1L;
                            }
                            this.LJ = jValueOf;
                        }
                    } else {
                        Room currentRoom = C309360Bxj.LJIIJ().getCurrentRoom();
                        String clientUiInfo = null;
                        if (currentRoom != null && (linkerDetail2 = currentRoom.getLinkerDetail()) != null) {
                            numValueOf = Integer.valueOf(linkerDetail2.getUiLayout());
                        } else {
                            numValueOf = null;
                        }
                        Room currentRoom2 = C309360Bxj.LJIIJ().getCurrentRoom();
                        if (currentRoom2 != null && (linkerDetail = currentRoom2.getLinkerDetail()) != null) {
                            clientUiInfo = linkerDetail.getClientUiInfo();
                        }
                        if (numValueOf != null && numValueOf.intValue() == 15) {
                            try {
                                j = JSONObjectProtectorUtils.getLong(JSONObjectProtectorUtils.getJSONObject(new JSONObject(clientUiInfo), "video_chat_dynamic_1v7"), "Status");
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.rev1.gam.dan22", "stobsmic1sea2sta", "java/lang/Exception", ProfileManager.VERSION);
                                ALogger.e("DanmuGameController", "startObserveMicSeatStatus, parse clientUiInfo failed");
                            }
                            InterfaceC658630Pli.LIZ.getClass();
                            if (j == 2) {
                                j2 = 2;
                            }
                            jValueOf = Long.valueOf(j2);
                        }
                        this.LJ = jValueOf;
                    }
                    C0PZH c0pzhLIZIZ = LinkWRDSHelper.LIZIZ();
                    if (c0pzhLIZIZ != null && (wRDSSettingItemAl1 = c0pzhLIZIZ.al1()) != null && (observable = wRDSSettingItemAl1.LJ) != null && (disposableSubscribe = observable.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 272), 118))) != null) {
                        RxUtilKt.LIZIZ(disposableSubscribe, this.LIZLLL);
                    }
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("danmu game start: ");
                sb.append(this.LIZJ);
                ALogger.i("DanmuGameController", StringBuilderCache.release(sb));
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                C0CHJ c0chj2 = this.LIZJ;
                if (c0chj2 != null && (str2 = c0chj2.LIZIZ) != null) {
                    str3 = str2;
                }
                linkedHashMap.put("game_id", str3);
                TalkRoomLogUtils talkRoomLogUtils = TalkRoomLogUtils.LIZ;
                TalkRoomLogUtils.LJJJI(LIZIZ(), 31, linkedHashMap, false, 17);
            }
        } else if (LIZJ() && !z) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("danmu game end: ");
            sb2.append(this.LIZJ);
            ALogger.i("DanmuGameController", StringBuilderCache.release(sb2));
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            C0CHJ c0chj3 = this.LIZJ;
            if (c0chj3 != null && (str = c0chj3.LIZIZ) != null) {
                str3 = str;
            }
            linkedHashMap2.put("game_id", str3);
            TalkRoomLogUtils talkRoomLogUtils2 = TalkRoomLogUtils.LIZ;
            TalkRoomLogUtils.LJJJ(LIZIZ(), 31, linkedHashMap2, 0L, 17);
            C0CHG.LJII(this.LIZJ);
            ALogger.d("DanmuGameController", "stopObserveMicSeatStatus");
            this.LJ = 0L;
            this.LIZLLL.clear();
        }
        this.LIZ.LJZ(Boolean.valueOf(z), "danmu_game_is_on");
    }

    public C651610PaO(Context context, InterfaceC307540Bun mStore, DataCenter mDataCenter, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mStore, "mStore");
        Intrinsics.checkNotNullParameter(mDataCenter, "mDataCenter");
        this.LIZ = mStore;
        this.LIZIZ = z;
        this.LIZLLL = new CompositeDisposable();
        this.LJ = 0L;
    }
}
