package X;

import com.bytedance.lynx.hybrid.resource.config.IHybridResourceLoader;
import com.bytedance.lynx.hybrid.resource.config.TaskConfig;
import com.bytedance.lynx.hybrid.resource.model.ResourceInfo;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0qfH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public abstract class AbstractC1562920qfH extends IHybridResourceLoader {
    public abstract void LIZ(ResourceInfo resourceInfo, C1562040qdr c1562040qdr, Function1<? super ResourceInfo, Unit> function1, Function1<? super Throwable, Unit> function12);

    public abstract ResourceInfo LIZIZ(ResourceInfo resourceInfo, C1562040qdr c1562040qdr);

    @Override // com.bytedance.lynx.hybrid.resource.config.IHybridResourceLoader
    public void cancelLoad() {
    }

    @Override // com.bytedance.lynx.hybrid.resource.config.IHybridResourceLoader
    public final ResourceInfo loadSync(ResourceInfo resourceInfo, TaskConfig taskConfig) {
        C1562040qdr c1562040qdr;
        if (taskConfig instanceof C1562040qdr) {
            c1562040qdr = (C1562040qdr) taskConfig;
        } else {
            C1562040qdr c1562040qdr2 = new C1562040qdr(taskConfig.getAccessKey());
            c1562040qdr2.LIZ(taskConfig);
            c1562040qdr = c1562040qdr2;
        }
        return LIZIZ(resourceInfo, c1562040qdr);
    }

    @Override // com.bytedance.lynx.hybrid.resource.config.IHybridResourceLoader
    public final void loadAsync(ResourceInfo resourceInfo, TaskConfig taskConfig, Function1<? super ResourceInfo, Unit> function1, Function1<? super Throwable, Unit> function12) {
        C1562040qdr c1562040qdr;
        if (taskConfig instanceof C1562040qdr) {
            c1562040qdr = (C1562040qdr) taskConfig;
        } else {
            C1562040qdr c1562040qdr2 = new C1562040qdr(taskConfig.getAccessKey());
            c1562040qdr2.LIZ(taskConfig);
            c1562040qdr = c1562040qdr2;
        }
        LIZ(resourceInfo, c1562040qdr, function1, function12);
    }
}
