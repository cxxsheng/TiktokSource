package X;

import android.content.Context;
import android.view.LayoutInflater;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.1CKA, reason: invalid class name */
/* loaded from: classes43.dex */
public abstract class C1CKA implements C1CJN {
    public final Context a;
    public Context b;
    public C1CJJ c;
    public final LayoutInflater d;
    public C1CJG e;
    public final int f = R.layout.__res_0x7f0d00a8;
    public final int g = R.layout.__res_0x7f0d00a7;
    public C1CJC h;
    public int i;

    @Override // X.C1CJN
    public final boolean collapseItemActionView(C1CJJ c1cjj, C1CJK c1cjk) {
        return false;
    }

    @Override // X.C1CJN
    public final boolean expandItemActionView(C1CJJ c1cjj, C1CJK c1cjk) {
        return false;
    }

    @Override // X.C1CJN
    public final int getId() {
        return this.i;
    }

    @Override // X.C1CJN
    public final void setCallback(C1CJG c1cjg) {
        this.e = c1cjg;
    }

    public C1CKA(Context context) {
        this.a = context;
        this.d = LayoutInflater.from(context);
    }
}
