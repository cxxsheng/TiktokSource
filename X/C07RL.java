package X;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07RL, reason: invalid class name */
/* loaded from: classes34.dex */
public class C07RL extends C1904307Re {
    public View.OnClickListener n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C07RL(String title, String description, boolean z) {
        super(false, title, description, z);
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(description, "description");
    }
}
