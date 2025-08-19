package X;

import com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive;
import com.bytedance.gamecp.cloudgame_impl.helper.CloudGameFloatViewHelper;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UXV, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UXV implements IXPlayApiForLive.DependCallBack {
    public final /* synthetic */ CloudGameFloatViewHelper LIZ;
    public final /* synthetic */ Function1<Boolean, Unit> LIZIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C0UXV(CloudGameFloatViewHelper cloudGameFloatViewHelper, Function1<? super Boolean, Unit> function1) {
        this.LIZ = cloudGameFloatViewHelper;
        this.LIZIZ = function1;
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.DependCallBack
    public final void onResult(int i, String str, Map<String, String> map) {
        String str2 = null;
        if (i == 0) {
            if (map != null) {
                str2 = map.get("isCollected");
            }
            boolean zAreEqual = Intrinsics.areEqual(str2, "true");
            String str3 = this.LIZ.d;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("get Collect Status: ");
            sb.append(zAreEqual);
            C197347123a.LIZLLL(str3, StringBuilderCache.release(sb));
            this.LIZIZ.invoke(Boolean.valueOf(zAreEqual));
            return;
        }
        String str4 = this.LIZ.d;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("fail to get collect status, code ");
        sb2.append(i);
        C197347123a.LIZ(str4, StringBuilderCache.release(sb2));
        this.LIZIZ.invoke(null);
    }
}
