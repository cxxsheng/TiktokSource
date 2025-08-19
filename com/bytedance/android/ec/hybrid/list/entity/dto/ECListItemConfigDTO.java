package com.bytedance.android.ec.hybrid.list.entity.dto;

import X.C589140Mwv;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Result;
import kotlin.ResultKt;

/* loaded from: classes7.dex */
public final class ECListItemConfigDTO implements Serializable {

    @SerializedName("lynx_config")
    public String lynxConfig;

    public final String getLynxConfig() {
        return this.lynxConfig;
    }

    public final String tackOutSchema() {
        try {
            String str = this.lynxConfig;
            if (str == null) {
                return null;
            }
            Gson gson = C589140Mwv.LIZ;
            return ((ECLynxConfigDTO) C589140Mwv.LIZ.fromJson(str, ECLynxConfigDTO.class)).getLynxSchema();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.hy.lis.ent1.dt.ecl23", "tacousc", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return null;
        }
    }

    public final void setLynxConfig(String str) {
        this.lynxConfig = str;
    }
}
