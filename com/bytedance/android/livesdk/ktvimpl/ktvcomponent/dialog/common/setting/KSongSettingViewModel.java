package com.bytedance.android.livesdk.ktvimpl.ktvcomponent.dialog.common.setting;

import X.C0AYX;
import X.C0AYY;
import X.C269730Aau;
import X.C309490Bxw;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.model.UpdateSongSettingType;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.ALambdaS889S0100000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class KSongSettingViewModel extends ViewModel implements C0AYX {
    public static final /* synthetic */ int c = 0;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS301S0000000_5.get$arr$(1148));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS301S0000000_5.get$arr$(1149));

    @Override // X.C0AYX
    public final MutableLiveData<C269730Aau> Kk0() {
        return (MutableLiveData) this.b.getValue();
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        ((CompositeDisposable) this.a.getValue()).clear();
    }

    @Override // X.C0AYX
    public final void LT0(UpdateSongSettingType updateSongSettingType, boolean z, Function1<? super Boolean, Unit> function1) {
        Intrinsics.checkNotNullParameter(updateSongSettingType, "updateSongSettingType");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (updateSongSettingType == UpdateSongSettingType.AUDIENCE_ADD_SONG) {
            Disposable disposableLIZ = C0AYY.LIZ.LIZ(jCurrentTimeMillis, C309490Bxw.LIZJ().getRoomId(), z, new ALambdaS889S0100000_5(function1, (Function1<? super IBaseUser, Unit>) 173), new ALambdaS889S0100000_5(function1, (Function1<? super IBaseUser, Unit>) 174));
            if (disposableLIZ != null) {
                RxUtilKt.LIZIZ(disposableLIZ, (CompositeDisposable) this.a.getValue());
                return;
            }
            return;
        }
        if (updateSongSettingType == UpdateSongSettingType.AUDIENCE_MULTI_CHORUS) {
            Disposable disposableLIZJ = C0AYY.LIZ.LIZJ(jCurrentTimeMillis, C309490Bxw.LIZJ().getRoomId(), z, new ALambdaS889S0100000_5(function1, (Function1<? super IBaseUser, Unit>) 176), new ALambdaS889S0100000_5(function1, (Function1<? super IBaseUser, Unit>) 177));
            if (disposableLIZJ == null) {
                return;
            }
            RxUtilKt.LIZIZ(disposableLIZJ, (CompositeDisposable) this.a.getValue());
            return;
        }
        if (updateSongSettingType != UpdateSongSettingType.HIDE_LYRICS_SUBTITLE_OPEN) {
            return;
        }
        C0AYY.LIZ.LIZIZ(jCurrentTimeMillis, C309490Bxw.LIZJ().getRoomId(), Boolean.valueOf(z), new ALambdaS889S0100000_5(function1, (Function1<? super IBaseUser, Unit>) 179), new ALambdaS889S0100000_5(function1, (Function1<? super IBaseUser, Unit>) 180));
    }
}
