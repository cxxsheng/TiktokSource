package X;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03iR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C960403iR {
    public final LifecycleOwner LIZ;
    public final Map<String, NextLiveData<Object>> LIZIZ;
    public final long LIZJ;

    public C960403iR(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.LIZ = lifecycleOwner;
        this.LIZIZ = new LinkedHashMap();
        this.LIZJ = System.nanoTime();
    }

    public static void LIZIZ(C960403iR c960403iR, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(key);
        sb.append(c960403iR.LIZJ);
        LiveData liveData = (LiveData) ((LinkedHashMap) c960403iR.LIZIZ).get(StringBuilderCache.release(sb));
        if (liveData != null) {
            liveData.postValue(null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZ(String key, Observer<Object> observer) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(observer, "observer");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(key);
        sb.append(this.LIZJ);
        String strRelease = StringBuilderCache.release(sb);
        LiveData nextLiveData = (LiveData) ((LinkedHashMap) this.LIZIZ).get(strRelease);
        if (nextLiveData == null) {
            nextLiveData = new NextLiveData();
            this.LIZIZ.put(strRelease, nextLiveData);
        }
        nextLiveData.observe(this.LIZ, observer);
    }
}
