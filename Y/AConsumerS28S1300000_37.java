package Y;

import X.C1908380zeT;
import X.C1908520zeh;
import X.C1909650zgW;
import X.C1909660zgX;
import X.C1910330zhc;
import X.C1912220zkf;
import X.C1914690zoe;
import X.C1915940zqf;
import X.C1916390zrO;
import com.bytedance.locallife.dito.core.manager.DitoDataManager;
import com.bytedance.locallife.dito.core.manager.DitoUpdateData;
import com.bytedance.locallife.dito.core.page.PageStage;
import com.bytedance.locallife.dito.core.viewmodel.DitoViewModel;
import com.bytedance.locallife.dito.data.DitoNode;
import com.bytedance.locallife.dito.data.DitoPage;
import com.bytedance.locallife.dito.data.DitoPageInfo;
import com.bytedance.locallife.dito.model.BaseDitoModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes32.dex */
public class AConsumerS28S1300000_37 implements Consumer {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        switch (this.$t) {
            case 0:
                accept$0(this, obj);
                break;
            case 1:
                accept$1(this, obj);
                break;
            case 2:
                accept$2(this, obj);
                break;
            case 3:
                accept$3(this, obj);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00cd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void accept$1(Y.AConsumerS28S1300000_37 r12, java.lang.Object r13) {
        /*
            r10 = r13
            java.lang.Throwable r10 = (java.lang.Throwable) r10
            X.0zrO r2 = X.C1916390zrO.LIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "thread:"
            r1.append(r0)
            java.lang.Thread r0 = com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy.currentThread()
            java.lang.String r0 = r0.getName()
            r1.append(r0)
            java.lang.String r0 = " 发生错误(onError)："
            r1.append(r0)
            java.lang.String r0 = r10.getMessage()
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "DitoChunkFrontExp"
            r2.d(r0, r1)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "request: error "
            r1.append(r0)
            java.lang.String r0 = android.util.Log.getStackTraceString(r10)
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "dito_log"
            r2.e(r0, r1)
            java.lang.Object r2 = r12.l1
            com.bytedance.locallife.dito.core.viewmodel.DitoViewModel r2 = (com.bytedance.locallife.dito.core.viewmodel.DitoViewModel) r2
            X.0zet r1 = r2.x
            if (r1 == 0) goto Lcd
            boolean r0 = r2.u
            boolean r0 = r1.LIZJ(r2, r0, r10)
            r1 = 1
            if (r0 != r1) goto Lcd
        L58:
            r0 = 2
            if (r1 != 0) goto L7e
            java.lang.Object r1 = r12.l1
            com.bytedance.locallife.dito.core.viewmodel.DitoViewModel r1 = (com.bytedance.locallife.dito.core.viewmodel.DitoViewModel) r1
            java.util.Map<java.lang.String, X.0zhc> r2 = r1.p
            java.lang.String r1 = "root"
            java.util.LinkedHashMap r2 = (java.util.LinkedHashMap) r2
            java.lang.Object r1 = r2.get(r1)
            if (r1 == 0) goto L77
            java.lang.Object r1 = r12.l1
            com.bytedance.locallife.dito.core.viewmodel.DitoViewModel r1 = (com.bytedance.locallife.dito.core.viewmodel.DitoViewModel) r1
            java.util.Map<java.lang.String, X.0zhc> r1 = r1.p
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L7e
        L77:
            java.lang.Object r1 = r12.l1
            com.bytedance.locallife.dito.core.viewmodel.DitoViewModel r1 = (com.bytedance.locallife.dito.core.viewmodel.DitoViewModel) r1
            com.bytedance.locallife.dito.core.viewmodel.DitoViewModel.LJJ(r1, r0)
        L7e:
            java.lang.Object r6 = r12.l1
            com.bytedance.locallife.dito.core.viewmodel.DitoViewModel r6 = (com.bytedance.locallife.dito.core.viewmodel.DitoViewModel) r6
            com.bytedance.locallife.dito.log.error.PRE_RENDER_ERROR r7 = com.bytedance.locallife.dito.log.error.PRE_RENDER_ERROR.LIZ
            java.lang.String r8 = android.util.Log.getStackTraceString(r10)
            r5 = 0
            java.util.LinkedHashMap r9 = new java.util.LinkedHashMap
            r9.<init>()
            r11 = r5
            X.C1912220zkf.LJIIJ(r6, r7, r8, r9, r10, r11)
            java.lang.Object r1 = r12.l1
            com.bytedance.locallife.dito.core.viewmodel.DitoViewModel r1 = (com.bytedance.locallife.dito.core.viewmodel.DitoViewModel) r1
            com.bytedance.locallife.dito.core.viewmodel.DitoDataCenter r1 = r1.g
            X.0zif r2 = r1.LJJIJIIJI()
            X.0zeh r3 = new X.0zeh
            java.lang.String r4 = "REQUEST_ERROR"
            java.lang.Object r7 = r12.l2
            X.0zeT r7 = (X.C1908380zeT) r7
            java.lang.Object r1 = r12.l3
            kotlin.jvm.internal.Ref$ObjectRef r1 = (kotlin.jvm.internal.Ref.ObjectRef) r1
            T r8 = r1.element
            X.0zoe r8 = (X.C1914690zoe) r8
            r9 = 6
            r6 = r5
            r3.<init>(r4, r5, r6, r7, r8, r9)
            r2.setValue(r3)
            java.lang.Object r1 = r12.l1
            com.bytedance.locallife.dito.core.viewmodel.DitoViewModel r1 = (com.bytedance.locallife.dito.core.viewmodel.DitoViewModel) r1
            com.bytedance.locallife.dito.core.viewmodel.DitoDataCenter r1 = r1.g
            X.0zqf r3 = r1.LJZI()
            kotlin.Pair r2 = new kotlin.Pair
            java.lang.String r1 = r12.s0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r2.<init>(r1, r0)
            r3.setValue(r2)
            return
        Lcd:
            r1 = 0
            goto L58
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AConsumerS28S1300000_37.accept$1(Y.AConsumerS28S1300000_37, java.lang.Object):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00a9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void accept$3(Y.AConsumerS28S1300000_37 r12, java.lang.Object r13) {
        /*
            r10 = r13
            java.lang.Throwable r10 = (java.lang.Throwable) r10
            X.0zrO r2 = X.C1916390zrO.LIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "request: error "
            r1.append(r0)
            java.lang.String r0 = android.util.Log.getStackTraceString(r10)
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "dito_log"
            r2.e(r0, r1)
            java.lang.Object r3 = r12.l1
            com.bytedance.locallife.dito.core.viewmodel.DitoViewModel r3 = (com.bytedance.locallife.dito.core.viewmodel.DitoViewModel) r3
            X.0zet r2 = r3.x
            if (r2 == 0) goto La9
            boolean r1 = r3.u
            java.lang.String r0 = "it"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r10, r0)
            boolean r0 = r2.LIZJ(r3, r1, r10)
            r1 = 1
            if (r0 != r1) goto La9
        L34:
            r0 = 2
            if (r1 != 0) goto L5a
            java.lang.Object r1 = r12.l1
            com.bytedance.locallife.dito.core.viewmodel.DitoViewModel r1 = (com.bytedance.locallife.dito.core.viewmodel.DitoViewModel) r1
            java.util.Map<java.lang.String, X.0zhc> r2 = r1.p
            java.lang.String r1 = "root"
            java.util.LinkedHashMap r2 = (java.util.LinkedHashMap) r2
            java.lang.Object r1 = r2.get(r1)
            if (r1 == 0) goto L53
            java.lang.Object r1 = r12.l1
            com.bytedance.locallife.dito.core.viewmodel.DitoViewModel r1 = (com.bytedance.locallife.dito.core.viewmodel.DitoViewModel) r1
            java.util.Map<java.lang.String, X.0zhc> r1 = r1.p
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L5a
        L53:
            java.lang.Object r1 = r12.l1
            com.bytedance.locallife.dito.core.viewmodel.DitoViewModel r1 = (com.bytedance.locallife.dito.core.viewmodel.DitoViewModel) r1
            com.bytedance.locallife.dito.core.viewmodel.DitoViewModel.LJJ(r1, r0)
        L5a:
            java.lang.Object r6 = r12.l1
            com.bytedance.locallife.dito.core.viewmodel.DitoViewModel r6 = (com.bytedance.locallife.dito.core.viewmodel.DitoViewModel) r6
            com.bytedance.locallife.dito.log.error.PRE_RENDER_ERROR r7 = com.bytedance.locallife.dito.log.error.PRE_RENDER_ERROR.LIZ
            java.lang.String r8 = android.util.Log.getStackTraceString(r10)
            r5 = 0
            java.util.LinkedHashMap r9 = new java.util.LinkedHashMap
            r9.<init>()
            r11 = r5
            X.C1912220zkf.LJIIJ(r6, r7, r8, r9, r10, r11)
            java.lang.Object r1 = r12.l1
            com.bytedance.locallife.dito.core.viewmodel.DitoViewModel r1 = (com.bytedance.locallife.dito.core.viewmodel.DitoViewModel) r1
            com.bytedance.locallife.dito.core.viewmodel.DitoDataCenter r1 = r1.g
            X.0zif r2 = r1.LJJIJIIJI()
            X.0zeh r3 = new X.0zeh
            java.lang.String r4 = "REQUEST_ERROR"
            java.lang.Object r7 = r12.l2
            X.0zeT r7 = (X.C1908380zeT) r7
            java.lang.Object r1 = r12.l3
            kotlin.jvm.internal.Ref$ObjectRef r1 = (kotlin.jvm.internal.Ref.ObjectRef) r1
            T r8 = r1.element
            X.0zoe r8 = (X.C1914690zoe) r8
            r9 = 6
            r6 = r5
            r3.<init>(r4, r5, r6, r7, r8, r9)
            r2.setValue(r3)
            java.lang.Object r1 = r12.l1
            com.bytedance.locallife.dito.core.viewmodel.DitoViewModel r1 = (com.bytedance.locallife.dito.core.viewmodel.DitoViewModel) r1
            com.bytedance.locallife.dito.core.viewmodel.DitoDataCenter r1 = r1.g
            X.0zqf r3 = r1.LJZI()
            kotlin.Pair r2 = new kotlin.Pair
            java.lang.String r1 = r12.s0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r2.<init>(r1, r0)
            r3.setValue(r2)
            return
        La9:
            r1 = 0
            goto L34
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AConsumerS28S1300000_37.accept$3(Y.AConsumerS28S1300000_37, java.lang.Object):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void accept$0(AConsumerS28S1300000_37 aConsumerS28S1300000_37, Object obj) {
        DitoPageInfo pageInfo;
        DitoNode ditoNode;
        DitoPageInfo ditoPageInfo;
        C1909650zgW c1909650zgW = (C1909650zgW) obj;
        C1916390zrO c1916390zrO = C1916390zrO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("thread:");
        sb.append(ThreadMethodProxy.currentThread().getName());
        sb.append(" REQUEST_SUCCESS");
        c1916390zrO.d("DitoChunkFrontExp", StringBuilderCache.release(sb));
        DitoViewModel ditoViewModel = (DitoViewModel) aConsumerS28S1300000_37.l1;
        PageStage pageStage = PageStage.RENDER;
        ditoViewModel.getClass();
        Intrinsics.checkNotNullParameter(pageStage, "<set-?>");
        ditoViewModel.G = pageStage;
        ((DitoViewModel) aConsumerS28S1300000_37.l1).g.LJJIJIIJI().setValue(new C1908520zeh("REQUEST_SUCCESS", c1909650zgW.LIZ, null, (C1908380zeT) aConsumerS28S1300000_37.l2, (C1914690zoe) ((Ref.ObjectRef) aConsumerS28S1300000_37.l3).element, 4));
        if (((LinkedHashMap) ((DitoViewModel) aConsumerS28S1300000_37.l1).p).get("root") == null) {
            DitoViewModel.LJJ((DitoViewModel) aConsumerS28S1300000_37.l1, 3);
            return;
        }
        int iPageColumns = 1;
        DitoViewModel.LJJ((DitoViewModel) aConsumerS28S1300000_37.l1, 1);
        ((DitoViewModel) aConsumerS28S1300000_37.l1).g.LJZI().setValue(new Pair<>(aConsumerS28S1300000_37.s0, 1));
        DitoViewModel ditoViewModel2 = (DitoViewModel) aConsumerS28S1300000_37.l1;
        DitoDataManager ditoDataManager = ditoViewModel2.j;
        List<BaseDitoModel<?>> list = c1909650zgW.LIZLLL;
        List<BaseDitoModel<?>> listLJ = C1912220zkf.LJ(ditoViewModel2);
        ditoDataManager.getClass();
        List listLIZ = DitoDataManager.LIZ(list, listLJ);
        List<DitoUpdateData> list2 = c1909650zgW.LIZJ;
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list2) {
            if (!Intrinsics.areEqual(((DitoUpdateData) obj2).LIZ, "body")) {
                arrayList.add(obj2);
            }
        }
        ((ArrayList) listLIZ).addAll(arrayList);
        if (!c1909650zgW.LIZIZ && (ditoPageInfo = ((DitoViewModel) aConsumerS28S1300000_37.l1).f) != null) {
            ditoPageInfo.updatePageInfo(c1909650zgW.LIZ.getPageInfo());
        } else {
            ((DitoViewModel) aConsumerS28S1300000_37.l1).f = c1909650zgW.LIZ.getPageInfo();
        }
        ((DitoViewModel) aConsumerS28S1300000_37.l1).LIZLLL();
        ((DitoViewModel) aConsumerS28S1300000_37.l1).g.LJJIJIIJI().setValue(new C1908520zeh("REQUEST_READY_REFRESH", null, null, (C1908380zeT) aConsumerS28S1300000_37.l2, null, 22));
        C1915940zqf<C1909660zgX> c1915940zqfLJJIJ = ((DitoViewModel) aConsumerS28S1300000_37.l1).g.LJJIJ();
        boolean z = c1909650zgW.LIZIZ;
        DitoPage ditoPage = c1909650zgW.LIZ;
        if (ditoPage != null) {
            pageInfo = ditoPage.getPageInfo();
        } else {
            pageInfo = null;
        }
        C1910330zhc c1910330zhc = (C1910330zhc) ((LinkedHashMap) ((DitoViewModel) aConsumerS28S1300000_37.l1).p).get("body");
        if (c1910330zhc != null && (ditoNode = c1910330zhc.LIZ) != null) {
            iPageColumns = ditoNode.pageColumns();
        }
        c1915940zqfLJJIJ.setValue(new C1909660zgX(z, pageInfo, iPageColumns, listLIZ, (C1908380zeT) aConsumerS28S1300000_37.l2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void accept$2(AConsumerS28S1300000_37 aConsumerS28S1300000_37, Object obj) {
        DitoPageInfo pageInfo;
        DitoNode ditoNode;
        DitoPageInfo ditoPageInfo;
        C1909650zgW c1909650zgW = (C1909650zgW) obj;
        DitoViewModel ditoViewModel = (DitoViewModel) aConsumerS28S1300000_37.l1;
        PageStage pageStage = PageStage.RENDER;
        ditoViewModel.getClass();
        Intrinsics.checkNotNullParameter(pageStage, "<set-?>");
        ditoViewModel.G = pageStage;
        C1916390zrO.LIZ.d("DitoViewModel", "dito call REQUEST_SUCCESS");
        ((DitoViewModel) aConsumerS28S1300000_37.l1).g.LJJIJIIJI().setValue(new C1908520zeh("REQUEST_SUCCESS", c1909650zgW.LIZ, null, (C1908380zeT) aConsumerS28S1300000_37.l2, (C1914690zoe) ((Ref.ObjectRef) aConsumerS28S1300000_37.l3).element, 4));
        if (((LinkedHashMap) ((DitoViewModel) aConsumerS28S1300000_37.l1).p).get("root") == null) {
            DitoViewModel.LJJ((DitoViewModel) aConsumerS28S1300000_37.l1, 3);
            return;
        }
        int iPageColumns = 1;
        DitoViewModel.LJJ((DitoViewModel) aConsumerS28S1300000_37.l1, 1);
        ((DitoViewModel) aConsumerS28S1300000_37.l1).g.LJZI().setValue(new Pair<>(aConsumerS28S1300000_37.s0, 1));
        DitoViewModel ditoViewModel2 = (DitoViewModel) aConsumerS28S1300000_37.l1;
        DitoDataManager ditoDataManager = ditoViewModel2.j;
        List<BaseDitoModel<?>> list = c1909650zgW.LIZLLL;
        List<BaseDitoModel<?>> listLJ = C1912220zkf.LJ(ditoViewModel2);
        ditoDataManager.getClass();
        List listLIZ = DitoDataManager.LIZ(list, listLJ);
        List<DitoUpdateData> list2 = c1909650zgW.LIZJ;
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list2) {
            if (!Intrinsics.areEqual(((DitoUpdateData) obj2).LIZ, "body")) {
                arrayList.add(obj2);
            }
        }
        ((ArrayList) listLIZ).addAll(arrayList);
        if (!c1909650zgW.LIZIZ && (ditoPageInfo = ((DitoViewModel) aConsumerS28S1300000_37.l1).f) != null) {
            ditoPageInfo.updatePageInfo(c1909650zgW.LIZ.getPageInfo());
        } else {
            ((DitoViewModel) aConsumerS28S1300000_37.l1).f = c1909650zgW.LIZ.getPageInfo();
        }
        ((DitoViewModel) aConsumerS28S1300000_37.l1).LIZLLL();
        ((DitoViewModel) aConsumerS28S1300000_37.l1).g.LJJIJIIJI().setValue(new C1908520zeh("REQUEST_READY_REFRESH", null, null, (C1908380zeT) aConsumerS28S1300000_37.l2, (C1914690zoe) ((Ref.ObjectRef) aConsumerS28S1300000_37.l3).element, 6));
        C1915940zqf<C1909660zgX> c1915940zqfLJJIJ = ((DitoViewModel) aConsumerS28S1300000_37.l1).g.LJJIJ();
        boolean z = c1909650zgW.LIZIZ;
        DitoPage ditoPage = c1909650zgW.LIZ;
        if (ditoPage != null) {
            pageInfo = ditoPage.getPageInfo();
        } else {
            pageInfo = null;
        }
        C1910330zhc c1910330zhc = (C1910330zhc) ((LinkedHashMap) ((DitoViewModel) aConsumerS28S1300000_37.l1).p).get("body");
        if (c1910330zhc != null && (ditoNode = c1910330zhc.LIZ) != null) {
            iPageColumns = ditoNode.pageColumns();
        }
        c1915940zqfLJJIJ.setValue(new C1909660zgX(z, pageInfo, iPageColumns, listLIZ, (C1908380zeT) aConsumerS28S1300000_37.l2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AConsumerS28S1300000_37(DitoViewModel ditoViewModel, DitoViewModel ditoViewModel2, C1908380zeT c1908380zeT, Ref.ObjectRef<C1914690zoe> objectRef, String str) {
        this.$t = str;
        this.l1 = ditoViewModel;
        this.l2 = ditoViewModel2;
        this.l3 = c1908380zeT;
        this.s0 = objectRef;
    }
}
