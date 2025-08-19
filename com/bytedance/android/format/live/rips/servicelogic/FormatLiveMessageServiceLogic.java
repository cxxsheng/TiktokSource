package com.bytedance.android.format.live.rips.servicelogic;

import X.C01GG;
import X.C0P9E;
import X.C0P9F;
import X.C1881010ywK;
import X.C1E1A;
import X.C21284618Bd;
import X.C2277121Dxr;
import X.C2277461DyP;
import X.C2277931DzA;
import X.C2278231Dze;
import X.C2278291Dzk;
import X.C2278361Dzr;
import X.C2278401Dzv;
import X.C2278441Dzz;
import X.C2278641E0t;
import X.C409050Fu8;
import X.C429901f4;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1728110uxi;
import X.InterfaceC2278411Dzw;
import android.text.SpannableString;
import com.GlobalProxyLancet;
import com.bytedance.android.format.live.message.LiveMsgType;
import com.bytedance.android.format.live.rips.api.IFormatLiveConvContentPlayerApi;
import com.bytedance.android.format.live.rips.api.IFormatLiveMessageApi;
import com.bytedance.android.format.live.rips.api.IFormatLiveSubtitleApi;
import com.bytedance.android.format.live.rips.api.IFormatLiveXplayApi;
import com.bytedance.android.format.live.rips.interaction.cleanscreen.message.FormatLiveBaseMessage;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveEngineServiceLogic;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveMessageServiceLogic;
import com.bytedance.android.format.model.FormatLiveRoom;
import com.bytedance.android.format.model.GetLiveRoomDataResponse;
import com.bytedance.android.format.utils.ConstValue$LeaveReason;
import com.bytedance.android.format.utils.FormatUtil;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes46.dex */
public final class FormatLiveMessageServiceLogic extends RipsServiceLogic {
    public static final /* synthetic */ KProperty<Object>[] r;
    public final InterfaceC1728110uxi c;
    public final ReadOnlyProperty d;
    public final ReadOnlyProperty e;
    public final Lazy f;
    public final ReadOnlyProperty g;
    public final ReadOnlyProperty h;
    public final ReadOnlyProperty i;
    public final ReadOnlyProperty j;
    public final ReadOnlyProperty k;
    public final ReadOnlyProperty l;

    /* renamed from: m, reason: collision with root package name */
    public final ReadOnlyProperty f5364m;
    public final HashSet<String> n;
    public final Lazy o;
    public final C2278231Dze p;
    public long q;

    public final C2277931DzA LJIILLIIL() {
        return (C2277931DzA) this.f.getValue();
    }

    public final FormatLiveLogServiceLogic LJIJ() {
        return (FormatLiveLogServiceLogic) this.h.getValue(this, r[3]);
    }

    public final InterfaceC2278411Dzw LJIIZILJ() {
        FormatLiveRtcServiceLogic formatLiveRtcServiceLogic = (FormatLiveRtcServiceLogic) this.g.getValue(this, r[2]);
        if (formatLiveRtcServiceLogic != null) {
            return formatLiveRtcServiceLogic.d;
        }
        return null;
    }

