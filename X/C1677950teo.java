package X;

import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;

/* renamed from: X.0teo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1677950teo extends ViewModel {
    public static final /* synthetic */ int b = 0;
    public ISimPlayer a;

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        ISimPlayer iSimPlayer = this.a;
        if (iSimPlayer != null) {
            iSimPlayer.setOnUIPlayListener(null);
        }
        ISimPlayer iSimPlayer2 = this.a;
        if (iSimPlayer2 != null) {
            iSimPlayer2.release();
        }
        this.a = null;
    }
}
