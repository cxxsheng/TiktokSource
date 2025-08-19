package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.frescomonitor.AmeCameraEnableAccWebImageSwitch;

/* renamed from: X.0lvP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public abstract class AbstractC1380720lvP extends AbstractC1390720mBX {
    public final String LJ;
    public final String LJFF;
    public final boolean LJI = AmeCameraEnableAccWebImageSwitch.LIZ();

    @Override // X.AbstractC1390720mBX
    public final boolean LIZ() {
        return this.LJI;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("camera_image_");
        sb.append(this.LJ);
        sb.append('_');
        sb.append(this.LJFF);
        return StringBuilderCache.release(sb);
    }

    public AbstractC1380720lvP(String str, String str2) {
        this.LJ = str;
        this.LJFF = str2;
    }
}
