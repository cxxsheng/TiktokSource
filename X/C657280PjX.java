package X;

import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import com.ss.bytedance.ies.videoclip.api.resource.IResource;
import com.ss.bytedance.ies.videoclip.api.resource.ResourceBitmap;
import com.ss.bytedance.ies.videoclip.base.CGSize;
import com.ss.bytedance.ies.videoclip.base.CMTime;
import com.ss.bytedance.ies.videoclip.base.CMTimeRange;

/* renamed from: X.0PjX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C657280PjX implements IResource {
    public Bitmap a;

    @Override // com.ss.bytedance.ies.videoclip.api.resource.IResource
    public final IResource clone() {
        return new C657280PjX();
    }

    @Override // com.ss.bytedance.ies.videoclip.api.resource.IResource
    public final CMTimeRange getSourceTimeRange() {
        return IResource.DefaultImpls.getSourceTimeRange(this);
    }

    @Override // com.ss.bytedance.ies.videoclip.api.resource.IResource
    public final ResourceBitmap imageAtTime(CMTime cMTime, CGSize cGSize) {
        if (this.a == null) {
            this.a = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(1, 1, Bitmap.Config.RGB_565);
        }
        return new ResourceBitmap(this.a, true, false);
    }
}
