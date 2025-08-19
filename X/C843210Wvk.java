package X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.classroom.player.seekbar.model.EPSeekbarConfigHolder;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0Wvk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C843210Wvk {
    public C843240Wvn LIZ;
    public C843240Wvn LIZIZ;
    public C843240Wvn LIZJ;
    public C843240Wvn LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public final long LJI;
    public boolean LJII;

    public C843210Wvk() {
        Lazy lazy = EPSeekbarConfigHolder.LIZ;
        this.LIZ = new C843240Wvn();
        this.LIZIZ = EPSeekbarConfigHolder.LIZIZ();
        this.LIZJ = EPSeekbarConfigHolder.LIZJ();
        this.LIZLLL = EPSeekbarConfigHolder.LIZLLL();
        new ArrayList().add(new C08M6() { // from class: X.08M5
            @Override // X.C08M6
            public final void LIZ(Canvas canvas) {
                Intrinsics.checkNotNullParameter(canvas, "canvas");
            }

            {
                MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                Paint paint = new Paint();
                paint.setAntiAlias(true);
                paint.setColor(1593835519);
                new RectF();
            }
        });
        this.LJFF = true;
        this.LJI = 2000L;
        this.LJII = true;
    }
}
