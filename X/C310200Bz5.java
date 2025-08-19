package X;

import android.os.SystemClock;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.interactivesong.impl.InteractiveSongContext;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.core.LinkUserInfoCenterV2;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Bz5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C310200Bz5 {
    public final ILinkUserInfoCenter<ILinkPlayerInfoBridge> LIZ;
    public final C310210Bz6 LIZIZ;
    public boolean LIZJ;
    public long LIZLLL;
    public long LJ;
    public boolean LJFF;
    public boolean LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;

    public final void LIZJ() {
        if (this.LIZJ) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("release: selfIsCPosition=");
        sb.append(this.LJIIIIZZ);
        sb.append(", cPositionStart=");
        sb.append(this.LIZLLL);
        ALogger.d("CPositionDurationHelper", StringBuilderCache.release(sb));
        this.LIZ.B(this.LIZIZ);
        this.LIZJ = true;
        if (this.LJIIIIZZ && this.LIZLLL > 0) {
            LIZLLL(SystemClock.elapsedRealtime() - this.LIZLLL, this.LJI, this.LJII);
        }
        this.LIZLLL = 0L;
        this.LJIIIIZZ = false;
    }

    public static boolean LIZ(List list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((ILinkPlayerInfoBridge) obj).isEnlarged()) {
                arrayList.add(obj);
            }
        }
        if (arrayList.size() < 2 && TalkRoomLogUtils.LIZJ.LIZ != 26) {
            return false;
        }
        return true;
    }

    public final void LIZIZ(List<? extends ILinkPlayerInfoBridge> list) throws NumberFormatException {
        boolean z;
        Object next;
        Pair pair;
        String idString;
        String str;
        InterfaceC1702406ep<C0Q26> interfaceC1702406epEl1;
        C0Q26 value;
        Long lK3;
        InterfaceC1702406ep<C0Q26> interfaceC1702406epEl12;
        C0Q26 value2;
        InterfaceC1702406ep<InterfaceC306530BtA> interfaceC1702406epCl1;
        InterfaceC306530BtA value3;
        String strDf;
        String string;
        InterfaceC1162704Zy<Long> interfaceC1162704ZyBl1;
        Long value4;
        IRoom value5;
        Object next2;
        boolean zIsEnlarged;
        String idString2;
        if (this.LIZJ) {
            return;
        }
        String strLJJJJZI = C309430Bxq.LJJJJZI();
        if (strLJJJJZI != null && strLJJJJZI.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        String strLJ = null;
        if (z) {
            Boolean bool = Boolean.FALSE;
            pair = new Pair(bool, bool);
        } else {
            Iterator<T> it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    IBaseUser user = ((ILinkPlayerInfoBridge) next).getUser();
                    if (user != null) {
                        idString = user.getIdString();
                    } else {
                        idString = null;
                    }
                    if (Intrinsics.areEqual(idString, strLJJJJZI)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            ILinkPlayerInfoBridge iLinkPlayerInfoBridge = (ILinkPlayerInfoBridge) next;
            if (iLinkPlayerInfoBridge != null) {
                pair = new Pair(Boolean.TRUE, Boolean.valueOf(iLinkPlayerInfoBridge.isEnlarged()));
            } else {
                Boolean bool2 = Boolean.FALSE;
                pair = new Pair(bool2, bool2);
            }
        }
        boolean zBooleanValue = ((Boolean) pair.getFirst()).booleanValue();
        boolean zBooleanValue2 = ((Boolean) pair.getSecond()).booleanValue();
        if (this.LJIIIZ != zBooleanValue) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("online state change ");
            sb.append(this.LJIIIZ);
            sb.append(" -> ");
            sb.append(zBooleanValue);
            ALogger.d("CPositionDurationHelper", StringBuilderCache.release(sb));
            if (zBooleanValue) {
                this.LJ = 0L;
                this.LJFF = false;
            }
            this.LJIIIZ = zBooleanValue;
        }
        if (zBooleanValue2) {
            String strLIZ = C309430Bxq.LIZ();
            if (strLIZ == null) {
                strLIZ = "";
            }
            Iterator<T> it2 = list.iterator();
            while (true) {
                if (it2.hasNext()) {
                    next2 = it2.next();
                    IBaseUser user2 = ((ILinkPlayerInfoBridge) next2).getUser();
                    if (user2 != null) {
                        idString2 = user2.getIdString();
                    } else {
                        idString2 = null;
                    }
                    if (Intrinsics.areEqual(idString2, strLIZ)) {
                        break;
                    }
                } else {
                    next2 = null;
                    break;
                }
            }
            ILinkPlayerInfoBridge iLinkPlayerInfoBridge2 = (ILinkPlayerInfoBridge) next2;
            if (iLinkPlayerInfoBridge2 != null) {
                zIsEnlarged = iLinkPlayerInfoBridge2.isEnlarged();
            } else {
                zIsEnlarged = false;
            }
            this.LJI = zIsEnlarged;
            this.LJII = LIZ(list);
        }
        if (this.LJIIIIZZ != zBooleanValue2) {
            if (zBooleanValue2) {
                ALogger.d("CPositionDurationHelper", "我【成为】C位了");
                this.LIZLLL = SystemClock.elapsedRealtime();
                this.LJFF = true;
                boolean zLIZ = LIZ(list);
                InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
                if (room != null && (value5 = room.getValue()) != null && value5.isLiveTypeAudio()) {
                    strLJ = C297540Bef.LJ(C309430Bxq.LJI(), Integer.valueOf(C309430Bxq.LJ()), C309430Bxq.LIZJ(), Integer.valueOf(TalkRoomLogUtils.LIZJ.LIZ), list, null, 32);
                }
                TalkRoomLogUtils talkRoomLogUtils = TalkRoomLogUtils.LIZ;
                Intrinsics.checkNotNullParameter(list, "list");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                TalkRoomLogUtils.LJLJLLL(TalkRoomLogUtils.LJIILL(), linkedHashMap);
                TalkRoomLogUtils.LJLIIL(Integer.valueOf(TalkRoomLogUtils.LJIILL()), null, linkedHashMap);
                linkedHashMap.put("play_mode", C297540Bef.LIZIZ());
                TalkRoomLogUtils.LLFF(linkedHashMap);
                linkedHashMap.put("enlarge_user_type", TalkRoomLogUtils.LJJI());
                String strLJJJJZI2 = C309430Bxq.LJJJJZI();
                strLJJJJZI2.toString();
                linkedHashMap.put("enlarge_user_id", strLJJJJZI2);
                linkedHashMap.put("seat_num", String.valueOf(C309430Bxq.LJJJ()));
                linkedHashMap.put("enlarge_open_from", String.valueOf(TalkRoomLogUtils.LJ()));
                C309290Bxc.LIZIZ(linkedHashMap);
                if (strLJ != null) {
                    linkedHashMap.put("enlarge_show_type", strLJ);
                } else if (C309430Bxq.LJ() == 12) {
                    TalkRoomLogUtils.LJLI(linkedHashMap);
                }
                String str2 = ProfileManager.VERSION;
                if (zLIZ) {
                    linkedHashMap.put("is_double", ProfileManager.VERSION);
                }
                if (TalkRoomLogUtils.LJJIIJZLJL(list)) {
                    linkedHashMap.put("is_anchor_enlarge", ProfileManager.VERSION);
                }
                C310350BzK c310350BzK = TalkRoomLogUtils.LIZJ;
                linkedHashMap.put("current_enlarge_user_type", TalkRoomLogUtils.LJIILIIL(Integer.valueOf(c310350BzK.LIZ)));
                if (c310350BzK.LIZ == 26) {
                    linkedHashMap.put("is_empty_enlarge_seat", TalkRoomLogUtils.LJIJ());
                }
                InteractiveSongContext.x.getClass();
                InteractiveSongContext interactiveSongContextLIZIZ = C0CID.LIZIZ();
                if (interactiveSongContextLIZIZ != null && (interfaceC1702406epCl1 = interactiveSongContextLIZIZ.cl1()) != null && (value3 = interfaceC1702406epCl1.getValue()) != null && (strDf = value3.df()) != null && C0CID.LJFF()) {
                    linkedHashMap.put("play_layout", strDf);
                    C0PN5.G.getClass();
                    C0PN5 c0pn5LIZ = C645310PCs.LIZ();
                    if (c0pn5LIZ == null || (interfaceC1162704ZyBl1 = c0pn5LIZ.bl1()) == null || (value4 = interfaceC1162704ZyBl1.getValue()) == null || (string = value4.toString()) == null) {
                        string = "0";
                    }
                    linkedHashMap.put("avatar_id", string);
                    C21234217wX c21234217wX = TalkRoomLogUtils.LIZLLL;
                    c21234217wX.LIZIZ("play_layout", strDf);
                    c21234217wX.LIZIZ("play_mode", C297540Bef.LIZIZ());
                    c21234217wX.LIZIZ("avatar_id", string);
                }
                linkedHashMap.put("user_type", TalkRoomLogUtils.LJJI());
                C0PN5.G.getClass();
                C0PN5 c0pn5LIZ2 = C645310PCs.LIZ();
                if (c0pn5LIZ2 == null || (interfaceC1702406epEl12 = c0pn5LIZ2.el1()) == null || (value2 = interfaceC1702406epEl12.getValue()) == null || !value2.m0()) {
                    str2 = "0";
                }
                linkedHashMap.put("is_multiplayer", str2);
                Integer numLJI = C309430Bxq.LJI();
                if (numLJI != null && numLJI.intValue() == 28) {
                    str = "avatar";
                } else {
                    str = "classic";
                }
                linkedHashMap.put("play_layout", str);
                C0PN5 c0pn5LIZ3 = C645310PCs.LIZ();
                if (c0pn5LIZ3 != null && (interfaceC1702406epEl1 = c0pn5LIZ3.el1()) != null && (value = interfaceC1702406epEl1.getValue()) != null && (lK3 = value.k3()) != null) {
                    linkedHashMap.put("avatar_id", String.valueOf(lK3.longValue()));
                }
                C308540BwP.LIZIZ(linkedHashMap, false);
                MiddlewareLiveLogger.inst().sendLog("livesdk_live_guest_enlarge_start", linkedHashMap, IRoom.class, C274780Aj3.class);
            } else {
                ALogger.d("CPositionDurationHelper", "我【下】C位了");
                if (this.LIZLLL > 0) {
                    long jElapsedRealtime = SystemClock.elapsedRealtime() - this.LIZLLL;
                    this.LJ += jElapsedRealtime;
                    LIZLLL(jElapsedRealtime, this.LJI, this.LJII);
                    this.LIZLLL = 0L;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("lastLinkCPositionDuration=");
                sb2.append(this.LJ);
                ALogger.d("CPositionDurationHelper", StringBuilderCache.release(sb2));
            }
            this.LJIIIIZZ = zBooleanValue2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0Bz6, X.0CAI] */
    public C310200Bz5(LinkUserInfoCenterV2 userCenter, boolean z) throws NumberFormatException {
        Intrinsics.checkNotNullParameter(userCenter, "userCenter");
        this.LIZ = userCenter;
        ?? r0 = new C310010Bym<ILinkPlayerInfoBridge>() { // from class: X.0Bz6
            @Override // X.C0CAI
            public final void LJIIJ(List<ILinkPlayerInfoBridge> list) throws NumberFormatException {
                if (list != null) {
                    this.a.LIZIZ(list);
                }
            }
        };
        this.LIZIZ = r0;
        userCenter.K(r0);
        CopyOnWriteArrayList<ILinkPlayerInfoBridge> copyOnWriteArrayList = userCenter.e;
        Intrinsics.checkNotNullExpressionValue(copyOnWriteArrayList, "getOnlineUserList(...)");
        LIZIZ(copyOnWriteArrayList);
    }

    public static void LIZLLL(long j, boolean z, boolean z2) throws NumberFormatException {
        boolean z3;
        String strLJ;
        String str;
        InterfaceC1702406ep<C0Q26> interfaceC1702406epEl1;
        C0Q26 value;
        Long lK3;
        InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ;
        InterfaceC312270C5u value2;
        C312290C5w c312290C5wLIZJ;
        IRoom value3;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("我的C位时长：");
        sb.append(j);
        ALogger.d("CPositionDurationHelper", StringBuilderCache.release(sb));
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null && (value3 = room.getValue()) != null && value3.isLiveTypeAudio()) {
            z3 = true;
        } else {
            z3 = false;
        }
        Integer numValueOf = null;
        if (z3) {
            strLJ = C297540Bef.LJ(C309430Bxq.LJI(), Integer.valueOf(C309430Bxq.LJ()), C309430Bxq.LIZJ(), Integer.valueOf(TalkRoomLogUtils.LIZJ.LIZ), null, null, 48);
        } else {
            strLJ = null;
        }
        TalkRoomLogUtils talkRoomLogUtils = TalkRoomLogUtils.LIZ;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        TalkRoomLogUtils.LJLJLLL(TalkRoomLogUtils.LJIILL(), linkedHashMap);
        TalkRoomLogUtils.LJLIIL(Integer.valueOf(TalkRoomLogUtils.LJIILL()), null, linkedHashMap);
        linkedHashMap.put("play_mode", C297540Bef.LIZIZ());
        TalkRoomLogUtils.LLFF(linkedHashMap);
        linkedHashMap.put("duration", String.valueOf((j + LivePhotoEditExperiments.DEFAULT) / 1000));
        C310350BzK c310350BzK = TalkRoomLogUtils.LIZJ;
        linkedHashMap.put("current_enlarge_user_type", TalkRoomLogUtils.LJIILIIL(Integer.valueOf(c310350BzK.LIZ)));
        if (c310350BzK.LIZ == 26) {
            linkedHashMap.put("is_empty_enlarge_seat", TalkRoomLogUtils.LJIJ());
        }
        linkedHashMap.put("enlarge_user_type", TalkRoomLogUtils.LJJI());
        String strLJJJJZI = C309430Bxq.LJJJJZI();
        strLJJJJZI.toString();
        linkedHashMap.put("enlarge_user_id", strLJJJJZI);
        linkedHashMap.put("enlarge_open_from", String.valueOf(TalkRoomLogUtils.LJ()));
        C309290Bxc.LIZIZ(linkedHashMap);
        if (strLJ != null) {
            linkedHashMap.put("enlarge_show_type", strLJ);
        } else if (C309430Bxq.LJ() == 12) {
            TalkRoomLogUtils.LJLI(linkedHashMap);
        }
        String str2 = ProfileManager.VERSION;
        if (z2) {
            linkedHashMap.put("is_double", ProfileManager.VERSION);
        }
        if (z) {
            linkedHashMap.put("is_anchor_enlarge", ProfileManager.VERSION);
        }
        C21234217wX c21234217wX = TalkRoomLogUtils.LIZLLL;
        if (!c21234217wX.LIZ.isEmpty()) {
            Object obj = c21234217wX.get("play_layout");
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
            linkedHashMap.put("play_layout", obj);
            Object obj2 = c21234217wX.get("play_mode");
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
            linkedHashMap.put("play_mode", obj2);
            Object obj3 = c21234217wX.get("avatar_id");
            Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.String");
            linkedHashMap.put("avatar_id", obj3);
            c21234217wX.LIZ.clear();
        }
        linkedHashMap.put("user_type", TalkRoomLogUtils.LJJI());
        C0PN5.G.getClass();
        C0PN5 c0pn5LIZ = C645310PCs.LIZ();
        if (c0pn5LIZ == null || !c0pn5LIZ.w) {
            str2 = "0";
        }
        linkedHashMap.put("is_multiplayer", str2);
        Integer numLJI = C309430Bxq.LJI();
        C0C62 c0c62LJFF = C309360Bxj.LJFF();
        if (c0c62LJFF != null && (interfaceC1702406epLJJ = c0c62LJFF.LJJ()) != null && (value2 = interfaceC1702406epLJJ.getValue()) != null && (c312290C5wLIZJ = value2.LIZJ()) != null) {
            numValueOf = Integer.valueOf(c312290C5wLIZJ.LIZIZ);
        }
        if ((numLJI != null && numLJI.intValue() == 28) || (numValueOf != null && numValueOf.intValue() == 28)) {
            str = "avatar";
        } else {
            str = "classic";
        }
        linkedHashMap.put("play_layout", str);
        C0PN5 c0pn5LIZ2 = C645310PCs.LIZ();
        if (c0pn5LIZ2 != null && (interfaceC1702406epEl1 = c0pn5LIZ2.el1()) != null && (value = interfaceC1702406epEl1.getValue()) != null && (lK3 = value.k3()) != null) {
            linkedHashMap.put("avatar_id", String.valueOf(lK3.longValue()));
        }
        String strLJIIIIZZ = C297540Bef.LJIIIIZZ(numValueOf);
        if (strLJIIIIZZ != null) {
            linkedHashMap.put("layout_type", strLJIIIIZZ);
        }
        C308540BwP.LIZIZ(linkedHashMap, false);
        MiddlewareLiveLogger.inst().sendLog("livesdk_live_guest_enlarge_over", linkedHashMap, IRoom.class, C274780Aj3.class);
    }
}
