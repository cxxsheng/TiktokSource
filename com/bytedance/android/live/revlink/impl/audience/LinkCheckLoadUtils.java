package com.bytedance.android.live.revlink.impl.audience;

import X.C0AYM;
import X.C0PH7;
import X.C20863616dr;
import X.C20867316eS;
import X.C20870516ey;
import X.C20872616fJ;
import X.C20879516gQ;
import X.C20887316hg;
import X.C20951916s6;
import X.C20964416u7;
import X.C21041917Fu;
import X.C21042017Fv;
import X.C21223317um;
import X.C2482709hO;
import X.C2482809hP;
import X.C283960Axr;
import X.C283990Axu;
import X.C658270Pl8;
import X.C961660b1V;
import X.InterfaceC1638720sdX;
import X.InterfaceC1641590siA;
import X.InterfaceC20879116gM;
import X.InterfaceC20879716gS;
import X.InterfaceC20879816gT;
import X.InterfaceC20880416gZ;
import X.InterfaceC20901816k1;
import X.InterfaceC20938116ps;
import Y.AConsumerS130S0100000_43;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.revlink.impl.pk.service.IPkAudienceLoadService;
import com.bytedance.android.livesdk.link.model.ILinkerCloseContent;
import com.bytedance.android.livesdk.link.model.ILinkerMessage;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerLeaveContentBridge;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.miniapp_api.MicroConstants;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes39.dex */
public final class LinkCheckLoadUtils implements InterfaceC20879716gS {
    public final InterfaceC20901816k1 a;
    public IRoom b;
    public final C20870516ey c;
    public final InterfaceC1641590siA d;
    public final C20879516gQ e;
    public final InterfaceC20879116gM f;
    public final int g;
    public final HashMap<Integer, Integer> h;
    public final HashMap<String, Integer> i;
    public final CompositeDisposable j;
    public final long k;
    public long l;

    /* renamed from: m, reason: collision with root package name */
    public long f6065m;
    public final C283960Axr n;
    public long o;
    public long p;
    public C961660b1V q;

    @Override // X.InterfaceC20879716gS
    public final boolean LIZ(int i) {
        return true;
    }

