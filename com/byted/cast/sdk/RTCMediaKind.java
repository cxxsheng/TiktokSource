package com.byted.cast.sdk;

import com.bytedance.ugc.glue.monitor.UGCMonitor;

/* loaded from: classes30.dex */
public class RTCMediaKind {
    public int kind;
    public static final RTCMediaKind AUDIO = new RTCMediaKind(0);
    public static final RTCMediaKind VIDEO = new RTCMediaKind(1);
    public static final RTCMediaKind SCREEN = new RTCMediaKind(2);
    public static final RTCMediaKind INVALID = new RTCMediaKind(3);
    public static String[] kinds = {"audio", UGCMonitor.TYPE_VIDEO, "screen", "invalid"};

    public int value() {
        return this.kind;
    }

    public String toString() {
        return kinds[this.kind];
    }

    public RTCMediaKind(int i) {
        this.kind = i;
    }

    public static RTCMediaKind valueOf(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return INVALID;
                }
                return SCREEN;
            }
            return VIDEO;
        }
        return AUDIO;
    }

    public static RTCMediaKind valueOf(String str) {
        if (str.equals("audio")) {
            return AUDIO;
        }
        if (str.equals(UGCMonitor.TYPE_VIDEO)) {
            return VIDEO;
        }
        if (str.equals("screen")) {
            return SCREEN;
        }
        return INVALID;
    }
}
