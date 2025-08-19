package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01L2, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01L2 {

    @SerializedName("region_black_list")
    public final String[] LIZ;

    @SerializedName("market_feedback_dialog_enable")
    public final int LIZIZ;

    @SerializedName("market_feedback_url")
    public final String LIZJ;

    @SerializedName("app_market_order")
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01L2)) {
            return false;
        }
        C01L2 c01l2 = (C01L2) obj;
        return Intrinsics.areEqual(this.LIZ, c01l2.LIZ) && this.LIZIZ == c01l2.LIZIZ && Intrinsics.areEqual(this.LIZJ, c01l2.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c01l2.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((Arrays.hashCode(this.LIZ) * 31) + this.LIZIZ) * 31;
        String str = this.LIZJ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PraiseDialogSettingsConfig(blackList=");
        sb.append(Arrays.toString(this.LIZ));
        sb.append(", dialogEnable=");
        sb.append(this.LIZIZ);
        sb.append(", feedbackUrl=");
        sb.append(this.LIZJ);
        sb.append(", marketOrder=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C01L2() {
        this(new String[]{""}, 1, "", "com.huawei.appmarket|com.bbk.appstore|com.heytap.market|com.oppo.market|com.xiaomi.market|com.meizu.mstore|com.tencent.android.qqdownloader|com.qihoo.appstore|com.wandoujia.phoenix2|com.baidu.appsearch|com.sogou.androidtool|com.sec.android.app.samsungapps|com.yingyonghui.market|com.hiapk.marketpho");
    }

    public C01L2(String[] blackList, int i, String str, String str2) {
        Intrinsics.checkNotNullParameter(blackList, "blackList");
        this.LIZ = blackList;
        this.LIZIZ = i;
        this.LIZJ = str;
        this.LIZLLL = str2;
    }
}
