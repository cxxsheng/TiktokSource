package X;

import com.lynx.tasm.TemplateData;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "user lynx_adapter instead")
/* renamed from: X.0O2r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C617220O2r {
    public static final /* synthetic */ int LIZIZ = 0;
    public TemplateData LIZ;

    public C617220O2r() {
        TemplateData templateDataEmpty = TemplateData.empty();
        Intrinsics.checkNotNullExpressionValue(templateDataEmpty, "empty()");
        this.LIZ = templateDataEmpty;
    }

    public final void LIZ(String key, Object obj) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.LIZ.put(key, C617210O2q.LIZIZ(obj));
    }
}
