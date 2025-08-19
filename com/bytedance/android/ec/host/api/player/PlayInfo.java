package com.bytedance.android.ec.host.api.player;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes53.dex */
public final class PlayInfo {
    public static final Companion Companion = new Companion();
    public static final Map<String, String> videoSizeTypeRecorder = new LinkedHashMap();
    public final boolean autoPlay;
    public final String backupUrl;
    public final long duration;
    public final Object extraInfo;
    public final long height;
    public long initialStartTimeMs;
    public boolean isMute;
    public final String itemId;
    public final boolean keepPosition;
    public final boolean needAddCookie;
    public final boolean needCenterCorp;
    public final String playAddress;
    public final String posterUrl;
    public boolean repeat;
    public final Integer sourceType;
    public final String videoId;
    public final long width;

    public final PlayInfo copy(String str, String str2, String str3, long j, long j2, long j3, String str4, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, Integer num, boolean z6, long j4, String str5, Object obj) {
        return new PlayInfo(str, str2, str3, j, j2, j3, str4, z, z2, z3, z4, z5, num, z6, j4, str5, obj);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PlayInfo)) {
            return false;
        }
        PlayInfo playInfo = (PlayInfo) obj;
        return Intrinsics.areEqual(this.playAddress, playInfo.playAddress) && Intrinsics.areEqual(this.backupUrl, playInfo.backupUrl) && Intrinsics.areEqual(this.videoId, playInfo.videoId) && this.width == playInfo.width && this.height == playInfo.height && this.duration == playInfo.duration && Intrinsics.areEqual(this.posterUrl, playInfo.posterUrl) && this.autoPlay == playInfo.autoPlay && this.isMute == playInfo.isMute && this.repeat == playInfo.repeat && this.keepPosition == playInfo.keepPosition && this.needCenterCorp == playInfo.needCenterCorp && Intrinsics.areEqual(this.sourceType, playInfo.sourceType) && this.needAddCookie == playInfo.needAddCookie && this.initialStartTimeMs == playInfo.initialStartTimeMs && Intrinsics.areEqual(this.itemId, playInfo.itemId) && Intrinsics.areEqual(this.extraInfo, playInfo.extraInfo);
    }

    public int hashCode() {
        String str = this.playAddress;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.backupUrl;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.videoId;
        int iHashCode3 = str3 == null ? 0 : str3.hashCode();
        long j = this.width;
        int i = (((iHashCode2 + iHashCode3) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.height;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.duration;
        int i3 = (i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        String str4 = this.posterUrl;
        int iHashCode4 = (((((((((((i3 + (str4 == null ? 0 : str4.hashCode())) * 31) + (this.autoPlay ? 1231 : 1237)) * 31) + (this.isMute ? 1231 : 1237)) * 31) + (this.repeat ? 1231 : 1237)) * 31) + (this.keepPosition ? 1231 : 1237)) * 31) + (this.needCenterCorp ? 1231 : 1237)) * 31;
        Integer num = this.sourceType;
        int iHashCode5 = (((iHashCode4 + (num == null ? 0 : num.hashCode())) * 31) + (this.needAddCookie ? 1231 : 1237)) * 31;
        long j4 = this.initialStartTimeMs;
        int i4 = (iHashCode5 + ((int) (j4 ^ (j4 >>> 32)))) * 31;
        String str5 = this.itemId;
        int iHashCode6 = (i4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Object obj = this.extraInfo;
        return iHashCode6 + (obj != null ? obj.hashCode() : 0);
    }

    public String toString() {
        return "PlayInfo(playAddress=" + this.playAddress + ", backupUrl=" + this.backupUrl + ", videoId=" + this.videoId + ", width=" + this.width + ", height=" + this.height + ", duration=" + this.duration + ", posterUrl=" + this.posterUrl + ", autoPlay=" + this.autoPlay + ", isMute=" + this.isMute + ", repeat=" + this.repeat + ", keepPosition=" + this.keepPosition + ", needCenterCorp=" + this.needCenterCorp + ", sourceType=" + this.sourceType + ", needAddCookie=" + this.needAddCookie + ", initialStartTimeMs=" + this.initialStartTimeMs + ", itemId=" + this.itemId + ", extraInfo=" + this.extraInfo + ')';
    }

    public static final class Companion {
        public final Map<String, String> getVideoSizeTypeRecorder() {
            return PlayInfo.videoSizeTypeRecorder;
        }

        public final void clearRecord() {
            getVideoSizeTypeRecorder().clear();
        }

        public final String getVideoSizeByEventGroupType(String str) {
            if (str == null) {
                return null;
            }
            return getVideoSizeTypeRecorder().get(str);
        }

        public final PlayInfo getPlayInfo(HashMap<?, ?> map) {
            String str;
            String str2;
            String str3;
            Long longOrNull;
            long jLongValue;
            Long l;
            String str4;
            Long longOrNull2;
            long jLongValue2;
            String str5;
            Long longOrNull3;
            long jLongValue3;
            String str6;
            String str7;
            boolean zBooleanValue;
            Boolean bool;
            Integer num;
            Integer num2;
            Integer num3;
            if (map == null) {
                return null;
            }
            Object obj = map.get("main_url");
            if (!(obj instanceof String) || (str = (String) obj) == null) {
                return null;
            }
            Object obj2 = map.get("backup_url");
            if (obj2 instanceof String) {
                str2 = (String) obj2;
            } else {
                str2 = null;
            }
            if (map.get("duration") instanceof Integer) {
                Object obj3 = map.get("duration");
                if (!(obj3 instanceof Integer) || (num3 = (Integer) obj3) == null) {
                    return null;
                }
                jLongValue = num3.intValue();
            } else if (map.get("duration") instanceof Long) {
                Object obj4 = map.get("duration");
                if (!(obj4 instanceof Long) || (l = (Long) obj4) == null) {
                    return null;
                }
                jLongValue = l.longValue();
            } else {
                if (map.get("duration") instanceof String) {
                    Object obj5 = map.get("duration");
                    if ((obj5 instanceof String) && (str3 = (String) obj5) != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str3)) != null) {
                        jLongValue = longOrNull.longValue();
                    }
                }
                return null;
            }
            if (map.get("width") instanceof Integer) {
                Object obj6 = map.get("width");
                if (!(obj6 instanceof Integer) || (num2 = (Integer) obj6) == null) {
                    return null;
                }
                jLongValue2 = num2.intValue();
            } else {
                if (map.get("width") instanceof String) {
                    Object obj7 = map.get("width");
                    if ((obj7 instanceof String) && (str4 = (String) obj7) != null && (longOrNull2 = StringsKt__StringNumberConversionsKt.toLongOrNull(str4)) != null) {
                        jLongValue2 = longOrNull2.longValue();
                    }
                }
                return null;
            }
            if (map.get("height") instanceof Integer) {
                Object obj8 = map.get("height");
                if (!(obj8 instanceof Integer) || (num = (Integer) obj8) == null) {
                    return null;
                }
                jLongValue3 = num.intValue();
            } else {
                if (map.get("height") instanceof String) {
                    Object obj9 = map.get("height");
                    if ((obj9 instanceof String) && (str5 = (String) obj9) != null && (longOrNull3 = StringsKt__StringNumberConversionsKt.toLongOrNull(str5)) != null) {
                        jLongValue3 = longOrNull3.longValue();
                    }
                }
                return null;
            }
            Object obj10 = map.get("vid");
            if (!(obj10 instanceof String) || (str6 = (String) obj10) == null) {
                return null;
            }
            Object obj11 = map.get("poster_url");
            if (obj11 instanceof String) {
                str7 = (String) obj11;
            } else {
                str7 = null;
            }
            Object obj12 = map.get("need_add_cookie");
            if ((obj12 instanceof Boolean) && (bool = (Boolean) obj12) != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = false;
            }
            return new PlayInfo(str, str2, str6, jLongValue2, jLongValue3, jLongValue, str7, false, true, false, false, false, null, zBooleanValue, 0L, null, null);
        }

        public final PlayInfo from(String str, String str2, String str3, boolean z, boolean z2, boolean z3, boolean z4) {
            String str4 = str;
            String str5 = "";
            if (str4 == null) {
                str4 = "";
            }
            if (str2 != null) {
                str5 = str2;
            }
            return new PlayInfo(str4, null, str5, -1L, -1L, -1L, str3, z, z2, z3, z4, false, null, false, 0L, null, null);
        }
    }

    public final boolean getAutoPlay() {
        return this.autoPlay;
    }

    public final String getBackupUrl() {
        return this.backupUrl;
    }

    public final long getDuration() {
        return this.duration;
    }

    public final Object getExtraInfo() {
        return this.extraInfo;
    }

    public final long getHeight() {
        return this.height;
    }

    public final long getInitialStartTimeMs() {
        return this.initialStartTimeMs;
    }

    public final String getItemId() {
        return this.itemId;
    }

    public final boolean getKeepPosition() {
        return this.keepPosition;
    }

    public final boolean getNeedAddCookie() {
        return this.needAddCookie;
    }

    public final boolean getNeedCenterCorp() {
        return this.needCenterCorp;
    }

    public final String getPlayAddress() {
        return this.playAddress;
    }

    public final String getPosterUrl() {
        return this.posterUrl;
    }

    public final boolean getRepeat() {
        return this.repeat;
    }

    public final Integer getSourceType() {
        return this.sourceType;
    }

    public final String getVideoId() {
        return this.videoId;
    }

    public final long getWidth() {
        return this.width;
    }

    public final boolean isMute() {
        return this.isMute;
    }

    public final boolean horizontalOrientation() {
        if (this.width > this.height) {
            return true;
        }
        return false;
    }

    public final void setInitialStartTimeMs(long j) {
        this.initialStartTimeMs = j;
    }

    public final void setMute(boolean z) {
        this.isMute = z;
    }

    public final void setRepeat(boolean z) {
        this.repeat = z;
    }

    public final String getVideoSizeType(String str) {
        long j = this.height;
        String str2 = "others";
        if (j != 0) {
            float f = this.width / j;
            if (f == 1.0f) {
                str2 = "1_1";
            } else if (f == 0.75f) {
                str2 = "3_4";
            } else if (f == 1.7777778f) {
                str2 = "16_9";
            } else if (f == 0.5625f) {
                str2 = "9_16";
            }
        }
        if (str != null) {
            videoSizeTypeRecorder.put(str, str2);
        }
        return str2;
    }

    public PlayInfo(String str, String str2, String str3, long j, long j2, long j3, String str4, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, Integer num, boolean z6, long j4, String str5, Object obj) {
        this.playAddress = str;
        this.backupUrl = str2;
        this.videoId = str3;
        this.width = j;
        this.height = j2;
        this.duration = j3;
        this.posterUrl = str4;
        this.autoPlay = z;
        this.isMute = z2;
        this.repeat = z3;
        this.keepPosition = z4;
        this.needCenterCorp = z5;
        this.sourceType = num;
        this.needAddCookie = z6;
        this.initialStartTimeMs = j4;
        this.itemId = str5;
        this.extraInfo = obj;
    }
}
