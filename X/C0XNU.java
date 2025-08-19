package X;

import android.app.Application;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.replay.business.viewinfo.model.CustomLogDetailInfo;
import com.bytedance.android.replay.business.viewinfo.model.CustomStateDetailInfo;
import com.bytedance.android.replay.interfaces.ReplayInfoCollectorResult;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XNU, reason: invalid class name */
/* loaded from: classes14.dex */
public abstract class C0XNU {
    public final C662820PsT<ReplayInfoCollectorResult> LIZ = new C662820PsT<>(5);
    public boolean LIZIZ;

    public boolean LIZ(C0XNY param) {
        Intrinsics.checkNotNullParameter(param, "param");
        return true;
    }

    public void LJ(C0XNY param) {
        Intrinsics.checkNotNullParameter(param, "param");
    }

    public abstract String LJFF();

    public abstract List<CustomLogDetailInfo> LJI();

    public abstract boolean LJII();

    public abstract List<CustomStateDetailInfo> LJIIIIZZ();

    public void LJIIIZ(C0XNY param) {
        Intrinsics.checkNotNullParameter(param, "param");
    }

    public boolean LJIIJJI(C0XNV param) {
        Intrinsics.checkNotNullParameter(param, "param");
        return true;
    }

    public boolean LJIIL(C0XNY param) {
        Intrinsics.checkNotNullParameter(param, "param");
        return true;
    }

    public boolean LIZIZ() {
        if (this.LIZIZ && !C437320Gyd.LIZ()) {
            return true;
        }
        return false;
    }

    public final String LIZLLL(C0XNV param) {
        Intrinsics.checkNotNullParameter(param, "param");
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(C0XNW.LIZ(this.LIZ.LIZJ()));
        this.LIZ.LIZIZ();
        String string = stringBuffer.toString();
        Intrinsics.checkNotNullExpressionValue(string, "result.toString()");
        return string;
    }

    public final boolean LJIIJ(C0XNV param) {
        Intrinsics.checkNotNullParameter(param, "param");
        if (this.LIZIZ) {
            this.LIZIZ = false;
            LJIIIZ(new C0XNY(param.LIZ, false, param.LIZIZ, param.LIZLLL, null, 16));
        }
        return LJIIJJI(param);
    }

    public final void LIZJ(C0XNY param) {
        List<CustomStateDetailInfo> listLJIIIIZZ;
        List arrayList;
        List arrayList2;
        Intrinsics.checkNotNullParameter(param, "param");
        long jCurrentTimeMillis = System.currentTimeMillis();
        List<CustomLogDetailInfo> list = null;
        if (LJIIL(param)) {
            listLJIIIIZZ = LJIIIIZZ();
        } else {
            listLJIIIIZZ = null;
        }
        Application application = ReplayContext.LIZ;
        Function3<? super Integer, ? super String, ? super String, Unit> function3 = ReplayContext.LIZLLL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("collectInfo stateInfo cost ");
        sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
        function3.invoke(4, "ReplayAndroid", StringBuilderCache.release(sb));
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        List<CustomLogDetailInfo> listLJI = LJI();
        boolean zLIZ = LIZ(param);
        if (param.LIZIZ) {
            if (!this.LIZIZ) {
                LJ(param);
                this.LIZIZ = true;
            }
        } else if (this.LIZIZ) {
            this.LIZIZ = false;
            LJIIIZ(param);
        }
        if (zLIZ) {
            list = listLJI;
        }
        Function3<? super Integer, ? super String, ? super String, Unit> function32 = ReplayContext.LIZLLL;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("collectInfo logInfo cost ");
        sb2.append(System.currentTimeMillis() - jCurrentTimeMillis2);
        function32.invoke(4, "ReplayAndroid", StringBuilderCache.release(sb2));
        if ((listLJIIIIZZ == null || listLJIIIIZZ.isEmpty()) && (list == null || list.isEmpty())) {
            return;
        }
        C662820PsT<ReplayInfoCollectorResult> c662820PsT = this.LIZ;
        if (listLJIIIIZZ == null || (arrayList = CollectionsKt___CollectionsKt.toMutableList((Collection) listLJIIIIZZ)) == null) {
            arrayList = new ArrayList();
        }
        if (list == null || (arrayList2 = CollectionsKt___CollectionsKt.toMutableList((Collection) list)) == null) {
            arrayList2 = new ArrayList();
        }
        c662820PsT.LIZ(new ReplayInfoCollectorResult(arrayList, arrayList2, System.currentTimeMillis(), param.LIZ));
    }
}
