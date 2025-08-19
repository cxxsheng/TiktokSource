package X;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BR2, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BR2 {
    public Set<Integer> LIZ = new LinkedHashSet();
    public Set<Integer> LIZIZ = new LinkedHashSet();
    public final Rect LIZJ = new Rect();
    public final int[] LIZLLL = new int[2];

    public final void LIZIZ() {
        this.LIZIZ.clear();
        this.LIZ.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZ(RecyclerView recyclerView, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        recyclerView.getGlobalVisibleRect(this.LIZJ);
        this.LIZIZ.clear();
        int childCount = recyclerView.getChildCount();
        for (int i = 0; i < childCount; i++) {
            try {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(recyclerView, i);
                RecyclerView.ViewHolder childViewHolder = recyclerView.getChildViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                int adapterPosition = childViewHolder.getAdapterPosition();
                if (z2) {
                    if (!this.LIZ.contains(Integer.valueOf(adapterPosition)) || z) {
                        if ((childViewHolder instanceof InterfaceC877010YLw) && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getVisibility() == 0) {
                            ((InterfaceC877010YLw) childViewHolder).LJJIL();
                        }
                    }
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, this.LIZLLL);
                    int iMin = Math.min(this.LIZLLL[1] + viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getHeight(), this.LIZJ.bottom) - Math.max(this.LIZLLL[1], this.LIZJ.top);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getVisibility() == 0 && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getHeight() != 0 && iMin > viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getHeight() * 0.3f) {
                        this.LIZIZ.add(Integer.valueOf(adapterPosition));
                        if ((!this.LIZ.contains(Integer.valueOf(adapterPosition)) || z) && (childViewHolder instanceof InterfaceC877010YLw)) {
                            ((InterfaceC877010YLw) childViewHolder).LJJIL();
                        }
                    }
                }
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.com5.h.sea331", "oms", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        Set<Integer> set = this.LIZ;
        this.LIZ = this.LIZIZ;
        this.LIZIZ = set;
    }
}
