package X;

import android.content.Context;
import com.bytedance.ies.ugc.aweme.evil.view.holder.TempoYogaNodeHolder;
import com.bytedance.ies.ugc.aweme.evil.widget.BounceDirection;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yga, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1871250yga extends TempoYogaNodeHolder {
    public BounceDirection LJIIL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1871250yga(Context context, AbstractC1868520ycB widget) {
        super(context, widget);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(widget, "widget");
        this.LJIIL = BounceDirection.RIGHT;
    }
}
