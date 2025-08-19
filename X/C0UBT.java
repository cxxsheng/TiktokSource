package X;

import android.text.TextUtils;
import com.bytedance.ies.nleimage.jni.ResourceType;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.tools.imagetemplate.utils.ImageTemplateUtils;
import com.ss.android.ugc.aweme.tools.imagetemplate.utils.ResourceManager;
import com.ss.ugc.android.davinciresource.jni.DAVResource;
import com.ss.ugc.android.davinciresource.jni.DAVResourceFetchCallback;
import java.io.File;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0UBT, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0UBT extends DAVResourceFetchCallback {
    public long LIZ = -1;
    public final /* synthetic */ AtomicBoolean LIZIZ;
    public final /* synthetic */ AtomicInteger LIZJ;
    public final /* synthetic */ Function1<Boolean, Unit> LIZLLL;
    public final /* synthetic */ ResourceManager LJ;
    public final /* synthetic */ C0UBP LJFF;

    @Override // com.ss.ugc.android.davinciresource.jni.DAVResourceFetchCallback
    public final void onError(int i) {
        this.LIZIZ.set(true);
        if (this.LIZJ.decrementAndGet() == 0) {
            this.LIZLLL.invoke(Boolean.valueOf(true ^ this.LIZIZ.get()));
        }
    }

    @Override // com.ss.ugc.android.davinciresource.jni.DAVResourceFetchCallback
    public final void onProgress(int i) {
        ImageTemplateUtils imageTemplateUtils = ImageTemplateUtils.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[downloadResources:onProgress] cost:");
        sb.append(System.currentTimeMillis() - this.LIZ);
        sb.append(" progress: ");
        sb.append(i);
        String strRelease = StringBuilderCache.release(sb);
        imageTemplateUtils.getClass();
        ImageTemplateUtils.LJI(strRelease);
    }

    @Override // com.ss.ugc.android.davinciresource.jni.DAVResourceFetchCallback
    public final void onSuccess(DAVResource dAVResource) {
        String resourceId;
        String resourceFile;
        long jCurrentTimeMillis = System.currentTimeMillis();
        ImageTemplateUtils imageTemplateUtils = ImageTemplateUtils.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[downloadResources:onSuccess] total cost:");
        sb.append(System.currentTimeMillis() - this.LIZ);
        sb.append(" resource:");
        if (dAVResource != null) {
            resourceId = dAVResource.getResourceId();
        } else {
            resourceId = null;
        }
        sb.append(resourceId);
        String strRelease = StringBuilderCache.release(sb);
        imageTemplateUtils.getClass();
        ImageTemplateUtils.LJI(strRelease);
        ConcurrentHashMap<String, String> concurrentHashMapLIZLLL = this.LJ.LIZLLL();
        String str = this.LJFF.LIZJ.LIZJ;
        if (dAVResource == null || (resourceFile = dAVResource.getResourceFile()) == null) {
            resourceFile = "";
        }
        concurrentHashMapLIZLLL.put(str, resourceFile);
        if (this.LJFF.LIZJ.LIZ == ResourceType.kResourceTypeFont && dAVResource != null) {
            ResourceManager resourceManager = this.LJ;
            String resourceFile2 = dAVResource.getResourceFile();
            resourceManager.getClass();
            String strLIZJ = ResourceManager.LIZJ(resourceFile2);
            if (!TextUtils.isEmpty(strLIZJ)) {
                this.LJ.LIZLLL().put(this.LJFF.LIZJ.LIZJ, new File(dAVResource.getResourceFile(), strLIZJ).getAbsolutePath());
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[downloadResource:findFontPath] find font path cost:");
            sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
            ImageTemplateUtils.LJI(StringBuilderCache.release(sb2));
        }
        if (this.LIZJ.decrementAndGet() == 0) {
            this.LIZLLL.invoke(Boolean.valueOf(!this.LIZIZ.get()));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0UBT(AtomicBoolean atomicBoolean, AtomicInteger atomicInteger, Function1<? super Boolean, Unit> function1, ResourceManager resourceManager, C0UBP c0ubp) {
        this.LIZIZ = atomicBoolean;
        this.LIZJ = atomicInteger;
        this.LIZLLL = function1;
        this.LJ = resourceManager;
        this.LJFF = c0ubp;
    }
}
