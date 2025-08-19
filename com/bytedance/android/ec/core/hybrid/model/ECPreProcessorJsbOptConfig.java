package com.bytedance.android.ec.core.hybrid.model;

import X.C614040Nvz;
import com.bytedance.android.ec.ab.opt.OptSettingManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dataplatform.config.ExperimentEntityUtiilKt;
import com.bytedance.dataplatform.config.Setting;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECPreProcessorJsbOptConfig implements Serializable {
    public static final ECPreProcessorJsbOptConfig CONFIG;
    public static final C614040Nvz Companion = new Object() { // from class: X.0Nvz
    };

    @SerializedName("black_list")
    public final List<String> blackList;

    @SerializedName("open")
    public Integer open;

    public final ECPreProcessorJsbOptConfig copy(Integer num, List<String> list) {
        return new ECPreProcessorJsbOptConfig(num, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ECPreProcessorJsbOptConfig)) {
            return false;
        }
        ECPreProcessorJsbOptConfig eCPreProcessorJsbOptConfig = (ECPreProcessorJsbOptConfig) obj;
        return Intrinsics.areEqual(this.open, eCPreProcessorJsbOptConfig.open) && Intrinsics.areEqual(this.blackList, eCPreProcessorJsbOptConfig.blackList);
    }

    public int hashCode() {
        Integer num = this.open;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        List<String> list = this.blackList;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECPreProcessorJsbOptConfig(open=");
        sb.append(this.open);
        sb.append(", blackList=");
        sb.append(this.blackList);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> getBlackList() {
        return this.blackList;
    }

    public final Integer getOpen() {
        return this.open;
    }

    public ECPreProcessorJsbOptConfig() {
        this(1, null);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0Nvz] */
    static {
        Object eCPreProcessorJsbOptConfig = new ECPreProcessorJsbOptConfig(1, null);
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ec_preprocessor_jsb_opt", ECPreProcessorJsbOptConfig.class, eCPreProcessorJsbOptConfig, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                eCPreProcessorJsbOptConfig = OptSettingManager.getShopSetting("ec_preprocessor_jsb_opt", obj, eCPreProcessorJsbOptConfig);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ec_preprocessor_jsb_opt", ECPreProcessorJsbOptConfig.class, eCPreProcessorJsbOptConfig, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                eCPreProcessorJsbOptConfig = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.hy.ab.HybridSettingKey", "getEC_PREPROCESSOR_JSB_OPT", "java/lang/Throwable", ProfileManager.VERSION);
        }
        CONFIG = (ECPreProcessorJsbOptConfig) eCPreProcessorJsbOptConfig;
    }

    public final void setOpen(Integer num) {
        this.open = num;
    }

    public ECPreProcessorJsbOptConfig(Integer num, List<String> list) {
        this.open = num;
        this.blackList = list;
    }
}
