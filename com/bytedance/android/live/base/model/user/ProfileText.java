package com.bytedance.android.live.base.model.user;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes16.dex */
public class ProfileText {

    @SerializedName("pieces")
    public List<ProfileTextPiece> pieces;

    public List<ProfileTextPiece> getPieces() {
        return this.pieces;
    }

    public int imagePiecesCount() {
        if (this.pieces == null) {
            return 0;
        }
        int i = 0;
        for (int i2 = 0; i2 < this.pieces.size(); i2++) {
            if (this.pieces.get(i2).type == ProfileTextPiece.PIECE_TYPE_IMAGE) {
                i++;
            }
        }
        return i;
    }

    public void setPieces(List<ProfileTextPiece> list) {
        this.pieces = list;
    }
}
