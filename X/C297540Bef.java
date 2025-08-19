package X;

import androidx.core.view.MotionEventCompat;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.interact.model.LinkMicPlayMode;
import com.bytedance.android.livesdk.chatroom.model.interact.SelectionType;
import com.bytedance.android.livesdk.link.model.ILinkerDetail;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;

/* renamed from: X.0Bef, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C297540Bef {
    public static final List<Integer> LIZLLL() {
        C310440BzT value;
        InterfaceC1162204Zt<Set<Integer>> interfaceC1162204ZtBl1;
        Set<Integer> value2;
        List<Integer> list;
        InterfaceC1702406ep<C310440BzT> interfaceC1702406epLJIJ = C309360Bxj.LJFF().LJIJ();
        if (interfaceC1702406epLJIJ == null || (value = interfaceC1702406epLJIJ.getValue()) == null || (interfaceC1162204ZtBl1 = value.bl1()) == null || (value2 = interfaceC1162204ZtBl1.getValue()) == null || (list = CollectionsKt___CollectionsKt.toList(value2)) == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return list;
    }

    public static final String LIZIZ() {
        C310440BzT value;
        InterfaceC1162204Zt<Set<Integer>> interfaceC1162204ZtBl1;
        Set<Integer> value2;
        Sequence sequenceAsSequence;
        ArrayList arrayList = new ArrayList();
        InterfaceC1702406ep<C310440BzT> interfaceC1702406epLJIJ = C309360Bxj.LJFF().LJIJ();
        if (interfaceC1702406epLJIJ != null && (value = interfaceC1702406epLJIJ.getValue()) != null && (interfaceC1162204ZtBl1 = value.bl1()) != null && (value2 = interfaceC1162204ZtBl1.getValue()) != null && (sequenceAsSequence = CollectionsKt___CollectionsKt.asSequence(value2)) != null) {
            Iterator it = sequenceAsSequence.iterator();
            while (it.hasNext()) {
                String strLJIIIZ = LJIIIZ(((Number) it.next()).intValue());
                if (!Intrinsics.areEqual(strLJIIIZ, LiveAudienceAvatarConfig.DEFAULT)) {
                    arrayList.add(strLJIIIZ);
                }
            }
        }
        if (C309430Bxq.LJ() == 16) {
            arrayList.add("link_room");
        }
        if (arrayList.size() == 0) {
            arrayList.add(LiveAudienceAvatarConfig.DEFAULT);
        }
        return CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, "[", "]", 0, null, null, 56, null);
    }

    public static String LJIIIIZZ(Integer num) {
        return LJII(num, Integer.valueOf(TalkRoomLogUtils.LIZJ.LIZ), C309430Bxq.LIZJ());
    }

    public static final String LIZJ(IRoom iRoom) {
        ILinkerDetail linkerDetail;
        List<Long> playModes;
        ArrayList arrayList = new ArrayList();
        if (iRoom != null && (linkerDetail = iRoom.getLinkerDetail()) != null && (playModes = linkerDetail.getPlayModes()) != null) {
            Iterator<T> it = playModes.iterator();
            while (it.hasNext()) {
                String strLJIIIZ = LJIIIZ((int) ((Number) it.next()).longValue());
                if (!Intrinsics.areEqual(strLJIIIZ, LiveAudienceAvatarConfig.DEFAULT)) {
                    arrayList.add(strLJIIIZ);
                }
            }
        }
        if (C309430Bxq.LJ() == 16) {
            arrayList.add("link_room");
        }
        if (arrayList.size() == 0) {
            arrayList.add(LiveAudienceAvatarConfig.DEFAULT);
        }
        return CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, "[", "]", 0, null, null, 56, null);
    }

    public static final String LJIIIZ(int i) {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        if (i != 13) {
            if (i != 19) {
                if (i != 29) {
                    if (i != 31) {
                        if (i != 34) {
                            if (i != 42) {
                                if (i != Integer.MAX_VALUE) {
                                    if (i != 16) {
                                        if (i != 17) {
                                            if (i != 38) {
                                                if (i != 39) {
                                                    switch (i) {
                                                        case 5:
                                                            str = "boom";
                                                            break;
                                                        case 6:
                                                            str = "sing_challenge";
                                                            break;
                                                        case 7:
                                                            str = "grouppk";
                                                            break;
                                                        case 8:
                                                            str = "ksong";
                                                            break;
                                                        case 9:
                                                            str = "bgm";
                                                            break;
                                                        case 10:
                                                            str = "ktv";
                                                            break;
                                                        case 11:
                                                            str = "rechargeable_normal";
                                                            break;
                                                        default:
                                                            switch (i) {
                                                                case 21:
                                                                    str = "music";
                                                                    break;
                                                                case MotionEventCompat.AXIS_GAS /* 22 */:
                                                                    C307110Bu6 c307110Bu6 = C307100Bu5.LIZ;
                                                                    int i2 = C307100Bu5.LIZ.LIZIZ;
                                                                    if (i2 != SelectionType.NORMAL.getValue() && i2 == SelectionType.SCORING.getValue()) {
                                                                        str = "theme_event_mark";
                                                                        break;
                                                                    } else {
                                                                        str = "theme_event_normal";
                                                                        break;
                                                                    }
                                                                case MotionEventCompat.AXIS_BRAKE /* 23 */:
                                                                    str = "pk_chorus";
                                                                    break;
                                                                default:
                                                                    str = LiveAudienceAvatarConfig.DEFAULT;
                                                                    break;
                                                            }
                                                    }
                                                } else {
                                                    str = "chorus_concert";
                                                }
                                            } else {
                                                str = "zhuzhu";
                                            }
                                        } else {
                                            str = "self_discipline";
                                        }
                                    } else {
                                        str = "room_grouppk";
                                    }
                                } else {
                                    str = "order_by_user";
                                }
                            } else {
                                str = "interact_acting";
                            }
                        } else {
                            str = "guest_starwish";
                        }
                    } else {
                        str = "danmu";
                    }
                } else {
                    str = "meetgame";
                }
            } else {
                str = "request_song";
            }
        } else {
            str = "enlarge";
        }
        sb.append(str);
        sb.append("");
        return StringBuilderCache.release(sb);
    }

    public static final String LIZ(Integer num, Integer num2) {
        int iIntValue;
        InterfaceC1702406ep<DataCenter> interfaceC1702406epKb = C309360Bxj.LJIIJ().Kb();
        if (interfaceC1702406epKb != null) {
            interfaceC1702406epKb.getValue();
        }
        int iIntValue2 = 0;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        if (num2 != null) {
            iIntValue2 = num2.intValue();
        }
        if (iIntValue != 0) {
            if (iIntValue != 5) {
                if (iIntValue != 9) {
                    return "radio";
                }
                if (iIntValue2 == 61) {
                    return "chorus";
                }
                return "ktv";
            }
            if (iIntValue2 != 22) {
                return "radio";
            }
            return "party";
        }
        return "live";
    }

    public static final String LJI(Integer num, List<Integer> list) {
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter;
        Collection onlineUserList;
        Object next;
        IBaseUser user;
        if (LinkMicPlayMode.hasCPositionPlayModeWithInt(list)) {
            if (num != null && num.intValue() == 43) {
                return "double";
            }
            IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
            String idString = null;
            if (iInteractService != null && (linkUserInfoCenter = iInteractService.getLinkUserInfoCenter()) != null && (onlineUserList = linkUserInfoCenter.getOnlineUserList()) != null) {
                Iterator it = onlineUserList.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (((ILinkPlayerInfoBridge) next).isEnlarged()) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                ILinkPlayerInfoBridge iLinkPlayerInfoBridge = (ILinkPlayerInfoBridge) next;
                if (iLinkPlayerInfoBridge != null && (user = iLinkPlayerInfoBridge.getUser()) != null) {
                    idString = user.getIdString();
                }
            }
            if (Intrinsics.areEqual(idString, C309430Bxq.LIZ())) {
                return "anchor";
            }
            return "guest";
        }
        return LiveAudienceAvatarConfig.DEFAULT;
    }

    public static final String LJII(Integer num, Integer num2, List list) {
        IRoom value;
        if (num != null) {
            num.intValue();
            InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
            boolean z = false;
            if (room != null && (value = room.getValue()) != null && value.isLiveTypeAudio()) {
                z = true;
            }
            if (z) {
                if (num.intValue() == 30) {
                    return "stage_enlarge";
                }
                if (num.intValue() == 26 && num2 != null && num2.intValue() == 26) {
                    return "seat_enlarge_double";
                }
                if (!LinkMicPlayMode.hasCPositionPlayModeWithInt(list) && num.intValue() != 28) {
                    return LiveAudienceAvatarConfig.DEFAULT;
                }
                return "seat_enlarge";
            }
            int iIntValue = num.intValue();
            if (iIntValue != 2) {
                if (iIntValue != 3 && iIntValue != 6) {
                    if (iIntValue != 7) {
                        if (iIntValue != 43) {
                            if (iIntValue != 102 && iIntValue != 103) {
                                return LiveAudienceAvatarConfig.DEFAULT;
                            }
                            return "big_frame";
                        }
                    } else {
                        return "seat_fit";
                    }
                }
                return "seat_enlarge";
            }
            return "seat_fit";
        }
        return null;
    }

    public static final String LJFF(Integer num, Integer num2, List list, List list2) {
        if (num != null && num.intValue() == 26) {
            if (num2 != null && num2.intValue() == 26) {
                return "stable_double";
            }
            return "double_normal";
        }
        int i = 0;
        if (num != null && num.intValue() == 28) {
            if (list2 != null) {
                if (list2.contains(2L)) {
                    return "double_normal";
                }
                return null;
            }
            if (Intrinsics.areEqual(TalkRoomLogUtils.LJIILIIL, Boolean.TRUE)) {
                return "double_normal";
            }
            return null;
        }
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((ILinkPlayerInfoBridge) it.next()).isEnlarged()) {
                    i++;
                }
            }
            if (i == 2) {
                if (num2 != null && num2.intValue() == 26) {
                    return "stable_double";
                }
                return "double_normal";
            }
            return null;
        }
        return null;
    }

    public static String LJ(Integer num, Integer num2, List list, Integer num3, List list2, List list3, int i) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtIl1;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        if ((i & 8) != 0) {
            num3 = null;
        }
        if ((i & 16) != 0) {
            list2 = null;
        }
        if ((i & 32) != 0) {
            list3 = null;
        }
        if (num == null) {
            return null;
        }
        num.intValue();
        if (num2 == null) {
            return null;
        }
        num2.intValue();
        InterfaceC1591810rPs interfaceC1591810rPsLJIIJ = C309360Bxj.LJIIJ();
        if (interfaceC1591810rPsLJIIJ != null && (room = interfaceC1591810rPsLJIIJ.getRoom()) != null && (value = room.getValue()) != null && value.isLiveTypeAudio()) {
            return LJFF(num, num3, list2, list3);
        }
        boolean zHaveDynamicLayoutPlayMode = LinkMicPlayMode.haveDynamicLayoutPlayMode(list);
        if (!LinkMicPlayMode.hasCPositionPlayModeWithInt(list)) {
            return null;
        }
        if (num.intValue() != 43) {
            if (num.intValue() == 28) {
                C0PN5.G.getClass();
                C0PN5 c0pn5LIZ = C645310PCs.LIZ();
                if (c0pn5LIZ == null || (interfaceC1162204ZtIl1 = c0pn5LIZ.il1()) == null || !interfaceC1162204ZtIl1.getValue().booleanValue()) {
                    return null;
                }
                return "double_normal";
            }
            if (num2.intValue() == 12) {
                if (zHaveDynamicLayoutPlayMode) {
                    return "party_fit";
                }
                return "party_normal";
            }
            if (num2.intValue() != 8) {
                return null;
            }
            if (zHaveDynamicLayoutPlayMode) {
                return "video_fit";
            }
            return "video_normal";
        }
        return "double_normal";
    }
}
