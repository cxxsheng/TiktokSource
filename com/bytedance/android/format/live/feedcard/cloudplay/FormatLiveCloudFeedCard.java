package com.bytedance.android.format.live.feedcard.cloudplay;

import X.AbstractC19783912Ly;
import X.AbstractC2278081DzP;
import X.C0P9E;
import X.C0P9F;
import X.C12M5;
import X.C1637570sbg;
import X.C1881010ywK;
import X.C1E02;
import X.C1E03;
import X.C1E04;
import X.C1E0A;
import X.C1E0D;
import X.C1E0L;
import X.C1E0O;
import X.C1E1A;
import X.C2271241DoN;
import X.C2271251DoO;
import X.C2277901Dz7;
import X.C2277971DzE;
import X.C2278261Dzh;
import X.C2278291Dzk;
import X.C2278361Dzr;
import X.C2278371Dzs;
import X.C2278441Dzz;
import X.C2278621E0r;
import X.C2278641E0t;
import X.C928390a9q;
import X.C945080aal;
import X.InterfaceC2278141DzV;
import X.InterfaceC2278411Dzw;
import Y.ACListenerS85S0100000_49;
import Y.AConsumerS136S0100000_49;
import android.content.Context;
import android.text.Spannable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.format.api.FormatApi;
import com.bytedance.android.format.live.FormatLiveFragment;
import com.bytedance.android.format.live.feedcard.FormatFeedRtcManager;
import com.bytedance.android.format.live.feedcard.cloudplay.FormatLiveCloudFeedCard;
import com.bytedance.android.format.live.message.LiveMsgType;
import com.bytedance.android.format.live.rips.interaction.cleanscreen.message.FormatLiveMessageTyper;
import com.bytedance.android.format.live.rips.interaction.nocleanscreen.explainsubtitle.FormatLiveExplainEvent;
import com.bytedance.android.format.live.room.task.PingFormatLiveTask;
import com.bytedance.android.format.model.FormatLiveRoom;
import com.bytedance.android.format.model.FormatLiveRoomType;
import com.bytedance.android.format.utils.ConstValue$LinkStatus;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import io.reactivex.Observable;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS347S0000000_49;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.AFLambdaS408S0000000_49;
import kotlin.jvm.internal.ALambdaS521S0200000_49;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.ALambdaS933S0100000_49;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes46.dex */
public final class FormatLiveCloudFeedCard extends AbstractC2278081DzP {
    public FrameLayout D;
    public FrameLayout E;
    public View F;
    public HSImageView G;
    public boolean H;
    public boolean H0;
    public boolean I;
    public C1E0A M;
    public C1E04 N;

    /* renamed from: O, reason: collision with root package name */
    public FormatLiveRoom f5360O;
    public FormatFeedRtcManager P;
    public InterfaceC2278411Dzw Q;
    public C2278371Dzs R;
    public C2278261Dzh S;
    public C2278291Dzk T;
    public boolean U;
    public boolean V;
    public boolean W;

    /* renamed from: X, reason: collision with root package name */
    public C1E02 f5361X;

    /* renamed from: Y, reason: collision with root package name */
    public FormatLiveCloudFeedCard$getXplayListener$1 f5362Y;
    public boolean Z;
    public boolean g1;
    public boolean p1;

    /* renamed from: J, reason: collision with root package name */
    public int f5359J = FormatLiveRoom.PlayType.V3.getType();
    public String K = "";
    public String L = "";
    public boolean L0 = true;
    public int P0 = 3;
    public final boolean V0 = true ^ C1E0O.LIZ().LIZIZ();
    public final Lazy b1 = LazyKt__LazyJVMKt.lazy(AFLambdaS347S0000000_49.get$arr$(26));

    @Override // X.AbstractC2278081DzP
    public final void LIZLLL(Function2<? super Boolean, ? super String, Unit> resultCallback) {
        Intrinsics.checkNotNullParameter(resultCallback, "resultCallback");
    }

    @Override // X.AbstractC2278081DzP
    public final int LJI() {
        return R.layout.__res_0x7f0d3b92;
    }

    @Override // X.AbstractC2278081DzP
    public final int LJIIIIZZ() {
        return this.f5359J;
    }

    @Override // X.InterfaceC928400a9r
    public final void onPause() {
        if (!this.I) {
            return;
        }
        this.I = false;
        LJJ();
    }

    @Override // X.InterfaceC928400a9r
    public final void onViewHolderUnSelected() {
        if (!this.I) {
            return;
        }
        this.I = false;
        LJJ();
    }

    @Override // X.InterfaceC928400a9r
    public final void onResume() {
        if (this.I || FormatLiveFragment.e) {
            return;
        }
        this.I = true;
        LJJI();
    }

