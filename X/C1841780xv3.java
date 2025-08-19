package X;

import android.view.View;
import android.view.ViewStub;
import com.ss.android.ugc.exview.ExViewStub;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xv3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1841780xv3 extends ExViewStub {
    public final int a;

    @Override // com.ss.android.ugc.exview.ExViewStub
    public final void init(View parentView) {
        Intrinsics.checkNotNullParameter(parentView, "parentView");
    }

    @Override // com.ss.android.ugc.exview.ExViewStub
    public final int layoutDesc() {
        return this.a;
    }

    public C1841780xv3(ViewStub viewStub, int i) {
        super(viewStub);
        this.a = i;
    }
}
