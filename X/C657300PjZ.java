package X;

import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import com.GlobalProxyLancet;
import com.ss.bytedance.ies.videoclip.api.resource.IResource;
import com.ss.bytedance.ies.videoclip.base.CMTimeRange;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0PjZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C657300PjZ implements IResource {
    public final long a;
    public final float b;
    public final List<C0AJX> c;
    public final Paint d;
    public final float e;
    public final Rect f;
    public Bitmap g;
    public final Paint h;
    public final float i;

    @Override // com.ss.bytedance.ies.videoclip.api.resource.IResource
    public final CMTimeRange getSourceTimeRange() {
        return IResource.DefaultImpls.getSourceTimeRange(this);
    }

    @Override // com.ss.bytedance.ies.videoclip.api.resource.IResource
    public final IResource clone() {
        return new C657300PjZ(this.b, this.a, this.c);
    }

    public static int LIZIZ(C0AJY c0ajy) {
        return Color.rgb((int) (c0ajy.LIZLLL() * 0.7f), (int) (c0ajy.LIZIZ() * 0.7f), (int) (c0ajy.LIZ() * 0.7f));
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00f8  */
    @Override // com.ss.bytedance.ies.videoclip.api.resource.IResource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.bytedance.ies.videoclip.api.resource.ResourceBitmap imageAtTime(com.ss.bytedance.ies.videoclip.base.CMTime r15, com.ss.bytedance.ies.videoclip.base.CGSize r16) {
        /*
            Method dump skipped, instructions count: 323
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C657300PjZ.imageAtTime(com.ss.bytedance.ies.videoclip.base.CMTime, com.ss.bytedance.ies.videoclip.base.CGSize):com.ss.bytedance.ies.videoclip.api.resource.ResourceBitmap");
    }

    public C657300PjZ(float f, long j, List colorList) {
        Intrinsics.checkNotNullParameter(colorList, "colorList");
        this.a = j;
        this.b = f;
        this.c = colorList;
        Paint paint = new Paint();
        this.d = paint;
        this.f = new Rect();
        Paint paint2 = new Paint();
        this.h = paint2;
        this.i = ((Number) C668970Q5s.LJJIL.getValue(null, C668970Q5s.LIZ[37])).floatValue();
        paint.setAntiAlias(true);
        paint.setDither(true);
        this.e = j / colorList.size();
        paint2.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#33000000"));
    }

    public static int LIZ(float f, int i, int i2) {
        float f2 = ((i >> 24) & 255) / 255.0f;
        float fPow = (float) Math.pow(((i >> 16) & 255) / 255.0f, 2.2d);
        float fPow2 = (float) Math.pow(((i >> 8) & 255) / 255.0f, 2.2d);
        float fPow3 = (float) Math.pow((i & 255) / 255.0f, 2.2d);
        float fPow4 = (float) Math.pow(((i2 >> 16) & 255) / 255.0f, 2.2d);
        float fPow5 = fPow2 + ((((float) Math.pow(((i2 >> 8) & 255) / 255.0f, 2.2d)) - fPow2) * f);
        float fPow6 = fPow3 + (f * (((float) Math.pow((i2 & 255) / 255.0f, 2.2d)) - fPow3));
        return (MathKt__MathJVMKt.roundToInt(((float) Math.pow(fPow + ((fPow4 - fPow) * f), 0.45454545454545453d)) * 255.0f) << 16) | (MathKt__MathJVMKt.roundToInt((f2 + (((((i2 >> 24) & 255) / 255.0f) - f2) * f)) * 255.0f) << 24) | (MathKt__MathJVMKt.roundToInt(((float) Math.pow(fPow5, 0.45454545454545453d)) * 255.0f) << 8) | MathKt__MathJVMKt.roundToInt(((float) Math.pow(fPow6, 0.45454545454545453d)) * 255.0f);
    }
}
