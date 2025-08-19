package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;

/* renamed from: X.0L9h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C542500L9h {
    public final C542510L9i LIZ = new C542510L9i(LivePhotoEditExperiments.DEFAULT);

    public final boolean LIZ(int i, int i2, int i3, int i4) {
        boolean z = true;
        int iMin = Math.min((int) (1 * Math.pow(1.5d, i4 - 1)), 5);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sinkDepthConfig=");
        sb.append(iMin);
        sb.append(",curPlayTime=");
        sb.append(i);
        sb.append(",buffedTime=");
        sb.append(i2);
        sb.append(",nextCheckPauseTime=");
        sb.append(i3);
        sb.append(",bufferCoun=");
        sb.append(i4);
        String strRelease = StringBuilderCache.release(sb);
        if (i < i3 || i2 >= iMin) {
            z = false;
        }
        if (this.LIZ.LIZ()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("needBuffer=");
            sb2.append(z);
            sb2.append(", ");
            sb2.append(strRelease);
            C542480L9f.LIZJ(StringBuilderCache.release(sb2));
        }
        return z;
    }
}
