package com.bytedance.android.livesdk.config;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes52.dex */
public final class FunctionType2Config {
    public static final /* synthetic */ int LIZJ = 0;

    @SerializedName("need_change_uilayout")
    public List<Integer> LIZ = new ArrayList();

    @SerializedName("target_function_type")
    public Map<String, String> LIZIZ = new HashMap();

    public final List<Integer> getNeedChangeUiLayout() {
        return this.LIZ;
    }

    public final Map<String, String> getTargetFunctionType() {
        return this.LIZIZ;
    }
}
