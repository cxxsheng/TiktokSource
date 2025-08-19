package X;

import Y.AObjectS289S0100000_29;
import android.graphics.Rect;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration;
import com.ss.android.ugc.aweme.toolbar.ToolbarMoreConfig;
import com.ss.android.ugc.aweme.toolbar.ToolbarSection;
import com.ss.android.ugc.aweme.utils.ViewExKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0mIJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1394920mIJ extends AbstractC1394950mIM implements InterfaceC680210QfQ {
    public final ObjectContainer e;
    public final C0UCM f;
    public final C0RE3 g;
    public final C1394880mIF h;
    public RecyclerView i;
    public View j;
    public View k;
    public final List<C1395050mIW> l;

    @Override // X.AbstractC1394950mIM
    public final void LLJJJIL(boolean z) {
    }

    @Override // X.AbstractC1394950mIM
    public final void LLJLIL(int i) {
    }

    @Override // X.AbstractC1394950mIM
    public final void LLJLLIL(int i) {
    }

    @Override // X.AbstractC1394950mIM
    public final void LLJZIJLIL(int i, boolean z) {
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.e;
    }

    public final void LLLFF() {
        List<C1395010mIS> listLJIIIIZZ;
        RecyclerView.Adapter adapter;
        C1394930mIK c1394930mIK;
        InterfaceC1394960mIN interfaceC1394960mIN = this.g.LJFF.LIZ;
        if (interfaceC1394960mIN != null && (listLJIIIIZZ = interfaceC1394960mIN.LJIIIIZZ()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listLJIIIIZZ) {
                if (((C1395010mIS) obj).n != ToolbarSection.SECTION_PERMANENT) {
                    arrayList.add(obj);
                }
            }
            List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
            if (mutableList != null && (!mutableList.isEmpty())) {
                RecyclerView recyclerView = this.i;
                RecyclerView.Adapter adapter2 = null;
                if (recyclerView != null) {
                    adapter2 = recyclerView.getAdapter();
                }
                if ((adapter2 instanceof C1394930mIK) && (c1394930mIK = (C1394930mIK) adapter2) != null) {
                    ((ArrayList) c1394930mIK.c).clear();
                    ((ArrayList) c1394930mIK.c).addAll(mutableList);
                }
                RecyclerView recyclerView2 = this.i;
                if (recyclerView2 != null && (adapter = recyclerView2.getAdapter()) != null) {
                    adapter.notifyDataSetChanged();
                }
            }
        }
    }

    public final void LLLII() {
        List<C1395010mIS> listLJIIIIZZ;
        RecyclerView.Adapter adapter;
        C1394930mIK c1394930mIK;
        InterfaceC1394960mIN interfaceC1394960mIN = this.g.LJFF.LIZ;
        if (interfaceC1394960mIN != null && (listLJIIIIZZ = interfaceC1394960mIN.LJIIIIZZ()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listLJIIIIZZ) {
                if (((C1395010mIS) obj).n != ToolbarSection.SECTION_PERMANENT) {
                    arrayList.add(obj);
                }
            }
            List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
            if (mutableList != null && (!mutableList.isEmpty())) {
                RecyclerView recyclerView = this.i;
                RecyclerView.Adapter adapter2 = null;
                if (recyclerView != null) {
                    adapter2 = recyclerView.getAdapter();
                }
                if ((adapter2 instanceof C1394930mIK) && (c1394930mIK = (C1394930mIK) adapter2) != null) {
                    ((ArrayList) c1394930mIK.c).clear();
                    ((ArrayList) c1394930mIK.c).addAll(mutableList);
                }
                RecyclerView recyclerView2 = this.i;
                if (recyclerView2 != null && (adapter = recyclerView2.getAdapter()) != null) {
                    adapter.notifyDataSetChanged();
                }
            }
        }
    }

    public final void LLL(C1395050mIW c1395050mIW) {
        C1395010mIS c1395010mISLIZIZ;
        C1394930mIK c1394930mIK;
        int i = c1395050mIW.LIZJ;
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = c1395050mIW.LIZIZ + i2;
            if (i3 < c1395050mIW.LJ.size()) {
                C0RDW c0rdw = c1395050mIW.LJ.get(i3);
                List<C0RDW> list = c1395050mIW.LJ;
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (((C0RDW) obj).getSection() == ToolbarSection.SECTION_NORMAL) {
                        arrayList.add(obj);
                    }
                }
                int iIndexOf = arrayList.indexOf(c0rdw);
                InterfaceC1394960mIN interfaceC1394960mIN = this.g.LJFF.LIZ;
                RecyclerView.Adapter adapter = null;
                if (interfaceC1394960mIN != null) {
                    c1395010mISLIZIZ = interfaceC1394960mIN.LIZIZ(c0rdw);
                } else {
                    c1395010mISLIZIZ = null;
                }
                if (iIndexOf >= 0 && c1395010mISLIZIZ != null) {
                    RecyclerView recyclerView = this.i;
                    if (recyclerView != null) {
                        adapter = recyclerView.getAdapter();
                    }
                    if ((adapter instanceof C1394930mIK) && (c1394930mIK = (C1394930mIK) adapter) != null) {
                        ((ArrayList) c1394930mIK.c).set(iIndexOf, c1395010mISLIZIZ);
                        c1394930mIK.notifyItemChanged(iIndexOf);
                    }
                }
            }
        }
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        C694510R5y c694510R5yLJFF;
        List<AbsToolbarItemConfiguration> allConfigs;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        View view2;
        FrameLayout.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View view3 = this.j;
        ViewGroup.LayoutParams layoutParams2 = null;
        if (view3 != null) {
            ViewGroup.LayoutParams layoutParams3 = view3.getLayoutParams();
            if ((layoutParams3 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams3) != null) {
                layoutParams.bottomMargin = C1098904Bk.LIZIZ(this.h.LIZJ);
                layoutParams.topMargin = C1098904Bk.LIZIZ(this.h.LIZIZ);
            } else {
                layoutParams = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view3, layoutParams);
        }
        this.k = findViewById(R.id.dqw);
        this.i = (RecyclerView) findViewById(R.id.sbe);
        C1394930mIK c1394930mIK = new C1394930mIK(this, this.f, this.g);
        RecyclerView recyclerView = this.i;
        if (recyclerView != null) {
            recyclerView.setAdapter(c1394930mIK);
        }
        RecyclerView recyclerView2 = this.i;
        if (recyclerView2 != null) {
            recyclerView2.setLayoutManager(new LinearLayoutManager(getSceneContext(), 0, false));
        }
        RecyclerView recyclerView3 = this.i;
        if (recyclerView3 != null) {
            recyclerView3.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.05XF
                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view4, RecyclerView parent, RecyclerView.State state) {
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view4, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    outRect.left = 0;
                    outRect.right = 0;
                }
            });
        }
        if (this.h.LJ && (view2 = this.k) != null) {
            ViewExKt.LIZ(0, view2);
        }
        if (this.h.LIZ > 0) {
            View view4 = this.j;
            if (view4 != null) {
                layoutParams2 = view4.getLayoutParams();
            }
            if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                marginLayoutParams.rightMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, this.h.LIZ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
        }
        InterfaceC1394960mIN interfaceC1394960mIN = this.g.LJFF.LIZ;
        if (interfaceC1394960mIN != null && (allConfigs = interfaceC1394960mIN.getAllConfigs()) != null) {
            for (AbsToolbarItemConfiguration absToolbarItemConfiguration : allConfigs) {
                if (!absToolbarItemConfiguration.e) {
                    absToolbarItemConfiguration.LJIIL();
                    absToolbarItemConfiguration.e = true;
                }
                absToolbarItemConfiguration.LIZIZ(this.g.LJFF.LIZ);
            }
        }
        ToolbarMoreConfig toolbarMoreConfig = this.g.LJI;
        if (!toolbarMoreConfig.e) {
            toolbarMoreConfig.LJIIL();
            toolbarMoreConfig.e = true;
        }
        C0RE3 c0re3 = this.g;
        c0re3.LJI.LIZIZ(c0re3.LJFF.LIZ);
        InterfaceC1394960mIN interfaceC1394960mIN2 = this.g.LJFF.LIZ;
        if (interfaceC1394960mIN2 != null && (c694510R5yLJFF = interfaceC1394960mIN2.LJFF()) != null) {
            c694510R5yLJFF.LJ(new AObjectS289S0100000_29(this, 83));
        }
    }

    @Override // com.bytedance.scene.Scene
    public final View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d034b, container, false);
        this.j = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1394920mIJ(ObjectContainer diContainer, C0UCM toolbarApi, C0RE3 componentConfig, C1394880mIF toolbarItemUiConfig) {
        super(toolbarApi, componentConfig);
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(toolbarApi, "toolbarApi");
        Intrinsics.checkNotNullParameter(componentConfig, "componentConfig");
        Intrinsics.checkNotNullParameter(toolbarItemUiConfig, "toolbarItemUiConfig");
        this.e = diContainer;
        this.f = toolbarApi;
        this.g = componentConfig;
        this.h = toolbarItemUiConfig;
        this.l = new ArrayList();
    }
}
