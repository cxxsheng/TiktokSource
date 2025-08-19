package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tiktok.ttm.ttmparam.ITTMParamData;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pgS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1525210pgS extends ITTMParamData {
    public final InterfaceC1525220pgT LIZ;

    @Override // com.tiktok.ttm.ttmparam.ITTMParamData
    public final int getType() {
        return 10;
    }

    @Override // com.tiktok.ttm.ttmparam.ITTMParamData
    public final Object getInputData() {
        return MapsKt__MapsKt.emptyMap();
    }

    public C1525210pgS(InterfaceC1525220pgT params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ = params;
    }

    @Override // com.tiktok.ttm.ttmparam.ITTMParamData
    public final ITTMParamData getObjectItem(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            return C13L6.LIZ(this.LIZ.getValue(key));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.ar.str.pro4.ttm2.ArgusTTMParamData", "gobit", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // com.tiktok.ttm.ttmparam.ITTMParamData
    public final double getDoubleValue(String key, int i) {
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            Object value = this.LIZ.getValue(key);
            if (value instanceof Number) {
                return ((Number) value).doubleValue();
            }
            if (!(value instanceof Boolean) || !((Boolean) value).booleanValue()) {
                return 0.0d;
            }
            return 1.0d;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.ar.str.pro4.ttm2.ArgusTTMParamData", "gdou1va", "java/lang/Exception", ProfileManager.VERSION);
        }
        return 0.0d;
    }

    @Override // com.tiktok.ttm.ttmparam.ITTMParamData
    public final long getIntValue(String key, int i) {
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            Object value = this.LIZ.getValue(key);
            if (value instanceof Number) {
                return ((Number) value).longValue();
            }
            if (!(value instanceof Boolean) || !((Boolean) value).booleanValue()) {
                return 0L;
            }
            return 1L;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.ar.str.pro4.ttm2.ArgusTTMParamData", "gint3va", "java/lang/Exception", ProfileManager.VERSION);
        }
        return 0L;
    }

    @Override // com.tiktok.ttm.ttmparam.ITTMParamData
    public final String getStringValue(String key, int i) {
        String str;
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            Object value = this.LIZ.getValue(key);
            if (value instanceof String) {
                str = (String) value;
            } else {
                str = null;
            }
            if (str == null) {
                return "";
            }
            return str;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.ar.str.pro4.ttm2.ArgusTTMParamData", "gstrva", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    @Override // com.tiktok.ttm.ttmparam.ITTMParamData
    public final boolean replaceValue(String str, int i, Object obj) {
        if (str != null && obj != null) {
            return this.LIZ.LJLJLLL(obj, str);
        }
        return false;
    }
}
