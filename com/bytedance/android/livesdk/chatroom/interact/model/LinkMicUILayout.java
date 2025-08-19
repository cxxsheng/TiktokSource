package com.bytedance.android.livesdk.chatroom.interact.model;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes52.dex */
public class LinkMicUILayout {
    public static final List<Integer> LIZ = new ArrayList<Integer>() { // from class: com.bytedance.android.livesdk.chatroom.interact.model.LinkMicUILayout.1
        {
            add(0);
            add(1);
            add(2);
            add(3);
            add(4);
            add(5);
            add(6);
            add(7);
            add(8);
            add(9);
            add(51);
            add(56);
            add(57);
            add(58);
        }
    };

    public static int getVideoTalkLayout(int i, boolean z) {
        if (i == 12) {
            return z ? 2 : 5;
        }
        if (i == 8) {
            return z ? 7 : 1;
        }
        return 0;
    }

    public static boolean isCPosition(int i) {
        return i == 3 || i == 6 || i == 11 || i == 12 || i == 3 || i == 109 || i == 110 || i == 111 || i == 112 || i == 43;
    }

    public static boolean isDynamicFloatWindow(int i) {
        return i == 7;
    }

    public static boolean isDynamicWindow(int i) {
        return i == 7 || i == 2 || i == 15 || i == 113;
    }

    public static boolean isEqualEnlarge2Float(int i) {
        return i == 109 || i == 110 || i == 111 || i == 112;
    }

    public static boolean isNewDynamicEqualWindow(int i) {
        return i == 102 || i == 103 || i == 104 || i == 105 || i == 106 || i == 107 || i == 108 || i == 5;
    }

    public static boolean isVoiceChat1v8(int i) {
        return i == 21 || i == 27;
    }

    public static boolean isSupportVideoUILayout(int i) {
        return ((ArrayList) LIZ).contains(Integer.valueOf(i));
    }
}
