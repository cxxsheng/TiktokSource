package X;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zoJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1914480zoJ extends C1910210zhQ {
    public final Map<Integer, List<AbstractC1910230zhS>> d;
    public final C1894850zIe e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1914480zoJ(DitoViewModel viewModel) {
        super(viewModel, false);
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.d = Collections.synchronizedMap(new LinkedHashMap());
        this.e = new C1894850zIe();
    }

    @Override // X.C1910210zhQ, androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* bridge */ /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return onCreateViewHolder(i, viewGroup);
    }

    @Override // X.C1910210zhQ
    /* renamed from: LLLLJI */
    public final AbstractC1910230zhS onCreateViewHolder(int i, ViewGroup parent) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(parent, "parent");
        int i2 = C220300mM.LIZ;
        if (C220300mM.LIZ != 0) {
            Object obj = null;
            try {
                List<AbstractC1910230zhS> list = this.d.get(Integer.valueOf(i));
                if (list != null) {
                    objCreateFailure = (AbstractC1910230zhS) CollectionsKt__MutableCollectionsKt.removeFirstOrNull(list);
                } else {
                    objCreateFailure = null;
                }
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.u.ada.ugc3", "ocvhol", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (!Result.m1872isFailureimpl(objCreateFailure)) {
                obj = objCreateFailure;
            }
            AbstractC1910230zhS abstractC1910230zhS = (AbstractC1910230zhS) obj;
            if (abstractC1910230zhS == null) {
                return super.onCreateViewHolder(i, parent);
            }
            return abstractC1910230zhS;
        }
        return super.onCreateViewHolder(i, parent);
    }

    public final void LLLLL(final RecyclerView parent, final int i, final int i2) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        int i3 = C220300mM.LIZ;
        if (i3 == 1) {
            LLLLLIL(parent, i, i2);
        } else {
            if (i3 != 2) {
                return;
            }
            Task.callInBackground(new Callable() { // from class: X.0zoL
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    this.a.LLLLLIL(parent, i, i2);
                    return Unit.INSTANCE;
                }
            }, this.e.LIZ());
        }
    }

    public final void LLLLLIL(ViewGroup viewGroup, int i, int i2) {
        try {
            if (this.d.containsKey(Integer.valueOf(i))) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            for (int i3 = 0; i3 < i2; i3++) {
                arrayList.add(super.onCreateViewHolder(i, viewGroup));
            }
            Map<Integer, List<AbstractC1910230zhS>> vhPool = this.d;
            Intrinsics.checkNotNullExpressionValue(vhPool, "vhPool");
            vhPool.put(Integer.valueOf(i), arrayList);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.u.ada.ugc3", "inncavhol", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
