package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NQm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C597930NQm {

    @SerializedName("preload_templates")
    public final List<C599220NVl> LIZ;

    public final List<C599220NVl> LIZ() {
        return this.LIZ;
    }

    public C597930NQm(List<C599220NVl> preloadTemplates) {
        Intrinsics.checkNotNullParameter(preloadTemplates, "preloadTemplates");
        this.LIZ = preloadTemplates;
    }
}
