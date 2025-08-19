package com.bytedance.android.livehostapi.business.depend.miniapp;

import X.C0G9Y;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class ReviewStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ReviewStatus[] $VALUES;
    public static final C0G9Y Companion;
    public static final ReviewStatus NO_REVIEW;
    public static final ReviewStatus REVIEW_PASS;
    public static final ReviewStatus REVIEW_REJECT;
    public static final ReviewStatus REVIEW_UNKNOWN;
    public final int TYPE;

    public static EnumEntries<ReviewStatus> getEntries() {
        return $ENTRIES;
    }

    public final int getTYPE() {
        return this.TYPE;
    }

    public static ReviewStatus[] values() {
        return (ReviewStatus[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.0G9Y] */
    static {
        ReviewStatus reviewStatus = new ReviewStatus("NO_REVIEW", 0, -1);
        NO_REVIEW = reviewStatus;
        ReviewStatus reviewStatus2 = new ReviewStatus("REVIEW_PASS", 1, 1);
        REVIEW_PASS = reviewStatus2;
        ReviewStatus reviewStatus3 = new ReviewStatus("REVIEW_REJECT", 2, 2);
        REVIEW_REJECT = reviewStatus3;
        ReviewStatus reviewStatus4 = new ReviewStatus("REVIEW_UNKNOWN", 3, 0);
        REVIEW_UNKNOWN = reviewStatus4;
        ReviewStatus[] reviewStatusArr = {reviewStatus, reviewStatus2, reviewStatus3, reviewStatus4};
        $VALUES = reviewStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(reviewStatusArr);
        Companion = new Object() { // from class: X.0G9Y
        };
    }

    public static ReviewStatus valueOf(String str) {
        return (ReviewStatus) Enum.valueOf(ReviewStatus.class, str);
    }

    public ReviewStatus(String str, int i, int i2) {
        this.TYPE = i2;
    }
}
