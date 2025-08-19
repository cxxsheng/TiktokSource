package X;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QKB, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0QKB implements C0QKA {
    public View b;
    public final ArrayList<C0QKA> a = new ArrayList<>();
    public Map<Integer, View> c = new LinkedHashMap();

    @Override // X.C0QKA
    public final void onCreate() {
        Iterator<C0QKA> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onCreate();
        }
    }

    @Override // X.C0QKA
    public final void onDestroy() {
        Iterator<C0QKA> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onDestroy();
        }
        ((LinkedHashMap) this.c).clear();
    }

    @Override // X.C0QKA
    public final void onPause() {
        Iterator<C0QKA> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onPause();
        }
    }

    @Override // X.C0QKA
    public final void onResume() {
        Iterator<C0QKA> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onResume();
        }
    }

    @Override // X.C0QKA
    public final void onStart() {
        Iterator<C0QKA> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onStart();
        }
    }

    @Override // X.C0QKA
    public final void onStop() {
        Iterator<C0QKA> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onStop();
        }
    }

    public final void LIZIZ(C0QKA d) {
        Intrinsics.checkNotNullParameter(d, "d");
        this.a.add(d);
    }

    @Override // X.C0QKA
    public final void LIZ(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Iterator<C0QKA> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().LIZ(ctx);
        }
    }

    @Override // X.C0QKA
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        Iterator<C0QKA> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onViewCreated(view, bundle);
        }
    }
}
