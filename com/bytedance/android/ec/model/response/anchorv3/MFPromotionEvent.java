package com.bytedance.android.ec.model.response.anchorv3;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class MFPromotionEvent implements Serializable {

    @SerializedName("bg_icon")
    public final ECUrlModel backgroundIcon;

    @SerializedName("desc_schema")
    public final String descriptionSchema;

    @SerializedName("event_icon")
    public final ECUrlModel eventIcon;

    @SerializedName("event_status")
    public final int eventStatus;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    @SerializedName("transaction_threshold")
    public final long transactionThreshold;

    @SerializedName("user_total_transaction")
    public final long userTotalTransaction;

    public final MFPromotionEvent copy(ECUrlModel eCUrlModel, ECUrlModel eCUrlModel2, String str, long j, long j2, int i, String str2) {
        return new MFPromotionEvent(eCUrlModel, eCUrlModel2, str, j, j2, i, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MFPromotionEvent)) {
            return false;
        }
        MFPromotionEvent mFPromotionEvent = (MFPromotionEvent) obj;
        return Intrinsics.areEqual(this.backgroundIcon, mFPromotionEvent.backgroundIcon) && Intrinsics.areEqual(this.eventIcon, mFPromotionEvent.eventIcon) && Intrinsics.areEqual(this.title, mFPromotionEvent.title) && this.transactionThreshold == mFPromotionEvent.transactionThreshold && this.userTotalTransaction == mFPromotionEvent.userTotalTransaction && this.eventStatus == mFPromotionEvent.eventStatus && Intrinsics.areEqual(this.descriptionSchema, mFPromotionEvent.descriptionSchema);
    }

    public int hashCode() {
        ECUrlModel eCUrlModel = this.backgroundIcon;
        int iHashCode = (eCUrlModel == null ? 0 : eCUrlModel.hashCode()) * 31;
        ECUrlModel eCUrlModel2 = this.eventIcon;
        int iHashCode2 = (iHashCode + (eCUrlModel2 == null ? 0 : eCUrlModel2.hashCode())) * 31;
        String str = this.title;
        int iHashCode3 = str == null ? 0 : str.hashCode();
        long j = this.transactionThreshold;
        int i = (((iHashCode2 + iHashCode3) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.userTotalTransaction;
        int i2 = (((i + ((int) (j2 ^ (j2 >>> 32)))) * 31) + this.eventStatus) * 31;
        String str2 = this.descriptionSchema;
        return i2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MFPromotionEvent(backgroundIcon=");
        sb.append(this.backgroundIcon);
        sb.append(", eventIcon=");
        sb.append(this.eventIcon);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(", transactionThreshold=");
        sb.append(this.transactionThreshold);
        sb.append(", userTotalTransaction=");
        sb.append(this.userTotalTransaction);
        sb.append(", eventStatus=");
        sb.append(this.eventStatus);
        sb.append(", descriptionSchema=");
        sb.append(this.descriptionSchema);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ECUrlModel getBackgroundIcon() {
        return this.backgroundIcon;
    }

    public final String getDescriptionSchema() {
        return this.descriptionSchema;
    }

    public final ECUrlModel getEventIcon() {
        return this.eventIcon;
    }

    public final int getEventStatus() {
        return this.eventStatus;
    }

    public final String getTitle() {
        return this.title;
    }

    public final long getTransactionThreshold() {
        return this.transactionThreshold;
    }

    public final long getUserTotalTransaction() {
        return this.userTotalTransaction;
    }

    public MFPromotionEvent() {
        this(null, null, null, 0L, 0L, 0, null);
    }

    public MFPromotionEvent(ECUrlModel eCUrlModel, ECUrlModel eCUrlModel2, String str, long j, long j2, int i, String str2) {
        this.backgroundIcon = eCUrlModel;
        this.eventIcon = eCUrlModel2;
        this.title = str;
        this.transactionThreshold = j;
        this.userTotalTransaction = j2;
        this.eventStatus = i;
        this.descriptionSchema = str2;
    }
}
