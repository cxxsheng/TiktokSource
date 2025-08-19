package X;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModelHelper;
import com.bytedance.android.live.broadcast.viewmodel.PreInitFragmentContext;
import com.bytedance.android.livesdkapi.config.FastStartLiveConfig;
import java.util.ArrayList;

/* renamed from: X.0neJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public interface InterfaceC1447000neJ {
    void LIZ(Context context, FastStartLiveConfig fastStartLiveConfig, InterfaceC1446490ndU interfaceC1446490ndU);

    void LIZIZ(long j, String[] strArr);

    C1446400ndL LIZJ(ArrayList arrayList, C1446260nd7 c1446260nd7);

    void LIZLLL(Bundle bundle, long j, String[] strArr);

    void LJ(FragmentActivity fragmentActivity, FastStartLiveConfig fastStartLiveConfig, InterfaceC1446490ndU interfaceC1446490ndU);

    PreInitFragmentContext LJFF();

    void LJI(String[] strArr);

    StartLiveViewModelHelper LJII(StartLiveViewModel startLiveViewModel);

    void LJIIIIZZ();

    void destroyInitStartLiveData(boolean z);

    void fastStartLivePreLoad(FragmentActivity fragmentActivity, FastStartLiveConfig fastStartLiveConfig);

    void preInitStartLiveData(String[] strArr);
}
