package X;

import android.content.Context;
import com.bytedance.locallife.tempo2.view.holder.TempoYogaNodeHolder;
import com.bytedance.locallife.tempo2.widget.BounceDirection;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ygX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1871220ygX extends TempoYogaNodeHolder {
    public BounceDirection LJIILLIIL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1871220ygX(Context context, AbstractC1870310yf4 widget) {
        super(context, widget);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(widget, "widget");
        this.LJIILLIIL = BounceDirection.RIGHT;
    }
}
