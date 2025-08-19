package X;

import Y.AObjectS134S0000000_43;
import Y.AObjectS204S0200000_43;
import Y.AObjectS332S0100000_43;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.revlink.impl.model.BizType;
import com.bytedance.android.live.revlink.impl.multianchor.connect.AnchorRtcConnectManager;
import com.bytedance.android.live.revlink.impl.multianchor.connect.UnexpectedFrameMonitor;
import com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService;
import com.bytedance.android.live.revlink.link.streaminteract.RevLinkStreamInteractScope;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import com.bytedance.android.livesdk.link.model.IBattleConfigSetting;
import com.bytedance.android.livesdk.link.model.IBattleRivalTag;
import com.bytedance.android.livesdk.link.model.IBattleShellConfig;
import com.bytedance.android.livesdk.link.model.IClientAttachedInfo;
import com.bytedance.android.livesdk.link.model.IMultiLiveCoreInfo;
import com.bytedance.android.livesdk.link.model.ISpecifyGiftConfig;
import com.bytedance.android.livesdk.link.model.ISwitchSceneData;
import com.bytedance.android.livesdk.link.model.IVoteSetting;
import com.bytedance.android.livesdk.link.model.api.IPkLinkUserInfo;
import com.bytedance.android.livesdk.link.model.bridge.IMultiRtcInfoBridge;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.revenue.platform.api.serialize.Json;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.16qS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20941716qS extends C1627510sLS implements IPKLinkBizDataService, InterfaceC20894716is, InterfaceC210069172i, InterfaceC20873516fS, InterfaceC20944316qs {
    public final IRoom b;
    public final InterfaceC20901816k1 c;
    public final InterfaceC20944316qs d;
    public final InterfaceC1487320ohL e;
    public final C20941916qU f;
    public String g;
    public Pair<Integer, Integer> h;
    public List<Pair<Integer, Integer>> i;
    public final C17G4 j;

    @Override // X.InterfaceC20944316qs
    public final InterfaceC20897816jN DN0() {
        return this.d.DN0();
    }

    @Override // X.InterfaceC20944316qs
    public final InterfaceC20961816th Ej() {
        return this.d.Ej();
    }

    @Override // X.InterfaceC20944316qs
    public final void Fg(int i, Function0<Unit> function0, boolean z, String reqSrc, boolean z2) {
        Intrinsics.checkNotNullParameter(reqSrc, "reqSrc");
        this.d.Fg(i, function0, z, reqSrc, z2);
    }

    @Override // X.InterfaceC20944316qs
    public final void Fo0(C20906116ki c20906116ki) {
        this.d.Fo0(c20906116ki);
    }

    @Override // com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService
    public final void Fz() {
    }

    @Override // X.InterfaceC20944316qs
    public final Function0<RevLinkStreamInteractScope> Hk1() {
        return this.d.Hk1();
    }

    @Override // X.InterfaceC20944316qs
    public final InterfaceC20941316qO LJJLJLI() {
        return this.d.LJJLJLI();
    }

    @Override // X.InterfaceC20944316qs
    public final C20906116ki LJLLLL() {
        return this.d.LJLLLL();
    }

    @Override // X.InterfaceC20944316qs
    public final InterfaceC20888916hw LLJJIJIL() {
        return this.d.LLJJIJIL();
    }

    @Override // X.InterfaceC20894716is
    public final IMultiLiveCoreInfo LLLLLLIL() {
        return null;
    }

    @Override // X.InterfaceC20944316qs
    public final C20941616qR Lp0() {
        return this.d.Lp0();
    }

    @Override // com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService
    public final void OK0() {
    }

    @Override // X.InterfaceC20944316qs
    public final C20937516pm PY() {
        return this.d.PY();
    }

    @Override // X.InterfaceC20894716is
    public final void S81(AbstractC20894516iq source) {
        Intrinsics.checkNotNullParameter(source, "source");
    }

    @Override // X.InterfaceC20944316qs
    public final UnexpectedFrameMonitor T00() {
        return this.d.T00();
    }

    @Override // X.InterfaceC20894716is
    public final IMultiRtcInfoBridge T2() {
        return null;
    }

    @Override // X.InterfaceC20944316qs
    public final InterfaceC20948216rV TA0() {
        return this.d.TA0();
    }

    @Override // X.InterfaceC20944316qs
    public final InterfaceC20941316qO Xv() {
        return this.d.Xv();
    }

    @Override // X.InterfaceC20944316qs
    public final void YU0(InterfaceC20948216rV interfaceC20948216rV) {
        this.d.YU0(interfaceC20948216rV);
    }

    @Override // X.InterfaceC20944316qs
    public final C20876516fw aR() {
        return this.d.aR();
    }

    @Override // X.InterfaceC20944316qs
    public final InterfaceC20896516jA getLinkInternalDataSet() {
        return this.d.getLinkInternalDataSet();
    }

    @Override // com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService
    public final long getLinkStartTime() {
        return 0L;
    }

    @Override // X.InterfaceC20944316qs
    public final IRoom getMRoom() {
        return this.d.getMRoom();
    }

    @Override // X.InterfaceC20944316qs
    public final InterfaceC20920216mz h71() {
        return this.d.h71();
    }

    @Override // X.InterfaceC20944316qs
    public final C20942616qb j81() {
        return this.d.j81();
    }

    @Override // X.InterfaceC20944316qs
    public final AnchorRtcConnectManager kp0() {
        return this.d.kp0();
    }

    @Override // X.InterfaceC20944316qs
    public final void nu0(C20941616qR c20941616qR) {
        this.d.nu0(c20941616qR);
    }

    @Override // X.InterfaceC20944316qs
    public final C20955016sb r50() {
        return this.d.r50();
    }

    @Override // X.InterfaceC20944316qs
    public final C20943216qh sn() {
        return this.d.sn();
    }

    @Override // com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService
    public final void wU(C20914216m1 c20914216m1) {
    }

    @Override // X.InterfaceC20944316qs
    /* renamed from: zf, reason: collision with other method in class */
    public final MutableLiveData<AbstractC20947716rQ> mo23zf() {
        return this.d.mo23zf();
    }

    @Override // X.InterfaceC20873516fS
    public final InterfaceC20901816k1 getLinkInstanceService() {
        return this.c;
    }

    @Override // X.InterfaceC20894716is
    public final AbstractC20894516iq nD0() {
        return C20907016kr.LIZJ;
    }

    @Override // X.InterfaceC210069172i
    public final InterfaceC20961816th B9() {
        return Ej();
    }

    @Override // X.InterfaceC210069172i
    public final InterfaceC20941316qO getLinkUserCenter() {
        return LJJLJLI();
    }

    @Override // com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService
    public final boolean jb0() {
        return sn().LJJIIZI;
    }

    @Override // com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService
    public final void ks() {
        sn().LJJIIZI = true;
    }

    @Override // com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService
    public final C20941016qL Bo0() {
        C20941916qU c20941916qU = this.f;
        if (c20941916qU != null) {
            return c20941916qU.d.c;
        }
        return null;
    }

    @Override // com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService
    public final IVoteSetting Cb() {
        return Zk1().Cb();
    }

    @Override // com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService
    public final boolean FF() {
        return Zk1().S3();
    }

    @Override // com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService
    public final IRoom K9() {
        return Zk1().K9();
    }

    @Override // com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService
    public final boolean VE0() {
        return Zk1().U3();
    }

    @Override // com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService
    public final String VQ0() {
        return Zk1().getGameAppId();
    }

    @Override // com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService
    public final int WH0() {
        return Zk1().getInviteType();
    }

    @Override // com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService
    public final int Z2() {
        return Zk1().Z2();
    }

    public final InterfaceC20944516qu Zk1() {
        C20941616qR c20941616qRLp0 = Lp0();
        if (c20941616qRLp0 == null) {
            return sn();
        }
        return c20941616qRLp0;
    }

    @Override // com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService
    public final boolean g11() {
        return Zk1().c4();
    }

    @Override // com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService
    public final IBattleConfigSetting getBattleConfigSetting() {
        return Zk1().getBattleConfigSetting();
    }

    @Override // com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService
    public final C20916416mN getVoteSetting() {
        return Zk1().a4();
    }

    @Override // com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService
    public final boolean it0() {
        return Zk1().T3();
    }

    @Override // com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService
    public final boolean jD() {
        return Zk1().V3();
    }

    @Override // com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService
    public final ArrayList<IBattleRivalTag> ll() {
        return Zk1().b4();
    }

    @Override // com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService
    public final boolean m6() {
        return Zk1().X3();
    }

    @Override // X.InterfaceC20894716is
    public final String na1() {
        return Zk1().LIZ();
    }

    @Override // X.InterfaceC20894716is
    public final long q2() {
        return Zk1().getChannelID();
    }

    @Override // com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService
    public final String sf1() {
        return C20904016kN.LIZ(Zk1().getMatchType());
    }

    @Override // X.InterfaceC20894716is
    public final String y30() {
        String strW3 = Zk1().W3();
        if (strW3 == null) {
            return "";
        }
        return strW3;
    }

    @Override // com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService
    public final C20944816qx A71() {
        return new C20944816qx(Zk1().getLinkerContentMap(), Zk1().getInviterWithAudience(), Zk1().getInviteeWithAudience());
    }

    @Override // com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService
    public final C20881816gn Bf() {
        InterfaceC20944516qu interfaceC20944516quZk1 = Zk1();
        return new C20881816gn(interfaceC20944516quZk1.getMatchType(), interfaceC20944516quZk1.getInviteType(), interfaceC20944516quZk1.getDuration(), interfaceC20944516quZk1.getTheme(), "");
    }

    @Override // com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService
    public final IBattleShellConfig Fe0() {
        IBattleConfigSetting battleConfigSetting = Zk1().getBattleConfigSetting();
        if (battleConfigSetting != null) {
            return battleConfigSetting.getShellConfig();
        }
        return null;
    }

    @Override // com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService
    public final void a7() {
        sn().LJJIII = null;
        sn().LJJIIJ = 0;
        sn().LJJIIJZLJL = null;
    }

    @Override // X.InterfaceC20944316qs
    public final boolean dx() {
        C210137174y c210137174yNj = ((InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class)).nj();
        if (c210137174yNj == null || c210137174yNj.LJIILLIIL() <= 0) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC210069172i
    public final List<IAnchorLinkUser> eB0() {
        List<IAnchorLinkUser> onlineUserList;
        InterfaceC20941316qO interfaceC20941316qOLJJLJLI = LJJLJLI();
        if (interfaceC20941316qOLJJLJLI == null || (onlineUserList = interfaceC20941316qOLJJLJLI.getOnlineUserList()) == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return onlineUserList;
    }

    @Override // com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService
    public final String getFlexActivityId() {
        String activityId;
        IBattleConfigSetting battleConfigSetting = Zk1().getBattleConfigSetting();
        if (battleConfigSetting == null || (activityId = battleConfigSetting.getActivityId()) == null) {
            return "";
        }
        return activityId;
    }

    @Override // com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService
    public final ISpecifyGiftConfig getSpecifyGiftConfig() {
        IBattleConfigSetting battleConfigSetting = Zk1().getBattleConfigSetting();
        if (battleConfigSetting != null) {
            return battleConfigSetting.getSpecifyGiftConfig();
        }
        return null;
    }

    @Override // com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService
    public final boolean dh1() {
        if (Zk1().getMatchType() != 1 && Zk1().getInviteType() != 13) {
            return Zk1().Y3();
        }
        return false;
    }

    @Override // com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService
    public final C20946116rA oX0() {
        C20941916qU c20941916qU = this.f;
        if (c20941916qU != null) {
            boolean z = c20941916qU.d.c.LIZIZ;
            boolean z2 = c20941916qU.sn().LJIIL;
            int i = c20941916qU.sn().LJIILIIL;
            c20941916qU.sn().getClass();
            c20941916qU.sn().getClass();
            return new C20946116rA(z, i, z2, false, false);
        }
        return null;
    }

    @Override // com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService
    public final void GD0() {
        C17G4 c17g4;
        InterfaceC20946216rB interfaceC20946216rBNI;
        InterfaceC20946016r9 interfaceC20946016r9LJIILLIIL;
        if (C20997916zW.LIZ(C21000516zw.LIZ.LIZIZ()) && (c17g4 = this.j) != null && (interfaceC20946216rBNI = c17g4.NI()) != null) {
            C630860Oi1 c630860Oi1LJII = interfaceC20946216rBNI.LJII();
            if (c630860Oi1LJII != null && (interfaceC20946016r9LJIILLIIL = c630860Oi1LJII.LJIILLIIL()) != null) {
                this.h = new Pair<>(Integer.valueOf(interfaceC20946016r9LJIILLIIL.LLLIIIL()), Integer.valueOf(interfaceC20946016r9LJIILLIIL.LLIILII()));
            }
            interfaceC20946216rBNI.LJFF(new AbstractC643800P6x() { // from class: X.16r8
                @Override // X.AbstractC643800P6x
                public void LIZIZ(int i, int i2, List<Pair<Integer, Integer>> list) {
                    this.b.i = list;
                }
            });
        }
    }

    @Override // com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService
    public final void Nk() {
        Pair<Integer, Integer> pair;
        C17G4 c17g4;
        InterfaceC20946216rB interfaceC20946216rBNI;
        C630860Oi1 c630860Oi1LJII;
        InterfaceC20946016r9 interfaceC20946016r9LJIILLIIL;
        if (C20997916zW.LIZ(C21000516zw.LIZ.LIZIZ()) && (pair = this.h) != null && (c17g4 = this.j) != null && (interfaceC20946216rBNI = c17g4.NI()) != null && (c630860Oi1LJII = interfaceC20946216rBNI.LJII()) != null && (interfaceC20946016r9LJIILLIIL = c630860Oi1LJII.LJIILLIIL()) != null) {
            interfaceC20946016r9LJIILLIIL.LLFZ(pair.getFirst().intValue());
            interfaceC20946016r9LJIILLIIL.LJLJJL(pair.getSecond().intValue());
            this.h = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService
    public final AbstractC20947716rQ zf() {
        MutableLiveData mutableLiveDataCg;
        AbstractC20956016sl abstractC20956016sl;
        InterfaceC20920216mz interfaceC20920216mzH71 = h71();
        if (interfaceC20920216mzH71 != null && (mutableLiveDataCg = interfaceC20920216mzH71.Cg()) != null && (abstractC20956016sl = (AbstractC20956016sl) mutableLiveDataCg.getValue()) != null) {
            if (abstractC20956016sl.LIZJ == BizType.PK.ordinal() && abstractC20956016sl.LIZJ == BizType.AnchorLink.ordinal()) {
                if (abstractC20956016sl instanceof C20956216sn) {
                    return C20947616rP.LIZIZ;
                }
                if (abstractC20956016sl instanceof C20950516rs) {
                    return C20947916rS.LIZIZ;
                }
                if (abstractC20956016sl instanceof C20950616rt) {
                    return C20947816rR.LIZIZ;
                }
                if (abstractC20956016sl instanceof C20951016rx) {
                    return C20948016rT.LIZIZ;
                }
                return C20947616rP.LIZIZ;
            }
            return C20947616rP.LIZIZ;
        }
        return C20947616rP.LIZIZ;
    }

    @Override // com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService
    public final C20924716ni Vv() {
        String strLIZ;
        C20956516sq c20956516sq = C20956516sq.LIZ;
        c20956516sq.getClass();
        boolean zBooleanValue = ((Boolean) C20956516sq.LJIIJJI.getValue(c20956516sq, C20956516sq.LIZIZ[9])).booleanValue();
        long id = 0;
        if (zBooleanValue && Lp0() != null) {
            InterfaceC20901816k1 interfaceC20901816k1 = this.c;
            AObjectS332S0100000_43 aObjectS332S0100000_43 = new AObjectS332S0100000_43(this, 470);
            Intrinsics.checkNotNullParameter(interfaceC20901816k1, "<this>");
            IPkLinkUserInfo iPkLinkUserInfo = (IPkLinkUserInfo) aObjectS332S0100000_43.invoke(new C20892216iT(interfaceC20901816k1));
            if (iPkLinkUserInfo != null) {
                IBaseUser user = iPkLinkUserInfo.getUser();
                if (user != null) {
                    id = C0AYN.LIZ(user);
                }
                IBaseUser user2 = iPkLinkUserInfo.getUser();
                if (user2 != null) {
                    strLIZ = C1639270seQ.LIZ(user2);
                } else {
                    strLIZ = null;
                }
                return new C20924716ni(id, strLIZ, iPkLinkUserInfo.getUser(), Zk1().K9(), Zk1().LLLFF(), Zk1().Z3());
            }
        }
        InterfaceC20944516qu interfaceC20944516quZk1 = Zk1();
        IRoom iRoomK9 = interfaceC20944516quZk1.K9();
        if (iRoomK9 != null) {
            id = iRoomK9.getId();
        }
        return new C20924716ni(id, interfaceC20944516quZk1.LJJJJZ(), interfaceC20944516quZk1.R3(), interfaceC20944516quZk1.K9(), interfaceC20944516quZk1.LLLFF(), interfaceC20944516quZk1.Z3());
    }

    @Override // com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService
    public final void gk1(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.g = str;
    }

    @Override // com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService
    public final void sS(boolean z) {
        sn().LJJIJ = z;
    }

    @Override // com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService
    public final C20925416np QA0(ISwitchSceneData switchSceneData) {
        Intrinsics.checkNotNullParameter(switchSceneData, "switchSceneData");
        long channelID = Zk1().getChannelID();
        int matchType = Zk1().getMatchType();
        String strLIZ = Zk1().LIZ();
        String strW3 = Zk1().W3();
        String str = "";
        if (strW3 == null) {
            strW3 = "";
        }
        int inviteType = Zk1().getInviteType();
        String strSf1 = sf1();
        String rtcInfo = Zk1().getRtcInfo();
        if (rtcInfo != null) {
            str = rtcInfo;
        }
        return new C20925416np(channelID, matchType, strLIZ, strW3, inviteType, strSf1, str, switchSceneData, dh1(), C20900316jm.LJJLIIIJJI(this).LJIIIIZZ(), Zk1().V3(), null);
    }

    @Override // com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService
    public final Map<String, String> h1(String str) {
        boolean z;
        Object obj;
        Object obj2;
        String str2;
        InterfaceC20887716hk interfaceC20887716hkLJJIFFI = C20900316jm.LJJIFFI(this);
        if (interfaceC20887716hkLJJIFFI != null) {
            if (!C20863616dr.LIZ(interfaceC20887716hkLJJIFFI.LIZJ(), 4)) {
                return new LinkedHashMap();
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (this.g.length() > 0) {
                z = true;
            } else {
                z = false;
            }
            String str3 = ProfileManager.VERSION;
            if (!z) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            linkedHashMap.put("if_follow_guide", obj);
            if (!Intrinsics.areEqual(C20900316jm.LJJLIIIJJI(this).LIZ(), C20931116ok.LIZIZ)) {
                obj2 = "0";
            } else {
                obj2 = ProfileManager.VERSION;
            }
            linkedHashMap.put("if_in_punish", obj2);
            linkedHashMap.put("from_user_id", String.valueOf(C20933016p3.LIZLLL()));
            if (C20900316jm.LJJLIIIJLJLI(this).LIZIZ()) {
                str2 = "anchor";
            } else {
                str2 = "user";
            }
            linkedHashMap.put("from_user_type", str2);
            linkedHashMap.put("to_user_type", "anchor");
            if (!C20900316jm.LJJLIIIJLJLI(this).LIZIZ() || !Intrinsics.areEqual(str, sn().LJIILLIIL)) {
                str3 = "0";
            }
            linkedHashMap.put("if_anchor_to_another_anchor", str3);
            return linkedHashMap;
        }
        return new LinkedHashMap();
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0069 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0070 A[RETURN] */
    @Override // com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String A30(java.lang.String r8, java.lang.String r9) {
        /*
            r7 = this;
            X.16qu r0 = r7.Zk1()
            java.util.List r5 = r0.getCannotPkAnchorIds()
            java.lang.String r6 = ""
            if (r5 != 0) goto Ld
            return r6
        Ld:
            java.lang.Class<X.17PT> r0 = X.C17PT.class
            X.0P7M r0 = X.C658270Pl8.LIZ(r0)
            X.17PT r0 = (X.C17PT) r0
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r0.getCurrentUser()
            if (r0 == 0) goto L21
            java.lang.String r4 = r0.getIdString()
            if (r4 != 0) goto L22
        L21:
            r4 = r6
        L22:
            if (r8 == 0) goto L4a
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r4)
            if (r0 == 0) goto L4a
            r0 = 1
        L2b:
            java.lang.String r3 = "both_limit"
            java.lang.String r2 = "inviter_limit"
            java.lang.String r1 = "invitee_limit"
            if (r0 == 0) goto L4c
            boolean r0 = r5.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto L71
            boolean r0 = r5.contains(r4)
            if (r0 == 0) goto L6a
            if (r9 == 0) goto L6a
            boolean r0 = r5.contains(r9)
            if (r0 == 0) goto L6a
            return r3
        L4a:
            r0 = 0
            goto L2b
        L4c:
            boolean r0 = r5.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto L71
            boolean r0 = r5.contains(r4)
            if (r0 == 0) goto L63
            if (r8 == 0) goto L63
            boolean r0 = r5.contains(r8)
            if (r0 == 0) goto L63
            return r3
        L63:
            boolean r0 = r5.contains(r4)
            if (r0 == 0) goto L70
        L69:
            return r2
        L6a:
            boolean r0 = r5.contains(r4)
            if (r0 == 0) goto L69
        L70:
            return r1
        L71:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20941716qS.A30(java.lang.String, java.lang.String):java.lang.String");
    }

    public C20941716qS(IRoom room, InterfaceC20901816k1 linkInstanceService, C20925116nm layoutOutStrategyContext, InterfaceC1487320ohL interfaceC1487320ohL, C20941916qU c20941916qU) {
        C17G4 roomContext;
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(linkInstanceService, "linkInstanceService");
        Intrinsics.checkNotNullParameter(layoutOutStrategyContext, "layoutOutStrategyContext");
        this.b = room;
        this.c = linkInstanceService;
        this.d = layoutOutStrategyContext;
        this.e = interfaceC1487320ohL;
        this.f = c20941916qU;
        this.g = "";
        if (interfaceC1487320ohL != null) {
            roomContext = interfaceC1487320ohL.getRoomContext();
        } else {
            roomContext = null;
        }
        this.j = roomContext;
    }

    @Override // com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService
    public final void mK(IRoom iRoom, long j, String str, String str2, int i, int i2, C20940916qK c20940916qK) {
        v61(iRoom, j, str, str2, i, i2, c20940916qK, null, null);
    }

    @Override // X.InterfaceC210069172i
    public final void cz(long j, String str, String str2, int i, String signExtra, String battleConfigSetting, C172L jsbInvitePkCallback) {
        int iLJII = i;
        Intrinsics.checkNotNullParameter(signExtra, "signExtra");
        Intrinsics.checkNotNullParameter(battleConfigSetting, "battleConfigSetting");
        Intrinsics.checkNotNullParameter(jsbInvitePkCallback, "jsbInvitePkCallback");
        YU0(jsbInvitePkCallback);
        int iLIZ = getLinkInstanceService().LLJJJJ().LIZ();
        if (iLIZ == 0 || (iLIZ == 2 && !dx())) {
            if (C20900316jm.LJJLIIIIJ(this).LJIJ()) {
                C21198317qk.LIZ(R.string.__res_0x7f11b104, 0);
                InterfaceC20948216rV interfaceC20948216rVTA0 = TA0();
                if (interfaceC20948216rVTA0 != null) {
                    interfaceC20948216rVTA0.LIZIZ();
                    return;
                }
                return;
            }
            IBattleConfigSetting iBattleConfigSetting = (IBattleConfigSetting) GsonProtectorUtils.fromJson(Json.getGson(), battleConfigSetting, TypesJVMKt.getJavaType(Reflection.typeOf(IBattleConfigSetting.class)));
            if (iLJII <= 0) {
                iLJII = AnonymousClass1768.LJII();
            }
            mK(null, j, str2, str, 0, 2, new C20940916qK(null, null, iLJII, null, 0, iBattleConfigSetting, null, 0, 0L, C20939916qA.LIZIZ(C20900316jm.LJIILIIL(this), C20932316ow.LIZJ, null, null, null, null, null, 124), null, null, 7099));
            return;
        }
        C21198317qk.LIZ(R.string.__res_0x7f11b012, 0);
        InterfaceC20948216rV interfaceC20948216rVTA02 = TA0();
        if (interfaceC20948216rVTA02 == null) {
            return;
        }
        interfaceC20948216rVTA02.LIZIZ();
    }

    @Override // com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService
    public final Disposable v61(IRoom iRoom, long j, String str, String str2, int i, int i2, C20940916qK c20940916qK, AObjectS134S0000000_43 aObjectS134S0000000_43, AObjectS332S0100000_43 aObjectS332S0100000_43) {
        BizType bizType;
        String strLIZ;
        long durationTime;
        List<IBattleRivalTag> list = c20940916qK.LIZ;
        if (list != null) {
            sn().LJJIJIIJI.clear();
            sn().LJJIJIIJI.addAll(list);
        }
        IBattleConfigSetting iBattleConfigSetting = c20940916qK.LJI;
        boolean z = true;
        if (iBattleConfigSetting != null && iBattleConfigSetting.getVoteData() != null) {
            sn().LJJIJIIJIL = true;
        }
        IBattleConfigSetting iBattleConfigSetting2 = c20940916qK.LJI;
        if (iBattleConfigSetting2 != null) {
            sn().LJJIL = iBattleConfigSetting2;
        }
        String str3 = c20940916qK.LJIIJJI;
        if (str3 != null && str3.length() != 0) {
            z = false;
        }
        C20916416mN c20916416mN = null;
        if (!z) {
            sn().LJJIIZ = c20940916qK.LJIIJJI;
        } else {
            sn().LJJIIZ = null;
        }
        C20943216qh c20943216qhSn = sn();
        IBattleConfigSetting iBattleConfigSetting3 = c20940916qK.LJI;
        long id = 0;
        if (iBattleConfigSetting3 != null) {
            IVoteSetting voteData = iBattleConfigSetting3.getVoteData();
            if (voteData != null) {
                durationTime = voteData.getDurationTime();
            } else {
                durationTime = 0;
            }
            c20916416mN = new C20916416mN(durationTime, iBattleConfigSetting3.getVoteData(), 4);
        }
        c20943216qhSn.LJJIJIL = c20916416mN;
        if (sn().LJJIIZ == null) {
            bizType = BizType.PK;
        } else {
            bizType = BizType.OpenGame;
        }
        InterfaceC20961816th interfaceC20961816thEj = Ej();
        int iLIZ = C20891516iM.LIZ();
        IRoom iRoom2 = this.b;
        if (iRoom2 != null) {
            id = iRoom2.getId();
        }
        int iOrdinal = bizType.ordinal();
        String strLJIIJ = c20940916qK.LIZIZ;
        if (strLJIIJ == null) {
            strLJIIJ = AnonymousClass1768.LJIIJ();
        }
        int i3 = c20940916qK.LIZJ;
        String str4 = c20940916qK.LIZLLL;
        String str5 = "";
        if (str4 == null) {
            str4 = "";
        }
        int i4 = c20940916qK.LJ;
        Integer numValueOf = Integer.valueOf(c20940916qK.LJFF);
        String json = GsonProtectorUtils.toJson(Json.getGson(), c20940916qK.LJI);
        Intrinsics.checkNotNullExpressionValue(json, "gson.toJson(obj)");
        String str6 = c20940916qK.LJII;
        int iLJ = C20900316jm.LJJLIIIIJ(this).LJ();
        int i5 = c20940916qK.LJIIIIZZ;
        long j2 = c20940916qK.LJIIIZ;
        IClientAttachedInfo iClientAttachedInfo = c20940916qK.LJIIJ;
        if (iClientAttachedInfo == null) {
            strLIZ = "";
        } else {
            strLIZ = C20877616g7.LIZ(iClientAttachedInfo);
        }
        String str7 = sn().LJJIIZ;
        if (str7 == null) {
            str7 = "";
        }
        Disposable disposableLIZLLL = interfaceC20961816thEj.LIZLLL(new C20986916xk(iLIZ, id, j, i2, i, str, str2, iRoom, iOrdinal, strLJIIJ, i3, str4, 0L, i4, numValueOf, 0, null, json, null, str6, iLJ, i5, j2, null, strLIZ, str7, c20940916qK.LJIIL, null, 344195072), new AObjectS204S0200000_43(aObjectS134S0000000_43, c20940916qK, 78), new AObjectS204S0200000_43(aObjectS332S0100000_43, c20940916qK, 79), null);
        C20943216qh c20943216qhSn2 = sn();
        String str8 = c20940916qK.LJII;
        if (str8 != null) {
            str5 = str8;
        }
        c20943216qhSn2.getClass();
        c20943216qhSn2.LJJIZ = str5;
        return disposableLIZLLL;
    }
}
