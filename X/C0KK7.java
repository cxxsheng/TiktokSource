package X;

import android.content.Intent;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.common.Callback;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.ugc.aweme.EditorComposer;
import com.ss.ugc.aweme.EditorInstance;
import com.ss.ugc.aweme.EditorResource;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KK7, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KK7 {
    public volatile boolean LIZ;
    public Intent LIZIZ;
    public Creation LIZJ;
    public Callback LIZLLL;
    public Callback LJ;
    public String LJFF;
    public long LJI;

    public C0KK7() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0KK7)) {
            return false;
        }
        C0KK7 c0kk7 = (C0KK7) obj;
        return this.LIZ == c0kk7.LIZ && Intrinsics.areEqual(this.LIZIZ, c0kk7.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0kk7.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0kk7.LIZLLL) && Intrinsics.areEqual(this.LJ, c0kk7.LJ) && Intrinsics.areEqual(this.LJFF, c0kk7.LJFF) && this.LJI == c0kk7.LJI;
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        Intent intent = this.LIZIZ;
        int iHashCode = (i + (intent == null ? 0 : intent.hashCode())) * 31;
        Creation creation = this.LIZJ;
        int iHashCode2 = (iHashCode + (creation == null ? 0 : creation.hashCode())) * 31;
        Callback callback = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (callback == null ? 0 : callback.hashCode())) * 31;
        Callback callback2 = this.LJ;
        int iHashCode4 = (iHashCode3 + (callback2 == null ? 0 : callback2.hashCode())) * 31;
        String str = this.LJFF;
        int iHashCode5 = (iHashCode4 + (str != null ? str.hashCode() : 0)) * 31;
        long j = this.LJI;
        return iHashCode5 + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ParseCache(isPreloading=");
        sb.append(this.LIZ);
        sb.append(", intentCache=");
        sb.append(this.LIZIZ);
        sb.append(", creationCache=");
        sb.append(this.LIZJ);
        sb.append(", preloadCallback=");
        sb.append(this.LIZLLL);
        sb.append(", loadCallback=");
        sb.append(this.LJ);
        sb.append(", coverPath=");
        sb.append(this.LJFF);
        sb.append(", preloadTimeStamp=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        EditorComposer infiniEditor;
        List<EditorInstance> instances;
        String cacheKey;
        Creation creation = this.LIZJ;
        if (creation != null && (infiniEditor = creation.getInfiniEditor()) != null && (instances = infiniEditor.getInstances()) != null) {
            Iterator<T> it = instances.iterator();
            while (it.hasNext()) {
                EditorResource resource = ((EditorInstance) it.next()).getResource();
                String localPath = null;
                if (resource != null && (cacheKey = resource.getCacheKey()) != null) {
                    localPath = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).downloadVideoService().getLocalPath(cacheKey);
                }
                if (localPath == null || localPath.length() == 0) {
                    return false;
                }
            }
        }
        return true;
    }

    public C0KK7(int i) {
        this.LIZ = false;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = 0L;
    }
}
