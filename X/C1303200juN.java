package X;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0juN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1303200juN implements InterfaceC1301930jsK {
    public final Activity LIZ;

    public C1303200juN(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = activity;
    }

    @Override // X.InterfaceC1301930jsK
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        Activity activity = this.LIZ;
        if (activity instanceof AppCompatActivity) {
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
            AppCompatDelegate delegate = ((AppCompatActivity) activity).getDelegate();
            Intrinsics.checkNotNull(str);
            Intrinsics.checkNotNull(context);
            Intrinsics.checkNotNull(attributeSet);
            return delegate.createView(view, str, context, attributeSet);
        }
        return null;
    }
}
