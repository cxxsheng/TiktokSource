package X;

import com.bytedance.ies.xbridge.model.params.XBaseParamModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0p7r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1503760p7r extends XBaseParamModel {
    public static final /* synthetic */ int LJI = 0;
    public final String LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final boolean LJFF;

    public C1503760p7r(String title, String content, String cancelText, boolean z, String confirmText, boolean z2) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(cancelText, "cancelText");
        Intrinsics.checkNotNullParameter(confirmText, "confirmText");
        this.LIZ = title;
        this.LIZIZ = content;
        this.LIZJ = z;
        this.LIZLLL = cancelText;
        this.LJ = confirmText;
        this.LJFF = z2;
    }
}
