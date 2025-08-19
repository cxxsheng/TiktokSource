package com.bytedance.android.livesdk.interactivity.comment.mention;

import X.InterfaceC777860UWn;
import android.view.View;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class MentionCheckBoxWrapper {
    public final View LIZ;
    public boolean LIZIZ;
    public final Lazy LIZJ;

    public final void LIZ() {
        this.LIZIZ = !this.LIZIZ;
        Iterator it = ((List) this.LIZJ.getValue()).iterator();
        while (it.hasNext()) {
            ((InterfaceC777860UWn) it.next()).LIZ(this.LIZIZ);
        }
    }

    public MentionCheckBoxWrapper(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZ = view;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(85));
    }
}