    public final String LJIJI() {
        String value;
        InterfaceC1162204Zt<String> interfaceC1162204ZtFl1;
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        StringBuilder sb = StringBuilderCache.get();
        C2277931DzA c2277931DzALJIILLIIL = LJIILLIIL();
        if (c2277931DzALJIILLIIL == null || (interfaceC1162204ZtFl1 = c2277931DzALJIILLIIL.Fl1()) == null || (value = interfaceC1162204ZtFl1.getValue()) == null) {
            value = "";
        }
        sb.append(value);
        sb.append('_');
        sb.append(string);
        return StringBuilderCache.release(sb);
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onDestroy() {
        C2278291Dzk c2278291Dzk;
        EventBusWrapper.unregister(this);
        InterfaceC2278411Dzw interfaceC2278411DzwLJIIZILJ = LJIIZILJ();
        if (interfaceC2278411DzwLJIIZILJ != null) {
            interfaceC2278411DzwLJIIZILJ.LJIIJJI(this.p);
        }
        FormatLiveRtcServiceLogic formatLiveRtcServiceLogic = (FormatLiveRtcServiceLogic) this.g.getValue(this, r[2]);
        if (formatLiveRtcServiceLogic != null && (c2278291Dzk = formatLiveRtcServiceLogic.e) != null) {
            c2278291Dzk.LIZJ = null;
        }
    }

    public final void LJJI() {
        String jSONString = FormatExtensionKtKt.toJSONString(new C2278641E0t());
        C2278441Dzz c2278441Dzz = new C2278441Dzz(LiveMsgType.LiveMsgType_StartLiveTextReq.getType(), jSONString, LJIJI(), null, System.currentTimeMillis());
        InterfaceC2278411Dzw interfaceC2278411DzwLJIIZILJ = LJIIZILJ();
        if (interfaceC2278411DzwLJIIZILJ != null) {
            interfaceC2278411DzwLJIIZILJ.sendMessage(FormatExtensionKtKt.toJSONString(c2278441Dzz), null);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("send start live message ");
        sb.append(FormatExtensionKtKt.toJSONString(c2278441Dzz));
        ALogger.i("FormatLiveMessageServiceLogic", StringBuilderCache.release(sb));
        FormatUtil.LJIIZILJ("通知后端端上开始切流了");
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(FormatLiveMessageServiceLogic.class, "liveMessageApi", "getLiveMessageApi()Lcom/bytedance/android/format/live/rips/api/IFormatLiveMessageApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(FormatLiveMessageServiceLogic.class, "liveServiceLogic", "getLiveServiceLogic()Lcom/bytedance/android/format/live/rips/servicelogic/FormatLiveServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(FormatLiveMessageServiceLogic.class, "formatRtcServiceLogic", "getFormatRtcServiceLogic()Lcom/bytedance/android/format/live/rips/servicelogic/FormatLiveRtcServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(FormatLiveMessageServiceLogic.class, "logServiceLogic", "getLogServiceLogic()Lcom/bytedance/android/format/live/rips/servicelogic/FormatLiveLogServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(FormatLiveMessageServiceLogic.class, "formatLiveEngine", "getFormatLiveEngine()Lcom/bytedance/android/format/live/rips/servicelogic/FormatLiveEngineServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(FormatLiveMessageServiceLogic.class, "formatLiveSubtitleApi", "getFormatLiveSubtitleApi()Lcom/bytedance/android/format/live/rips/api/IFormatLiveSubtitleApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(FormatLiveMessageServiceLogic.class, "formatLiveContentPlayerApi", "getFormatLiveContentPlayerApi()Lcom/bytedance/android/format/live/rips/api/IFormatLiveConvContentPlayerApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(FormatLiveMessageServiceLogic.class, "explainServiceLogic", "getExplainServiceLogic()Lcom/bytedance/android/format/live/rips/servicelogic/FormatLiveExplainServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(FormatLiveMessageServiceLogic.class, "xplayLogicApi", "getXplayLogicApi()Lcom/bytedance/android/format/live/rips/api/IFormatLiveXplayApi;", 0);
        Reflection.property1(propertyReference1Impl9);
        r = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9};
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00c0  */
    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate() {
        /*
            r11 = this;
            super.onCreate()
            com.ss.android.ugc.aweme.utils.EventBusWrapper.register(r11)
            X.1Dzw r1 = r11.LJIIZILJ()
            if (r1 == 0) goto L11
            X.1Dze r0 = r11.p
            r1.LJIIIIZZ(r0)
        L11:
            kotlin.properties.ReadOnlyProperty r1 = r11.i
            kotlin.reflect.KProperty<java.lang.Object>[] r3 = com.bytedance.android.format.live.rips.servicelogic.FormatLiveMessageServiceLogic.r
            r0 = 4
            r0 = r3[r0]
            java.lang.Object r2 = r1.getValue(r11, r0)
            com.bytedance.android.format.live.rips.servicelogic.FormatLiveEngineServiceLogic r2 = (com.bytedance.android.format.live.rips.servicelogic.FormatLiveEngineServiceLogic) r2
            if (r2 == 0) goto L30
            kotlin.Lazy r0 = r11.o
            java.lang.Object r1 = r0.getValue()
            X.1E0X r1 = (X.C1E0X) r1
            r2.g = r1
            com.bytedance.android.format.live.room.task.PingFormatLiveTask r0 = r2.h
            if (r0 == 0) goto L30
            r0.LJFF = r1
        L30:
            java.lang.Class<com.bytedance.android.live.user.IUserService> r0 = com.bytedance.android.live.user.IUserService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.LJIIJ(r0)
            com.bytedance.android.live.user.IUserService r0 = (com.bytedance.android.live.user.IUserService) r0
            X.0oe3 r0 = r0.user()
            if (r0 == 0) goto Lc2
            java.lang.String r0 = r0.getCurrentUserIdStr()
            if (r0 == 0) goto Lc2
            java.lang.Long r0 = kotlin.text.StringsKt.toLongOrNull(r0)
            if (r0 == 0) goto Lc2
            long r0 = r0.longValue()
        L4e:
            r11.q = r0
            X.1DzA r0 = r11.LJIILLIIL()
            if (r0 == 0) goto Lc0
            boolean r1 = X.C2277361DyF.LIZ(r0)
            r0 = 1
            if (r1 != r0) goto Lc0
        L5d:
            r8 = 0
            if (r0 == 0) goto La7
            X.1E0p r0 = new X.1E0p
            r0.<init>()
            java.lang.String r6 = com.ss.android.ugc.aweme.utils.FormatExtensionKtKt.toJSONString(r0)
            com.bytedance.android.format.live.message.LiveMsgType r0 = com.bytedance.android.format.live.message.LiveMsgType.LiveMsgType_LiveMsgType_ClickEnterRoom
            int r5 = r0.getType()
            long r9 = java.lang.System.currentTimeMillis()
            java.lang.String r7 = r11.LJIJI()
            X.1Dzz r4 = new X.1Dzz
            r4.<init>(r5, r6, r7, r8, r9)
            X.1Dzw r1 = r11.LJIIZILJ()
            if (r1 == 0) goto L89
            java.lang.String r0 = com.ss.android.ugc.aweme.utils.FormatExtensionKtKt.toJSONString(r4)
            r1.sendMessage(r0, r8)
        L89:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "send click enter live message "
            r1.append(r0)
            java.lang.String r0 = com.ss.android.ugc.aweme.utils.FormatExtensionKtKt.toJSONString(r4)
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "FormatLiveMessageServiceLogic"
            com.bytedance.android.live.core.log.ALogger.i(r0, r1)
            java.lang.String r0 = "通知后端端上点击feed进入内流"
            com.bytedance.android.format.utils.FormatUtil.LJIIZILJ(r0)
        La7:
            X.1Dzf r2 = new X.1Dzf
            r2.<init>()
            kotlin.properties.ReadOnlyProperty r1 = r11.g
            r0 = 2
            r0 = r3[r0]
            java.lang.Object r0 = r1.getValue(r11, r0)
            com.bytedance.android.format.live.rips.servicelogic.FormatLiveRtcServiceLogic r0 = (com.bytedance.android.format.live.rips.servicelogic.FormatLiveRtcServiceLogic) r0
            if (r0 == 0) goto Lbf
            X.1Dzk r0 = r0.e
            if (r0 == 0) goto Lbf
            r0.LIZJ = r2
        Lbf:
            return
        Lc0:
            r0 = 0
            goto L5d
        Lc2:
            r0 = 0
            goto L4e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.format.live.rips.servicelogic.FormatLiveMessageServiceLogic.onCreate():void");
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C1881010ywK event) {
        C2278291Dzk c2278291Dzk;
        Intrinsics.checkNotNullParameter(event, "event");
        FormatLiveRtcServiceLogic formatLiveRtcServiceLogic = (FormatLiveRtcServiceLogic) this.g.getValue(this, r[2]);
        if (formatLiveRtcServiceLogic != null && (c2278291Dzk = formatLiveRtcServiceLogic.e) != null) {
            c2278291Dzk.LIZIZ(event);
        }
    }

    public final void LJJ(int i) {
        String jSONString = FormatExtensionKtKt.toJSONString(new C01GG(i));
        C2278441Dzz c2278441Dzz = new C2278441Dzz(LiveMsgType.LiveMsgType_PrepareLiveTextReq.getType(), jSONString, LJIJI(), null, System.currentTimeMillis());
        InterfaceC2278411Dzw interfaceC2278411DzwLJIIZILJ = LJIIZILJ();
        if (interfaceC2278411DzwLJIIZILJ != null) {
            interfaceC2278411DzwLJIIZILJ.sendMessage(FormatExtensionKtKt.toJSONString(c2278441Dzz), null);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("send prepare live message ");
        sb.append(FormatExtensionKtKt.toJSONString(c2278441Dzz));
        ALogger.i("FormatLiveMessageServiceLogic", StringBuilderCache.release(sb));
        FormatUtil.LJIIZILJ("通知后端端上将在下个时间点切流");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v25, types: [X.1Dze] */
    public FormatLiveMessageServiceLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.c = ripsContext;
        this.d = getInjectionAware().LJI(this, IFormatLiveMessageApi.class, null);
        this.e = getInjectionAware().LJI(this, FormatLiveServiceLogic.class, null);
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 56));
        this.g = getInjectionAware().LJI(this, FormatLiveRtcServiceLogic.class, null);
        this.h = getInjectionAware().LJI(this, FormatLiveLogServiceLogic.class, null);
        this.i = getInjectionAware().LJI(this, FormatLiveEngineServiceLogic.class, null);
        this.j = getInjectionAware().LJI(this, IFormatLiveSubtitleApi.class, null);
        this.k = getInjectionAware().LJI(this, IFormatLiveConvContentPlayerApi.class, null);
        this.l = getInjectionAware().LJI(this, FormatLiveExplainServiceLogic.class, null);
        this.f5364m = getInjectionAware().LJI(this, IFormatLiveXplayApi.class, null);
        this.n = new HashSet<>();
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 55));
        this.p = new C0P9E() { // from class: X.1Dze
            @Override // X.C0P9E
            public final void LIZ() {
            }

            @Override // X.C0P9E
            public final void LIZIZ(String msgContent) {
                Intrinsics.checkNotNullParameter(msgContent, "msgContent");
            }

            @Override // X.C0P9E
            public final void LIZJ(String str) {
                C2277931DzA c2277931DzALJIILLIIL;
                InterfaceC1162204Zt<Long> interfaceC1162204ZtWl1;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("receive room message: ");
                sb.append(str);
                ALogger.d("FormatLiveMessageServiceLogic", StringBuilderCache.release(sb));
                JSONArray jSONArrayOptJSONArray = new JSONObject(str).optJSONArray("messages");
                if (jSONArrayOptJSONArray != null) {
                    FormatLiveMessageServiceLogic formatLiveMessageServiceLogic = this.LIZ;
                    int length = jSONArrayOptJSONArray.length();
                    for (int i = 0; i < length; i++) {
                        JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray, i);
                        Intrinsics.checkNotNullExpressionValue(jSONObject, "this.getJSONObject(i)");
                        C2278441Dzz c2278441Dzz = (C2278441Dzz) GsonProtectorUtils.fromJson(new Gson(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), C2278441Dzz.class);
                        int iLIZLLL = c2278441Dzz.LIZLLL();
                        if (iLIZLLL == LiveMsgType.LiveMsgType_ChatResp.getType()) {
                            Intrinsics.checkNotNull(c2278441Dzz);
                            formatLiveMessageServiceLogic.LJIJJ(c2278441Dzz);
                        } else if (iLIZLLL == LiveMsgType.LiveMsgType_LiveMsgType_SliceSchedule.getType()) {
                            Intrinsics.checkNotNull(c2278441Dzz);
                            formatLiveMessageServiceLogic.LJIJJLI(c2278441Dzz);
                        } else if (iLIZLLL == LiveMsgType.LiveMsgType_LiveMsgType_OnlineUserStatus.getType()) {
                            C0LW7 c0lw7 = (C0LW7) GsonProtectorUtils.fromJson(new Gson(), c2278441Dzz.LIZIZ(), C0LW7.class);
                            if (c0lw7.LIZIZ() > 0 && (c2277931DzALJIILLIIL = formatLiveMessageServiceLogic.LJIILLIIL()) != null && (interfaceC1162204ZtWl1 = c2277931DzALJIILLIIL.wl1()) != null) {
                                interfaceC1162204ZtWl1.setValue(Long.valueOf(c0lw7.LIZIZ()));
                            }
                        } else if (iLIZLLL == LiveMsgType.LiveMsgType_LeaveRoom.getType()) {
                            String strLIZ = ((C547501y2) GsonProtectorUtils.fromJson(new Gson(), c2278441Dzz.LIZIZ(), C547501y2.class)).LIZ();
                            if (strLIZ != null) {
                                ToastUtil.centerToast(strLIZ, 0);
                            }
                            FormatLiveEngineServiceLogic formatLiveEngineServiceLogic = (FormatLiveEngineServiceLogic) formatLiveMessageServiceLogic.i.getValue(formatLiveMessageServiceLogic, FormatLiveMessageServiceLogic.r[4]);
                            if (formatLiveEngineServiceLogic != null) {
                                formatLiveEngineServiceLogic.LJIJJLI(ConstValue$LeaveReason.CLOSE_BY_SERVER);
                            }
                        }
                    }
                }
            }

            @Override // X.C0P9E
            public final void LIZLLL(String msgContent) {
                C2277931DzA c2277931DzALJIILLIIL;
                IFormatLiveXplayApi iFormatLiveXplayApi;
                Unit unit;
                Intrinsics.checkNotNullParameter(msgContent, "msgContent");
                JSONObject jSONObject = new JSONObject(msgContent);
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("messages");
                jSONObject.optLong("timestamp");
                if (jSONArrayOptJSONArray != null) {
                    FormatLiveMessageServiceLogic formatLiveMessageServiceLogic = this.LIZ;
                    int length = jSONArrayOptJSONArray.length();
                    for (int i = 0; i < length; i++) {
                        JSONObject jSONObject2 = JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray, i);
                        Intrinsics.checkNotNullExpressionValue(jSONObject2, "this.getJSONObject(i)");
                        C2278441Dzz c2278441Dzz = (C2278441Dzz) GsonProtectorUtils.fromJson(new Gson(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2), C2278441Dzz.class);
                        int iLIZLLL = c2278441Dzz.LIZLLL();
                        if (iLIZLLL == LiveMsgType.LiveMsgType_ChatResp.getType()) {
                            Intrinsics.checkNotNull(c2278441Dzz);
                            formatLiveMessageServiceLogic.LJIJJ(c2278441Dzz);
                        } else if (iLIZLLL != LiveMsgType.LiveMsgType_PingResp.getType() && iLIZLLL != LiveMsgType.LiveMsgType_ReportLiveVideoProgressResp.getType()) {
                            if (iLIZLLL == LiveMsgType.LiveMsgType_LiveMsgType_SliceSchedule.getType()) {
                                Intrinsics.checkNotNull(c2278441Dzz);
                                formatLiveMessageServiceLogic.LJIJJLI(c2278441Dzz);
                            } else if (iLIZLLL == LiveMsgType.LiveMsgType_LeaveRoom.getType()) {
                                String strLIZ = ((C547501y2) GsonProtectorUtils.fromJson(new Gson(), c2278441Dzz.LIZIZ(), C547501y2.class)).LIZ();
                                if (strLIZ != null) {
                                    ToastUtil.centerToast(strLIZ, 0);
                                }
                                FormatLiveEngineServiceLogic formatLiveEngineServiceLogic = (FormatLiveEngineServiceLogic) formatLiveMessageServiceLogic.i.getValue(formatLiveMessageServiceLogic, FormatLiveMessageServiceLogic.r[4]);
                                if (formatLiveEngineServiceLogic != null) {
                                    formatLiveEngineServiceLogic.LJIJJLI(ConstValue$LeaveReason.CLOSE_BY_SERVER);
                                }
                            } else if (iLIZLLL == LiveMsgType.LiveMsgType_SwitchChapterBg.getType()) {
                                Intrinsics.checkNotNull(c2278441Dzz);
                                formatLiveMessageServiceLogic.getClass();
                                try {
                                    C549480La3 c549480La3 = (C549480La3) new Gson().fromJson(c2278441Dzz.LIZIZ(), C549480La3.class);
                                    ALogger.i("FormatLiveMessageServiceLogic", "receive chapter switch message next chapter: " + c549480La3.LIZ());
                                    IFormatLiveConvContentPlayerApi iFormatLiveConvContentPlayerApi = (IFormatLiveConvContentPlayerApi) formatLiveMessageServiceLogic.k.getValue(formatLiveMessageServiceLogic, FormatLiveMessageServiceLogic.r[6]);
                                    if (iFormatLiveConvContentPlayerApi != null) {
                                        iFormatLiveConvContentPlayerApi.switchChapter((int) c549480La3.LIZ());
                                        unit = Unit.INSTANCE;
                                    } else {
                                        unit = null;
                                    }
                                    Result.m1866constructorimpl(unit);
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.b.a.for.l.ri.servicelogic.FormatLiveMessageServiceLogic", "handleChapterSwitch", "java/lang/Throwable", ProfileManager.VERSION);
                                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                                }
                            } else if (iLIZLLL == LiveMsgType.LiveMsgType_TalkStart.getType() && (c2277931DzALJIILLIIL = formatLiveMessageServiceLogic.LJIILLIIL()) != null && C2277361DyF.LIZLLL(c2277931DzALJIILLIIL) && (iFormatLiveXplayApi = (IFormatLiveXplayApi) formatLiveMessageServiceLogic.f5364m.getValue(formatLiveMessageServiceLogic, FormatLiveMessageServiceLogic.r[8])) != null) {
                                iFormatLiveXplayApi.handleTalkStart();
                            }
                        }
                    }
                }
            }
        };
    }

