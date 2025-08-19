package X;

import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.service.base.ResourceInfo;
import com.bytedance.ies.bullet.service.base.resourceloader.config.TaskConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pjq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public class C1527310pjq {
    public void afterReadTemplate(String url, byte[] lynxFile, IBulletLifeCycle listener) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(lynxFile, "lynxFile");
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    public void afterRender() {
    }

    public void beforeLoadTemplate() {
    }

    public void beforeLoadTemplateWithUrl(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
    }

    public void beforeReadTemplate() {
    }

    public void beforeRender() {
    }

    public void loadTemplateError(String url, Throwable th) {
        Intrinsics.checkNotNullParameter(url, "url");
    }

    public void loadTemplateError(Throwable th) {
    }

    public void loadTemplateReady(ResourceInfo resourceInfo) {
        Intrinsics.checkNotNullParameter(resourceInfo, "resourceInfo");
    }

    public TaskConfig provideTaskConfig() {
        return null;
    }
}
