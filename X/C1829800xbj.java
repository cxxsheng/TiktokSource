package X;

import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.yata.YaTaInstance;
import com.bytedance.android.ec.yata.store.core.YataStoreData;
import com.bytedance.android.ec.yata.view.render.controller.common.YataPerfLinearLayout;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS0S2202000_36;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.reflect.KProperty;
import t.TimonTransmit;

/* renamed from: X.0xbj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1829800xbj extends AbstractC1829870xbq<LinearLayout> {
    public static final /* synthetic */ KProperty[] LJIIIIZZ;
    public List<? extends InterfaceC1829780xbh> LJ;
    public final Lazy LJFF;
    public RunnableC1829830xbm LJI;
    public final String LJII;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(C1829800xbj.class), "itemAnimator", "getItemAnimator()Lcom/bytedance/android/ec/yata/view/render/controller/viewgroup/anim/IViewGroupItemAnimator;");
        Reflection.property1(propertyReference1Impl);
        LJIIIIZZ = new KProperty[]{propertyReference1Impl};
    }

    public final InterfaceC1829790xbi LJI() {
        Lazy lazy = this.LJFF;
        KProperty[] kPropertyArr = LJIIIIZZ;
        return (InterfaceC1829790xbi) lazy.getValue();
    }

    public final boolean LJ() {
        if (LIZ().LJIILJJIL.LJ && (!Intrinsics.areEqual(this.LIZLLL, "header")) && (!Intrinsics.areEqual(this.LIZLLL, "body")) && (!Intrinsics.areEqual(this.LIZLLL, "footer")) && (LIZIZ() instanceof YataPerfLinearLayout)) {
            return true;
        }
        return false;
    }

    public C1829800xbj(String str) {
        super(str);
        this.LJ = CollectionsKt__CollectionsKt.emptyList();
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 23));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LinearContainerController-");
        sb.append(str);
        this.LJII = StringBuilderCache.release(sb);
    }

    public final void LJFF(List<? extends InterfaceC1829780xbh> list) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(LIZIZ());
        if (list == null) {
            list = CollectionsKt__CollectionsKt.emptyList();
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            InterfaceC1829780xbh interfaceC1829780xbh = list.get(i);
            View viewLIZ = interfaceC1829780xbh.LIZ();
            if (viewLIZ != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLIZ, new LinearLayout.LayoutParams(-1, -2));
                viewLIZ.setTag(R.id._5e2_res_0x7f0acbc4, interfaceC1829780xbh.LIZJ().LJIJJ());
            } else {
                viewLIZ = null;
            }
            interfaceC1829780xbh.LIZLLL(viewLIZ);
            LIZIZ().addView(viewLIZ, i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x007a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIIZZ(com.bytedance.android.ec.yata.store.core.YataStoreData r13, java.util.LinkedHashSet<X.InterfaceC1829780xbh> r14) {
        /*
            Method dump skipped, instructions count: 298
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1829800xbj.LJIIIIZZ(com.bytedance.android.ec.yata.store.core.YataStoreData, java.util.LinkedHashSet):void");
    }

    @Override // X.AbstractC1829870xbq
    public final void LIZJ(ViewGroup viewGroup, InterfaceC1829970xc0 interfaceC1829970xc0, YaTaInstance yaTaInstance) {
        LinearLayout linearLayout = (LinearLayout) viewGroup;
        super.LIZJ(linearLayout, interfaceC1829970xc0, yaTaInstance);
        if (LJ()) {
            if (!(linearLayout instanceof YataPerfLinearLayout)) {
                linearLayout = null;
            }
            YataPerfLinearLayout yataPerfLinearLayout = (YataPerfLinearLayout) linearLayout;
            if (yataPerfLinearLayout != null) {
                yataPerfLinearLayout.setShownStateChangedListener(new ALambdaS920S0100000_36(this, 1));
            }
        }
    }

    @Override // X.AbstractC1829870xbq
    public final void LIZLLL(YataStoreData yataStoreData, LinkedHashSet linkedHashSet, final Function0 function0) {
        if (LJ() && !LIZIZ().isShown()) {
            this.LJI = new RunnableC1829830xbm(this, yataStoreData, linkedHashSet);
        } else {
            LJIIIIZZ(yataStoreData, linkedHashSet);
        }
        TimonTransmit.android_view_View_post(LIZIZ(), new Runnable() { // from class: X.0lDB
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Function0 function02 = function0;
                if (function02 != null) {
                    function02.invoke();
                }
            }
        });
    }

    public final void LJII(int i, int i2, String str, String str2, String str3, final List list) {
        C1830300xcX c1830300xcXLIZ = C1829820xbl.LIZ();
        if (c1830300xcXLIZ != null) {
            c1830300xcXLIZ.LJFF(this.LJII, str);
            c1830300xcXLIZ.LIZ("", (String) new ALambdaS0S2202000_36(this, str3, list, i, str2, i2, 1).invoke());
            c1830300xcXLIZ.LIZ("", (String) new Function0<String>() { // from class: com.bytedance.android.ec.yata.view.render.controller.viewgroup.LinearContainerController$printDiffLog$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ String invoke() {
                    String strJoinToString$default;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("diffOrderList=\n");
                    List list2 = list;
                    if (list2 != null) {
                        strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(list2, null, null, null, 0, null, (AnonymousClass1) new Function1<String, String>() { // from class: com.bytedance.android.ec.yata.view.render.controller.viewgroup.LinearContainerController$printDiffLog$2.1
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ String invoke(String str4) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append(str4);
                                sb2.append('\n');
                                return StringBuilderCache.release(sb2);
                            }
                        }, 31, null);
                    } else {
                        strJoinToString$default = null;
                    }
                    sb.append(strJoinToString$default);
                    return StringBuilderCache.release(sb);
                }
            }.invoke());
            c1830300xcXLIZ.LIZ("", (String) new Function0<String>() { // from class: com.bytedance.android.ec.yata.view.render.controller.viewgroup.LinearContainerController$printDiffLog$3
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ String invoke() {
                    Object tag;
                    IntRange intRangeUntil = RangesKt___RangesKt.until(0, this.this$0.LIZIZ().getChildCount());
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRangeUntil, 10));
                    Iterator<Integer> it = intRangeUntil.iterator();
                    while (it.hasNext()) {
                        View childAt = this.this$0.LIZIZ().getChildAt(((IntIterator) it).nextInt());
                        if (childAt != null) {
                            tag = childAt.getTag(R.id._5e2_res_0x7f0acbc4);
                        } else {
                            tag = null;
                        }
                        arrayList.add(tag);
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("childViewList=\n");
                    sb.append(CollectionsKt___CollectionsKt.joinToString$default(arrayList, null, null, null, 0, null, (AnonymousClass1) new Function1<Object, String>() { // from class: com.bytedance.android.ec.yata.view.render.controller.viewgroup.LinearContainerController$printDiffLog$3.1
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ String invoke(Object obj) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(obj);
                            sb2.append('\n');
                            return StringBuilderCache.release(sb2);
                        }
                    }, 31, null));
                    return StringBuilderCache.release(sb);
                }
            }.invoke());
            c1830300xcXLIZ.LJ();
        }
    }
}
