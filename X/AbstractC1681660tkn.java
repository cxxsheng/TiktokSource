package X;

import android.widget.SeekBar;

/* renamed from: X.0tkn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public abstract class AbstractC1681660tkn implements SeekBar.OnSeekBarChangeListener {
    public abstract void LIZJ(SeekBar seekBar, boolean z);

    public void LIZLLL() {
    }

    public void LJ() {
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
        LIZJ(seekBar, false);
    }

    public void LJL(SeekBar seekBar, int i) {
        if (seekBar != null) {
            seekBar.setProgress(seekBar.getProgress() + i);
        }
    }
}
