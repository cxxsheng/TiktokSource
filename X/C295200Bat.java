package X;

import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;

/* renamed from: X.0Bat, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C295200Bat {
    public static String LIZ() {
        C310440BzT value;
        InterfaceC1162204Zt<Set<Integer>> interfaceC1162204ZtBl1;
        Set<Integer> value2;
        Sequence sequenceAsSequence;
        ArrayList arrayList = new ArrayList();
        InterfaceC1702406ep<C310440BzT> interfaceC1702406epLJIJ = C309360Bxj.LJFF().LJIJ();
        if (interfaceC1702406epLJIJ != null && (value = interfaceC1702406epLJIJ.getValue()) != null && (interfaceC1162204ZtBl1 = value.bl1()) != null && (value2 = interfaceC1162204ZtBl1.getValue()) != null && (sequenceAsSequence = CollectionsKt___CollectionsKt.asSequence(value2)) != null) {
            Iterator it = sequenceAsSequence.iterator();
            while (it.hasNext()) {
                String strLIZJ = LIZJ(((Number) it.next()).intValue());
                if (!Intrinsics.areEqual(strLIZJ, LiveAudienceAvatarConfig.DEFAULT)) {
                    arrayList.add(strLIZJ);
                }
            }
        }
        if (((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene() == 16) {
            arrayList.add("link_room");
        }
        if (arrayList.size() == 0) {
            arrayList.add(LiveAudienceAvatarConfig.DEFAULT);
        }
        return CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, "[", "]", 0, null, null, 56, null);
    }

    public static void LIZIZ(Map params) {
        Intrinsics.checkNotNullParameter(params, "params");
        InterfaceC309000Bx9 interfaceC309000Bx9GuestBattleContext = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).guestBattleContext();
        if (interfaceC309000Bx9GuestBattleContext != null && interfaceC309000Bx9GuestBattleContext.k3()) {
            ((HashMap) params).put("compete_mode", String.valueOf(interfaceC309000Bx9GuestBattleContext.IO0()));
        }
    }

    public static String LIZJ(int i) {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        if (i != 13) {
            if (i != 19) {
                if (i != 21) {
                    if (i != 23) {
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
                                                                str = LiveAudienceAvatarConfig.DEFAULT;
                                                                break;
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
                        str = "pk_chorus";
                    }
                } else {
                    str = "music";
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
}
