package Y;

import X.C1908380zeT;
import X.C1908520zeh;
import X.C1908940zfN;
import X.C1909650zgW;
import X.C1914690zoe;
import X.C1916390zrO;
import android.text.TextUtils;
import com.bytedance.locallife.dito.Dito;
import com.bytedance.locallife.dito.core.viewmodel.DitoViewModel;
import com.bytedance.locallife.dito.data.DitoPage;
import com.bytedance.locallife.dito.data.DitoPageInfo;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.functions.Function;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes32.dex */
public class AFunctionS222S0300000_37 implements Function {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // io.reactivex.functions.Function
    public final Object apply(Object obj) {
        switch (this.$t) {
            case 0:
                return apply$0(this, obj);
            case 1:
                return apply$1(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object apply$0(AFunctionS222S0300000_37 aFunctionS222S0300000_37, Object obj) {
        Object obj2;
        Map<String, Object> data;
        DitoPage dynamicNode = (DitoPage) obj;
        Intrinsics.checkNotNullParameter(dynamicNode, "dynamicNode");
        ((DitoViewModel) aFunctionS222S0300000_37.l0).y = dynamicNode;
        Dito dito = Dito.LIZ;
        C1916390zrO c1916390zrO = C1916390zrO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("执行中 ");
        DitoPageInfo pageInfo = dynamicNode.getPageInfo();
        if (pageInfo != null && (data = pageInfo.getData()) != null) {
            obj2 = data.get("chunk_name");
        } else {
            obj2 = null;
        }
        sb.append(obj2);
        c1916390zrO.d("DitoChunkFrontExp", StringBuilderCache.release(sb));
        ArrayList arrayList = new ArrayList();
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) ((LinkedHashMap) ((DitoViewModel) aFunctionS222S0300000_37.l0).q).get("body");
        if (copyOnWriteArrayList != null) {
            arrayList.addAll(copyOnWriteArrayList);
        }
        ((DitoViewModel) aFunctionS222S0300000_37.l0).g.LJIL().setValue(new C1908940zfN());
        DitoViewModel ditoViewModel = (DitoViewModel) aFunctionS222S0300000_37.l0;
        C1909650zgW c1909650zgWLIZIZ = ditoViewModel.j.LIZIZ(dynamicNode, ditoViewModel.p, ditoViewModel.q);
        DitoViewModel ditoViewModel2 = (DitoViewModel) aFunctionS222S0300000_37.l0;
        C1908380zeT c1908380zeT = (C1908380zeT) aFunctionS222S0300000_37.l1;
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aFunctionS222S0300000_37.l2;
        ditoViewModel2.LJ();
        ditoViewModel2.g.LJIL().setValue(new C1908940zfN(null, null, false));
        if (dynamicNode.hasRoot()) {
            ditoViewModel2.g.LJJIJIIJI().setValue(new C1908520zeh("DATA_REFRESH", dynamicNode, null, c1908380zeT, (C1914690zoe) objectRef.element, 4));
        } else {
            ditoViewModel2.g.LJJIJIIJI().setValue(new C1908520zeh("DATA_UPDATE", dynamicNode, null, c1908380zeT, (C1914690zoe) objectRef.element, 4));
        }
        c1909650zgWLIZIZ.LIZLLL = arrayList;
        return c1909650zgWLIZIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object apply$1(AFunctionS222S0300000_37 aFunctionS222S0300000_37, Object obj) {
        String sessionType;
        DitoPageInfo pageInfo;
        String pageKey;
        DitoPage dynamicNode = (DitoPage) obj;
        Intrinsics.checkNotNullParameter(dynamicNode, "dynamicNode");
        ((DitoViewModel) aFunctionS222S0300000_37.l0).y = dynamicNode;
        Dito dito = Dito.LIZ;
        DitoPageInfo pageInfo2 = dynamicNode.getPageInfo();
        if (pageInfo2 != null && (pageKey = pageInfo2.getPageKey()) != null) {
            DitoViewModel ditoViewModel = (DitoViewModel) aFunctionS222S0300000_37.l0;
            ditoViewModel.getClass();
            ditoViewModel.e = pageKey;
        }
        DitoPageInfo pageInfo3 = dynamicNode.getPageInfo();
        if (pageInfo3 != null) {
            sessionType = pageInfo3.getSessionType();
        } else {
            sessionType = null;
        }
        if (!TextUtils.isEmpty(sessionType) && (pageInfo = dynamicNode.getPageInfo()) != null) {
            pageInfo.getSessionType();
        }
        ArrayList arrayList = new ArrayList();
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) ((LinkedHashMap) ((DitoViewModel) aFunctionS222S0300000_37.l0).q).get("body");
        if (copyOnWriteArrayList != null) {
            arrayList.addAll(copyOnWriteArrayList);
        }
        ((DitoViewModel) aFunctionS222S0300000_37.l0).g.LJIL().setValue(new C1908940zfN());
        DitoViewModel ditoViewModel2 = (DitoViewModel) aFunctionS222S0300000_37.l0;
        C1909650zgW c1909650zgWLIZIZ = ditoViewModel2.j.LIZIZ(dynamicNode, ditoViewModel2.p, ditoViewModel2.q);
        DitoViewModel ditoViewModel3 = (DitoViewModel) aFunctionS222S0300000_37.l0;
        C1908380zeT c1908380zeT = (C1908380zeT) aFunctionS222S0300000_37.l1;
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aFunctionS222S0300000_37.l2;
        ditoViewModel3.LJ();
        ditoViewModel3.g.LJIL().setValue(new C1908940zfN(null, null, false));
        if (dynamicNode.hasRoot()) {
            ditoViewModel3.g.LJJIJIIJI().setValue(new C1908520zeh("DATA_REFRESH", dynamicNode, null, c1908380zeT, (C1914690zoe) objectRef.element, 4));
        } else {
            ditoViewModel3.g.LJJIJIIJI().setValue(new C1908520zeh("DATA_UPDATE", dynamicNode, null, c1908380zeT, (C1914690zoe) objectRef.element, 4));
        }
        c1909650zgWLIZIZ.LIZLLL = arrayList;
        return c1909650zgWLIZIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AFunctionS222S0300000_37(DitoViewModel ditoViewModel, DitoViewModel ditoViewModel2, C1908380zeT c1908380zeT, Ref.ObjectRef<C1914690zoe> objectRef) {
        this.$t = objectRef;
        this.l0 = ditoViewModel;
        this.l1 = ditoViewModel2;
        this.l2 = c1908380zeT;
    }
}
