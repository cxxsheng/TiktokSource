package com.bytedance.android.ec.hybrid.list.ability;

import X.C0N3Z;
import X.C0NIA;
import X.C0OBZ;
import X.C5643021u;
import X.C589890My8;
import X.C589900My9;
import X.C589980MyH;
import X.C589990MyI;
import X.C590420Myz;
import X.C619390OBa;
import X.C619400OBb;
import X.InterfaceC589150Mww;
import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.list.ECHybridListAdapter;
import com.bytedance.android.ec.hybrid.list.ECHybridListEngine;
import com.bytedance.android.ec.hybrid.list.ability.DataResolver;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListItemVO;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListSectionVO;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListStyleVO;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListVO;
import com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder;
import com.bytedance.android.ec.hybrid.list.util.ECDensityUtil;
import com.bytedance.android.ec.hybrid.list.view.ECHybridRecyclerView;
import com.bytedance.android.ec.vlayout.LayoutHelper;
import com.bytedance.android.ec.vlayout.VirtualLayoutManager;
import com.bytedance.android.ec.vlayout.layout.StickyLayoutHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class DataResolver implements IDataResolver {
    public final ECHybridListAdapter a;
    public final ECHybridRecyclerView b;
    public final VirtualLayoutManager c;
    public HashMap<String, ECHybridListVO.ECHybridListItemConfig> d;
    public ArrayList<ECHybridListSectionVO> e;
    public Function2<? super Boolean, ? super String, Unit> f;
    public List<? extends Function1<? super String, Unit>> g;
    public Function2<? super Integer, ? super Integer, Unit> h;
    public ECHybridListVO i;
    public ECHybridListStyleVO j;
    public ArrayList<ECHybridListItemVO> k;
    public final Map<ECHybridListSectionVO, C589890My8> l;

    /* renamed from: m, reason: collision with root package name */
    public ECHybridListEngine.IStickySectionStateChangedListener f5302m;
    public InterfaceC589150Mww n;
    public String o;
    public int p;

    @Override // com.bytedance.android.ec.hybrid.list.ability.IAbility
    public final void release() {
    }

    @Override // com.bytedance.android.ec.hybrid.list.ability.IDataResolver
    public final int W9() {
        return this.p;
    }

    @Override // com.bytedance.android.ec.hybrid.list.ability.IDataResolver
    public final String Xt() {
        return this.o;
    }

    public final int LJI() {
        ArrayList<ECHybridListItemVO> arrayList = this.k;
        if (arrayList != null) {
            return arrayList.size() + 1;
        }
        return 0;
    }

    public final ECHybridListItemVO LJFF(int i) {
        ArrayList<ECHybridListItemVO> arrayList = this.k;
        if (arrayList == null || i < 0 || i >= arrayList.size()) {
            return null;
        }
        return arrayList.get(i);
    }

    public final void LIZ(List<? extends LayoutHelper> list) {
        if (this.f5302m == null) {
            return;
        }
        C0NIA c0nia = new C0NIA() { // from class: X.0My4
            @Override // X.C0NIA
            public final void LIZ(int i) {
                LIZJ(i, false);
            }

            @Override // X.C0NIA
            public final void LIZIZ(int i) {
                LIZJ(i, true);
            }

            public final void LIZJ(int i, boolean z) {
                ArrayList<ECHybridListItemVO> arrayList;
                ArrayList<ECHybridListItemVO> items;
                ECHybridListEngine.IStickySectionStateChangedListener iStickySectionStateChangedListener;
                DataResolver dataResolver = this.LIZ;
                ArrayList<ECHybridListSectionVO> arrayList2 = dataResolver.e;
                if (arrayList2 != null && (arrayList = dataResolver.k) != null && i >= 0 && i < arrayList.size()) {
                    ECHybridListItemVO eCHybridListItemVO = arrayList.get(i);
                    Intrinsics.checkNotNullExpressionValue(eCHybridListItemVO, "get(...)");
                    ECHybridListItemVO eCHybridListItemVO2 = eCHybridListItemVO;
                    int size = arrayList2.size();
                    int i2 = 0;
                    while (true) {
                        BaseViewHolder baseViewHolder = null;
                        if (i2 < size) {
                            ECHybridListSectionVO eCHybridListSectionVO = arrayList2.get(i2);
                            Intrinsics.checkNotNullExpressionValue(eCHybridListSectionVO, "get(...)");
                            ECHybridListSectionVO eCHybridListSectionVO2 = eCHybridListSectionVO;
                            if (eCHybridListSectionVO2.getType() == 1 && (items = eCHybridListSectionVO2.getItems()) != null && items.contains(eCHybridListItemVO2)) {
                                if (i2 >= 0 && eCHybridListSectionVO2 != null && (iStickySectionStateChangedListener = this.LIZ.f5302m) != null) {
                                    Object obj = eCHybridListItemVO2.P;
                                    if (obj instanceof BaseViewHolder) {
                                        baseViewHolder = (BaseViewHolder) obj;
                                    }
                                    String sectionId = eCHybridListSectionVO2.getSectionId();
                                    if (sectionId == null) {
                                        sectionId = "";
                                    }
                                    iStickySectionStateChangedListener.onStickySectionStateChanged(baseViewHolder, i2, sectionId, z);
                                    return;
                                }
                                return;
                            }
                            i2++;
                        } else {
                            return;
                        }
                    }
                }
            }
        };
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof StickyLayoutHelper) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            StickyLayoutHelper stickyLayoutHelper = (StickyLayoutHelper) it.next();
            if ((stickyLayoutHelper instanceof StickyLayoutHelper) && stickyLayoutHelper != null) {
                stickyLayoutHelper.LJIJI = c0nia;
            }
        }
    }

    public final ECHybridListSectionVO LJ(String str) {
        ArrayList<ECHybridListSectionVO> arrayList;
        ECHybridListSectionVO eCHybridListSectionVO = null;
        if (str == null || (arrayList = this.e) == null) {
            return null;
        }
        Iterator<ECHybridListSectionVO> it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            ECHybridListSectionVO next = it.next();
            if (Intrinsics.areEqual(next.getSectionId(), str)) {
                eCHybridListSectionVO = next;
                break;
            }
        }
        return eCHybridListSectionVO;
    }

    @Override // com.bytedance.android.ec.hybrid.list.ability.IDataResolver
    public final int getIndexInSectionByPosition(int i) {
        boolean z;
        ArrayList<ECHybridListSectionVO> arrayList;
        int iIndexOf;
        if (i >= 0 && i < LJI()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (i == LJI() - 1) {
                return 0;
            }
            ECHybridListItemVO eCHybridListItemVOLJFF = LJFF(i);
            if (eCHybridListItemVOLJFF != null && (arrayList = this.e) != null) {
                Iterator<ECHybridListSectionVO> it = arrayList.iterator();
                while (it.hasNext()) {
                    ArrayList<ECHybridListItemVO> items = it.next().getItems();
                    if (items != null && (iIndexOf = items.indexOf(eCHybridListItemVOLJFF)) != -1) {
                        return iIndexOf;
                    }
                }
            }
        }
        return -1;
    }

    @Override // com.bytedance.android.ec.hybrid.list.ability.IDataResolver
    public final String Jx(int i) {
        ECHybridListItemVO eCHybridListItemVOLJFF;
        ArrayList<ECHybridListSectionVO> arrayList;
        boolean z = false;
        if (i >= 0 && i < LJI()) {
            z = true;
        }
        if (z && i != LJI() - 1 && (eCHybridListItemVOLJFF = LJFF(i)) != null && (arrayList = this.e) != null) {
            Iterator<ECHybridListSectionVO> it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                ECHybridListSectionVO next = it.next();
                ArrayList<ECHybridListItemVO> items = next.getItems();
                if (items != null && items.indexOf(eCHybridListItemVOLJFF) != -1) {
                    String sectionId = next.getSectionId();
                    if (sectionId != null) {
                        return sectionId;
                    }
                }
            }
        }
        return "";
    }

    public final void LJIIJJI(List<? extends LayoutHelper> list) {
        C0OBZ c0obz;
        C0OBZ c0obz2;
        if (!Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            EnsureManager.ensureNotReachHere("DataResolver#setupLayoutHelpers(), it's risky to invoke on non-ui thread");
        }
        LIZ(list);
        ArrayList arrayList = (ArrayList) list;
        if (arrayList.size() >= 2) {
            Object objLast = CollectionsKt___CollectionsKt.last((List<? extends Object>) list);
            LayoutHelper layoutHelper = null;
            if (!(objLast instanceof C589980MyH)) {
                objLast = null;
            }
            LayoutHelper layoutHelper2 = (LayoutHelper) objLast;
            if (layoutHelper2 != null) {
                if (!list.isEmpty()) {
                    layoutHelper = list.get(arrayList.size() - 2);
                }
                if ((layoutHelper instanceof C0OBZ) && (c0obz = (C0OBZ) layoutHelper) != null) {
                    int i = c0obz.LJIIIZ;
                    if ((layoutHelper2 instanceof C589980MyH) && (c0obz2 = (C0OBZ) layoutHelper2) != null) {
                        c0obz2.LJIIIZ = i;
                    }
                }
            }
        }
        this.c.setLayoutHelpers(list);
    }

    @Override // com.bytedance.android.ec.hybrid.list.ability.IDataResolver
    public final int getSectionIndexByPosition(int i) {
        boolean z;
        ECHybridListItemVO eCHybridListItemVOLJFF;
        ArrayList<ECHybridListSectionVO> arrayList;
        int i2 = 0;
        if (i >= 0 && i < LJI()) {
            z = true;
        } else {
            z = false;
        }
        if (z && i != LJI() - 1 && (eCHybridListItemVOLJFF = LJFF(i)) != null && (arrayList = this.e) != null) {
            Iterator<ECHybridListSectionVO> it = arrayList.iterator();
            while (it.hasNext()) {
                ECHybridListSectionVO next = it.next();
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                ArrayList<ECHybridListItemVO> items = next.getItems();
                if (items != null && items.indexOf(eCHybridListItemVOLJFF) != -1) {
                    return i2;
                }
                i2 = i3;
            }
        }
        return -1;
    }

    @Override // com.bytedance.android.ec.hybrid.list.ability.IDataResolver
    public final void removeItemAtPosition(int i) {
        ArrayList<ECHybridListItemVO> arrayList;
        ECHybridListItemVO eCHybridListItemVO;
        boolean z;
        if (!Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            EnsureManager.ensureNotReachHere("DataResolver#removeItemAtPosition(), it's risky to invoke on non-ui thread");
        }
        ArrayList<ECHybridListItemVO> arrayList2 = this.k;
        if (arrayList2 != null && !arrayList2.isEmpty() && i >= 0) {
            ArrayList<ECHybridListItemVO> arrayList3 = this.k;
            Intrinsics.checkNotNull(arrayList3);
            if (i < arrayList3.size() && (arrayList = this.k) != null && (eCHybridListItemVO = arrayList.get(i)) != null) {
                ArrayList<ECHybridListItemVO> arrayList4 = this.k;
                if (arrayList4 != null && arrayList4.remove(eCHybridListItemVO)) {
                    z = true;
                } else {
                    z = false;
                }
                ArrayList<ECHybridListSectionVO> arrayList5 = this.e;
                if (arrayList5 != null) {
                    int size = arrayList5.size();
                    Pair pairLJI = null;
                    boolean z2 = false;
                    for (int i2 = 0; i2 < size; i2++) {
                        C589890My8 c589890My8 = (C589890My8) ((HashMap) this.l).get(arrayList5.get(i2));
                        if (c589890My8 != null) {
                            if (z2) {
                                c589890My8.LIZLLL(-1, 0);
                            } else {
                                pairLJI = c589890My8.LJI(i, eCHybridListItemVO);
                                if (pairLJI != null) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                            }
                        }
                    }
                    if (pairLJI != null) {
                        C589900My9.LIZJ(this.c, (List) pairLJI.getFirst(), (List) pairLJI.getSecond(), new ALambdaS898S0100000_14(this, 16));
                    }
                }
                if (z) {
                    this.a.notifyItemRemoved(i);
                    this.b.LJJJLZIJ();
                    this.b.LJJJZ();
                }
            }
        }
    }

    public DataResolver(ECHybridListAdapter adapter, ECHybridRecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        this.a = adapter;
        this.b = recyclerView;
        VirtualLayoutManager layoutManager = recyclerView.getLayoutManager();
        Intrinsics.checkNotNull(layoutManager);
        this.c = layoutManager;
        this.l = new HashMap();
        this.o = "default";
        recyclerView.addOnChildAttachStateChangeListener(new RecyclerView.OnChildAttachStateChangeListener() { // from class: X.0MyA
            @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
            public final void onChildViewDetachedFromWindow(View view) {
                Intrinsics.checkNotNullParameter(view, "view");
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
            public final void onChildViewAttachedToWindow(View view) {
                Integer numValueOf;
                int iIntValue;
                Intrinsics.checkNotNullParameter(view, "view");
                DataResolver dataResolver = this.a;
                ArrayList<ECHybridListItemVO> arrayList = dataResolver.k;
                if (arrayList != null && (iIntValue = (numValueOf = Integer.valueOf(dataResolver.b.getChildLayoutPosition(view))).intValue()) >= 0 && iIntValue < arrayList.size()) {
                    arrayList.get(numValueOf.intValue()).G = true;
                }
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static int LIZIZ(LayoutHelper layoutHelper, ArrayList arrayList) {
        int iIndexOf;
        int iIntValue = ((Number) layoutHelper.getRange().LIZIZ).intValue() + 1;
        if (iIntValue <= 0 && (iIndexOf = arrayList.indexOf(layoutHelper)) > 0) {
            Object obj = arrayList.get(iIndexOf - 1);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            iIntValue = LIZIZ((LayoutHelper) obj, arrayList);
        }
        Integer numValueOf = Integer.valueOf(iIntValue);
        if (numValueOf.intValue() > 0) {
            return numValueOf.intValue();
        }
        return -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static int LJII(LayoutHelper layoutHelper, ArrayList arrayList) {
        if (((Number) layoutHelper.getRange().LIZ).intValue() >= 0) {
            T t2 = layoutHelper.getRange().LIZ;
            Intrinsics.checkNotNull(t2);
            return ((Number) t2).intValue();
        }
        int iIndexOf = arrayList.indexOf(layoutHelper);
        if (iIndexOf > 0) {
            Object obj = arrayList.get(iIndexOf - 1);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            return LIZIZ((LayoutHelper) obj, arrayList);
        }
        return -1;
    }

    public final ECHybridListItemVO LIZLLL(int i, String str) {
        boolean z;
        ECHybridListSectionVO eCHybridListSectionVOLJ;
        ArrayList<ECHybridListItemVO> items;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z || (eCHybridListSectionVOLJ = LJ(str)) == null || (items = eCHybridListSectionVOLJ.getItems()) == null || i < 0 || i >= items.size()) {
            return null;
        }
        return items.get(i);
    }

    public static void LJIILJJIL(C619400OBb c619400OBb, int i) {
        int[] iArr = c619400OBb.LJIJJLI.LIZ;
        if (iArr != null) {
            Integer num = (Integer) c619400OBb.getRange().LIZ;
            if (num.intValue() > 0) {
                int length = iArr.length;
                Intrinsics.checkNotNull(num);
                int iMin = Math.min(length - num.intValue(), c619400OBb.LJIIJJI);
                System.arraycopy(iArr, num.intValue(), iArr, num.intValue() - i, iMin);
                Arrays.fill(iArr, Math.min((num.intValue() - i) + iMin + 1, iArr.length - 1), iArr.length, Integer.MIN_VALUE);
            }
        }
    }

    public final ECHybridListItemVO LIZJ(String str, String itemId) {
        ECHybridListSectionVO eCHybridListSectionVOLJ;
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        ECHybridListItemVO eCHybridListItemVO = null;
        if (str != null && (eCHybridListSectionVOLJ = LJ(str)) != null) {
            ArrayList<ECHybridListItemVO> items = eCHybridListSectionVOLJ.getItems();
            if (items == null) {
                return null;
            }
            Iterator<ECHybridListItemVO> it = items.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                ECHybridListItemVO next = it.next();
                if (Intrinsics.areEqual(next.getItemId(), itemId)) {
                    eCHybridListItemVO = next;
                    break;
                }
            }
            return eCHybridListItemVO;
        }
        ArrayList<ECHybridListItemVO> arrayList = this.k;
        if (arrayList == null) {
            return null;
        }
        Iterator<ECHybridListItemVO> it2 = arrayList.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            ECHybridListItemVO next2 = it2.next();
            if (Intrinsics.areEqual(next2.getItemId(), itemId)) {
                eCHybridListItemVO = next2;
                break;
            }
        }
        return eCHybridListItemVO;
    }

    public final void LJIILIIL(C619400OBb c619400OBb, int i) {
        int size;
        int[] iArr = c619400OBb.LJIJJLI.LIZ;
        if (iArr != null) {
            int length = iArr.length;
            ArrayList<ECHybridListItemVO> arrayList = this.k;
            if (arrayList != null) {
                size = arrayList.size();
            } else {
                size = 0;
            }
            if (length < size + i) {
                C589990MyI c589990MyI = c619400OBb.LJIJJLI;
                int[] iArr2 = new int[iArr.length * 2];
                c589990MyI.LIZ = iArr2;
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                int[] iArr3 = c619400OBb.LJIJJLI.LIZ;
                Arrays.fill(iArr3, iArr.length, iArr3.length, Integer.MIN_VALUE);
            }
            Integer num = (Integer) c619400OBb.getRange().LIZ;
            Intrinsics.checkNotNull(num);
            System.arraycopy(iArr, num.intValue(), iArr, num.intValue() + i, (iArr.length - num.intValue()) - i);
            Arrays.fill(iArr, num.intValue(), num.intValue() + 4, Integer.MIN_VALUE);
        }
    }

    public final boolean LJIIL(final ECHybridListSectionVO section, final Boolean bool, final Pair<Boolean, String> pair) {
        Intrinsics.checkNotNullParameter(section, "section");
        if (!Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            EnsureManager.ensureNotReachHere("DataResolver#updateSection(), it's risky to invoke on non-ui thread");
        }
        final ECHybridListSectionVO eCHybridListSectionVOLJ = LJ(section.getSectionId());
        if (eCHybridListSectionVOLJ == null) {
            return false;
        }
        return ((Boolean) C5643021u.LIZ(Boolean.FALSE, new Function0<Boolean>() { // from class: com.bytedance.android.ec.hybrid.list.ability.DataResolver$updateSection$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Removed duplicated region for block: B:271:0x0534  */
            /* JADX WARN: Removed duplicated region for block: B:280:0x0549  */
            /* JADX WARN: Removed duplicated region for block: B:321:0x0615  */
            /* JADX WARN: Removed duplicated region for block: B:350:0x068d  */
            /* JADX WARN: Removed duplicated region for block: B:372:0x00c3 A[SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:47:0x00b6  */
            /* JADX WARN: Removed duplicated region for block: B:64:0x0104  */
            @Override // kotlin.jvm.functions.Function0
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ java.lang.Boolean invoke() throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 1679
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.hybrid.list.ability.DataResolver$updateSection$1.invoke():java.lang.Object");
            }
        })).booleanValue();
    }

    public final void LJIIJ(ECHybridListVO data, boolean z, String flag) {
        Double d;
        Double d2;
        Double d3;
        Double d4;
        int iLIZ;
        int iLIZ2;
        String str;
        String str2;
        Object objCreateFailure;
        C0N3Z bgImage;
        Boolean boolValueOf;
        Boolean boolValueOf2;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(flag, "flag");
        ECHybridListStyleVO listStyle = data.getListStyle();
        if (listStyle != null) {
            ECHybridRecyclerView eCHybridRecyclerView = this.b;
            eCHybridRecyclerView.T = -1;
            Double marginTop = listStyle.getMarginTop();
            Object obj = null;
            if (marginTop != null) {
                ECDensityUtil eCDensityUtil = ECDensityUtil.INSTANCE;
                Context context = this.a.a;
                ECHybridListStyleVO eCHybridListStyleVO = this.j;
                if (eCHybridListStyleVO != null) {
                    boolValueOf2 = Boolean.valueOf(eCHybridListStyleVO.g);
                } else {
                    boolValueOf2 = null;
                }
                iLIZ = eCDensityUtil.LIZ(marginTop, context, boolValueOf2);
            } else {
                iLIZ = 0;
            }
            Double marginBottom = listStyle.getMarginBottom();
            if (marginBottom != null) {
                ECDensityUtil eCDensityUtil2 = ECDensityUtil.INSTANCE;
                Context context2 = this.a.a;
                ECHybridListStyleVO eCHybridListStyleVO2 = this.j;
                if (eCHybridListStyleVO2 != null) {
                    boolValueOf = Boolean.valueOf(eCHybridListStyleVO2.g);
                } else {
                    boolValueOf = null;
                }
                iLIZ2 = eCDensityUtil2.LIZ(marginBottom, context2, boolValueOf);
            } else {
                iLIZ2 = 0;
            }
            eCHybridRecyclerView.setPadding(0, iLIZ, 0, iLIZ2);
            C590420Myz.LIZ.getClass();
            if (C590420Myz.LIZ()) {
                str = listStyle.k;
                str2 = listStyle.j;
            } else {
                str = listStyle.i;
                str2 = listStyle.h;
            }
            if (str != null) {
                try {
                    objCreateFailure = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.e.hy.lis.abi.dat15", "sed", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (!Result.m1872isFailureimpl(objCreateFailure)) {
                    obj = objCreateFailure;
                }
                Integer num = (Integer) obj;
                if (num != null) {
                    this.b.setBackgroundColor(num.intValue());
                }
            }
            if (!TextUtils.isEmpty(str2) && (bgImage = this.b.getBgImage()) != null) {
                bgImage.setImageURI(str2);
            }
        }
        this.i = data;
        this.j = data.getListStyle();
        this.d = data.getItemConfigs();
        ECHybridListStyleVO eCHybridListStyleVO3 = this.j;
        if (eCHybridListStyleVO3 != null && (d4 = eCHybridListStyleVO3.f) != null) {
            ECDensityUtil.INSTANCE.LIZ(d4, this.a.a, Boolean.valueOf(eCHybridListStyleVO3.g));
        }
        ECHybridListStyleVO eCHybridListStyleVO4 = this.j;
        if (eCHybridListStyleVO4 != null && (d3 = eCHybridListStyleVO4.e) != null) {
            ECDensityUtil.INSTANCE.LIZ(d3, this.a.a, Boolean.valueOf(eCHybridListStyleVO4.g));
        }
        ECHybridListStyleVO eCHybridListStyleVO5 = this.j;
        if (eCHybridListStyleVO5 != null && (d2 = eCHybridListStyleVO5.a) != null) {
            ECDensityUtil.INSTANCE.LIZ(d2, this.a.a, Boolean.valueOf(eCHybridListStyleVO5.g));
        }
        ECHybridListStyleVO eCHybridListStyleVO6 = this.j;
        if (eCHybridListStyleVO6 != null && (d = eCHybridListStyleVO6.b) != null) {
            ECDensityUtil.INSTANCE.LIZ(d, this.a.a, Boolean.valueOf(eCHybridListStyleVO6.g));
        }
        ArrayList<ECHybridListSectionVO> sections = data.getSections();
        if (sections != null) {
            ECHybridListVO eCHybridListVO = this.i;
            if (eCHybridListVO != null) {
                eCHybridListVO.setSections(sections);
            }
            this.e = sections;
            ArrayList<ECHybridListItemVO> arrayList = new ArrayList<>();
            ArrayList arrayList2 = new ArrayList();
            Iterator<ECHybridListSectionVO> it = sections.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                ECHybridListSectionVO next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                ECHybridListSectionVO eCHybridListSectionVO = next;
                List<ECHybridListItemVO> realItems = eCHybridListSectionVO.getRealItems();
                if (realItems != null) {
                    arrayList.addAll(realItems);
                }
                C589890My8 c589890My8 = new C589890My8(this.a.a, eCHybridListSectionVO, this.j);
                ((HashMap) this.l).put(eCHybridListSectionVO, c589890My8);
                arrayList2.addAll(c589890My8.LIZJ());
            }
            arrayList2.add(new C619390OBa() { // from class: X.0MyH
            });
            this.k = arrayList;
            LJIIJJI(arrayList2);
            this.a.notifyDataSetChanged();
            Function2<? super Boolean, ? super String, Unit> function2 = this.f;
            if (function2 != null) {
                function2.invoke(Boolean.valueOf(z), flag);
            }
            List<? extends Function1<? super String, Unit>> list = this.g;
            if (list != null) {
                Iterator<T> it2 = list.iterator();
                while (it2.hasNext()) {
                    ((Function1) it2.next()).invoke(flag);
                }
            }
        }
        this.o = flag;
        if (Intrinsics.areEqual(flag, "real")) {
            this.p++;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0164  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIZ(com.bytedance.android.ec.hybrid.list.entity.ECHybridListItemVO r20, com.bytedance.android.ec.hybrid.list.entity.ECHybridListItemVO r21, com.bytedance.android.ec.hybrid.list.entity.ECHybridListSectionVO r22) {
        /*
            Method dump skipped, instructions count: 658
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.hybrid.list.ability.DataResolver.LJIIIZ(com.bytedance.android.ec.hybrid.list.entity.ECHybridListItemVO, com.bytedance.android.ec.hybrid.list.entity.ECHybridListItemVO, com.bytedance.android.ec.hybrid.list.entity.ECHybridListSectionVO):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:57:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0157  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIIZZ(com.bytedance.android.ec.hybrid.list.entity.ECHybridListSectionVO r11, int r12, final int r13, com.bytedance.android.ec.hybrid.list.entity.ECHybridListItemVO r14, boolean r15, int r16, int r17) {
        /*
            Method dump skipped, instructions count: 454
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.hybrid.list.ability.DataResolver.LJIIIIZZ(com.bytedance.android.ec.hybrid.list.entity.ECHybridListSectionVO, int, int, com.bytedance.android.ec.hybrid.list.entity.ECHybridListItemVO, boolean, int, int):void");
    }
}
