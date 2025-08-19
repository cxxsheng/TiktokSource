package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.videoview.urlselector.Input;
import com.ss.android.ugc.playerkit.videoview.urlselector.Output;
import com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook;
import java.util.List;

/* renamed from: X.13Ni, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20042313Ni implements VideoUrlHook.Chain {
    public final List<VideoUrlHook> LIZ;
    public final Input LIZIZ;
    public int LIZJ;
    public final boolean LIZLLL;

    @Override // com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook.Chain
    public final Input input() {
        return this.LIZIZ;
    }

    @Override // com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook.Chain
    public final Output proceed(Input input) {
        boolean z;
        if (this.LIZJ >= this.LIZ.size()) {
            return null;
        }
        VideoUrlHook videoUrlHook = this.LIZ.get(this.LIZJ);
        if (this.LIZLLL && !videoUrlHook.LIZIZ()) {
            z = false;
        } else {
            z = true;
        }
        if (videoUrlHook.isValid() && z) {
            try {
                return videoUrlHook.process(new C20042313Ni(this.LIZ, input, this.LIZJ + 1, this.LIZLLL));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.pla3.vid7.ur.vid156", "pro26", "java/lang/Throwable", ProfileManager.VERSION);
                if (PlayerSettingCenter.isFixSomeCrash().booleanValue()) {
                    this.LIZJ++;
                    return proceed(input);
                }
                throw th;
            }
        }
        this.LIZJ++;
        return proceed(input);
    }

    public C20042313Ni(List<VideoUrlHook> list, Input input, int i, boolean z) {
        this.LIZ = list;
        this.LIZIZ = input;
        this.LIZJ = i;
        this.LIZLLL = z;
    }
}
