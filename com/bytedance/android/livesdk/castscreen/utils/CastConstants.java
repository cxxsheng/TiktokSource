package com.bytedance.android.livesdk.castscreen.utils;

/* loaded from: classes34.dex */
public final class CastConstants {
    public static final /* synthetic */ int LIZ = 0;

    public enum CastUrlType {
        NONE("NONE", "none", "none", "none"),
        H264("H264", "h264", "h264", "flv264"),
        H264hls("H264hls", "h264", "h264hls", "hls264"),
        H265("H265", "bytevc1", "h265", "flv265");

        public final String encodeTypeStr;
        public final int id;
        public final String logNameStr;
        public final String nameStr;

        public final String getEncodeTypeStr() {
            return this.encodeTypeStr;
        }

        public final int getId() {
            return this.id;
        }

        public final String getLogNameStr() {
            return this.logNameStr;
        }

        public final String getNameStr() {
            return this.nameStr;
        }

        CastUrlType(String str, String str2, String str3, String str4) {
            this.id = i;
            this.encodeTypeStr = str2;
            this.nameStr = str3;
            this.logNameStr = str4;
        }
    }

    public enum EncodeType {
        UNKNOWN(""),
        H264("264"),
        BYTEVC1("bytevc1");

        public final String v;

        public final String getV() {
            return this.v;
        }

        EncodeType(String str) {
            this.v = str;
        }
    }
}