    public final void LJJ() {
        ConstValue$LinkStatus constValue$LinkStatus;
        LJIILJJIL("avatar_live_preview_duration", new HashMap<>());
        FormatFeedRtcManager formatFeedRtcManager = this.P;
        if (formatFeedRtcManager != null) {
            ALogger.i("FormatFeedRtcManager", "onPause");
            formatFeedRtcManager.LJIILJJIL = false;
            formatFeedRtcManager.LJFF("page pause", true);
        }
        if (!this.V0) {
            C1E04 c1e04 = this.N;
            if (c1e04 != null) {
                constValue$LinkStatus = c1e04.LIZJ;
            } else {
                constValue$LinkStatus = null;
            }
            if (constValue$LinkStatus != ConstValue$LinkStatus.LINK_STATUS_NORMAL) {
                return;
            }
        }
        C1E02 c1e02 = this.f5361X;
        if (c1e02 != null) {
            c1e02.pause();
        }
    }

    public final void LJIJJ() {
        String jSONString;
        FormatLiveRoom.RtcInfo rtcInfo;
        FormatApi formatApi = C2277901Dz7.LIZ;
        String str = this.d;
        String str2 = this.L;
        String str3 = this.f;
        String str4 = this.h;
        int value = FormatLiveRoomType.SINGLE.getValue();
        String str5 = this.l;
        HashMap map = new HashMap();
        FormatLiveRoom formatLiveRoom = this.f5360O;
        if (formatLiveRoom == null || (rtcInfo = formatLiveRoom.getRtcInfo()) == null || (jSONString = FormatExtensionKtKt.toJSONString(rtcInfo)) == null) {
            jSONString = "";
        }
        map.put("rtc_info", jSONString);
        Observable observableLIZ = C2277901Dz7.LIZ(new C2271241DoN(str, "homepage_hot", "live_cell", str2, str3, str4, value, str5, map));
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        RxUtilKt.LIZIZ(observableLIZ.compose(new C945080aal()).subscribe(new AConsumerS136S0100000_49((Function1) new ALambdaS933S0100000_49(this, 16), 10), new AConsumerS136S0100000_49((Function1) new ALambdaS933S0100000_49(this, 17), 10)), this.y);
    }

    public final void LJIJJLI() {
        FormatLiveRoom formatLiveRoom;
        C1E04 c1e04;
        FormatLiveRoom.AvatarInfo avatarInfo;
        ImageModel avatarMedium;
        List<String> urls;
        String str;
        C1E04 c1e042;
        C1E0A c1e0aLJIIIZ = C2278361Dzr.LJIIIZ(this.K);
        this.M = c1e0aLJIIIZ;
        if (c1e0aLJIIIZ == null) {
            LJIJI("xplayError", true, true);
        }
        C1E0A c1e0a = this.M;
        C1E02 c1e02 = null;
        if (c1e0a != null) {
            formatLiveRoom = c1e0a.LIZJ;
        } else {
            formatLiveRoom = null;
        }
        this.f5360O = formatLiveRoom;
        if (c1e0a != null) {
            c1e04 = c1e0a.LJFF;
        } else {
            c1e04 = null;
        }
        this.N = c1e04;
        if (c1e0a != null && (c1e042 = c1e0a.LJFF) != null) {
            c1e02 = c1e042.LIZIZ;
        }
        this.f5361X = c1e02;
        if (formatLiveRoom != null && (avatarInfo = formatLiveRoom.getAvatarInfo()) != null && (avatarMedium = avatarInfo.getAvatarMedium()) != null && (urls = avatarMedium.getUrls()) != null && (str = (String) CollectionsKt___CollectionsKt.getOrNull(urls, 0)) != null) {
            this.j = str;
        }
        C1E04 c1e043 = this.N;
        if (c1e043 != null) {
            c1e043.LIZLLL = true;
        }
    }

    public final void LJIL() {
        FormatApi formatApi = C2277901Dz7.LIZ;
        String str = this.d;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        String str3 = this.f;
        if (str3 == null) {
            str3 = "";
        }
        String str4 = this.h;
        if (str4 != null) {
            str2 = str4;
        }
        Observable observableLIZJ = C2277901Dz7.LIZJ(new C2271251DoO(str, "homepage_hot", "live_cell", str3, str2));
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        RxUtilKt.LIZIZ(observableLIZJ.compose(new C945080aal()).subscribe(new AConsumerS136S0100000_49((Function1) new ALambdaS933S0100000_49(this, 18), 10), new AConsumerS136S0100000_49((Function1) new ALambdaS933S0100000_49(this, 19), 10)), this.y);
    }