    public final void LJIJJ(C2278441Dzz c2278441Dzz) {
        String strLIZ;
        long jLongValue;
        Integer value;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtZk1;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtBl1;
        InterfaceC1162704Zy<Map<String, Long>> interfaceC1162704ZyEl1;
        Map<String, Long> value2;
        Long l;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtZk12;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtZk13;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtBl12;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtBl13;
        String str;
        int type;
        List<String> listLIZ;
        C2278401Dzv c2278401Dzv = (C2278401Dzv) GsonProtectorUtils.fromJson(new Gson(), c2278441Dzz.LIZIZ(), C2278401Dzv.class);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("receive chat message: ");
        sb.append(c2278401Dzv.LJI());
        ALogger.i("FormatLiveMessageServiceLogic", StringBuilderCache.release(sb));
        boolean z = false;
        if (this.q == c2278401Dzv.LJII() && c2278401Dzv.LJFF() == GetLiveRoomDataResponse.ChatType.UserActive.getValue()) {
            ALogger.i("FormatLiveMessageServiceLogic", "receive self chat message return");
            return;
        }
        String strLJI = c2278401Dzv.LJI();
        if (strLJI != null) {
            IFormatLiveMessageApi iFormatLiveMessageApi = (IFormatLiveMessageApi) this.d.getValue(this, r[0]);
            if (iFormatLiveMessageApi != null) {
                C1E1A c1e1a = new C1E1A();
                c1e1a.LIZ = new SpannableString(strLJI);
                String strLIZJ = c2278401Dzv.LIZJ();
                String str2 = "";
                if (strLIZJ == null) {
                    strLIZJ = "";
                }
                c1e1a.LIZJ = strLIZJ;
                C409050Fu8 c409050Fu8LIZ = c2278401Dzv.LIZ();
                if (c409050Fu8LIZ == null || (listLIZ = c409050Fu8LIZ.LIZ()) == null || (str = (String) CollectionsKt___CollectionsKt.getOrNull(listLIZ, 0)) == null) {
                    str = "";
                }
                c1e1a.LIZLLL = str;
                c1e1a.LJ = false;
                if (c2278401Dzv.LJFF() == GetLiveRoomDataResponse.ChatType.UserActive.getValue()) {
                    z = true;
                }
                c1e1a.LJI = z;
                c1e1a.LJFF = c2278401Dzv.LJII();
                String strLJ = c2278401Dzv.LJ();
                if (strLJ == null) {
                    strLJ = "";
                }
                c1e1a.LJIIIIZZ = strLJ;
                String strLIZLLL = c2278401Dzv.LIZLLL();
                if (strLIZLLL != null) {
                    str2 = strLIZLLL;
                }
                c1e1a.LJIIIZ = str2;
                if (c2278401Dzv.LJFF() == GetLiveRoomDataResponse.ChatType.AIReplyTargeted.getValue()) {
                    type = FormatLiveBaseMessage.MessageType.REPLY.getType();
                } else {
                    type = FormatLiveBaseMessage.MessageType.CHAT.getType();
                }
                c1e1a.LJIIJ = type;
                iFormatLiveMessageApi.showMessage(c1e1a);
            }
            C2277931DzA c2277931DzALJIILLIIL = LJIILLIIL();
            if (c2277931DzALJIILLIIL != null && (interfaceC1162204ZtBl12 = c2277931DzALJIILLIIL.bl1()) != null) {
                int iIntValue = interfaceC1162204ZtBl12.getValue().intValue();
                C2277931DzA c2277931DzALJIILLIIL2 = LJIILLIIL();
                if (c2277931DzALJIILLIIL2 != null && (interfaceC1162204ZtBl13 = c2277931DzALJIILLIIL2.bl1()) != null) {
                    interfaceC1162204ZtBl13.setValue(Integer.valueOf(iIntValue + 1));
                }
            }
            C2277931DzA c2277931DzALJIILLIIL3 = LJIILLIIL();
            if (c2277931DzALJIILLIIL3 != null && (interfaceC1162204ZtZk12 = c2277931DzALJIILLIIL3.Zk1()) != null) {
                int iIntValue2 = interfaceC1162204ZtZk12.getValue().intValue();
                C2277931DzA c2277931DzALJIILLIIL4 = LJIILLIIL();
                if (c2277931DzALJIILLIIL4 != null && (interfaceC1162204ZtZk13 = c2277931DzALJIILLIIL4.Zk1()) != null) {
                    interfaceC1162204ZtZk13.setValue(Integer.valueOf(iIntValue2 + 1));
                }
            }
            String strLIZJ2 = c2278441Dzz.LIZJ();
            C2277931DzA c2277931DzALJIILLIIL5 = LJIILLIIL();
            if (c2277931DzALJIILLIIL5 != null && (interfaceC1162704ZyEl1 = c2277931DzALJIILLIIL5.El1()) != null && (value2 = interfaceC1162704ZyEl1.getValue()) != null && (l = value2.get(strLIZJ2)) != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            FormatLiveLogServiceLogic formatLiveLogServiceLogicLJIJ = LJIJ();
            if (formatLiveLogServiceLogicLJIJ != null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                C2277931DzA c2277931DzALJIILLIIL6 = LJIILLIIL();
                Integer value3 = null;
                if (c2277931DzALJIILLIIL6 != null && (interfaceC1162204ZtBl1 = c2277931DzALJIILLIIL6.bl1()) != null) {
                    value = interfaceC1162204ZtBl1.getValue();
                } else {
                    value = null;
                }
                linkedHashMap.put("avatar_message_index", String.valueOf(value));
                linkedHashMap.put("message_id", String.valueOf(c2278441Dzz.LIZ()));
                linkedHashMap.put("response_to_message_id", String.valueOf(c2278441Dzz.LIZJ()));
                if (jLongValue > 0) {
                    linkedHashMap.put("response_duration", String.valueOf(System.currentTimeMillis() - jLongValue));
                }
                C2277931DzA c2277931DzALJIILLIIL7 = LJIILLIIL();
                if (c2277931DzALJIILLIIL7 != null && (interfaceC1162204ZtZk1 = c2277931DzALJIILLIIL7.Zk1()) != null) {
                    value3 = interfaceC1162204ZtZk1.getValue();
                }
                linkedHashMap.put("all_avatar_message_index", String.valueOf(value3));
                formatLiveLogServiceLogicLJIJ.LJIIZILJ("avatar_live_avatar_message", linkedHashMap);
            }
        }
        C21284618Bd c21284618BdLIZIZ = c2278401Dzv.LIZIZ();
        if (c21284618BdLIZIZ != null && (strLIZ = c21284618BdLIZIZ.LIZ()) != null) {
            TransmitHandler transmitHandler = FormatUtil.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("send chat message failed: ");
            sb2.append(strLIZ);
            FormatUtil.LJIIZILJ(StringBuilderCache.release(sb2));
        }
    }

    public final void LJIJJLI(C2278441Dzz c2278441Dzz) {
        String value;
        String value2;
        String value3;
        String value4;
        InterfaceC1162204Zt<String> interfaceC1162204ZtEl1;
        InterfaceC1162204Zt<String> interfaceC1162204ZtEl12;
        Integer value5;
        Integer value6;
        Integer value7;
        Integer value8;
        Object obj;
        Long lValueOf;
        InterfaceC1162704Zy<C2277461DyP> interfaceC1162704ZyCl1;
        C2277461DyP value9;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtAl1;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtZk1;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtNl1;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtBl1;
        Object obj2;
        Long lValueOf2;
        InterfaceC1162704Zy<C2277461DyP> interfaceC1162704ZyCl12;
        C2277461DyP value10;
        InterfaceC1162204Zt<String> interfaceC1162204ZtEl13;
        InterfaceC1162204Zt<Long> interfaceC1162204ZtDl1;
        InterfaceC1162204Zt<String> interfaceC1162204ZtSl1;
        InterfaceC1162204Zt<Long> interfaceC1162204ZtIl1;
        InterfaceC1162204Zt<String> interfaceC1162204ZtEl14;
        FormatLiveRoom.SliceItemInfo sliceItemInfo = (FormatLiveRoom.SliceItemInfo) GsonProtectorUtils.fromJson(new Gson(), c2278441Dzz.LIZIZ(), FormatLiveRoom.SliceItemInfo.class);
        TransmitHandler transmitHandler = FormatUtil.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("发生了切片调度， 切片信息");
        sb.append(sliceItemInfo);
        FormatUtil.LJIIZILJ(StringBuilderCache.release(sb));
        Intrinsics.checkNotNull(sliceItemInfo);
        EventBusWrapper.post(new C2277121Dxr(sliceItemInfo));
        C2277931DzA c2277931DzALJIILLIIL = LJIILLIIL();
        if (c2277931DzALJIILLIIL != null && (interfaceC1162204ZtEl14 = c2277931DzALJIILLIIL.el1()) != null) {
            value = interfaceC1162204ZtEl14.getValue();
        } else {
            value = null;
        }
        long jLJIIIIZZ = C2278361Dzr.LJIIIIZZ(value) + 1;
        C2277931DzA c2277931DzALJIILLIIL2 = LJIILLIIL();
        if (c2277931DzALJIILLIIL2 != null && (interfaceC1162204ZtIl1 = c2277931DzALJIILLIIL2.Il1()) != null) {
            interfaceC1162204ZtIl1.setValue(Long.valueOf(sliceItemInfo.getSliceItemId()));
        }
        C2277931DzA c2277931DzALJIILLIIL3 = LJIILLIIL();
        if (c2277931DzALJIILLIIL3 != null && (interfaceC1162204ZtSl1 = c2277931DzALJIILLIIL3.sl1()) != null) {
            String innerRequestId = sliceItemInfo.getInnerRequestId();
            if (innerRequestId == null) {
                innerRequestId = "";
            }
            interfaceC1162204ZtSl1.setValue(innerRequestId);
        }
        C2277931DzA c2277931DzALJIILLIIL4 = LJIILLIIL();
        if (c2277931DzALJIILLIIL4 != null && (interfaceC1162204ZtDl1 = c2277931DzALJIILLIIL4.Dl1()) != null) {
            interfaceC1162204ZtDl1.setValue(Long.valueOf(sliceItemInfo.getRecIndex()));
        }
        C2277931DzA c2277931DzALJIILLIIL5 = LJIILLIIL();
        if (c2277931DzALJIILLIIL5 != null && (interfaceC1162204ZtEl13 = c2277931DzALJIILLIIL5.el1()) != null) {
            value2 = interfaceC1162204ZtEl13.getValue();
        } else {
            value2 = null;
        }
        long jLJFF = C2278361Dzr.LJFF(value2);
        FormatLiveLogServiceLogic formatLiveLogServiceLogicLJIJ = LJIJ();
        String str = ProfileManager.VERSION;
        if (formatLiveLogServiceLogicLJIJ != null) {
            HashMap map = new HashMap();
            if (!sliceItemInfo.isScheduled()) {
                obj2 = "0";
            } else {
                obj2 = ProfileManager.VERSION;
            }
            map.put("is_scheduled", obj2);
            map.put("is_start", "0");
            C2277931DzA c2277931DzALJIILLIIL6 = LJIILLIIL();
            if (c2277931DzALJIILLIIL6 != null && (interfaceC1162704ZyCl12 = c2277931DzALJIILLIIL6.Cl1()) != null && (value10 = interfaceC1162704ZyCl12.getValue()) != null) {
                lValueOf2 = Long.valueOf(value10.LIZIZ());
            } else {
                lValueOf2 = null;
            }
            map.put("commodity_id", String.valueOf(lValueOf2));
            formatLiveLogServiceLogicLJIJ.LJIIZILJ("avatar_live_slice_show", map);
        }
        if (jLJFF > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis() - jLJFF;
            FormatLiveLogServiceLogic formatLiveLogServiceLogicLJIJ2 = LJIJ();
            if (formatLiveLogServiceLogicLJIJ2 != null) {
                HashMap map2 = new HashMap();
                C2277931DzA c2277931DzALJIILLIIL7 = LJIILLIIL();
                if (c2277931DzALJIILLIIL7 != null && (interfaceC1162204ZtBl1 = c2277931DzALJIILLIIL7.bl1()) != null) {
                    value5 = interfaceC1162204ZtBl1.getValue();
                } else {
                    value5 = null;
                }
                map2.put("avatar_message_num", String.valueOf(value5));
                C2277931DzA c2277931DzALJIILLIIL8 = LJIILLIIL();
                if (c2277931DzALJIILLIIL8 != null && (interfaceC1162204ZtNl1 = c2277931DzALJIILLIIL8.Nl1()) != null) {
                    value6 = interfaceC1162204ZtNl1.getValue();
                } else {
                    value6 = null;
                }
                map2.put("user_message_num", String.valueOf(value6));
                C2277931DzA c2277931DzALJIILLIIL9 = LJIILLIIL();
                if (c2277931DzALJIILLIIL9 != null && (interfaceC1162204ZtZk1 = c2277931DzALJIILLIIL9.Zk1()) != null) {
                    value7 = interfaceC1162204ZtZk1.getValue();
                } else {
                    value7 = null;
                }
                map2.put("all_avatar_message_num", String.valueOf(value7));
                C2277931DzA c2277931DzALJIILLIIL10 = LJIILLIIL();
                if (c2277931DzALJIILLIIL10 != null && (interfaceC1162204ZtAl1 = c2277931DzALJIILLIIL10.al1()) != null) {
                    value8 = interfaceC1162204ZtAl1.getValue();
                } else {
                    value8 = null;
                }
                map2.put("all_user_message_num", String.valueOf(value8));
                map2.put("exit_type", "auto_slide");
                map2.put("duration", String.valueOf(jCurrentTimeMillis));
                if (!sliceItemInfo.isScheduled()) {
                    obj = "0";
                } else {
                    obj = ProfileManager.VERSION;
                }
                map2.put("is_scheduled", obj);
                if (sliceItemInfo.getStartTime() <= 0) {
                    str = "0";
                }
                map2.put("is_start", str);
                C2277931DzA c2277931DzALJIILLIIL11 = LJIILLIIL();
                if (c2277931DzALJIILLIIL11 != null && (interfaceC1162704ZyCl1 = c2277931DzALJIILLIIL11.Cl1()) != null && (value9 = interfaceC1162704ZyCl1.getValue()) != null) {
                    lValueOf = Long.valueOf(value9.LIZIZ());
                } else {
                    lValueOf = null;
                }
                map2.put("commodity_id", String.valueOf(lValueOf));
                formatLiveLogServiceLogicLJIJ2.LJIIZILJ("avatar_live_slice_duration", map2);
            }
        }
        C2277931DzA c2277931DzALJIILLIIL12 = LJIILLIIL();
        if (c2277931DzALJIILLIIL12 != null && (interfaceC1162204ZtEl12 = c2277931DzALJIILLIIL12.el1()) != null) {
            value3 = interfaceC1162204ZtEl12.getValue();
        } else {
            value3 = null;
        }
        C2278361Dzr.LIZLLL(System.currentTimeMillis(), value3);
        C2277931DzA c2277931DzALJIILLIIL13 = LJIILLIIL();
        if (c2277931DzALJIILLIIL13 != null && (interfaceC1162204ZtEl1 = c2277931DzALJIILLIIL13.el1()) != null) {
            value4 = interfaceC1162204ZtEl1.getValue();
        } else {
            value4 = null;
        }
        C2278361Dzr.LIZJ(jLJIIIIZZ, value4);
    }

    public final void LJIL(String content, String inputType, C0P9F callBack) {
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtAl1;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtNl1;
        InterfaceC1162704Zy<Map<String, Long>> interfaceC1162704ZyEl1;
        Map<String, Long> value;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtAl12;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtAl13;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtNl12;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtNl13;
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(inputType, "inputType");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        Integer value2 = null;
        C2278441Dzz c2278441Dzz = new C2278441Dzz(LiveMsgType.LiveMsgType_ClientInterrupt.getType(), FormatExtensionKtKt.toJSONString(new Object() { // from class: X.1E0q
        }), LJIJI(), null, System.currentTimeMillis());
        InterfaceC2278411Dzw interfaceC2278411DzwLJIIZILJ = LJIIZILJ();
        Integer value3 = null;
        if (interfaceC2278411DzwLJIIZILJ != null) {
            interfaceC2278411DzwLJIIZILJ.sendMessage(FormatExtensionKtKt.toJSONString(c2278441Dzz), null);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("send interrupt live message ");
        sb.append(FormatExtensionKtKt.toJSONString(c2278441Dzz));
        ALogger.i("FormatLiveMessageServiceLogic", StringBuilderCache.release(sb));
        FormatUtil.LJIIZILJ("发送打断指令");
        String jSONString = FormatExtensionKtKt.toJSONString(new C429901f4(content, this.q));
        String strLJIJI = LJIJI();
        C2278441Dzz c2278441Dzz2 = new C2278441Dzz(LiveMsgType.LiveMsgType_ChatReq.getType(), jSONString, strLJIJI, null, System.currentTimeMillis());
        InterfaceC2278411Dzw interfaceC2278411DzwLJIIZILJ2 = LJIIZILJ();
        if (interfaceC2278411DzwLJIIZILJ2 != null) {
            interfaceC2278411DzwLJIIZILJ2.sendMessage(FormatExtensionKtKt.toJSONString(c2278441Dzz2), callBack);
        }
        C2277931DzA c2277931DzALJIILLIIL = LJIILLIIL();
        if (c2277931DzALJIILLIIL != null && (interfaceC1162204ZtNl12 = c2277931DzALJIILLIIL.Nl1()) != null) {
            int iIntValue = interfaceC1162204ZtNl12.getValue().intValue();
            C2277931DzA c2277931DzALJIILLIIL2 = LJIILLIIL();
            if (c2277931DzALJIILLIIL2 != null && (interfaceC1162204ZtNl13 = c2277931DzALJIILLIIL2.Nl1()) != null) {
                interfaceC1162204ZtNl13.setValue(Integer.valueOf(iIntValue + 1));
            }
        }
        C2277931DzA c2277931DzALJIILLIIL3 = LJIILLIIL();
        if (c2277931DzALJIILLIIL3 != null && (interfaceC1162204ZtAl12 = c2277931DzALJIILLIIL3.al1()) != null) {
            int iIntValue2 = interfaceC1162204ZtAl12.getValue().intValue();
            C2277931DzA c2277931DzALJIILLIIL4 = LJIILLIIL();
            if (c2277931DzALJIILLIIL4 != null && (interfaceC1162204ZtAl13 = c2277931DzALJIILLIIL4.al1()) != null) {
                interfaceC1162204ZtAl13.setValue(Integer.valueOf(iIntValue2 + 1));
            }
        }
        C2277931DzA c2277931DzALJIILLIIL5 = LJIILLIIL();
        if (c2277931DzALJIILLIIL5 != null && (interfaceC1162704ZyEl1 = c2277931DzALJIILLIIL5.El1()) != null && (value = interfaceC1162704ZyEl1.getValue()) != null) {
            value.put(strLJIJI, Long.valueOf(System.currentTimeMillis()));
        }
        FormatLiveLogServiceLogic formatLiveLogServiceLogicLJIJ = LJIJ();
        if (formatLiveLogServiceLogicLJIJ != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            C2277931DzA c2277931DzALJIILLIIL6 = LJIILLIIL();
            if (c2277931DzALJIILLIIL6 != null && (interfaceC1162204ZtNl1 = c2277931DzALJIILLIIL6.Nl1()) != null) {
                value2 = interfaceC1162204ZtNl1.getValue();
            }
            linkedHashMap.put("user_message_index", String.valueOf(value2));
            linkedHashMap.put("message_id", String.valueOf(c2278441Dzz2.LIZ()));
            linkedHashMap.put(PushMessageHelper.MESSAGE_TYPE, inputType);
            C2277931DzA c2277931DzALJIILLIIL7 = LJIILLIIL();
            if (c2277931DzALJIILLIIL7 != null && (interfaceC1162204ZtAl1 = c2277931DzALJIILLIIL7.al1()) != null) {
                value3 = interfaceC1162204ZtAl1.getValue();
            }
            linkedHashMap.put("all_user_message_index", String.valueOf(value3));
            formatLiveLogServiceLogicLJIJ.LJIIZILJ("avatar_live_send_message", linkedHashMap);
        }
    }
}
