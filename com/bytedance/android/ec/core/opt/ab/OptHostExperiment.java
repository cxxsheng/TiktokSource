package com.bytedance.android.ec.core.opt.ab;

import kotlin.Deprecated;
import kotlin.ReplaceWith;

@Deprecated(message = "主端kapt下线，新增OptHostExperiment无法生效", replaceWith = @ReplaceWith(expression = "OptHostSetting", imports = {}))
/* loaded from: classes.dex */
public final class OptHostExperiment {
    public static final OptHostExperiment INSTANCE = new OptHostExperiment();
}
