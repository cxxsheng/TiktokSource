package Y;

import X.AbstractC20909216lD;
import X.AbstractC20930516oe;
import X.AnonymousClass1768;
import X.C0AYN;
import X.C1148580fsz;
import X.C1148680ft9;
import X.C17AR;
import X.C17Q7;
import X.C20875916fq;
import X.C20881316gi;
import X.C20886616hZ;
import X.C20887416hh;
import X.C20897916jO;
import X.C20898716jW;
import X.C20899316jc;
import X.C20900016jj;
import X.C20900316jm;
import X.C20903816kL;
import X.C20921316nA;
import X.C20924616nh;
import X.C20926316ny;
import X.C20936016pX;
import X.C20939316q4;
import X.C20949916rm;
import X.C20958016t5;
import X.C20959516tK;
import X.C20982316x0;
import X.C210017170i;
import X.C21062817Nv;
import X.C21223317um;
import X.C658270Pl8;
import X.InterfaceC1162204Zt;
import X.InterfaceC20867216eR;
import X.InterfaceC20886316hW;
import X.InterfaceC20887716hk;
import X.InterfaceC20897816jN;
import X.InterfaceC20900416jn;
import X.InterfaceC20901816k1;
import X.InterfaceC20923716nY;
import X.InterfaceC20945216r1;
import X.InterfaceC20981816wv;
import X.InterfaceC20983216x9;
import X.ViewOnClickListenerC21148017id;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.monitor.LiveTracingMonitorKt;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.live.recharge.exchange.model.AutoExchangeStatus;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revlink.impl.mergepk.pkbase.statemachine.PkStateMachineController;
import com.bytedance.android.live.revlink.impl.pk.dialog.PkReserveSettleBeInviteDialog;
import com.bytedance.android.live.revlink.impl.pk.randompkcheck.RandomPKAttentionFragment;
import com.bytedance.android.live.revlink.impl.pk.utils.AutoMatchSource;
import com.bytedance.android.live.revlink.link.biz.component.MultiMuteManager;
import com.bytedance.android.live.revlink.link.biz.service.RevLinkBizAnchorMultiService;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.revenue.platform.api.core.Uris;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes39.dex */
public class AObjectS44S0110000_43 implements Function1 {
    public final int $t;
    public Object l0;
    public boolean z1;

    public static final Object invoke$0(AObjectS44S0110000_43 aObjectS44S0110000_43, Object obj) {
        return PkReserveSettleBeInviteDialog.onReplyReserveInvite$lambda$12((PkReserveSettleBeInviteDialog) aObjectS44S0110000_43.l0, aObjectS44S0110000_43.z1, (ExtraResponse) obj);
    }

