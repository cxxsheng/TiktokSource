package com.bytedance.android.horizon.base.model;

import com.ss.android.ugc.aweme.horizon.model.CommonHorizonModel;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public abstract class HorizonModel {
    public HorizonParams LIZ;
    public boolean LIZIZ;

    public abstract Map<String, BizModelData> LIZIZ();

    public abstract List<HorizonStruct> LIZJ();

    public final BizModelData LIZ(String str) {
        if (str != null) {
            return (BizModelData) ((LinkedHashMap) ((CommonHorizonModel) this).LJI).get(str);
        }
        return null;
    }

    public final void putBizData(String key, BizModelData data) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(data, "data");
        LIZIZ().put(key, data);
    }
}
