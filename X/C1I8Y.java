package X;

import android.graphics.Bitmap;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.videoquality.model.BaseVideoQualityParams;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ObservableProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.1I8Y, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1I8Y extends BaseVideoQualityParams {
    public static final /* synthetic */ KProperty<Object>[] LIZLLL;
    public String LIZ;
    public String LIZIZ;
    public final C1I8Z LIZJ;

    @Override // com.ss.android.ugc.aweme.videoquality.model.BaseVideoQualityParams
    public final String getProcessorName() {
        return this.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.videoquality.model.BaseVideoQualityParams
    public final String getStrategyName() {
        return this.LIZIZ;
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(C1I8Y.class, "outputBitmap", "getOutputBitmap()Landroid/graphics/Bitmap;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        LIZLLL = new KProperty[]{mutablePropertyReference1Impl};
    }

    @Override // com.ss.android.ugc.aweme.videoquality.model.BaseVideoQualityParams
    public final void setProcessorName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZ = str;
    }

    @Override // com.ss.android.ugc.aweme.videoquality.model.BaseVideoQualityParams
    public final void setStrategyName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZIZ = str;
    }

    public static String LIZ(Bitmap bitmap) {
        if (bitmap == null) {
            return "null*null";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(bitmap.getWidth());
        sb.append('*');
        sb.append(bitmap.getHeight());
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.1I8Z] */
    public C1I8Y(String processorName, String strategyName) {
        Intrinsics.checkNotNullParameter(processorName, "processorName");
        Intrinsics.checkNotNullParameter(strategyName, "strategyName");
        this.LIZ = processorName;
        this.LIZIZ = strategyName;
        this.LIZJ = new ObservableProperty<Bitmap>() { // from class: X.1I8Z
            {
                super(null);
            }

            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, Bitmap bitmap, Bitmap bitmap2) {
                Intrinsics.checkNotNullParameter(property, "property");
                StringBuilder sb = StringBuilderCache.get();
                sb.append('[');
                sb.append(this.a.LIZ);
                sb.append(':');
                sb.append(this.a.LIZIZ);
                sb.append("], property: outputBitmap, oldValue: ");
                this.a.getClass();
                sb.append(C1I8Y.LIZ(bitmap));
                sb.append(", newValue: ");
                this.a.getClass();
                sb.append(C1I8Y.LIZ(bitmap2));
                C756600TfL.LIZLLL(StringBuilderCache.release(sb));
            }
        };
    }
}
