package X;

import android.widget.SeekBar;
import com.ss.android.ugc.aweme.listen.v2.widget.ListenAwemeSeekBar;
import java.util.Iterator;

/* renamed from: X.0X2t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C846560X2t implements SeekBar.OnSeekBarChangeListener {
    public final /* synthetic */ ListenAwemeSeekBar a;

    public C846560X2t(ListenAwemeSeekBar listenAwemeSeekBar) {
        this.a = listenAwemeSeekBar;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
        ListenAwemeSeekBar listenAwemeSeekBar = this.a;
        listenAwemeSeekBar.f11002m = true;
        Iterator<SeekBar.OnSeekBarChangeListener> it = listenAwemeSeekBar.p.iterator();
        while (it.hasNext()) {
            it.next().onStartTrackingTouch(seekBar);
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
        ListenAwemeSeekBar listenAwemeSeekBar = this.a;
        listenAwemeSeekBar.f11002m = false;
        Iterator<SeekBar.OnSeekBarChangeListener> it = listenAwemeSeekBar.p.iterator();
        while (it.hasNext()) {
            it.next().onStopTrackingTouch(seekBar);
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        Iterator<SeekBar.OnSeekBarChangeListener> it = this.a.p.iterator();
        while (it.hasNext()) {
            it.next().onProgressChanged(seekBar, i, z);
        }
    }
}
