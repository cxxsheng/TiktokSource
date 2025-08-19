package X;

import androidx.core.view.MotionEventCompat;
import com.bytedance.android.livesdkapi.depend.model.live.LinkerDetail;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.live.log.LiveLogParam;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Bay, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C295250Bay {
    public static final String LIZIZ(Room room) {
        List<Long> list;
        String str;
        ArrayList arrayList = new ArrayList();
        if (room != null) {
            LinkerDetail linkerDetail = room.linkerDetail;
            if (linkerDetail != null && (list = linkerDetail.playModes) != null) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    int iLongValue = (int) ((Long) it.next()).longValue();
                    if (iLongValue != 21) {
                        if (iLongValue != Integer.MAX_VALUE) {
                            switch (iLongValue) {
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
                                case 12:
                                    str = "rechargeable_auction";
                                    break;
                                default:
                                    switch (iLongValue) {
                                        case 16:
                                            str = "room_grouppk";
                                            break;
                                        case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                                            str = "self_discipline";
                                            break;
                                        case 18:
                                            str = "battle";
                                            break;
                                        default:
                                            str = LiveAudienceAvatarConfig.DEFAULT;
                                            break;
                                    }
                            }
                        } else {
                            str = "order_by_user";
                        }
                    } else {
                        str = "music";
                    }
                    if (!Intrinsics.areEqual(str, LiveAudienceAvatarConfig.DEFAULT)) {
                        arrayList.add(str);
                    }
                }
            }
            if (room != null && room.linkMicScene == 16) {
                arrayList.add("link_room");
            }
        }
        if (arrayList.size() == 0) {
            arrayList.add(LiveAudienceAvatarConfig.DEFAULT);
        }
        return CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, "[", "]", 0, null, null, 56, null);
    }

    public static final void LIZ(Room room, LiveLogParam param) {
        String str;
        Intrinsics.checkNotNullParameter(param, "param");
        if (room != null) {
            param.LIZJ("play_mode", LIZIZ(room));
            LinkerDetail linkerDetail = room.linkerDetail;
            if (linkerDetail == null || (str = linkerDetail.functionType2) == null) {
                str = "live";
            }
            param.LIZJ("function_type2", str);
            Map<String, Long> map = room.linkMap;
            if (map != null) {
                if (map.containsKey(GeckoXAdapter.DEFAULT_BUCKET_ID)) {
                    param.LIZJ("function_type", "ktv");
                    return;
                }
                if (room.linkMap.containsKey("0")) {
                    param.LIZJ("function_type", "live");
                    return;
                }
                if (room.linkMap.containsKey("5")) {
                    param.LIZJ("function_type", "radio");
                    return;
                }
                if (room.linkMap.containsKey("8")) {
                    param.LIZJ("function_type", "radio");
                } else if (room.linkMap.containsKey("12")) {
                    param.LIZJ("function_type", "party");
                } else {
                    param.LIZJ("function_type", "live");
                }
            }
        }
    }
}
