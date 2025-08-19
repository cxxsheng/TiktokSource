package X;

import X.C321260Cbp;
import X.InterfaceC321310Cbu;
import X.InterfaceC321340Cbx;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.android.ec.core.opt.ab.BusinessSample;
import com.bytedance.android.ec.core.utils.ScreenUtils;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.shopping.anchorv4.voavhs.head.ScrollMoreText;
import com.bytedance.android.shopping.anchorv4.voavhs.head.more.AnchorV4LoadMoreRecyclerView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS230S0300000_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0Cbp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C321260Cbp extends AbstractC321350Cby<C0CYG> {
    public ViewPager i;
    public List<String> j;
    public final int k;
    public int l;

    @Override // X.AbstractC321350Cby, X.C0CXC
    public final boolean LJIILJJIL() {
        return true;
    }

    @Override // X.InterfaceC321470CcA
    public final C0CWR LJIIJJI(C320660Car nodeVO) {
        Intrinsics.checkNotNullParameter(nodeVO, "nodeVO");
        List<ECUrlModel> listEmptyList = nodeVO.LJJ;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        List<String> listEmptyList2 = nodeVO.LJJI;
        if (listEmptyList2 == null) {
            listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
        }
        ScrollMoreText scrollMoreText = nodeVO.LJIJI;
        boolean z = nodeVO.LJIJJLI;
        List<String> listEmptyList3 = nodeVO.LJJIFFI;
        if (listEmptyList3 == null) {
            listEmptyList3 = CollectionsKt__CollectionsKt.emptyList();
        }
        return new C0CYG(listEmptyList, listEmptyList2, scrollMoreText, z, listEmptyList3);
    }

    @Override // X.AbstractC321350Cby
    public final void LJJ(C0CWR c0cwr) {
        InterfaceC321340Cbx interfaceC321340Cbx;
        InterfaceC321310Cbu interfaceC321310CbuLJJ;
        final C0CYG nodeVO = (C0CYG) c0cwr;
        Intrinsics.checkNotNullParameter(nodeVO, "nodeVO");
        InterfaceC321340Cbx interfaceC321340Cbx2 = this.c;
        if ((interfaceC321340Cbx2 != null && interfaceC321340Cbx2.LJIJI() && !nodeVO.LIZLLL) || (interfaceC321340Cbx = this.c) == null || (interfaceC321310CbuLJJ = interfaceC321340Cbx.LJJ()) == null) {
            return;
        }
        interfaceC321310CbuLJJ.LIZIZ(new Function1<Integer, Unit>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.head.holder.SkuSpecBuilder$logicDoneBeforeRenderView$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) throws Resources.NotFoundException {
                Integer numValueOf;
                String str;
                Integer num2 = num;
                if (num2 != null && num2.intValue() >= 0 && num2.intValue() < nodeVO.LIZ.size()) {
                    ViewPager viewPager = this.i;
                    Integer numValueOf2 = null;
                    if (viewPager != null) {
                        numValueOf = Integer.valueOf(viewPager.getCurrentItem());
                    } else {
                        numValueOf = null;
                    }
                    if (!Intrinsics.areEqual(numValueOf, num2)) {
                        C321260Cbp c321260Cbp = this;
                        int iIntValue = num2.intValue();
                        c321260Cbp.l = iIntValue;
                        ViewPager viewPager2 = c321260Cbp.i;
                        if (viewPager2 != null) {
                            viewPager2.setCurrentItem(iIntValue, false);
                        }
                        C321260Cbp c321260Cbp2 = this;
                        InterfaceC321340Cbx interfaceC321340Cbx3 = c321260Cbp2.c;
                        if (interfaceC321340Cbx3 != null) {
                            List<String> list = c321260Cbp2.j;
                            if (list != null) {
                                str = (String) CollectionsKt___CollectionsKt.getOrNull(list, num2.intValue());
                            } else {
                                str = null;
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(num2.intValue() + 1);
                            sb.append('/');
                            List<String> list2 = this.j;
                            if (list2 != null) {
                                numValueOf2 = Integer.valueOf(list2.size());
                            }
                            sb.append(numValueOf2);
                            interfaceC321340Cbx3.LJIIIZ(str, StringBuilderCache.release(sb), true);
                        }
                        InterfaceC321310Cbu interfaceC321310CbuLJJ2 = this.c.LJJ();
                        if (interfaceC321310CbuLJJ2 != null) {
                            interfaceC321310CbuLJJ2.LIZ(num2.intValue() * this.k);
                        }
                    }
                }
                return Unit.INSTANCE;
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C321260Cbp(Context context, InterfaceC321340Cbx interfaceC321340Cbx) {
        super(context, interfaceC321340Cbx);
        Intrinsics.checkNotNullParameter(context, "context");
        this.k = ScreenUtils.getScreenWidth2(context);
    }

    @Override // X.AbstractC321350Cby
    public final List LJIJJ(C0CWR c0cwr, Function0 rootView) {
        List<ECUrlModel> list;
        String str;
        C0CYG c0cyg = (C0CYG) c0cwr;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        if (c0cyg != null && (list = c0cyg.LIZ) != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                ECUrlModel eCUrlModel = (ECUrlModel) obj;
                List<String> list2 = c0cyg.LIZIZ;
                if (list2 != null) {
                    str = (String) CollectionsKt___CollectionsKt.getOrNull(list2, i);
                } else {
                    str = null;
                }
                arrayList.add(new C322460Cdl(null, eCUrlModel, str, null, (String) CollectionsKt___CollectionsKt.getOrNull(c0cyg.LJ, i), null, false, null, null, 2009));
                i = i2;
            }
            return arrayList;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // X.AbstractC321350Cby
    public final View LJIL(C0CWR c0cwr, Integer num, int i) throws Resources.NotFoundException {
        List<String> list;
        List<ECUrlModel> listEmptyList;
        boolean z;
        int count;
        InterfaceC321340Cbx interfaceC321340Cbx;
        InterfaceC321310Cbu interfaceC321310CbuLJJ;
        final C0CYG c0cyg = (C0CYG) c0cwr;
        ScrollMoreText scrollMoreText = null;
        if (c0cyg != null) {
            list = c0cyg.LIZIZ;
        } else {
            list = null;
        }
        this.j = list;
        ((ArrayList) this.d).add(new C0CT0() { // from class: X.0Cbq
            @Override // X.C0CT0
            public void LIZ(boolean z2) {
            }

            @Override // X.C0CT0
            public void LIZIZ() {
            }

            @Override // X.C0CT0
            public void LJFF(float f) {
            }

            @Override // X.C0CT0
            public void LJII() {
            }

            @Override // X.C0CTM
            public final void onDestroy() {
            }

            @Override // X.C0CTM
            public final void onPause() {
            }

            @Override // X.C0CTM
            public final void onResume() {
            }

            @Override // X.C0CT0
            public final void LIZJ() {
                InterfaceC321340Cbx interfaceC321340Cbx2 = this.c;
                if (interfaceC321340Cbx2 != null) {
                    interfaceC321340Cbx2.LJIIIZ(null, null, false);
                    interfaceC321340Cbx2.LJFF(true);
                    interfaceC321340Cbx2.LJIL(true);
                    InterfaceC321310Cbu interfaceC321310CbuLJJ2 = interfaceC321340Cbx2.LJJ();
                    if (interfaceC321310CbuLJJ2 != null) {
                        interfaceC321310CbuLJJ2.LIZJ(-1);
                    }
                }
            }

            @Override // X.C0CT0
            public final void LJIIL(boolean z2) {
                String str;
                List<String> list2;
                List<String> list3;
                final C321260Cbp c321260Cbp = this;
                final InterfaceC321340Cbx interfaceC321340Cbx2 = c321260Cbp.c;
                if (interfaceC321340Cbx2 != null) {
                    C0CYG c0cyg2 = c0cyg;
                    final int currentItem = 0;
                    interfaceC321340Cbx2.LJFF(false);
                    interfaceC321340Cbx2.LJIL(false);
                    ViewPager viewPager = c321260Cbp.i;
                    if (viewPager != null) {
                        currentItem = viewPager.getCurrentItem();
                    }
                    Integer numValueOf = null;
                    if (c0cyg2 != null && (list3 = c0cyg2.LIZIZ) != null) {
                        str = (String) CollectionsKt___CollectionsKt.getOrNull(list3, currentItem);
                    } else {
                        str = null;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(currentItem + 1);
                    sb.append('/');
                    if (c0cyg2 != null && (list2 = c0cyg2.LIZIZ) != null) {
                        numValueOf = Integer.valueOf(list2.size());
                    }
                    sb.append(numValueOf);
                    interfaceC321340Cbx2.LJIIIZ(str, StringBuilderCache.release(sb), true);
                    ViewPager viewPager2 = c321260Cbp.i;
                    if (viewPager2 != null) {
                        TimonTransmit.android_view_View_post(viewPager2, new Runnable() { // from class: X.0Cbr
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                InterfaceC321310Cbu interfaceC321310CbuLJJ2;
                                ViewPager viewPager3 = c321260Cbp.i;
                                if (viewPager3 != null && viewPager3.getCurrentItem() == currentItem && (interfaceC321310CbuLJJ2 = interfaceC321340Cbx2.LJJ()) != null) {
                                    interfaceC321310CbuLJJ2.LIZJ(currentItem);
                                }
                            }
                        });
                    }
                }
            }
        });
        final ViewPager viewPager = new ViewPager(this.b);
        if (c0cyg == null || (listEmptyList = c0cyg.LIZ) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        C0CSY c0csyLJIJI = LJIJI(c0cyg, num);
        InterfaceC321340Cbx interfaceC321340Cbx2 = this.c;
        if (c0cyg != null) {
            scrollMoreText = c0cyg.LIZJ;
        }
        if (interfaceC321340Cbx2 != null && interfaceC321340Cbx2.LJIIJ()) {
            z = true;
        } else {
            z = false;
        }
        viewPager.setAdapter(new C321370Cc0(listEmptyList, (C321480CcB) c0csyLJIJI, interfaceC321340Cbx2, scrollMoreText, z, new ALambdaS891S0100000_7(this, 236)));
        viewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: X.0Cbt
            public int a = -1;

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int i2) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(final int i2) {
                InterfaceC321340Cbx interfaceC321340Cbx3;
                InterfaceC321310Cbu interfaceC321310CbuLJJ2;
                String str;
                List<String> list2;
                List<String> list3;
                InterfaceC321340Cbx interfaceC321340Cbx4 = this.c;
                if (interfaceC321340Cbx4 != null) {
                    C0CYG c0cyg2 = c0cyg;
                    Integer numValueOf = null;
                    if (c0cyg2 != null && (list3 = c0cyg2.LIZIZ) != null) {
                        str = (String) CollectionsKt___CollectionsKt.getOrNull(list3, i2);
                    } else {
                        str = null;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(i2 + 1);
                    sb.append('/');
                    C0CYG c0cyg3 = c0cyg;
                    if (c0cyg3 != null && (list2 = c0cyg3.LIZIZ) != null) {
                        numValueOf = Integer.valueOf(list2.size());
                    }
                    sb.append(numValueOf);
                    interfaceC321340Cbx4.LJIIIZ(str, StringBuilderCache.release(sb), true);
                }
                if (this.a != i2 && (interfaceC321340Cbx3 = this.c) != null && (interfaceC321310CbuLJJ2 = interfaceC321340Cbx3.LJJ()) != null) {
                    interfaceC321310CbuLJJ2.LIZJ(i2);
                }
                this.a = i2;
                ViewPager viewPager2 = viewPager;
                final C321260Cbp c321260Cbp = this;
                TimonTransmit.android_view_View_postDelayed(viewPager2, new Runnable() { // from class: X.0Cbs
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC321310Cbu interfaceC321310CbuLJJ3;
                        InterfaceC321340Cbx interfaceC321340Cbx5 = c321260Cbp.c;
                        if (interfaceC321340Cbx5 != null && (interfaceC321310CbuLJJ3 = interfaceC321340Cbx5.LJJ()) != null) {
                            interfaceC321310CbuLJJ3.LIZ(i2 * c321260Cbp.k);
                        }
                    }
                }, 200L);
                C322170CdI c322170CdI = this.h;
                if (c322170CdI != null) {
                    AnchorV4LoadMoreRecyclerView anchorV4LoadMoreRecyclerView = c322170CdI.LJ;
                    if (anchorV4LoadMoreRecyclerView != null) {
                        anchorV4LoadMoreRecyclerView.scrollToPosition(0);
                    }
                    InterfaceC321340Cbx interfaceC321340Cbx5 = c322170CdI.LIZIZ;
                    if (interfaceC321340Cbx5 != null) {
                        interfaceC321340Cbx5.LIZJ(0.0f);
                    }
                    c322170CdI.LIZLLL = 0;
                }
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrolled(int i2, float f, int i3) {
                InterfaceC321310Cbu interfaceC321310CbuLJJ2;
                InterfaceC321340Cbx interfaceC321340Cbx3 = this.c;
                if (interfaceC321340Cbx3 != null && (interfaceC321310CbuLJJ2 = interfaceC321340Cbx3.LJJ()) != null) {
                    interfaceC321310CbuLJJ2.LIZ((i2 * this.k) + i3);
                }
            }
        });
        PagerAdapter adapter = viewPager.getAdapter();
        if (adapter != null) {
            count = adapter.getCount();
        } else {
            count = 0;
        }
        int i2 = this.l;
        if (i2 >= 0 && i2 < count) {
            viewPager.setCurrentItem(i2, false);
        }
        C321090CbY.LIZ.getClass();
        if (!BusinessSample.getIESEC_HEAD_COMPONENT_OPT() && (interfaceC321340Cbx = this.c) != null && (interfaceC321310CbuLJJ = interfaceC321340Cbx.LJJ()) != null) {
            interfaceC321310CbuLJJ.LIZIZ(new ALambdaS230S0300000_7(c0cyg, viewPager, this, 9));
        }
        this.i = viewPager;
        return viewPager;
    }
}
