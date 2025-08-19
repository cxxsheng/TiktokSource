package com.bytedance.android.livesdk.ktvimpl.base.component.midi;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes45.dex */
public final class KaraokeMidiScoreInfo {

    @SerializedName("refCent")
    public final float refCent;

    @SerializedName("refFrequency")
    public final float refFrequency;

    @SerializedName("refNote")
    public final float refNote;

    @SerializedName("refPitch")
    public final float refPitch;

    @SerializedName("sentenceIndex")
    public final int sentenceIndex;

    @SerializedName("sentenceScore")
    public final float sentenceScore;

    @SerializedName("songScore")
    public final float songScore;

    @SerializedName("timeMilliseconds")
    public final float timeMilliseconds;

    @SerializedName("userCent")
    public final float userCent;

    @SerializedName("userFrequency")
    public final float userFrequency;

    @SerializedName("userNote")
    public final float userNote;

    @SerializedName("userOctave")
    public final float userOctave;

    @SerializedName("userPitch")
    public final float userPitch;

    private Object[] getObjects() {
        return new Object[]{Float.valueOf(this.sentenceScore), Float.valueOf(this.songScore), Float.valueOf(this.userPitch), Float.valueOf(this.userNote), Float.valueOf(this.userCent), Float.valueOf(this.userOctave), Float.valueOf(this.userFrequency), Float.valueOf(this.refPitch), Float.valueOf(this.refNote), Float.valueOf(this.refCent), Float.valueOf(this.refFrequency), Integer.valueOf(this.sentenceIndex), Float.valueOf(this.timeMilliseconds)};
    }

    public final KaraokeMidiScoreInfo copy(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, int i, float f12) {
        return new KaraokeMidiScoreInfo(f, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, i, f12);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof KaraokeMidiScoreInfo) {
            return CheckNpe.checkEqual(((KaraokeMidiScoreInfo) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("KaraokeMidiScoreInfo:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final float getRefCent() {
        return this.refCent;
    }

    public final float getRefFrequency() {
        return this.refFrequency;
    }

    public final float getRefNote() {
        return this.refNote;
    }

    public final float getRefPitch() {
        return this.refPitch;
    }

    public final int getSentenceIndex() {
        return this.sentenceIndex;
    }

    public final float getSentenceScore() {
        return this.sentenceScore;
    }

    public final float getSongScore() {
        return this.songScore;
    }

    public final float getTimeMilliseconds() {
        return this.timeMilliseconds;
    }

    public final float getUserCent() {
        return this.userCent;
    }

    public final float getUserFrequency() {
        return this.userFrequency;
    }

    public final float getUserNote() {
        return this.userNote;
    }

    public final float getUserOctave() {
        return this.userOctave;
    }

    public final float getUserPitch() {
        return this.userPitch;
    }

    public KaraokeMidiScoreInfo(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, int i, float f12) {
        this.sentenceScore = f;
        this.songScore = f2;
        this.userPitch = f3;
        this.userNote = f4;
        this.userCent = f5;
        this.userOctave = f6;
        this.userFrequency = f7;
        this.refPitch = f8;
        this.refNote = f9;
        this.refCent = f10;
        this.refFrequency = f11;
        this.sentenceIndex = i;
        this.timeMilliseconds = f12;
    }
}
