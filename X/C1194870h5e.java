package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.base.proto.INetworkModule;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.search.visualsearch.container.mix.VisualSearchMixModuleHolder;
import com.ss.android.ugc.aweme.search.visualsearch.vm.VisualSearchResultViewModel;
import java.util.List;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0h5e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1194870h5e implements InterfaceC1196780h8j<C0ZJ2>, ByteXGenericLifecycleObserver {
    public final /* synthetic */ VisualSearchMixModuleHolder a;

    @Override // X.InterfaceC1196780h8j
    public final Observer<C0ZJ2> QP0() {
        return null;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    public C1194870h5e(VisualSearchMixModuleHolder visualSearchMixModuleHolder) {
        this.a = visualSearchMixModuleHolder;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        List<C1194990h5q> listLJIIZILJ;
        boolean z;
        C1183850gns<?> c1183850gns;
        VisualSearchResultViewModel visualSearchResultViewModel;
        C1194840h5b c1194840h5b;
        C1194840h5b c1194840h5b2;
        MutableLiveData<String> mutableLiveData;
        VisualSearchResultViewModel visualSearchResultViewModel2;
        VisualSearchMixModuleHolder visualSearchMixModuleHolder;
        InterfaceC1195040h5v interfaceC1195040h5v;
        C0ZJ2 it = (C0ZJ2) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        int i = C901720ZIx.LIZ[it.LIZIZ.ordinal()];
        if (i != 3) {
            if (i != 4) {
                if (i == 5 && (interfaceC1195040h5v = (visualSearchMixModuleHolder = this.a).LJIILJJIL) != null) {
                    interfaceC1195040h5v.LIZIZ(new ALambdaS857S0100000_26(visualSearchMixModuleHolder, 1031));
                    return;
                }
                return;
            }
            VisualSearchMixModuleHolder visualSearchMixModuleHolder2 = this.a;
            InterfaceC1195040h5v interfaceC1195040h5v2 = visualSearchMixModuleHolder2.LJIILJJIL;
            if (interfaceC1195040h5v2 == null) {
                return;
            }
            interfaceC1195040h5v2.LIZ(new ALambdaS857S0100000_26(visualSearchMixModuleHolder2, 1030));
            return;
        }
        InterfaceC1195040h5v interfaceC1195040h5v3 = this.a.LJIILJJIL;
        if (interfaceC1195040h5v3 != null) {
            interfaceC1195040h5v3.onSuccess();
        }
        VisualSearchMixModuleHolder visualSearchMixModuleHolder3 = this.a;
        visualSearchMixModuleHolder3.LJIIIZ = visualSearchMixModuleHolder3.LJIIIIZZ().LJIILLIIL();
        C0ZJ6<C1194880h5f> c0zj6 = this.a.LJIIIIZZ().d.LJ;
        if (c0zj6 == null) {
            return;
        }
        VisualSearchMixModuleHolder visualSearchMixModuleHolder4 = this.a;
        try {
            C1194880h5f c1194880h5f = c0zj6.LIZIZ;
            String string = null;
            if (c1194880h5f.getBusinessData() != null) {
                LifecycleOwner lifecycleOwner = visualSearchMixModuleHolder4.LJIILIIL;
                if (lifecycleOwner != null) {
                    visualSearchMixModuleHolder4.LJIIIIZZ().e.LJII(lifecycleOwner, this);
                }
                C1183850gns c1183850gns2 = (C1183850gns) visualSearchMixModuleHolder4.LJIIL.getValue();
                LogPbBean logPb = c1194880h5f.getLogPb();
                if (logPb != null) {
                    string = logPb.getImprId();
                }
                c1183850gns2.LJJIIZI(string);
                C901330ZHk c901330ZHk = visualSearchMixModuleHolder4.LJIIIZ;
                if (c901330ZHk != null) {
                    c901330ZHk.LJIIIZ = visualSearchMixModuleHolder4.LJIIIIZZ().f;
                }
                C901330ZHk c901330ZHk2 = visualSearchMixModuleHolder4.LJIIIZ;
                if (c901330ZHk2 != null) {
                    c901330ZHk2.LJIIJ = c1194880h5f;
                    c901330ZHk2.LJIIJJI = c0zj6.LIZJ;
                }
            } else if ((c1194880h5f.LJIJ() != null || c1194880h5f.LJIIZILJ() != null) && c1194880h5f.LJIILLIIL() == null) {
                String strLJIJ = c1194880h5f.LJIJ();
                if ((strLJIJ != null && strLJIJ.length() != 0) || ((listLJIIZILJ = c1194880h5f.LJIIZILJ()) != null && !listLJIIZILJ.isEmpty())) {
                    VisualSearchResultViewModel visualSearchResultViewModel3 = visualSearchMixModuleHolder4.LJIIJ;
                    if (visualSearchResultViewModel3 != null && (mutableLiveData = visualSearchResultViewModel3.d) != null) {
                        mutableLiveData.setValue(c1194880h5f.LJIJ());
                    }
                    if (c1194880h5f.LJIIZILJ() != null && (!r0.isEmpty())) {
                        VisualSearchResultViewModel visualSearchResultViewModel4 = visualSearchMixModuleHolder4.LJIIJ;
                        if (visualSearchResultViewModel4 != null) {
                            visualSearchResultViewModel4.vl1(c1194880h5f.LJIIZILJ());
                        }
                    } else {
                        VisualSearchResultViewModel visualSearchResultViewModel5 = visualSearchMixModuleHolder4.LJIIJ;
                        if (visualSearchResultViewModel5 != null) {
                            List<C1195150h66> listLJIILL = c1194880h5f.LJIILL();
                            String str = visualSearchMixModuleHolder4.LIZ;
                            if (it.LIZ.LIZ == INetworkModule.RequestType.REFRESH) {
                                z = true;
                            } else {
                                z = false;
                            }
                            visualSearchResultViewModel5.sl1(str, true, z, listLJIILL);
                        }
                    }
                    VisualSearchResultViewModel visualSearchResultViewModel6 = visualSearchMixModuleHolder4.LJIIJ;
                    if (visualSearchResultViewModel6 != null) {
                        visualSearchResultViewModel6.ql1(0, visualSearchMixModuleHolder4.LIZ);
                    }
                    C1183850gns c1183850gns3 = (C1183850gns) visualSearchMixModuleHolder4.LJIIL.getValue();
                    if ((c1183850gns3 instanceof C1194840h5b) && (c1194840h5b2 = (C1194840h5b) c1183850gns3) != null) {
                        c1194840h5b2.LJJJJL(0);
                    }
                    C901330ZHk c901330ZHk3 = visualSearchMixModuleHolder4.LJIIIZ;
                    if (c901330ZHk3 != null) {
                        c1183850gns = c901330ZHk3.LJI;
                    } else {
                        c1183850gns = null;
                    }
                    if ((c1183850gns instanceof C1194840h5b) && (c1194840h5b = (C1194840h5b) c1183850gns) != null) {
                        c1194840h5b.LJJJJL(0);
                    }
                    if (c1194880h5f.LJIJI() != null && (visualSearchResultViewModel = visualSearchMixModuleHolder4.LJIIJ) != null) {
                        JsonObject jsonObjectLJIJI = c1194880h5f.LJIJI();
                        if (jsonObjectLJIJI != null) {
                            string = jsonObjectLJIJI.toString();
                        }
                        visualSearchResultViewModel.o = string;
                    }
                }
                return;
            }
            if (c1194880h5f.LJIILLIIL() == null || (visualSearchResultViewModel2 = visualSearchMixModuleHolder4.LJIIJ) == null) {
                return;
            }
            visualSearchResultViewModel2.tl1(visualSearchMixModuleHolder4.LIZ, c1194880h5f.LJIILLIIL());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis1.con.mix1.VisualSearchMixModuleHolder$statusObserver$1", "ocha1", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
