package X;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewDebug;
import android.view.ViewGroup;
import androidx.appcompat.widget.LinearLayoutCompat;

/* renamed from: X.1CKB, reason: invalid class name */
/* loaded from: classes43.dex */
public class C1CKB extends LinearLayoutCompat.LayoutParams {

    @ViewDebug.ExportedProperty
    public boolean LIZ;

    @ViewDebug.ExportedProperty
    public int LIZIZ;

    @ViewDebug.ExportedProperty
    public int LIZJ;

    @ViewDebug.ExportedProperty
    public boolean LIZLLL;

    @ViewDebug.ExportedProperty
    public boolean LJ;
    public boolean LJFF;

    public C1CKB() {
        super(-2, -2);
    }

    public C1CKB(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
    }

    public C1CKB(C1CKB c1ckb) {
        super((ViewGroup.LayoutParams) c1ckb);
        this.LIZ = c1ckb.LIZ;
    }

    public C1CKB(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
