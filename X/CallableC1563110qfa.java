package X;

import com.bytedance.lynx.hybrid.resource.config.TaskConfig;
import com.bytedance.lynx.hybrid.resource.model.ResourceInfo;
import java.util.concurrent.Callable;
import kotlin.Unit;
import org.json.JSONException;

/* renamed from: X.0qfa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class CallableC1563110qfa<V> implements Callable<Unit> {
    public final /* synthetic */ ResourceInfo a;
    public final /* synthetic */ TaskConfig b;
    public final /* synthetic */ String c;

    public CallableC1563110qfa(ResourceInfo resourceInfo, TaskConfig taskConfig, String str) {
        this.a = resourceInfo;
        this.b = taskConfig;
        this.c = str;
    }

    @Override // java.util.concurrent.Callable
    public final Unit call() throws JSONException {
        C1562340qeL.LIZJ(this.b, this.a, this.c, false);
        return Unit.INSTANCE;
    }
}
