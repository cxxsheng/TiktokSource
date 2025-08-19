package X;

import android.content.Context;
import android.view.OrientationEventListener;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;

/* renamed from: X.1HRi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public class C2361991HRi extends OrientationEventListener {
    public int LIZ;
    public final /* synthetic */ C2361981HRh LIZIZ;

    @Override // android.view.OrientationEventListener
    public final void onOrientationChanged(int i) {
        int i2;
        if (i >= 0 && i < 360) {
            int i3 = this.LIZIZ.LIZ;
            if (i > i3 && 360 - i > i3) {
                if (Math.abs(i - 90) <= this.LIZIZ.LIZ) {
                    i2 = 8;
                } else if (Math.abs(i - 180) <= this.LIZIZ.LIZ) {
                    i2 = 9;
                } else if (Math.abs(i - 270) <= this.LIZIZ.LIZ) {
                    i2 = 0;
                } else {
                    i2 = -1;
                }
            } else {
                i2 = 1;
            }
            if (this.LIZ != i2 && i2 != -1) {
                this.LIZ = i2;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onOrientationChanged:");
                sb.append(C2405321Iz9.LIZ(i2));
                StringBuilderCache.release(sb);
                Iterator<InterfaceC2362001HRj> it = this.LIZIZ.LIZIZ.iterator();
                while (it.hasNext()) {
                    it.next().onScreenOrientationChanged(i2);
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2361991HRi(C2361981HRh c2361981HRh, Context context) {
        super(context);
        this.LIZIZ = c2361981HRh;
        this.LIZ = -1;
    }
}
