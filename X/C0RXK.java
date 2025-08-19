package X;

import android.app.Activity;
import android.content.Intent;
import com.bytedance.objectcontainer.ObjectContainer;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RXK, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RXK implements InterfaceC683390QkY {
    public final Intent LIZ;
    public final Activity LIZIZ;

    public C0RXK() {
        this(null, null);
    }

    @Override // X.InterfaceC683390QkY
    public final List<AbstractC683410Qka<? extends InterfaceC683390QkY>> LIZ(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C720630S8k(diContainer));
        return arrayList;
    }

    public C0RXK(Activity activity, Intent intent) {
        this.LIZ = intent;
        this.LIZIZ = activity;
    }
}
