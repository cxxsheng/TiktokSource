package X;

import Y.AObjectS173S0100000_36;
import android.view.View;
import android.view.ViewGroup;
import android.widget.SeekBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.ViewStubCompat;
import androidx.core.view.ViewCompat;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.filter.widget.FilterBeautySeekBar;
import com.ss.android.ugc.effectmanager.effect.model.ComposerNode;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xX2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1826890xX2 implements InterfaceC1827660xYH {
    public final LifecycleOwner LIZ;
    public final InterfaceC700130RRo LIZIZ;
    public final ViewGroup LIZJ;
    public final LiveData<List<ComposerNode>> LIZLLL;
    public final C1827240xXb LJ;
    public final Function1<ComposerNode, Unit> LJFF;
    public final RecyclerView LJI;
    public final FilterBeautySeekBar LJII;
    public final C1826880xX1 LJIIIIZZ;

    @Override // X.InterfaceC1828690xZw
    public final void LJIILLIIL() {
        this.LJI.setVisibility(0);
    }

    @Override // X.InterfaceC1828690xZw
    public final void LIZJ() {
        RecyclerView.Adapter adapter = this.LJI.getAdapter();
        Intrinsics.checkNotNull(adapter);
        adapter.notifyDataSetChanged();
    }

    @Override // X.InterfaceC1828690xZw
    public final void hideStickerView() {
        this.LJII.setVisibility(8);
        this.LJI.setVisibility(8);
    }

    @Override // X.InterfaceC1827660xYH
    public final void LIZIZ(ComposerNode composerNode) {
        List<? extends ComposerNode> listLLLLIL;
        C1826880xX1 c1826880xX1 = this.LJIIIIZZ;
        c1826880xX1.a = composerNode;
        if (composerNode != null) {
            listLLLLIL = C1826880xX1.LLLLIL(composerNode);
        } else {
            listLLLLIL = null;
        }
        c1826880xX1.b = listLLLLIL;
        this.LJIIIIZZ.notifyDataSetChanged();
    }

    @Override // X.InterfaceC1827660xYH
    public final void LIZ(ComposerNode node, final Function1<? super Integer, Unit> onProgressChanged) {
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(onProgressChanged, "onProgressChanged");
        this.LJII.setVisibility(0);
        this.LJII.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: X.0OFK
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onStartTrackingTouch(SeekBar seekBar) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onStopTrackingTouch(SeekBar seekBar) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
                onProgressChanged.invoke(Integer.valueOf(i));
            }
        });
    }

    public C1826890xX2(AppCompatActivity activity, LifecycleOwner lifecycleOwner, InterfaceC700130RRo stickerDataManager, ViewGroup rootView, MutableLiveData selectedComposerNodesLiveData, C1827240xXb configure, Function1 onClick) throws Throwable {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(stickerDataManager, "stickerDataManager");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(selectedComposerNodesLiveData, "selectedComposerNodesLiveData");
        Intrinsics.checkNotNullParameter(configure, "configure");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        this.LIZ = lifecycleOwner;
        this.LIZIZ = stickerDataManager;
        this.LIZJ = rootView;
        this.LIZLLL = selectedComposerNodesLiveData;
        this.LJ = configure;
        this.LJFF = onClick;
        C1826880xX1 c1826880xX1 = new C1826880xX1(this);
        this.LJIIIIZZ = c1826880xX1;
        View viewRequireViewById = ViewCompat.requireViewById(rootView, R.id.y_2_res_0x7f0aa4ef);
        Intrinsics.checkNotNull(viewRequireViewById, "null cannot be cast to non-null type androidx.appcompat.widget.ViewStubCompat");
        View viewLIZ = ((ViewStubCompat) viewRequireViewById).LIZ();
        View viewRequireViewById2 = ViewCompat.requireViewById(viewLIZ, R.id.ogi);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById2, "requireViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewRequireViewById2;
        this.LJI = recyclerView;
        recyclerView.setAdapter(c1826880xX1);
        recyclerView.setLayoutManager(new LinearLayoutManager(activity, 0, false));
        View viewRequireViewById3 = ViewCompat.requireViewById(viewLIZ, R.id.ev4);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById3, "requireViewById(...)");
        this.LJII = (FilterBeautySeekBar) viewRequireViewById3;
        selectedComposerNodesLiveData.observe(lifecycleOwner, new AObjectS173S0100000_36(this, 91));
    }
}
