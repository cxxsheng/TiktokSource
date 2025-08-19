package X;

import com.bytedance.ies.nleimage.jni.NLEImage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UBK, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0UBK extends C0UBL {
    public final NLEImage LIZ;
    public final String LIZIZ;

    public C0UBK(NLEImage template, String templateDir) {
        Intrinsics.checkNotNullParameter(template, "template");
        Intrinsics.checkNotNullParameter(templateDir, "templateDir");
        this.LIZ = template;
        this.LIZIZ = templateDir;
    }
}
