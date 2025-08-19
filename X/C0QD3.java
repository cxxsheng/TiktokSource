package X;

import com.bytedance.android.live.multilink.layoutconfig.model.LayoutConfigModel;
import com.bytedance.android.live.multilink.layoutconfig.resource.producer.ProducerResStep;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QD3, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0QD3 implements C0QDC {
    public final HashMap<String, LayoutConfigModel> LIZ;
    public final C0QDG LIZIZ;

    @Override // X.C0QDC
    public final C0QD1 LIZ(C0QD1 c0qd1) {
        return new C0QD1(this) { // from class: X.0QD7
            public final C0QD3 LIZ;
            public final ProducerResStep LIZIZ;

            {
                Intrinsics.checkNotNullParameter(this, "createConfig");
                this.LIZ = this;
                this.LIZIZ = ProducerResStep.LocalCache;
            }

            public final void LIZIZ(C0Q5D c0q5d, String str) {
                StringBuilder sb = c0q5d.LIZ;
                sb.append("\n");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("OffsetLayoutConfig step: ");
                sb2.append(this.LIZIZ);
                sb2.append(", content: ");
                sb2.append(str);
                sb.append(StringBuilderCache.release(sb2));
            }

            @Override // X.C0QD1
            public final void LIZ(C668750Q4w request, C408340Fsz modifiedRequestParams, C0QDB consumer) {
                Intrinsics.checkNotNullParameter(request, "request");
                Intrinsics.checkNotNullParameter(modifiedRequestParams, "modifiedRequestParams");
                Intrinsics.checkNotNullParameter(consumer, "consumer");
                if (this.LIZ.LIZIZ.LIZJ().LIZ) {
                    String strLIZIZ = this.LIZ.LIZIZ.LIZ().LIZJ().LIZIZ(request, modifiedRequestParams);
                    LayoutConfigModel layoutConfigModel = this.LIZ.LIZ.get(strLIZIZ);
                    if (layoutConfigModel != null) {
                        C0Q5D c0q5dLJ = request.LJ();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("tryLoadFromCache success, found in localCache, cacheKey = ");
                        sb.append(strLIZIZ);
                        LIZIZ(c0q5dLJ, StringBuilderCache.release(sb));
                        consumer.LIZJ(request, modifiedRequestParams, layoutConfigModel.LIZ(), this.LIZIZ);
                        return;
                    }
                    C0Q5D c0q5dLJ2 = request.LJ();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("tryLoadFromCache success, not found in localCache!!! cacheKey = ");
                    sb2.append(strLIZIZ);
                    LIZIZ(c0q5dLJ2, StringBuilderCache.release(sb2));
                    consumer.LIZIZ(request, modifiedRequestParams);
                    return;
                }
                LIZIZ(request.LJ(), "localCacheProducer is banned by setting!!!");
                consumer.LIZIZ(request, modifiedRequestParams);
            }
        };
    }

    public C0QD3(HashMap updateOffsetLayoutConfigToCacheMap, C670820QCv provider) {
        Intrinsics.checkNotNullParameter(updateOffsetLayoutConfigToCacheMap, "updateOffsetLayoutConfigToCacheMap");
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.LIZ = updateOffsetLayoutConfigToCacheMap;
        this.LIZIZ = provider;
    }
}
