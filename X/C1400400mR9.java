package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.listen.player.AudioPlayMode;
import com.ss.android.ugc.aweme.listen.utils.ListenAwemeKVUtils;
import com.ss.android.ugc.aweme.listen.v2.experiment.ManualRadioModeExperiment;
import com.ss.android.ugc.aweme.listen.v2.player.ListenAwemeNewPlayer;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mR9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1400400mR9 extends ViewModel {
    public final ListenAwemeNewPlayer a;
    public final MutableLiveData<Boolean> b;
    public final MutableLiveData<Boolean> c;
    public boolean d;
    public boolean e;
    public AudioPlayMode f;
    public boolean g;

    public C1400400mR9(ListenAwemeNewPlayer player) {
        Intrinsics.checkNotNullParameter(player, "player");
        this.a = player;
        this.b = new MutableLiveData<>(Boolean.FALSE);
        this.c = new MutableLiveData<>();
        this.e = true;
        Lazy lazy = ListenAwemeKVUtils.LIZ;
        this.g = ((Boolean) ListenAwemeKVUtils.LIZIZ("manual_radio_mode", Boolean.valueOf(ManualRadioModeExperiment.LIZ().LIZIZ()))).booleanValue();
    }
}
