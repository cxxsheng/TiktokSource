package X;

import Y.AConsumerS116S0100000_29;
import Y.AConsumerS97S0100000_9;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.infoSticker.InfoStickerRepository;
import com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectChannelResponse;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.util.Queue;
import java.util.concurrent.LinkedBlockingQueue;

/* renamed from: X.0lFM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1354650lFM extends ViewModel {
    public final InfoStickerRepository a;
    public final InterfaceC1354390lEw b;
    public final InterfaceC413530G3g c;
    public final InterfaceC1354150lEY d;
    public MutableLiveData<Effect> e;
    public int f;
    public VideoPublishEditModel g;
    public MutableLiveData<LiveDataWrapper<EffectChannelResponse>> h;
    public MutableLiveData<Integer> i;
    public CompositeDisposable j = new CompositeDisposable();
    public final Queue<Effect> k = new LinkedBlockingQueue();
    public boolean l = false;

    public final MutableLiveData<Effect> Yk1() {
        if (this.e == null) {
            this.e = new MutableLiveData<>();
        }
        return this.e;
    }

    public final CompositeDisposable getCompositeDisposable() {
        if (this.j == null) {
            this.j = new CompositeDisposable();
        }
        return this.j;
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        CompositeDisposable compositeDisposable = this.j;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
            this.j = null;
        }
        super.onCleared();
    }

    public final void al1() {
        Effect effect;
        if (!this.l || (effect = (Effect) ((LinkedBlockingQueue) this.k).poll()) == null) {
            return;
        }
        getCompositeDisposable().add(this.b.LIZJ(effect, false).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS116S0100000_29(this, effect, 89), new AConsumerS116S0100000_29(this, effect, 90)));
    }

    public final MutableLiveData Zk1() {
        MutableLiveData<LiveDataWrapper<EffectChannelResponse>> mutableLiveData = this.h;
        if (mutableLiveData == null || mutableLiveData.getValue().LIZIZ == LiveDataWrapper.STATUS.ERROR) {
            MutableLiveData<LiveDataWrapper<EffectChannelResponse>> mutableLiveData2 = new MutableLiveData<>();
            this.h = mutableLiveData2;
            mutableLiveData2.setValue(LiveDataWrapper.LIZLLL(LiveDataWrapper.STATUS.LOADING, null));
            getCompositeDisposable().add(this.c.LJJIIJZLJL().observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS97S0100000_9(this, 27), new AConsumerS97S0100000_9(this, 28)));
        }
        return this.h;
    }

    public C1354650lFM(InfoStickerRepository infoStickerRepository, InterfaceC413530G3g interfaceC413530G3g, InterfaceC1354390lEw interfaceC1354390lEw, InterfaceC1354150lEY interfaceC1354150lEY) {
        this.a = infoStickerRepository;
        this.c = interfaceC413530G3g;
        this.b = interfaceC1354390lEw;
        this.d = interfaceC1354150lEY;
    }
}
