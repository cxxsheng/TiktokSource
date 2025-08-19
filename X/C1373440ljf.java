package X;

import android.app.Activity;
import android.view.MotionEvent;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.tools.seekbar.ToolsCustomizedUISeekBar;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ljf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1373440ljf {
    public final InterfaceC1373450ljg LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;

    public final boolean LIZ(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!Float.isNaN(event.getX()) && !Float.isNaN(event.getY())) {
            int rawX = (int) event.getRawX();
            int rawY = (int) event.getRawY();
            int actionMasked = event.getActionMasked();
            if (actionMasked != 0) {
                if (actionMasked != 1) {
                    if (actionMasked != 2) {
                        if (actionMasked != 3) {
                            return false;
                        }
                        if (this.LIZIZ) {
                            this.LIZ.LIZ(LiveAudienceAvatarConfig.DEFAULT, event);
                        }
                        boolean z = this.LIZJ;
                        this.LIZJ = false;
                        this.LIZIZ = false;
                        return z;
                    }
                    if (this.LIZIZ) {
                        this.LIZJ = this.LIZ.LIZ(LiveAudienceAvatarConfig.DEFAULT, event);
                    }
                    return this.LIZJ;
                }
                if (this.LIZIZ) {
                    this.LIZ.LIZ(LiveAudienceAvatarConfig.DEFAULT, event);
                }
                boolean z2 = this.LIZJ;
                this.LIZIZ = false;
                this.LIZJ = false;
                return z2;
            }
            this.LIZIZ = this.LIZ.getDelegateBound().contains(rawX, rawY);
            event.getX();
            event.getY();
            if (this.LIZIZ) {
                this.LIZ.LIZ(LiveAudienceAvatarConfig.DEFAULT, event);
            }
        }
        return false;
    }

    public C1373440ljf(Activity context, ToolsCustomizedUISeekBar seekBar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(seekBar, "seekBar");
        this.LIZ = seekBar;
    }
}
