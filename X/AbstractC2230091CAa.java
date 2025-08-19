package X;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CAa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public abstract class AbstractC2230091CAa implements C1CAS {
    public ArrayList<C1CAW> a;
    public C1CB1 b = new C1CB1() { // from class: X.1CAb
        @Override // X.C1CB1
        public void onEvent(C1CBU event) {
            Intrinsics.checkNotNullParameter(event, "event");
        }
    };

    @Override // X.C1CAS
    public void LIZ(C1CAZ command) {
        Intrinsics.checkNotNullParameter(command, "command");
    }

    @Override // X.C1CAS
    public void execCommand(int i) {
    }

    @Override // X.C1CAS
    public final boolean LIZIZ(C1CBA event) {
        Intrinsics.checkNotNullParameter(event, "event");
        ArrayList<C1CAW> arrayList = this.a;
        boolean z = false;
        if (arrayList != null) {
            Intrinsics.checkNotNull(arrayList);
            Iterator<C1CAW> it = arrayList.iterator();
            while (it.hasNext()) {
                if (it.next().LIZ(event)) {
                    z = true;
                }
            }
        }
        return z;
    }

    public final void LIZJ(C1CAT plugin) {
        Intrinsics.checkNotNullParameter(plugin, "plugin");
        if (this.a == null) {
            this.a = new ArrayList<>();
        }
        ArrayList<C1CAW> arrayList = this.a;
        Intrinsics.checkNotNull(arrayList);
        if (!arrayList.contains(plugin)) {
            ArrayList<C1CAW> arrayList2 = this.a;
            Intrinsics.checkNotNull(arrayList2);
            arrayList2.add(plugin);
        }
        plugin.LJI(this);
    }
}
