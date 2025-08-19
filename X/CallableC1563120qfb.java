package X;

import com.bytedance.lynx.hybrid.resource.config.TaskConfig;
import com.bytedance.lynx.hybrid.resource.model.ResourceInfo;
import java.util.concurrent.Callable;
import kotlin.Unit;
import org.json.JSONException;

/* renamed from: X.0qfb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class CallableC1563120qfb<V> implements Callable<Unit> {
    public final /* synthetic */ ResourceInfo a;
    public final /* synthetic */ TaskConfig b;

    public CallableC1563120qfb(ResourceInfo resourceInfo, TaskConfig taskConfig) {
        this.a = resourceInfo;
        this.b = taskConfig;
    }

    @Override // java.util.concurrent.Callable
    public final Unit call() throws JSONException {
        C1562340qeL.LIZJ(this.b, this.a, null, true);
        return Unit.INSTANCE;
    }
}
