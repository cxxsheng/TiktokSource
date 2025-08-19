package com.bytedance.android.livesdk.chatroom.ui;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class VSMsgBoardInputConfig {
    public final String LIZ;
    public final TitleConfig LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;

    public static final class TitleConfig {
        public final int LIZ;
        public final String LIZIZ;
        public final String LIZJ;
        public final String LIZLLL;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof TitleConfig)) {
                return false;
            }
            TitleConfig titleConfig = (TitleConfig) obj;
            return this.LIZ == titleConfig.LIZ && Intrinsics.areEqual(this.LIZIZ, titleConfig.LIZIZ) && Intrinsics.areEqual(this.LIZJ, titleConfig.LIZJ) && Intrinsics.areEqual(this.LIZLLL, titleConfig.LIZLLL);
        }

        public final int hashCode() {
            int i = this.LIZ * 31;
            String str = this.LIZIZ;
            int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.LIZJ;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.LIZLLL;
            return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
        }

        public final String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("TitleConfig(titleType=");
            sb.append(this.LIZ);
            sb.append(", titleString=");
            sb.append(this.LIZIZ);
            sb.append(", titleImg=");
            sb.append(this.LIZJ);
            sb.append(", titleColor=");
            sb.append(this.LIZLLL);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final String getTitleColor() {
            return this.LIZLLL;
        }

        public final String getTitleImg() {
            return this.LIZJ;
        }

        public final String getTitleString() {
            return this.LIZIZ;
        }

        public final int getTitleType() {
            return this.LIZ;
        }

        public TitleConfig(int i, String str, String str2, String str3) {
            this.LIZ = i;
            this.LIZIZ = str;
            this.LIZJ = str2;
            this.LIZLLL = str3;
        }
    }

    public final String getBgColor() {
        return this.LIZJ;
    }

    public final String getHintText() {
        return this.LIZ;
    }

    public final String getInputBoxColor() {
        return this.LIZLLL;
    }

    public final String getInputBoxTopColor() {
        return this.LJFF;
    }

    public final String getInputTextColor() {
        return this.LJ;
    }

    public final TitleConfig getTitleConfig() {
        return this.LIZIZ;
    }

    public VSMsgBoardInputConfig(String str, TitleConfig titleConfig, String str2, String str3, String str4, String str5, String str6) {
        this.LIZ = str;
        this.LIZIZ = titleConfig;
        this.LIZJ = str2;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = str6;
    }
}
