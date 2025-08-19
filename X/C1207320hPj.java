package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.0hPj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public class C1207320hPj {

    @SerializedName("fold_id")
    public String foldId;

    @SerializedName("is_fold")
    public Boolean isFold;

    @SerializedName("need_save_history")
    public Integer needSaveHistory;

    public final String getFoldId() {
        return this.foldId;
    }

    public final Integer getNeedSaveHistory() {
        return this.needSaveHistory;
    }

    public final Boolean isFold() {
        return this.isFold;
    }

    public final void setFold(Boolean bool) {
        this.isFold = bool;
    }

    public final void setFoldId(String str) {
        this.foldId = str;
    }

    public final void setNeedSaveHistory(Integer num) {
        this.needSaveHistory = num;
    }

    public void updateIsFold(boolean z) {
        this.isFold = Boolean.valueOf(z);
    }
}
