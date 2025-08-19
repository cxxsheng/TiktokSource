package X;

import android.os.SystemClock;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.livesdk.chatroom.event.AppLifecycleEvent;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;

/* renamed from: X.0Uro, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C789810Uro {
    public static final /* synthetic */ int LJIIJJI = 0;
    public long LIZIZ;
    public boolean LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public boolean LJI;
    public final CompositeDisposable LIZ = new CompositeDisposable();
    public long LIZJ = -1;
    public final MutableLiveData<Boolean> LJII = new MutableLiveData<>();
    public final MutableLiveData<Boolean> LJIIIIZZ = new MutableLiveData<>();
    public final MutableLiveData<Integer> LJIIIZ = new MutableLiveData<>();
    public String LJIIJ = LiveAudienceAvatarConfig.DEFAULT;

    public final void LIZIZ() {
        this.LIZIZ = 0L;
        this.LIZJ = -1L;
        this.LIZLLL = false;
        this.LJFF = false;
        this.LJI = false;
        this.LJ = false;
    }

    public final void onAppLifecycleEvent(AppLifecycleEvent appLifecycleEvent) {
        if (appLifecycleEvent == null) {
            return;
        }
        this.LJIIIZ.setValue(Integer.valueOf(appLifecycleEvent.getState()));
    }

    public final void onEvent(C0UQW c0uqw) {
        if (c0uqw == null) {
            return;
        }
        int i = c0uqw.LIZ;
        if (i != 2) {
            if (i != 3) {
                if (i != 6) {
                    return;
                }
            } else {
                if (this.LIZJ <= 0) {
                    return;
                }
                this.LIZIZ += SystemClock.elapsedRealtime() - this.LIZJ;
                this.LIZJ = -1L;
                return;
            }
        }
        if (this.LIZJ >= 0) {
            return;
        }
        this.LIZJ = SystemClock.elapsedRealtime();
    }

    public final void onMiniGameEvent(C0UQY c0uqy) {
        if (c0uqy == null) {
            return;
        }
        int i = c0uqy.LIZ;
        if (i != 1) {
            if (i != 2 || C635660Opl.LIZ.getValue().booleanValue()) {
                return;
            }
            LIZJ(true, false);
            return;
        }
        this.LJII.setValue(Boolean.TRUE);
        this.LJ = true;
    }

    public final <T> void LIZ(Class<T> cls, Consumer<T> consumer) {
        CompositeDisposable compositeDisposable = this.LIZ;
        if (compositeDisposable != null) {
            compositeDisposable.add(RxBus.LIZJ().LIZIZ(cls).observeOn(AndroidSchedulers.mainThread()).subscribe(consumer));
        }
    }

    public final void LIZJ(boolean z, boolean z2) {
        if (z) {
            this.LJFF = z;
        }
        if (z2) {
            this.LJI = z2;
        }
        if (C635660Opl.LIZ.getValue().booleanValue()) {
            if (this.LJ && this.LJI) {
                this.LJIIIIZZ.setValue(Boolean.TRUE);
                LIZIZ();
                return;
            }
            return;
        }
        if (!this.LJ || !this.LJFF || !this.LJI) {
            return;
        }
        this.LJIIIIZZ.setValue(Boolean.TRUE);
        LIZIZ();
    }
}
