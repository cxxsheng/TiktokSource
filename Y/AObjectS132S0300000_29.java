package Y;

import X.InterfaceC1404230mXK;
import androidx.lifecycle.LiveData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.infoSticker.WeatherModel;
import com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper;
import com.ss.android.ugc.aweme.tools.infini.sticker.panel.InfiniStickerPanelComponent;
import com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.logic.TemperatureException;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.sticker.panel.EditStickerPanelViewModel;
import io.reactivex.SingleEmitter;
import kotlin.TuplesKt;

/* loaded from: classes24.dex */
public class AObjectS132S0300000_29 implements Observer {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
            case 3:
                onChanged$3(this, obj);
                break;
        }
    }

    public static final void onChanged$0(AObjectS132S0300000_29 aObjectS132S0300000_29, Object obj) {
        ((Observer) aObjectS132S0300000_29.l0).onChanged(obj);
        if (!((InterfaceC1404230mXK) aObjectS132S0300000_29.l1).LIZ()) {
            ((LiveData) aObjectS132S0300000_29.l2).removeObserver(aObjectS132S0300000_29);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$1(AObjectS132S0300000_29 aObjectS132S0300000_29, Object obj) {
        Integer numValueOf;
        LiveDataWrapper liveDataWrapper = (LiveDataWrapper) obj;
        if (liveDataWrapper != null) {
            LiveDataWrapper.STATUS status = liveDataWrapper.LIZIZ;
            if (status == LiveDataWrapper.STATUS.SUCCESS) {
                if (!((SingleEmitter) aObjectS132S0300000_29.l0).isDisposed()) {
                    SingleEmitter singleEmitter = (SingleEmitter) aObjectS132S0300000_29.l0;
                    Effect effect = (Effect) aObjectS132S0300000_29.l1;
                    WeatherModel weatherModel = (WeatherModel) liveDataWrapper.LIZ;
                    if (weatherModel != null) {
                        numValueOf = Integer.valueOf(weatherModel.LJJLIIIJLJLI());
                    } else {
                        numValueOf = null;
                    }
                    singleEmitter.onSuccess(TuplesKt.to(effect, String.valueOf(numValueOf)));
                }
                LiveData liveData = (LiveData) aObjectS132S0300000_29.l2;
                if (liveData != null) {
                    liveData.removeObserver(aObjectS132S0300000_29);
                    return;
                }
                return;
            }
            if (status != LiveDataWrapper.STATUS.ERROR) {
                return;
            }
            if (!((SingleEmitter) aObjectS132S0300000_29.l0).isDisposed()) {
                ((SingleEmitter) aObjectS132S0300000_29.l0).onError(new InfiniStickerPanelComponent.TemperatureException());
            }
            LiveData liveData2 = (LiveData) aObjectS132S0300000_29.l2;
            if (liveData2 == null) {
                return;
            }
            liveData2.removeObserver(aObjectS132S0300000_29);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$2(AObjectS132S0300000_29 aObjectS132S0300000_29, Object obj) {
        Integer numValueOf;
        LiveDataWrapper liveDataWrapper = (LiveDataWrapper) obj;
        if (liveDataWrapper != null) {
            LiveDataWrapper.STATUS status = liveDataWrapper.LIZIZ;
            if (status == LiveDataWrapper.STATUS.SUCCESS) {
                if (!((SingleEmitter) aObjectS132S0300000_29.l0).isDisposed()) {
                    SingleEmitter singleEmitter = (SingleEmitter) aObjectS132S0300000_29.l0;
                    Effect effect = (Effect) aObjectS132S0300000_29.l1;
                    WeatherModel weatherModel = (WeatherModel) liveDataWrapper.LIZ;
                    if (weatherModel != null) {
                        numValueOf = Integer.valueOf(weatherModel.LJJLIIIJLJLI());
                    } else {
                        numValueOf = null;
                    }
                    singleEmitter.onSuccess(TuplesKt.to(effect, String.valueOf(numValueOf)));
                }
                LiveData liveData = (LiveData) aObjectS132S0300000_29.l2;
                if (liveData != null) {
                    liveData.removeObserver(aObjectS132S0300000_29);
                    return;
                }
                return;
            }
            if (status != LiveDataWrapper.STATUS.ERROR) {
                return;
            }
            if (!((SingleEmitter) aObjectS132S0300000_29.l0).isDisposed()) {
                ((SingleEmitter) aObjectS132S0300000_29.l0).onError(new TemperatureException());
            }
            LiveData liveData2 = (LiveData) aObjectS132S0300000_29.l2;
            if (liveData2 == null) {
                return;
            }
            liveData2.removeObserver(aObjectS132S0300000_29);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$3(AObjectS132S0300000_29 aObjectS132S0300000_29, Object obj) {
        Integer numValueOf;
        LiveDataWrapper liveDataWrapper = (LiveDataWrapper) obj;
        if (liveDataWrapper != null) {
            LiveDataWrapper.STATUS status = liveDataWrapper.LIZIZ;
            if (status == LiveDataWrapper.STATUS.SUCCESS) {
                if (!((SingleEmitter) aObjectS132S0300000_29.l0).isDisposed()) {
                    SingleEmitter singleEmitter = (SingleEmitter) aObjectS132S0300000_29.l0;
                    Effect effect = (Effect) aObjectS132S0300000_29.l1;
                    WeatherModel weatherModel = (WeatherModel) liveDataWrapper.LIZ;
                    if (weatherModel != null) {
                        numValueOf = Integer.valueOf(weatherModel.LJJLIIIJLJLI());
                    } else {
                        numValueOf = null;
                    }
                    singleEmitter.onSuccess(TuplesKt.to(effect, String.valueOf(numValueOf)));
                }
                ((LiveData) aObjectS132S0300000_29.l2).removeObserver(aObjectS132S0300000_29);
                return;
            }
            if (status != LiveDataWrapper.STATUS.ERROR) {
                return;
            }
            if (!((SingleEmitter) aObjectS132S0300000_29.l0).isDisposed()) {
                ((SingleEmitter) aObjectS132S0300000_29.l0).onError(new EditStickerPanelViewModel.TemperatureException());
            }
            ((LiveData) aObjectS132S0300000_29.l2).removeObserver(aObjectS132S0300000_29);
        }
    }

    public AObjectS132S0300000_29(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
