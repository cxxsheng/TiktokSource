package X;

import com.bytedance.ies.nleimage.jni.NLEImage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0U10, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0U10 extends C0U11 {
    public final NLEImage LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;

    public C0U10(NLEImage template, String templateDir, boolean z) {
        Intrinsics.checkNotNullParameter(template, "template");
        Intrinsics.checkNotNullParameter(templateDir, "templateDir");
        this.LIZ = template;
        this.LIZIZ = templateDir;
        this.LIZJ = z;
    }
}
