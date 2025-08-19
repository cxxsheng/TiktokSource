package X;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.ktv.common.model.bean.TuningEffectItem;
import com.bytedance.android.live.soloktv.SoloKtvActivity;
import com.bytedance.android.live.soloktv.view.SoloKtvAlignVoiceView;
import com.bytedance.android.live.soloktv.viewmodel.SoloKtvEditViewModel;
import com.bytedance.android.livesdk.chatroom.ui.LiveDoubleColorBallAnimationView;
import com.bytedance.android.livesdk.widget.SeekBarWithProgress;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PoS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C660330PoS extends Fragment implements SceneInterface {
    public static final /* synthetic */ int u = 0;
    public View c;
    public View d;
    public SoloKtvAlignVoiceView e;
    public SeekBarWithProgress f;
    public SeekBarWithProgress g;
    public TextView h;
    public FrameLayout j;
    public LiveDoubleColorBallAnimationView k;
    public RecyclerView l;

    /* renamed from: m, reason: collision with root package name */
    public C660340PoT f1975m;
    public SoloKtvEditViewModel n;
    public TuningEffectItem o;
    public long p;
    public String q = "";
    public String r = "";
    public String s = "";

    /* renamed from: t, reason: collision with root package name */
    public String f1976t = "";

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/live/soloktv/fragment/SoloKtvEditFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "SoloKtvEditFragment";
    }

    public final void uV() {
        int i;
        int i2;
        MutableLiveData<C660160PoB> mutableLiveData;
        C660160PoB value;
        MutableLiveData<C660160PoB> mutableLiveData2;
        C660160PoB value2;
        MutableLiveData<C660160PoB> mutableLiveData3;
        C660160PoB value3;
        SoloKtvEditViewModel soloKtvEditViewModel = this.n;
        if (soloKtvEditViewModel != null) {
            soloKtvEditViewModel.Yk1(C659820Pnd.LIZ);
        }
        SoloKtvEditViewModel soloKtvEditViewModel2 = this.n;
        if (soloKtvEditViewModel2 != null) {
            soloKtvEditViewModel2.Yk1(C659810Pnc.LIZ);
        }
        long j = this.p;
        String str = this.q;
        String str2 = this.r;
        SoloKtvEditViewModel soloKtvEditViewModel3 = this.n;
        int i3 = 50;
        if (soloKtvEditViewModel3 != null && (mutableLiveData3 = soloKtvEditViewModel3.a) != null && (value3 = mutableLiveData3.getValue()) != null) {
            i = value3.LIZ;
        } else {
            i = 50;
        }
        SoloKtvEditViewModel soloKtvEditViewModel4 = this.n;
        if (soloKtvEditViewModel4 != null && (mutableLiveData2 = soloKtvEditViewModel4.a) != null && (value2 = mutableLiveData2.getValue()) != null) {
            i3 = value2.LIZIZ;
        }
        SoloKtvEditViewModel soloKtvEditViewModel5 = this.n;
        if (soloKtvEditViewModel5 != null && (mutableLiveData = soloKtvEditViewModel5.a) != null && (value = mutableLiveData.getValue()) != null) {
            i2 = value.LIZJ;
        } else {
            i2 = 0;
        }
        C652710PcA.LJJJJJL(j, str, str2, "video_edit_page", i, i3, null, Integer.valueOf(i2), 64);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
        startActivity(new Intent(getContext(), (Class<?>) SoloKtvActivity.class));
    }

    public final void vV(TuningEffectItem tuningEffectItem, Boolean bool) {
        C660340PoT c660340PoT;
        int iLLLLIL;
        RecyclerView recyclerView;
        if (tuningEffectItem != null && (c660340PoT = this.f1975m) != null && (iLLLLIL = c660340PoT.LLLLIL(tuningEffectItem)) >= 0) {
            if (tuningEffectItem.isSelected() && ((iLLLLIL > 0 || Intrinsics.areEqual(bool, Boolean.TRUE)) && (recyclerView = this.l) != null)) {
                recyclerView.smoothScrollToPosition(iLLLLIL);
            }
            C660340PoT c660340PoT2 = this.f1975m;
            if (c660340PoT2 != null) {
                c660340PoT2.notifyItemRangeChanged(iLLLLIL, 1);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:127:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0190  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onViewCreated(android.view.View r13, android.os.Bundle r14) {
        /*
            Method dump skipped, instructions count: 614
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C660330PoS.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3570, viewGroup, false);
    }
}
