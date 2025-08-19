package X;

import android.util.TypedValue;
import android.view.MotionEvent;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.ui.seekbar.CustomizedUISeekBar;
import com.ss.android.ugc.aweme.feed.ui.seekbar.SeekBarState;
import com.ss.android.ugc.aweme.feed.ui.seekbar.exp.SeekBarTrackingPlayProgressAb;
import com.ss.android.ugc.aweme.feed.ui.seekbar.ext.SeekBarMapperPriority;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0mPl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1399540mPl extends AbstractC1366260lY5 {
    public final CustomizedUISeekBar LIZ;
    public final C1399520mPj LIZIZ;
    public Integer LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public float LJFF;
    public Boolean LJI;

    @Override // X.AbstractC1366260lY5
    public final void LJ() {
        this.LIZLLL = false;
    }

    @Override // X.AbstractC1366260lY5
    public final boolean LIZIZ() {
        C1399550mPm c1399550mPm = SeekBarTrackingPlayProgressAb.LIZ;
        return SeekBarTrackingPlayProgressAb.LIZJ;
    }

    @Override // X.AbstractC1366260lY5
    public final int LIZLLL() {
        return SeekBarMapperPriority.TRACKING_PLAY_PROGRESS.ordinal();
    }

    @Override // X.AbstractC1366260lY5
    public final void LIZ(Aweme aweme) {
        Integer num;
        if (aweme != null) {
            num = aweme.duration;
        } else {
            num = null;
        }
        this.LIZJ = num;
    }

    public C1399540mPl(CustomizedUISeekBar seekBar, C1399520mPj drawer) {
        Intrinsics.checkNotNullParameter(seekBar, "seekBar");
        Intrinsics.checkNotNullParameter(drawer, "drawer");
        this.LIZ = seekBar;
        this.LIZIZ = drawer;
        this.LJ = true;
    }

    @Override // X.AbstractC1366260lY5
    public final int LIZJ(float f, MotionEvent event) {
        int iIntValue;
        boolean z;
        Intrinsics.checkNotNullParameter(event, "event");
        Integer num = this.LIZJ;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        C1399550mPm c1399550mPm = SeekBarTrackingPlayProgressAb.LIZ;
        if (iIntValue <= SeekBarTrackingPlayProgressAb.LJ || this.LIZ.getThumbPreviewMode()) {
            return -1;
        }
        CustomizedUISeekBar customizedUISeekBar = this.LIZ;
        float width = f / ((customizedUISeekBar.getWidth() - customizedUISeekBar.getPaddingLeft()) - customizedUISeekBar.getPaddingRight());
        if (!this.LIZLLL) {
            this.LIZLLL = true;
            this.LJFF = this.LIZ.getProgress() / this.LIZ.getMax();
        }
        if (event.getActionMasked() == 1 || event.getActionMasked() == 3) {
            this.LIZLLL = false;
            this.LJI = Boolean.TRUE;
        }
        float fMin = Math.min(Math.max(this.LJFF + width, 0.0f), 1.0f);
        float f2 = this.LIZIZ.LJ;
        this.LJFF = fMin;
        CustomizedUISeekBar customizedUISeekBar2 = this.LIZ;
        float width2 = (fMin - f2) * ((customizedUISeekBar2.getWidth() - customizedUISeekBar2.getPaddingLeft()) - customizedUISeekBar2.getPaddingRight());
        int i = SeekBarTrackingPlayProgressAb.LIZLLL;
        if (width2 >= TypedValue.applyDimension(1, -i, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()) && width2 <= TypedValue.applyDimension(1, i, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) {
            z = true;
            if (this.LJ) {
                if (Intrinsics.areEqual(this.LJI, Boolean.FALSE)) {
                    this.LJI = Boolean.TRUE;
                    this.LIZLLL = false;
                    this.LIZ.LJFF(SeekBarState.Action.ADSORB_PROGRESS);
                    this.LIZ.performHapticFeedback(3);
                }
                return MathKt__MathJVMKt.roundToInt(f2 * this.LIZ.getMax());
            }
        } else {
            z = false;
        }
        Boolean bool = this.LJI;
        Boolean bool2 = Boolean.FALSE;
        if (!Intrinsics.areEqual(bool, bool2)) {
            this.LJI = bool2;
            this.LIZLLL = false;
            this.LJ = false;
            this.LIZ.LJFF(SeekBarState.Action.QUIT_ADSORB_PROGRESS);
            return MathKt__MathJVMKt.roundToInt(this.LIZ.getProgress() + (width * this.LIZ.getMax()));
        }
        if (!z && !this.LJ) {
            this.LJ = true;
            return MathKt__MathJVMKt.roundToInt(this.LIZ.getProgress() + (width * this.LIZ.getMax()));
        }
        if (!this.LJ) {
            return MathKt__MathJVMKt.roundToInt(this.LIZ.getProgress() + (width * this.LIZ.getMax()));
        }
        this.LIZLLL = false;
        return -1;
    }
}
