package com.bytedance.android.live.soloktv.tuningpanel.ability;

import X.C0C07;
import X.C0PQ6;
import X.C1621630sBy;
import X.C289910BHu;
import X.C652510Pbq;
import X.C653560PdX;
import X.C653580PdZ;
import X.InterfaceC1162704Zy;
import X.InterfaceC651310PZu;
import android.content.Context;
import android.text.TextUtils;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.ktv.common.util.KtvUtilsKt;
import com.bytedance.android.live.soloktv.record.SoloKtvRecordManager;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class SoloKtvTuningMusicControl implements InterfaceC651310PZu {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(117));

    @Override // X.InterfaceC651310PZu
    public final long LIZIZ() {
        return 0L;
    }

    @Override // X.InterfaceC651310PZu
    public final void LJ() {
    }

    @Override // X.InterfaceC651310PZu
    public final void LJFF() {
    }

    @Override // X.InterfaceC651310PZu
    public final void LJI(MusicPanel musicPanel) {
    }

    @Override // X.InterfaceC651310PZu
    public final boolean LJIIIIZZ() {
        return false;
    }

    @Override // X.InterfaceC651310PZu
    public final MusicPanel LJIIJ() {
        return null;
    }

    @Override // X.InterfaceC651310PZu
    public final void LJIILIIL() {
    }

    @Override // X.InterfaceC651310PZu
    public final long LJIILL() {
        return 0L;
    }

    @Override // X.InterfaceC651310PZu
    public final void clearData() {
    }

    @Override // X.InterfaceC651310PZu
    public final boolean LIZJ() {
        if (!LJIIL()) {
            ToastUtil.centerToast(R.string.__res_0x7f119e83);
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC651310PZu
    public final boolean LIZ() {
        MutableLiveData<Boolean> mutableLiveData;
        Boolean value;
        C653580PdZ.G.getClass();
        SoloKtvRecordManager soloKtvRecordManager = C652510Pbq.LIZ().n;
        if (soloKtvRecordManager != null && (mutableLiveData = soloKtvRecordManager.LJIJ) != null && (value = mutableLiveData.getValue()) != null) {
            return value.booleanValue();
        }
        return false;
    }

    @Override // X.InterfaceC651310PZu
    public final boolean LJIIJJI() {
        MusicPanel musicPanel = (MusicPanel) this.LIZ.getValue();
        if (musicPanel != null && KtvUtilsKt.LJJIIZI(musicPanel)) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC651310PZu
    public final boolean LJIIL() {
        MusicPanel value;
        C653580PdZ.G.getClass();
        InterfaceC1162704Zy<MusicPanel> interfaceC1162704ZyAl1 = C652510Pbq.LIZ().al1();
        String midiLocalPath = null;
        if (interfaceC1162704ZyAl1 != null && (value = interfaceC1162704ZyAl1.getValue()) != null) {
            midiLocalPath = value.getMidiLocalPath();
        }
        return !TextUtils.isEmpty(midiLocalPath);
    }

    @Override // X.InterfaceC651310PZu
    public final boolean LJIILJJIL() {
        C653560PdX.LIZ.getClass();
        if (C653560PdX.LJIIIIZZ()) {
            ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f114fb5));
            return false;
        }
        if (LJIIJJI()) {
            return true;
        }
        MusicPanel musicPanel = (MusicPanel) this.LIZ.getValue();
        if (musicPanel != null && KtvUtilsKt.LJIILL(musicPanel)) {
            ToastUtil.centerToast(R.string.__res_0x7f119e80);
        } else {
            MusicPanel musicPanel2 = (MusicPanel) this.LIZ.getValue();
            if (musicPanel2 != null && KtvUtilsKt.LJIILJJIL(musicPanel2)) {
                ToastUtil.centerToast(R.string.__res_0x7f119e82);
                return false;
            }
        }
        return false;
    }

    @Override // X.InterfaceC651310PZu
    public final Disposable LJII(Consumer<C0PQ6> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        return null;
    }

    @Override // X.InterfaceC651310PZu
    public final void LJIJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.InterfaceC651310PZu
    public final void LJIILLIIL(boolean z) {
        int i;
        MutableLiveData<Boolean> mutableLiveData;
        C653580PdZ.G.getClass();
        SoloKtvRecordManager soloKtvRecordManager = C652510Pbq.LIZ().n;
        if (soloKtvRecordManager != null && (mutableLiveData = soloKtvRecordManager.LJIJ) != null) {
            mutableLiveData.setValue(Boolean.valueOf(z));
        }
        PluginProperty<Boolean> pluginProperty = C0C07.LJJJLL;
        Boolean boolValueOf = Boolean.valueOf(z);
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, boolValueOf);
        if (z) {
            i = R.string.__res_0x7f119ef0;
        } else {
            i = R.string.__res_0x7f119eef;
        }
        ToastUtil.centerToast(i);
    }

    @Override // X.InterfaceC651310PZu
    public final void LIZLLL(LifecycleOwner owner, Observer<Boolean> observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
    }

    @Override // X.InterfaceC651310PZu
    public final void LJIIIZ(LifecycleOwner owner, Observer<Boolean> observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
    }

    @Override // X.InterfaceC651310PZu
    public final void LJIIZILJ(LifecycleOwner owner, Observer<Boolean> observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
    }
}
