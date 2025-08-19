package X;

import android.graphics.PointF;
import android.view.View;
import com.google.android.material.appbar.AppBarLayout;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EaD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2287941EaD implements InterfaceC2287961EaF, AppBarLayout.OnOffsetChangedListener {
    public final View a;
    public boolean b;
    public final PointF c;

    public C2287941EaD(View contentView) {
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        this.a = contentView;
        this.b = true;
        this.c = new PointF();
    }

    @Override // com.google.android.material.appbar.AppBarLayout.OnOffsetChangedListener, com.google.android.material.appbar.AppBarLayout.BaseOnOffsetChangedListener
    public final void onOffsetChanged(AppBarLayout appBarLayout, int i) {
        boolean z;
        if (i >= 0) {
            z = true;
        } else {
            z = false;
        }
        this.b = z;
    }
}
