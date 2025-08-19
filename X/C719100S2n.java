package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.effect.EffectPointModel;
import com.ss.android.ugc.aweme.services.video.VEVolumeChangeOp;
import dmt.av.video.VEPreviewMusicParams;
import dmt.av.video.VEPreviewParams;
import java.util.ArrayList;
import kotlin.Deprecated;

/* renamed from: X.0S2n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C719100S2n extends ViewModel {
    public MutableLiveData<VEPreviewParams> a;
    public MutableLiveData<VEPreviewMusicParams> b;
    public MutableLiveData<C0S24> c;
    public C908020Zcz<C713310Rri> d;
    public MutableLiveData<C715290Ruu> e;
    public C0S1J<C714970RuO> f;
    public MutableLiveData<VEVolumeChangeOp> g;
    public MutableLiveData<C714510Rte> h;
    public MutableLiveData<C714480Rtb> i;
    public MutableLiveData<Boolean> j;
    public MutableLiveData<C719460S3x> k;
    public MutableLiveData<Boolean> l;

    /* renamed from: m, reason: collision with root package name */
    public final ArrayList<EffectPointModel> f2132m = new ArrayList<>();

    @Deprecated(message = "")
    public final void Yk1() {
        if (this.c == null) {
            this.c = new MutableLiveData<>();
        }
    }

    public final MutableLiveData<VEPreviewMusicParams> al1() {
        if (this.b == null) {
            this.b = new MutableLiveData<>();
        }
        return this.b;
    }

    public final MutableLiveData<Boolean> Zk1() {
        if (this.l == null) {
            MutableLiveData<Boolean> mutableLiveData = new MutableLiveData<>();
            this.l = mutableLiveData;
            mutableLiveData.setValue(Boolean.FALSE);
        }
        return this.l;
    }
}
