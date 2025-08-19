package X;

import android.widget.SeekBar;

/* renamed from: X.0QbN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC677700QbN implements SeekBar.OnSeekBarChangeListener {
    public void LIZ(float f) {
    }

    public abstract void LIZIZ(SeekBar seekBar, boolean z);

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
        LIZIZ(seekBar, false);
    }
}
