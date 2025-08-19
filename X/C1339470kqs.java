package X;

import android.app.Activity;
import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.nita.Nita;
import com.bytedance.nita.api.AbsGlobalNitaView;
import com.bytedance.nita.api.NitaSchdulerType;
import com.ss.android.ugc.aweme.experiment.ViewStubOptAB;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0kqs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1339470kqs {
    public final ConcurrentHashMap<String, Integer> LIZIZ = new ConcurrentHashMap<>();
    public final SparseArray<C1339480kqt> LIZ = new SparseArray<>();

    public final String LIZ(int i, Context context) {
        C1339480kqt c1339480kqt;
        synchronized (this) {
            c1339480kqt = this.LIZ.get(i);
        }
        if (c1339480kqt == null) {
            return null;
        }
        Nita nita = Nita.INSTANCE;
        String str = c1339480kqt.LIZ;
        nita.getClass();
        if (Nita.LIZIZ(str, i, context) < c1339480kqt.LIZIZ) {
            nita.preCreateView(c1339480kqt.LIZ, 1, context);
        }
        return c1339480kqt.LIZ;
    }

    public final void LIZIZ(int i, final int i2, int i3) {
        if ((((Number) ViewStubOptAB.LIZ.getValue()).intValue() & 1) != 0 && i != -1 && i3 > 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("stub_");
            sb.append(Integer.toHexString(i));
            final String strRelease = StringBuilderCache.release(sb);
            synchronized (this) {
                if (this.LIZIZ.putIfAbsent(strRelease, Integer.valueOf(i)) != null) {
                    return;
                }
                this.LIZ.put(i, new C1339480kqt(strRelease, i3));
                final int[] iArr = {i};
                Nita.INSTANCE.addNitaView(new AbsGlobalNitaView(strRelease, i2, iArr) { // from class: X.0aKH
                    public final String a;
                    public final int b;
                    public final int[] c;

                    @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
                    public final void onAllContextReplaced(View view, Activity activity, int i4) {
                    }

                    @Override // com.bytedance.nita.api.INitaView
                    public final int[] layoutResIds() {
                        return this.c;
                    }

                    @Override // com.bytedance.nita.api.INitaView
                    public final NitaSchdulerType schdulerType() {
                        return NitaSchdulerType.AT_ONCE;
                    }

                    @Override // com.bytedance.nita.api.INitaView
                    public final int theme() {
                        return this.b;
                    }

                    @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
                    public final String viewTag() {
                        String str = this.a;
                        if (str == null) {
                            return super.viewTag();
                        }
                        return str;
                    }

                    {
                        this.a = strRelease;
                        this.b = i2;
                        this.c = iArr;
                    }
                });
            }
        }
    }
}
