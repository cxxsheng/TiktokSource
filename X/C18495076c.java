package X;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.076c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public class C18495076c extends C1904307Re {
    public View.OnClickListener n;

    /* JADX WARN: Illegal instructions before constructor call */
    public C18495076c(String title, String description, boolean z, int i) {
        description = (i & 2) != 0 ? "" : description;
        boolean z2 = false;
        z = (i & 8) != 0 ? false : z;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(description, "description");
        super(z2, title, description, z);
    }
}
