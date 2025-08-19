package com.bytedance.android.ec.model.response.action;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class ECDialogData {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZ;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final ECDialogContent LIZIZ;

    @SerializedName("cancel_button")
    public final ECDialogButton LIZJ;

    @SerializedName("confirm_button")
    public final ECDialogButton LIZLLL;

    @SerializedName("track_name")
    public String LJ;

    @SerializedName("event_params")
    public Map<String, String> LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ECDialogData)) {
            return false;
        }
        ECDialogData eCDialogData = (ECDialogData) obj;
        return Intrinsics.areEqual(this.LIZ, eCDialogData.LIZ) && Intrinsics.areEqual(this.LIZIZ, eCDialogData.LIZIZ) && Intrinsics.areEqual(this.LIZJ, eCDialogData.LIZJ) && Intrinsics.areEqual(this.LIZLLL, eCDialogData.LIZLLL) && Intrinsics.areEqual(this.LJ, eCDialogData.LJ) && Intrinsics.areEqual(this.LJFF, eCDialogData.LJFF);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        ECDialogContent eCDialogContent = this.LIZIZ;
        int iHashCode2 = (iHashCode + (eCDialogContent == null ? 0 : eCDialogContent.hashCode())) * 31;
        ECDialogButton eCDialogButton = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (eCDialogButton == null ? 0 : eCDialogButton.hashCode())) * 31;
        ECDialogButton eCDialogButton2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (eCDialogButton2 == null ? 0 : eCDialogButton2.hashCode())) * 31;
        String str2 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Map<String, String> map = this.LJFF;
        return iHashCode5 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECDialogData(title=");
        sb.append(this.LIZ);
        sb.append(", content=");
        sb.append(this.LIZIZ);
        sb.append(", cancelButton=");
        sb.append(this.LIZJ);
        sb.append(", confirmButton=");
        sb.append(this.LIZLLL);
        sb.append(", dialogName=");
        sb.append(this.LJ);
        sb.append(", eventParam=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ECDialogButton getCancelButton() {
        return this.LIZJ;
    }

    public final ECDialogButton getConfirmButton() {
        return this.LIZLLL;
    }

    public final ECDialogContent getContent() {
        return this.LIZIZ;
    }

    public final String getDialogName() {
        return this.LJ;
    }

    public final Map<String, String> getEventParam() {
        return this.LJFF;
    }

    public final String getTitle() {
        return this.LIZ;
    }

    public ECDialogData() {
        this(null, null, null, null, null, null);
    }

    public ECDialogData(String str, ECDialogContent eCDialogContent, ECDialogButton eCDialogButton, ECDialogButton eCDialogButton2, String str2, Map<String, String> map) {
        this.LIZ = str;
        this.LIZIZ = eCDialogContent;
        this.LIZJ = eCDialogButton;
        this.LIZLLL = eCDialogButton2;
        this.LJ = str2;
        this.LJFF = map;
    }
}
