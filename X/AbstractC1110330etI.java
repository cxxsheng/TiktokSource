package X;

import com.bytedance.android.ug.legacy.api.desktopguide.DesktopRequestData;
import com.bytedance.android.ug.legacy.api.desktopguide.SceneStrategyData;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0etI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public abstract class AbstractC1110330etI {
    public final String LIZ;
    public final String LIZIZ;
    public final ConcurrentHashMap<String, AbstractC1110360etL<?>> LIZJ;
    public final ConcurrentHashMap<String, AbstractC1110410etQ<?>> LIZLLL;

    public abstract InterfaceC1110450etU LIZ();

    public abstract Object LIZIZ(DesktopRequestData desktopRequestData, Continuation<? super SceneStrategyData> continuation);

    public AbstractC1110330etI(String sceneName) {
        Intrinsics.checkNotNullParameter(sceneName, "sceneName");
        this.LIZ = sceneName;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DesktopSceneStrategy_");
        sb.append(getClass().getSimpleName());
        this.LIZIZ = StringBuilderCache.release(sb);
        this.LIZJ = new ConcurrentHashMap<>();
        this.LIZLLL = new ConcurrentHashMap<>();
    }
}