    public final void LJJIFFI() {
        String roomId;
        FormatLiveRoom.RtcInfo rtcInfo;
        String jSONString = FormatExtensionKtKt.toJSONString(new C2278621E0r());
        int type = LiveMsgType.LiveMsgType_PingReq.getType();
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        FormatLiveRoom formatLiveRoom = this.f5360O;
        if (formatLiveRoom == null || (rtcInfo = formatLiveRoom.getRtcInfo()) == null || (roomId = rtcInfo.getRoomId()) == null) {
            roomId = "";
        }
        sb.append(roomId);
        sb.append(System.currentTimeMillis());
        C2278441Dzz c2278441Dzz = new C2278441Dzz(type, jSONString, StringBuilderCache.release(sb), null, jCurrentTimeMillis);
        FormatFeedRtcManager formatFeedRtcManager = this.P;
        if (formatFeedRtcManager != null) {
            String content = FormatExtensionKtKt.toJSONString(c2278441Dzz);
            C0P9F c0p9f = new C0P9F() { // from class: X.1E0R
                @Override // X.C0P9F
                public final void onSuccess(long j) {
                    this.LIZ.P0 = 3;
                }

                @Override // X.C0P9F
                public final void LIZ(int i, long j, String str) {
                    FormatLiveCloudFeedCard formatLiveCloudFeedCard = this.LIZ;
                    int i2 = formatLiveCloudFeedCard.P0 - 1;
                    formatLiveCloudFeedCard.P0 = i2;
                    if (i2 <= 0) {
                        formatLiveCloudFeedCard.LJIJI("firstPingError", true, true);
                    } else {
                        formatLiveCloudFeedCard.LJJIFFI();
                    }
                }
            };
            Intrinsics.checkNotNullParameter(content, "content");
            InterfaceC2278411Dzw interfaceC2278411Dzw = formatFeedRtcManager.LIZIZ;
            if (interfaceC2278411Dzw != null) {
                interfaceC2278411Dzw.sendMessage(content, c0p9f);
            }
        }
    }

    public final void LJJIIJ() {
        ConstValue$LinkStatus constValue$LinkStatus;
        if (this.V0) {
            if (this.W || !this.I || !this.U || !this.V) {
                return;
            }
        } else {
            if (this.W || !this.I || !this.U || !this.V) {
                return;
            }
            C1E04 c1e04 = this.N;
            if (c1e04 != null) {
                constValue$LinkStatus = c1e04.LIZJ;
            } else {
                constValue$LinkStatus = null;
            }
            if (constValue$LinkStatus != ConstValue$LinkStatus.LINK_STATUS_NORMAL) {
                return;
            }
        }
        this.W = true;
        FormatFeedRtcManager formatFeedRtcManager = this.P;
        if (formatFeedRtcManager != null) {
            C0P9F c0p9f = new C0P9F() { // from class: X.1E0g
                @Override // X.C0P9F
                public final void LIZ(int i, long j, String str) {
                }

                @Override // X.C0P9F
                public final void onSuccess(long j) {
                }
            };
            String jSONString = FormatExtensionKtKt.toJSONString(new C2278641E0t());
            C2278441Dzz c2278441Dzz = new C2278441Dzz(LiveMsgType.LiveMsgType_StartLiveTextReq.getType(), jSONString, formatFeedRtcManager.LIZIZ(), null, System.currentTimeMillis());
            InterfaceC2278411Dzw interfaceC2278411Dzw = formatFeedRtcManager.LIZIZ;
            if (interfaceC2278411Dzw != null) {
                interfaceC2278411Dzw.sendMessage(FormatExtensionKtKt.toJSONString(c2278441Dzz), c0p9f);
            }
        }
    }

