package X;

import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.closefriends.audio.wave.IAudioWaveProgressWidget;
import com.ss.android.ugc.aweme.closefriends.audio.wave.player.IAudioPlayerContext;
import com.ss.android.ugc.aweme.closefriends.audio.wave.ui.IAudioViewContext;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel;
import kotlin.Unit;

/* renamed from: X.0mP6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1399130mP6 extends QViewModel {
    public static final /* synthetic */ int g = 0;
    public IAudioViewContext a;
    public IAudioPlayerContext b;
    public IAudioWaveProgressWidget c;
    public final MutableLiveData<Unit> d = new MutableLiveData<>();
    public final MutableLiveData<Unit> e = new MutableLiveData<>();
    public final MutableLiveData<Unit> f = new MutableLiveData<>();

    public final void Yk1() {
        this.d.setValue(Unit.INSTANCE);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel, androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.a = null;
        this.c = null;
    }
}
