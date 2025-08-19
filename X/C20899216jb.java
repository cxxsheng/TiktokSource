package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.base.exception.IApiException;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.network.CustomApiServerException;
import com.bytedance.android.live.revlink.impl.multianchor.constants.PlayMode;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomBase;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.16jb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public class C20899216jb extends C20874116fY {
    public final InterfaceC20896516jA b;
    public final InterfaceC1487320ohL c;
    public final InterfaceC20901816k1 d;

    private final C20882316gs LJIIIIZZ() {
        InterfaceC20901816k1 interfaceC20901816k1 = this.d;
        if (interfaceC20901816k1 != null) {
            return interfaceC20901816k1.LLLLJ();
        }
        return null;
    }

    public final boolean LJIIJ() {
        C17G4 roomContext;
        InterfaceC1487320ohL interfaceC1487320ohL = this.c;
        if (interfaceC1487320ohL != null && (roomContext = interfaceC1487320ohL.getRoomContext()) != null) {
            return roomContext.Qv();
        }
        return false;
    }

    public final Map<String, Object> LJIIIZ() {
        IRoomBase iRoomBaseSF0;
        long id;
        String idString;
        IBaseUser owner;
        C17G4 roomContext;
        InterfaceC1487320ohL interfaceC1487320ohL = this.c;
        if (interfaceC1487320ohL != null && (roomContext = interfaceC1487320ohL.getRoomContext()) != null) {
            iRoomBaseSF0 = roomContext.sF0();
        } else {
            iRoomBaseSF0 = null;
        }
        IRoom iRoom = (IRoom) iRoomBaseSF0;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (iRoom != null) {
            id = iRoom.getId();
        } else {
            id = 0;
        }
        linkedHashMap.put("room_id", Long.valueOf(id));
        if (iRoom == null || (owner = iRoom.getOwner()) == null || (idString = owner.getIdString()) == null) {
            idString = "";
        }
        linkedHashMap.put("anchor_id", idString);
        return linkedHashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJFF(Map<String, Object> params) {
        Object objLIZIZ;
        long jLIZJ;
        InterfaceC20920216mz interfaceC20920216mzLJZ;
        MutableLiveData mutableLiveDataCg;
        AbstractC20956016sl abstractC20956016sl;
        C20903816kL c20903816kLN;
        Intrinsics.checkNotNullParameter(params, "params");
        params.putAll(LJIIIZ());
        C20882316gs c20882316gsLJIIIIZZ = LJIIIIZZ();
        if (c20882316gsLJIIIIZZ == null || (objLIZIZ = c20882316gsLJIIIIZZ.LIZIZ()) == null) {
            objLIZIZ = 0;
        }
        params.put("link_type", objLIZIZ);
        InterfaceC20901816k1 interfaceC20901816k1 = this.d;
        if (interfaceC20901816k1 != null && (c20903816kLN = interfaceC20901816k1.N()) != null) {
            jLIZJ = c20903816kLN.LIZJ();
        } else {
            jLIZJ = 0;
        }
        params.put("channel_id", Long.valueOf(jLIZJ));
        InterfaceC20901816k1 interfaceC20901816k12 = this.d;
        if (interfaceC20901816k12 != null && (interfaceC20920216mzLJZ = interfaceC20901816k12.LJZ()) != null && (mutableLiveDataCg = interfaceC20920216mzLJZ.Cg()) != null && (abstractC20956016sl = (AbstractC20956016sl) mutableLiveDataCg.getValue()) != null) {
            params.put("biz_type", String.valueOf(abstractC20956016sl.LIZJ));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJI(JSONObject json) {
        String str;
        long jLIZJ;
        InterfaceC20920216mz interfaceC20920216mzLJZ;
        MutableLiveData mutableLiveDataCg;
        AbstractC20956016sl abstractC20956016sl;
        C20903816kL c20903816kLN;
        Intrinsics.checkNotNullParameter(json, "json");
        C20881316gi.LJ(json, "common", new JSONObject(LJIIIZ()));
        C20882316gs c20882316gsLJIIIIZZ = LJIIIIZZ();
        String strLIZIZ = null;
        if (c20882316gsLJIIIIZZ != null) {
            strLIZIZ = c20882316gsLJIIIIZZ.LIZIZ();
        }
        C20881316gi.LIZLLL(json, "link_type", strLIZIZ);
        if (LJIIJ()) {
            str = "anchor";
        } else {
            str = "audience";
        }
        C20881316gi.LIZLLL(json, "role_type", str);
        InterfaceC20901816k1 interfaceC20901816k1 = this.d;
        if (interfaceC20901816k1 != null && (c20903816kLN = interfaceC20901816k1.N()) != null) {
            jLIZJ = c20903816kLN.LIZJ();
        } else {
            jLIZJ = 0;
        }
        C20881316gi.LIZJ(json, "channel_id", jLIZJ);
        InterfaceC20901816k1 interfaceC20901816k12 = this.d;
        if (interfaceC20901816k12 != null && (interfaceC20920216mzLJZ = interfaceC20901816k12.LJZ()) != null && (mutableLiveDataCg = interfaceC20920216mzLJZ.Cg()) != null && (abstractC20956016sl = (AbstractC20956016sl) mutableLiveDataCg.getValue()) != null) {
            C20881316gi.LIZLLL(json, "biz_type", String.valueOf(abstractC20956016sl.LIZJ));
        }
    }

    public final void LJII(Map<String, Object> params) {
        C20898916jY c20898916jYP2;
        String str;
        long jLIZJ;
        C20898916jY c20898916jYP22;
        C20898916jY c20898916jYP23;
        AbstractC20930516oe abstractC20930516oeLJ;
        C20898916jY c20898916jYP24;
        Intrinsics.checkNotNullParameter(params, "params");
        InterfaceC20901816k1 interfaceC20901816k1 = this.d;
        PlayMode playModeLIZLLL = null;
        if (interfaceC20901816k1 != null && (c20898916jYP2 = interfaceC20901816k1.p2()) != null && c20898916jYP2.LIZ() != null) {
            InterfaceC20901816k1 interfaceC20901816k12 = this.d;
            if (interfaceC20901816k12 != null && (c20898916jYP24 = interfaceC20901816k12.p2()) != null) {
                playModeLIZLLL = c20898916jYP24.LIZLLL();
            }
            params.put("pk_mode", String.valueOf(playModeLIZLLL));
            InterfaceC20901816k1 interfaceC20901816k13 = this.d;
            if (interfaceC20901816k13 == null || (c20898916jYP23 = interfaceC20901816k13.p2()) == null || (abstractC20930516oeLJ = c20898916jYP23.LJ()) == null || (str = abstractC20930516oeLJ.LIZJ) == null) {
                str = "";
            }
            params.put("pk_state", str);
            InterfaceC20901816k1 interfaceC20901816k14 = this.d;
            if (interfaceC20901816k14 != null && (c20898916jYP22 = interfaceC20901816k14.p2()) != null) {
                jLIZJ = c20898916jYP22.LIZJ();
            } else {
                jLIZJ = 0;
            }
            params.put("pk_id", Long.valueOf(jLIZJ));
        }
    }

    public final void LIZLLL(Map<String, Object> params) {
        C20875916fq c20875916fqJ2;
        String strLIZ;
        InterfaceC20941316qO interfaceC20941316qOI0;
        String idString;
        Long lValueOf;
        Intrinsics.checkNotNullParameter(params, "params");
        InterfaceC20901816k1 interfaceC20901816k1 = this.d;
        if (interfaceC20901816k1 != null && (interfaceC20941316qOI0 = interfaceC20901816k1.I0()) != null) {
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
                    lValueOf = Long.valueOf(C0AYN.LIZ(user2));
                } else {
                    lValueOf = null;
                }
                sb.append(lValueOf);
                arrayList.add(StringBuilderCache.release(sb));
            }
            params.put("online", arrayList.toString());
        }
        C20882316gs c20882316gsLJIIIIZZ = LJIIIIZZ();
        if (c20882316gsLJIIIIZZ != null && (strLIZ = c20882316gsLJIIIIZZ.LIZ()) != null) {
            params.put("load_source", strLIZ);
        }
        InterfaceC20901816k1 interfaceC20901816k12 = this.d;
        if (interfaceC20901816k12 != null && (c20875916fqJ2 = interfaceC20901816k12.j2()) != null) {
            if (c20875916fqJ2.cl1().getValue().booleanValue()) {
                params.put("app_background", Boolean.TRUE);
            } else {
                InterfaceC20887716hk value = c20875916fqJ2.bl1().getValue();
                if (value != null && value.ka()) {
                    params.put("live_background", Boolean.TRUE);
                }
            }
            params.put("room_stay_duration", Long.valueOf(System.currentTimeMillis() - c20875916fqJ2.g));
            params.put("enter_room_info", String.valueOf(c20875916fqJ2.Zk1().getValue()));
        }
        LJFF(params);
    }

    public final void LJ(JSONObject json) {
        IRoomBase iRoomBaseSF0;
        long id;
        String ownerUserIdString;
        C20903816kL c20903816kLN;
        long jLIZJ;
        String strLIZIZ;
        C20875916fq c20875916fqJ2;
        InterfaceC20941316qO interfaceC20941316qOI0;
        String idString;
        Long lValueOf;
        String strLIZ;
        C20903316kG c20903316kGLLLIIII;
        C17G4 roomContext;
        Intrinsics.checkNotNullParameter(json, "json");
        InterfaceC1487320ohL interfaceC1487320ohL = this.c;
        if (interfaceC1487320ohL != null && (roomContext = interfaceC1487320ohL.getRoomContext()) != null) {
            iRoomBaseSF0 = roomContext.sF0();
        } else {
            iRoomBaseSF0 = null;
        }
        IRoom iRoom = (IRoom) iRoomBaseSF0;
        if (iRoom != null) {
            id = iRoom.getId();
        } else {
            id = -1;
        }
        C20881316gi.LIZJ(json, "room_id", id);
        if (iRoom != null) {
            ownerUserIdString = iRoom.getOwnerUserIdString();
        } else {
            ownerUserIdString = null;
        }
        C20881316gi.LIZLLL(json, "anchor_id", ownerUserIdString);
        InterfaceC20901816k1 interfaceC20901816k1 = this.d;
        if (interfaceC20901816k1 != null) {
            c20903816kLN = interfaceC20901816k1.N();
        } else {
            c20903816kLN = null;
        }
        long jLJIIJJI = 0;
        if (c20903816kLN != null) {
            jLIZJ = c20903816kLN.LIZJ();
        } else {
            jLIZJ = 0;
        }
        C20881316gi.LIZJ(json, "channel_id", jLIZJ);
        InterfaceC20901816k1 interfaceC20901816k12 = this.d;
        if (interfaceC20901816k12 != null && (c20903316kGLLLIIII = interfaceC20901816k12.LLLIIII()) != null) {
            jLJIIJJI = c20903316kGLLLIIII.LJIIJJI();
        }
        C20881316gi.LIZJ(json, "pk_id", jLJIIJJI);
        C20882316gs c20882316gsLJIIIIZZ = LJIIIIZZ();
        if (c20882316gsLJIIIIZZ != null) {
            strLIZIZ = c20882316gsLJIIIIZZ.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        C20881316gi.LIZLLL(json, "link_type", strLIZIZ);
        C20882316gs c20882316gsLJIIIIZZ2 = LJIIIIZZ();
        if (c20882316gsLJIIIIZZ2 != null && (strLIZ = c20882316gsLJIIIIZZ2.LIZ()) != null) {
            C20881316gi.LIZLLL(json, "load_source", strLIZ);
        }
        InterfaceC20901816k1 interfaceC20901816k13 = this.d;
        if (interfaceC20901816k13 != null && (interfaceC20941316qOI0 = interfaceC20901816k13.I0()) != null) {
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
                    lValueOf = Long.valueOf(C0AYN.LIZ(user2));
                } else {
                    lValueOf = null;
                }
                sb.append(lValueOf);
                arrayList.add(StringBuilderCache.release(sb));
            }
            C20881316gi.LIZLLL(json, "online", arrayList.toString());
        }
        InterfaceC20901816k1 interfaceC20901816k14 = this.d;
        if (interfaceC20901816k14 != null && (c20875916fqJ2 = interfaceC20901816k14.j2()) != null) {
            if (c20875916fqJ2.cl1().getValue().booleanValue()) {
                C20881316gi.LJFF(json, "app_background", true);
            } else {
                InterfaceC20887716hk value = c20875916fqJ2.bl1().getValue();
                if (value != null && value.ka()) {
                    C20881316gi.LJFF(json, "live_background", true);
                }
            }
            C20881316gi.LIZJ(json, "room_stay_duration", System.currentTimeMillis() - c20875916fqJ2.g);
            C20881316gi.LIZLLL(json, "enter_room_info", String.valueOf(c20875916fqJ2.Zk1().getValue()));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZ(Map<String, Object> params) {
        InterfaceC20872216fF interfaceC20872216fFO0;
        InterfaceC20912116lg interfaceC20912116lgU1;
        C20937516pm c20937516pmLLLLLZ;
        InterfaceC20862716di interfaceC20862716diLJJZZIII;
        C20991216yR c20991216yRLJLJLJ;
        C0PA4 c0pa4;
        String roomId;
        InterfaceC20941316qO linkUserCenter;
        String idString;
        Long lValueOf;
        String idString2;
        Long lValueOf2;
        InterfaceC20920216mz interfaceC20920216mzLJZ;
        MutableLiveData mutableLiveDataCg;
        AbstractC20956016sl abstractC20956016sl;
        Intrinsics.checkNotNullParameter(params, "params");
        InterfaceC20901816k1 interfaceC20901816k1 = this.d;
        if (interfaceC20901816k1 != null && (interfaceC20920216mzLJZ = interfaceC20901816k1.LJZ()) != null && (mutableLiveDataCg = interfaceC20920216mzLJZ.Cg()) != null && (abstractC20956016sl = (AbstractC20956016sl) mutableLiveDataCg.getValue()) != null) {
            params.put("connect_state", abstractC20956016sl.toString());
            params.put("biz_type", String.valueOf(abstractC20956016sl.LIZJ));
        }
        InterfaceC20901816k1 interfaceC20901816k12 = this.d;
        if (interfaceC20901816k12 != null) {
            interfaceC20872216fFO0 = interfaceC20901816k12.O0();
        } else {
            interfaceC20872216fFO0 = null;
        }
        int i = 1;
        if (interfaceC20872216fFO0 != null && (linkUserCenter = interfaceC20872216fFO0.getLinkUserCenter()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(linkUserCenter.getOnlineUserList().size());
            sb.append('_');
            sb.append(linkUserCenter.LIZ().size());
            params.put("list_cnt", StringBuilderCache.release(sb));
            List<IAnchorLinkUser> onlineUserList = linkUserCenter.getOnlineUserList();
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(onlineUserList, 10));
            for (IAnchorLinkUser iAnchorLinkUser : onlineUserList) {
                StringBuilder sb2 = StringBuilderCache.get();
                IBaseUser user = iAnchorLinkUser.getUser();
                if (user != null) {
                    idString2 = user.getIdString();
                } else {
                    idString2 = null;
                }
                sb2.append(idString2);
                sb2.append('#');
                sb2.append(iAnchorLinkUser.getInteractId());
                sb2.append('#');
                IBaseUser user2 = iAnchorLinkUser.getUser();
                if (user2 != null) {
                    lValueOf2 = Long.valueOf(C0AYN.LIZ(user2));
                } else {
                    lValueOf2 = null;
                }
                sb2.append(lValueOf2);
                arrayList.add(StringBuilderCache.release(sb2));
            }
            params.put("online", arrayList.toString());
            List<IAnchorLinkUser> listLIZ = linkUserCenter.LIZ();
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZ, 10));
            for (IAnchorLinkUser iAnchorLinkUser2 : listLIZ) {
                StringBuilder sb3 = StringBuilderCache.get();
                IBaseUser user3 = iAnchorLinkUser2.getUser();
                if (user3 != null) {
                    idString = user3.getIdString();
                } else {
                    idString = null;
                }
                sb3.append(idString);
                sb3.append('#');
                sb3.append(iAnchorLinkUser2.getInteractId());
                sb3.append('#');
                IBaseUser user4 = iAnchorLinkUser2.getUser();
                if (user4 != null) {
                    lValueOf = Long.valueOf(C0AYN.LIZ(user4));
                } else {
                    lValueOf = null;
                }
                sb3.append(lValueOf);
                arrayList2.add(StringBuilderCache.release(sb3));
            }
            params.put("waiting", arrayList2.toString());
            List<IBaseUser> listLLILII = linkUserCenter.LLILII();
            if (!listLLILII.isEmpty()) {
                params.put("invitee_list", listLLILII.toString());
            }
        }
        InterfaceC20901816k1 interfaceC20901816k13 = this.d;
        if (interfaceC20901816k13 != null && (interfaceC20862716diLJJZZIII = interfaceC20901816k13.LJJZZIII()) != null && (c20991216yRLJLJLJ = interfaceC20862716diLJJZZIII.LJLJLJ()) != null) {
            params.put("rtc_users", c20991216yRLJLJLJ.LJJIFFI().toString());
            if (!c20991216yRLJLJLJ.LJJ().isEmpty()) {
                List<C20993716yq> listLJJ = c20991216yRLJLJLJ.LJJ();
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJJ, 10));
                for (C20993716yq c20993716yq : listLJJ) {
                    Object obj = c20993716yq.LIZ;
                    if (obj instanceof InterfaceC406280Fpf) {
                        if (!(obj instanceof C0PA4)) {
                            obj = null;
                        }
                        c0pa4 = (C0PA4) obj;
                    } else {
                        Object objLJ = ((InterfaceC20871816fB) C658270Pl8.LIZ(InterfaceC20871816fB.class)).getFactory().LJ(Reflection.getOrCreateKotlinClass(C0PA4.class), c20993716yq.LIZIZ);
                        if (!(objLJ instanceof C0PA4)) {
                            objLJ = null;
                        }
                        c0pa4 = (C0PA4) objLJ;
                    }
                    if (c0pa4 != null) {
                        roomId = c0pa4.getRoomId();
                    } else {
                        roomId = null;
                    }
                    arrayList3.add(roomId);
                }
                params.put("forward_rooms", arrayList3.toString());
            }
            params.put("linker_session_id", c20991216yRLJLJLJ.LLJJIJI());
        }
        InterfaceC20901816k1 interfaceC20901816k14 = this.d;
        if (interfaceC20901816k14 != null && (c20937516pmLLLLLZ = interfaceC20901816k14.LLLLLZ()) != null) {
            params.put("forward_info", c20937516pmLLLLLZ.d.toString());
            params.put("frame_info", c20937516pmLLLLLZ.e.toString());
        }
        InterfaceC20901816k1 interfaceC20901816k15 = this.d;
        if (interfaceC20901816k15 == null || interfaceC20901816k15.LLLLLZ() == null) {
            i = 0;
        }
        params.put("is_new_multi_channel_data", Integer.valueOf(i));
        InterfaceC20901816k1 interfaceC20901816k16 = this.d;
        if (interfaceC20901816k16 != null && (interfaceC20912116lgU1 = interfaceC20901816k16.U1()) != null && interfaceC20912116lgU1.Gh0()) {
            params.put("multi_pk", Boolean.valueOf(interfaceC20912116lgU1.Gh0()));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZJ(JSONObject json) {
        InterfaceC20872216fF interfaceC20872216fFO0;
        InterfaceC20912116lg interfaceC20912116lgU1;
        C20937516pm c20937516pmLLLLLZ;
        InterfaceC20862716di interfaceC20862716diLJJZZIII;
        C20991216yR c20991216yRLJLJLJ;
        C0PA4 c0pa4;
        String roomId;
        InterfaceC20941316qO linkUserCenter;
        String idString;
        Long lValueOf;
        String idString2;
        Long lValueOf2;
        InterfaceC20920216mz interfaceC20920216mzLJZ;
        MutableLiveData mutableLiveDataCg;
        AbstractC20956016sl abstractC20956016sl;
        Intrinsics.checkNotNullParameter(json, "json");
        InterfaceC20901816k1 interfaceC20901816k1 = this.d;
        if (interfaceC20901816k1 != null && (interfaceC20920216mzLJZ = interfaceC20901816k1.LJZ()) != null && (mutableLiveDataCg = interfaceC20920216mzLJZ.Cg()) != null && (abstractC20956016sl = (AbstractC20956016sl) mutableLiveDataCg.getValue()) != null) {
            C20881316gi.LIZLLL(json, "connect_state", abstractC20956016sl.toString());
            C20881316gi.LIZLLL(json, "biz_type", String.valueOf(abstractC20956016sl.LIZJ));
        }
        InterfaceC20901816k1 interfaceC20901816k12 = this.d;
        if (interfaceC20901816k12 != null) {
            interfaceC20872216fFO0 = interfaceC20901816k12.O0();
        } else {
            interfaceC20872216fFO0 = null;
        }
        int i = 1;
        if (interfaceC20872216fFO0 != null && (linkUserCenter = interfaceC20872216fFO0.getLinkUserCenter()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(linkUserCenter.getOnlineUserList().size());
            sb.append('_');
            sb.append(linkUserCenter.LIZ().size());
            C20881316gi.LIZLLL(json, "list_cnt", StringBuilderCache.release(sb));
            List<IAnchorLinkUser> onlineUserList = linkUserCenter.getOnlineUserList();
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(onlineUserList, 10));
            for (IAnchorLinkUser iAnchorLinkUser : onlineUserList) {
                StringBuilder sb2 = StringBuilderCache.get();
                IBaseUser user = iAnchorLinkUser.getUser();
                if (user != null) {
                    idString2 = user.getIdString();
                } else {
                    idString2 = null;
                }
                sb2.append(idString2);
                sb2.append('#');
                sb2.append(iAnchorLinkUser.getInteractId());
                sb2.append('#');
                IBaseUser user2 = iAnchorLinkUser.getUser();
                if (user2 != null) {
                    lValueOf2 = Long.valueOf(C0AYN.LIZ(user2));
                } else {
                    lValueOf2 = null;
                }
                sb2.append(lValueOf2);
                arrayList.add(StringBuilderCache.release(sb2));
            }
            C20881316gi.LIZLLL(json, "online", arrayList.toString());
            List<IAnchorLinkUser> listLIZ = linkUserCenter.LIZ();
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZ, 10));
            for (IAnchorLinkUser iAnchorLinkUser2 : listLIZ) {
                StringBuilder sb3 = StringBuilderCache.get();
                IBaseUser user3 = iAnchorLinkUser2.getUser();
                if (user3 != null) {
                    idString = user3.getIdString();
                } else {
                    idString = null;
                }
                sb3.append(idString);
                sb3.append('#');
                sb3.append(iAnchorLinkUser2.getInteractId());
                sb3.append('#');
                IBaseUser user4 = iAnchorLinkUser2.getUser();
                if (user4 != null) {
                    lValueOf = Long.valueOf(C0AYN.LIZ(user4));
                } else {
                    lValueOf = null;
                }
                sb3.append(lValueOf);
                arrayList2.add(StringBuilderCache.release(sb3));
            }
            C20881316gi.LIZLLL(json, "waiting", arrayList2.toString());
            List<IBaseUser> listLLILII = linkUserCenter.LLILII();
            if (!listLLILII.isEmpty()) {
                C20881316gi.LIZLLL(json, "invitee_list", listLLILII.toString());
            }
        }
        InterfaceC20901816k1 interfaceC20901816k13 = this.d;
        if (interfaceC20901816k13 != null && (interfaceC20862716diLJJZZIII = interfaceC20901816k13.LJJZZIII()) != null && (c20991216yRLJLJLJ = interfaceC20862716diLJJZZIII.LJLJLJ()) != null) {
            C20881316gi.LIZLLL(json, "rtc_users", c20991216yRLJLJLJ.LJJIFFI().toString());
            if (!c20991216yRLJLJLJ.LJJ().isEmpty()) {
                List<C20993716yq> listLJJ = c20991216yRLJLJLJ.LJJ();
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJJ, 10));
                for (C20993716yq c20993716yq : listLJJ) {
                    Object obj = c20993716yq.LIZ;
                    if (obj instanceof InterfaceC406280Fpf) {
                        if (!(obj instanceof C0PA4)) {
                            obj = null;
                        }
                        c0pa4 = (C0PA4) obj;
                    } else {
                        Object objLJ = ((InterfaceC20871816fB) C658270Pl8.LIZ(InterfaceC20871816fB.class)).getFactory().LJ(Reflection.getOrCreateKotlinClass(C0PA4.class), c20993716yq.LIZIZ);
                        if (!(objLJ instanceof C0PA4)) {
                            objLJ = null;
                        }
                        c0pa4 = (C0PA4) objLJ;
                    }
                    if (c0pa4 != null) {
                        roomId = c0pa4.getRoomId();
                    } else {
                        roomId = null;
                    }
                    arrayList3.add(roomId);
                }
                C20881316gi.LIZLLL(json, "forward_rooms", arrayList3.toString());
            }
        }
        InterfaceC20901816k1 interfaceC20901816k14 = this.d;
        if (interfaceC20901816k14 != null && (c20937516pmLLLLLZ = interfaceC20901816k14.LLLLLZ()) != null) {
            C20881316gi.LIZLLL(json, "forward_info", c20937516pmLLLLLZ.d.toString());
            C20881316gi.LIZLLL(json, "frame_info", c20937516pmLLLLLZ.e.toString());
        }
        InterfaceC20901816k1 interfaceC20901816k15 = this.d;
        if (interfaceC20901816k15 == null || interfaceC20901816k15.LLLLLZ() == null) {
            i = 0;
        }
        C20881316gi.LIZIZ(json, "is_new_multi_channel_data", i);
        InterfaceC20901816k1 interfaceC20901816k16 = this.d;
        if (interfaceC20901816k16 != null && (interfaceC20912116lgU1 = interfaceC20901816k16.U1()) != null && interfaceC20912116lgU1.Gh0()) {
            C20881316gi.LJFF(json, "multi_pk", interfaceC20912116lgU1.Gh0());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LJIIJJI(Throwable th, JSONObject extra) throws JSONException {
        ApiServerException apiServerException;
        String errorMsg;
        Intrinsics.checkNotNullParameter(extra, "extra");
        if (th != 0) {
            if (th instanceof CustomApiServerException) {
                CustomApiServerException customApiServerException = (CustomApiServerException) th;
                extra.put("url", customApiServerException.getUrl());
                extra.put("xTtLogId", customApiServerException.getXTtLogId());
            }
            if ((th instanceof ApiServerException) && (errorMsg = (apiServerException = (ApiServerException) th).getErrorMsg()) != null && errorMsg.length() > 0) {
                extra.put("error_code", apiServerException.getErrorCode());
                extra.put("error_msg", apiServerException.getErrorMsg());
                return;
            }
            if (th instanceof IApiException) {
                IApiException iApiException = (IApiException) th;
                extra.put("error_code", iApiException.getErrorCode());
                String message = iApiException.getMessage();
                if (message == null) {
                    return;
                }
                extra.put("error_msg", message);
                return;
            }
            if (th instanceof Exception) {
                extra.put("error_code", -1);
                String message2 = th.getMessage();
                if (message2 == null) {
                    return;
                }
                extra.put("error_msg", message2);
                return;
            }
            extra.put("error_code", -1);
            extra.put("error_msg", th.toString());
        }
    }

    public C20899216jb(InterfaceC20896516jA interfaceC20896516jA, InterfaceC1487320ohL interfaceC1487320ohL, InterfaceC20901816k1 interfaceC20901816k1) {
        this.b = interfaceC20896516jA;
        this.c = interfaceC1487320ohL;
        this.d = interfaceC20901816k1;
    }
}
