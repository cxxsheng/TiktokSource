package com.bytedance.android.live.base.model.user;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes16.dex */
public class ProfileTextPiece {
    public static int ALIGNMENT_BOTTOM = 0;
    public static int ALIGNMENT_CENTER = 1;
    public static int ALIGNMENT_TOP = 2;
    public static int PIECE_TYPE_IMAGE = 2;
    public static int PIECE_TYPE_STRING = 1;

    @SerializedName("alignment")
    public int alignment;

    @SerializedName("image_value")
    public ProfileTextPieceImage imageValue;

    @SerializedName("string_value")
    public ProfileTextPieceString stringValue;

    @SerializedName("type")
    public int type;

    public int getAlignment() {
        return this.alignment;
    }

    public ProfileTextPieceImage getImageValue() {
        return this.imageValue;
    }

    public ProfileTextPieceString getStringValue() {
        return this.stringValue;
    }

    public int getType() {
        return this.type;
    }

    public void setAlignment(int i) {
        this.alignment = i;
    }

    public void setImageValue(ProfileTextPieceImage profileTextPieceImage) {
        this.imageValue = profileTextPieceImage;
    }

    public void setStringValue(ProfileTextPieceString profileTextPieceString) {
        this.stringValue = profileTextPieceString;
    }

    public void setType(int i) {
        this.type = i;
    }
}
