package X;

import android.content.Context;
import android.view.LayoutInflater;

/* renamed from: X.1CEB, reason: invalid class name */
/* loaded from: classes43.dex */
public abstract class C1CEB extends C1CEC {
    public final int h;
    public final int i;
    public final LayoutInflater j;

    public C1CEB(Context context, int i) {
        super(context);
        this.i = i;
        this.h = i;
        this.j = (LayoutInflater) context.getSystemService("layout_inflater");
    }
}
