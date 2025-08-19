package X;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0jsJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1301920jsJ implements InterfaceC1301930jsK {
    public final List<InterfaceC1301930jsK> LIZ;

    public C1301920jsJ(C1301940jsL c1301940jsL) {
        this.LIZ = new ArrayList(c1301940jsL.LIZ);
    }

    @Override // X.InterfaceC1301930jsK
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        Iterator it = ((ArrayList) this.LIZ).iterator();
        View viewOnCreateView = null;
        while (it.hasNext() && (viewOnCreateView = ((InterfaceC1301930jsK) it.next()).onCreateView(view, str, context, attributeSet)) == null) {
        }
        return viewOnCreateView;
    }
}
