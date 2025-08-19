package com.bytedance.android.live.broadcast.model;

import com.google.gson.annotations.SerializedName;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class AnchorChallengeStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AnchorChallengeStatus[] $VALUES;

    @SerializedName("ChallengeEnd")
    public static final AnchorChallengeStatus ChallengeEnd;

    @SerializedName("Challenging")
    public static final AnchorChallengeStatus Challenging;

    @SerializedName("UnChallenge")
    public static final AnchorChallengeStatus UnChallenge;

    @SerializedName("Unknown")
    public static final AnchorChallengeStatus Unknown;

    public static EnumEntries<AnchorChallengeStatus> getEntries() {
        return $ENTRIES;
    }

    public static AnchorChallengeStatus[] values() {
        return (AnchorChallengeStatus[]) $VALUES.clone();
    }

    static {
        AnchorChallengeStatus anchorChallengeStatus = new AnchorChallengeStatus("Unknown", 0);
        Unknown = anchorChallengeStatus;
        AnchorChallengeStatus anchorChallengeStatus2 = new AnchorChallengeStatus("Challenging", 1);
        Challenging = anchorChallengeStatus2;
        AnchorChallengeStatus anchorChallengeStatus3 = new AnchorChallengeStatus("ChallengeEnd", 2);
        ChallengeEnd = anchorChallengeStatus3;
        AnchorChallengeStatus anchorChallengeStatus4 = new AnchorChallengeStatus("UnChallenge", 3);
        UnChallenge = anchorChallengeStatus4;
        AnchorChallengeStatus[] anchorChallengeStatusArr = {anchorChallengeStatus, anchorChallengeStatus2, anchorChallengeStatus3, anchorChallengeStatus4};
        $VALUES = anchorChallengeStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(anchorChallengeStatusArr);
    }

    public static AnchorChallengeStatus valueOf(String str) {
        return (AnchorChallengeStatus) Enum.valueOf(AnchorChallengeStatus.class, str);
    }

    public AnchorChallengeStatus(String str, int i) {
    }
}
