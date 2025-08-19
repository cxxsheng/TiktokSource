package com.bytedance.android.ec.hybrid.data;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes7.dex */
public interface INetworkExtraApplier {
    Map<String, Object> LIZ(List<String> list);

    Map<String, Object> LIZIZ(String str, String str2);

    Map<String, Object> LIZJ(String str, String str2, Map<String, Object> map);

    Map<String, Object> LIZLLL(String str, Map<String, Object> map);

    void LJ(String str, Map map);

    Map<String, String> getExtraHeader(String str);

    Map<String, Object> getExtraParams(String str);

    /* renamed from: com.bytedance.android.ec.hybrid.data.INetworkExtraApplier$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static void $default$dealParamsWithApiKey(INetworkExtraApplier iNetworkExtraApplier, String str, Map map) {
        }

        public static Map $default$getExtraHeader(INetworkExtraApplier iNetworkExtraApplier, String str) {
            return new HashMap();
        }

        public static Map $default$getStorageData(INetworkExtraApplier iNetworkExtraApplier, List list) {
            return new HashMap();
        }

        public static Map $default$getExtraParams(INetworkExtraApplier iNetworkExtraApplier, String str) {
            return new HashMap();
        }

        public static Map $default$getDynamicParams(INetworkExtraApplier iNetworkExtraApplier, String str, Map map) {
            return new HashMap();
        }

        public static Map $default$getDynamicParamsFromNative(INetworkExtraApplier iNetworkExtraApplier, String str, String str2) {
            return new HashMap();
        }

        public static Map $default$getExtraParams(INetworkExtraApplier iNetworkExtraApplier, String str, String str2, Map map) {
            return new HashMap();
        }
    }
}