    /* renamed from: com.bytedance.android.live.revlink.impl.audience.LinkCheckLoadUtils$1, reason: invalid class name */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<InterfaceC1638720sdX, Unit> {
        public AnonymousClass1(Object obj) {
            super(1, obj, LinkCheckLoadUtils.class, "onMessage", "onMessage(Lcom/bytedance/live/kmp/message/KmpImMessage;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1638720sdX interfaceC1638720sdX) {
            invoke2(interfaceC1638720sdX);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(InterfaceC1638720sdX p0) {
            String userIdStr;
            String idString;
            String strLIZ;
            ILinkerCloseContent close;
            Intrinsics.checkNotNullParameter(p0, "p0");
            LinkCheckLoadUtils linkCheckLoadUtils = (LinkCheckLoadUtils) this.receiver;
            linkCheckLoadUtils.getClass();
            if (p0 instanceof ILinkerMessageBridge) {
                ILinkerMessage iLinkerMessage = (ILinkerMessage) ((FlexModel) p0).castTo(ILinkerMessage.class);
                if (((int) C20872616fJ.LIZJ(iLinkerMessage)) == 2) {
                    Intrinsics.checkNotNullParameter(iLinkerMessage, "<this>");
                    if (((int) iLinkerMessage.getScene()) == 1 || ((int) iLinkerMessage.getScene()) == 7 || ((int) iLinkerMessage.getScene()) == 14) {
                        if (linkCheckLoadUtils.f.getClosedChannelOpt() && (close = iLinkerMessage.getClose()) != null && close.getSource() == 1) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("intercept switch_scene close msgScene=");
                            sb.append(iLinkerMessage.getScene());
                            C21223317um.LIZJ(4, "ttlive_pk_audience_load", StringBuilderCache.release(sb), null);
                            linkCheckLoadUtils.q = new C961660b1V((int) iLinkerMessage.getScene(), iLinkerMessage.getLinkerId(), System.currentTimeMillis());
                            return;
                        }
                        linkCheckLoadUtils.f6065m = iLinkerMessage.getLinkerId();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("linker_close msg set closeChannelId=");
                        sb2.append(linkCheckLoadUtils.f6065m);
                        sb2.append(' ');
                        sb2.append(C0AYM.LIZ(iLinkerMessage));
                        sb2.append(' ');
                        ILinkerCloseContent close2 = iLinkerMessage.getClose();
                        if (close2 != null) {
                            strLIZ = C0PH7.LIZ(close2);
                        } else {
                            strLIZ = null;
                        }
                        sb2.append(strLIZ);
                        C21223317um.LJ("ttlive_pk_audience_load", StringBuilderCache.release(sb2), null);
                        return;
                    }
                    return;
                }
                Intrinsics.checkNotNullParameter(iLinkerMessage, "<this>");
                if (((int) iLinkerMessage.getType()) != 7) {
                    return;
                }
                if (((int) iLinkerMessage.getScene()) != 1 && ((int) iLinkerMessage.getScene()) != 7 && ((int) iLinkerMessage.getScene()) != 14) {
                    return;
                }
                ILinkerLeaveContentBridge leave = iLinkerMessage.getLeave();
                if (leave != null) {
                    userIdStr = leave.getUserIdStr();
                } else {
                    userIdStr = null;
                }
                IBaseUser owner = linkCheckLoadUtils.b.getOwner();
                if (owner != null) {
                    idString = owner.getIdString();
                } else {
                    idString = null;
                }
                if (!Intrinsics.areEqual(userIdStr, idString)) {
                    return;
                }
                linkCheckLoadUtils.f6065m = iLinkerMessage.getLinkerId();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("linker_leave msg set closeChannelId=");
                sb3.append(linkCheckLoadUtils.f6065m);
                C21223317um.LJ("ttlive_pk_audience_load", StringBuilderCache.release(sb3), null);
            }
        }
    }

    @Override // X.InterfaceC20879716gS
    public final void LIZIZ(C21042017Fv c21042017Fv) {
        int iIntValue;
        Integer num = this.h.get(Integer.valueOf(c21042017Fv.getVersion()));
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        if (iIntValue > this.g) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("skip check for ");
            sb.append(Integer.valueOf(c21042017Fv.getVersion()));
            sb.append(" countMap=");
            sb.append(this.h);
            C21223317um.LJ("ttlive_pk_audience_load", StringBuilderCache.release(sb), null);
            return;
        }
        String strValueOf = String.valueOf(this.f6065m);
        String channelId = c21042017Fv.getChannelId();
        if (channelId == null) {
            channelId = null;
        }
        if (Intrinsics.areEqual(strValueOf, channelId)) {
            C20951916s6 c20951916s6 = C20951916s6.LIZ;
            c20951916s6.getClass();
            if (((Boolean) C20951916s6.LJFF.getValue(c20951916s6, C20951916s6.LIZIZ[3])).booleanValue()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("skip check for closeChannelId ");
                sb2.append(this.f6065m);
                C21223317um.LJ("ttlive_pk_audience_load", StringBuilderCache.release(sb2), null);
                return;
            }
        }
        this.h.put(Integer.valueOf(c21042017Fv.getVersion()), Integer.valueOf(iIntValue + 1));
        LIZLLL(c21042017Fv);
    }

