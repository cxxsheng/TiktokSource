package X;

import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.openplatform.cardmanagement.model.SelectSource;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BKg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C290550BKg {
    public int LIZ = 6;
    public final ArrayList<C0BOG> LIZIZ = new ArrayList<>();
    public final ArrayList<InterfaceC290560BKh> LIZJ = new ArrayList<>();

    public final void LIZIZ(C0BOG c0bog, SelectSource selectSource) {
        Intrinsics.checkNotNullParameter(selectSource, "selectSource");
        if (c0bog == null) {
            return;
        }
        if (this.LIZIZ.contains(c0bog)) {
            this.LIZIZ.remove(c0bog);
        }
        c0bog.LJIIL = -1;
        c0bog.LJIILJJIL = Boolean.FALSE;
        Iterator<C0BOG> it = this.LIZIZ.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        int i = 1;
        while (it.hasNext()) {
            C0BOG next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            next.LJIIL = i;
            i++;
        }
        Iterator<InterfaceC290560BKh> it2 = this.LIZJ.iterator();
        while (it2.hasNext()) {
            it2.next().LIZLLL(c0bog, selectSource);
        }
    }

    public final void LIZ(C0BOG c0bog, SelectSource selectSource) {
        Intrinsics.checkNotNullParameter(selectSource, "selectSource");
        Iterator<C0BOG> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(it.next().LIZ(), c0bog.LIZ())) {
                C535900KtF.LJ("SelectVideoModel", "video has selected");
                return;
            }
        }
        if (this.LIZIZ.size() >= this.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("最多选择");
            sb.append(this.LIZ);
            sb.append("个作品");
            DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), StringBuilderCache.release(sb)).show();
            return;
        }
        this.LIZIZ.add(c0bog);
        c0bog.LJIIL = this.LIZIZ.size();
        c0bog.LJIILJJIL = Boolean.TRUE;
        Iterator<InterfaceC290560BKh> it2 = this.LIZJ.iterator();
        while (it2.hasNext()) {
            it2.next().LIZ(c0bog, selectSource);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("openVideo=");
        sb2.append(c0bog.LIZ());
        sb2.append(' ');
        sb2.append(c0bog.LJIIL);
        C535900KtF.LIZ("SelectVideoModel", StringBuilderCache.release(sb2));
    }
}
