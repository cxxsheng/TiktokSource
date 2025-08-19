package X;

import android.content.Context;
import android.view.ViewStub;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import java.util.List;

/* renamed from: X.18jA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21406118jA implements QModel {
    public final Context a;
    public final Fragment b;
    public final FragmentActivity c = null;
    public final ViewStub d;
    public final List<String> e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final C1572920qvP i;
    public final InterfaceC21406518jE j;

    @Override // com.ss.android.ugc.aweme.kiwi.model.QModel
    public final int modelType() {
        return 0;
    }

    public C21406118jA(Context context, Fragment fragment, ViewStub viewStub, List list, boolean z, boolean z2, boolean z3, C1572920qvP c1572920qvP, C21394118hE c21394118hE) {
        this.a = context;
        this.b = fragment;
        this.d = viewStub;
        this.e = list;
        this.f = z;
        this.g = z2;
        this.h = z3;
        this.i = c1572920qvP;
        this.j = c21394118hE;
    }
}