    public static final Object invoke$2(AObjectS44S0110000_43 aObjectS44S0110000_43, Object obj) {
        return RandomPKAttentionFragment.updataAutoConfirm$lambda$13((Function1) aObjectS44S0110000_43.l0, aObjectS44S0110000_43.z1, (ExtraResponse) obj);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            default:
                return null;
        }
    }

    public static final Object invoke$4(AObjectS44S0110000_43 aObjectS44S0110000_43, Object obj) {
        boolean z = aObjectS44S0110000_43.z1;
        ViewOnClickListenerC21148017id viewOnClickListenerC21148017id = (ViewOnClickListenerC21148017id) aObjectS44S0110000_43.l0;
        if (z != C17Q7.LIZ()) {
            viewOnClickListenerC21148017id.a.k.onNext(Unit.INSTANCE);
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$6(AObjectS44S0110000_43 aObjectS44S0110000_43, Object obj) {
        AutoExchangeStatus autoExchangeStatus;
        C21062817Nv c21062817Nv = (C21062817Nv) aObjectS44S0110000_43.l0;
        boolean z = aObjectS44S0110000_43.z1;
        PropertyOwner<Integer> propertyOwner = c21062817Nv.b;
        if (z) {
            autoExchangeStatus = AutoExchangeStatus.Open;
        } else {
            autoExchangeStatus = AutoExchangeStatus.Closed;
        }
        propertyOwner.LIZJ(Integer.valueOf(autoExchangeStatus.getValue()));
        return Unit.INSTANCE;
    }

    public static final Object invoke$1(AObjectS44S0110000_43 aObjectS44S0110000_43, Object obj) {
        C20982316x0 c20982316x0 = (C20982316x0) aObjectS44S0110000_43.l0;
        boolean z = aObjectS44S0110000_43.z1;
        if (c20982316x0.LJI) {
            Iterator it = ((ArrayList) c20982316x0.LIZIZ).iterator();
            while (it.hasNext()) {
                ((InterfaceC20983216x9) it.next()).rf(z, true, AutoMatchSource.MaxWaitTimeOut);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object invoke$5(AObjectS44S0110000_43 aObjectS44S0110000_43, Object obj) {
        Long l;
        InterfaceC20901816k1 interfaceC20901816k1;
        C20898716jW c20898716jWLLJJL;
        Long l2;
        InterfaceC20901816k1 interfaceC20901816k12;
        C20898716jW c20898716jWLLJJL2;
        boolean z = aObjectS44S0110000_43.z1;
        PkStateMachineController pkStateMachineController = (PkStateMachineController) aObjectS44S0110000_43.l0;
        if (z) {
            AbstractC20930516oe abstractC20930516oeLJ = pkStateMachineController.LJ();
            abstractC20930516oeLJ.getClass();
            if ((abstractC20930516oeLJ instanceof C20958016t5) && (l2 = (Long) pkStateMachineController.LJIIIIZZ.e.getValue()) != null && l2.longValue() == 0 && (interfaceC20901816k12 = pkStateMachineController.LIZ) != null && (c20898716jWLLJJL2 = interfaceC20901816k12.LLJJL()) != null) {
                c20898716jWLLJJL2.LIZJ(pkStateMachineController.LIZJ.invoke().intValue(), true);
            }
        } else {
            AbstractC20930516oe abstractC20930516oeLJ2 = pkStateMachineController.LJ();
            abstractC20930516oeLJ2.getClass();
            if ((abstractC20930516oeLJ2 instanceof C20959516tK) && (l = (Long) pkStateMachineController.LJIIIIZZ.e.getValue()) != null && l.longValue() == 0 && (interfaceC20901816k1 = pkStateMachineController.LIZ) != null && (c20898716jWLLJJL = interfaceC20901816k1.LLJJL()) != null) {
                c20898716jWLLJJL.LIZJ(pkStateMachineController.LIZJ.invoke().intValue(), false);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object invoke$3(AObjectS44S0110000_43 aObjectS44S0110000_43, Object obj) {
        String strLIZJ;
        String str;
        C20897916jO c20897916jOYF0;
        String linkAnchorCount;
        MultiMuteManager multiMuteManager = (MultiMuteManager) aObjectS44S0110000_43.l0;
        boolean z = aObjectS44S0110000_43.z1;
        C210017170i c210017170i = (C210017170i) obj;
        Intrinsics.checkNotNullParameter(c210017170i, "<this>");
        C20921316nA c20921316nALJJIL = C20900316jm.LJJIL(multiMuteManager);
        c20921316nALJJIL.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C20900016jj c20900016jjLJIIJJI = c20921316nALJJIL.LJIIJJI();
        String str2 = "";
        if (c20900016jjLJIIJJI == null) {
            strLIZJ = "";
        } else {
            strLIZJ = c20900016jjLJIIJJI.LIZJ();
        }
        linkedHashMap.put("connection_type", strLIZJ);
        InterfaceC20897816jN interfaceC20897816jN = c20921316nALJJIL.LIZLLL;
        if (interfaceC20897816jN != null && (c20897916jOYF0 = interfaceC20897816jN.YF0()) != null && (linkAnchorCount = c20897916jOYF0.getLinkAnchorCount()) != null) {
            str2 = linkAnchorCount;
        }
        linkedHashMap.put("anchor_cnt", str2);
        linkedHashMap.put("action_type", "click");
        linkedHashMap.put("click_content", "close");
        if (((Boolean) AnonymousClass1768.LJJJJJ.getValue(null, AnonymousClass1768.LIZ[45])).booleanValue()) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        linkedHashMap.put("is_mention_again", str);
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
        C20936016pX c20936016pX = new C20936016pX();
        C20903816kL c20903816kLLJFF = c20921316nALJJIL.LJFF();
        if (c20903816kLLJFF != null) {
            c20903816kLLJFF.LJIIL(c20936016pX);
        }
        C20903816kL c20903816kLLJFF2 = c20921316nALJJIL.LJFF();
        if (c20903816kLLJFF2 != null) {
            c20903816kLLJFF2.LIZ(c20936016pX);
        }
        c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_connection_mute_all_window", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            c210017170i.LIZ.invoke();
            multiMuteManager.LJIILIIL(z);
            return Unit.INSTANCE;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public static final Object invoke$7(AObjectS44S0110000_43 aObjectS44S0110000_43, Object obj) {
        long jLIZ;
        IBaseUser user;
        RevLinkBizAnchorMultiService revLinkBizAnchorMultiService = (RevLinkBizAnchorMultiService) aObjectS44S0110000_43.l0;
        boolean z = aObjectS44S0110000_43.z1;
        InterfaceC20900416jn holderScope = (InterfaceC20900416jn) obj;
        Intrinsics.checkNotNullParameter(holderScope, "$this$holderScope");
        int i = 2;
        C20926316ny c20926316nyLIZJ = revLinkBizAnchorMultiService.d.LIZJ(C20900316jm.LJJIIZI(holderScope), null);
        if (c20926316nyLIZJ == null) {
            return null;
        }
        C20949916rm c20949916rm = c20926316nyLIZJ.LJI;
        if (!Intrinsics.areEqual(c20949916rm.LJI.getValue(), Boolean.valueOf(z))) {
            InterfaceC20923716nY interfaceC20923716nY = c20949916rm.LJ;
            if (interfaceC20923716nY != null) {
                String str = c20949916rm.LIZJ;
                if (str == null) {
                    str = "";
                }
                interfaceC20923716nY.LJIIIZ(str, z, "MuteComponent_mute");
            }
            c20949916rm.LJI.setValue(Boolean.valueOf(z));
            C20887416hh c20887416hh = C20887416hh.LIZ;
            c20887416hh.getClass();
            if (((Boolean) C20887416hh.LJIILIIL.getValue(c20887416hh, C20887416hh.LIZIZ[11])).booleanValue()) {
                IAnchorLinkUser guestInfo = c20949916rm.LIZLLL.getGuestInfo(c20949916rm.LIZIZ, null);
                if (guestInfo != null && (user = guestInfo.getUser()) != null) {
                    jLIZ = C0AYN.LIZ(user);
                } else {
                    jLIZ = 0;
                }
                InterfaceC20981816wv interfaceC20981816wvLLZ = c20949916rm.LIZ.LLZ();
                long roomID = c20949916rm.LIZ.getRoomID();
                int scene = c20949916rm.LIZ.getScene();
                String str2 = c20949916rm.LIZIZ;
                long channelID = c20949916rm.LIZ.getChannelID();
                if (z) {
                    i = 1;
                }
                DisposableKt.bind(C17AR.LIZ(interfaceC20981816wvLLZ.LJJIJIIJI(scene, roomID, i, channelID, jLIZ, str2)).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS134S0000000_43(9), 35), new AConsumerS130S0100000_43((Object) new AObjectS134S0000000_43(10), 36)), c20949916rm.LJFF);
            } else if (z) {
                DisposableKt.bind(C17AR.LIZ(c20949916rm.LIZ.LLZ().LIZ(c20949916rm.LIZ.getScene(), c20949916rm.LIZ.getRoomID(), c20949916rm.LIZ.getChannelID(), c20949916rm.LIZIZ)).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS134S0000000_43(11), 37), new AConsumerS130S0100000_43((Object) new AObjectS134S0000000_43(7), 31)), c20949916rm.LJFF);
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$8(AObjectS44S0110000_43 aObjectS44S0110000_43, Object obj) {
        C20924616nh c20924616nhA;
        String str;
        InterfaceC20887716hk interfaceC20887716hkO;
        C20899316jc c20899316jcA0;
        int i;
        InterfaceC20887716hk interfaceC20887716hkO2;
        C20875916fq c20875916fqJ2;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtCl1;
        C20939316q4 c20939316q4X1;
        String str2;
        Object objCreateFailure;
        InterfaceC20945216r1 interfaceC20945216r1LLFII;
        InterfaceC20887716hk interfaceC20887716hkO3;
        boolean z = aObjectS44S0110000_43.z1;
        C20886616hZ c20886616hZ = (C20886616hZ) aObjectS44S0110000_43.l0;
        if (!z) {
            return Unit.INSTANCE;
        }
        String sei = c20886616hZ.LJFF.toString();
        c20886616hZ.LJFF.clear();
        if (c20886616hZ.LJII > 0) {
            c20886616hZ.LJI |= 8;
        }
        if (!((InterfaceC20886316hW) C658270Pl8.LIZ(InterfaceC20886316hW.class)).isPlaying()) {
            c20886616hZ.LJI |= 16;
        }
        if (!((InterfaceC20886316hW) C658270Pl8.LIZ(InterfaceC20886316hW.class)).getPlayPrepared()) {
            c20886616hZ.LJI |= 32;
        }
        if (!((InterfaceC20886316hW) C658270Pl8.LIZ(InterfaceC20886316hW.class)).getHasFirstFrame()) {
            c20886616hZ.LJI |= 64;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reportForSeiTimeout multi=");
        sb.append(c20886616hZ.LIZIZ);
        sb.append(" errorCode=");
        sb.append(c20886616hZ.LJI);
        sb.append(" sei=");
        sb.append(sei);
        C21223317um.LIZJ(4, "ttlive_anchor_link_audience", StringBuilderCache.release(sb), null);
        String str3 = "";
        if (c20886616hZ.LIZIZ) {
            InterfaceC20901816k1 interfaceC20901816k1 = c20886616hZ.LIZ;
            if (interfaceC20901816k1 != null && (c20939316q4X1 = interfaceC20901816k1.x1()) != null) {
                int i2 = c20886616hZ.LJI;
                Intrinsics.checkNotNullParameter(sei, "sei");
                JSONObject jSONObject = new JSONObject();
                C20881316gi.LIZLLL(jSONObject, "business_api_name", "live_pk_audience_sei_timeout");
                C20881316gi.LIZLLL(jSONObject, "sei", sei);
                C20881316gi.LIZLLL(jSONObject, "player_is_playing", String.valueOf(((InterfaceC20886316hW) C658270Pl8.LIZ(InterfaceC20886316hW.class)).isPlaying()));
                C20881316gi.LIZLLL(jSONObject, "player_has_first_frame", String.valueOf(((InterfaceC20886316hW) C658270Pl8.LIZ(InterfaceC20886316hW.class)).getHasFirstFrame()));
                C20881316gi.LIZLLL(jSONObject, "player_play_prepared", String.valueOf(((InterfaceC20886316hW) C658270Pl8.LIZ(InterfaceC20886316hW.class)).getPlayPrepared()));
                String strDn0 = ((InterfaceC20886316hW) C658270Pl8.LIZ(InterfaceC20886316hW.class)).Dn0();
                if (strDn0 == null) {
                    str2 = "";
                } else {
                    str2 = strDn0;
                }
                C20881316gi.LIZLLL(jSONObject, "stream_cdn_play_url", str2);
                c20939316q4X1.LJ(jSONObject);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("live_pk_audience_sei_timeout: ");
                sb2.append(jSONObject);
                C21223317um.LIZJ(4, "ttlive_anchor_link_audience", StringBuilderCache.release(sb2), null);
                InterfaceC20901816k1 interfaceC20901816k12 = c20939316q4X1.d;
                if (interfaceC20901816k12 == null || (interfaceC20887716hkO3 = interfaceC20901816k12.O()) == null || !interfaceC20887716hkO3.ka()) {
                    HashMap map = new HashMap();
                    map.put("business_api_name", "live_pk_audience_sei_timeout");
                    map.put("android_event_key", "live_pk_audience_sei_timeout");
                    if (strDn0 != null) {
                        try {
                            String path = Uris.INSTANCE.parse(strDn0).getPath();
                            if (path == null) {
                                path = "";
                            }
                            map.put("server_api_name", path);
                            objCreateFailure = Unit.INSTANCE;
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.a.l.rev.im.mul1.ut.mul72", "moaudseitim2", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        Result.m1865boximpl(objCreateFailure);
                    }
                    InterfaceC20901816k1 interfaceC20901816k13 = c20939316q4X1.d;
                    if (interfaceC20901816k13 != null && (interfaceC20945216r1LLFII = interfaceC20901816k13.LLFII()) != null) {
                        interfaceC20945216r1LLFII.LJ("ttlive_pk_business_api_call", LiveTracingMonitorKt.EventModule.MULTI_LINKER, i2, "", map, jSONObject);
                    }
                }
            }
        } else {
            InterfaceC20901816k1 interfaceC20901816k14 = c20886616hZ.LIZ;
            if (interfaceC20901816k14 != null && (c20924616nhA = interfaceC20901816k14.A()) != null) {
                int i3 = c20886616hZ.LJI;
                Intrinsics.checkNotNullParameter(sei, "sei");
                JSONObject jSONObject2 = new JSONObject();
                C20881316gi.LIZLLL(jSONObject2, "business_api_name", "live_pk_audience_sei_timeout");
                C20881316gi.LIZLLL(jSONObject2, "sei", sei);
                C20881316gi.LIZLLL(jSONObject2, "player_is_playing", String.valueOf(((InterfaceC20886316hW) C658270Pl8.LIZ(InterfaceC20886316hW.class)).isPlaying()));
                C20881316gi.LIZLLL(jSONObject2, "player_has_first_frame", String.valueOf(((InterfaceC20886316hW) C658270Pl8.LIZ(InterfaceC20886316hW.class)).getHasFirstFrame()));
                C20881316gi.LIZLLL(jSONObject2, "player_play_prepared", String.valueOf(((InterfaceC20886316hW) C658270Pl8.LIZ(InterfaceC20886316hW.class)).getPlayPrepared()));
                String strDn02 = ((InterfaceC20886316hW) C658270Pl8.LIZ(InterfaceC20886316hW.class)).Dn0();
                if (strDn02 == null) {
                    str = "";
                } else {
                    str = strDn02;
                }
                C20881316gi.LIZLLL(jSONObject2, "stream_cdn_play_url", str);
                InterfaceC20901816k1 interfaceC20901816k15 = c20924616nhA.c;
                if (interfaceC20901816k15 != null && (interfaceC20887716hkO = interfaceC20901816k15.O()) != null && interfaceC20887716hkO.ka()) {
                    c20924616nhA.LIZ(jSONObject2);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("live_pk_audience_sei_timeout: code=");
                    sb3.append(i3);
                    sb3.append(" extra=");
                    sb3.append(jSONObject2);
                    C21223317um.LJ("ttlive_pk_monitor", StringBuilderCache.release(sb3), null);
                } else {
                    C20924616nh.LJIJJLI(c20924616nhA, "live_pk_audience_sei_timeout", jSONObject2, i3, null, new AObjectS27S1000000_43(strDn02, 13), 8);
                }
            }
        }
        InterfaceC20901816k1 interfaceC20901816k16 = c20886616hZ.LIZ;
        if (interfaceC20901816k16 != null && (c20899316jcA0 = interfaceC20901816k16.a0()) != null) {
            int i4 = c20886616hZ.LJI;
            if (c20886616hZ.LIZIZ) {
                i = 7;
            } else {
                i = 1;
            }
            InterfaceC20901816k1 interfaceC20901816k17 = c20886616hZ.LIZ;
            if (interfaceC20901816k17 != null && (c20875916fqJ2 = interfaceC20901816k17.j2()) != null && (interfaceC1162204ZtCl1 = c20875916fqJ2.cl1()) != null && interfaceC1162204ZtCl1.getValue().booleanValue()) {
                str3 = "background";
            } else {
                InterfaceC20901816k1 interfaceC20901816k18 = c20886616hZ.LIZ;
                if (interfaceC20901816k18 != null && (interfaceC20887716hkO2 = interfaceC20901816k18.O()) != null && interfaceC20887716hkO2.ka()) {
                    str3 = "live_background";
                }
            }
            C20899316jc.LJI(c20899316jcA0, "live_pk_audience_sei_timeout", i4, null, i, 0, str3, null, null, 212);
        }
        c20886616hZ.LJ = false;
        return Unit.INSTANCE;
    }

    public AObjectS44S0110000_43(Object obj, boolean z, int i) {
        this.$t = i;
        this.l0 = obj;
        this.z1 = z;
    }

    public AObjectS44S0110000_43(MultiMuteManager multiMuteManager, boolean z, AbstractC20909216lD abstractC20909216lD, int i) {
        this.$t = i;
        this.l0 = multiMuteManager;
        this.z1 = z;
    }
}
