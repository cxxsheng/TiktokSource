package Y;

import X.C1908380zeT;
import X.C1908520zeh;
import X.C1909650zgW;
import X.C1912220zkf;
import X.C1914690zoe;
import X.C1916390zrO;
import android.util.Log;
import com.bytedance.locallife.dito.Dito;
import com.bytedance.locallife.dito.core.page.PageStage;
import com.bytedance.locallife.dito.core.viewmodel.DitoViewModel;
import com.bytedance.locallife.dito.data.DitoNode;
import com.bytedance.locallife.dito.data.DitoPage;
import com.bytedance.locallife.dito.log.error.API_REQUEST_ERROR;
import com.bytedance.locallife.dito.log.error.DATA_PARSE_ERROR;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.functions.Consumer;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.KotlinNothingValueException;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS562S0200000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes32.dex */
public class AConsumerS146S0300000_37 implements Consumer {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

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
            case 4:
                accept$4(this, obj);
                break;
            case 5:
                accept$5(this, obj);
                break;
            case 6:
                accept$6(this, obj);
                break;
            case 7:
                accept$7(this, obj);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void accept$2(AConsumerS146S0300000_37 aConsumerS146S0300000_37, Object obj) {
        ((DitoViewModel) aConsumerS146S0300000_37.l0).g.LJJIJIIJI().setValue(new C1908520zeh("DATA_PARSE_SUCCESS", ((C1909650zgW) obj).LIZ, null, (C1908380zeT) aConsumerS146S0300000_37.l1, (C1914690zoe) ((Ref.ObjectRef) aConsumerS146S0300000_37.l2).element, 4));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void accept$6(AConsumerS146S0300000_37 aConsumerS146S0300000_37, Object obj) {
        ((DitoViewModel) aConsumerS146S0300000_37.l0).g.LJJIJIIJI().setValue(new C1908520zeh("DATA_PARSE_SUCCESS", ((C1909650zgW) obj).LIZ, null, (C1908380zeT) aConsumerS146S0300000_37.l1, (C1914690zoe) ((Ref.ObjectRef) aConsumerS146S0300000_37.l2).element, 4));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void accept$7(AConsumerS146S0300000_37 aConsumerS146S0300000_37, Object obj) {
        Throwable th = (Throwable) obj;
        C1912220zkf.LJIIJ((DitoViewModel) aConsumerS146S0300000_37.l0, DATA_PARSE_ERROR.LIZ, Log.getStackTraceString(th), new LinkedHashMap(), th, null);
        ((DitoViewModel) aConsumerS146S0300000_37.l0).g.LJJIJIIJI().setValue(new C1908520zeh("DATA_PARSE_ERROR", null, th, (C1908380zeT) aConsumerS146S0300000_37.l1, (C1914690zoe) ((Ref.ObjectRef) aConsumerS146S0300000_37.l2).element, 2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void accept$1(AConsumerS146S0300000_37 aConsumerS146S0300000_37, Object obj) {
        Throwable th = (Throwable) obj;
        ((DitoViewModel) aConsumerS146S0300000_37.l0).w = true;
        C1912220zkf.LJIIJ((DitoViewModel) aConsumerS146S0300000_37.l0, API_REQUEST_ERROR.LIZ, Log.getStackTraceString(th), new LinkedHashMap(), th, null);
        ((DitoViewModel) aConsumerS146S0300000_37.l0).g.LJJIJIIJI().setValue(new C1908520zeh("API_REQUEST_ERROR", null, th, (C1908380zeT) aConsumerS146S0300000_37.l1, (C1914690zoe) ((Ref.ObjectRef) aConsumerS146S0300000_37.l2).element, 2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void accept$3(AConsumerS146S0300000_37 aConsumerS146S0300000_37, Object obj) {
        Throwable th = (Throwable) obj;
        C1916390zrO c1916390zrO = C1916390zrO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("发生错误(doOnError)：");
        sb.append(th.getMessage());
        c1916390zrO.d("DitoChunkFrontExp", StringBuilderCache.release(sb));
        C1912220zkf.LJIIJ((DitoViewModel) aConsumerS146S0300000_37.l0, DATA_PARSE_ERROR.LIZ, Log.getStackTraceString(th), new LinkedHashMap(), th, null);
        ((DitoViewModel) aConsumerS146S0300000_37.l0).g.LJJIJIIJI().setValue(new C1908520zeh("DATA_PARSE_ERROR", null, th, (C1908380zeT) aConsumerS146S0300000_37.l1, (C1914690zoe) ((Ref.ObjectRef) aConsumerS146S0300000_37.l2).element, 2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void accept$5(AConsumerS146S0300000_37 aConsumerS146S0300000_37, Object obj) {
        Throwable th = (Throwable) obj;
        ((DitoViewModel) aConsumerS146S0300000_37.l0).w = true;
        C1912220zkf.LJIIJ((DitoViewModel) aConsumerS146S0300000_37.l0, API_REQUEST_ERROR.LIZ, Log.getStackTraceString(th), new LinkedHashMap(), th, null);
        ((DitoViewModel) aConsumerS146S0300000_37.l0).g.LJJIJIIJI().setValue(new C1908520zeh("API_REQUEST_ERROR", null, th, (C1908380zeT) aConsumerS146S0300000_37.l1, (C1914690zoe) ((Ref.ObjectRef) aConsumerS146S0300000_37.l2).element, 2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1, types: [T, X.0zoe] */
    public static final void accept$4(AConsumerS146S0300000_37 aConsumerS146S0300000_37, Object obj) {
        DitoPage ditoPage;
        ?? r10 = (C1914690zoe) obj;
        ((DitoViewModel) aConsumerS146S0300000_37.l0).w = true;
        ((Ref.ObjectRef) aConsumerS146S0300000_37.l1).element = r10;
        if (r10 != 0 && (ditoPage = r10.LIZ) != null && ditoPage.hasRoot()) {
            ((DitoViewModel) aConsumerS146S0300000_37.l0).LJIL(r10);
        }
        DitoViewModel ditoViewModel = (DitoViewModel) aConsumerS146S0300000_37.l0;
        PageStage pageStage = PageStage.PARSE;
        ditoViewModel.getClass();
        Intrinsics.checkNotNullParameter(pageStage, "<set-?>");
        ditoViewModel.G = pageStage;
        ALambdaS562S0200000_37 aLambdaS562S0200000_37 = new ALambdaS562S0200000_37((DitoViewModel) aConsumerS146S0300000_37.l0, (C1914690zoe) r10, 76);
        if (r10 != 0) {
            DitoViewModel ditoViewModel2 = (DitoViewModel) aConsumerS146S0300000_37.l0;
            C1908380zeT c1908380zeT = (C1908380zeT) aConsumerS146S0300000_37.l2;
            Ref.ObjectRef objectRef = (Ref.ObjectRef) aConsumerS146S0300000_37.l1;
            ditoViewModel2.F.putAll(r10.LIZIZ);
            DitoPage ditoPage2 = r10.LIZ;
            if (ditoPage2 != null) {
                ditoViewModel2.g.LJJIJIIJI().setValue(new C1908520zeh("API_REQUEST_SUCCESS", ditoPage2, null, c1908380zeT, (C1914690zoe) objectRef.element, 4));
                if (Unit.INSTANCE != null) {
                    return;
                }
            }
            aLambdaS562S0200000_37.invoke();
            throw new KotlinNothingValueException();
        }
        aLambdaS562S0200000_37.invoke();
        throw new KotlinNothingValueException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v1, types: [T, X.0zoe] */
    public static final void accept$0(AConsumerS146S0300000_37 aConsumerS146S0300000_37, Object obj) {
        boolean z;
        Integer numValueOf;
        Integer numValueOf2;
        List<String> list;
        Map<String, DitoNode> nodes;
        List<String> list2;
        DitoPage ditoPage;
        ?? r14 = (C1914690zoe) obj;
        ((DitoViewModel) aConsumerS146S0300000_37.l0).w = true;
        ((Ref.ObjectRef) aConsumerS146S0300000_37.l1).element = r14;
        if (r14 != 0 && (ditoPage = r14.LIZ) != null && ditoPage.hasRoot()) {
            ((DitoViewModel) aConsumerS146S0300000_37.l0).LJIL(r14);
        }
        DitoViewModel ditoViewModel = (DitoViewModel) aConsumerS146S0300000_37.l0;
        PageStage pageStage = PageStage.PARSE;
        ditoViewModel.getClass();
        Intrinsics.checkNotNullParameter(pageStage, "<set-?>");
        ditoViewModel.G = pageStage;
        ALambdaS562S0200000_37 aLambdaS562S0200000_37 = new ALambdaS562S0200000_37((DitoViewModel) aConsumerS146S0300000_37.l0, (C1914690zoe) r14, 75);
        if (r14 != 0) {
            DitoViewModel ditoViewModel2 = (DitoViewModel) aConsumerS146S0300000_37.l0;
            C1908380zeT c1908380zeT = (C1908380zeT) aConsumerS146S0300000_37.l2;
            Ref.ObjectRef objectRef = (Ref.ObjectRef) aConsumerS146S0300000_37.l1;
            ditoViewModel2.F.putAll(r14.LIZIZ);
            DitoPage ditoPage2 = r14.LIZ;
            Integer numValueOf3 = null;
            if (ditoPage2 != null) {
                if (ditoViewModel2.v) {
                    Map<String, List<String>> layout = ditoPage2.getLayout();
                    if (layout != null && !layout.isEmpty()) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (z || (nodes = ditoPage2.getNodes()) == null || nodes.isEmpty() || ((list2 = ditoPage2.getLayout().get("root")) != null && list2.isEmpty())) {
                        ditoViewModel2.y = ditoPage2;
                        Dito dito = Dito.LIZ;
                        ditoViewModel2.F.putAll(r14.LIZIZ);
                        ditoViewModel2.v = false;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("dito request return ditopage invalid, layout: ");
                        Map<String, List<String>> layout2 = ditoPage2.getLayout();
                        if (layout2 != null) {
                            numValueOf = Integer.valueOf(layout2.size());
                        } else {
                            numValueOf = null;
                        }
                        sb.append(numValueOf);
                        sb.append(", nodes: ");
                        Map<String, DitoNode> nodes2 = ditoPage2.getNodes();
                        if (nodes2 != null) {
                            numValueOf2 = Integer.valueOf(nodes2.size());
                        } else {
                            numValueOf2 = null;
                        }
                        sb.append(numValueOf2);
                        sb.append(", root: ");
                        Map<String, List<String>> layout3 = ditoPage2.getLayout();
                        if (layout3 != null && (list = layout3.get("root")) != null) {
                            numValueOf3 = Integer.valueOf(list.size());
                        }
                        sb.append(numValueOf3);
                        throw new IllegalArgumentException(StringBuilderCache.release(sb));
                    }
                }
                ditoViewModel2.g.LJJIJIIJI().setValue(new C1908520zeh("API_REQUEST_SUCCESS", ditoPage2, null, c1908380zeT, (C1914690zoe) objectRef.element, 4));
                if (Unit.INSTANCE != null) {
                    ((DitoViewModel) aConsumerS146S0300000_37.l0).v = false;
                    return;
                }
            }
            aLambdaS562S0200000_37.invoke();
            throw new KotlinNothingValueException();
        }
        aLambdaS562S0200000_37.invoke();
        throw new KotlinNothingValueException();
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public AConsumerS146S0300000_37(com.bytedance.locallife.dito.core.viewmodel.DitoViewModel r2, X.C1908380zeT r3, kotlin.jvm.internal.Ref.ObjectRef r4, int r5) {
        /*
            r1 = this;
            r1.$t = r5
            switch(r5) {
                case 0: goto L10;
                case 1: goto L5;
                case 2: goto L5;
                case 3: goto L5;
                case 4: goto L10;
                default: goto L5;
            }
        L5:
            r0 = r1
            r0.l0 = r2
            r0.l1 = r3
            r0.l2 = r4
        Lc:
            r0.<init>()
            return
        L10:
            r0 = r1
            r0.l0 = r2
            r0.l1 = r4
            r0.l2 = r3
            goto Lc
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AConsumerS146S0300000_37.<init>(com.bytedance.locallife.dito.core.viewmodel.DitoViewModel, X.0zeT, kotlin.jvm.internal.Ref$ObjectRef, int):void");
    }
}
