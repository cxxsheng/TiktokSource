package com.bytedance.android.live.livelink.multilink.pipeline;

import X.AbstractC316090CKm;
import X.C0C58;
import X.C0C7H;
import X.C0CAF;
import X.C0CF5;
import X.C0CL9;
import X.C0CLA;
import X.C0CLB;
import X.C0CLC;
import X.C0CLE;
import X.C0CLF;
import X.C0CLH;
import X.C0CLL;
import X.C0CLR;
import X.C0CLS;
import X.C0CLT;
import X.C0CLU;
import X.C0CLV;
import X.C0CLW;
import X.C0CLX;
import X.C0CM1;
import X.C0CM2;
import X.C0CMB;
import X.C12M1;
import X.C12M5;
import X.C316170CKu;
import X.C316180CKv;
import X.C316370CLo;
import X.C641020OyP;
import X.C668970Q5s;
import X.HandlerC316140CKr;
import X.InterfaceC1698806eF;
import X.InterfaceC299950BiY;
import X.InterfaceC316030CKg;
import X.InterfaceC316040CKh;
import X.InterfaceC316050CKi;
import X.InterfaceC316110CKo;
import X.InterfaceC316250CLc;
import X.InterfaceC316260CLd;
import X.InterfaceC316280CLf;
import X.InterfaceC316350CLm;
import Y.AConsumerS94S0100000_6;
import android.content.Context;
import android.os.Message;
import android.os.SystemClock;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.liveinteract.api.fulllink.InteractLinkFullLinkMonitor;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkMediaInfoForEnterRoom;
import com.bytedance.android.live.liveinteract.plantform.permission.model.BaseCheckException;
import com.bytedance.android.live.liveinteract.plantform.permission.model.OperateType;
import com.bytedance.android.live.livelink.api.multilink.config.MultiLinkConfig;
import com.bytedance.android.live.livelink.api.multilink.media.ILinkMediaManager;
import com.bytedance.android.live.livelink.api.multilink.monitor.LinkMonitor;
import com.bytedance.android.live.livelink.multilink.pipeline.LinkPipelineManager;
import com.bytedance.android.livelinksdk.Client;
import com.bytedance.android.livesdk.chatroom.model.IApplyResult;
import com.bytedance.android.livesdk.chatroom.model.IJoinChannelResult;
import com.bytedance.android.livesdk.config.LiveLinkMicUpdateLiveCoreParamsConfig;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkmicMediaInfoBridge;
import com.bytedance.android.livesdk.message.model.ReplyType;
import com.bytedance.android.livesdk.utils.MultiLinkSettingHelper;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerChangeMediaInfoContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkmicMediaParam;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import io.reactivex.Observable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.ALambdaS3S0301100_6;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public final class LinkPipelineManager extends AbstractC316090CKm implements C0CM1 {
    public final Context LIZIZ;
    public final InterfaceC316110CKo LIZJ;
    public final InterfaceC316030CKg LIZLLL;
    public final InterfaceC316250CLc LJ;
    public final ILinkMediaManager LJFF;
    public MultiLinkConfig LJI;
    public final Lazy LJII;
    public String LJIIIIZZ;
    public C12M1 LJIIIZ;
    public C12M1 LJIIJ;
    public int LJIIJJI;
    public final Lazy LJIIL;
    public final C0CLB LJIILIIL;
    public final C0CLL LJIILJJIL;
    public final C0CLF LJIILL;
    public final LinkPipelineManager$mRtcInfoListener$1 LJIILLIIL;
    public final C0CLS LJIIZILJ;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class LinkSuccessSource {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ LinkSuccessSource[] $VALUES;
        public static final LinkSuccessSource ADVANCE_RTC;
        public static final LinkSuccessSource ADVANCE_SERVER;
        public static final LinkSuccessSource NORMAL;

        public static EnumEntries<LinkSuccessSource> getEntries() {
            return $ENTRIES;
        }

        public static LinkSuccessSource[] values() {
            return (LinkSuccessSource[]) $VALUES.clone();
        }

        static {
            LinkSuccessSource linkSuccessSource = new LinkSuccessSource("NORMAL", 0);
            NORMAL = linkSuccessSource;
            LinkSuccessSource linkSuccessSource2 = new LinkSuccessSource("ADVANCE_RTC", 1);
            ADVANCE_RTC = linkSuccessSource2;
            LinkSuccessSource linkSuccessSource3 = new LinkSuccessSource("ADVANCE_SERVER", 2);
            ADVANCE_SERVER = linkSuccessSource3;
            LinkSuccessSource[] linkSuccessSourceArr = {linkSuccessSource, linkSuccessSource2, linkSuccessSource3};
            $VALUES = linkSuccessSourceArr;
            $ENTRIES = EnumEntriesKt.enumEntries(linkSuccessSourceArr);
        }

        public static LinkSuccessSource valueOf(String str) {
            return (LinkSuccessSource) Enum.valueOf(LinkSuccessSource.class, str);
        }

        public LinkSuccessSource(String str, int i) {
        }
    }

    public final HandlerC316140CKr LJJIJ() {
        return (HandlerC316140CKr) this.LJIIL.getValue();
    }

    public final C0CL9 LJJIJIIJI() {
        return (C0CL9) this.LJII.getValue();
    }

    public final boolean LJJIL() {
        if (this.LJIIJJI == 2 && this.LJFF.LLIIIILZ().LJ) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC316090CKm, X.InterfaceC316480CLz
    public final void LIZIZ() {
        this.LJ.LIZ(this.LJIIZILJ);
        this.LJFF.LLILLL(this.LJIILLIIL);
        this.LJFF.LLIIZ(this.LJIILJJIL);
        this.LJFF.LLFZ(this.LJIILL);
        C0C7H.LJIIJ().LJI(this.LJIILIIL);
        LinkMonitor.LIZIZ();
    }

    public final void LJJJJ() {
        final OperateType operateType;
        LinkMonitor.LIZ("PipeLineM", "startCheckLinkPermission", null, null, null, false, 124);
        final MultiLinkConfig multiLinkConfig = this.LJI;
        if (multiLinkConfig != null) {
            int i = C0CLE.LIZ[multiLinkConfig.LIZLLL.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        LinkMonitor.LIZ("PipeLineM", "unknown link source ignore!", null, null, null, false, 124);
                        LJJIJIIJI().LIZ("check link permission with unknown link source");
                        return;
                    }
                    operateType = OperateType.JOIN;
                } else {
                    operateType = OperateType.REPLY;
                }
            } else {
                operateType = OperateType.APPLY;
            }
            this.LIZJ.LJI(this.LIZIZ, operateType, multiLinkConfig.LJII, new InterfaceC299950BiY() { // from class: X.0CKw
                @Override // X.InterfaceC299950BiY
                public final void LLLLLLLLL(long j, OperateType operationType) {
                    Intrinsics.checkNotNullParameter(operationType, "operationType");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(" duration ");
                    sb.append(j);
                    LinkMonitor.LIZ("PipeLineM", "OnPermissionCheckSuccess", StringBuilderCache.release(sb), null, null, true, 56);
                    Iterator<C0CLU> it = multiLinkConfig.LJIILIIL.iterator();
                    while (it.hasNext()) {
                        it.next().LIZ.LLLLLLLLL(j, operationType);
                    }
                    int i2 = C0CLI.LIZ[operationType.ordinal()];
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 != 3) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("operationType unsupported ");
                                sb2.append(operateType);
                                LinkMonitor.LIZ("PipeLineM", StringBuilderCache.release(sb2), null, null, null, false, 60);
                                C0CL9 c0cl9LJJIJIIJI = this.LJJIJIIJI();
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("unsupported operationType ");
                                sb3.append(operationType);
                                sb3.append(" ignore current permission check");
                                c0cl9LJJIJIIJI.LIZ(StringBuilderCache.release(sb3));
                                return;
                            }
                            this.LJJJJJ();
                            return;
                        }
                        this.LJJJJJL();
                        return;
                    }
                    this.LJJJIL();
                }

                @Override // X.InterfaceC299950BiY
                public final void LLLLL(long j, OperateType operationType, BaseCheckException exception) {
                    CopyOnWriteArraySet<C0CLU> copyOnWriteArraySet;
                    Intrinsics.checkNotNullParameter(operationType, "operationType");
                    Intrinsics.checkNotNullParameter(exception, "exception");
                    LinkMonitor.LIZ("PipeLineM", "OnPermissionCheckFailed", String.valueOf(exception), null, null, false, 120);
                    MultiLinkConfig multiLinkConfig2 = this.LJI;
                    if (multiLinkConfig2 != null && (copyOnWriteArraySet = multiLinkConfig2.LJIILIIL) != null) {
                        Iterator<C0CLU> it = copyOnWriteArraySet.iterator();
                        while (it.hasNext()) {
                            it.next().LIZ.LLLLL(j, operationType, exception);
                        }
                    }
                    LinkPipelineManager linkPipelineManager = this;
                    C316390CLq c316390CLq = new C0CLR() { // from class: X.0CLq
                    };
                    String message = exception.getMessage();
                    if (message != null && (!StringsKt__StringsKt.isBlank(message))) {
                        c316390CLq.LIZIZ = message;
                    }
                    linkPipelineManager.LJJIZ(c316390CLq);
                    if (C0CLI.LIZ[operationType.ordinal()] == 2) {
                        MultiLinkConfig multiLinkConfig3 = this.LJI;
                        if (multiLinkConfig3 != null) {
                            multiLinkConfig3.LJIIJ = ReplyType.Reject.ordinal();
                        }
                        this.LJJJJJL();
                    }
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [X.0CKt] */
    public final void LJJJIL() {
        String str;
        long j;
        String str2;
        String str3;
        String str4;
        CopyOnWriteArraySet<C0CLW> copyOnWriteArraySet;
        CopyOnWriteArraySet<C0CLX> copyOnWriteArraySet2;
        LinkMonitor.LIZ("PipeLineM", "startApplyApi", null, null, null, true, 60);
        MultiLinkConfig multiLinkConfig = this.LJI;
        if (multiLinkConfig != null && (copyOnWriteArraySet2 = multiLinkConfig.LJIIL) != null) {
            Iterator<C0CLX> it = copyOnWriteArraySet2.iterator();
            boolean z = false;
            while (it.hasNext()) {
                Pair<Boolean, String> pairLIZIZ = it.next().LIZ.LIZIZ();
                String second = pairLIZIZ.getSecond();
                if ((!StringsKt__StringsKt.isBlank(second)) && second != null) {
                    if (pairLIZIZ.getFirst().booleanValue()) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("apply intercepted true by ");
                        sb.append(pairLIZIZ.getSecond());
                        LinkMonitor.LIZ("PipeLineM", "startApplyApi", StringBuilderCache.release(sb), null, null, true, 56);
                        z = true;
                    } else {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("apply intercepted false by ");
                        sb2.append(pairLIZIZ.getSecond());
                        LinkMonitor.LIZ("PipeLineM", "startApplyApi", StringBuilderCache.release(sb2), null, null, false, 88);
                    }
                }
            }
            if (z) {
                LJJIJIIJI().LIZIZ("apply req intercepted", false);
                MultiLinkConfig multiLinkConfig2 = this.LJI;
                if (multiLinkConfig2 != null) {
                    multiLinkConfig2.LIZIZ("apply req intercepted");
                    return;
                }
                return;
            }
        }
        boolean z2 = LinkMonitor.LJII;
        LinkMonitor.LIZIZ = SystemClock.elapsedRealtime();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        MultiLinkConfig multiLinkConfig3 = this.LJI;
        if (multiLinkConfig3 != null && (copyOnWriteArraySet = multiLinkConfig3.LJIIJJI) != null) {
            Iterator<C0CLW> it2 = copyOnWriteArraySet.iterator();
            while (it2.hasNext()) {
                String strLIZIZ = it2.next().LIZ.LIZIZ(linkedHashMap);
                if (!linkedHashMap.isEmpty()) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("inject api params ");
                    sb3.append(linkedHashMap);
                    sb3.append(" from ");
                    sb3.append(strLIZIZ);
                    LinkMonitor.LIZ("PipeLineM", "startApplyApi", StringBuilderCache.release(sb3), null, null, false, 88);
                }
            }
        }
        if (C668970Q5s.LJJJIL()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        linkedHashMap.put("live_multi_link_enable_link_opt_v4", str);
        LJJIJIIJI().LIZLLL("resetBeforeApply", false);
        LJJIJIIJI().LJ("resetBeforeApply", false);
        InterfaceC316030CKg interfaceC316030CKg = this.LIZLLL;
        MultiLinkConfig multiLinkConfig4 = this.LJI;
        if (multiLinkConfig4 != null) {
            j = multiLinkConfig4.LIZIZ;
            str2 = multiLinkConfig4.LIZJ;
            if (str2 == null) {
            }
            interfaceC316030CKg.LJJIFFI(j, str2, linkedHashMap, new InterfaceC316040CKh() { // from class: X.0CKt
                @Override // X.InterfaceC316040CKh
                public final void ja(long j2, Throwable throwable) {
                    CopyOnWriteArraySet<C0CLU> copyOnWriteArraySet3;
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("OnApplyFailed ");
                    sb4.append(throwable);
                    LinkMonitor.LIZ("PipeLineM", "startApplyApi", StringBuilderCache.release(sb4), null, null, true, 56);
                    this.a.LJJIJIIJI().LIZIZ("apply req failed", false);
                    MultiLinkConfig multiLinkConfig5 = this.a.LJI;
                    if (multiLinkConfig5 != null && (copyOnWriteArraySet3 = multiLinkConfig5.LJIILIIL) != null) {
                        Iterator<C0CLU> it3 = copyOnWriteArraySet3.iterator();
                        while (it3.hasNext()) {
                            it3.next().LIZ.ja(j2, throwable);
                        }
                    }
                    JSONObject jSONObject = new JSONObject();
                    C0CKT.LJJII(throwable, jSONObject);
                    LinkPipelineManager linkPipelineManager = this.a;
                    C316380CLp c316380CLp = new C0CLR() { // from class: X.0CLp
                    };
                    c316380CLp.LIZ = jSONObject.optLong("error_code", c316380CLp.LIZ);
                    String strOptString = jSONObject.optString("error_msg", c316380CLp.LIZIZ);
                    Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                    c316380CLp.LIZIZ = strOptString;
                    linkPipelineManager.LJJIZ(c316380CLp);
                }

                /* JADX WARN: Removed duplicated region for block: B:64:0x01a7  */
                @Override // X.InterfaceC316040CKh
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void n7(long r23, X.C12M5<? extends com.bytedance.android.livesdk.chatroom.model.IApplyResult> r25) {
                    /*
                        Method dump skipped, instructions count: 438
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C316160CKt.n7(long, X.12M5):void");
                }
            });
            if (!C668970Q5s.LJJJIL() && (str3 = C0C58.LJIIL().LJIIJ) != null && (!StringsKt__StringsKt.isBlank(str3)) && (str4 = C0C58.LJIIL().LJIIL) != null && (!StringsKt__StringsKt.isBlank(str4))) {
                LJJJJI("StartApply");
                LJJJJIZL("StartApply");
                return;
            }
            return;
        }
        j = 0;
        str2 = "";
        interfaceC316030CKg.LJJIFFI(j, str2, linkedHashMap, new InterfaceC316040CKh() { // from class: X.0CKt
            @Override // X.InterfaceC316040CKh
            public final void ja(long j2, Throwable throwable) {
                CopyOnWriteArraySet<C0CLU> copyOnWriteArraySet3;
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("OnApplyFailed ");
                sb4.append(throwable);
                LinkMonitor.LIZ("PipeLineM", "startApplyApi", StringBuilderCache.release(sb4), null, null, true, 56);
                this.a.LJJIJIIJI().LIZIZ("apply req failed", false);
                MultiLinkConfig multiLinkConfig5 = this.a.LJI;
                if (multiLinkConfig5 != null && (copyOnWriteArraySet3 = multiLinkConfig5.LJIILIIL) != null) {
                    Iterator<C0CLU> it3 = copyOnWriteArraySet3.iterator();
                    while (it3.hasNext()) {
                        it3.next().LIZ.ja(j2, throwable);
                    }
                }
                JSONObject jSONObject = new JSONObject();
                C0CKT.LJJII(throwable, jSONObject);
                LinkPipelineManager linkPipelineManager = this.a;
                C316380CLp c316380CLp = new C0CLR() { // from class: X.0CLp
                };
                c316380CLp.LIZ = jSONObject.optLong("error_code", c316380CLp.LIZ);
                String strOptString = jSONObject.optString("error_msg", c316380CLp.LIZIZ);
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                c316380CLp.LIZIZ = strOptString;
                linkPipelineManager.LJJIZ(c316380CLp);
            }

            @Override // X.InterfaceC316040CKh
            public final void n7(long v, C12M5<? extends IApplyResult> v2) {
                /*
                    Method dump skipped, instructions count: 438
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C316160CKt.n7(long, X.12M5):void");
            }
        });
        if (!C668970Q5s.LJJJIL()) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v4, types: [X.0CKq] */
    public final void LJJJJJ() {
        C0CM2 c0cm2;
        CopyOnWriteArraySet<C0CLW> copyOnWriteArraySet;
        if (!LJJIJIIJI().LJFF.get() && !LJJIJIIJI().LJ.get()) {
            LinkMonitor.LIZ("PipeLineM", "startJoinChannelReq", null, null, null, false, 124);
            LJJIJIIJI().LJII("startJoinChannelReq", true);
            boolean z = false;
            LJJIJIIJI().LJI("startJoinChannelReq", false);
            this.LJIIIIZZ = "";
            final MultiLinkConfig multiLinkConfig = this.LJI;
            if (multiLinkConfig != null) {
                C12M1 c12m1 = this.LJIIJ;
                if (c12m1 != null) {
                    LJJIJIIJIL(multiLinkConfig, 0L, c12m1, "permit join channel");
                    return;
                }
                C12M1 c12m12 = this.LJIIIZ;
                if (c12m12 != null) {
                    LJJIJIIJIL(multiLinkConfig, 0L, c12m12, "reply join channel");
                    return;
                }
                Iterator<C0CLX> it = multiLinkConfig.LJIIL.iterator();
                String second = "";
                while (true) {
                    c0cm2 = null;
                    if (!it.hasNext()) {
                        break;
                    }
                    Pair<Boolean, String> pairLJII = it.next().LIZ.LJII();
                    String second2 = pairLJII.getSecond();
                    if ((!StringsKt__StringsKt.isBlank(second2)) && second2 != null) {
                        if (pairLJII.getFirst().booleanValue()) {
                            second = pairLJII.getSecond();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("join channel intercepted true by ");
                            sb.append(pairLJII.getSecond());
                            LinkMonitor.LIZ("PipeLineM", "startJoinChannelReq", StringBuilderCache.release(sb), null, null, true, 56);
                            z = true;
                        } else {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("join channel intercepted false by ");
                            sb2.append(pairLJII.getSecond());
                            LinkMonitor.LIZ("PipeLineM", "startJoinChannelReq", StringBuilderCache.release(sb2), null, null, false, 88);
                        }
                    }
                }
                if (z) {
                    C0CL9 c0cl9LJJIJIIJI = LJJIJIIJI();
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("join channel req intercepted ");
                    String str = second;
                    sb3.append(str);
                    c0cl9LJJIJIIJI.LIZ(StringBuilderCache.release(sb3));
                    MultiLinkConfig multiLinkConfig2 = this.LJI;
                    if (multiLinkConfig2 != null) {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("join channel req intercepted ");
                        sb4.append(str);
                        multiLinkConfig2.LIZIZ(StringBuilderCache.release(sb4));
                        return;
                    }
                    return;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                MultiLinkConfig multiLinkConfig3 = this.LJI;
                if (multiLinkConfig3 != null && (copyOnWriteArraySet = multiLinkConfig3.LJIIJJI) != null) {
                    Iterator<C0CLW> it2 = copyOnWriteArraySet.iterator();
                    while (it2.hasNext()) {
                        it2.next().LIZ.LIZJ(linkedHashMap);
                        if (!linkedHashMap.isEmpty()) {
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("inject join channel api params ");
                            sb5.append(linkedHashMap);
                            sb5.append(" from ");
                            sb5.append("");
                            LinkMonitor.LIZ("PipeLineM", "startJoinChannelReq", StringBuilderCache.release(sb5), null, null, false, 88);
                        }
                    }
                }
                MultiLinkConfig multiLinkConfig4 = this.LJI;
                if (multiLinkConfig4 != null && multiLinkConfig4.LJIILJJIL != null) {
                    if (multiLinkConfig4 != null) {
                        c0cm2 = multiLinkConfig4.LJIILJJIL;
                    }
                    Intrinsics.checkNotNull(c0cm2);
                    LJJIJIIJIL(multiLinkConfig, 0L, new C12M1(c0cm2.getPreRtcInfo(), new Extra()), "join channel pre");
                    return;
                }
                InteractLinkFullLinkMonitor.LJIILJJIL();
                this.LIZLLL.LJJIIJ(multiLinkConfig.LIZIZ, linkedHashMap, new InterfaceC316050CKi() { // from class: X.0CKq
                    @Override // X.InterfaceC316050CKi
                    public final void LLZZ(long j, C12M5<? extends IJoinChannelResult> response) throws JSONException {
                        String string;
                        Intrinsics.checkNotNullParameter(response, "response");
                        String token = ((C0CA8) response.LIZJ).getToken();
                        Long lValueOf = Long.valueOf(((IJoinChannelResult) response.LIZJ).getVersion());
                        List<IAnchorLinkUserBridge> linkedUsers = ((IJoinChannelResult) response.LIZJ).getLinkedUsers();
                        if (linkedUsers != null) {
                            string = linkedUsers.toString();
                        } else {
                            string = null;
                        }
                        InteractLinkFullLinkMonitor.LJIILLIIL(j, lValueOf, token, string, response.logId);
                        this.LJJIJIIJIL(multiLinkConfig, j, response, "join channel api");
                    }

                    @Override // X.InterfaceC316050CKi
                    public final void LLFII(long j, Throwable throwable) {
                        Intrinsics.checkNotNullParameter(throwable, "throwable");
                        LinkMonitor.LIZ("PipeLineM", "OnJoinChannelFailed", String.valueOf(throwable), null, null, false, 120);
                        InteractLinkFullLinkMonitor.LJIILL(j, throwable);
                        Iterator<C0CLU> it3 = multiLinkConfig.LJIILIIL.iterator();
                        while (it3.hasNext()) {
                            it3.next().LIZ.LLFII(j, throwable);
                        }
                        JSONObject jSONObject = new JSONObject();
                        C0CKT.LJJII(throwable, jSONObject);
                        LinkPipelineManager linkPipelineManager = this;
                        C316400CLr c316400CLr = new C0CLR() { // from class: X.0CLr
                        };
                        c316400CLr.LIZ = jSONObject.optLong("error_code", c316400CLr.LIZ);
                        String strOptString = jSONObject.optString("error_msg", c316400CLr.LIZIZ);
                        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                        c316400CLr.LIZIZ = strOptString;
                        linkPipelineManager.LJJIZ(c316400CLr);
                    }
                });
                return;
            }
            return;
        }
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("ignore current req isJoiningChannel ");
        sb6.append(LJJIJIIJI().LJFF.get());
        sb6.append(" joinChannelFinish ");
        sb6.append(LJJIJIIJI().LJ.get());
        LinkMonitor.LIZ("PipeLineM", "startJoinChannelReq", StringBuilderCache.release(sb6), null, null, false, 120);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0040 A[PHI: r7
      0x0040: PHI (r7v6 java.lang.String) = (r7v2 java.lang.String), (r7v7 java.lang.String) binds: [B:17:0x003e, B:15:0x003a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00c1 A[PHI: r7
      0x00c1: PHI (r7v3 java.lang.String) = (r7v2 java.lang.String), (r7v6 java.lang.String) binds: [B:17:0x003e, B:19:0x0042] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r12v1, types: [X.0CKs] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJJL() {
        /*
            Method dump skipped, instructions count: 475
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.livelink.multilink.pipeline.LinkPipelineManager.LJJJJJL():void");
    }

    @Override // X.C0CM1
    public final void LJII(C0CLA c0cla) {
        MultiLinkConfig multiLinkConfig;
        LinkMonitor.LIZ("PipeLineM", "removeListener", String.valueOf(c0cla), null, null, false, 88);
        if (c0cla != null && (multiLinkConfig = this.LJI) != null) {
            multiLinkConfig.LIZ(c0cla);
        }
    }

    @Override // X.C0CM1
    public final void LJIJ(C0CLA c0cla) {
        MultiLinkConfig multiLinkConfig;
        LinkMonitor.LIZ("PipeLineM", "removeLinkListener", String.valueOf(c0cla), null, null, false, 88);
        if (c0cla != null && (multiLinkConfig = this.LJI) != null) {
            multiLinkConfig.LIZ(c0cla);
        }
    }

    @Override // X.C0CM1
    public final void LJJII(MultiLinkConfig linkConfig) {
        Intrinsics.checkNotNullParameter(linkConfig, "linkConfig");
        LinkMonitor.LIZ("PipeLineM", "initLinkConfig", String.valueOf(linkConfig), null, null, false, 88);
        this.LJI = linkConfig;
    }

    public final void LJJJI(String str) {
        LJJIJIIJI().LIZ(str);
        MultiLinkConfig multiLinkConfig = this.LJI;
        if (multiLinkConfig != null) {
            multiLinkConfig.LIZIZ(str);
        }
        this.LJIIJ = null;
        this.LJIIIZ = null;
        this.LJIIIIZZ = "";
    }

    @Override // X.C0CM1
    public final void LJJLIIIIJ(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        if (this.LJFF.LLILZLL().LIZIZ || this.LJFF.LLILZLL().LIZ) {
            this.LJFF.LLIL();
        }
    }

    @Override // X.C0CM1
    public final void LJIIL(C0CLC c0clc) {
        MultiLinkConfig multiLinkConfig;
        LinkMonitor.LIZ("PipeLineM", "removeLinkInterceptor", String.valueOf(c0clc), null, null, false, 88);
        if (c0clc != null && (multiLinkConfig = this.LJI) != null) {
            Iterator<C0CLX> it = multiLinkConfig.LJIIL.iterator();
            while (it.hasNext()) {
                C0CLX next = it.next();
                if (Intrinsics.areEqual(next.LIZ, c0clc)) {
                    if (next != null) {
                        multiLinkConfig.LJIIL.remove(next);
                        return;
                    }
                    return;
                }
            }
        }
    }

    @Override // X.C0CM1
    public final void LJIILJJIL(C0CLV c0clv) {
        MultiLinkConfig multiLinkConfig;
        LinkMonitor.LIZ("PipeLineM", "removeLinkInjector", String.valueOf(c0clv), null, null, false, 88);
        if (c0clv != null && (multiLinkConfig = this.LJI) != null) {
            Iterator<C0CLW> it = multiLinkConfig.LJIIJJI.iterator();
            while (it.hasNext()) {
                C0CLW next = it.next();
                if (Intrinsics.areEqual(next.LIZ, c0clv)) {
                    if (next != null) {
                        multiLinkConfig.LJIIJJI.remove(next);
                        return;
                    }
                    return;
                }
            }
        }
    }

    public final void LJJIZ(C0CLR c0clr) {
        CopyOnWriteArraySet<C0CLU> copyOnWriteArraySet;
        LinkMonitor.LIZ("PipeLineM", "onLinkFailed", String.valueOf(c0clr), null, null, true, 56);
        MultiLinkConfig multiLinkConfig = this.LJI;
        if (multiLinkConfig != null && (copyOnWriteArraySet = multiLinkConfig.LJIILIIL) != null) {
            Iterator<C0CLU> it = copyOnWriteArraySet.iterator();
            while (it.hasNext()) {
                it.next().LIZ.LLZLL(c0clr);
            }
        }
        if (!Intrinsics.areEqual(c0clr, C316370CLo.LIZJ)) {
            LJJJJLL(c0clr.LIZIZ);
        }
        LJJJI(c0clr.LIZIZ);
        LinkMonitor.LIZIZ();
    }

    @Override // X.AbstractC316090CKm, X.InterfaceC316480CLz
    public final void LJ(C0CLC c0clc) {
        CopyOnWriteArraySet<C0CLU> copyOnWriteArraySet;
        MultiLinkConfig multiLinkConfig = this.LJI;
        if (multiLinkConfig != null && (copyOnWriteArraySet = multiLinkConfig.LJIILIIL) != null) {
            Iterator<C0CLU> it = copyOnWriteArraySet.iterator();
            while (it.hasNext()) {
                it.next().LIZ.q9();
            }
        }
        super.LJ(c0clc);
        LinkMonitor.LIZ("PipeLineM", "detach", null, null, null, false, 92);
        QmiHandler.removeCallbacksAndMessages2(LJJIJ(), null);
        this.LJ.LJJ(this.LJIIZILJ);
        C0C7H.LJIIJ().LJIIIZ(this.LJIILIIL);
        this.LJFF.LLIIIZ(this.LJIILJJIL);
        this.LJFF.LLIZLLLIL(this.LJIILLIIL);
        this.LJFF.LLIILZL(this.LJIILL);
        MultiLinkConfig multiLinkConfig2 = this.LJI;
        if (multiLinkConfig2 != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("source ");
            sb.append("PipeLineM detach");
            LinkMonitor.LIZ("MultiLinkConfig", "clearConfig", StringBuilderCache.release(sb), null, null, false, 120);
            multiLinkConfig2.LIZIZ("PipeLineM detach");
            multiLinkConfig2.LJIIJJI.clear();
            multiLinkConfig2.LJIIL.clear();
            multiLinkConfig2.LJIILIIL.clear();
        }
        LinkMonitor.LIZIZ();
    }

    @Override // X.C0CM1
    public final void LJIJI(int i) {
        LinkMonitor.LIZ("PipeLineM", "joinLink", null, null, null, true, 60);
        if (LJJIL()) {
            LinkMonitor.LIZ("PipeLineM", "already in link when join link", null, null, null, false, 124);
            MultiLinkConfig multiLinkConfig = this.LJI;
            if (multiLinkConfig != null) {
                multiLinkConfig.LIZIZ("already in link when join link");
            }
            LJJIJIIJI().LIZ("already in link when join link");
            return;
        }
        C0CL9 c0cl9LJJIJIIJI = LJJIJIIJI();
        c0cl9LJJIJIIJI.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(' ');
        sb.append(true);
        sb.append(" : ");
        sb.append("joinLink");
        LinkMonitor.LIZ("LinkState", "setInJoinLink", StringBuilderCache.release(sb), null, null, false, 120);
        c0cl9LJJIJIIJI.LIZJ.set(true);
        MultiLinkConfig multiLinkConfig2 = this.LJI;
        if (multiLinkConfig2 != null) {
            MultiLinkConfig.LinkSource linkSource = MultiLinkConfig.LinkSource.JOIN;
            Intrinsics.checkNotNullParameter(linkSource, "<set-?>");
            multiLinkConfig2.LIZLLL = linkSource;
        }
        MultiLinkConfig multiLinkConfig3 = this.LJI;
        if (multiLinkConfig3 != null) {
            multiLinkConfig3.LJ = false;
            multiLinkConfig3.LJFF = i;
        }
        if (multiLinkConfig3 != null) {
            multiLinkConfig3.LJII = 2;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("config");
        sb2.append(this.LJI);
        LinkMonitor.LIZ("PipeLineM", "joinLinkConfig", StringBuilderCache.release(sb2), null, null, false, 120);
        HandlerC316140CKr handlerC316140CKrLJJIJ = LJJIJ();
        Message messageObtain = Message.obtain();
        messageObtain.what = 2;
        handlerC316140CKrLJJIJ.sendMessage(messageObtain);
    }

    public final void LJJIJIL(ILinkerMessageBridge iLinkerMessageBridge) {
        ILinkmicMediaParam linkmicMediaParam;
        ILinkmicMediaParam linkmicMediaParam2;
        ILinkmicMediaInfoBridge linkmicMediaInfo;
        String rtcExtInfo;
        String linkMicIdStr;
        ILinkmicMediaParam linkmicMediaParam3;
        ILinkmicMediaParam linkmicMediaParam4;
        ILinkMediaInfoForEnterRoom linkMediaInfoForEnterRoom;
        String rtcExtInfo2;
        String linkMicIdStr2;
        ILinkerChangeMediaInfoContent linkerChangeMediaInfoContent = iLinkerMessageBridge.getLinkerChangeMediaInfoContent();
        if (linkerChangeMediaInfoContent != null && (linkmicMediaParam3 = linkerChangeMediaInfoContent.getLinkmicMediaParam()) != null) {
            int linkmicMediaType = linkmicMediaParam3.getLinkmicMediaType();
            ILinkmicMediaParam.Companion.getClass();
            if (linkmicMediaType == ILinkmicMediaParam.Companion.LIZLLL && (linkmicMediaParam4 = linkerChangeMediaInfoContent.getLinkmicMediaParam()) != null && (linkMediaInfoForEnterRoom = linkmicMediaParam4.getLinkMediaInfoForEnterRoom()) != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("received enter room media info: liveCoreExtInfo ");
                sb.append(linkMediaInfoForEnterRoom.getLiveCoreExtInfo());
                sb.append(" rtcExtInfo ");
                sb.append(linkMediaInfoForEnterRoom.getRtcExtInfo());
                LinkMonitor.LIZ("PipeLineM", "handleMediaInfoChangeMsg", StringBuilderCache.release(sb), null, null, false, 120);
                if (linkMediaInfoForEnterRoom.getLiveCoreExtInfo() != null && (!StringsKt__StringsKt.isBlank(r1)) && (rtcExtInfo2 = linkMediaInfoForEnterRoom.getRtcExtInfo()) != null && (!StringsKt__StringsKt.isBlank(rtcExtInfo2)) && (linkMicIdStr2 = linkMediaInfoForEnterRoom.getLinkMicIdStr()) != null && (!StringsKt__StringsKt.isBlank(linkMicIdStr2)) && ((Boolean) C668970Q5s.T1.getValue(null, C668970Q5s.LIZ[382])).booleanValue()) {
                    C0C58.LJIIL().LJIIJ = linkMediaInfoForEnterRoom.getRtcExtInfo();
                    C0C58.LJIIL().LJIIL = linkMediaInfoForEnterRoom.getLiveCoreExtInfo();
                    LinkMonitor.LIZ("PipeLineM", "handleMediaInfoChangeMsg", "update media info by room enter msg", null, null, true, 56);
                }
            }
        }
        ILinkerChangeMediaInfoContent linkerChangeMediaInfoContent2 = iLinkerMessageBridge.getLinkerChangeMediaInfoContent();
        if (linkerChangeMediaInfoContent2 != null && (linkmicMediaParam = linkerChangeMediaInfoContent2.getLinkmicMediaParam()) != null) {
            int linkmicMediaType2 = linkmicMediaParam.getLinkmicMediaType();
            ILinkmicMediaParam.Companion.getClass();
            if (linkmicMediaType2 == ILinkmicMediaParam.Companion.LIZIZ && (linkmicMediaParam2 = linkerChangeMediaInfoContent2.getLinkmicMediaParam()) != null && (linkmicMediaInfo = linkmicMediaParam2.getLinkmicMediaInfo()) != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("received media change info: liveCoreExtInfo ");
                sb2.append(linkmicMediaInfo.getLiveCoreExtInfo());
                sb2.append(" rtcExtInfo ");
                sb2.append(linkmicMediaInfo.getRtcExtInfo());
                LinkMonitor.LIZ("PipeLineM", "handleMediaInfoChangeMsg", StringBuilderCache.release(sb2), null, null, false, 120);
                if (linkmicMediaInfo.getLiveCoreExtInfo() != null && (!StringsKt__StringsKt.isBlank(r1)) && (rtcExtInfo = linkmicMediaInfo.getRtcExtInfo()) != null && (!StringsKt__StringsKt.isBlank(rtcExtInfo)) && (linkMicIdStr = linkmicMediaInfo.getLinkMicIdStr()) != null && (!StringsKt__StringsKt.isBlank(linkMicIdStr)) && new SSettingKey<Boolean>() { // from class: X.0CLk
                    {
                        Boolean bool = Boolean.TRUE;
                    }
                }.getValue().booleanValue()) {
                    C0C58.LJIIL().LJIIL = linkmicMediaInfo.getLiveCoreExtInfo();
                    C0C58.LJIIL().LJIIZILJ = linkmicMediaInfo.getMultiLiveCoreInfo();
                    C0C58.LJIIL().LJIIJ = linkmicMediaInfo.getRtcExtInfo();
                    C0C58.LJIIL().LJIILIIL = linkmicMediaInfo.getMultiRtcInfo();
                    this.LJFF.LLIIL(linkmicMediaInfo.getLiveCoreExtInfo());
                    MultiLinkConfig multiLinkConfig = this.LJI;
                    if (multiLinkConfig != null && multiLinkConfig.LIZ) {
                        this.LJFF.LLIZ(linkmicMediaInfo.getLiveCoreExtInfo());
                    }
                    this.LJFF.LJIIIIZZ(linkmicMediaInfo.getRtcExtInfo());
                    LinkMonitor.LIZ("PipeLineM", "handleMediaInfoChangeMsg", "update media info by media change msg", null, null, true, 56);
                }
            }
        }
    }

    public final void LJJJJI(String str) {
        if (!this.LJFF.LLILZLL().LIZ && !this.LJFF.LLILZLL().LIZIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[source] ");
            sb.append(str);
            LinkMonitor.LIZ("PipeLineM", "startInitLiveClient", StringBuilderCache.release(sb), null, null, false, 120);
            MultiLinkConfig multiLinkConfig = this.LJI;
            if (multiLinkConfig != null) {
                Iterator<C0CLX> it = multiLinkConfig.LJIIL.iterator();
                boolean z = false;
                String second = "";
                while (it.hasNext()) {
                    Pair<Boolean, String> pairLJI = it.next().LIZ.LJI();
                    String second2 = pairLJI.getSecond();
                    if ((!StringsKt__StringsKt.isBlank(second2)) && second2 != null) {
                        if (pairLJI.getFirst().booleanValue()) {
                            second = pairLJI.getSecond();
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("live client init intercepted true by ");
                            sb2.append(pairLJI.getSecond());
                            LinkMonitor.LIZ("PipeLineM", "startInitLiveClient", StringBuilderCache.release(sb2), null, null, true, 56);
                            z = true;
                        } else {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("live client init intercepted false by ");
                            sb3.append(pairLJI.getSecond());
                            LinkMonitor.LIZ("PipeLineM", "startInitLiveClient", StringBuilderCache.release(sb3), null, null, false, 88);
                        }
                    }
                }
                if (z) {
                    C0CL9 c0cl9LJJIJIIJI = LJJIJIIJI();
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("live client init intercepted ");
                    sb4.append(second);
                    c0cl9LJJIJIIJI.LIZ(StringBuilderCache.release(sb4));
                    multiLinkConfig.LIZIZ("live client init intercepted");
                    return;
                }
                C0CAF c0caf = new C0CAF();
                String strValueOf = String.valueOf(C0C58.LJIIL().LJIIL);
                Intrinsics.checkNotNullParameter(strValueOf, "<set-?>");
                c0caf.LIZ = strValueOf;
                Iterator<C0CLW> it2 = multiLinkConfig.LJIIJJI.iterator();
                while (it2.hasNext()) {
                    String strLJ = it2.next().LIZ.LJ(c0caf);
                    if (!StringsKt__StringsKt.isBlank(strLJ)) {
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("inject live client init params ");
                        sb5.append(c0caf);
                        sb5.append(" from ");
                        sb5.append(strLJ);
                        LinkMonitor.LIZ("PipeLineM", "startInitLiveClient", StringBuilderCache.release(sb5), null, null, false, 120);
                    }
                }
                this.LJFF.LLII(c0caf, new C316170CKu(str, multiLinkConfig, this));
                return;
            }
            return;
        }
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("ignore init, live client ");
        sb6.append(this.LJFF.LLILZLL());
        LinkMonitor.LIZ("PipeLineM", "startInitLiveClient", StringBuilderCache.release(sb6), null, null, false, 120);
    }

    public final void LJJJJIZL(String str) {
        if (!this.LJFF.LLIIIILZ().LIZ && !this.LJFF.LLIIIILZ().LIZIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[source] ");
            sb.append(str);
            LinkMonitor.LIZ("PipeLineM", "startInitRtcClient", StringBuilderCache.release(sb), null, null, false, 120);
            MultiLinkConfig multiLinkConfig = this.LJI;
            if (multiLinkConfig != null) {
                CopyOnWriteArraySet<C0CLX> copyOnWriteArraySet = multiLinkConfig.LJIIL;
                boolean z = false;
                if (copyOnWriteArraySet != null) {
                    Iterator<C0CLX> it = copyOnWriteArraySet.iterator();
                    String second = "";
                    while (it.hasNext()) {
                        Pair<Boolean, String> pairLJIIL = it.next().LIZ.LJIIL();
                        String second2 = pairLJIIL.getSecond();
                        if ((!StringsKt__StringsKt.isBlank(second2)) && second2 != null) {
                            if (pairLJIIL.getFirst().booleanValue()) {
                                second = pairLJIIL.getSecond();
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("intercept true by ");
                                sb2.append(pairLJIIL.getSecond());
                                LinkMonitor.LIZ("PipeLineM", "startInitRtcClient", StringBuilderCache.release(sb2), null, null, false, 120);
                                z = true;
                            } else {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("intercept false by ");
                                sb3.append(pairLJIIL.getSecond());
                                LinkMonitor.LIZ("PipeLineM", "startInitRtcClient", StringBuilderCache.release(sb3), null, null, false, 88);
                            }
                        }
                    }
                    if (z) {
                        C0CL9 c0cl9LJJIJIIJI = LJJIJIIJI();
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("init rtc client intercepted by ");
                        sb4.append(second);
                        c0cl9LJJIJIIJI.LIZ(StringBuilderCache.release(sb4));
                        return;
                    }
                }
                C641020OyP c641020OyP = new C641020OyP();
                Iterator<C0CLW> it2 = multiLinkConfig.LJIIJJI.iterator();
                while (it2.hasNext()) {
                    it2.next().LIZ.LIZ(c641020OyP);
                    if (!StringsKt__StringsKt.isBlank("")) {
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("inject rtc interact config from ");
                        sb5.append("");
                        LinkMonitor.LIZ("PipeLineM", "startInitRtcClient", StringBuilderCache.release(sb5), null, null, false, 120);
                    }
                }
                this.LJFF.LLILLIZIL(c641020OyP, new C316180CKv(str, multiLinkConfig, this));
                return;
            }
            return;
        }
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("ignore init rtc client ");
        sb6.append(this.LJFF.LLIIIILZ());
        LinkMonitor.LIZ("PipeLineM", "startInitRtcClient", StringBuilderCache.release(sb6), null, null, false, 120);
    }

    public final void LJJJJLL(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[source] ");
        sb.append(str);
        sb.append(" LiveClientState ");
        sb.append(this.LJFF.LLILZLL());
        sb.append(" \n RtcClientState ");
        sb.append(this.LJFF.LLIIIILZ());
        LinkMonitor.LIZ("PipeLineM", "stopRtcEngine", StringBuilderCache.release(sb), null, null, true, 56);
        if (!this.LJFF.LLIIIILZ().LIZIZ && !this.LJFF.LLIIIILZ().LIZ && !this.LJFF.LLIIIILZ().LJ && !this.LJFF.LLIIIILZ().LIZJ) {
            LJJIJIIJI().LJFF("engine not init", false);
            LinkMonitor.LIZ("PipeLineM", "stopRtcEngine", "rtc engine not init , check and stop live client", null, null, false, 120);
            if (this.LJFF.LLILZLL().LIZIZ || this.LJFF.LLILZLL().LIZ) {
                this.LJFF.LLIL();
                return;
            }
            return;
        }
        MultiLinkConfig multiLinkConfig = this.LJI;
        if (multiLinkConfig == null) {
            return;
        }
        Iterator<C0CLX> it = multiLinkConfig.LJIIL.iterator();
        boolean z = false;
        while (it.hasNext()) {
            Pair<Boolean, String> pairLJIIIZ = it.next().LIZ.LJIIIZ();
            String second = pairLJIIIZ.getSecond();
            if ((!StringsKt__StringsKt.isBlank(second)) && second != null) {
                if (pairLJIIIZ.getFirst().booleanValue()) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("intercepted true by ");
                    sb2.append(pairLJIIIZ.getSecond());
                    LinkMonitor.LIZ("PipeLineM", "stopRtcEngine", StringBuilderCache.release(sb2), null, null, true, 56);
                    z = true;
                } else {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("intercepted false by ");
                    sb3.append(pairLJIIIZ.getSecond());
                    LinkMonitor.LIZ("PipeLineM", "stopRtcEngine", StringBuilderCache.release(sb3), null, null, false, 88);
                }
            }
        }
        if (z) {
            LinkMonitor.LIZ("PipeLineM", "stopRtcEngine", "stop engine intercepted", null, LinkMonitor.LogLevel.WARN, false, 104);
            LJJIJIIJI().LJFF("stop rtc engine intercepted", false);
        } else {
            this.LJFF.LLD();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v6, types: [X.0CLM] */
    public final void LJJJ(LinkSuccessSource linkSuccessSource) {
        boolean z;
        boolean z2;
        boolean z3;
        CopyOnWriteArraySet<C0CLU> copyOnWriteArraySet;
        CopyOnWriteArraySet<C0CLU> copyOnWriteArraySet2;
        String str;
        CopyOnWriteArraySet<C0CLX> copyOnWriteArraySet3;
        CopyOnWriteArraySet<C0CLU> copyOnWriteArraySet4;
        LinkMonitor.LIZ("PipeLineM", "LinkSuccess", String.valueOf(linkSuccessSource), null, null, true, 56);
        MultiLinkConfig multiLinkConfig = this.LJI;
        if (multiLinkConfig != null && (copyOnWriteArraySet4 = multiLinkConfig.LJIILIIL) != null) {
            Iterator<C0CLU> it = copyOnWriteArraySet4.iterator();
            while (it.hasNext()) {
                it.next().LIZ.W4();
            }
        }
        MultiLinkConfig multiLinkConfig2 = this.LJI;
        if (multiLinkConfig2 != null && (copyOnWriteArraySet3 = multiLinkConfig2.LJIIL) != null) {
            Iterator<C0CLX> it2 = copyOnWriteArraySet3.iterator();
            z = false;
            while (it2.hasNext()) {
                C0CLX next = it2.next();
                if (next.LIZ.LJIIJJI().getFirst().booleanValue()) {
                    LinkMonitor.LIZ("PipeLineM", "pushDataIntercepted", next.LIZ.LJIIJJI().getSecond(), null, null, true, 56);
                    z = true;
                }
            }
        } else {
            z = false;
        }
        if (!z) {
            this.LJFF.LJJJJL("LinkSuccess");
        }
        this.LJFF.LLJI(ILinkMediaManager.StreamType.AUDIO_VIDEO, "LinkSuccess");
        this.LJFF.LLF("LinkSuccess", true);
        MultiLinkConfig multiLinkConfig3 = this.LJI;
        if (multiLinkConfig3 != null && multiLinkConfig3.LIZ && ((LiveLinkMicUpdateLiveCoreParamsConfig) MultiLinkSettingHelper.LIZIZ.getValue()).getAnchorEnable()) {
            z2 = true;
        } else {
            z2 = false;
        }
        MultiLinkConfig multiLinkConfig4 = this.LJI;
        if (multiLinkConfig4 != null && !multiLinkConfig4.LIZ && ((LiveLinkMicUpdateLiveCoreParamsConfig) MultiLinkSettingHelper.LIZIZ.getValue()).getGuestEnable()) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z2 || z3) {
            this.LJFF.LLIIL(C0C58.LJIIL().LJIIL);
            this.LJFF.LJIIIIZZ(C0C58.LJIIL().LJIIJ);
        }
        if (!z) {
            this.LJFF.LJFF();
        }
        UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, AFLambdaS302S0000000_6.get$arr$(172));
        boolean z4 = LinkMonitor.LJII;
        LinkMonitor.LJ = SystemClock.elapsedRealtime();
        MultiLinkConfig multiLinkConfig5 = this.LJI;
        if (multiLinkConfig5 != null) {
            C0CL9 c0cl9LJJIJIIJI = LJJIJIIJI();
            c0cl9LJJIJIIJI.getClass();
            if (multiLinkConfig5.LIZLLL == MultiLinkConfig.LinkSource.JOIN) {
                str = "null";
            } else if (C668970Q5s.LJJJIL()) {
                str = "link_opt_v4";
            } else if (!c0cl9LJJIJIIJI.LJIIIIZZ.get() && !c0cl9LJJIJIIJI.LJIIIZ.get()) {
                if (!c0cl9LJJIJIIJI.LJI.get() && !c0cl9LJJIJIIJI.LJII.get()) {
                    str = "link_opt_v1";
                } else {
                    str = "link_opt_v2";
                }
            } else {
                str = "link_opt_v3";
            }
            LinkMonitor.LJIIIIZZ = str;
            MultiLinkConfig.LinkSource linkSource = multiLinkConfig5.LIZLLL;
            Intrinsics.checkNotNullParameter(linkSource, "<set-?>");
            LinkMonitor.LJIIIZ = linkSource;
        }
        RxUtilKt.LIZIZ(Observable.timer(((Number) C668970Q5s.U1.getValue(null, C668970Q5s.LIZ[383])).longValue(), TimeUnit.SECONDS).subscribe(new AConsumerS94S0100000_6((Function1) AFLambdaS358S0000000_6.get$arr$(157), 222)), this.LIZ);
        if (linkSuccessSource == LinkSuccessSource.ADVANCE_RTC) {
            LinkMonitor.LIZ("PipeLineM", "notifyRtcInfo", null, null, null, false, 124);
            MultiLinkConfig multiLinkConfig6 = this.LJI;
            if (multiLinkConfig6 != null && (copyOnWriteArraySet2 = multiLinkConfig6.LJIILIIL) != null) {
                Iterator<C0CLU> it3 = copyOnWriteArraySet2.iterator();
                while (it3.hasNext()) {
                    C0CLU next2 = it3.next();
                    Client clientLJLLLLLL = this.LJFF.LJLLLLLL();
                    next2.LIZ.L2(clientLJLLLLLL, 4, 0L, new Object[0]);
                    for (Map.Entry<String, C0CLT> entry : this.LJFF.LJZI().entrySet()) {
                        String key = entry.getKey();
                        C0CLT value = entry.getValue();
                        next2.LIZ.L2(clientLJLLLLLL, 11, 0L, key, value.LIZ, Integer.valueOf(value.LIZIZ), Integer.valueOf(value.LIZJ));
                    }
                }
            }
        }
        MultiLinkConfig multiLinkConfig7 = this.LJI;
        if (multiLinkConfig7 != null && (copyOnWriteArraySet = multiLinkConfig7.LJIILIIL) != null) {
            Iterator<C0CLU> it4 = copyOnWriteArraySet.iterator();
            while (it4.hasNext()) {
                it4.next().LIZ.LLLLLLLZIL();
            }
        }
        LinkMonitor.LIZ("PipeLineM", "startNotifyJoinRtc", null, null, null, true, 60);
        MultiLinkConfig multiLinkConfig8 = this.LJI;
        if (multiLinkConfig8 != null) {
            this.LIZLLL.LJIJJLI(new C0CF5() { // from class: X.0CLM
                @Override // X.C0CF5
                public final void LIZ(Throwable throwable) {
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("failed ");
                    sb.append(throwable.getMessage());
                    LinkMonitor.LIZ("PipeLineM", "startNotifyJoinRtc", StringBuilderCache.release(sb), null, LinkMonitor.LogLevel.ERROR, true, 40);
                }

                @Override // X.C0CF5
                public final void LIZIZ(long j, AbstractC19783912Ly response) {
                    Intrinsics.checkNotNullParameter(response, "response");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("success duration ");
                    sb.append(j);
                    LinkMonitor.LIZ("PipeLineM", "startNotifyJoinRtc", StringBuilderCache.release(sb), null, null, true, 56);
                }
            }, multiLinkConfig8.LIZIZ, this.LJIIIIZZ);
        }
        LJJJI("onLinkSuccess");
    }

    @Override // X.C0CM1
    public final void LJJZ(String liveCoreExtInfo, String source) {
        Intrinsics.checkNotNullParameter(liveCoreExtInfo, "liveCoreExtInfo");
        Intrinsics.checkNotNullParameter(source, "source");
        C0C58.LJIIL().LJIIL = liveCoreExtInfo;
        LJJJJI(source);
    }

    @Override // X.C0CM1
    public final void LIZLLL(String str, boolean z) {
        LinkMonitor.LIZ("PipeLineM", "closeLink", String.valueOf(str), null, null, false, 120);
        LJJIJIIJI().LJFF("closeLink", true);
        MultiLinkConfig multiLinkConfig = this.LJI;
        if (multiLinkConfig != null) {
            if (str == null) {
                str = "";
            }
            multiLinkConfig.LJI = str;
        }
        HandlerC316140CKr handlerC316140CKrLJJIJ = LJJIJ();
        Message messageObtain = Message.obtain();
        messageObtain.what = 3;
        messageObtain.obj = Boolean.valueOf(z);
        handlerC316140CKrLJJIJ.sendMessage(messageObtain);
    }

    @Override // X.C0CM1
    public final void LJIILIIL(int i, int i2) {
        if (LJJIL()) {
            LinkMonitor.LIZ("PipeLineM", "already in link when apply link", null, null, null, false, 124);
            MultiLinkConfig multiLinkConfig = this.LJI;
            if (multiLinkConfig != null) {
                multiLinkConfig.LIZIZ("already in link when apply link");
            }
            LJJIJIIJI().LIZ("already in link when apply link");
            return;
        }
        LJJIJIIJI().LIZIZ("applyLink", true);
        MultiLinkConfig multiLinkConfig2 = this.LJI;
        if (multiLinkConfig2 != null) {
            multiLinkConfig2.LJII = i;
            multiLinkConfig2.LJFF = i2;
            multiLinkConfig2.LJ = true;
            MultiLinkConfig.LinkSource linkSource = MultiLinkConfig.LinkSource.APPLY;
            Intrinsics.checkNotNullParameter(linkSource, "<set-?>");
            multiLinkConfig2.LIZLLL = linkSource;
        }
        LinkMonitor.LIZ("PipeLineM", "applyLinkConfig", String.valueOf(this.LJI), null, null, false, 120);
        HandlerC316140CKr handlerC316140CKrLJJIJ = LJJIJ();
        Message messageObtain = Message.obtain();
        messageObtain.what = 0;
        handlerC316140CKrLJJIJ.sendMessage(messageObtain);
    }

    @Override // X.C0CM1
    public final void LJIILL(C0CLV c0clv, boolean z) {
        MultiLinkConfig multiLinkConfig;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(c0clv);
        sb.append(' ');
        sb.append(z);
        LinkMonitor.LIZ("PipeLineM", "addLinkInjector", StringBuilderCache.release(sb), null, null, false, 88);
        if (c0clv != null && (multiLinkConfig = this.LJI) != null) {
            Iterator<C0CLW> it = multiLinkConfig.LJIIJJI.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                C0CLW next = it.next();
                C0CLW c0clw = next;
                if (Intrinsics.areEqual(c0clw.LIZ, c0clv) && c0clw.LIZIZ == z) {
                    if (next != null) {
                        return;
                    }
                }
            }
            multiLinkConfig.LJIIJJI.add(new C0CLW(c0clv, z));
        }
    }

    @Override // X.C0CM1
    public final void LJIILLIIL(C0CLC c0clc, boolean z) {
        MultiLinkConfig multiLinkConfig;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(c0clc);
        sb.append(' ');
        sb.append(z);
        LinkMonitor.LIZ("PipeLineM", "addLinkInterceptor", StringBuilderCache.release(sb), null, null, false, 88);
        if (c0clc != null && (multiLinkConfig = this.LJI) != null) {
            Iterator<C0CLX> it = multiLinkConfig.LJIIL.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                C0CLX next = it.next();
                C0CLX c0clx = next;
                if (Intrinsics.areEqual(c0clx.LIZ, c0clc) && c0clx.LIZIZ == z) {
                    if (next != null) {
                        return;
                    }
                }
            }
            multiLinkConfig.LJIIL.add(new C0CLX(c0clc, z));
        }
    }

    @Override // X.C0CM1
    public final void LJIJJ(C0CLA c0cla, boolean z) {
        MultiLinkConfig multiLinkConfig;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(c0cla);
        sb.append(' ');
        sb.append(z);
        LinkMonitor.LIZ("PipeLineM", "addLinkListener", StringBuilderCache.release(sb), null, null, false, 88);
        if (c0cla != null && (multiLinkConfig = this.LJI) != null) {
            Iterator<C0CLU> it = multiLinkConfig.LJIILIIL.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                C0CLU next = it.next();
                C0CLU c0clu = next;
                if (Intrinsics.areEqual(c0clu.LIZ, c0cla) && c0clu.LIZIZ == z) {
                    if (next != null) {
                        return;
                    }
                }
            }
            multiLinkConfig.LJIILIIL.add(new C0CLU(c0cla, z));
        }
    }

    @Override // X.C0CM1
    public final void LJIIZILJ(String liveCoreExtInfo, String rtcExtInfo, String source) {
        Intrinsics.checkNotNullParameter(liveCoreExtInfo, "liveCoreExtInfo");
        Intrinsics.checkNotNullParameter(rtcExtInfo, "rtcExtInfo");
        Intrinsics.checkNotNullParameter(source, "source");
        MultiLinkConfig multiLinkConfig = this.LJI;
        if (multiLinkConfig != null) {
            C0C58.LJIIL().LJIIL = liveCoreExtInfo;
            C0C58.LJIIL().LJIIJ = rtcExtInfo;
            if (!multiLinkConfig.LIZ) {
                LJJJJI(source);
            }
            LJJJJIZL(source);
        }
    }

    @Override // X.C0CM1
    public final void LJJLL(String liveCoreExtInfo, String rtcExtInfo, boolean z) {
        Intrinsics.checkNotNullParameter(liveCoreExtInfo, "liveCoreExtInfo");
        Intrinsics.checkNotNullParameter(rtcExtInfo, "rtcExtInfo");
        C0C58.LJIIL().LJIIL = liveCoreExtInfo;
        C0C58.LJIIL().LJIIJ = rtcExtInfo;
        LJJIJL("applySilenceLink", false, true, true, z);
    }

    public final void LJJIJIIJIL(MultiLinkConfig multiLinkConfig, long j, C12M5<? extends IJoinChannelResult> c12m5, String str) throws JSONException {
        String token;
        LinkMonitor.LJIIL = j;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[duration] JoinChannelSuccess ");
        sb.append(j);
        sb.append(" [source] ");
        sb.append(str);
        LinkMonitor.LIZ("PipeLineM", "handleJoinChannelSuccess", StringBuilderCache.release(sb), null, null, true, 56);
        LJJIJIIJI().LJII("join channel success", false);
        LJJIJIIJI().LJI("join channel success", true);
        IJoinChannelResult iJoinChannelResult = (IJoinChannelResult) c12m5.LIZJ;
        if (iJoinChannelResult == null || (token = iJoinChannelResult.getToken()) == null) {
            token = "";
        }
        this.LJIIIIZZ = token;
        Iterator<C0CLU> it = multiLinkConfig.LJIILIIL.iterator();
        while (it.hasNext()) {
            it.next().LIZ.LLZZ(j, c12m5);
        }
        InteractLinkFullLinkMonitor.LJJIFFI();
        if (this.LJFF.LLIIIILZ().LJ) {
            LinkMonitor.LIZ("PipeLineM", "handleJoinChannelSuccess", "rtc engine is on when join channel success", null, null, true, 56);
            LJJJ(LinkSuccessSource.ADVANCE_RTC);
        } else {
            LinkMonitor.LIZ("PipeLineM", "handleJoinChannelSuccess", "join channel success, wait rtc start success", null, null, true, 56);
            LJJIJL("JoinChannelFinishRtcStartNotFinish", true, true, true, true);
        }
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [X.0CLB] */
    /* JADX WARN: Type inference failed for: r0v13, types: [X.0CLL] */
    /* JADX WARN: Type inference failed for: r0v14, types: [X.0CLF] */
    /* JADX WARN: Type inference failed for: r0v15, types: [com.bytedance.android.live.livelink.multilink.pipeline.LinkPipelineManager$mRtcInfoListener$1] */
    /* JADX WARN: Type inference failed for: r0v16, types: [X.0CLS] */
    public LinkPipelineManager(Context context, InterfaceC316110CKo permissionManager, InterfaceC316030CKg apiManager, InterfaceC316250CLc msgManager, ILinkMediaManager mediaManager) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(permissionManager, "permissionManager");
        Intrinsics.checkNotNullParameter(apiManager, "apiManager");
        Intrinsics.checkNotNullParameter(msgManager, "msgManager");
        Intrinsics.checkNotNullParameter(mediaManager, "mediaManager");
        this.LIZIZ = context;
        this.LIZJ = permissionManager;
        this.LIZLLL = apiManager;
        this.LJ = msgManager;
        this.LJFF = mediaManager;
        this.LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(171));
        this.LJIIIIZZ = "";
        this.LJIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 144));
        this.LJIILIIL = new InterfaceC1698806eF() { // from class: X.0CLB
            @Override // X.InterfaceC1698806eF
            public final void onChanged(Object obj) {
                Integer num = (Integer) obj;
                if (num != null) {
                    LinkPipelineManager linkPipelineManager = this.a;
                    int iIntValue = num.intValue();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("last ");
                    sb.append(linkPipelineManager.LJIIJJI);
                    sb.append("  current ");
                    sb.append(iIntValue);
                    LinkMonitor.LIZ("PipeLineM", "LinkPlayerStateChange", StringBuilderCache.release(sb), null, null, false, 88);
                    if (linkPipelineManager.LJIIJJI == 1 && iIntValue == 0) {
                        linkPipelineManager.LJJJJLL("cancelApply");
                        linkPipelineManager.LJJIJIIJI().LIZ("linker canceled apply");
                        MultiLinkConfig multiLinkConfig = linkPipelineManager.LJI;
                        if (multiLinkConfig != null) {
                            multiLinkConfig.LIZIZ("linker canceled apply");
                        }
                    }
                    linkPipelineManager.LJIIJJI = iIntValue;
                }
            }
        };
        this.LJIILJJIL = new InterfaceC316350CLm() { // from class: X.0CLL
            @Override // X.InterfaceC316350CLm
            public final void T8(int i, int i2, Exception exception) {
                CopyOnWriteArraySet<C0CLU> copyOnWriteArraySet;
                Intrinsics.checkNotNullParameter(exception, "exception");
                MultiLinkConfig multiLinkConfig = this.a.LJI;
                if (multiLinkConfig != null && (copyOnWriteArraySet = multiLinkConfig.LJIILIIL) != null) {
                    Iterator<C0CLU> it = copyOnWriteArraySet.iterator();
                    while (it.hasNext()) {
                        it.next().LIZ.T8(i, i2, exception);
                    }
                }
            }

            @Override // X.InterfaceC316350CLm
            public final void ha(int i, int i2, int i3) {
                CopyOnWriteArraySet<C0CLU> copyOnWriteArraySet;
                MultiLinkConfig multiLinkConfig = this.a.LJI;
                if (multiLinkConfig != null && (copyOnWriteArraySet = multiLinkConfig.LJIILIIL) != null) {
                    Iterator<C0CLU> it = copyOnWriteArraySet.iterator();
                    while (it.hasNext()) {
                        it.next().LIZ.ha(i, i2, i3);
                    }
                }
            }
        };
        this.LJIILL = new InterfaceC316260CLd() { // from class: X.0CLF
            @Override // X.InterfaceC316260CLd
            public final void o0() {
                CopyOnWriteArraySet<C0CLU> copyOnWriteArraySet;
                MultiLinkConfig multiLinkConfig = this.a.LJI;
                if (multiLinkConfig != null && (copyOnWriteArraySet = multiLinkConfig.LJIILIIL) != null) {
                    Iterator<C0CLU> it = copyOnWriteArraySet.iterator();
                    while (it.hasNext()) {
                        it.next().LIZ.o0();
                    }
                }
            }

            @Override // X.InterfaceC316260CLd
            public final void q0() {
                CopyOnWriteArraySet<C0CLU> copyOnWriteArraySet;
                MultiLinkConfig multiLinkConfig = this.a.LJI;
                if (multiLinkConfig != null && (copyOnWriteArraySet = multiLinkConfig.LJIILIIL) != null) {
                    Iterator<C0CLU> it = copyOnWriteArraySet.iterator();
                    while (it.hasNext()) {
                        it.next().LIZ.q0();
                    }
                }
            }

            @Override // X.InterfaceC316260CLd
            public final void g1(Client client, String source) {
                CopyOnWriteArraySet<C0CLU> copyOnWriteArraySet;
                Intrinsics.checkNotNullParameter(client, "client");
                Intrinsics.checkNotNullParameter(source, "source");
                MultiLinkConfig multiLinkConfig = this.a.LJI;
                if (multiLinkConfig != null && (copyOnWriteArraySet = multiLinkConfig.LJIILIIL) != null) {
                    Iterator<C0CLU> it = copyOnWriteArraySet.iterator();
                    while (it.hasNext()) {
                        it.next().LIZ.g1(client, source);
                    }
                }
            }

            @Override // X.InterfaceC316260CLd
            public final void mg(InterfaceC316240CLb client, String source) {
                CopyOnWriteArraySet<C0CLU> copyOnWriteArraySet;
                Intrinsics.checkNotNullParameter(client, "client");
                Intrinsics.checkNotNullParameter(source, "source");
                MultiLinkConfig multiLinkConfig = this.a.LJI;
                if (multiLinkConfig != null && (copyOnWriteArraySet = multiLinkConfig.LJIILIIL) != null) {
                    Iterator<C0CLU> it = copyOnWriteArraySet.iterator();
                    while (it.hasNext()) {
                        it.next().LIZ.mg(client, source);
                    }
                }
            }
        };
        this.LJIILLIIL = new InterfaceC316280CLf() { // from class: com.bytedance.android.live.livelink.multilink.pipeline.LinkPipelineManager$mRtcInfoListener$1
            @Override // X.InterfaceC316280CLf
            public final void L2(Client client, int i, long j, Object... params) {
                Intrinsics.checkNotNullParameter(params, "params");
                UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS3S0301100_6(i, this.a, params, client, j, 3));
            }

            @Override // X.InterfaceC316280CLf
            public final void ue(Client client, int i, long j, Exception exc) {
                UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS3S0301100_6(i, this.a, j, exc, client, 2));
            }
        };
        this.LJIIZILJ = new C0CMB() { // from class: X.0CLS
            @Override // X.C0CMB
            public final void LIZ(ILinkerMessageBridge msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                HandlerC316140CKr handlerC316140CKrLJJIJ = this.LIZ.LJJIJ();
                Message messageObtain = Message.obtain();
                messageObtain.what = 7;
                messageObtain.obj = msg;
                handlerC316140CKrLJJIJ.sendMessage(messageObtain);
            }

            @Override // X.C0CMB
            public final void LIZIZ(ILinkerMessageBridge msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                HandlerC316140CKr handlerC316140CKrLJJIJ = this.LIZ.LJJIJ();
                Message messageObtain = Message.obtain();
                messageObtain.what = 12;
                messageObtain.obj = msg;
                handlerC316140CKrLJJIJ.sendMessage(messageObtain);
            }

            @Override // X.C0CMB
            public final void LIZJ(ILinkMicMessageBridge msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                HandlerC316140CKr handlerC316140CKrLJJIJ = this.LIZ.LJJIJ();
                Message messageObtain = Message.obtain();
                messageObtain.what = 5;
                messageObtain.obj = msg;
                handlerC316140CKrLJJIJ.sendMessage(messageObtain);
            }

            @Override // X.C0CMB
            public final void LIZLLL(ILinkMicMessageBridge msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                HandlerC316140CKr handlerC316140CKrLJJIJ = this.LIZ.LJJIJ();
                Message messageObtain = Message.obtain();
                messageObtain.what = 6;
                messageObtain.obj = msg;
                handlerC316140CKrLJJIJ.sendMessage(messageObtain);
            }

            @Override // X.C0CMB
            public final void LJ(ILinkerMessageBridge msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                HandlerC316140CKr handlerC316140CKrLJJIJ = this.LIZ.LJJIJ();
                Message messageObtain = Message.obtain();
                messageObtain.what = 11;
                messageObtain.obj = msg;
                handlerC316140CKrLJJIJ.sendMessage(messageObtain);
            }

            @Override // X.C0CMB
            public final void LJFF(ILinkerMessageBridge msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                HandlerC316140CKr handlerC316140CKrLJJIJ = this.LIZ.LJJIJ();
                Message messageObtain = Message.obtain();
                messageObtain.what = 4;
                messageObtain.obj = msg;
                handlerC316140CKrLJJIJ.sendMessage(messageObtain);
            }

            @Override // X.C0CMB
            public final void LJI(ILinkMicMessageBridge msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                HandlerC316140CKr handlerC316140CKrLJJIJ = this.LIZ.LJJIJ();
                Message messageObtain = Message.obtain();
                messageObtain.what = 4;
                messageObtain.obj = msg;
                handlerC316140CKrLJJIJ.sendMessage(messageObtain);
            }

            @Override // X.C0CMB
            public final void LLIIII(ILinkMicMessageBridge msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                HandlerC316140CKr handlerC316140CKrLJJIJ = this.LIZ.LJJIJ();
                Message messageObtain = Message.obtain();
                messageObtain.what = 9;
                messageObtain.obj = msg;
                handlerC316140CKrLJJIJ.sendMessage(messageObtain);
            }

            @Override // X.C0CMB
            public final void LLLZIL(ILinkMicMessageBridge msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                HandlerC316140CKr handlerC316140CKrLJJIJ = this.LIZ.LJJIJ();
                Message messageObtain = Message.obtain();
                messageObtain.what = 8;
                messageObtain.obj = msg;
                handlerC316140CKrLJJIJ.sendMessage(messageObtain);
            }
        };
    }

    public final void LJJIJL(String str, boolean z, boolean z2, boolean z3, boolean z4) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("needPushStream");
        sb.append(z4);
        sb.append(" isUserVisible ");
        sb.append(z);
        sb.append(" needSubscribeAudio ");
        sb.append(z2);
        sb.append(", needSubscribeVideo ");
        sb.append(z3);
        sb.append(" source: ");
        sb.append(str);
        LinkMonitor.LIZ("PipeLineM", "initAndStartEngine", StringBuilderCache.release(sb), null, null, false, 120);
        MultiLinkConfig multiLinkConfig = this.LJI;
        if (multiLinkConfig != null) {
            if (!multiLinkConfig.LIZ) {
                LJJJJI(str);
            }
            LJJJJIZL(str);
            LJIIIZ(str, z4, z2, z3, z);
        }
    }

    @Override // X.C0CM1
    public final void LJJIIJZLJL(int i, String replySecToUserId, int i2, boolean z, String replyToUserIdString) {
        Intrinsics.checkNotNullParameter(replySecToUserId, "replySecToUserId");
        Intrinsics.checkNotNullParameter(replyToUserIdString, "replyToUserIdString");
        LinkMonitor.LIZ("PipeLineM", "replyLink", null, null, null, false, 124);
        if (LJJIL()) {
            LinkMonitor.LIZ("PipeLineM", "already in link when reply link", null, null, null, false, 124);
            MultiLinkConfig multiLinkConfig = this.LJI;
            if (multiLinkConfig != null) {
                multiLinkConfig.LIZIZ("already in link when reply link");
            }
            LJJIJIIJI().LIZ("already in link when reply link");
            return;
        }
        LJJIJIIJI().LIZJ("replyLink", true);
        MultiLinkConfig multiLinkConfig2 = this.LJI;
        if (multiLinkConfig2 != null) {
            multiLinkConfig2.LJII = i2;
            multiLinkConfig2.LJIIJ = i;
        }
        if (multiLinkConfig2 != null) {
            multiLinkConfig2.LJIIIIZZ = replySecToUserId;
        }
        MultiLinkConfig multiLinkConfig3 = this.LJI;
        if (multiLinkConfig3 != null) {
            multiLinkConfig3.LJIIIZ = replyToUserIdString;
        }
        MultiLinkConfig multiLinkConfig4 = this.LJI;
        if (multiLinkConfig4 != null) {
            MultiLinkConfig.LinkSource linkSource = MultiLinkConfig.LinkSource.REPLY;
            Intrinsics.checkNotNullParameter(linkSource, "<set-?>");
            multiLinkConfig4.LIZLLL = linkSource;
        }
        MultiLinkConfig multiLinkConfig5 = this.LJI;
        if (multiLinkConfig5 != null) {
            multiLinkConfig5.LJ = z;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("config ");
        sb.append(this.LJI);
        LinkMonitor.LIZ("PipeLineM", "replyLinkConfig", StringBuilderCache.release(sb), null, null, false, 120);
        HandlerC316140CKr handlerC316140CKrLJJIJ = LJJIJ();
        Message messageObtain = Message.obtain();
        messageObtain.what = 1;
        handlerC316140CKrLJJIJ.sendMessage(messageObtain);
    }

    @Override // X.C0CM1
    public final void LJIIIZ(String source, boolean z, boolean z2, boolean z3, boolean z4) {
        Intrinsics.checkNotNullParameter(source, "source");
        if (z4) {
            ILinkMediaManager iLinkMediaManager = this.LJFF;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("startRtcEngine ");
            sb.append(source);
            iLinkMediaManager.LLF(StringBuilderCache.release(sb), true);
        }
        if (!this.LJFF.LLIIIILZ().LJ && !this.LJFF.LLIIIILZ().LIZJ) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[source] ");
            sb2.append(source);
            sb2.append(" needPushStream ");
            sb2.append(z);
            sb2.append(" isUserVisible ");
            sb2.append(z4);
            sb2.append(" needSubscribeAudio ");
            sb2.append(z2);
            sb2.append(" needSubscribeVideo ");
            sb2.append(z3);
            LinkMonitor.LIZ("PipeLineM", "startRtcEngine", StringBuilderCache.release(sb2), null, null, true, 56);
            MultiLinkConfig multiLinkConfig = this.LJI;
            if (multiLinkConfig != null) {
                CopyOnWriteArraySet<C0CLX> copyOnWriteArraySet = multiLinkConfig.LJIIL;
                boolean z5 = false;
                String second = "";
                if (copyOnWriteArraySet != null) {
                    Iterator<C0CLX> it = copyOnWriteArraySet.iterator();
                    while (it.hasNext()) {
                        Pair<Boolean, String> pairLIZ = it.next().LIZ.LIZ();
                        String second2 = pairLIZ.getSecond();
                        if ((!StringsKt__StringsKt.isBlank(second2)) && second2 != null) {
                            if (pairLIZ.getFirst().booleanValue()) {
                                second = pairLIZ.getSecond();
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("intercept true by ");
                                sb3.append(pairLIZ.getSecond());
                                LinkMonitor.LIZ("PipeLineM", "startRtcEngine", StringBuilderCache.release(sb3), null, null, false, 120);
                                z5 = true;
                            } else {
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("intercept false by ");
                                sb4.append(pairLIZ.getSecond());
                                LinkMonitor.LIZ("PipeLineM", "startRtcEngine", StringBuilderCache.release(sb4), null, null, false, 88);
                            }
                        }
                    }
                    if (z5) {
                        C0CL9 c0cl9LJJIJIIJI = LJJIJIIJI();
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("star rtc engine intercepted by ");
                        sb5.append(second);
                        c0cl9LJJIJIIJI.LIZ(StringBuilderCache.release(sb5));
                        return;
                    }
                }
                if (this.LJFF.LLIIIILZ().LJ) {
                    LinkMonitor.LIZ("PipeLineM", "engine is in start state", null, null, null, false, 124);
                    LJJIJIIJI().LIZ("engine started");
                    return;
                } else {
                    boolean z6 = LinkMonitor.LJII;
                    LinkMonitor.LIZLLL = SystemClock.elapsedRealtime();
                    this.LJFF.LLILZIL(z, z4, z2, z3, source, new C0CLH(this));
                    return;
                }
            }
            return;
        }
        LinkMonitor.LIZ("PipeLineM", "startRtcEngine", "rtc client is started or starting , ignore", null, null, false, 120);
    }
}
