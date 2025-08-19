package com.bytedance.android.live.liveinteract.plantform.constants;

import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import java.util.Map;

/* loaded from: classes16.dex */
public class LinkmicScene {
    public static boolean containMultiLinkScene(IRoom iRoom) {
        Map<String, Long> linkMap;
        if (iRoom == null || (linkMap = iRoom.getLinkMap()) == null) {
            return false;
        }
        if (!linkMap.containsKey(String.valueOf(4)) && !linkMap.containsKey(String.valueOf(5)) && !linkMap.containsKey(String.valueOf(8)) && !linkMap.containsKey(String.valueOf(9)) && !linkMap.containsKey(String.valueOf(12)) && !linkMap.containsKey(String.valueOf(16))) {
            return false;
        }
        return true;
    }
}
