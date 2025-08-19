package X;

import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.IMError;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.group.datasource.NetCircleGroupDataDataSource;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0yH7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1855460yH7 implements IRequestListener<Boolean> {
    public final /* synthetic */ int a;
    public final /* synthetic */ List<String> b;
    public final /* synthetic */ Function0<Unit> c;

    @Override // com.bytedance.im.core.client.callback.IRequestListener
    public final void onFailure(IMError iMError) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("makeSureHasGroupConvInDB onFailure, source: ");
        sb.append(this.a);
        sb.append(", error: ");
        sb.append(iMError);
        C1855560yHH.LIZ(StringBuilderCache.release(sb));
        NetCircleGroupDataDataSource.LIZ.getClass();
        int i = NetCircleGroupDataDataSource.LIZLLL + 1;
        NetCircleGroupDataDataSource.LIZLLL = i;
        if (i < C1855610yHM.LJIIJ) {
            NetCircleGroupDataDataSource.LIZIZ(this.a, this.b, this.c);
        }
    }

    @Override // com.bytedance.im.core.client.callback.IRequestListener
    public final void onSuccess(Boolean bool) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("makeSureHasGroupConvInDB onSuccess, source: ");
        sb.append(this.a);
        sb.append(", list: ");
        sb.append(C1855560yHH.LJI(this.b));
        C1855560yHH.LIZ(StringBuilderCache.release(sb));
        Function0<Unit> function0 = this.c;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public C1855460yH7(int i, List<String> list, Function0<Unit> function0) {
        this.a = i;
        this.b = list;
        this.c = function0;
    }
}
