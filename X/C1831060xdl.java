package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.sandbox.data.DevelopApp;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xdl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1831060xdl {
    public final String LIZ;
    public final String LIZIZ;
    public final List<DevelopApp> LIZJ;

    public final List<DevelopApp> LIZ() {
        List<DevelopApp> list = this.LIZJ;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!((DevelopApp) obj).getIsSandbox()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final List<DevelopApp> LIZIZ() {
        List<DevelopApp> list = this.LIZJ;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((DevelopApp) obj).getIsSandbox()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DevelopBindInfo{uid='");
        sb.append(this.LIZ);
        sb.append("', did='");
        sb.append(this.LIZIZ);
        sb.append("', bindDebugAppList=");
        sb.append(LIZ());
        sb.append(", bindSandboxAppList=");
        sb.append(LIZIZ());
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1831060xdl(String uid, String did, List<? extends DevelopApp> bindDevelopAppList) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(did, "did");
        Intrinsics.checkNotNullParameter(bindDevelopAppList, "bindDevelopAppList");
        this.LIZ = uid;
        this.LIZIZ = did;
        this.LIZJ = bindDevelopAppList;
    }
}
