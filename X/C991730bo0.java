package X;

import android.graphics.Rect;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.locallife.aweme.groupon.guesslike.contain.GuessLikeRecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bo0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C991730bo0 implements C1B99 {
    public final View LIZ;
    public final Rect LIZIZ;
    public final Rect LIZJ;
    public final Rect LIZLLL;

    @Override // X.C1B99
    public final Rect LIZ() {
        Rect rect = this.LIZJ;
        if (rect.bottom == 0) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame(this.LIZ, rect);
        }
        this.LIZ.getGlobalVisibleRect(this.LIZIZ);
        Rect rect2 = this.LIZLLL;
        Rect rect3 = this.LIZIZ;
        rect2.right = rect3.right;
        rect2.left = rect3.left;
        int i = rect3.top;
        Rect rect4 = this.LIZJ;
        int i2 = rect4.top;
        if (i < i2) {
            rect2.top = i2;
        } else {
            int i3 = rect4.bottom;
            if (i < i3) {
                rect2.top = i;
            } else {
                rect2.top = i3;
            }
        }
        int i4 = rect3.bottom;
        int i5 = rect4.top;
        if (i4 < i5) {
            rect2.bottom = i5;
            return rect2;
        }
        int i6 = rect4.bottom;
        if (i4 < i6) {
            rect2.bottom = i4;
            return rect2;
        }
        rect2.bottom = i6;
        return rect2;
    }

    public C991730bo0(GuessLikeRecyclerView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZ = view;
        this.LIZIZ = new Rect();
        Rect rect = new Rect();
        this.LIZJ = rect;
        this.LIZLLL = new Rect();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame(view, rect);
    }
}
