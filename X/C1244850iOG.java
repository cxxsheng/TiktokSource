package X;

import android.content.ClipData;
import com.bytedance.timon.pipeline.TimonEntity;
import com.bytedance.timon.pipeline.TimonSystem;
import com.bytedance.timonbase.sensitive.detect.cacher.ISensitiveContentCache;
import com.bytedance.timonbase.sensitive.detect.cacher.TMSensitiveContentCacheManager;
import kotlin.TypeCastException;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iOG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1244850iOG implements TimonSystem {
    @Override // com.bytedance.timon.pipeline.TimonSystem
    public final String name() {
        return "SensitiveContentCacheSystem";
    }

    @Override // com.bytedance.timon.pipeline.TimonSystem
    public final boolean preInvoke(TimonEntity timonEntity) {
        return true;
    }

    @Override // com.bytedance.timon.pipeline.TimonSystem
    public final boolean postInvoke(TimonEntity timonEntity) {
        C0ITF c0itfLIZIZ = timonEntity.LIZIZ(C1246130iQK.class);
        C0ITF c0itf = null;
        if (!(c0itfLIZIZ instanceof C1246130iQK)) {
            c0itfLIZIZ = null;
        }
        C1246130iQK c1246130iQK = (C1246130iQK) c0itfLIZIZ;
        if (c1246130iQK != null) {
            if (c1246130iQK.LIZ() == 101803 || c1246130iQK.LIZ() == 101804 || c1246130iQK.LIZ() == 101810) {
                C0ITF c0itfLIZIZ2 = timonEntity.LIZIZ(C1245210iOq.class);
                if (c0itfLIZIZ2 instanceof C1245210iOq) {
                    c0itf = c0itfLIZIZ2;
                }
                C1245210iOq c1245210iOq = (C1245210iOq) c0itf;
                if (c1245210iOq != null) {
                    Object obj = c1245210iOq.b;
                    if (obj instanceof CharSequence) {
                        ISensitiveContentCache.Type type = ISensitiveContentCache.Type.CLIPBOARD;
                        String strValueOf = String.valueOf(obj);
                        ISensitiveContentCache iSensitiveContentCacheLIZIZ = TMSensitiveContentCacheManager.LIZIZ(type);
                        if (iSensitiveContentCacheLIZIZ != null) {
                            iSensitiveContentCacheLIZIZ.LIZJ(new C959170axU(strValueOf, MapsKt__MapsKt.emptyMap()));
                            return true;
                        }
                        return true;
                    }
                    if (!(obj instanceof ClipData)) {
                        return true;
                    }
                    if (obj != null) {
                        ClipData clipData = (ClipData) obj;
                        int itemCount = clipData.getItemCount();
                        for (int i = 0; i < itemCount; i++) {
                            ClipData.Item itemAt = clipData.getItemAt(i);
                            Intrinsics.checkExpressionValueIsNotNull(itemAt, "clipData.getItemAt(i)");
                            CharSequence text = itemAt.getText();
                            if (text != null) {
                                ISensitiveContentCache.Type type2 = ISensitiveContentCache.Type.CLIPBOARD;
                                String string = text.toString();
                                ISensitiveContentCache iSensitiveContentCacheLIZIZ2 = TMSensitiveContentCacheManager.LIZIZ(type2);
                                if (iSensitiveContentCacheLIZIZ2 != null) {
                                    iSensitiveContentCacheLIZIZ2.LIZJ(new C959170axU(string, MapsKt__MapsKt.emptyMap()));
                                }
                            }
                        }
                        return true;
                    }
                    throw new TypeCastException("null cannot be cast to non-null type android.content.ClipData");
                }
                return true;
            }
            return true;
        }
        return true;
    }
}
