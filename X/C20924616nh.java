package X;

import Y.AObjectS27S1000000_43;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.core.monitor.LiveTracingMonitorKt;
import com.bytedance.android.live.core.network.CustomApiServerException;
import com.bytedance.android.live.core.utils.screen.FoldScreenUtils;
import com.bytedance.android.live.revlink.impl.mergepk.pkbase.PkBaseDataContext;
import com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService;
import com.bytedance.android.live.revlink.impl.plantform.RevLinkMultiChannelDataContext;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import com.bytedance.android.livesdk.link.model.IBattleMessageSetting;
import com.bytedance.android.livesdk.link.model.ILinkMicBattleMessage;
import com.bytedance.android.livesdk.link.model.ILinkerInviteContent;
import com.bytedance.android.livesdk.link.model.bridge.IMultiChannelInfoBridge;
import com.bytedance.android.livesdk.link.model.bridge.IUserVersionInfo;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomBase;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.16nh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20924616nh extends C20874116fY {
    public static final /* synthetic */ int q = 0;
    public final InterfaceC1487320ohL b;
    public final InterfaceC20901816k1 c;
    public long d;
    public long e;
    public long f;
    public long g;
    public boolean h;
    public boolean i;
    public boolean j;
    public String k = "";
    public long l;

    /* renamed from: m, reason: collision with root package name */
    public long f4321m;
    public int n;
    public boolean o;
    public boolean p;

    public final InterfaceC20862716di LJFF() {
        InterfaceC20901816k1 interfaceC20901816k1 = this.c;
        if (interfaceC20901816k1 != null) {
            return interfaceC20901816k1.LJJZZIII();
        }
        return null;
    }

    public final C20903816kL LJI() {
        InterfaceC20901816k1 interfaceC20901816k1 = this.c;
        if (interfaceC20901816k1 != null) {
            return interfaceC20901816k1.N();
        }
        return null;
    }

    public final C20903316kG LJII() {
        InterfaceC20901816k1 interfaceC20901816k1 = this.c;
        if (interfaceC20901816k1 != null) {
            return interfaceC20901816k1.LLLIIII();
        }
        return null;
    }

    public final InterfaceC20945216r1 LJIIIIZZ() {
        InterfaceC20901816k1 interfaceC20901816k1 = this.c;
        if (interfaceC20901816k1 != null) {
            return interfaceC20901816k1.LLFII();
        }
        return null;
    }

    public final void LJIIIZ(String str) {
        JSONObject jSONObject = new JSONObject();
        C20881316gi.LIZLLL(jSONObject, "business_api_name", "live_click_in_pk_inviting");
        LIZLLL(jSONObject);
        HashMap map = new HashMap();
        map.put("business_api_name", "live_click_in_pk_inviting");
        map.put("android_event_key", "live_click_in_pk_inviting");
        InterfaceC20945216r1 interfaceC20945216r1LJIIIIZZ = LJIIIIZZ();
        if (interfaceC20945216r1LJIIIIZZ != null) {
            interfaceC20945216r1LJIIIIZZ.LIZJ("ttlive_pk_business_api_call", LiveTracingMonitorKt.EventModule.PK, 0, str, map, jSONObject, null, null);
        }
    }

    public final void LJIL(ILinkerInviteContent iLinkerInviteContent) {
        boolean z;
        this.d = 0L;
        this.e = 0L;
        this.f = 0L;
        this.g = 0L;
        this.l = 0L;
        this.f4321m = 0L;
        boolean z2 = false;
        this.n = 0;
        this.o = false;
        this.p = false;
        this.j = false;
        this.e = System.currentTimeMillis();
        if (iLinkerInviteContent != null && iLinkerInviteContent.getSupportMultiInvite()) {
            z = true;
        } else {
            z = false;
        }
        this.o = z;
        if (iLinkerInviteContent != null && iLinkerInviteContent.getCurInviteNum() == 1) {
            z2 = true;
        }
        this.p = z2;
    }

    public final void LIZ(JSONObject jSONObject) {
        IRoomBase iRoomBaseSF0;
        int id;
        String ownerUserIdString;
        Long lValueOf;
        long jLJIIJJI;
        String strLIZIZ;
        InterfaceC20941316qO interfaceC20941316qOI0;
        String idString;
        Long lValueOf2;
        C20882316gs c20882316gsLLLLJ;
        String strLIZ;
        C20875916fq c20875916fqJ2;
        C20882316gs c20882316gsLLLLJ2;
        C17G4 roomContext;
        InterfaceC1487320ohL interfaceC1487320ohL = this.b;
        if (interfaceC1487320ohL != null && (roomContext = interfaceC1487320ohL.getRoomContext()) != null) {
            iRoomBaseSF0 = roomContext.sF0();
        } else {
            iRoomBaseSF0 = null;
        }
        IRoom iRoom = (IRoom) iRoomBaseSF0;
        if (iRoom != null) {
            id = (int) iRoom.getId();
        } else {
            id = -1;
        }
        C20881316gi.LIZIZ(jSONObject, "room_id", id);
        if (iRoom != null) {
            ownerUserIdString = iRoom.getOwnerUserIdString();
        } else {
            ownerUserIdString = null;
        }
        C20881316gi.LIZLLL(jSONObject, "anchor_id", ownerUserIdString);
        C20903816kL c20903816kLLJI = LJI();
        if (c20903816kLLJI != null) {
            lValueOf = Long.valueOf(c20903816kLLJI.LIZJ());
        } else {
            lValueOf = null;
        }
        C20881316gi.LIZLLL(jSONObject, "channel_id", String.valueOf(lValueOf));
        C20903316kG c20903316kGLJII = LJII();
        if (c20903316kGLJII != null) {
            jLJIIJJI = c20903316kGLJII.LJIIJJI();
        } else {
            jLJIIJJI = 0;
        }
        C20881316gi.LIZJ(jSONObject, "pk_id", jLJIIJJI);
        InterfaceC20901816k1 interfaceC20901816k1 = this.c;
        if (interfaceC20901816k1 != null && (c20882316gsLLLLJ2 = interfaceC20901816k1.LLLLJ()) != null) {
            strLIZIZ = c20882316gsLLLLJ2.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        C20881316gi.LIZLLL(jSONObject, "link_type", strLIZIZ);
        InterfaceC20901816k1 interfaceC20901816k12 = this.c;
        if (interfaceC20901816k12 != null && (c20875916fqJ2 = interfaceC20901816k12.j2()) != null) {
            if (c20875916fqJ2.cl1().getValue().booleanValue()) {
                C20881316gi.LJFF(jSONObject, "app_background", true);
            } else {
                InterfaceC20887716hk value = c20875916fqJ2.bl1().getValue();
                if (value != null && value.ka()) {
                    C20881316gi.LJFF(jSONObject, "live_background", true);
                }
            }
            C20881316gi.LIZJ(jSONObject, "room_stay_duration", System.currentTimeMillis() - c20875916fqJ2.g);
            C20881316gi.LIZLLL(jSONObject, "enter_room_info", String.valueOf(c20875916fqJ2.Zk1().getValue()));
        }
        InterfaceC20901816k1 interfaceC20901816k13 = this.c;
        if (interfaceC20901816k13 != null && (c20882316gsLLLLJ = interfaceC20901816k13.LLLLJ()) != null && (strLIZ = c20882316gsLLLLJ.LIZ()) != null) {
            C20881316gi.LIZLLL(jSONObject, "load_source", strLIZ);
        }
        InterfaceC20901816k1 interfaceC20901816k14 = this.c;
        if (interfaceC20901816k14 != null && (interfaceC20941316qOI0 = interfaceC20901816k14.I0()) != null) {
            List<IAnchorLinkUser> onlineUserList = interfaceC20941316qOI0.getOnlineUserList();
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(onlineUserList, 10));
            for (IAnchorLinkUser iAnchorLinkUser : onlineUserList) {
                StringBuilder sb = StringBuilderCache.get();
                IBaseUser user = iAnchorLinkUser.getUser();
                if (user != null) {
                    idString = user.getIdString();
                } else {
                    idString = null;
                }
                sb.append(idString);
                sb.append('#');
                sb.append(iAnchorLinkUser.getInteractId());
                sb.append('#');
                IBaseUser user2 = iAnchorLinkUser.getUser();
                if (user2 != null) {
                    lValueOf2 = Long.valueOf(C0AYN.LIZ(user2));
                } else {
                    lValueOf2 = null;
                }
                sb.append(lValueOf2);
                arrayList.add(StringBuilderCache.release(sb));
            }
            C20881316gi.LIZLLL(jSONObject, "online", arrayList.toString());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZLLL(JSONObject extra) {
        InterfaceC20912116lg interfaceC20912116lgU1;
        Long lValueOf;
        Long lValueOf2;
        IRoomBase iRoomBaseSF0;
        IRoom iRoom;
        long jLJIIIIZZ;
        int i;
        long jLJIIJJI;
        int iLJFF;
        int iZ2;
        String idString;
        long j;
        long j2;
        int i2;
        int i3;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        PkBaseDataContext.PKModType pKModTypePB0;
        InterfaceC20920216mz interfaceC20920216mzLJZ;
        MutableLiveData mutableLiveDataCg;
        AbstractC20956016sl abstractC20956016sl;
        String string;
        C20991216yR c20991216yRLJLJLJ;
        String strLLJJIJI;
        MutableLiveData<Long> mutableLiveDataBJ;
        Long value;
        RevLinkMultiChannelDataContext revLinkMultiChannelDataContextK2;
        MutableLiveData mutableLiveData;
        IMultiChannelInfoBridge iMultiChannelInfoBridge;
        String str7;
        String str8;
        C20905416kb c20905416kbH;
        C20884616hF c20884616hFU;
        C20896316j8 c20896316j8LIZ;
        C20884516hE c20884516hELLJZIJLIL;
        C20896316j8 c20896316j8LIZ2;
        IPKLinkBizDataService iPKLinkBizDataServiceM;
        String strLIZJ;
        InterfaceC20862716di interfaceC20862716diLJFF;
        C20991216yR c20991216yRLJLJLJ2;
        C20991416yT c20991416yTLJJIFFI;
        C20991716yW c20991716yWLJIIIIZZ;
        C20991216yR c20991216yRLJLJLJ3;
        int i4;
        IPKLinkBizDataService iPKLinkBizDataServiceM2;
        C20924716ni c20924716niVv;
        IUserVersionInfo iUserVersionInfo;
        IRoom iRoomLJIILJJIL;
        String secUid;
        String idStr;
        String idString2;
        C17G4 roomContext;
        Intrinsics.checkNotNullParameter(extra, "extra");
        C20903816kL c20903816kLLJI = LJI();
        InterfaceC20901816k1 interfaceC20901816k1 = this.c;
        String strLIZLLL = null;
        if (interfaceC20901816k1 != null) {
            interfaceC20912116lgU1 = interfaceC20901816k1.U1();
        } else {
            interfaceC20912116lgU1 = null;
        }
        C20903816kL c20903816kLLJI2 = LJI();
        if (c20903816kLLJI2 != null) {
            lValueOf = Long.valueOf(c20903816kLLJI2.LIZJ());
        } else {
            lValueOf = null;
        }
        C20881316gi.LIZLLL(extra, "channel_id", String.valueOf(lValueOf));
        C20903816kL c20903816kLLJI3 = LJI();
        if (c20903816kLLJI3 != null) {
            lValueOf2 = Long.valueOf(c20903816kLLJI3.LIZJ());
        } else {
            lValueOf2 = null;
        }
        C20881316gi.LIZLLL(extra, "event_session_id", String.valueOf(lValueOf2));
        InterfaceC1487320ohL interfaceC1487320ohL = this.b;
        if (interfaceC1487320ohL != null && (roomContext = interfaceC1487320ohL.getRoomContext()) != null) {
            iRoomBaseSF0 = roomContext.sF0();
        } else {
            iRoomBaseSF0 = null;
        }
        IRoom iRoom2 = (IRoom) iRoomBaseSF0;
        int iOJ = 0;
        if (iRoom2 != null && C20874316fa.LIZ(iRoom2)) {
            iRoom = iRoom2;
        } else {
            iRoom = null;
        }
        String str9 = "";
        String str10 = "0";
        if (iRoom != null) {
            if (iRoom2 == null || !C20874316fa.LIZ(iRoom2)) {
                idStr = "0";
            } else {
                idStr = iRoom.getIdStr();
            }
            C20881316gi.LIZLLL(extra, "room_id", idStr);
            if (iRoom2 != null && C20874316fa.LIZ(iRoom2)) {
                IBaseUser owner = iRoom.getOwner();
                if (owner == null || (idString2 = owner.getIdString()) == null) {
                    idString2 = "";
                }
            } else {
                idString2 = null;
            }
            C20881316gi.LIZLLL(extra, "anchor_id", idString2);
        }
        C20903316kG c20903316kGLJII = LJII();
        if (c20903316kGLJII != null && (iRoomLJIILJJIL = c20903316kGLJII.LJIILJJIL()) != null) {
            C20881316gi.LIZJ(extra, "to_room_id", iRoomLJIILJJIL.getId());
            if (iRoomLJIILJJIL.getOwner() != null) {
                IBaseUser owner2 = iRoomLJIILJJIL.getOwner();
                if (owner2 != null) {
                    secUid = owner2.getSecUid();
                } else {
                    secUid = null;
                }
                C20881316gi.LIZLLL(extra, "set_to_user_id", secUid);
            }
        }
        InterfaceC20901816k1 interfaceC20901816k12 = this.c;
        if (interfaceC20901816k12 != null && (iPKLinkBizDataServiceM2 = interfaceC20901816k12.m()) != null && (c20924716niVv = iPKLinkBizDataServiceM2.Vv()) != null && (iUserVersionInfo = c20924716niVv.LJFF) != null) {
            C20881316gi.LIZJ(extra, "opposite_webcast_version", iUserVersionInfo.getWebcastVersion());
            String devicePlatform = iUserVersionInfo.getDevicePlatform();
            if (devicePlatform == null) {
                devicePlatform = "";
            }
            C20881316gi.LIZLLL(extra, "opposite_device_platform", devicePlatform);
        }
        if (c20903816kLLJI != null) {
            jLJIIIIZZ = c20903816kLLJI.LJIIIIZZ();
        } else {
            jLJIIIIZZ = 0;
        }
        C20881316gi.LIZJ(extra, "match_type", jLJIIIIZZ);
        InterfaceC20862716di interfaceC20862716diLJFF2 = LJFF();
        if (interfaceC20862716diLJFF2 != null && (c20991216yRLJLJLJ3 = interfaceC20862716diLJFF2.LJLJLJ()) != null) {
            if (c20991216yRLJLJLJ3.LJJLL()) {
                i4 = 1;
            } else {
                i4 = 0;
            }
            C20881316gi.LIZIZ(extra, "is_client_mixstream", i4);
        }
        C20903316kG c20903316kGLJII2 = LJII();
        if (c20903316kGLJII2 != null && (strLIZJ = c20903316kGLJII2.LIZJ()) != null && (interfaceC20862716diLJFF = LJFF()) != null && (c20991216yRLJLJLJ2 = interfaceC20862716diLJFF.LJLJLJ()) != null && (c20991416yTLJJIFFI = c20991216yRLJLJLJ2.LJJIFFI()) != null && (c20991716yWLJIIIIZZ = c20991416yTLJJIFFI.LJIIIIZZ(strLIZJ)) != null) {
            i = c20991716yWLJIIIIZZ.LJFF;
        } else {
            i = 0;
        }
        C20881316gi.LIZIZ(extra, "disable_opposite_mic", i);
        C20903316kG c20903316kGLJII3 = LJII();
        if (c20903316kGLJII3 != null) {
            jLJIIJJI = c20903316kGLJII3.LJIIJJI();
        } else {
            jLJIIJJI = 0;
        }
        C20881316gi.LIZJ(extra, "pk_id", jLJIIJJI);
        if (c20903816kLLJI != null) {
            iLJFF = c20903816kLLJI.LJFF();
        } else {
            iLJFF = 0;
        }
        C20881316gi.LIZIZ(extra, "invitee_list", iLJFF);
        C20903316kG c20903316kGLJII4 = LJII();
        if (c20903316kGLJII4 != null) {
            strLIZLLL = c20903316kGLJII4.LIZLLL();
        }
        C20881316gi.LIZLLL(extra, "invitee_id", strLIZLLL);
        InterfaceC20901816k1 interfaceC20901816k13 = this.c;
        if (interfaceC20901816k13 != null && (iPKLinkBizDataServiceM = interfaceC20901816k13.m()) != null) {
            iZ2 = iPKLinkBizDataServiceM.Z2();
        } else {
            iZ2 = 0;
        }
        C20881316gi.LIZIZ(extra, "switch_play_mode", iZ2);
        IBaseUser currentUser = ((C17PT) C658270Pl8.LIZ(C17PT.class)).getCurrentUser();
        if (currentUser == null || (idString = currentUser.getIdString()) == null) {
            idString = "";
        }
        C20881316gi.LIZLLL(extra, "inviter_id", idString);
        InterfaceC20901816k1 interfaceC20901816k14 = this.c;
        if (interfaceC20901816k14 != null && (c20884516hELLJZIJLIL = interfaceC20901816k14.LLJZIJLIL()) != null && (c20896316j8LIZ2 = c20884516hELLJZIJLIL.LIZ()) != null) {
            j = c20896316j8LIZ2.LJ;
        } else {
            j = 0;
        }
        C20881316gi.LIZJ(extra, "left_score", j);
        InterfaceC20901816k1 interfaceC20901816k15 = this.c;
        if (interfaceC20901816k15 != null && (c20884616hFU = interfaceC20901816k15.u()) != null && (c20896316j8LIZ = c20884616hFU.LIZ()) != null) {
            j2 = c20896316j8LIZ.LJ;
        } else {
            j2 = 0;
        }
        C20881316gi.LIZJ(extra, "right_score", j2);
        InterfaceC20901816k1 interfaceC20901816k16 = this.c;
        if (interfaceC20901816k16 != null && (c20905416kbH = interfaceC20901816k16.h()) != null && c20905416kbH.LJFF()) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        C20881316gi.LIZIZ(extra, "is_oncemore", i2);
        C20903316kG c20903316kGLJII5 = LJII();
        if (c20903316kGLJII5 != null && c20903316kGLJII5.LJIJJLI()) {
            i3 = 1;
        } else {
            i3 = 0;
        }
        C20881316gi.LIZIZ(extra, "is_transform", i3);
        C20881316gi.LIZJ(extra, "pk_invite_time_interval", this.d);
        C20881316gi.LIZJ(extra, "pk_receive_invite_time_interval", this.e);
        C20881316gi.LIZJ(extra, "pk_reply_time_interval", this.f);
        C20881316gi.LIZJ(extra, "pk_reveive_reply_interval", this.g);
        C20881316gi.LIZJ(extra, "pk_server_join_channel_time_interval", this.l);
        boolean z = this.h;
        String str11 = ProfileManager.VERSION;
        if (!z) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        C20881316gi.LIZLLL(extra, "join_channel_in_advance", str);
        if (!this.i) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        C20881316gi.LIZLLL(extra, "push_stream_in_advance", str2);
        if (!this.j) {
            str3 = "0";
        } else {
            str3 = ProfileManager.VERSION;
        }
        C20881316gi.LIZLLL(extra, "remove_business_join_channel", str3);
        C20881316gi.LIZLLL(extra, "battle_open_source", this.k);
        if (!extra.has("support_multi_invite")) {
            if (!this.o) {
                str8 = "0";
            } else {
                str8 = ProfileManager.VERSION;
            }
            C20881316gi.LIZLLL(extra, "support_multi_invite", str8);
        }
        if (!extra.has("is_first_invite")) {
            if (!this.p) {
                str7 = "0";
            } else {
                str7 = ProfileManager.VERSION;
            }
            C20881316gi.LIZLLL(extra, "is_first_invite", str7);
        }
        C20881316gi.LIZJ(extra, "pk_score_bar_load_time_interval", this.f4321m);
        C20881316gi.LIZIZ(extra, "battle_type", this.n);
        InterfaceC20901816k1 interfaceC20901816k17 = this.c;
        if (interfaceC20901816k17 == null || (revLinkMultiChannelDataContextK2 = interfaceC20901816k17.k2()) == null || (mutableLiveData = revLinkMultiChannelDataContextK2.e) == null || (iMultiChannelInfoBridge = (IMultiChannelInfoBridge) mutableLiveData.getValue()) == null || !iMultiChannelInfoBridge.getUseMultiChannel()) {
            str4 = "0";
        } else {
            str4 = ProfileManager.VERSION;
        }
        C20881316gi.LIZLLL(extra, "use_multi_channel", str4);
        if (!FoldScreenUtils.LJFF()) {
            str5 = "0";
        } else {
            str5 = ProfileManager.VERSION;
        }
        C20881316gi.LIZLLL(extra, "is_fold_screen", str5);
        if (!C21034117Cu.LIZ()) {
            str6 = "0";
        } else {
            str6 = ProfileManager.VERSION;
        }
        C20881316gi.LIZLLL(extra, "is_pad", str6);
        if (interfaceC20912116lgU1 != null) {
            iOJ = interfaceC20912116lgU1.oJ();
        }
        C20881316gi.LIZIZ(extra, "current_pk_times", iOJ);
        if (interfaceC20912116lgU1 == null || (pKModTypePB0 = interfaceC20912116lgU1.pB0()) == null) {
            pKModTypePB0 = PkBaseDataContext.PKModType.Default;
        }
        C20881316gi.LIZIZ(extra, "mod_type", pKModTypePB0.getType());
        if (interfaceC20912116lgU1 == null || (mutableLiveDataBJ = interfaceC20912116lgU1.BJ()) == null || (value = mutableLiveDataBJ.getValue()) == null || value.longValue() <= 0) {
            str11 = "0";
        }
        C20881316gi.LIZLLL(extra, "is_in_audio_punish", str11);
        InterfaceC20862716di interfaceC20862716diLJFF3 = LJFF();
        if (interfaceC20862716diLJFF3 != null && (c20991216yRLJLJLJ = interfaceC20862716diLJFF3.LJLJLJ()) != null && (strLLJJIJI = c20991216yRLJLJLJ.LLJJIJI()) != null) {
            str9 = strLLJJIJI;
        }
        C20881316gi.LIZLLL(extra, "linker_session_id", str9);
        InterfaceC20901816k1 interfaceC20901816k18 = this.c;
        if (interfaceC20901816k18 != null && (interfaceC20920216mzLJZ = interfaceC20901816k18.LJZ()) != null && (mutableLiveDataCg = interfaceC20920216mzLJZ.Cg()) != null && (abstractC20956016sl = (AbstractC20956016sl) mutableLiveDataCg.getValue()) != null && (string = Integer.valueOf(abstractC20956016sl.LIZJ).toString()) != null) {
            str10 = string;
        }
        C20881316gi.LIZLLL(extra, "biz_type", str10);
    }

    public C20924616nh(C20900616jp c20900616jp, InterfaceC1487320ohL interfaceC1487320ohL) {
        this.b = interfaceC1487320ohL;
        this.c = c20900616jp;
    }

    public final void LJIIJJI(String event, JSONObject jSONObject) {
        JSONObject jSONObject2 = jSONObject;
        Intrinsics.checkNotNullParameter(event, "event");
        if (jSONObject2 == null) {
            jSONObject2 = new JSONObject();
        }
        LiveTracingMonitorKt.EventModule eventModule = LiveTracingMonitorKt.EventModule.PK;
        LIZJ(jSONObject2, eventModule);
        C20881316gi.LIZLLL(jSONObject2, "business_api_name", event);
        HashMap map = new HashMap();
        map.put("business_api_name", event);
        map.put("android_event_key", event);
        InterfaceC20945216r1 interfaceC20945216r1LJIIIIZZ = LJIIIIZZ();
        if (interfaceC20945216r1LJIIIIZZ != null) {
            interfaceC20945216r1LJIIIIZZ.LJ("ttlive_pk_business_api_call", eventModule, 0, "", map, jSONObject2);
        }
    }

    public final void LIZJ(JSONObject jSONObject, LiveTracingMonitorKt.EventModule eventModule) {
        Long lValueOf;
        Long lValueOf2;
        IRoomBase iRoomBaseSF0;
        String idString;
        C20991216yR c20991216yRLJLJLJ;
        IRoom iRoomLJIILJJIL;
        String idStr;
        String strValueOf;
        String idString2;
        C17G4 roomContext;
        if (eventModule == LiveTracingMonitorKt.EventModule.PK) {
            LIZLLL(jSONObject);
        }
        C20903816kL c20903816kLLJI = LJI();
        String secUid = null;
        if (c20903816kLLJI != null) {
            lValueOf = Long.valueOf(c20903816kLLJI.LIZJ());
        } else {
            lValueOf = null;
        }
        C20881316gi.LIZLLL(jSONObject, "channel_id", String.valueOf(lValueOf));
        C20903816kL c20903816kLLJI2 = LJI();
        if (c20903816kLLJI2 != null) {
            lValueOf2 = Long.valueOf(c20903816kLLJI2.LIZJ());
        } else {
            lValueOf2 = null;
        }
        C20881316gi.LIZLLL(jSONObject, "event_session_id", String.valueOf(lValueOf2));
        InterfaceC1487320ohL interfaceC1487320ohL = this.b;
        if (interfaceC1487320ohL != null && (roomContext = interfaceC1487320ohL.getRoomContext()) != null) {
            iRoomBaseSF0 = roomContext.sF0();
        } else {
            iRoomBaseSF0 = null;
        }
        IRoom iRoom = (IRoom) iRoomBaseSF0;
        int i = 0;
        if (iRoom != null && C20874316fa.LIZ(iRoom) && iRoom != null) {
            if (iRoom != null && C20874316fa.LIZ(iRoom)) {
                idStr = iRoom.getIdStr();
            } else {
                idStr = "0";
            }
            C20881316gi.LIZLLL(jSONObject, "room_id", idStr);
            if (iRoom != null && C20874316fa.LIZ(iRoom)) {
                IBaseUser owner = iRoom.getOwner();
                if (owner != null) {
                    idString2 = owner.getIdString();
                } else {
                    idString2 = null;
                }
                strValueOf = String.valueOf(idString2);
            } else {
                strValueOf = null;
            }
            C20881316gi.LIZLLL(jSONObject, "anchor_id", strValueOf);
        }
        C20903316kG c20903316kGLJII = LJII();
        if (c20903316kGLJII != null && (iRoomLJIILJJIL = c20903316kGLJII.LJIILJJIL()) != null) {
            C20881316gi.LIZJ(jSONObject, "to_room_id", iRoomLJIILJJIL.getId());
            if (iRoomLJIILJJIL.getOwner() != null) {
                IBaseUser owner2 = iRoomLJIILJJIL.getOwner();
                if (owner2 != null) {
                    secUid = owner2.getSecUid();
                }
                C20881316gi.LIZLLL(jSONObject, "set_to_user_id", secUid);
            }
        }
        InterfaceC20862716di interfaceC20862716diLJFF = LJFF();
        if (interfaceC20862716diLJFF != null && (c20991216yRLJLJLJ = interfaceC20862716diLJFF.LJLJLJ()) != null) {
            if (c20991216yRLJLJLJ.LJJLL()) {
                i = 1;
            }
            C20881316gi.LIZIZ(jSONObject, "is_client_mixstream", i);
        }
        IBaseUser currentUser = ((C17PT) C658270Pl8.LIZ(C17PT.class)).getCurrentUser();
        if (currentUser == null || (idString = currentUser.getIdString()) == null) {
            idString = "";
        }
        C20881316gi.LIZLLL(jSONObject, "inviter_id", idString);
    }

    public final void LJIIJ(LiveTracingMonitorKt.EventModule eventModule, String reason, JSONObject extra) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(eventModule, "eventModule");
        C20881316gi.LIZLLL(extra, "business_api_name", "abnormal_finish");
        C20881316gi.LIZLLL(extra, "source", "app_abnormal_exit");
        C20881316gi.LIZLLL(extra, MiPushCommandMessage.KEY_REASON, reason);
        HashMap map = new HashMap();
        map.put("business_api_name", "abnormal_finish");
        map.put("android_event_key", "abnormal_finish");
        InterfaceC20945216r1 interfaceC20945216r1LJIIIIZZ = LJIIIIZZ();
        if (interfaceC20945216r1LJIIIIZZ != null) {
            interfaceC20945216r1LJIIIIZZ.LIZJ("ttlive_pk_business_api_call", eventModule, 0, "0", map, extra, null, null);
        }
    }

    public final void LJIJJ(String str, String str2, HashMap bizExtra) {
        Intrinsics.checkNotNullParameter(bizExtra, "bizExtra");
        JSONObject jSONObject = new JSONObject();
        C20881316gi.LIZLLL(jSONObject, "business_api_name", str);
        LIZLLL(jSONObject);
        for (Map.Entry entry : bizExtra.entrySet()) {
            C20881316gi.LIZLLL(jSONObject, (String) entry.getKey(), (String) entry.getValue());
        }
        HashMap map = new HashMap();
        map.put("business_api_name", str);
        map.put("android_event_key", str);
        InterfaceC20945216r1 interfaceC20945216r1LJIIIIZZ = LJIIIIZZ();
        if (interfaceC20945216r1LJIIIIZZ != null) {
            interfaceC20945216r1LJIIIIZZ.LIZJ("ttlive_pk_business_api_call", LiveTracingMonitorKt.EventModule.PK, 0, str2, map, jSONObject, null, null);
        }
    }

    public final void LJ(ILinkMicBattleMessage msg, boolean z, boolean z2) {
        String str;
        int i;
        String strLJ;
        C20899316jc c20899316jcA0;
        Intrinsics.checkNotNullParameter(msg, "msg");
        C21000716zy c21000716zy = C21000716zy.LIZ;
        c21000716zy.getClass();
        if (!((Boolean) C21000716zy.LJJJJJ.getValue(c21000716zy, C21000716zy.LIZIZ[44])).booleanValue()) {
            return;
        }
        IBattleMessageSetting battleSetting = msg.getBattleSetting();
        if (battleSetting != null && battleSetting.getBattleType() == 0) {
            if (z2) {
                str = "receive_double_pk_in_multi_link";
                i = 1;
            } else {
                return;
            }
        } else {
            str = "";
            i = 0;
        }
        IBattleMessageSetting battleSetting2 = msg.getBattleSetting();
        if (battleSetting2 != null && battleSetting2.getBattleType() == 1) {
            if (z2) {
                return;
            }
            if (z) {
                i = 2;
                str = "receive_multi_pk_in_double_pk";
            } else {
                i = 3;
                str = "receive_multi_pk_in_live";
            }
        }
        JSONObject jSONObject = new JSONObject();
        C20881316gi.LIZLLL(jSONObject, "business_api_name", "live_pk_battle_message_illegal");
        IBattleMessageSetting battleSetting3 = msg.getBattleSetting();
        if (battleSetting3 != null) {
            strLJ = C20892816iZ.LJ(battleSetting3);
        } else {
            strLJ = null;
        }
        C20881316gi.LIZLLL(jSONObject, "battle_setting", strLJ);
        C20881316gi.LIZLLL(jSONObject, "msg_id", String.valueOf(C1638940sdt.LIZ(msg)));
        C20881316gi.LIZLLL(jSONObject, "isInPkMode", String.valueOf(z));
        C20881316gi.LIZLLL(jSONObject, "isInMultiMode", String.valueOf(z2));
        LJIJJLI(this, "live_pk_battle_message_illegal", jSONObject, i, str, null, 16);
        InterfaceC20901816k1 interfaceC20901816k1 = this.c;
        if (interfaceC20901816k1 != null && (c20899316jcA0 = interfaceC20901816k1.a0()) != null) {
            C20899316jc.LJI(c20899316jcA0, "live_pk_battle_message_illegal", i, str, 0, 0, null, null, null, 248);
        }
    }

    public static void LJIIL(C20924616nh c20924616nh, int i, long j, int i2) {
        int i3;
        C17G4 roomContext;
        HashMap map = new HashMap();
        InterfaceC1487320ohL interfaceC1487320ohL = c20924616nh.b;
        if (interfaceC1487320ohL != null && (roomContext = interfaceC1487320ohL.getRoomContext()) != null && roomContext.Qv()) {
            i3 = 1;
        } else {
            i3 = 0;
        }
        JSONObject jSONObject = new JSONObject();
        C20881316gi.LIZLLL(jSONObject, "business_api_name", "live_pk_dynamic_hub_lynx_load");
        C20881316gi.LIZIZ(jSONObject, "is_stats_obtained", i);
        C20881316gi.LIZIZ(jSONObject, "is_anchor", i3);
        C20881316gi.LIZJ(jSONObject, "duration", j);
        C20881316gi.LIZIZ(jSONObject, "is_preload", i2);
        C20881316gi.LIZIZ(jSONObject, "sync_room_load", 1);
        for (Map.Entry entry : map.entrySet()) {
            C20881316gi.LIZLLL(jSONObject, (String) entry.getKey(), (String) entry.getValue());
        }
        c20924616nh.LIZLLL(jSONObject);
        HashMap map2 = new HashMap();
        map2.put("android_event_key", "live_pk_dynamic_hub_lynx_load");
        InterfaceC20945216r1 interfaceC20945216r1LJIIIIZZ = c20924616nh.LJIIIIZZ();
        if (interfaceC20945216r1LJIIIIZZ != null) {
            interfaceC20945216r1LJIIIIZZ.LIZLLL("ttlive_pk_business_api_call", LiveTracingMonitorKt.EventModule.PK, map2, jSONObject, 0L);
        }
    }

    public static void LJIJI(C20924616nh c20924616nh, String str, JSONObject jSONObject, Map map, int i) {
        boolean z;
        InterfaceC20912116lg interfaceC20912116lgU1;
        JSONObject jSONObject2 = jSONObject;
        if ((i & 2) != 0) {
            jSONObject2 = null;
        }
        if ((i & 4) != 0) {
            map = null;
        }
        c20924616nh.getClass();
        if (jSONObject2 == null) {
            jSONObject2 = new JSONObject();
        }
        C20881316gi.LIZLLL(jSONObject2, "business_api_name", str);
        c20924616nh.LIZLLL(jSONObject2);
        int iTz0 = 0;
        if (StringsKt__StringsJVMKt.equals$default(str, "live_pk_score_bar_load", false, 2, null)) {
            String strLIZJ = AnonymousClass1700.LIZ.LIZJ();
            int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) strLIZJ, "live_pk_enable_lynx_progress_bar", 0, false, 6, (Object) null);
            int i2 = iIndexOf$default + 35;
            if (iIndexOf$default != -1 && i2 < strLIZJ.length() && strLIZJ.charAt(i2) == '1') {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                if (jSONObject2.has("is_lynx_score_bar")) {
                    InterfaceC20901816k1 interfaceC20901816k1 = c20924616nh.c;
                    if (interfaceC20901816k1 != null && (interfaceC20912116lgU1 = interfaceC20901816k1.U1()) != null) {
                        iTz0 = interfaceC20912116lgU1.tz0();
                    }
                    jSONObject2.put("to_biz_type", iTz0);
                } else {
                    return;
                }
            } else {
                jSONObject2.put("is_lynx_score_bar", "0");
            }
        }
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                jSONObject2.put((String) entry.getKey(), entry.getValue());
            }
        }
        HashMap map2 = new HashMap();
        map2.put("business_api_name", str);
        map2.put("android_event_key", str);
        InterfaceC20945216r1 interfaceC20945216r1LJIIIIZZ = c20924616nh.LJIIIIZZ();
        if (interfaceC20945216r1LJIIIIZZ != null) {
            interfaceC20945216r1LJIIIIZZ.LIZLLL("ttlive_pk_business_api_call", LiveTracingMonitorKt.EventModule.PK, map2, jSONObject2, 0L);
        }
    }

    public final void LJIILIIL(String type, boolean z, boolean z2, boolean z3, boolean z4) throws JSONException {
        LiveTracingMonitor.EventModule eventModule;
        LiveTracingMonitor.EventType eventType;
        Intrinsics.checkNotNullParameter(type, "type");
        JSONObject jSONObject = new JSONObject();
        LiveTracingMonitorKt.EventModule eventModule2 = LiveTracingMonitorKt.EventModule.PK;
        LIZJ(jSONObject, eventModule2);
        C20881316gi.LIZIZ(jSONObject, "self_has_audience", z ? 1 : 0);
        C20881316gi.LIZIZ(jSONObject, "inviter_has_audience", z2 ? 1 : 0);
        C20881316gi.LIZIZ(jSONObject, "replyer_has_audience", z3 ? 1 : 0);
        C20881316gi.LIZIZ(jSONObject, "is_pk_opt_link", z4 ? 1 : 0);
        C20881316gi.LIZIZ(jSONObject, "is_biz_opt_link", 1);
        C20881316gi.LIZLLL(jSONObject, "type", type);
        LiveTracingMonitorKt liveTracingMonitorKt = LiveTracingMonitorKt.LIZ;
        LiveTracingMonitorKt.EventType eventType2 = LiveTracingMonitorKt.EventType.SERVER_API_CALL;
        Intrinsics.checkNotNullParameter(liveTracingMonitorKt, "<this>");
        Intrinsics.checkNotNullParameter(eventModule2, "eventModule");
        Intrinsics.checkNotNullParameter(eventType2, "eventType");
        int i = C316010CKe.LIZ[eventModule2.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        eventModule = LiveTracingMonitor.EventModule.SCREEN_LINKER;
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    eventModule = LiveTracingMonitor.EventModule.MEDIA_MULTI_LINKER;
                }
            } else {
                eventModule = LiveTracingMonitor.EventModule.MULTI_LINKER;
            }
        } else {
            eventModule = LiveTracingMonitor.EventModule.PK;
        }
        int i2 = C316010CKe.LIZIZ[eventType2.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        if (i2 == 5) {
                            eventType = LiveTracingMonitor.EventType.SDK_CALLBACK;
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                    } else {
                        eventType = LiveTracingMonitor.EventType.SDK_INTERFACE_CALL;
                    }
                } else {
                    eventType = LiveTracingMonitor.EventType.MESSAGE_RECEIVED;
                }
            } else {
                eventType = LiveTracingMonitor.EventType.SERVER_API_CALL;
            }
        } else {
            eventType = LiveTracingMonitor.EventType.BUSSINESS_API_CALL;
        }
        LiveTracingMonitor.LIZIZ("ttlive_interact_server_api_call", eventModule, eventType, 0, "", null, null, jSONObject);
        HashMap map = new HashMap();
        map.put("self_has_audience", Integer.valueOf(z ? 1 : 0));
        map.put("inviter_has_audience", Integer.valueOf(z2 ? 1 : 0));
        map.put("replyer_has_audience", Integer.valueOf(z3 ? 1 : 0));
        map.put("is_pk_opt_link", Integer.valueOf(z4 ? 1 : 0));
        map.put("type", type);
        InterfaceC20945216r1 interfaceC20945216r1LJIIIIZZ = LJIIIIZZ();
        if (interfaceC20945216r1LJIIIIZZ != null) {
            interfaceC20945216r1LJIIIIZZ.LJ("ttlive_interact_server_api_call", eventModule2, 0, "", map, jSONObject);
        }
    }

    public static void LJIJ(C20924616nh c20924616nh, String apiPath, long j, int i, int i2, HashMap map, int i3) throws JSONException {
        HashMap map2 = map;
        int i4 = i2;
        int i5 = i;
        if ((i3 & 4) != 0) {
            i5 = 0;
        }
        if ((i3 & 8) != 0) {
            i4 = 1;
        }
        if ((i3 & 16) != 0) {
            map2 = null;
        }
        Intrinsics.checkNotNullParameter(apiPath, "apiPath");
        c20924616nh.LJIILL(apiPath, 0, "", j, i5, i4, map2, null);
    }

    public static void LJIILJJIL(C20924616nh c20924616nh, String apiName, String url, String failReason, int i, int i2, int i3) {
        LiveTracingMonitorKt.EventModule eventModule;
        if ((i3 & 8) != 0) {
            i = 1;
        }
        if ((i3 & 16) != 0) {
            i2 = 0;
        }
        c20924616nh.getClass();
        Intrinsics.checkNotNullParameter(apiName, "apiName");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(failReason, "failReason");
        JSONObject jSONObject = new JSONObject();
        C20881316gi.LIZLLL(jSONObject, "business_api_name", apiName);
        C20881316gi.LIZLLL(jSONObject, "lynx_url", url);
        C20881316gi.LIZLLL(jSONObject, MiPushCommandMessage.KEY_REASON, failReason);
        C20881316gi.LIZIZ(jSONObject, "load_source", i2);
        c20924616nh.LIZLLL(jSONObject);
        HashMap map = new HashMap();
        map.put("business_api_name", apiName);
        map.put("android_event_key", apiName);
        InterfaceC20945216r1 interfaceC20945216r1LJIIIIZZ = c20924616nh.LJIIIIZZ();
        if (interfaceC20945216r1LJIIIIZZ != null) {
            if (i == 1) {
                eventModule = LiveTracingMonitorKt.EventModule.PK;
            } else {
                eventModule = LiveTracingMonitorKt.EventModule.MULTI_LINKER;
            }
            interfaceC20945216r1LJIIIIZZ.LIZLLL("ttlive_pk_business_api_call", eventModule, map, jSONObject, 0L);
        }
    }

    public static void LJIJJLI(C20924616nh c20924616nh, String str, JSONObject jSONObject, int i, String str2, AObjectS27S1000000_43 aObjectS27S1000000_43, int i2) {
        String str3 = str2;
        int i3 = i;
        if ((i2 & 4) != 0) {
            i3 = 0;
        }
        if ((i2 & 8) != 0) {
            str3 = "";
        }
        if ((i2 & 16) != 0) {
            aObjectS27S1000000_43 = null;
        }
        c20924616nh.LIZ(jSONObject);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(": code=");
        sb.append(i3);
        sb.append(" msg=");
        sb.append(str3);
        sb.append(" extra=");
        sb.append(jSONObject);
        C21223317um.LJ("ttlive_pk_monitor", StringBuilderCache.release(sb), null);
        HashMap map = new HashMap();
        map.put("business_api_name", str);
        map.put("android_event_key", str);
        if (aObjectS27S1000000_43 != null) {
            aObjectS27S1000000_43.invoke(map);
        }
        InterfaceC20945216r1 interfaceC20945216r1LJIIIIZZ = c20924616nh.LJIIIIZZ();
        if (interfaceC20945216r1LJIIIIZZ != null) {
            interfaceC20945216r1LJIIIIZZ.LJ("ttlive_pk_business_api_call", LiveTracingMonitorKt.EventModule.PK, i3, str3, map, jSONObject);
        }
    }

    public static void LJIIZILJ(C20924616nh c20924616nh, String apiPath, Throwable th, long j, int i, int i2, HashMap map, int i3) throws JSONException {
        String string;
        HashMap map2 = map;
        int i4 = i2;
        int i5 = i;
        if ((i3 & 8) != 0) {
            i5 = 0;
        }
        if ((i3 & 16) != 0) {
            i4 = 1;
        }
        if ((i3 & 32) != 0) {
            map2 = null;
        }
        Intrinsics.checkNotNullParameter(apiPath, "apiPath");
        String str = "";
        if (th instanceof ApiServerException) {
            ApiServerException apiServerException = (ApiServerException) th;
            int errorCode = apiServerException.getErrorCode();
            String errorMsg = apiServerException.getErrorMsg();
            if (errorMsg != null) {
                str = errorMsg;
            }
            c20924616nh.LJIILL(apiPath, errorCode, str, j, i5, i4, map2, th);
            return;
        }
        if (th != null && (string = th.toString()) != null) {
            str = string;
        }
        c20924616nh.LJIILL(apiPath, 1, str, j, i5, i4, map2, th);
    }

    public final void LJIILL(String str, int i, String str2, long j, int i2, int i3, HashMap<String, String> map, Throwable th) throws JSONException {
        LiveTracingMonitorKt.EventModule eventModule;
        InterfaceC20945216r1 interfaceC20945216r1LJIIIIZZ = LJIIIIZZ();
        if (interfaceC20945216r1LJIIIIZZ != null && interfaceC20945216r1LJIIIIZZ.LIZ(str)) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        LIZLLL(jSONObject);
        C20881316gi.LIZJ(jSONObject, "duration", j);
        C20881316gi.LIZLLL(jSONObject, "server_api_name", str);
        if (str.equals("battle/rivals/recommend")) {
            jSONObject.put("load_type", i2);
        }
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                jSONObject.put(entry.getKey(), entry.getValue());
            }
        }
        if (th != null && (th instanceof CustomApiServerException)) {
            C20881316gi.LIZLLL(jSONObject, "log_id", ((CustomApiServerException) th).getXTtLogId());
        }
        HashMap map2 = new HashMap();
        map2.put("server_api_name", str);
        map2.put("android_event_key", str);
        InterfaceC20945216r1 interfaceC20945216r1LJIIIIZZ2 = LJIIIIZZ();
        if (interfaceC20945216r1LJIIIIZZ2 != null) {
            if (i3 == 1) {
                eventModule = LiveTracingMonitorKt.EventModule.PK;
            } else {
                eventModule = LiveTracingMonitorKt.EventModule.MULTI_LINKER;
            }
            interfaceC20945216r1LJIIIIZZ2.LJ("ttlive_pk_server_api_call", eventModule, i, str2, map2, jSONObject);
        }
    }
}
