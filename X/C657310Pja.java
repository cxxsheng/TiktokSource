package X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Shader;
import com.GlobalProxyLancet;
import com.ss.bytedance.ies.videoclip.api.resource.IResource;
import com.ss.bytedance.ies.videoclip.api.resource.ResourceBitmap;
import com.ss.bytedance.ies.videoclip.base.CGSize;
import com.ss.bytedance.ies.videoclip.base.CMTime;
import com.ss.bytedance.ies.videoclip.base.CMTimeRange;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Pja, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C657310Pja implements IResource {
    public Bitmap a;
    public final Paint b;
    public final Rect c;

    @Override // com.ss.bytedance.ies.videoclip.api.resource.IResource
    public final IResource clone() {
        return new C657310Pja();
    }

    @Override // com.ss.bytedance.ies.videoclip.api.resource.IResource
    public final CMTimeRange getSourceTimeRange() {
        return IResource.DefaultImpls.getSourceTimeRange(this);
    }

    public C657310Pja() {
        Paint paint = new Paint();
        this.b = paint;
        this.c = new Rect();
        paint.setAntiAlias(true);
        float f = C657320Pjb.LIZ;
        paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, C657320Pjb.LIZ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#00000000"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80000000"), Shader.TileMode.MIRROR));
    }

    @Override // com.ss.bytedance.ies.videoclip.api.resource.IResource
    public final ResourceBitmap imageAtTime(CMTime cMTime, CGSize cGSize) {
        if (cGSize == null) {
            return null;
        }
        float f = cGSize.width;
        if (this.a == null) {
            Rect rect = this.c;
            rect.left = 0;
            rect.top = 0;
            int i = (int) f;
            rect.right = i;
            float f2 = C657320Pjb.LIZ;
            float f3 = C657320Pjb.LIZ;
            rect.bottom = (int) f3;
            this.a = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i, (int) f3, Bitmap.Config.ARGB_8888);
            Bitmap bitmap = this.a;
            Intrinsics.checkNotNull(bitmap);
            new Canvas(bitmap).drawRect(this.c, this.b);
        }
        return new ResourceBitmap(this.a, true, false);
    }
}
