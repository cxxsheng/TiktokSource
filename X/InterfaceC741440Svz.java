package X;

import android.graphics.Bitmap;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.effect.EffectPointModel;
import com.ss.android.ugc.aweme.services.video.VEVolumeChangeOp;
import java.util.ArrayList;

/* renamed from: X.0Svz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public interface InterfaceC741440Svz {
    MutableLiveData<Boolean> Sh();

    ArrayList<EffectPointModel> ci();

    void di(VEVolumeChangeOp vEVolumeChangeOp);

    C0S1J<C714970RuO> ei();

    LiveData<Boolean> fi();

    MutableLiveData<Bitmap> getFirstFrameBitmap();

    MutableLiveData<C715290Ruu> getPreviewControl();

    MutableLiveData<Integer> getTrackType();

    LiveData<C0S1H> gi();

    C908020Zcz<C713310Rri> hi();

    MutableLiveData<Boolean> ii();

    LiveData<C714970RuO> n4();
}
