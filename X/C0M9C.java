package X;

import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;

/* renamed from: X.0M9C, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0M9C implements C0M9W {
    public final int LIZ = LivePhotoEditExperiments.DEFAULT;
    public final int LIZIZ = LivePhotoEditExperiments.DEFAULT;
    public volatile int LIZJ;

    @Override // X.C0M9W
    public final synchronized int nextIndex() {
        int i;
        int i2;
        int i3;
        i = this.LIZ;
        i2 = this.LIZIZ;
        i3 = this.LIZJ;
        this.LIZJ = i3 + 1;
        return i + (i2 * i3);
    }
}
