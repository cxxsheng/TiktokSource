package X;

import com.bytedance.android.live.link.constants.UserListInviteType;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.livesdk.link.model.IBattleConfigSetting;
import com.bytedance.android.livesdk.link.model.IBattleSelfData;
import com.bytedance.android.livesdk.link.model.IBattleSelfSettingRate;
import com.bytedance.android.livesdk.link.model.ICustomConfig;
import com.bytedance.android.livesdk.link.model.IScoreElement;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16lO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20910316lO implements InterfaceC20873516fS {
    public final InterfaceC20901816k1 a;

    @Override // X.InterfaceC20873516fS
    public final InterfaceC20901816k1 getLinkInstanceService() {
        return this.a;
    }

    public C20910316lO(C20900616jp linkInstanceService) {
        Intrinsics.checkNotNullParameter(linkInstanceService, "linkInstanceService");
        this.a = linkInstanceService;
    }

    public static void LIZ(C20910316lO c20910316lO, IRoom iRoom, boolean z, String str, boolean z2, boolean z3, int i) {
        int iLIZJ;
        char c;
        Integer numValueOf;
        InterfaceC20941316qO linkUserCenter;
        Object obj;
        Object obj2;
        InterfaceC20910516lQ battleSettings;
        IBattleConfigSetting battleConfigSetting;
        ICustomConfig customConfig;
        String strJoinToString$default;
        IBattleSelfData iBattleSelfData;
        String string;
        IBattleConfigSetting iBattleConfigSetting;
        IBattleSelfSettingRate selfSettingRate;
        IBattleSelfData iBattleSelfData2;
        String requestId;
        String inviteMode = str;
        if ((i & 4) != 0) {
            inviteMode = "routine_pk";
        }
        int pkValueType = 0;
        if ((i & 8) != 0) {
            z2 = false;
        }
        if ((i & 32) != 0) {
            z3 = false;
        }
        c20910316lO.getClass();
        Intrinsics.checkNotNullParameter(inviteMode, "inviteMode");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (iRoom != null) {
            linkedHashMap.put("channel_id", String.valueOf(C20900316jm.LJIJJ(c20910316lO).LIZJ()));
            InterfaceC20887716hk interfaceC20887716hkLJJIFFI = C20900316jm.LJJIFFI(c20910316lO);
            if (interfaceC20887716hkLJJIFFI != null) {
                iLIZJ = interfaceC20887716hkLJJIFFI.LIZJ();
            } else {
                iLIZJ = 0;
            }
            if (C20863616dr.LIZ(iLIZJ, 4)) {
                c = 1;
            } else {
                c = 7;
            }
            if (c == 1) {
                linkedHashMap.put("anchor_cnt", "2");
                linkedHashMap.put("pk_id", String.valueOf(C20900316jm.LJJLIIIIJ(c20910316lO).LJIIJJI()));
                linkedHashMap.put("anchor_connect_status", "2");
            } else {
                InterfaceC20872216fF interfaceC20872216fFO0 = c20910316lO.getLinkInstanceService().O0();
                if (interfaceC20872216fFO0 != null && (linkUserCenter = interfaceC20872216fFO0.getLinkUserCenter()) != null) {
                    numValueOf = Integer.valueOf(linkUserCenter.LLILZ());
                } else {
                    numValueOf = null;
                }
                linkedHashMap.put("anchor_connect_status", String.valueOf(numValueOf));
            }
            String str2 = ProfileManager.VERSION;
            if (!z2) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            linkedHashMap.put("is_oncemore", obj);
            linkedHashMap.put("source", C20900316jm.LJJ(c20910316lO).LIZIZ);
            linkedHashMap.put("battle_mode", C20900316jm.LJJLIIIJLLLLLLLZ(c20910316lO).LIZLLL());
            linkedHashMap.put("invite_mode", inviteMode);
            if (!z) {
                obj2 = "0";
            } else {
                obj2 = ProfileManager.VERSION;
            }
            linkedHashMap.put("is_success", obj2);
            linkedHashMap.put("invitee_list", UserListInviteType.LIZ(C20900316jm.LJIJJ(c20910316lO).LJFF(), null));
            InterfaceC20919816mv interfaceC20919816mvLJIIIZ = C20900316jm.LJIIIZ(c20910316lO);
            if (interfaceC20919816mvLJIIIZ != null && (requestId = interfaceC20919816mvLJIIIZ.getRequestId()) != null) {
                linkedHashMap.put("request_id", requestId);
            }
            C20914616m5 c20914616m5LJI = C20900316jm.LJJLIIIJJI(c20910316lO).LJI();
            if (c20914616m5LJI != null && (iBattleSelfData2 = c20914616m5LJI.b) != null) {
                pkValueType = iBattleSelfData2.getPkValueType();
            }
            String str3 = "";
            if (pkValueType > 0 && pkValueType < 100) {
                linkedHashMap.put("customize_pk_type", String.valueOf(pkValueType));
                C20914616m5 c20914616m5LJI2 = C20900316jm.LJJLIIIJJI(c20910316lO).LJI();
                if (c20914616m5LJI2 != null && (iBattleSelfData = c20914616m5LJI2.b) != null) {
                    linkedHashMap.put("pk_time", String.valueOf(iBattleSelfData.getPkCustomDuration()));
                    linkedHashMap.put("giftvalue_exchange_rate", String.valueOf(iBattleSelfData.getPkGiftValueLevel()));
                    linkedHashMap.put("giftuv_exchange_rate", String.valueOf(iBattleSelfData.getPkUVLevel()));
                    linkedHashMap.put("ticket_exchange_rate", String.valueOf(iBattleSelfData.getPkTicketLevel()));
                    linkedHashMap.put("like_exchange_rate", String.valueOf(iBattleSelfData.getPkLikeLevel()));
                    C20914616m5 c20914616m5LJI3 = C20900316jm.LJJLIIIJJI(c20910316lO).LJI();
                    if (c20914616m5LJI3 == null || (iBattleConfigSetting = c20914616m5LJI3.c) == null || (selfSettingRate = iBattleConfigSetting.getSelfSettingRate()) == null || (string = Long.valueOf(selfSettingRate.getPkVIPRate()).toString()) == null) {
                        string = "";
                    }
                    linkedHashMap.put("membership_exchange_rate", string);
                }
                if (!z3) {
                    str2 = "0";
                }
                linkedHashMap.put("is_customized_setting", str2);
            }
            InterfaceC20912116lg interfaceC20912116lgLJJL = C20900316jm.LJJL(c20910316lO);
            if (interfaceC20912116lgLJJL != null && (battleSettings = interfaceC20912116lgLJJL.getBattleSettings()) != null && (battleConfigSetting = battleSettings.getBattleConfigSetting()) != null && (customConfig = battleConfigSetting.getCustomConfig()) != null) {
                List<IScoreElement> scoreElements = customConfig.getScoreElements();
                if (scoreElements != null) {
                    if (scoreElements.isEmpty()) {
                        strJoinToString$default = "";
                    } else {
                        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(scoreElements, 10));
                        Iterator<T> it = scoreElements.iterator();
                        while (it.hasNext()) {
                            arrayList.add(Double.valueOf(((IScoreElement) it.next()).getValueKind()));
                        }
                        strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(CollectionsKt___CollectionsKt.sorted(arrayList), Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
                        if (strJoinToString$default != null) {
                        }
                    }
                    str3 = strJoinToString$default;
                }
                linkedHashMap.put("custom_value_kinds", str3);
            }
            linkedHashMap.put("room_status", C20900316jm.LJJLIIIJLLLLLLLZ(c20910316lO).LJIIZILJ());
            C20900316jm.LJJLIIIJLLLLLLLZ(c20910316lO).LJIILLIIL(linkedHashMap);
            C1148580fsz c1148580fsz = new C1148580fsz();
            new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
            C20936016pX c20936016pX = new C20936016pX();
            c20936016pX.LIZIZ(LogCommon.ROOM);
            ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
            RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
            ScopeManager.LIZ.getClass();
            Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
            if (objLJFF != null) {
                ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_connection_play_start", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
        }
    }
}
