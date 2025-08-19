package com.bytedance.android.ec.common.impl.sku.repository.dto;

import X.C337200D3r;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.sdk.helper.ECSPService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SkuAddCartGuideInfo implements Serializable {
    public static final C337200D3r Companion = new Object() { // from class: X.0D3r
    };
    public static final String SHOW_DATE = "add_cart_guide_show_date";
    public static final String SHOW_TIMES = "add_cart_guide_show_times";

    @SerializedName("count_quota")
    public final Integer countQuota;

    @SerializedName("guide_text")
    public final String guideText;

    @SerializedName("guide_type")
    public final Integer guideType;

    @SerializedName("track_meta")
    public final Map<String, String> trackMeta;

    public final Integer getCountQuota() {
        return this.countQuota;
    }

    public final String getGuideText() {
        return this.guideText;
    }

    public final Integer getGuideType() {
        return this.guideType;
    }

    public final Map<String, String> getTrackMeta() {
        return this.trackMeta;
    }

    public SkuAddCartGuideInfo() {
        this(null, null, null, null);
    }

    public final boolean showInSku(Long l) {
        Integer num;
        int i;
        if (l != null) {
            l.longValue();
            if (this.countQuota != null && l.longValue() <= this.countQuota.intValue() && StringUtilsKt.isNonNullOrEmpty(this.guideText) && (num = this.guideType) != null && num.intValue() == 1) {
                try {
                    String str = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date(System.currentTimeMillis()));
                    ECSPService eCSPService = ECSPService.INSTANCE;
                    String str2 = SHOW_DATE;
                    String string = eCSPService.getString(str2, "");
                    String str3 = SHOW_TIMES;
                    int i2 = eCSPService.getInt(str3, 0);
                    if (StringUtilsKt.isNonNullOrEmpty(string) && Intrinsics.areEqual(str, string)) {
                        i = i2 + 1;
                    } else {
                        Intrinsics.checkNotNull(str);
                        eCSPService.putString(str2, str);
                        i = 1;
                    }
                    eCSPService.setInt(str3, i);
                    if (ECSettingKeys.getEC_SKU_ADD_CART_GUIDE_CONFIG().contains(String.valueOf(i))) {
                        return true;
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.e.com.im.sk.rep.dt.sku31", "sinsku", "java/lang/Exception", ProfileManager.VERSION);
                    ECExceptionMonitor.ensureNotReachHere(e);
                }
            }
        }
        return false;
    }

    public SkuAddCartGuideInfo(Integer num, String str, Integer num2, Map<String, String> map) {
        this.countQuota = num;
        this.guideText = str;
        this.guideType = num2;
        this.trackMeta = map;
    }
}