    public final void LJJI() {
        ConstValue$LinkStatus constValue$LinkStatus;
        if (this.L0) {
            this.L0 = false;
            HashMap<String, String> map = new HashMap<>();
            map.put("duration", "0");
            LJIILJJIL("avatar_live_preview_stream_show", map);
        }
        LJIILLIIL();
        FormatFeedRtcManager formatFeedRtcManager = this.P;
        if (formatFeedRtcManager != null) {
            ALogger.i("FormatFeedRtcManager", "onResume");
            formatFeedRtcManager.LJIILJJIL = true;
            PingFormatLiveTask pingFormatLiveTask = formatFeedRtcManager.LJIIL;
            if (pingFormatLiveTask != null) {
                pingFormatLiveTask.LJIIIIZZ = false;
            }
            formatFeedRtcManager.LJ(false);
        }
        InterfaceC2278411Dzw interfaceC2278411Dzw = this.Q;
        if (interfaceC2278411Dzw != null) {
            interfaceC2278411Dzw.LJ("startPlayLive", false);
        }
        if (!this.V0) {
            C1E04 c1e04 = this.N;
            if (c1e04 != null) {
                constValue$LinkStatus = c1e04.LIZJ;
            } else {
                constValue$LinkStatus = null;
            }
            if (constValue$LinkStatus != ConstValue$LinkStatus.LINK_STATUS_NORMAL) {
                return;
            }
        }
        LJJIIJ();
        if (!FormatLiveFragment.e) {
            C1E02 c1e02 = this.f5361X;
            if (c1e02 != null) {
                c1e02.unMute();
            }
            C1E02 c1e022 = this.f5361X;
            if (c1e022 != null) {
                c1e022.resume();
            }
            if (!this.H0) {
                MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS880S0100000_49(this, 31));
            }
        } else {
            C1E02 c1e023 = this.f5361X;
            if (c1e023 != null) {
                c1e023.resume();
            }
        }
        if (this.g1) {
            LJJII(AFLambdaS347S0000000_49.get$arr$(24));
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.1Dzs] */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.1Dzh] */
    public final void LJJIII() throws JSONException {
        String roomId;
        InterfaceC2278411Dzw interfaceC2278411Dzw;
        long avatarUid;
        FormatLiveRoom.AvatarInfo avatarInfo;
        FormatLiveRoom.RtcInfo rtcInfo;
        Context context;
        FormatFeedRtcManager formatFeedRtcManager;
        this.P = new FormatFeedRtcManager();
        this.R = new C1E0L() { // from class: X.1Dzs
            @Override // X.C1E0L
            public final void LJI() {
            }

            @Override // X.C1E0L
            public final void LJIIIZ(FormatLiveRoom.SliceItemInfo sliceItemInfo) {
                Intrinsics.checkNotNullParameter(sliceItemInfo, "sliceItemInfo");
            }

            @Override // X.C1E0L
            public final void LJIIJ(long j) {
            }

            @Override // X.C1E0L
            public final void LJFF() {
                if (!FormatLiveFragment.e) {
                    FormatLiveCloudFeedCard formatLiveCloudFeedCard = this.LIZ;
                    if (formatLiveCloudFeedCard.V0) {
                        formatLiveCloudFeedCard.LJJIFFI();
                    }
                }
            }

            @Override // X.C1E0L
            public final void LJII() {
                if (!FormatLiveFragment.e) {
                    this.LIZ.LJIJI("baseRTCError", true, false);
                }
            }

            @Override // X.C1E0L
            public final void onUserJoined(String uid) {
                String videoUid;
                FormatLiveRoom.RtcInfo rtcInfo2;
                FormatLiveRoom.RtcInfo rtcInfo3;
                Intrinsics.checkNotNullParameter(uid, "uid");
                if (!FormatLiveFragment.e) {
                    FormatLiveRoom formatLiveRoom = this.LIZ.f5360O;
                    String serverUid = null;
                    if (formatLiveRoom != null && (rtcInfo3 = formatLiveRoom.getRtcInfo()) != null) {
                        videoUid = rtcInfo3.getVideoUid();
                    } else {
                        videoUid = null;
                    }
                    if (Intrinsics.areEqual(uid, videoUid)) {
                        this.LIZ.U = true;
                    }
                    FormatLiveRoom formatLiveRoom2 = this.LIZ.f5360O;
                    if (formatLiveRoom2 != null && (rtcInfo2 = formatLiveRoom2.getRtcInfo()) != null) {
                        serverUid = rtcInfo2.getServerUid();
                    }
                    if (Intrinsics.areEqual(uid, serverUid)) {
                        FormatLiveCloudFeedCard formatLiveCloudFeedCard = this.LIZ;
                        formatLiveCloudFeedCard.V = true;
                        InterfaceC2278411Dzw interfaceC2278411Dzw2 = formatLiveCloudFeedCard.Q;
                        if (interfaceC2278411Dzw2 != null) {
                            interfaceC2278411Dzw2.LJ("startLivePlay", false);
                        }
                    }
                    this.LIZ.LJJIIJ();
                }
            }

            @Override // X.C1E0L
            public final void LJIIIIZZ(String str, String role) {
                String videoUid;
                FormatLiveRoom.RtcInfo rtcInfo2;
                FormatLiveRoom.RtcInfo rtcInfo3;
                Intrinsics.checkNotNullParameter(role, "role");
                if (!FormatLiveFragment.e) {
                    FormatLiveRoom formatLiveRoom = this.LIZ.f5360O;
                    String serverUid = null;
                    if (formatLiveRoom != null && (rtcInfo3 = formatLiveRoom.getRtcInfo()) != null) {
                        videoUid = rtcInfo3.getVideoUid();
                    } else {
                        videoUid = null;
                    }
                    if (Intrinsics.areEqual(str, videoUid)) {
                        FormatLiveCloudFeedCard formatLiveCloudFeedCard = this.LIZ;
                        formatLiveCloudFeedCard.U = false;
                        formatLiveCloudFeedCard.LJIJI("baseRTCError", true, true);
                    }
                    FormatLiveRoom formatLiveRoom2 = this.LIZ.f5360O;
                    if (formatLiveRoom2 != null && (rtcInfo2 = formatLiveRoom2.getRtcInfo()) != null) {
                        serverUid = rtcInfo2.getServerUid();
                    }
                    if (Intrinsics.areEqual(str, serverUid)) {
                        FormatLiveCloudFeedCard formatLiveCloudFeedCard2 = this.LIZ;
                        formatLiveCloudFeedCard2.V = false;
                        formatLiveCloudFeedCard2.LJIJI("baseRTCError", true, true);
                    }
                    this.LIZ.W = false;
                }
            }
        };
        this.S = new C0P9E() { // from class: X.1Dzh
            @Override // X.C0P9E
            public final void LIZ() {
            }

            @Override // X.C0P9E
            public final void LIZIZ(String msgContent) {
                Intrinsics.checkNotNullParameter(msgContent, "msgContent");
            }

            @Override // X.C0P9E
            public final void LIZJ(String str) {
            }

            @Override // X.C0P9E
            public final void LIZLLL(String msgContent) {
                Unit unit;
                C1E04 c1e04;
                Intrinsics.checkNotNullParameter(msgContent, "msgContent");
                FormatLiveCloudFeedCard formatLiveCloudFeedCard = this.LIZ;
                try {
                    JSONObject jSONObject = new JSONObject(msgContent);
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("messages");
                    jSONObject.optLong("timestamp");
                    if (jSONArrayOptJSONArray != null) {
                        int length = jSONArrayOptJSONArray.length();
                        for (int i = 0; i < length; i++) {
                            JSONObject jSONObject2 = JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray, i);
                            Intrinsics.checkNotNullExpressionValue(jSONObject2, "this.getJSONObject(i)");
                            if (((C2278441Dzz) new Gson().fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2), C2278441Dzz.class)).LIZLLL() == LiveMsgType.LiveMsgType_TalkStart.getType() && (c1e04 = formatLiveCloudFeedCard.N) != null && !c1e04.LJIIIIZZ) {
                                c1e04.LJIIIIZZ = true;
                                HashMap<String, String> map = new HashMap<>();
                                formatLiveCloudFeedCard.LJIIZILJ(map);
                                C1E04 c1e042 = formatLiveCloudFeedCard.N;
                                long jCurrentTimeMillis = 0;
                                if (c1e042 != null) {
                                    long j = c1e042.LJII;
                                    if (j > 0) {
                                        jCurrentTimeMillis = System.currentTimeMillis() - j;
                                    }
                                }
                                map.put("duration", String.valueOf(jCurrentTimeMillis));
                                formatLiveCloudFeedCard.LJIILJJIL("avatar_live_preview_voice_duration", map);
                            }
                        }
                        unit = Unit.INSTANCE;
                    } else {
                        unit = null;
                    }
                    Result.m1866constructorimpl(unit);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.for.l.fee73.cloudplay.FormatLiveCloudFeedCard$getRtcMsgListener$1", "onReceiveServerMessage", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
        };
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LJIIZILJ(linkedHashMap);
        FormatLiveRoom formatLiveRoom = this.f5360O;
        String str = "";
        if (formatLiveRoom == null || (roomId = formatLiveRoom.getRoomId()) == null) {
            roomId = "";
        }
        linkedHashMap.put("room_id", roomId);
        C2278371Dzs c2278371Dzs = this.R;
        FormatLiveRoom.RtcInfo rtcInfo2 = null;
        if (c2278371Dzs != null && (formatFeedRtcManager = this.P) != null) {
            formatFeedRtcManager.LIZJ(null, c2278371Dzs, linkedHashMap, String.valueOf(FormatLiveRoomType.SINGLE.getValue()));
        }
        FormatLiveRoom formatLiveRoom2 = this.f5360O;
        if (formatLiveRoom2 != null && (rtcInfo = formatLiveRoom2.getRtcInfo()) != null && (context = this.c) != null) {
            String str2 = this.d;
            String roomId2 = rtcInfo.getRoomId();
            if (roomId2 != null) {
                str = roomId2;
            }
            C2271241DoN c2271241DoN = new C2271241DoN(str2, "homepage_hot", "live_cell", str, this.f, this.h, FormatLiveRoomType.SINGLE.getValue(), this.l, new HashMap());
            FormatFeedRtcManager formatFeedRtcManager2 = this.P;
            if (formatFeedRtcManager2 != null) {
                formatFeedRtcManager2.LIZLLL(context, this.d, rtcInfo, this.K, c2271241DoN);
            }
        }
        C1E0A c1e0a = this.M;
        if (c1e0a != null) {
            c1e0a.LIZ = this.P;
        }
        FormatFeedRtcManager formatFeedRtcManager3 = this.P;
        if (formatFeedRtcManager3 != null) {
            interfaceC2278411Dzw = formatFeedRtcManager3.LIZIZ;
        } else {
            interfaceC2278411Dzw = null;
        }
        this.Q = interfaceC2278411Dzw;
        C2278261Dzh c2278261Dzh = this.S;
        if (c2278261Dzh != null && interfaceC2278411Dzw != null) {
            interfaceC2278411Dzw.LJIIIIZZ(c2278261Dzh);
        }
        C2278291Dzk c2278291Dzk = new C2278291Dzk();
        this.T = c2278291Dzk;
        c2278291Dzk.LIZJ = new C1E0D() { // from class: X.1Dzo
            @Override // X.C1E0D
            public final boolean LIZ() {
                return false;
            }

            @Override // X.C1E0D
            public final void LIZIZ() {
            }

            @Override // X.C1E0D
            public final void LIZJ(C2277461DyP promotionCard) {
                Intrinsics.checkNotNullParameter(promotionCard, "promotionCard");
            }

            @Override // X.C1E0D
            public void onStartExplainEvent(FormatLiveExplainEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
            }

            @Override // X.C1E0D
            public final void updateSubtitle(String text) {
                Intrinsics.checkNotNullParameter(text, "text");
            }

            @Override // X.C1E0D
            public final void LIZLLL(C1E1A message) {
                Intrinsics.checkNotNullParameter(message, "message");
                if (message.LJ) {
                    return;
                }
                FormatLiveCloudFeedCard formatLiveCloudFeedCard = this.LIZ;
                formatLiveCloudFeedCard.getClass();
                if (message.LJIIL.length() != 0) {
                    String str3 = message.LJIIL;
                    C1E1A c1e1aLJ = C2278361Dzr.LJ(formatLiveCloudFeedCard.K);
                    if (c1e1aLJ != null) {
                        if (Intrinsics.areEqual(c1e1aLJ.LJIIL, str3)) {
                            c1e1aLJ.LIZIZ(new C1CYY(message.LJIIL, String.valueOf(message.LIZ), message.LJIILJJIL, message.LJIJI));
                            return;
                        } else {
                            FormatLiveMessageTyper formatLiveMessageTyper = c1e1aLJ.LJIJ;
                            if (formatLiveMessageTyper != null) {
                                formatLiveMessageTyper.LIZIZ();
                            }
                        }
                    }
                }
                CharSequence charSequence = message.LIZ;
                if (charSequence == null) {
                    charSequence = "";
                }
                if (charSequence.length() == 0) {
                    return;
                }
                message.LJIIJJI = true;
                String str4 = this.LIZ.K;
                if (str4 != null && str4.length() != 0) {
                    HashMap<String, C1E0A> map = C2278361Dzr.LIZ;
                    C1E0A c1e0a2 = map.get(str4);
                    if (c1e0a2 == null) {
                        c1e0a2 = new C1E0A();
                    }
                    c1e0a2.LJI = message;
                    map.put(str4, c1e0a2);
                }
                this.LIZ.getClass();
                if (message.LJIILIIL && message.LJIIZILJ == 0) {
                    message.LIZJ();
                }
                C1E1M c1e1m = new C1E1M() { // from class: X.1E0Y
                    @Override // X.C1E1M
                    public final void LIZ() {
                    }

                    @Override // X.C1E1M
                    public final void LIZIZ() {
                    }

                    @Override // X.C1E1M
                    public final void LIZJ() {
                    }

                    @Override // X.C1E1M
                    public final void LIZLLL(Spannable data) {
                        Intrinsics.checkNotNullParameter(data, "data");
                    }
                };
                message.LJIILLIIL = c1e1m;
                FormatLiveMessageTyper formatLiveMessageTyper2 = message.LJIJ;
                if (formatLiveMessageTyper2 != null) {
                    formatLiveMessageTyper2.LIZJ = c1e1m;
                }
            }
        };
        C2278291Dzk c2278291Dzk2 = this.T;
        if (c2278291Dzk2 != null) {
            FormatLiveRoom formatLiveRoom3 = this.f5360O;
            if (formatLiveRoom3 != null) {
                rtcInfo2 = formatLiveRoom3.getRtcInfo();
            }
            FormatLiveRoom formatLiveRoom4 = this.f5360O;
            if (formatLiveRoom4 != null && (avatarInfo = formatLiveRoom4.getAvatarInfo()) != null) {
                avatarUid = avatarInfo.getAvatarUid();
            } else {
                avatarUid = 0;
            }
            c2278291Dzk2.LIZ = rtcInfo2;
            c2278291Dzk2.LIZIZ = avatarUid;
        }
    }

    @Override // X.AbstractC2278081DzP
    public final void LJIIJJI() {
        C1E02 c1e02;
        C1E1A c1e1a;
        FormatLiveMessageTyper formatLiveMessageTyper;
        C1E04 c1e04;
        C1E02 c1e022;
        InterfaceC2278411Dzw interfaceC2278411Dzw;
        View viewLIZLLL;
        String roomId;
        super.LJIIJJI();
        C1E04 c1e042 = this.N;
        if (c1e042 != null) {
            c1e042.LJII = 0L;
        }
        if (c1e042 != null) {
            c1e042.LJIIIIZZ = false;
        }
        FormatLiveRoom formatLiveRoom = this.f5360O;
        if (formatLiveRoom != null && (roomId = formatLiveRoom.getRoomId()) != null) {
            C1E04 c1e043 = this.N;
            if (c1e043 != null) {
                c1e043.LJ = false;
            }
            FormatApi formatApi = C2277901Dz7.LIZ;
            Observable observableLJ = C2277901Dz7.LJ(roomId, FormatLiveRoomType.SINGLE.getValue());
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            observableLJ.compose(new C945080aal()).subscribe(new AConsumerS136S0100000_49((Function1) AFLambdaS408S0000000_49.get$arr$(7), 10), new AConsumerS136S0100000_49((Function1) AFLambdaS383S0000000_25.get$arr$(5), 10));
        }
        HSImageView hSImageView = this.G;
        if (hSImageView != null) {
            hSImageView.setImageBitmap(null);
        }
        EventBusWrapper.unregister(this);
        C2278291Dzk c2278291Dzk = this.T;
        if (c2278291Dzk != null) {
            c2278291Dzk.LIZJ = null;
        }
        C1E02 c1e023 = this.f5361X;
        if (c1e023 != null && (viewLIZLLL = c1e023.LIZLLL()) != null) {
            ViewExtensionsKt.LJIIIZ(viewLIZLLL);
        }
        C2278261Dzh c2278261Dzh = this.S;
        if (c2278261Dzh != null && (interfaceC2278411Dzw = this.Q) != null) {
            interfaceC2278411Dzw.LJIIJJI(c2278261Dzh);
        }
        FormatFeedRtcManager formatFeedRtcManager = this.P;
        if (formatFeedRtcManager != null) {
            formatFeedRtcManager.LIZ();
        }
        if (!this.V0) {
            C1E0A c1e0a = this.M;
            if (c1e0a != null && (c1e04 = c1e0a.LJFF) != null && (c1e022 = c1e04.LIZIZ) != null) {
                c1e022.destroy();
            }
            C2278361Dzr.LJIIJ(this.K);
        }
        C1E0A c1e0a2 = this.M;
        if (c1e0a2 != null && (c1e1a = c1e0a2.LJI) != null && (formatLiveMessageTyper = c1e1a.LJIJ) != null) {
            formatLiveMessageTyper.LIZIZ();
        }
        C1E0A c1e0a3 = this.M;
        if (c1e0a3 != null) {
            C1E1A c1e1a2 = c1e0a3.LJI;
            if (c1e1a2 != null) {
                c1e1a2.LJIILLIIL = null;
                FormatLiveMessageTyper formatLiveMessageTyper2 = c1e1a2.LJIJ;
                if (formatLiveMessageTyper2 != null) {
                    formatLiveMessageTyper2.LIZJ = null;
                }
            }
            c1e0a3.LJI = null;
            C1E04 c1e044 = c1e0a3.LJFF;
            if (c1e044 != null) {
                c1e044.LIZLLL = false;
            }
        }
        C2278291Dzk c2278291Dzk2 = this.T;
        if (c2278291Dzk2 != null) {
            c2278291Dzk2.LIZJ = null;
            c2278291Dzk2.LIZ = null;
        }
        this.T = null;
        if (c1e0a3 != null) {
            c1e0a3.LIZIZ = null;
        }
        this.M = null;
        FormatLiveCloudFeedCard$getXplayListener$1 formatLiveCloudFeedCard$getXplayListener$1 = this.f5362Y;
        if (formatLiveCloudFeedCard$getXplayListener$1 != null && (c1e02 = this.f5361X) != null) {
            c1e02.LIZIZ(formatLiveCloudFeedCard$getXplayListener$1);
        }
        this.K = "";
        this.L = "";
        this.P0 = 3;
        this.f5362Y = null;
        this.N = null;
        this.f5360O = null;
        this.P = null;
        this.Q = null;
        this.T = null;
        this.f5361X = null;
        this.I = false;
        this.U = false;
        this.V = false;
        this.W = false;
        this.H0 = false;
        this.Z = false;
        this.L0 = false;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C1881010ywK event) {
        Intrinsics.checkNotNullParameter(event, "event");
        C2278291Dzk c2278291Dzk = this.T;
        if (c2278291Dzk != null) {
            c2278291Dzk.LIZIZ(event);
        }
    }

    @Override // X.InterfaceC928400a9r
    public final void LIZ(long j) {
        this.f4761t = j;
        if (this.I || FormatLiveFragment.e) {
            return;
        }
        this.I = true;
        LJJI();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C2277971DzE event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.areEqual(event.LIZ, this.d)) {
            LJIJI("baseRTCError", true, true);
        }
    }

    public final void LJJII(Function0<Unit> function0) {
        Unit unit;
        if (this.g1 && this.H) {
            return;
        }
        try {
            C1E02 c1e02 = this.f5361X;
            if (c1e02 != null) {
                c1e02.LJ(new ALambdaS521S0200000_49(this, (FormatLiveCloudFeedCard) function0, (Function0<Unit>) 2));
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.for.l.fee73.cloudplay.FormatLiveCloudFeedCard", "seba", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final void LJIJI(String reason, boolean z, boolean z2) {
        Unit unit;
        C1E0A c1e0a;
        C1E04 c1e04;
        FormatLiveCloudPlayManager formatLiveCloudPlayManager;
        Observable<C12M5<AbstractC19783912Ly>> observableError;
        try {
            C1E03.LIZ.getClass();
            C1E02 c1e02 = this.f5361X;
            if (c1e02 != null) {
                c1e02.pause();
            }
            if (z2) {
                FormatApi formatApi = C2277901Dz7.LIZ;
                String roomId = this.L;
                int value = FormatLiveRoomType.SINGLE.getValue();
                String playId = this.d;
                Intrinsics.checkNotNullParameter(roomId, "roomId");
                Intrinsics.checkNotNullParameter(playId, "playId");
                Intrinsics.checkNotNullParameter(reason, "reason");
                FormatApi formatApi2 = C2277901Dz7.LIZ;
                if (formatApi2 == null || (observableError = formatApi2.deleteFeedCard(roomId, value, playId, reason)) == null) {
                    observableError = Observable.error(new IllegalStateException("formatApi is null"));
                    Intrinsics.checkNotNullExpressionValue(observableError, "error(...)");
                }
                C1637570sbg c1637570sbg = RxUtil.LIZ;
                observableError.compose(new C945080aal()).subscribe(new AConsumerS136S0100000_49((Function1) AFLambdaS408S0000000_49.get$arr$(6), 10), new AConsumerS136S0100000_49((Function1) AFLambdaS383S0000000_25.get$arr$(4), 10));
            }
            if (z && (c1e0a = this.M) != null && (c1e04 = c1e0a.LJFF) != null && (formatLiveCloudPlayManager = c1e04.LIZ) != null) {
                formatLiveCloudPlayManager.LJFF(this.K);
            }
            HashMap map = new HashMap();
            LJIIZILJ(map);
            map.put(MiPushCommandMessage.KEY_REASON, reason);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("format_live_tech_xplay_delete_card", map, "com.bytedance.android.format.live.feedcard.cloudplay.FormatLiveCloudFeedCard", "com.bytedance.android.format.live.feedcard.cloudplay.FormatLiveCloudFeedCard", "mobDeleteXplayCard", "(Ljava/lang/String;)V", "0");
            InterfaceC2278141DzV interfaceC2278141DzV = this.s;
            if (interfaceC2278141DzV != null) {
                interfaceC2278141DzV.LIZ();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.for.l.fee73.cloudplay.FormatLiveCloudFeedCard", "deleteCard", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // X.AbstractC2278081DzP, X.InterfaceC928400a9r
    public final void LIZIZ(FrameLayout view, TextView onlineNumTv, HashMap params, C928390a9q callback, Integer num) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        FrameLayout frameLayout;
        ViewGroup.LayoutParams layoutParams;
        FrameLayout frameLayout2;
        HSImageView hSImageView;
        ViewGroup.LayoutParams layoutParams2;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(onlineNumTv, "onlineNumTv");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        super.LIZIZ(view, onlineNumTv, params, callback, num);
        this.g1 = C1E0O.LIZ().LJI();
        View view2 = this.b;
        if (view2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.y1e);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.F = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view3 = this.b;
        if (view3 != null) {
            frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.i9l);
        } else {
            frameLayout = null;
        }
        this.D = frameLayout;
        C1E03.LIZ.getClass();
        Pair pairLIZIZ = C1E03.LIZIZ();
        FrameLayout frameLayout3 = this.D;
        if (frameLayout3 != null) {
            layoutParams = frameLayout3.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if ((layoutParams instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams2.width = ((Number) pairLIZIZ.getFirst()).intValue();
            marginLayoutParams2.height = ((Number) pairLIZIZ.getSecond()).intValue();
            FrameLayout frameLayout4 = this.D;
            if (frameLayout4 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout4, marginLayoutParams2);
            }
        }
        FrameLayout frameLayout5 = this.D;
        if (frameLayout5 != null) {
            frameLayout5.setTranslationY(AbstractC2278081DzP.LJIIJ());
        }
        View view4 = this.b;
        if (view4 != null) {
            frameLayout2 = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.iw6);
        } else {
            frameLayout2 = null;
        }
        this.E = frameLayout2;
        View view5 = this.b;
        if (view5 != null) {
            hSImageView = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.kv0);
        } else {
            hSImageView = null;
        }
        this.G = hSImageView;
        if (hSImageView != null) {
            layoutParams2 = hSImageView.getLayoutParams();
        } else {
            layoutParams2 = null;
        }
        if ((layoutParams2 instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
            marginLayoutParams.width = ((Number) pairLIZIZ.getFirst()).intValue();
            marginLayoutParams.height = ((Number) pairLIZIZ.getSecond()).intValue();
            HSImageView hSImageView2 = this.G;
            if (hSImageView2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(hSImageView2, marginLayoutParams);
            }
        }
        HSImageView hSImageView3 = this.G;
        if (hSImageView3 != null) {
            hSImageView3.setTranslationY(AbstractC2278081DzP.LJIIJ());
        }
        onlineNumTv.setVisibility(8);
        if (this.c == null) {
            this.c = view.getContext();
        }
        FrameLayout frameLayout6 = this.E;
        if (frameLayout6 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout6, new ACListenerS85S0100000_49(this, 0));
        }
        String str = "";
        if (this.V0) {
            this.K = this.f;
            String str2 = (String) params.get("avatar_room_id");
            if (str2 != null) {
                str = str2;
            }
            this.L = str;
            LJIJJLI();
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new FormatLiveCloudFeedCard$initLink$1(this, null, null), 3, null);
            LJIL();
        } else {
            this.K = this.f;
            String str3 = (String) params.get("avatar_room_id");
            if (str3 != null) {
                str = str3;
            }
            this.L = str;
            String str4 = this.K;
            C1E0A c1e0a = new C1E0A();
            c1e0a.LJFF.LJ = true;
            C2278361Dzr.LIZ(str4, c1e0a);
            LJIJJ();
        }
        EventBusWrapper.register(this);
    }
}
