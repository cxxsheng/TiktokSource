package X;

import android.content.Context;
import android.view.GestureDetector;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.o.oplayer.client.gesture.detector.ScrollMode;
import com.ss.android.ugc.aweme.o.oplayer.client.gesture.detector.TouchSide;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HWp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2363361HWp {
    public final InterfaceC2363391HWs LIZ;
    public C1683980toX LIZIZ;
    public final GestureDetector LIZJ;
    public final C2363351HWo LIZLLL;
    public InterfaceC2363401HWt LJ;
    public Function0<Integer> LJFF;
    public ScrollMode LJI;
    public TouchSide LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public boolean LJIIJ;

    public final void LIZIZ(ScrollMode scrollMode) {
        if (scrollMode != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onScrollStart, mode = ");
            sb.append(scrollMode);
            StringBuilderCache.release(sb);
            this.LIZ.LJLJJL(scrollMode);
        } else {
            ScrollMode scrollMode2 = this.LJI;
            if (scrollMode2 != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onScrollEnd, mode = ");
                sb2.append(scrollMode2);
                StringBuilderCache.release(sb2);
                this.LIZ.LJJIZ(scrollMode2);
            }
        }
        this.LJI = scrollMode;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0194  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(android.view.MotionEvent r15) {
        /*
            Method dump skipped, instructions count: 481
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2363361HWp.LIZ(android.view.MotionEvent):void");
    }

    public C2363361HWp(Context context, C2363381HWr listener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ = listener;
        this.LIZIZ = new C1683980toX();
        GestureDetectorOnGestureListenerC2363371HWq gestureDetectorOnGestureListenerC2363371HWq = new GestureDetectorOnGestureListenerC2363371HWq(this);
        this.LIZJ = new GestureDetector(context, gestureDetectorOnGestureListenerC2363371HWq);
        this.LIZLLL = new C2363351HWo(context, gestureDetectorOnGestureListenerC2363371HWq);
        this.LJII = TouchSide.DEFAULT;
    }
}
