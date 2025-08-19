package X;

import android.graphics.Canvas;
import android.view.LayoutInflater;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelStoreOwner;
import com.GlobalProxyLancet;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.android.editor.preview.PreviewPanelViewModel;
import com.ss.ugc.android.editor.preview.gesture.CommonGestureLayout;
import com.ss.ugc.android.editor.preview.gesture.GestureScene;
import com.ss.ugc.android.editor.preview.material.gesture.GestureDispatcher;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS490S0200000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Sdp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C730180Sdp {
    public FragmentActivity LIZ;
    public Fragment LIZIZ;
    public ViewModelStoreOwner LIZLLL;
    public LifecycleOwner LJ;
    public PreviewPanelViewModel LJFF;
    public View LJIIIIZZ;
    public SurfaceView LJIIIZ;
    public FrameLayout LJIIJ;
    public CommonGestureLayout LJIIJJI;
    public GestureDispatcher LJIIL;
    public Pair<String, ? extends InterfaceC730200Sdr> LJIILIIL;
    public GestureScene LIZJ = GestureScene.DEFAULT;
    public final HashMap<String, InterfaceC730200Sdr> LJI = new HashMap<>();
    public boolean LJII = true;

    public final void LIZJ() {
        InterfaceC730200Sdr interfaceC730200Sdr;
        GestureDispatcher gestureDispatcher;
        for (InterfaceC730200Sdr interfaceC730200Sdr2 : this.LJI.values()) {
            Intrinsics.checkNotNullExpressionValue(interfaceC730200Sdr2, "next(...)");
            InterfaceC730200Sdr interfaceC730200Sdr3 = interfaceC730200Sdr2;
            GestureDispatcher gestureDispatcher2 = this.LJIIL;
            if (gestureDispatcher2 != null) {
                interfaceC730200Sdr = gestureDispatcher2.LJ;
            } else {
                interfaceC730200Sdr = null;
            }
            if (Intrinsics.areEqual(interfaceC730200Sdr, interfaceC730200Sdr3) && (gestureDispatcher = this.LJIIL) != null) {
                gestureDispatcher.LJ = null;
            }
            interfaceC730200Sdr3.LJIJ();
        }
        this.LJIILIIL = null;
    }

    public final void LIZ(boolean z) {
        CommonGestureLayout commonGestureLayout = this.LJIIJJI;
        if (commonGestureLayout != null) {
            commonGestureLayout.setEnableTouchEvent(z);
        }
    }

    public final void LJFF(NLEModel nleModel) {
        MutableLiveData<NLEModel> mutableLiveData;
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        PreviewPanelViewModel previewPanelViewModel = this.LJFF;
        if (previewPanelViewModel != null && (mutableLiveData = previewPanelViewModel.a) != null) {
            mutableLiveData.setValue(nleModel);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZIZ(String materialKey) {
        Triple<? extends NLETrack, ? extends NLETrackSlot, Integer> triple;
        InterfaceC730200Sdr second;
        Intrinsics.checkNotNullParameter(materialKey, "materialKey");
        CommonGestureLayout commonGestureLayout = this.LJIIJJI;
        if (commonGestureLayout != null) {
            commonGestureLayout.setEnableTouchEvent(true);
        }
        for (Map.Entry<String, InterfaceC730200Sdr> entry : this.LJI.entrySet()) {
            if (Intrinsics.areEqual(entry.getKey(), materialKey)) {
                this.LJIILIIL = new Pair<>(entry.getKey(), entry.getValue());
                GestureDispatcher gestureDispatcher = this.LJIIL;
                if (gestureDispatcher != null) {
                    gestureDispatcher.LJ = this.LJI.get(materialKey);
                }
            } else {
                entry.getValue().LJIJ();
            }
        }
        Pair<String, ? extends InterfaceC730200Sdr> pair = this.LJIILIIL;
        if (pair != null && (second = pair.getSecond()) != null) {
            second.LJIIIZ();
        }
        PreviewPanelViewModel previewPanelViewModel = this.LJFF;
        if (previewPanelViewModel != null) {
            MutableLiveData mutableLiveData = previewPanelViewModel.j;
            if (mutableLiveData != null) {
                triple = (Triple) mutableLiveData.getValue();
            } else {
                triple = null;
            }
            previewPanelViewModel.el1(triple);
        }
    }

    public final void LJ(ViewGroup container) {
        FrameLayout frameLayout;
        PreviewPanelViewModel previewPanelViewModel;
        ViewTreeObserver viewTreeObserver;
        Intrinsics.checkNotNullParameter(container, "container");
        final FragmentActivity fragmentActivity = this.LIZ;
        if (fragmentActivity == null) {
            return;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(fragmentActivity), R.layout.__res_0x7f0d12a5, container, false);
        this.LJIIIIZZ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        CommonGestureLayout commonGestureLayout = null;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.zkd);
        } else {
            frameLayout = null;
        }
        this.LJIIJ = frameLayout;
        if (this.LJII) {
            SurfaceView surfaceView = new SurfaceView(this.LIZ);
            this.LJIIIZ = surfaceView;
            FrameLayout frameLayout2 = this.LJIIJ;
            if (frameLayout2 != null) {
                frameLayout2.addView(surfaceView);
            }
        }
        ArrayList arrayList = new ArrayList();
        int childCount = container.getChildCount();
        for (int i = 0; i < childCount; i++) {
            arrayList.add(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(container, i));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(container);
        container.addView(this.LJIIIIZZ);
        View view = this.LJIIIIZZ;
        if (view != null) {
            commonGestureLayout = (CommonGestureLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jx1);
        }
        this.LJIIJJI = commonGestureLayout;
        if (commonGestureLayout != null) {
            commonGestureLayout.setScene(this.LIZJ);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            View view2 = (View) it.next();
            CommonGestureLayout commonGestureLayout2 = this.LJIIJJI;
            if (commonGestureLayout2 != null) {
                commonGestureLayout2.addView(view2);
            }
        }
        final CommonGestureLayout commonGestureLayout3 = this.LJIIJJI;
        if (commonGestureLayout3 == null || (previewPanelViewModel = this.LJFF) == null) {
            return;
        }
        GestureDispatcher gestureDispatcher = new GestureDispatcher(commonGestureLayout3, previewPanelViewModel);
        this.LJIIL = gestureDispatcher;
        Collection<InterfaceC730200Sdr> collectionValues = this.LJI.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        List consumers = CollectionsKt___CollectionsKt.toList(collectionValues);
        Intrinsics.checkNotNullParameter(consumers, "consumers");
        gestureDispatcher.LIZJ.clear();
        gestureDispatcher.LIZJ.addAll(consumers);
        CommonGestureLayout commonGestureLayout4 = this.LJIIJJI;
        if (commonGestureLayout4 != null) {
            commonGestureLayout4.setViewStateChange(new InterfaceC730220Sdt() { // from class: X.0Sdq
                @Override // X.InterfaceC730220Sdt
                public final void LIZIZ() {
                    MutableLiveData mutableLiveData;
                    MutableLiveData mutableLiveData2;
                    MutableLiveData<NLEModel> mutableLiveData3;
                    MutableLiveData<Long> mutableLiveData4;
                    C730180Sdp c730180Sdp = this.LIZ;
                    FragmentActivity fragmentActivity2 = fragmentActivity;
                    CommonGestureLayout commonGestureLayout5 = commonGestureLayout3;
                    for (InterfaceC730200Sdr interfaceC730200Sdr : c730180Sdp.LJI.values()) {
                        Intrinsics.checkNotNullExpressionValue(interfaceC730200Sdr, "next(...)");
                        interfaceC730200Sdr.LJIILJJIL(c730180Sdp.LIZIZ, fragmentActivity2, commonGestureLayout5, c730180Sdp.LJFF);
                    }
                    LifecycleOwner lifecycleOwner = c730180Sdp.LJ;
                    if (lifecycleOwner != null) {
                        PreviewPanelViewModel previewPanelViewModel2 = c730180Sdp.LJFF;
                        if (previewPanelViewModel2 != null && (mutableLiveData4 = previewPanelViewModel2.b) != null) {
                            mutableLiveData4.observe(lifecycleOwner, new C513750Jyc(new ALambdaS901S0100000_17(c730180Sdp, 988)));
                        }
                        PreviewPanelViewModel previewPanelViewModel3 = c730180Sdp.LJFF;
                        if (previewPanelViewModel3 != null && (mutableLiveData3 = previewPanelViewModel3.a) != null) {
                            mutableLiveData3.observe(lifecycleOwner, new C513750Jyc(new ALambdaS490S0200000_17(c730180Sdp, commonGestureLayout5, 471)));
                        }
                        PreviewPanelViewModel previewPanelViewModel4 = c730180Sdp.LJFF;
                        if (previewPanelViewModel4 != null && (mutableLiveData2 = previewPanelViewModel4.j) != null) {
                            mutableLiveData2.observe(lifecycleOwner, new C513750Jyc(new ALambdaS901S0100000_17(c730180Sdp, 989)));
                        }
                        PreviewPanelViewModel previewPanelViewModel5 = c730180Sdp.LJFF;
                        if (previewPanelViewModel5 != null && (mutableLiveData = previewPanelViewModel5.h) != null) {
                            mutableLiveData.observe(lifecycleOwner, new C513750Jyc(new ALambdaS901S0100000_17(c730180Sdp, 990)));
                        }
                    }
                }

                @Override // X.InterfaceC730220Sdt
                public final void LIZ(Canvas canvas) {
                    Intrinsics.checkNotNullParameter(canvas, "canvas");
                    for (InterfaceC730200Sdr interfaceC730200Sdr : this.LIZ.LJI.values()) {
                        Intrinsics.checkNotNullExpressionValue(interfaceC730200Sdr, "next(...)");
                        interfaceC730200Sdr.LIZ(canvas);
                    }
                }
            });
        }
        View view3 = this.LJIIIIZZ;
        if (view3 != null && (viewTreeObserver = view3.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0Sdo
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    float fLJJJJLI;
                    C01I9 c01i9;
                    PreviewPanelViewModel previewPanelViewModel2;
                    MutableLiveData<NLEModel> mutableLiveData;
                    NLEModel value;
                    C730180Sdp c730180Sdp = this.a;
                    View view4 = c730180Sdp.LJIIIIZZ;
                    if (view4 == null) {
                        return;
                    }
                    PreviewPanelViewModel previewPanelViewModel3 = c730180Sdp.LJFF;
                    if (previewPanelViewModel3 != null && (mutableLiveData = previewPanelViewModel3.a) != null && (value = mutableLiveData.getValue()) != null) {
                        fLJJJJLI = value.LJJJJLI();
                    } else {
                        fLJJJJLI = 0.5625f;
                    }
                    C01I9 c01i92 = new C01I9(view4.getMeasuredWidth(), view4.getMeasuredHeight(), fLJJJJLI);
                    PreviewPanelViewModel previewPanelViewModel4 = this.a.LJFF;
                    if (previewPanelViewModel4 != null) {
                        c01i9 = previewPanelViewModel4.e;
                    } else {
                        c01i9 = null;
                    }
                    if (!Intrinsics.areEqual(c01i92, c01i9) && (previewPanelViewModel2 = this.a.LJFF) != null) {
                        previewPanelViewModel2.Yk1(view4);
                    }
                }
            });
        }
    }

    public final void LIZLLL(NLETrack track, NLETrackSlot slot, int i) {
        Intrinsics.checkNotNullParameter(track, "track");
        Intrinsics.checkNotNullParameter(slot, "slot");
        PreviewPanelViewModel previewPanelViewModel = this.LJFF;
        if (previewPanelViewModel != null) {
            previewPanelViewModel.el1(new Triple<>(track, slot, Integer.valueOf(i)));
        }
    }
}
