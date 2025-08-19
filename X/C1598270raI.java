package X;

import android.graphics.Bitmap;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.gift.effect.normal.utils.BitmapTranslateUtils;
import java.util.Deque;
import java.util.LinkedList;
import java.util.Queue;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0raI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public class C1598270raI extends AbstractC1599010rbU<C1598210raC> {
    public final Deque<C1598210raC> LIZJ;

    @Override // X.AbstractC1599010rbU
    public final Queue<C1598210raC> LJII() {
        return this.LIZJ;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0raC, java.lang.Object] */
    @Override // X.AbstractC1599010rbU
    public final C1598210raC LJIIIZ() {
        return ((LinkedList) this.LIZJ).pollFirst();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1598270raI(InterfaceC1599000rbT<C1598210raC> danmakuReceiver) {
        super(danmakuReceiver);
        Intrinsics.checkNotNullParameter(danmakuReceiver, "danmakuReceiver");
        this.LIZJ = new LinkedList();
    }

    @Override // X.AbstractC1599010rbU
    public final void LIZIZ(C1598210raC c1598210raC, final InterfaceC1598320raN<C1598210raC> notifier) {
        final C1598210raC data = c1598210raC;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(notifier, "notifier");
        if (data.LIZ.LIZJ == null) {
            notifier.LIZ(data);
        } else {
            ((InterfaceC1604770rkm) ServiceManager.LJIIJ(InterfaceC1604770rkm.class)).LJJLIIIJL(data.LIZ.LIZJ, new InterfaceC915670ZpK() { // from class: X.0raM
                @Override // X.InterfaceC915670ZpK
                public final void LIZ(Bitmap bitmap) {
                    Bitmap bitmapLIZJ;
                    if (bitmap != null && !bitmap.isRecycled() && (bitmapLIZJ = BitmapTranslateUtils.LIZJ(bitmap)) != null && !bitmapLIZJ.isRecycled()) {
                        C1598210raC c1598210raC2 = data;
                        c1598210raC2.LIZ.LJIIIZ = bitmapLIZJ;
                        notifier.LIZ(c1598210raC2);
                    }
                }
            });
        }
    }
}
