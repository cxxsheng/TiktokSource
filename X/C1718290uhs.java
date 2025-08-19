package X;

import android.view.View;
import android.view.ViewStub;
import com.ss.android.ugc.exview.ExViewStub;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uhs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1718290uhs extends ExViewStub {
    public final /* synthetic */ int a;

    @Override // com.ss.android.ugc.exview.ExViewStub
    public final void init(View parentView) {
        Intrinsics.checkNotNullParameter(parentView, "parentView");
    }

    @Override // com.ss.android.ugc.exview.ExViewStub
    public final int layoutDesc() {
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1718290uhs(ViewStub viewStub, int i) {
        super(viewStub);
        this.a = i;
    }
}
