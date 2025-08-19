package com.bytedance.android.ec.model.promotion;

import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.PromotionBenefitLabel;
import com.xiaomi.mipush.sdk.Constants;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes7.dex */
public final class ECUILotteryInfo implements Serializable {
    public final String activityId;
    public final PromotionBenefitLabel benefitLabel;
    public String buttonLabel;
    public long buyTime;
    public String elasticTitle;
    public String jumpUrl;
    public final int lotteryType;
    public long openTime;
    public String resultLabel;
    public final ECUrlModel shortPic;
    public int taskType;
    public List<String> text;
    public int userActivityStatus;
    public String winRecordId;

    public final String getActivityId() {
        return this.activityId;
    }

    public final PromotionBenefitLabel getBenefitLabel() {
        return this.benefitLabel;
    }

    public final String getButtonLabel() {
        return this.buttonLabel;
    }

    public final long getBuyTime() {
        return this.buyTime;
    }

    public final String getElasticTitle() {
        return this.elasticTitle;
    }

    public final String getJumpUrl() {
        return this.jumpUrl;
    }

    public final int getLotteryType() {
        return this.lotteryType;
    }

    public final long getOpenTime() {
        return this.openTime;
    }

    public final String getResultLabel() {
        return this.resultLabel;
    }

    public final ECUrlModel getShortPic() {
        return this.shortPic;
    }

    public final int getTaskType() {
        return this.taskType;
    }

    public final List<String> getText() {
        return this.text;
    }

    public final int getUserActivityStatus() {
        return this.userActivityStatus;
    }

    public final String getWinRecordId() {
        return this.winRecordId;
    }

    public final boolean isNotIn() {
        if (this.userActivityStatus == 1) {
            return true;
        }
        return false;
    }

    public final boolean isLotteryFinish() {
        if (this.userActivityStatus >= 4) {
            return true;
        }
        return false;
    }

    public final boolean isScarceLottery() {
        if (this.lotteryType == 2) {
            return true;
        }
        return false;
    }

    public final boolean isScarceLotteryFinish() {
        int i = this.userActivityStatus;
        if (i != 4 && i != 7) {
            return false;
        }
        return true;
    }

    public final boolean isScarceLotteryWinNotBuy() {
        if (isScarceLottery() && this.userActivityStatus == 5) {
            return true;
        }
        return false;
    }

    public final boolean isButtonGray() {
        if (this.userActivityStatus != 7) {
            if (isScarceLottery() && this.userActivityStatus == 8) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final boolean needCountDown() {
        if ((this.userActivityStatus < 4 || (isScarceLottery() && this.userActivityStatus == 5)) && getCountDownTime() > 0) {
            return true;
        }
        return false;
    }

    public final long getCountDownTime() {
        long j;
        long jElapsedRealtime;
        if (this.userActivityStatus < 4) {
            j = this.openTime;
            jElapsedRealtime = SystemClock.elapsedRealtime();
        } else if (isScarceLottery() && this.userActivityStatus == 5) {
            j = this.buyTime;
            jElapsedRealtime = SystemClock.elapsedRealtime();
        } else {
            return 0L;
        }
        return j - jElapsedRealtime;
    }

    public final String getScarceLotteryElasticTitle() {
        String str = this.elasticTitle;
        if (str == null) {
            return null;
        }
        if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "activity_timer_placeholder", false, 2, (Object) null)) {
            String strLIZ = LIZ(getCountDownTime(), true);
            if (TextUtils.isEmpty(strLIZ)) {
                strLIZ = "00:00";
            }
            return StringsKt__StringsJVMKt.replace$default(str, "activity_timer_placeholder", strLIZ, false, 4, (Object) null);
        }
        return str;
    }

    public final void setButtonLabel(String str) {
        this.buttonLabel = str;
    }

    public final void setBuyTime(long j) {
        this.buyTime = j;
    }

    public final void setElasticTitle(String str) {
        this.elasticTitle = str;
    }

    public final void setJumpUrl(String str) {
        this.jumpUrl = str;
    }

    public final void setOpenTime(long j) {
        this.openTime = j;
    }

    public final void setResultLabel(String str) {
        this.resultLabel = str;
    }

    public final void setTaskType(int i) {
        this.taskType = i;
    }

    public final void setText(List<String> list) {
        this.text = list;
    }

    public final void setUserActivityStatus(int i) {
        this.userActivityStatus = i;
    }

    public final void setWinRecordId(String str) {
        this.winRecordId = str;
    }

    public static String LIZ(long j, boolean z) {
        if (j > 0) {
            StringBuilder sb = new StringBuilder();
            if (z && j > 3600000) {
                long j2 = j / 3600000;
                j -= 3600000 * j2;
                if (j2 <= 9) {
                    sb.append(0);
                }
                sb.append(j2);
                sb.append(Constants.COLON_SEPARATOR);
            }
            long j3 = j / 60000;
            long j4 = j - (60000 * j3);
            if (j3 <= 9) {
                sb.append(0);
            }
            sb.append(j3);
            sb.append(Constants.COLON_SEPARATOR);
            long j5 = j4 / 1000;
            if (j5 <= 9) {
                sb.append(0);
            }
            sb.append(j5);
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
        return "";
    }

    public ECUILotteryInfo(String str, int i, int i2, long j, int i3, String str2, String str3, String str4, List<String> list, String str5, ECUrlModel eCUrlModel, long j2, String str6, PromotionBenefitLabel promotionBenefitLabel) {
        this.activityId = str;
        this.lotteryType = i;
        this.taskType = i2;
        this.openTime = j;
        this.userActivityStatus = i3;
        this.winRecordId = str2;
        this.resultLabel = str3;
        this.buttonLabel = str4;
        this.text = list;
        this.jumpUrl = str5;
        this.shortPic = eCUrlModel;
        this.buyTime = j2;
        this.elasticTitle = str6;
        this.benefitLabel = promotionBenefitLabel;
    }
}
