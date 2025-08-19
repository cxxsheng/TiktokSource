package X;

import X.C1207210hPY;
import X.C1207240hPb;
import X.C1207850hQa;
import X.C1208070hQw;
import X.C1208080hQx;
import X.C1208130hR2;
import X.C1208250hRE;
import X.C1208270hRG;
import X.C1208570hRk;
import X.InterfaceC1208200hR9;
import android.widget.PopupWindow;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.larus.business.markdown.api.view.text.IMarkdownTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder;
import com.ss.android.ugc.aweme.search.module.OperationType;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hQz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1208100hQz {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Code restructure failed: missing block: B:230:0x0416, code lost:
    
        r6 = false;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0193 A[EDGE_INSN: B:252:0x0193->B:80:0x0193 BREAK  A[LOOP:4: B:73:0x0172->B:255:0x0172], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0178  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List LIZ(androidx.recyclerview.widget.RecyclerView r34, final X.InterfaceC1208200hR9 r35, X.C1208270hRG r36, final X.C1207240hPb r37, X.C1208570hRk r38, X.C1208250hRE r39, com.ss.android.ugc.aweme.search.ai.specificbiz.scene.AiContainerScene r40, final java.lang.String r41, final java.util.Map r42, final kotlin.jvm.functions.Function1 r43) {
        /*
            Method dump skipped, instructions count: 1053
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1208100hQz.LIZ(androidx.recyclerview.widget.RecyclerView, X.0hR9, X.0hRG, X.0hPb, X.0hRk, X.0hRE, com.ss.android.ugc.aweme.search.ai.specificbiz.scene.AiContainerScene, java.lang.String, java.util.Map, kotlin.jvm.functions.Function1):java.util.List");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZIZ(List list, final IMarkdownTextView iMarkdownTextView, final String searchId, final C1208570hRk c1208570hRk, final InterfaceC1208200hR9 interfaceC1208200hR9, final C1207240hPb c1207240hPb, final C1208250hRE c1208250hRE, final C1208270hRG c1208270hRG, final RecyclerView recyclerView, final Map map, final Function1 function1) {
        InterfaceC1207480hPz interfaceC1207480hPz;
        AiCardClientDataHolder aiCardClientDataHolder;
        C1207210hPY c1207210hPY;
        C1207330hPk c1207330hPkLJ;
        C1207330hPk c1207330hPkLJ2;
        C1208180hR7 c1208180hR7LJIIIZ = interfaceC1208200hR9.LJIIIZ();
        String strLJIIIIZZ = SearchTool.LJIIIIZZ(R.string.__res_0x7f1177ff);
        String str = "";
        if (strLJIIIIZZ == null) {
            strLJIIIIZZ = "";
        }
        OperationType operationType = OperationType.COPY;
        c1208180hR7LJIIIZ.getClass();
        Intrinsics.checkNotNullParameter(searchId, "searchId");
        ArrayList arrayList = (ArrayList) list;
        arrayList.add(new C1208080hQx(strLJIIIIZZ, operationType, R.drawable.__res_0x7f08538a, null, null, null, new Function2<C1208080hQx<C1208070hQw>, C1208070hQw, Unit>() { // from class: com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.operation.OperationMenuUtils$getBasicMenuItem$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(C1208080hQx<C1208070hQw> c1208080hQx, C1208070hQw c1208070hQw) {
                C1208270hRG c1208270hRG2;
                QLiveData qLiveData;
                C1208070hQw popupContext = c1208070hQw;
                Intrinsics.checkNotNullParameter(c1208080hQx, "<unused var>");
                Intrinsics.checkNotNullParameter(popupContext, "popupContext");
                Function1<String, Unit> function12 = function1;
                if (function12 != null) {
                    function12.invoke("click_copy");
                }
                C1208250hRE c1208250hRE2 = c1208250hRE;
                if ((c1208250hRE2 == null || !c1208250hRE2.Zk1()) && (c1208270hRG2 = c1208270hRG) != null && (qLiveData = c1208270hRG2.e) != null) {
                    qLiveData.setValue(new Object() { // from class: X.0hTc
                    });
                }
                interfaceC1208200hR9.LJIIJ(searchId, OperationType.COPY, null);
                PopupWindow popupWindow = popupContext.LJII;
                if (popupWindow != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(popupWindow);
                }
                return Unit.INSTANCE;
            }
        }, 56));
        if (c1207240hPb != null && (interfaceC1207480hPz = c1207240hPb.g) != null) {
            C1207210hPY c1207210hPY2 = (C1207210hPY) c1207240hPb.c;
            if (c1207210hPY2 != null && (c1207330hPkLJ2 = c1207210hPY2.LJ()) != null) {
                aiCardClientDataHolder = c1207330hPkLJ2.LIZ;
            } else {
                aiCardClientDataHolder = null;
            }
            if (interfaceC1207480hPz.LJIILJJIL(aiCardClientDataHolder, true) && ((c1207210hPY = (C1207210hPY) c1207240hPb.c) == null || (c1207330hPkLJ = c1207210hPY.LJ()) == null || !c1207330hPkLJ.LIZ())) {
                return;
            }
        }
        String strLJIIIIZZ2 = SearchTool.LJIIIIZZ(R.string.__res_0x7f117805);
        if (strLJIIIIZZ2 != null) {
            str = strLJIIIIZZ2;
        }
        arrayList.add(new C1208080hQx(str, OperationType.TEXT_SELECTION, R.drawable.__res_0x7f085392, null, null, null, new Function2<C1208080hQx<C1208070hQw>, C1208070hQw, Unit>() { // from class: com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.operation.OperationMenuUtils$getBasicMenuItem$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(C1208080hQx<C1208070hQw> c1208080hQx, C1208070hQw c1208070hQw) {
                String strLJI;
                C1207210hPY c1207210hPY3;
                C1208130hR2 c1208130hR2LIZLLL;
                C1208070hQw popupContext = c1208070hQw;
                Intrinsics.checkNotNullParameter(c1208080hQx, "<unused var>");
                Intrinsics.checkNotNullParameter(popupContext, "popupContext");
                Function1<String, Unit> function12 = function1;
                if (function12 != null) {
                    function12.invoke("click_select_text");
                }
                InterfaceC1208200hR9 interfaceC1208200hR92 = interfaceC1208200hR9;
                String str2 = searchId;
                OperationType operationType2 = OperationType.TEXT_SELECTION;
                IMarkdownTextView iMarkdownTextView2 = iMarkdownTextView;
                C1208570hRk c1208570hRk2 = c1208570hRk;
                float f = c1208570hRk2.LIZIZ;
                float f2 = c1208570hRk2.LIZJ;
                float f3 = c1208570hRk2.LIZLLL;
                float f4 = c1208570hRk2.LJ;
                RecyclerView recyclerView2 = recyclerView;
                Map<String, Object> map2 = map;
                C1207240hPb<C1207210hPY> c1207240hPb2 = c1207240hPb;
                if (c1207240hPb2 != null && (c1207210hPY3 = c1207240hPb2.c) != null && (c1208130hR2LIZLLL = c1207210hPY3.LIZLLL()) != null) {
                    strLJI = c1208130hR2LIZLLL.LJI();
                } else {
                    strLJI = null;
                }
                interfaceC1208200hR92.LJIIJ(str2, operationType2, new C1207850hQa(iMarkdownTextView2, f, f2, f3, f4, recyclerView2, map2, strLJI));
                PopupWindow popupWindow = popupContext.LJII;
                if (popupWindow != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(popupWindow);
                }
                return Unit.INSTANCE;
            }
        }, 56));
    }
}
