package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.lifecycle.ViewModelStoreOwner;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.ss.ugc.android.editor.preview.PreviewPanelViewModel;
import com.ss.ugc.android.editor.preview.gesture.GestureScene;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Sdu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C730230Sdu {
    public FragmentActivity LIZJ;
    public Fragment LIZLLL;
    public NLEEditor LJ;
    public ViewModelStoreOwner LJFF;
    public float LJII;
    public float LJIIIIZZ;
    public boolean LJIIIZ;
    public Pair<Float, Float> LJIIL;
    public LifecycleOwner LJIILIIL;
    public final HashMap<String, InterfaceC730200Sdr> LIZ = new HashMap<>();
    public boolean LIZIZ = true;
    public GestureScene LJI = GestureScene.DEFAULT;
    public Integer LJIIJ = 0;
    public Integer LJIIJJI = 0;

    public final C730180Sdp LIZ() {
        PreviewPanelViewModel previewPanelViewModel;
        C730180Sdp c730180Sdp = new C730180Sdp();
        c730180Sdp.LIZ = this.LIZJ;
        c730180Sdp.LIZIZ = this.LIZLLL;
        c730180Sdp.LIZLLL = this.LJFF;
        c730180Sdp.LJ = this.LJIILIIL;
        c730180Sdp.LJI.putAll(this.LIZ);
        NLEModel nLEModelLJIIIZ = null;
        if (c730180Sdp.LIZLLL != null) {
            ViewModelStoreOwner viewModelStoreOwner = c730180Sdp.LIZLLL;
            Intrinsics.checkNotNull(viewModelStoreOwner);
            previewPanelViewModel = (PreviewPanelViewModel) new ViewModelProvider(viewModelStoreOwner).get(PreviewPanelViewModel.class);
        } else {
            FragmentActivity fragmentActivity = c730180Sdp.LIZ;
            if (fragmentActivity != null) {
                Intrinsics.checkNotNull(fragmentActivity);
                previewPanelViewModel = (PreviewPanelViewModel) ViewModelProviders.of(fragmentActivity).get(PreviewPanelViewModel.class);
            } else {
                Fragment fragment = c730180Sdp.LIZIZ;
                if (fragment != null) {
                    Intrinsics.checkNotNull(fragment);
                    previewPanelViewModel = (PreviewPanelViewModel) ViewModelProviders.of(fragment).get(PreviewPanelViewModel.class);
                } else {
                    previewPanelViewModel = null;
                }
            }
        }
        c730180Sdp.LJFF = previewPanelViewModel;
        if (previewPanelViewModel != null) {
            previewPanelViewModel.k = this.LJ;
            MutableLiveData<NLEModel> mutableLiveData = previewPanelViewModel.a;
            if (mutableLiveData != null) {
                NLEEditor nLEEditor = this.LJ;
                if (nLEEditor != null) {
                    nLEModelLJIIIZ = nLEEditor.LJIIIZ();
                }
                mutableLiveData.setValue(nLEModelLJIIIZ);
            }
        }
        PreviewPanelViewModel previewPanelViewModel2 = c730180Sdp.LJFF;
        if (previewPanelViewModel2 != null) {
            previewPanelViewModel2.l = this.LJII;
            previewPanelViewModel2.f14141m = this.LJIIIIZZ;
            previewPanelViewModel2.n = this.LJIIIZ;
            previewPanelViewModel2.o = this.LJIIJ;
            previewPanelViewModel2.p = this.LJIIJJI;
            MutableLiveData<Pair<Float, Float>> mutableLiveData2 = previewPanelViewModel2.f;
            if (mutableLiveData2 != null) {
                mutableLiveData2.setValue(this.LJIIL);
            }
        }
        c730180Sdp.LJII = this.LIZIZ;
        c730180Sdp.LIZJ = this.LJI;
        return c730180Sdp;
    }

    public final void LIZIZ(String materialKey, InterfaceC730200Sdr material) {
        Intrinsics.checkNotNullParameter(materialKey, "materialKey");
        Intrinsics.checkNotNullParameter(material, "material");
        this.LIZ.put(materialKey, material);
    }
}
