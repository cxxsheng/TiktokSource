package X;

import android.view.View;
import androidx.core.util.Consumer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0YPw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class RunnableC878050YPw implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C0YR8 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ View c;
    public final /* synthetic */ String d;
    public final /* synthetic */ C0YR8 e;
    public final /* synthetic */ Consumer<C0YBY> f;

    public RunnableC878050YPw(int i, View view, Consumer consumer, C0YR8 c0yr8, C0YR8 c0yr82, String str) {
        this.a = c0yr8;
        this.b = i;
        this.c = view;
        this.d = str;
        this.e = c0yr82;
        this.f = consumer;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        List<Object> listLIZIZ;
        String strR2;
        AbstractC874350YBq abstractC874350YBq;
        C0YR8 c0yr8 = this.a;
        C0YBY c0yby = null;
        if (c0yr8 != null && (listLIZIZ = c0yr8.LIZIZ()) != null) {
            String str = this.d;
            Iterator<T> it = listLIZIZ.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if ((next instanceof C0YBY) && (abstractC874350YBq = (AbstractC874350YBq) next) != null) {
                    strR2 = abstractC874350YBq.r2();
                } else {
                    strR2 = null;
                }
                if (Intrinsics.areEqual(strR2, str)) {
                    c0yby = next;
                    break;
                }
            }
        }
        if (!(c0yby instanceof C0YBY)) {
            int i = this.b;
            if (i < 10) {
                View view = this.c;
                TimonTransmit.android_view_View_postDelayed(view, new RunnableC878050YPw(i + 1, view, this.f, this.a, this.e, this.d), r3 * 10);
                return;
            }
            return;
        }
        this.f.accept(c0yby);
    }
}