    public final void LIZLLL(C21042017Fv c21042017Fv) {
        boolean z;
        InterfaceC20879816gT interfaceC20879816gTLLLLLLLLLL;
        long jLongValue;
        IPkAudienceLoadService iPkAudienceLoadServiceW2;
        if (c21042017Fv.getVersion() == 2) {
            z = true;
        } else {
            z = false;
        }
        String str = null;
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("pkSeiBackup roomId:");
            sb.append(this.b.getId());
            sb.append(" channelId:");
            sb.append(c21042017Fv.getChannelId());
            sb.append(" sei:");
            sb.append(C20964416u7.LJIIJ(c21042017Fv));
            C21223317um.LJ("ttlive_pk_audience_load", StringBuilderCache.release(sb), null);
            if (this.f.getPkBackupFirstSeiOpt()) {
                str = c21042017Fv.LIZ;
            }
            InterfaceC20901816k1 interfaceC20901816k1 = this.a;
            if (interfaceC20901816k1 != null && (iPkAudienceLoadServiceW2 = interfaceC20901816k1.w2()) != null) {
                iPkAudienceLoadServiceW2.rz0(str, SeiLoadPkSource.NORMAL_SEI);
                return;
            }
            return;
        }
        if (c21042017Fv.getVersion() != 6) {
            return;
        }
        C20951916s6 c20951916s6 = C20951916s6.LIZ;
        c20951916s6.getClass();
        if (!((Boolean) C20951916s6.LJ.getValue(c20951916s6, C20951916s6.LIZIZ[2])).booleanValue() || c21042017Fv.getChannelId() == null) {
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("multiAnchorSeiBackup roomId:");
        sb2.append(this.b.getId());
        sb2.append(" channelId:");
        sb2.append(c21042017Fv.getChannelId());
        sb2.append(" sei:");
        sb2.append(C20964416u7.LJIIJ(c21042017Fv));
        C21223317um.LJ("ttlive_pk_audience_load", StringBuilderCache.release(sb2), null);
        if (this.f.getMultiBackupFirstSeiOpt()) {
            str = c21042017Fv.LIZ;
        }
        InterfaceC20901816k1 interfaceC20901816k12 = this.a;
        if (interfaceC20901816k12 == null || (interfaceC20879816gTLLLLLLLLLL = interfaceC20901816k12.LLLLLLLLLL()) == null) {
            return;
        }
        Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(c21042017Fv.getChannelId());
        if (longOrNull != null) {
            jLongValue = longOrNull.longValue();
        } else {
            jLongValue = 0;
        }
        interfaceC20879816gTLLLLLLLLLL.Ha(jLongValue, str, false);
    }

