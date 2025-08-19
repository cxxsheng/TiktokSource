package com.bytedance.android.ec.yata.view.render.controller.viewgroup;

import X.C1829800xbj;
import X.InterfaceC1829780xbh;
import X.InterfaceC1829790xbi;
import android.view.View;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.ListUpdateCallback;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.yata.common.log.YaTaLog;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.ALambdaS0S2202000_36;
import kotlin.jvm.internal.ALambdaS14S0002000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes31.dex */
public final class LinearContainerController$incrementalUpdateWithAnim$2 implements ListUpdateCallback {
    public static final /* synthetic */ KProperty[] f;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(9));
    public final List<String> b;
    public final /* synthetic */ C1829800xbj c;
    public final /* synthetic */ List d;
    public final /* synthetic */ List e;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(LinearContainerController$incrementalUpdateWithAnim$2.class), "removedAnimItemIndexList", "getRemovedAnimItemIndexList()Ljava/util/List;");
        Reflection.property1(propertyReference1Impl);
        f = new KProperty[]{propertyReference1Impl};
    }

    public final List<Integer> LIZIZ() {
        Lazy lazy = this.a;
        KProperty[] kPropertyArr = f;
        return (List) lazy.getValue();
    }

    public final int LIZ(int i) {
        List<Integer> listLIZIZ = LIZIZ();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listLIZIZ) {
            if (((Number) obj).intValue() <= i) {
                arrayList.add(obj);
            }
        }
        return arrayList.size();
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    public final void onMoved(int i, int i2) {
        YaTaLog.INSTANCE.d(this.c.LJII, new ALambdaS14S0002000_4(i, i2, 0));
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    public final void onInserted(int i, int i2) {
        int i3 = i;
        int i4 = i2 + i3;
        while (i3 < i4) {
            InterfaceC1829780xbh interfaceC1829780xbh = (InterfaceC1829780xbh) this.d.get(i3);
            String strLJIJJ = interfaceC1829780xbh.LIZJ().LJIJJ();
            View viewLIZ = interfaceC1829780xbh.LIZ();
            if (viewLIZ != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLIZ, new LinearLayout.LayoutParams(-1, -2));
                viewLIZ.setTag(R.id._5e2_res_0x7f0acbc4, strLJIJJ);
            } else {
                viewLIZ = null;
            }
            interfaceC1829780xbh.LIZLLL(viewLIZ);
            List<Integer> listLIZIZ = LIZIZ();
            ArrayList arrayList = new ArrayList();
            for (Object obj : listLIZIZ) {
                if (((Number) obj).intValue() < i3) {
                    arrayList.add(obj);
                }
            }
            int size = i3 + arrayList.size();
            this.c.LIZIZ().addView(viewLIZ, size);
            List<String> list = this.b;
            if (list != null) {
                list.add(i3, strLJIJJ);
            }
            boolean zLIZ = this.c.LJI().LIZ(viewLIZ, strLJIJJ);
            C1829800xbj c1829800xbj = this.c;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("插入withAnim(");
            sb.append(zLIZ);
            sb.append(')');
            c1829800xbj.LJII(i3, size, StringBuilderCache.release(sb), strLJIJJ, null, this.b);
            i3++;
        }
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    public final void onRemoved(int i, int i2) {
        String str;
        int i3 = (i + i2) - 1;
        if (i3 < i) {
            return;
        }
        while (true) {
            int iLIZ = i3 + LIZ(i3);
            View childAt = this.c.LIZIZ().getChildAt(iLIZ);
            Object tag = childAt.getTag(R.id._5e2_res_0x7f0acbc4);
            String strRemove = null;
            if (!(tag instanceof String)) {
                tag = null;
            }
            String str2 = (String) tag;
            childAt.setTag(null);
            List<String> list = this.b;
            if (list != null) {
                strRemove = list.remove(i3);
            }
            InterfaceC1829790xbi interfaceC1829790xbiLJI = this.c.LJI();
            if (str2 != null) {
                str = str2;
            } else {
                str = "";
            }
            boolean zLIZJ = interfaceC1829790xbiLJI.LIZJ(childAt, str, new ALambdaS0S2202000_36(this, childAt, i3, iLIZ, str2, strRemove, 0));
            if (zLIZJ) {
                LIZIZ().add(Integer.valueOf(i3));
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.c.LIZIZ(), childAt);
            }
            C1829800xbj c1829800xbj = this.c;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("移除withAnim(");
            sb.append(zLIZJ);
            sb.append(')');
            c1829800xbj.LJII(i3, iLIZ, StringBuilderCache.release(sb), str2, strRemove, this.b);
            if (i3 != i) {
                i3--;
            } else {
                return;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public LinearContainerController$incrementalUpdateWithAnim$2(X.C1829800xbj r4, java.util.List r5, java.util.List r6) {
        /*
            r3 = this;
            r3.c = r4
            r3.d = r5
            r3.e = r6
            r3.<init>()
            r0 = 9
            kotlin.jvm.internal.AFLambdaS300S0000000_4 r0 = kotlin.jvm.internal.AFLambdaS300S0000000_4.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS300S0000000_4 r0 = (kotlin.jvm.internal.AFLambdaS300S0000000_4) r0
            kotlin.Lazy r0 = kotlin.LazyKt__LazyJVMKt.lazy(r0)
            r3.a = r0
            com.bytedance.android.ec.yata.common.init.YataSDK r0 = com.bytedance.android.ec.yata.common.init.YataSDK.INSTANCE
            r0.getClass()
            boolean r0 = com.bytedance.android.ec.yata.common.init.YataSDK.LIZIZ()
            if (r0 == 0) goto L57
            com.bytedance.android.ec.yata.common.log.YaTaLog r0 = com.bytedance.android.ec.yata.common.log.YaTaLog.INSTANCE
            r0.getClass()
            boolean r0 = com.bytedance.android.ec.yata.common.log.YaTaLog.LIZ
            if (r0 == 0) goto L57
            java.util.ArrayList r2 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r6, r0)
            r2.<init>(r0)
            java.util.Iterator r1 = r6.iterator()
        L3a:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L52
            java.lang.Object r0 = r1.next()
            X.0xbh r0 = (X.InterfaceC1829780xbh) r0
            X.0E77 r0 = r0.LIZJ()
            java.lang.String r0 = r0.LJIJJ()
            r2.add(r0)
            goto L3a
        L52:
            java.util.List r0 = kotlin.collections.CollectionsKt.toMutableList(r2)
            goto L58
        L57:
            r0 = 0
        L58:
            r3.b = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.yata.view.render.controller.viewgroup.LinearContainerController$incrementalUpdateWithAnim$2.<init>(X.0xbj, java.util.List, java.util.List):void");
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    public final void onChanged(int i, int i2, Object obj) {
        int i3 = i;
        int i4 = i2 + i3;
        while (i3 < i4) {
            int iLIZ = i3 + LIZ(i3);
            View childAt = this.c.LIZIZ().getChildAt(iLIZ);
            Object tag = childAt.getTag(R.id._5e2_res_0x7f0acbc4);
            Object obj2 = null;
            if (!(tag instanceof String)) {
                tag = null;
            }
            String str = (String) tag;
            if (str != null) {
                Iterator it = this.d.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (Intrinsics.areEqual(((InterfaceC1829780xbh) next).LIZJ().LJIJJ(), str)) {
                        obj2 = next;
                        break;
                    }
                }
                InterfaceC1829780xbh interfaceC1829780xbh = (InterfaceC1829780xbh) obj2;
                if (interfaceC1829780xbh != null) {
                    interfaceC1829780xbh.LIZLLL(childAt);
                }
                this.c.LJII(i3, iLIZ, "更新withAnim", str, null, this.b);
                i3++;
            } else {
                return;
            }
        }
    }
}
