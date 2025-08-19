package com.bytedance.android.ec.hybrid.card.api;

import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECLynxUpdateParam {
    public static final Companion Companion = new Companion();
    public String LIZ;
    public List<String> LIZIZ;
    public Map<String, ? extends Object> LIZJ;
    public Map<String, ? extends Object> LIZLLL;
    public boolean LJ;

    public static final class Companion {
        public final ECLynxUpdateParam fromMap(Map<String, ? extends Object> dataMap) {
            Intrinsics.checkNotNullParameter(dataMap, "dataMap");
            ECLynxUpdateParam eCLynxUpdateParam = new ECLynxUpdateParam();
            eCLynxUpdateParam.LIZJ = dataMap;
            return eCLynxUpdateParam;
        }

        public final ECLynxUpdateParam fromString(String dataString) {
            Intrinsics.checkNotNullParameter(dataString, "dataString");
            ECLynxUpdateParam eCLynxUpdateParam = new ECLynxUpdateParam();
            eCLynxUpdateParam.LIZ = dataString;
            return eCLynxUpdateParam;
        }

        public final ECLynxUpdateParam fromStringAndAppendMap(String dataString, Map<String, ? extends Object> map) {
            Intrinsics.checkNotNullParameter(dataString, "dataString");
            ECLynxUpdateParam eCLynxUpdateParam = new ECLynxUpdateParam();
            eCLynxUpdateParam.LIZ = dataString;
            eCLynxUpdateParam.LIZLLL = map;
            return eCLynxUpdateParam;
        }
    }
}
