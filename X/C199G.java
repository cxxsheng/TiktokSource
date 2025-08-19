package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.national_task_api.monitor.CommerceMaterialType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.199G, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C199G implements C199J {
    public final CommerceMaterialType LIZ;
    public final String LIZIZ;
    public boolean LIZJ;
    public String LIZLLL;

    @Override // X.C199J
    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("type: ");
        sb.append(this.LIZ.getValue());
        sb.append(", sourceValue: ");
        sb.append(this.LIZIZ);
        sb.append(", targetValue: ");
        sb.append(this.LIZLLL);
        sb.append(", hasChangedByUser: ");
        sb.append(this.LIZJ);
        sb.append(", isCorrect: ");
        sb.append(TextUtils.equals(this.LIZIZ, this.LIZLLL) ? 1 : 0);
        return StringBuilderCache.release(sb);
    }

    public C199G(CommerceMaterialType type, String sourceValue) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(sourceValue, "sourceValue");
        this.LIZ = type;
        this.LIZIZ = sourceValue;
    }
}
