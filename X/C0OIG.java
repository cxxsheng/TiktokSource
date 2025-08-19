package X;

import com.bytedance.android.livesdk.livecommerce.promotion.card.IPromotionUIConfig;
import com.bytedance.android.livesdk.livecommerce.promotion.card.PromotionCardModuleName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

/* renamed from: X.0OIG, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OIG implements Iterable<Map.Entry<? extends PromotionCardModuleName, ? extends IPromotionUIConfig.Style>>, KMappedMarker {
    public final Map<PromotionCardModuleName, IPromotionUIConfig.Style> a;

    public final int hashCode() {
        return Objects.hash(this.a);
    }

    @Override // java.lang.Iterable
    public final Iterator<Map.Entry<? extends PromotionCardModuleName, ? extends IPromotionUIConfig.Style>> iterator() {
        return this.a.entrySet().iterator();
    }

    public final String toString() {
        return CheckNpe.toStringFormat("UIConfigModel:%s", this.a);
    }

    public C0OIG(Map<PromotionCardModuleName, IPromotionUIConfig.Style> config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.a = config;
    }

    public final IPromotionUIConfig.Style LIZ(PromotionCardModuleName module) {
        Intrinsics.checkNotNullParameter(module, "module");
        return this.a.get(module);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0OIG)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C0OIG) obj).a}, new Object[]{this.a});
    }
}
