package X;

import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.listen.v2.player.ListenAwemeNewPlayer;
import com.ss.android.ugc.aweme.listen.v2.presenter.control.ListenAwemeFastForwardPresenter;
import com.ss.android.ugc.aweme.listen.v2.viewmodel.ListenAwemeFragmentVM;
import com.ss.android.ugc.aweme.listen.v2.widget.LongPressCheckImageView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13sT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20189813sT implements C052K {
    public final /* synthetic */ ListenAwemeFastForwardPresenter LIZ;

    public C20189813sT(ListenAwemeFastForwardPresenter listenAwemeFastForwardPresenter) {
        this.LIZ = listenAwemeFastForwardPresenter;
    }

    @Override // X.C052K
    public final void LIZ(View v) {
        MutableLiveData<Boolean> mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2;
        Intrinsics.checkNotNullParameter(v, "v");
        C1400400mR9 c1400400mR9Y = this.LIZ.Y();
        if (c1400400mR9Y != null && (mutableLiveData = c1400400mR9Y.b) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE)) {
            ListenAwemeNewPlayer listenAwemeNewPlayerX = this.LIZ.X();
            if (listenAwemeNewPlayerX != null) {
                listenAwemeNewPlayerX.LJIJ(this.LIZ.k);
            }
            C1400400mR9 c1400400mR9Y2 = this.LIZ.Y();
            if (c1400400mR9Y2 != null && (mutableLiveData2 = c1400400mR9Y2.b) != null) {
                mutableLiveData2.setValue(Boolean.FALSE);
            }
            LongPressCheckImageView longPressCheckImageView = this.LIZ.i;
            if (longPressCheckImageView != null) {
                longPressCheckImageView.setImageResource(R.drawable.__res_0x7f0842bd);
                longPressCheckImageView.setBackgroundResource(R.drawable.__res_0x7f0842b4);
                Drawable background = longPressCheckImageView.getBackground();
                if (background != null) {
                    background.setLevel(0);
                }
            }
        }
    }

    @Override // X.C052K
    public final void LIZIZ(View v) {
        float f;
        MutableLiveData<Boolean> mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2;
        Intrinsics.checkNotNullParameter(v, "v");
        C1400400mR9 c1400400mR9Y = this.LIZ.Y();
        if (c1400400mR9Y != null && (mutableLiveData2 = c1400400mR9Y.c) != null && Intrinsics.areEqual(mutableLiveData2.getValue(), Boolean.TRUE)) {
            return;
        }
        ListenAwemeFastForwardPresenter listenAwemeFastForwardPresenter = this.LIZ;
        ListenAwemeNewPlayer listenAwemeNewPlayerX = listenAwemeFastForwardPresenter.X();
        if (listenAwemeNewPlayerX != null) {
            f = listenAwemeNewPlayerX.LJIIJJI;
        } else {
            f = 1.0f;
        }
        listenAwemeFastForwardPresenter.k = f;
        ListenAwemeNewPlayer listenAwemeNewPlayerX2 = this.LIZ.X();
        if (listenAwemeNewPlayerX2 != null) {
            listenAwemeNewPlayerX2.LJIIJJI();
        }
        ListenAwemeNewPlayer listenAwemeNewPlayerX3 = this.LIZ.X();
        if (listenAwemeNewPlayerX3 != null) {
            listenAwemeNewPlayerX3.LJIJ(2.0f);
        }
        LongPressCheckImageView longPressCheckImageView = this.LIZ.i;
        if (longPressCheckImageView != null) {
            longPressCheckImageView.setImageResource(R.drawable.__res_0x7f0842bc);
        }
        LongPressCheckImageView longPressCheckImageView2 = this.LIZ.i;
        if (longPressCheckImageView2 != null) {
            longPressCheckImageView2.setBackgroundResource(0);
        }
        C1400400mR9 c1400400mR9Y2 = this.LIZ.Y();
        if (c1400400mR9Y2 != null && (mutableLiveData = c1400400mR9Y2.b) != null) {
            mutableLiveData.setValue(Boolean.TRUE);
        }
        ListenAwemeFragmentVM listenAwemeFragmentVMU = this.LIZ.U();
        if (listenAwemeFragmentVMU != null) {
            C20139813kP.LIZLLL(listenAwemeFragmentVMU, "front", "press");
        }
    }
}
