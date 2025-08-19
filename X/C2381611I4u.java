package X;

import Y.AComparatorS100S0000000_52;
import Y.AConsumerS139S0100000_52;
import Y.AOSubscribeS787S0100000_52;
import Y.AObjectS187S0100000_52;
import Y.ARunnableS388S0100000_52;
import android.os.Message;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bef.effectsdk.message.MessageCenter;
import com.bytedance.android.live.LiveGsonHelper;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.live.broadcast.api.StickerGiftApi;
import com.bytedance.android.live.broadcast.utils.LiveBroadcastBaseClient;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.resources.AssetsModel;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.effect.api.ILiveEffectComposerManager;
import com.bytedance.android.live.gift.GiftType;
import com.bytedance.android.live.gift.IGiftServiceExternal;
import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.profit.privilege.model.ProfitCheckType;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.gift.event.GestureGiftGuideEvent;
import com.bytedance.android.livesdk.gift.model.ILiteGiftProtocol;
import com.bytedance.android.livesdk.gift.model.SeriesPlayGiftData;
import com.bytedance.android.livesdk.gift.platform.business.effect.assets.IAssetsManager;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.log.model.LiveShareLog;
import com.bytedance.android.livesdk.message.model.GiftMessage;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.utils.TimeUtil;
import com.bytedance.android.livesdk.utils.ntp.LiveNtpUtil;
import com.bytedance.android.livesdkapi.arch.CommonRoomContext;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.model.GiftStickerSettingConfig;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.facebook.common.internal.ImmutableMap;
import com.huawei.multiwindow.multiwindowkit.BuildConfig;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapphost.AppbrandHostConstants;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1I4u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2381611I4u implements WeakHandler.IHandler {
    public JSONObject A;
    public String G;
    public String H;
    public final String I;
    public final C2378191HwU N;

    /* renamed from: O, reason: collision with root package name */
    public boolean f5014O;
    public InterfaceC639450Ovs P;
    public C671970QHg Q;
    public C1I52 R;
    public long S;
    public boolean T;
    public boolean U;
    public int V;
    public int W;

    /* renamed from: X, reason: collision with root package name */
    public final C2381621I4v f5015X;
    public final InterfaceC2381661I4z a;
    public final IGiftServiceExternal b;
    public final int c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final GiftStickerSettingConfig g;
    public final boolean h;
    public final IAssetsManager i;
    public final IInteractService j;

    /* renamed from: m, reason: collision with root package name */
    public boolean f5016m;
    public boolean n;
    public final WeakHandler o;
    public final WeakHandler p;
    public C2381651I4y q;
    public C2381651I4y r;
    public GiftMessage s;

    /* renamed from: t, reason: collision with root package name */
    public GiftMessage f5017t;
    public JSONObject x;
    public JSONObject y;
    public JSONObject z;
    public final TreeSet<GiftMessage> k = new TreeSet<>(new AComparatorS100S0000000_52(5));
    public final TreeSet<GiftMessage> l = new TreeSet<>(new AComparatorS100S0000000_52(6));
    public int u = 0;
    public int v = 0;
    public int w = 0;
    public Map<String, Integer> B = new HashMap();
    public Map<String, Integer> C = new HashMap();
    public final HashMap<String, Sticker> D = new HashMap<>();
    public int E = 0;
    public int F = 0;

    /* renamed from: J, reason: collision with root package name */
    public long f5013J = 0;
    public long K = 0;
    public boolean L = false;
    public long M = -1;

    /* JADX INFO: Access modifiers changed from: private */
    public void LJIILIIL(C638600OuV c638600OuV) throws JSONException {
        C2381651I4y c2381651I4y;
        C2381651I4y c2381651I4y2;
        C2381651I4y c2381651I4y3;
        C2381651I4y c2381651I4y4;
        C2381651I4y c2381651I4y5;
        C2381651I4y c2381651I4y6;
        C2381651I4y c2381651I4y7;
        C2381651I4y c2381651I4y8;
        ILinkServiceExternal iLinkServiceExternal;
        InterfaceC1641120shP regionService;
        C2381651I4y c2381651I4y9;
        C2381651I4y c2381651I4y10;
        int iLIZ = c638600OuV.LIZ();
        int iLIZIZ = c638600OuV.LIZIZ();
        String strLIZJ = c638600OuV.LIZJ();
        if (strLIZJ == null) {
            strLIZJ = "";
        }
        if (new SSettingKey<Boolean>() { // from class: X.0Oky
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            C0QG2.LIZ(c638600OuV.LIZLLL(), iLIZ, iLIZIZ, strLIZJ);
        }
        if (c638600OuV.LIZLLL() == 57) {
            if (iLIZ == 100) {
                try {
                    JSONObject jSONObject = new JSONObject(strLIZJ);
                    jSONObject.optString(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH);
                    int iMax = Math.max(jSONObject.optInt("count", 0), jSONObject.optInt("readyCount", 0));
                    switch (iLIZIZ) {
                        case 1000001:
                            if (!TextUtils.isEmpty(strLIZJ) && (c2381651I4y10 = this.q) != null && !TextUtils.isEmpty(c2381651I4y10.LJFF()) && strLIZJ.contains(this.q.LJFF())) {
                                if (QmiHandler.hasMessages2(this.o, 140001)) {
                                    QmiHandler.removeMessages2(this.o, 140001);
                                }
                                WeakHandler weakHandler = this.o;
                                weakHandler.sendMessage(weakHandler.obtainMessage(140001));
                            }
                            if (!TextUtils.isEmpty(strLIZJ) && (c2381651I4y9 = this.r) != null && !TextUtils.isEmpty(c2381651I4y9.LJFF()) && strLIZJ.contains(this.r.LJFF())) {
                                if (QmiHandler.hasMessages2(this.p, 140002)) {
                                    QmiHandler.removeMessages2(this.p, 140002);
                                }
                                WeakHandler weakHandler2 = this.p;
                                weakHandler2.sendMessage(weakHandler2.obtainMessage(140002));
                                break;
                            }
                            break;
                        case BuildConfig.VERSION_CODE /* 1000002 */:
                            C2378191HwU c2378191HwU = this.N;
                            if (c2378191HwU.b != null && (iLinkServiceExternal = c2378191HwU.c) != null && (regionService = iLinkServiceExternal.getRegionService()) != null) {
                                AObjectS187S0100000_52 aObjectS187S0100000_52 = c2378191HwU.b;
                                Intrinsics.checkNotNull(aObjectS187S0100000_52);
                                regionService.JS0(aObjectS187S0100000_52);
                            }
                            if (!TextUtils.isEmpty(strLIZJ) && (c2381651I4y8 = this.q) != null && !TextUtils.isEmpty(c2381651I4y8.LJFF()) && strLIZJ.contains(this.q.LJFF())) {
                                if (iMax > 0) {
                                    this.T = true;
                                    this.u = 1;
                                }
                                this.x = new JSONObject();
                                this.y = new JSONObject();
                                this.B = new HashMap();
                                this.G = LJIIIZ();
                                this.E = 0;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(this.q.getGiftId());
                                sb.append("");
                                String strRelease = StringBuilderCache.release(sb);
                                this.V = iMax;
                                this.x.put(strRelease, 1);
                                this.a.LLJILLL(LIZIZ(this.q), ILiveEffectComposerManager.EffectInstanceType.DEFAULT, "StickerMessageManager_sendEffectMsg");
                                LIZJ(this.q, this.V);
                                this.w = 0;
                            }
                            if (!TextUtils.isEmpty(strLIZJ) && (c2381651I4y7 = this.r) != null && !TextUtils.isEmpty(c2381651I4y7.LJFF()) && strLIZJ.contains(this.r.LJFF())) {
                                if (iMax > 0) {
                                    this.U = true;
                                    this.v = 1;
                                }
                                this.z = new JSONObject();
                                this.A = new JSONObject();
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append(this.r.getGiftId());
                                sb2.append("");
                                this.z.put(StringBuilderCache.release(sb2), 1);
                                this.W = iMax;
                                this.a.LLJILLL(LIZIZ(this.r), ILiveEffectComposerManager.EffectInstanceType.DEFAULT, "StickerMessageManager_sendEffectMsg");
                                LIZJ(this.r, this.W);
                                this.C = new HashMap();
                                this.H = LJIIIZ();
                                this.F = 0;
                                break;
                            }
                            break;
                        case 1000005:
                            if (!TextUtils.isEmpty(strLIZJ) && (c2381651I4y6 = this.q) != null && !TextUtils.isEmpty(c2381651I4y6.LJFF()) && strLIZJ.contains(this.q.LJFF())) {
                                this.V = iMax;
                                LIZJ(this.q, iMax);
                            }
                            if (!TextUtils.isEmpty(strLIZJ) && (c2381651I4y5 = this.r) != null && !TextUtils.isEmpty(c2381651I4y5.LJFF()) && strLIZJ.contains(this.r.LJFF())) {
                                this.W = iMax;
                                LIZJ(this.r, iMax);
                                break;
                            }
                            break;
                        case 1000006:
                            if (!TextUtils.isEmpty(strLIZJ) && (c2381651I4y4 = this.q) != null && !TextUtils.isEmpty(c2381651I4y4.LJFF()) && strLIZJ.contains(this.q.LJFF())) {
                                if (QmiHandler.hasMessages2(this.o, 140005)) {
                                    QmiHandler.removeMessages2(this.o, 140005);
                                }
                                WeakHandler weakHandler3 = this.o;
                                weakHandler3.sendMessage(weakHandler3.obtainMessage(140005));
                            }
                            if (!TextUtils.isEmpty(strLIZJ) && (c2381651I4y3 = this.r) != null && !TextUtils.isEmpty(c2381651I4y3.LJFF()) && strLIZJ.contains(this.r.LJFF())) {
                                if (QmiHandler.hasMessages2(this.p, 140006)) {
                                    QmiHandler.removeMessages2(this.p, 140006);
                                }
                                WeakHandler weakHandler4 = this.p;
                                weakHandler4.sendMessage(weakHandler4.obtainMessage(140006));
                                break;
                            }
                            break;
                        case 1000007:
                            if (strLIZJ.contains("livesdk_gift_interaction")) {
                                C2381651I4y c2381651I4y11 = this.q;
                                if (c2381651I4y11 != null && !TextUtils.isEmpty(c2381651I4y11.LJFF()) && strLIZJ.contains(this.q.LJFF())) {
                                    this.G = LJIIIZ();
                                }
                                C2381651I4y c2381651I4y12 = this.r;
                                if (c2381651I4y12 != null && !TextUtils.isEmpty(c2381651I4y12.LJFF()) && strLIZJ.contains(this.r.LJFF())) {
                                    this.H = LJIIIZ();
                                }
                                if (jSONObject.has("params")) {
                                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("params");
                                    int iOptInt = jSONObjectOptJSONObject.optInt("recognize_anchor", 0);
                                    if (iOptInt > 0) {
                                        C2381651I4y c2381651I4y13 = this.q;
                                        if (c2381651I4y13 != null && strLIZJ.contains(c2381651I4y13.LJFF())) {
                                            this.E = iOptInt;
                                        }
                                        C2381651I4y c2381651I4y14 = this.r;
                                        if (c2381651I4y14 != null && strLIZJ.contains(c2381651I4y14.LJFF())) {
                                            this.F = iOptInt;
                                        }
                                    }
                                    if (jSONObjectOptJSONObject.has("interaction_type")) {
                                        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("interaction_type");
                                        Iterator<String> itKeys = jSONObjectOptJSONObject2.keys();
                                        while (itKeys.hasNext()) {
                                            String next = itKeys.next();
                                            int iOptInt2 = jSONObjectOptJSONObject2.optInt(next, 0);
                                            if (iOptInt2 > 0) {
                                                C2381651I4y c2381651I4y15 = this.q;
                                                if (c2381651I4y15 != null && strLIZJ.contains(c2381651I4y15.LJFF())) {
                                                    ((HashMap) this.B).put(next, Integer.valueOf((((HashMap) this.B).containsKey(next) ? ((Integer) ((HashMap) this.B).get(next)).intValue() : 0) + iOptInt2));
                                                }
                                                C2381651I4y c2381651I4y16 = this.r;
                                                if (c2381651I4y16 != null && strLIZJ.contains(c2381651I4y16.LJFF())) {
                                                    ((HashMap) this.C).put(next, Integer.valueOf((((HashMap) this.C).containsKey(next) ? ((Integer) ((HashMap) this.C).get(next)).intValue() : 0) + iOptInt2));
                                                }
                                            }
                                        }
                                        break;
                                    }
                                }
                            }
                            break;
                    }
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.bro.dut.sti", "lam46efsdkinf10", "org/json/JSONException", ProfileManager.VERSION);
                    throw new RuntimeException(e);
                }
            } else if (iLIZ == 101 && iLIZIZ == 1000001) {
                try {
                    if (!TextUtils.isEmpty(strLIZJ)) {
                        JSONObject jSONObject2 = new JSONObject(strLIZJ);
                        String strOptString = jSONObject2.optString("apiPath");
                        String strOptString2 = jSONObject2.optString("extraInfo");
                        this.w = new JSONObject(strOptString2).optInt("score");
                        CommonRoomContext commonRoomContext = (CommonRoomContext) C183P.LJFF(RoomContext.class);
                        Room value = (commonRoomContext == null || commonRoomContext.getRoom().getValue() == null) ? null : commonRoomContext.getRoom().getValue();
                        if (!strOptString.isEmpty() && value != null) {
                            ((InterfaceC21244317yA) C1486650ogG.LIZJ(InterfaceC21244317yA.class)).LJLJLLL(strOptString, strOptString2, String.valueOf(value.getRoomId()));
                        }
                    }
                } catch (JSONException e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.a.l.bro.dut.sti", "lam46efsdkinf10", "org/json/JSONException", ProfileManager.VERSION);
                    throw new RuntimeException(e2);
                }
            }
        }
        if (c638600OuV.LIZLLL() == 17) {
            if (c638600OuV.LIZ() == 10) {
                if (!strLIZJ.isEmpty()) {
                    C2381651I4y c2381651I4y17 = this.q;
                    C2381651I4y c2381651I4y18 = (c2381651I4y17 == null || c2381651I4y17.LJFF() == null || !strLIZJ.contains(this.q.LJFF())) ? null : this.q;
                    C2381651I4y c2381651I4y19 = this.r;
                    if (c2381651I4y19 != null && c2381651I4y19.LJFF() != null && strLIZJ.contains(this.r.LJFF())) {
                        c2381651I4y18 = this.r;
                    }
                    if (c2381651I4y18 != null && c2381651I4y18.LJII() > 0) {
                        try {
                            long jLIZIZ = TimeUtil.LIZIZ();
                            long jLJII = jLIZIZ - c2381651I4y18.LJII();
                            long jLJII2 = c2381651I4y18.LJII() - c2381651I4y18.LJI();
                            try {
                                long j = c2381651I4y18.f5019Y - c2381651I4y18.f5018X;
                                long jLJI = c2381651I4y18.LJI() - c2381651I4y18.LIZJ();
                                long jLIZJ = jLIZIZ - c2381651I4y18.LIZJ();
                                try {
                                    JSONObject jSONObject3 = new JSONObject();
                                    try {
                                        jSONObject3.put("effect_info", c638600OuV.LIZJ());
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append(jLJII);
                                        sb3.append("");
                                        jSONObject3.put("duration", StringBuilderCache.release(sb3));
                                        StringBuilder sb4 = StringBuilderCache.get();
                                        sb4.append(jLJII2);
                                        sb4.append("");
                                        jSONObject3.put("dequeue_duration", StringBuilderCache.release(sb4));
                                        StringBuilder sb5 = StringBuilderCache.get();
                                        sb5.append(jLJI);
                                        sb5.append("");
                                        jSONObject3.put("send_api_duration", StringBuilderCache.release(sb5));
                                        StringBuilder sb6 = StringBuilderCache.get();
                                        sb6.append(jLIZJ);
                                        sb6.append("");
                                        jSONObject3.put("all_duration", StringBuilderCache.release(sb6));
                                        StringBuilder sb7 = StringBuilderCache.get();
                                        sb7.append(j);
                                        sb7.append("");
                                        jSONObject3.put("fetch_assets_duration", StringBuilderCache.release(sb7));
                                        jSONObject3.put("asset_predownload", c2381651I4y18.W ? "0" : ProfileManager.VERSION);
                                        StringBuilder sb8 = StringBuilderCache.get();
                                        sb8.append(c2381651I4y18.Z);
                                        sb8.append("");
                                        jSONObject3.put("queue_size", StringBuilderCache.release(sb8));
                                        jSONObject3.put("gift_id", String.valueOf(c2381651I4y18.getGiftId()));
                                        jSONObject3.put("effect_id", String.valueOf(c2381651I4y18.getEffectId()));
                                        if (c2381651I4y18.LIZLLL() != null) {
                                            jSONObject3.put("effect_play_type", "together");
                                        } else {
                                            jSONObject3.put("effect_play_type", "independent");
                                        }
                                        try {
                                            AssetsModel assetsModel = (AssetsModel) this.i.Wa(LJIIIIZZ(c2381651I4y18).getPrimaryEffectId());
                                            if (assetsModel != null) {
                                                StringBuilder sb9 = StringBuilderCache.get();
                                                sb9.append(assetsModel.getPlayChannel());
                                                sb9.append("");
                                                jSONObject3.put("interact_gift_type", StringBuilderCache.release(sb9));
                                            }
                                            HashMap<String, String> map = new HashMap<>();
                                            StringBuilder sb10 = StringBuilderCache.get();
                                            sb10.append(jLIZJ);
                                            sb10.append("");
                                            map.put("all_duration", StringBuilderCache.release(sb10));
                                            StringBuilder sb11 = StringBuilderCache.get();
                                            sb11.append(jLJII);
                                            sb11.append("");
                                            map.put("render_duration", StringBuilderCache.release(sb11));
                                            StringBuilder sb12 = StringBuilderCache.get();
                                            sb12.append(jLJII2);
                                            sb12.append("");
                                            map.put("queue_duration", StringBuilderCache.release(sb12));
                                            StringBuilder sb13 = StringBuilderCache.get();
                                            sb13.append(jLJI);
                                            sb13.append("");
                                            map.put("api_duration", StringBuilderCache.release(sb13));
                                            StringBuilder sb14 = StringBuilderCache.get();
                                            sb14.append(c2381651I4y18.Z);
                                            sb14.append("");
                                            map.put("queue_size", StringBuilderCache.release(sb14));
                                            map.put("asset_predownload", c2381651I4y18.W ? "0" : ProfileManager.VERSION);
                                            StringBuilder sb15 = StringBuilderCache.get();
                                            sb15.append(j);
                                            sb15.append("");
                                            map.put("fetch_assets_duration", StringBuilderCache.release(sb15));
                                            if (c2381651I4y18.LIZLLL() != null) {
                                                map.put("effect_play_type", "together");
                                            } else {
                                                map.put("effect_play_type", "independent");
                                            }
                                            if (assetsModel != null) {
                                                StringBuilder sb16 = StringBuilderCache.get();
                                                sb16.append(assetsModel.getPlayChannel());
                                                sb16.append("");
                                                map.put("interact_gift_type", StringBuilderCache.release(sb16));
                                            }
                                            StringBuilder sb17 = StringBuilderCache.get();
                                            sb17.append(c2381651I4y18.getEffectId());
                                            sb17.append("");
                                            map.put("effect_id", StringBuilderCache.release(sb17));
                                            StringBuilder sb18 = StringBuilderCache.get();
                                            sb18.append(c2381651I4y18.getGiftId());
                                            sb18.append("");
                                            map.put("gift_id", StringBuilderCache.release(sb18));
                                            map.put("traceId", c2381651I4y18.getTraceId());
                                            this.b.stickFirstFrameEvent(c2381651I4y18.getTraceId(), "first_frame", jSONObject3, map);
                                        } catch (Exception e3) {
                                            e = e3;
                                            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.dut.sti", "lam46efsdkinf10", "java/lang/Exception", ProfileManager.VERSION);
                                        }
                                    } catch (Exception e4) {
                                        e = e4;
                                    }
                                } catch (Exception e5) {
                                    e = e5;
                                }
                            } catch (Exception e6) {
                                e = e6;
                            }
                        } catch (Exception e7) {
                            e = e7;
                        }
                    }
                }
            } else {
                if (c638600OuV.LIZ() == 11) {
                    if (!strLIZJ.isEmpty()) {
                        C2381651I4y c2381651I4y20 = this.q;
                        C2381651I4y c2381651I4y21 = (c2381651I4y20 == null || c2381651I4y20.LJFF() == null || !strLIZJ.contains(this.q.LJFF())) ? null : this.q;
                        C2381651I4y c2381651I4y22 = this.r;
                        if (c2381651I4y22 != null && c2381651I4y22.LJFF() != null && strLIZJ.contains(this.r.LJFF())) {
                            c2381651I4y21 = this.r;
                        }
                        if (c2381651I4y21 != null) {
                            if (c2381651I4y21.H0 == null) {
                                throw new NullPointerException("size");
                            }
                            c2381651I4y21.H0.add(strLIZJ);
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (c638600OuV.LIZ() == 3) {
                    C2381651I4y c2381651I4y23 = this.r;
                    if (c2381651I4y23 != null && c2381651I4y23.LJFF() != null && c638600OuV.LIZJ().contains(this.r.LJFF())) {
                        c2381651I4y2 = this.r;
                    } else {
                        c2381651I4y2 = this.q;
                    }
                    if (c2381651I4y2 != null && !c2381651I4y2.L0) {
                        HashMap<String, String> map2 = new HashMap<>();
                        StringBuilder sb19 = StringBuilderCache.get();
                        sb19.append(c2381651I4y2.getEffectId());
                        sb19.append("");
                        map2.put("effect_id", StringBuilderCache.release(sb19));
                        StringBuilder sb20 = StringBuilderCache.get();
                        sb20.append(c2381651I4y2.getGiftId());
                        sb20.append("");
                        map2.put("gift_id", StringBuilderCache.release(sb20));
                        StringBuilder sb21 = StringBuilderCache.get();
                        sb21.append(c2381651I4y2.LIZIZ());
                        sb21.append("");
                        map2.put("gift_type", StringBuilderCache.release(sb21));
                        StringBuilder sb22 = StringBuilderCache.get();
                        sb22.append(c2381651I4y2.getTraceId());
                        sb22.append("");
                        map2.put("trace_id", StringBuilderCache.release(sb22));
                        map2.put("load_state", "success");
                        c2381651I4y2.L0 = true;
                        this.b.reportStickResourceLoadResult(map2);
                        this.b.monitorEffectPlayEvent(c2381651I4y2, "effect_engine_callback", 0, "effect sdk load resource fail", LJIJ(ImmutableMap.of("resourceId", Long.valueOf(c2381651I4y2.getEffectId()))));
                        return;
                    }
                    return;
                }
                if (c638600OuV.LIZ() == 4) {
                    C2381651I4y c2381651I4y24 = this.r;
                    if (c2381651I4y24 != null && c2381651I4y24.LJFF() != null && c638600OuV.LIZJ().contains(this.r.LJFF())) {
                        c2381651I4y = this.r;
                    } else {
                        c2381651I4y = this.q;
                    }
                    if (c2381651I4y != null && !c2381651I4y.L0) {
                        HashMap<String, String> map3 = new HashMap<>();
                        StringBuilder sb23 = StringBuilderCache.get();
                        sb23.append(c2381651I4y.getEffectId());
                        sb23.append("");
                        map3.put("effect_id", StringBuilderCache.release(sb23));
                        StringBuilder sb24 = StringBuilderCache.get();
                        sb24.append(c2381651I4y.getGiftId());
                        sb24.append("");
                        map3.put("gift_id", StringBuilderCache.release(sb24));
                        StringBuilder sb25 = StringBuilderCache.get();
                        sb25.append(c2381651I4y.getTraceId());
                        sb25.append("");
                        map3.put("trace_id", StringBuilderCache.release(sb25));
                        map3.put("load_state", "fail");
                        c2381651I4y.L0 = true;
                        this.b.reportStickResourceLoadResult(map3);
                        this.b.monitorEffectPlayEvent(c2381651I4y, "resource_check_state", 5, "effect sdk load resource fail", LJIJ(ImmutableMap.of("resourceId", Long.valueOf(c2381651I4y.getEffectId()), "resource_state_code", "5")));
                    }
                }
            }
        }
    }

    public final String LJIIIZ() {
        IInteractService iInteractService = this.j;
        String strChangeMode2String = iInteractService.changeMode2String(iInteractService.getLinkMode());
        if (TextUtils.isEmpty(strChangeMode2String)) {
            return "normal_video_live";
        }
        return strChangeMode2String;
    }

    public final void LJIIJJI() {
        RoomContext roomContextVo1;
        if (this.P == null && (roomContextVo1 = RoomContext.vo1()) != null) {
            this.P = roomContextVo1.getLiveStream().getValue();
        }
    }

    public final void LIZLLL() throws JSONException {
        if (this.L && this.h && this.M > 0 && System.currentTimeMillis() - this.K > this.M) {
            LJIJJLI();
        }
    }

    public final void LJFF() {
        final String nickName = this.q.i.getNickName();
        Observable<C941030aUE<C1GNN>> observableCheckUserNameLegality = ((StickerGiftApi) LiveBroadcastBaseClient.LIZ(StickerGiftApi.class)).checkUserNameLegality(nickName);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        observableCheckUserNameLegality.compose(new C945080aal()).subscribe(new Consumer() { // from class: X.1I50
            /* JADX WARN: Multi-variable type inference failed */
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) throws Throwable {
                C2381611I4u c2381611I4u = this.a;
                String str = nickName;
                C1430760nE7 c1430760nE7 = (C1430760nE7) obj;
                if (!c2381611I4u.f5016m) {
                    c2381611I4u.b.monitorEffectPlayEvent(c2381611I4u.q, "valid_resource_path", 1, "try create custom sticker image but mIsPlaying is FALSE", (JSONObject) null);
                    return;
                }
                if (((C1GNN) c1430760nE7.data).LIZ()) {
                    str = null;
                }
                c2381611I4u.LJ(str);
            }
        }, new AConsumerS139S0100000_52(this, 25));
    }

    public final void LJJI() {
        try {
            ((IGiftServiceExternal) ServiceManager.getService(IGiftServiceExternal.class)).setGiftAnimationEngine(GiftType.STICKER_GIFT, this.f5015X);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.dut.sti", "st", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("StickerMessageManager", e.toString());
        }
    }

    public final void LJI() {
        QmiHandler.removeCallbacksAndMessages2(this.o, null);
        QmiHandler.removeCallbacksAndMessages2(this.p, null);
        this.k.clear();
        this.l.clear();
        InterfaceC2381661I4z interfaceC2381661I4z = this.a;
        if (interfaceC2381661I4z != null) {
            ILiveEffectComposerManager.EffectInstanceType effectInstanceType = ILiveEffectComposerManager.EffectInstanceType.DEFAULT;
            interfaceC2381661I4z.R4(effectInstanceType, null);
            this.a.of(effectInstanceType);
            C671970QHg c671970QHg = this.Q;
            if (c671970QHg != null) {
                this.a.LLLLJ(c671970QHg);
            }
            InterfaceC2381661I4z interfaceC2381661I4z2 = this.a;
            ILiveEffectComposerManager.EffectInstanceType effectInstanceType2 = ILiveEffectComposerManager.EffectInstanceType.RENDER_FILTER;
            interfaceC2381661I4z2.R4(effectInstanceType2, null);
            this.a.of(effectInstanceType2);
            if (this.R != null && new SSettingKey<Boolean>() { // from class: X.0Ony
                {
                    Boolean bool = Boolean.TRUE;
                }
            }.getValue().booleanValue()) {
                this.a.LLLLJ(this.R);
            }
        }
        ((IGiftServiceExternal) ServiceManager.getService(IGiftServiceExternal.class)).removeAnimationEngine(GiftType.STICKER_GIFT);
        final C2378191HwU c2378191HwU = this.N;
        c2378191HwU.getClass();
        MessageCenter.removeListener(c2378191HwU);
        c2378191HwU.d.post(new Runnable() { // from class: X.1HwX
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ILinkServiceExternal iLinkServiceExternal;
                InterfaceC1641120shP regionService;
                C2378191HwU c2378191HwU2 = c2378191HwU;
                if (c2378191HwU2.b != null && (iLinkServiceExternal = c2378191HwU2.c) != null && (regionService = iLinkServiceExternal.getRegionService()) != null) {
                    AObjectS187S0100000_52 aObjectS187S0100000_52 = c2378191HwU2.b;
                    Intrinsics.checkNotNull(aObjectS187S0100000_52);
                    regionService.Hq0(aObjectS187S0100000_52);
                }
            }
        });
        this.P = null;
        this.D.clear();
    }

    public final void LJIJJ() {
        this.f5013J = System.currentTimeMillis();
        if (!new SSettingKey<Boolean>() { // from class: X.0Okq
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue().booleanValue() || this.q == null) {
            return;
        }
        QmiHandler.removeMessages2(this.o, 140001);
        IAssetsManager assetsManager = ((IGiftServiceExternal) ServiceManager.getService(IGiftServiceExternal.class)).getAssetsManager();
        if (assetsManager != null) {
            AssetsModel assetsModel = (AssetsModel) assetsManager.Wa(this.q.b);
            long duration = this.q.R;
            if (assetsModel != null && assetsModel.getLokiExtraModel() != null && assetsModel.getLokiExtraModel().getDuration() != 0) {
                duration = assetsModel.getLokiExtraModel().getDuration();
            }
            WeakHandler weakHandler = this.o;
            weakHandler.sendMessageDelayed(weakHandler.obtainMessage(140001), duration);
        }
    }

    public final void LJIJJLI() throws JSONException {
        this.a.of(ILiveEffectComposerManager.EffectInstanceType.DEFAULT);
        HashMap map = new HashMap();
        C2381651I4y c2381651I4y = this.r;
        if (c2381651I4y != null) {
            map.put("gift_id", String.valueOf(c2381651I4y.l));
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j = this.K;
            if (j != 0) {
                map.put("show_time", String.valueOf(jCurrentTimeMillis - j));
                C2359291HGy.LIZLLL().sendLog("livesdk_gift_effect_show_finish", map, Room.class, new C274780Aj3());
            }
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("effect_info", this.r.H0);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro.dut.sti", "relspehan", "java/lang/Exception", ProfileManager.VERSION);
            }
            this.b.monitorEffectPlayEvent(this.r, "effect_play_end", 0, (String) null, jSONObject);
        }
        if (this.U) {
            LJIIZILJ(this.r, this.v, this.f5017t.getTotalMoney(), this.z, this.A);
        }
        this.r = null;
        this.n = false;
        this.M = -1L;
        this.K = 0L;
        this.W = 0;
        this.L = false;
        QmiHandler.removeMessages2(this.p, 140003);
        QmiHandler.removeMessages2(this.p, 140002);
        RxBus.LIZJ().LIZ(new GestureGiftGuideEvent(false, "", null));
        ((IPerformanceManager) ServiceManager.getService(IPerformanceManager.class)).onModuleStop("gift_sticker");
        C1646600sqF c1646600sqF = C1646600sqF.LIZ;
        if (c1646600sqF.getValue().intValue() > 0) {
            this.p.postDelayed(new ARunnableS388S0100000_52(this, 9), c1646600sqF.getValue().longValue());
        } else {
            LJJIII();
        }
    }

    public final void LJJIII() throws JSONException {
        if (this.l.size() != 0 && !this.n) {
            GiftMessage giftMessagePollFirst = this.l.pollFirst();
            this.f5017t = giftMessagePollFirst;
            if (LJIIL(giftMessagePollFirst.getTimeStamp())) {
                LJIJI(this.f5017t.getGiftId(), this.f5017t.getTimeStamp(), C21202217rN.LIZ.getValue().longValue() * 1000, this.f5017t.getLogId(), System.currentTimeMillis() - this.f5017t.getTimeStamp());
                this.b.monitorEffectPlayEvent(this.f5017t, "effect_task_dequeue", 1, "message has been expired", (JSONObject) null);
                LJJIII();
                return;
            }
            this.n = true;
            Observable.create(new AOSubscribeS787S0100000_52(this, 2)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS139S0100000_52(this, 23), new AConsumerS139S0100000_52(this, 24));
        }
    }

    public final void LJJIIJ() throws JSONException {
        if (this.f5016m) {
            return;
        }
        if (this.k.size() == 0) {
            if (this.d) {
                HashMap<String, String> map = new HashMap<>();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.S);
                sb.append("");
                map.put("receive_stick", StringBuilderCache.release(sb));
                this.S = 0L;
                this.b.reportStickEffectRenderResult(map);
                return;
            }
            return;
        }
        GiftMessage giftMessagePollFirst = this.k.pollFirst();
        this.s = giftMessagePollFirst;
        if (LJIIL(giftMessagePollFirst.getTimeStamp())) {
            LJIJI(this.s.getGiftId(), this.s.getTimeStamp(), C21202217rN.LIZ.getValue().longValue() * 1000, this.s.getLogId(), System.currentTimeMillis() - this.s.getTimeStamp());
            this.b.monitorEffectPlayEvent(this.s, "effect_task_dequeue", 1, "message has been expired", (JSONObject) null);
            if (this.d) {
                HashMap<String, String> map2 = new HashMap<>();
                map2.put("render_result", "gift_expire");
                this.b.reportStickEffectRenderResult(map2);
            }
            LJJIIJ();
            return;
        }
        this.f5016m = true;
        if (this.d) {
            C2381651I4y c2381651I4yLJIIJ = LJIIJ(this.s);
            if (c2381651I4yLJIIJ != null) {
                this.b.monitorEffectPlayEvent(c2381651I4yLJIIJ, "effect_task_dequeue", 0, (String) null, (JSONObject) null);
                LJJIIJZLJL(c2381651I4yLJIIJ);
                return;
            } else {
                this.f5016m = false;
                this.b.monitorEffectPlayEvent(this.s, "effect_task_dequeue_error", 1, "getStickerEffectMessage failed", (JSONObject) null);
                return;
            }
        }
        Observable.create(new AOSubscribeS787S0100000_52(this, 1)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS139S0100000_52(this, 26), new AConsumerS139S0100000_52(this, 27));
    }

    public final void LJJIFFI() {
        AssetsModel assetsModel;
        boolean z;
        AssetsModel assetsModel2;
        if (this.q == null) {
            return;
        }
        LJIILJJIL(this.s);
        LJIILLIIL(this.q);
        HashMap map = new HashMap();
        map.put("gift_id", String.valueOf(this.q.l));
        ((IPerformanceManager) ServiceManager.getService(IPerformanceManager.class)).onModuleStart("gift_sticker", map);
        ((IPerformanceManager) ServiceManager.getService(IPerformanceManager.class)).monitorPerformance("show_sticker_gift");
        C2378191HwU c2378191HwU = this.N;
        String strValueOf = String.valueOf(this.q.l);
        c2378191HwU.getClass();
        Intrinsics.checkNotNullParameter(strValueOf, "<set-?>");
        c2378191HwU.a = strValueOf;
        IAssetsManager assetsManager = ((IGiftServiceExternal) ServiceManager.getService(IGiftServiceExternal.class)).getAssetsManager();
        C2381651I4y c2381651I4y = this.q;
        long duration = c2381651I4y.R;
        if (assetsManager != null && (assetsModel2 = (AssetsModel) assetsManager.Wa(c2381651I4y.b)) != null) {
            if (assetsModel2.getLokiExtraModel() != null && assetsModel2.getLokiExtraModel().getDuration() != 0) {
                duration = assetsModel2.getLokiExtraModel().getDuration();
            }
            if (!TextUtils.isEmpty(assetsModel2.lynxSchema)) {
                RxBus.LIZJ().LIZ(new GestureGiftGuideEvent(true, assetsModel2.lynxSchema, LJIIIIZZ(this.q)));
            }
        }
        LJIIJJI();
        if (assetsManager != null && this.P != null && !this.f5014O && (assetsModel = (AssetsModel) assetsManager.Wa(this.q.b)) != null && assetsModel.getLokiExtraModel() != null) {
            C0AKR lokiExtraModel = assetsModel.getLokiExtraModel();
            if (lokiExtraModel.getAudioGraph() != null) {
                List<String> sources = lokiExtraModel.getAudioGraph().getSources();
                boolean z2 = false;
                if (sources != null && sources.contains("mic")) {
                    z = true;
                } else {
                    z = false;
                    if (sources != null) {
                    }
                    this.P.setupAudioGraphStickerContext(z, z2, lokiExtraModel.getAudioGraph().getUseOutput());
                    this.f5014O = true;
                }
                if (sources.contains("music")) {
                    z2 = true;
                }
                this.P.setupAudioGraphStickerContext(z, z2, lokiExtraModel.getAudioGraph().getUseOutput());
                this.f5014O = true;
            }
        }
        this.f5013J = System.currentTimeMillis();
        Sticker stickerLJJII = LJJII(this.q);
        this.b.monitorEffectPlayEvent(this.q, "effect_engine_start", 0, (String) null, LJIJ(ImmutableMap.of("duration", Long.valueOf(duration), "isHighCostAsset", Boolean.valueOf(stickerLJJII.isHighCost()))));
        C2381651I4y c2381651I4y2 = this.q;
        LJIL(c2381651I4y2, (AssetsModel) assetsManager.Wa(c2381651I4y2.b));
        this.q.U = TimeUtil.LIZJ();
        this.a.Zd(stickerLJJII, ILiveEffectComposerManager.EffectInstanceType.DEFAULT);
        WeakHandler weakHandler = this.o;
        weakHandler.sendMessageDelayed(weakHandler.obtainMessage(140001), duration);
    }

    public static ILiteGiftProtocol LJII(GiftMessage giftMessage) {
        if (giftMessage.getClientGiftSource() == 1) {
            return giftMessage.getGift();
        }
        return ((IGiftServiceExternal) ServiceManager.getService(IGiftServiceExternal.class)).findLiteGiftById(giftMessage.getGiftId());
    }

    public static ILiteGiftProtocol LJIIIIZZ(C2381651I4y c2381651I4y) {
        if (c2381651I4y == null) {
            return null;
        }
        if (c2381651I4y.D == 1) {
            return c2381651I4y.C;
        }
        return ((IGiftServiceExternal) ServiceManager.getService(IGiftServiceExternal.class)).findLiteGiftById(c2381651I4y.l);
    }

    public static boolean LJIIL(long j) {
        if (j != 0) {
            C21202217rN c21202217rN = C21202217rN.LIZ;
            if (c21202217rN.getValue().longValue() > 0) {
                if (j + (c21202217rN.getValue().longValue() * 1000) < System.currentTimeMillis()) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public static JSONObject LJIJ(Map map) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry entry : map.entrySet()) {
            try {
                jSONObject.put((String) entry.getKey(), entry.getValue());
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro.dut.sti", "matj", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return jSONObject;
    }

    public static Sticker LJJII(C2381651I4y c2381651I4y) {
        Sticker sticker = new Sticker();
        sticker.setId(c2381651I4y.l);
        sticker.setUnzipPath(c2381651I4y.d);
        sticker.setStickerPanel("effect_gift");
        AssetsModel assetsModel = (AssetsModel) ((IGiftServiceExternal) ServiceManager.getService(IGiftServiceExternal.class)).getAssetsManager().Wa(c2381651I4y.b);
        if (assetsModel != null) {
            sticker.setHighCost(assetsModel.isHighCostAsset());
        }
        return sticker;
    }

    public static void LJIILJJIL(GiftMessage giftMessage) {
        Room value;
        HashMap map = new HashMap();
        if (giftMessage != null) {
            map.put("gift_id", String.valueOf(giftMessage.getGiftId()));
            map.put("gift_cnt", String.valueOf(1));
            map.put("gift_price", String.valueOf(giftMessage.getTotalMoney()));
        }
        CommonRoomContext commonRoomContext = (CommonRoomContext) C183P.LJFF(RoomContext.class);
        if (commonRoomContext != null && (value = commonRoomContext.getRoom().getValue()) != null) {
            map.put("request_id", value.getRequestId());
        }
        C2359291HGy.LIZLLL().sendLog("livesdk_face_gift_show", map, LiveShareLog.class, Room.class, new C274780Aj3());
    }

    public final C638600OuV LIZIZ(C2381651I4y c2381651I4y) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, c2381651I4y.d);
            jSONObject.put("platform", 0);
            jSONObject.put(Scene.SCENE_SERVICE, this.j.getLinkMode());
            StringBuilder sb = StringBuilderCache.get();
            sb.append("buildInitMsg jsonObject = ");
            sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            ALogger.e("StickerMessageManager", StringBuilderCache.release(sb));
            return new C638600OuV(57, 100, 10000000, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.dut.sti", "buinms", "org/json/JSONException", ProfileManager.VERSION);
            throw new RuntimeException(e);
        }
    }

    public final void LJJIIJZLJL(C2381651I4y c2381651I4y) {
        this.q = c2381651I4y;
        if (this.d && c2381651I4y != null) {
            TimeUtil.LIZJ();
            c2381651I4y.getClass();
            if (this.s.getMaps() != null && this.s.getMaps().get(11) != null) {
                c2381651I4y.Z = this.s.getMaps().get(11).longValue();
            }
        }
        C2381641I4x c2381641I4x = new C2381641I4x(this);
        C2381651I4y c2381651I4y2 = this.q;
        if (c2381651I4y2 != null) {
            c2381651I4y2.f5018X = LiveNtpUtil.currentTimeMillis();
        }
        ((IGiftServiceExternal) ServiceManager.getService(IGiftServiceExternal.class)).downloadAssets("effects", this.q.b, c2381641I4x, 4);
    }

    public static C2381651I4y LJIIJ(GiftMessage giftMessage) {
        ILiteGiftProtocol iLiteGiftProtocolLJII;
        if (giftMessage.getMessageId() == 0 || giftMessage.getFromUser() == null || (iLiteGiftProtocolLJII = LJII(giftMessage)) == null) {
            return null;
        }
        String assetsPath = ((IGiftServiceExternal) ServiceManager.getService(IGiftServiceExternal.class)).getAssetsPath("effects", iLiteGiftProtocolLJII.getPrimaryEffectId());
        C2381651I4y c2381651I4y = new C2381651I4y();
        c2381651I4y.R = iLiteGiftProtocolLJII.getDuration();
        c2381651I4y.V = giftMessage.getGiftTimeStamp();
        c2381651I4y.P0 = giftMessage.getEffectDisplayTs();
        c2381651I4y.S = true;
        c2381651I4y.T = (C1I51) GsonProtectorUtils.fromJson(LiveGsonHelper.get(), iLiteGiftProtocolLJII.getLiveUserPngInfo(), C1I51.class);
        c2381651I4y.a = giftMessage.getMessageId();
        c2381651I4y.l = iLiteGiftProtocolLJII.getId();
        c2381651I4y.b = iLiteGiftProtocolLJII.getPrimaryEffectId();
        c2381651I4y.c = iLiteGiftProtocolLJII.getDiamondCount();
        c2381651I4y.d = assetsPath;
        c2381651I4y.g = giftMessage.isUrgent();
        c2381651I4y.h = giftMessage.getToUser();
        c2381651I4y.i = giftMessage.getFromUser();
        c2381651I4y.x = giftMessage.sendGiftTime;
        c2381651I4y.u = iLiteGiftProtocolLJII.getType();
        c2381651I4y.j = iLiteGiftProtocolLJII.getDescribe();
        c2381651I4y.y = giftMessage.getTraceId();
        c2381651I4y.E = giftMessage.sendTogetherInfo;
        c2381651I4y.D = giftMessage.getClientGiftSource();
        c2381651I4y.C = giftMessage.getGift();
        c2381651I4y.n = giftMessage.getLogId();
        return c2381651I4y;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x017f  */
    /* JADX WARN: Type inference failed for: r0v52, types: [X.0QDs, X.1I52] */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.1I4v] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C2381611I4u(X.InterfaceC2381661I4z r8) {
        /*
            Method dump skipped, instructions count: 386
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2381611I4u.<init>(X.1I4z):void");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:10|(1:27)(1:14)|15|(1:17)|18|(1:20)(2:22|(1:26))|21|(2:52|28)|(2:59|29)|56|38|49) */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x018f, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0190, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, "c.b.a.li.ch.bl.liv111", "sapn", "java/io/IOException", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(java.lang.String r13) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 441
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2381611I4u.LJ(java.lang.String):void");
    }

    public final void LJIILLIIL(C2381651I4y c2381651I4y) {
        long jLongValue;
        Room value;
        Object obj;
        HashMap map = new HashMap();
        ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
        ILiveLogFilter filter2 = C2359291HGy.LIZLLL().getFilter(Room.class);
        if (filter != null) {
            filter.filter(map);
        }
        if (filter2 != null) {
            filter2.filter(map);
        }
        if (this.d && ((HashMap) c2381651I4y.B).get(2) != null) {
            jLongValue = ((Long) ((HashMap) c2381651I4y.B).get(2)).longValue();
        } else {
            jLongValue = 0;
        }
        CommonRoomContext commonRoomContext = (CommonRoomContext) C183P.LJFF(RoomContext.class);
        if (commonRoomContext != null && (value = commonRoomContext.getRoom().getValue()) != null) {
            map.put("request_id", value.getRequestId());
            map.put("room_id", String.valueOf(value.getId()));
            map.put("anchor_id", value.getOwnerUserIdString());
            if (!UserIdCompat.CC.compareEqual(((IUserService) ServiceManager.getService(IUserService.class)).user().getCurrentUserIdStr(), value.getOwnerUserIdString())) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            map.put("is_anchor", obj);
        }
        map.put("gift_id", String.valueOf(c2381651I4y.l));
        map.put("effect_id", String.valueOf(c2381651I4y.b));
        map.put("gift_type", String.valueOf(c2381651I4y.u));
        map.put("ies_effect", ProfileManager.VERSION);
        map.put("gift_effect_type", String.valueOf(5));
        long j = c2381651I4y.x;
        map.put("all_duration", String.valueOf(LiveNtpUtil.currentTimeMillis() - j));
        map.put("gift_role", ProfileManager.VERSION);
        map.put("free_display", "0");
        map.put("asset_predownload", String.valueOf(c2381651I4y.I));
        long j2 = jLongValue - j;
        map.put("msg_dispatch", String.valueOf(j2));
        map.put("all_queue_size", String.valueOf(j2));
        long j3 = c2381651I4y.U;
        long j4 = c2381651I4y.V;
        long j5 = j3 - j4;
        long j6 = c2381651I4y.f5019Y - c2381651I4y.f5018X;
        long j7 = j4 - c2381651I4y.x;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(j5);
        sb.append("");
        map.put("dequeue_duration", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(j7);
        sb2.append("");
        map.put("send_api_duration", StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(j6);
        sb3.append("");
        map.put("fetch_assets_duration", StringBuilderCache.release(sb3));
        if (this.q != null) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(this.q.Z);
            sb4.append("");
            map.put("queue_size", StringBuilderCache.release(sb4));
        }
        C2359291HGy.LIZLLL().sendLog("livesdk_gift_effect_show", map, new Object[0]);
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) throws JSONException {
        if (140001 == message.what) {
            this.a.R4(ILiveEffectComposerManager.EffectInstanceType.DEFAULT, null);
            InterfaceC639450Ovs interfaceC639450Ovs = this.P;
            if (interfaceC639450Ovs != null && this.f5014O) {
                interfaceC639450Ovs.destroyAudioGraphStickerContext();
                this.f5014O = false;
            }
            HashMap map = new HashMap();
            C2381651I4y c2381651I4y = this.q;
            if (c2381651I4y != null) {
                map.put("gift_id", String.valueOf(c2381651I4y.l));
                long jCurrentTimeMillis = System.currentTimeMillis();
                long j = this.f5013J;
                if (j != 0) {
                    map.put("show_time", String.valueOf(jCurrentTimeMillis - j));
                    C2359291HGy.LIZLLL().sendLog("livesdk_gift_effect_show_finish", map, Room.class, new C274780Aj3());
                }
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("effect_info", this.q.H0);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.bro.dut.sti", "hms", "java/lang/Exception", ProfileManager.VERSION);
                }
                this.b.monitorEffectPlayEvent(this.q, "effect_play_end", 0, (String) null, jSONObject);
            }
            if (this.T) {
                LJIIZILJ(this.q, this.u, this.s.getTotalMoney(), this.x, this.y);
            }
            LJIILL(this.q, this.B, this.G, this.E);
            this.E = 0;
            this.q = null;
            this.f5016m = false;
            this.T = false;
            this.V = 0;
            this.B = new HashMap();
            RxBus.LIZJ().LIZ(new GestureGiftGuideEvent(false, "", null));
            ((IPerformanceManager) ServiceManager.getService(IPerformanceManager.class)).onModuleStop("gift_sticker");
            C1646600sqF c1646600sqF = C1646600sqF.LIZ;
            if (c1646600sqF.getValue().intValue() > 0) {
                this.o.postDelayed(new ARunnableS388S0100000_52(this, 8), c1646600sqF.getValue().longValue());
            } else {
                LJJIIJ();
            }
        }
        if (140005 == message.what) {
            if (QmiHandler.hasMessages2(this.o, 140001)) {
                QmiHandler.removeMessages2(this.o, 140001);
            }
            if (this.q != null) {
                WeakHandler weakHandler = this.o;
                weakHandler.sendMessageDelayed(weakHandler.obtainMessage(140001), this.q.R);
            }
        }
        if (140006 == message.what) {
            if (QmiHandler.hasMessages2(this.p, 140002)) {
                QmiHandler.removeMessages2(this.p, 140002);
            }
            if (this.r != null) {
                WeakHandler weakHandler2 = this.p;
                weakHandler2.sendMessageDelayed(weakHandler2.obtainMessage(140002), this.r.R);
            }
        }
        if (140002 == message.what) {
            LJIILL(this.r, this.C, this.H, this.F);
            this.F = 0;
            this.C = new HashMap();
            LJIJJLI();
        }
        if (140003 == message.what) {
            LIZLLL();
        }
    }

    public static void LJIL(C2381651I4y c2381651I4y, AssetsModel assetsModel) {
        boolean zCompareEqual;
        HashMap map = new HashMap();
        CommonRoomContext commonRoomContext = (CommonRoomContext) C183P.LJFF(RoomContext.class);
        if (commonRoomContext != null && commonRoomContext.getRoom().getValue() != null) {
            zCompareEqual = UserIdCompat.CC.compareEqual(((IUserService) ServiceManager.getService(IUserService.class)).user().getCurrentUserIdStr(), commonRoomContext.getRoom().getValue().getOwnerUserIdString());
        } else {
            zCompareEqual = false;
        }
        if (c2381651I4y != null && !c2381651I4y.w && zCompareEqual && assetsModel != null) {
            if (c2381651I4y.P != null) {
                ArrayList arrayList = new ArrayList();
                for (SeriesPlayGiftData seriesPlayGiftData : c2381651I4y.P) {
                    if (seriesPlayGiftData != null && seriesPlayGiftData.getGift() != null) {
                        arrayList.add(String.valueOf(seriesPlayGiftData.getGift().getId()));
                    }
                }
                map.put("series_gift_ids", arrayList);
            }
            map.put("gift_id", String.valueOf(c2381651I4y.l));
            map.put("asset_id", String.valueOf(assetsModel.id));
            IBaseUser iBaseUser = c2381651I4y.i;
            if (iBaseUser != null && iBaseUser.getIdString() != null) {
                map.put("from_user_id", String.valueOf(c2381651I4y.i.getIdString()));
            }
            ((InterfaceC1413680mmZ) C1486650ogG.LIZJ(InterfaceC1413680mmZ.class)).z(ProfitCheckType.ANCHOR_GIFT_EFFECT, map, c2381651I4y.y);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:99:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(X.C2381651I4y r21, int r22) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 392
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2381611I4u.LIZJ(X.1I4y, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJ(java.lang.Long r6, java.lang.String r7, java.lang.String r8) {
        /*
            r5 = this;
            boolean r0 = r5.f
            if (r0 == 0) goto L44
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
            boolean r0 = android.text.TextUtils.isEmpty(r8)
            if (r0 != 0) goto L45
            java.lang.String r0 = "/"
            java.lang.String[] r4 = r8.split(r0)
            int r0 = r4.length
            if (r0 <= 0) goto L45
            int r0 = r4.length
            r1 = 1
            int r0 = r0 - r1
            r2 = r4[r0]
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 == 0) goto L2b
            int r0 = r4.length
            if (r0 <= r1) goto L2b
            int r0 = r4.length
            int r0 = r0 + (-2)
            r2 = r4[r0]
        L2b:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r6)
            java.lang.String r0 = ","
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r3.put(r7, r0)
            X.C303290Bnw.LIZ(r3)
        L44:
            return
        L45:
            java.lang.String r2 = ""
            goto L2b
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2381611I4u.LJJ(java.lang.Long, java.lang.String, java.lang.String):void");
    }

    public static void LJIILL(C2381651I4y c2381651I4y, Map map, String str, int i) {
        Room value;
        String str2;
        if (!new SettingKey<Boolean>() { // from class: X.0810
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue() || c2381651I4y == null) {
            return;
        }
        HashMap map2 = new HashMap();
        map2.put("gift_id", String.valueOf(c2381651I4y.l));
        map2.put("effect_id", String.valueOf(c2381651I4y.b));
        map2.put("message_id", String.valueOf(c2381651I4y.a));
        if (map != null && !CollectionUtils.isEmpty(map.entrySet())) {
            map2.put("interaction_type", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(LJIJ(map)));
        }
        map2.put("sticker_scene", str);
        map2.put("recognize_anchor", String.valueOf(i));
        CommonRoomContext commonRoomContext = (CommonRoomContext) C183P.LJFF(RoomContext.class);
        if (commonRoomContext != null && (value = commonRoomContext.getRoom().getValue()) != null) {
            map2.put("request_id", value.getRequestId());
            map2.put("room_id", String.valueOf(value.getId()));
            map2.put("anchor_id", String.valueOf(value.getOwnerUserIdString()));
            if (UserIdCompat.CC.compareEqual(((IUserService) ServiceManager.getService(IUserService.class)).user().getCurrentUserIdStr(), value.getOwnerUserIdString())) {
                str2 = ProfileManager.VERSION;
            } else {
                str2 = "0";
            }
            map2.put("is_anchor", str2);
            ((IUserService) ServiceManager.getService(IUserService.class)).user().getCurrentUserIdStr();
        }
        C2359291HGy.LIZLLL().sendLog("livesdk_gift_interaction", map2, new Object[0]);
        map.clear();
    }

    public static void LJIJI(long j, long j2, long j3, String str, long j4) throws JSONException {
        HashMap map = new HashMap();
        map.put("gift_id", Long.valueOf(j));
        map.put("asset_id", 0L);
        map.put("log_id", str);
        map.put("receive_time_mills", Long.valueOf(j2));
        map.put("expired_time_mills", Long.valueOf(j3));
        map.put("total_spend_time", Long.valueOf(j4));
        C936910aNa.LJIIIZ(1, C1461700o21.LIZIZ("ttlive_gift_message_expired_status"), 0L, map);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sticker message expired extra:");
        sb.append(map.toString());
        ALogger.e("GiftMessage", StringBuilderCache.release(sb));
    }

    public final void LJIIZILJ(C2381651I4y c2381651I4y, int i, long j, JSONObject jSONObject, JSONObject jSONObject2) {
        Room value;
        String str;
        HashMap map = new HashMap();
        ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
        ILiveLogFilter filter2 = C2359291HGy.LIZLLL().getFilter(Room.class);
        if (filter != null) {
            filter.filter(map);
        }
        if (filter2 != null) {
            filter2.filter(map);
        }
        CommonRoomContext commonRoomContext = (CommonRoomContext) C183P.LJFF(RoomContext.class);
        if (commonRoomContext != null && (value = commonRoomContext.getRoom().getValue()) != null) {
            map.put("request_id", value.getRequestId());
            map.put("room_id", String.valueOf(value.getId()));
            map.put("anchor_id", value.getOwnerUserIdString());
            if (UserIdCompat.CC.compareEqual(((IUserService) ServiceManager.getService(IUserService.class)).user().getCurrentUserIdStr(), value.getOwnerUserIdString())) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            map.put("is_anchor", str);
            String currentUserIdStr = ((IUserService) ServiceManager.getService(IUserService.class)).user().getCurrentUserIdStr();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("");
            sb.append(value.getId());
            sb.append(currentUserIdStr);
            sb.append(c2381651I4y.U);
            map.put("together_effect_id", StringBuilderCache.release(sb));
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(i);
        sb2.append("");
        map.put("gift_cnt", StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(this.w);
        sb3.append("");
        map.put("score", StringBuilderCache.release(sb3));
        map.put("is_sum_score", ProfileManager.VERSION);
        if (c2381651I4y != null) {
            long j2 = c2381651I4y.U / 1000;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(j2);
            sb4.append("");
            map.put("start_time", StringBuilderCache.release(sb4));
            long jLIZJ = TimeUtil.LIZJ() / 1000;
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(jLIZJ);
            sb5.append("");
            map.put("end_time", StringBuilderCache.release(sb5));
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append(jLIZJ - j2);
            sb6.append("");
            map.put("play_duration", StringBuilderCache.release(sb6));
            map.put("gift_id", String.valueOf(c2381651I4y.l));
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append(i * j);
            sb7.append("");
            map.put("money", StringBuilderCache.release(sb7));
        }
        if (jSONObject != null) {
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append(jSONObject.length());
            sb8.append("");
            map.put("user_cnt", StringBuilderCache.release(sb8));
            map.put("user_gift_cnt", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        }
        if (jSONObject2 != null) {
            StringBuilder sb9 = StringBuilderCache.get();
            sb9.append(jSONObject2.length());
            sb9.append("");
            map.put("gift_id_cnt", StringBuilderCache.release(sb9));
        }
        C2359291HGy.LIZLLL().sendLog("livesdk_send_gift_together_effect_show", map, new Object[0]);
    }
}
