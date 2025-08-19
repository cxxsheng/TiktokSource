package X;

import android.app.Activity;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.legoImp.inflate.BaseX2CParallelInflate;
import java.lang.ref.WeakReference;

/* renamed from: X.0WE8, reason: invalid class name */
/* loaded from: classes14.dex */
public class C0WE8 implements InterfaceC845070Wyk<View> {
    public final WeakReference<Activity> LIZ;
    public final int LIZIZ;
    public final /* synthetic */ BaseX2CParallelInflate LIZJ;

    @Override // X.InterfaceC845070Wyk
    public final View doWork() {
        Activity activity = this.LIZ.get();
        if (activity == null) {
            return null;
        }
        System.currentTimeMillis();
        View viewCreateView = this.LIZJ.createView(activity, this.LIZIZ);
        System.currentTimeMillis();
        return viewCreateView;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ViewWorker{");
        sb.append(Integer.toHexString(hashCode()));
        sb.append(", id=");
        sb.append(this.LIZIZ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C0WE8(BaseX2CParallelInflate baseX2CParallelInflate, Activity activity, int i) {
        this.LIZJ = baseX2CParallelInflate;
        this.LIZ = new WeakReference<>(activity);
        this.LIZIZ = i;
    }
}