    public final void LIZJ(String str) {
        boolean z;
        C21042017Fv c21042017FvLIZ;
        C20870516ey c20870516ey;
        int iIntValue = 0;
        if (str != null && StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "app_data", false, 2, (Object) null)) {
            if (System.currentTimeMillis() - this.k < 1500 && (c20870516ey = this.c) != null && (c20870516ey.LIZJ != null || c20870516ey.LIZLLL != null)) {
                C20887316hg c20887316hg = C20887316hg.LIZ;
                c20887316hg.getClass();
                if (((InterfaceC20880416gZ) C20887316hg.LIZJ.getValue(c20887316hg, C20887316hg.LIZIZ[0])).getDisableJustEnterRoomSeiLoad()) {
                    C21223317um.LIZLLL("ttlive_pk_audience_load", "intercept sei load since just enter revlink room");
                    return;
                }
            }
            int multiInteractMode = ((InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class)).getMultiInteractMode();
            int iKw = ((InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class)).kw();
            if (iKw < 2 && multiInteractMode == 2) {
                z = true;
            } else {
                z = false;
            }
            if (this.f.getSkipCheckOpt()) {
                if (multiInteractMode != 0) {
                    if (!C20863616dr.LIZ(multiInteractMode, 4) && !C20863616dr.LIZ(multiInteractMode, 64)) {
                        if (!C20863616dr.LIZ(multiInteractMode, 32) && !C20863616dr.LIZ(multiInteractMode, 2)) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("skip check mode=");
                            sb.append(multiInteractMode);
                            sb.append(' ');
                            sb.append(iKw);
                            C21223317um.LJ("ttlive_pk_audience_load", StringBuilderCache.release(sb), null);
                            return;
                        }
                        if (!StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "\\\"ver\\\":2,", false, 2, (Object) null) && !StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "\\\"ver\\\":6", false, 2, (Object) null)) {
                            C21223317um.LIZLLL("ttlive_pk_audience_load", "skip check for inAudienceLinkmic ver invalid");
                            return;
                        }
                        if (iKw >= 3) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("skip check mode=");
                            sb2.append(multiInteractMode);
                            sb2.append(" linkAudience=");
                            sb2.append(iKw);
                            C21223317um.LJ("ttlive_pk_audience_load", StringBuilderCache.release(sb2), null);
                            return;
                        }
                    } else {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("skip check for ");
                        sb3.append(multiInteractMode);
                        sb3.append(" already loaded");
                        C21223317um.LJ("ttlive_pk_audience_load", StringBuilderCache.release(sb3), null);
                        return;
                    }
                }
            } else if (multiInteractMode != 0 && !z) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("skip check mode=");
                sb4.append(multiInteractMode);
                sb4.append(' ');
                sb4.append(iKw);
                C21223317um.LJ("ttlive_pk_audience_load", StringBuilderCache.release(sb4), null);
                return;
            }
            if (System.currentTimeMillis() - this.l < 1000) {
                return;
            }
            this.l = System.currentTimeMillis();
            if (this.f.getSeiLoadRefactor()) {
                this.n.getClass();
                JSONObject jSONObjectLIZIZ = C283960Axr.LIZIZ(str);
                if (jSONObjectLIZIZ != null) {
                    this.n.getClass();
                    JSONObject jSONObjectLIZ = C283960Axr.LIZ(jSONObjectLIZIZ);
                    if (jSONObjectLIZ != null && (c21042017FvLIZ = C21041917Fu.LIZ(str, jSONObjectLIZ)) != null) {
                        if (c21042017FvLIZ.getVersion() == 2 || c21042017FvLIZ.getVersion() == 6) {
                            if (Intrinsics.areEqual(String.valueOf(this.f6065m), c21042017FvLIZ.getChannelId())) {
                                StringBuilder sb5 = StringBuilderCache.get();
                                sb5.append("skip check for closeChannelId ");
                                sb5.append(this.f6065m);
                                C21223317um.LJ("ttlive_pk_audience_load", StringBuilderCache.release(sb5), null);
                                return;
                            }
                            if (c21042017FvLIZ.getTimestamp() >= this.o) {
                                if (c21042017FvLIZ.getTimestamp() == c21042017FvLIZ.getTimestamp() && C20867316eS.LIZ(this.p) < PageSessionHandleDelay.DEFAULT) {
                                    return;
                                }
                                this.o = c21042017FvLIZ.getTimestamp();
                                this.p = System.currentTimeMillis();
                            }
                            C961660b1V c961660b1V = this.q;
                            if (c961660b1V != null) {
                                if (c961660b1V.LIZ == 1 && c21042017FvLIZ.getVersion() == 2 && Intrinsics.areEqual(c21042017FvLIZ.getChannelId(), String.valueOf(c961660b1V.LIZIZ)) && C20867316eS.LIZ(c961660b1V.LIZJ) < this.f.getSwitchSceneSkipCheckTime()) {
                                    StringBuilder sb6 = StringBuilderCache.get();
                                    sb6.append("skip check for pkSwitchMulti info=");
                                    sb6.append(c961660b1V);
                                    sb6.append(" sei=");
                                    sb6.append(C20964416u7.LJIIJ(c21042017FvLIZ));
                                    C21223317um.LJ("ttlive_pk_audience_load", StringBuilderCache.release(sb6), null);
                                    return;
                                }
                                if (c961660b1V.LIZ == 7 && c21042017FvLIZ.getVersion() == 6 && Intrinsics.areEqual(c21042017FvLIZ.getChannelId(), String.valueOf(c961660b1V.LIZIZ)) && C20867316eS.LIZ(c961660b1V.LIZJ) < this.f.getSwitchSceneSkipCheckTime()) {
                                    StringBuilder sb7 = StringBuilderCache.get();
                                    sb7.append("skip check for multiSwitchPk info=");
                                    sb7.append(c961660b1V);
                                    sb7.append(" sei=");
                                    sb7.append(C20964416u7.LJIIJ(c21042017FvLIZ));
                                    C21223317um.LJ("ttlive_pk_audience_load", StringBuilderCache.release(sb7), null);
                                    return;
                                }
                            }
                            Integer num = this.i.get(c21042017FvLIZ.getChannelId());
                            if (num != null) {
                                iIntValue = num.intValue();
                            }
                            if (iIntValue >= this.g) {
                                StringBuilder sb8 = StringBuilderCache.get();
                                sb8.append("skip check for channelId=");
                                sb8.append(c21042017FvLIZ.getChannelId());
                                sb8.append(" cnt=");
                                sb8.append(iIntValue);
                                sb8.append(" countMap=");
                                sb8.append(this.i);
                                C21223317um.LJ("ttlive_pk_audience_load", StringBuilderCache.release(sb8), null);
                                return;
                            }
                            this.i.put(c21042017FvLIZ.getChannelId(), Integer.valueOf(iIntValue + 1));
                            LIZLLL(c21042017FvLIZ);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            if (str != null) {
                C20879516gQ c20879516gQ = this.e;
                c20879516gQ.getClass();
                if (str.length() != 0 && StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "app_data", false, 2, (Object) null)) {
                    try {
                        JSONObject jSONObjectLIZ2 = C283990Axu.LIZ(str);
                        if (jSONObjectLIZ2.has("info") && jSONObjectLIZ2.has("source") && Intrinsics.areEqual(jSONObjectLIZ2.optString("source"), "zego")) {
                            Object obj = jSONObjectLIZ2.get("info");
                            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type org.json.JSONObject");
                            jSONObjectLIZ2 = (JSONObject) obj;
                        }
                        if (jSONObjectLIZ2.has("app_data")) {
                            String string = JSONObjectProtectorUtils.getString(jSONObjectLIZ2, "app_data");
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            JSONObject jSONObject = new JSONObject(new Regex("\\\\").replace(string, ""));
                            long jOptLong = jSONObject.optLong("timestamp");
                            if (jOptLong > c20879516gQ.LIZ && jSONObject.has(MicroConstants.Key.VERSION)) {
                                if (c20879516gQ.LIZIZ.LIZ(jSONObject.optInt(MicroConstants.Key.VERSION))) {
                                    c20879516gQ.LIZ = jOptLong;
                                    c20879516gQ.LIZIZ.LIZIZ(C21041917Fu.LIZ(str, jSONObject));
                                }
                            }
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.l.rev.im.pk.ut.rev10", "usei", "java/lang/Throwable", ProfileManager.VERSION);
                        StringBuilder sb9 = StringBuilderCache.get();
                        sb9.append("updateSei catch error ");
                        sb9.append(ExceptionsKt__ExceptionsKt.stackTraceToString(th));
                        C21223317um.LIZJ(4, "RevLinkSeiHelper", StringBuilderCache.release(sb9), null);
                    }
                }
            }
        }
    }

    public LinkCheckLoadUtils(InterfaceC20901816k1 interfaceC20901816k1, IRoom room, C20870516ey c20870516ey, InterfaceC1641590siA interfaceC1641590siA) {
        Observable observableI91;
        Disposable disposableSubscribe;
        Intrinsics.checkNotNullParameter(room, "room");
        this.a = interfaceC20901816k1;
        this.b = room;
        this.c = c20870516ey;
        this.d = interfaceC1641590siA;
        this.e = new C20879516gQ(this);
        C20951916s6 c20951916s6 = C20951916s6.LIZ;
        c20951916s6.getClass();
        InterfaceC20879116gM interfaceC20879116gM = (InterfaceC20879116gM) C20951916s6.LJJIFFI.getValue(c20951916s6, C20951916s6.LIZIZ[23]);
        this.f = interfaceC20879116gM;
        this.g = interfaceC20879116gM.getSeiVerMaxCount();
        this.h = new HashMap<>();
        this.i = new HashMap<>();
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.j = compositeDisposable;
        this.k = System.currentTimeMillis();
        this.n = new C283960Axr();
        if (interfaceC1641590siA != null && (observableI91 = interfaceC1641590siA.i91(C2482809hP.LIZ(C2482709hO.LJFF), false, null)) != null && (disposableSubscribe = observableI91.subscribe(new AConsumerS130S0100000_43((Function1) new AnonymousClass1(this), 749))) != null) {
            DisposableKt.bind(disposableSubscribe, compositeDisposable);
        }
    }
}
