package com.bytedance.android.live.base.model.message;

/* loaded from: classes27.dex */
public enum PieceType {
    UNKNOWN(0, ""),
    STRING(1, "string"),
    USER(11, "user"),
    GIFT(12, "gift"),
    HEART(13, "heart"),
    PATTERN_REF(14, "pref"),
    IMAGE(15, "image");

    public int pieceType;
    public String tag;

    public int getPieceType() {
        return this.pieceType;
    }

    public String getTag() {
        return this.tag;
    }

    PieceType(int i, String str) {
        this.pieceType = i;
        this.tag = str;
    }
}
