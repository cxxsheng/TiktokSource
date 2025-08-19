package X;

import com.bytedance.kite_device.worker.loader.utils.MiDetectHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.security.xsof.IMiSafetyDetectCallback;
import java.util.AbstractMap;

/* renamed from: X.0I6C, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0I6C extends IMiSafetyDetectCallback.Stub {
    public final /* synthetic */ C0I6F a;

    public C0I6C(C0I6F c0i6f) {
        this.a = c0i6f;
    }

    @Override // com.xiaomi.security.xsof.IMiSafetyDetectCallback
    public final void onResult(String str, int i) {
        this.a.onResult(str, i);
        boolean zRemove = MiDetectHelper.LJIIIZ.remove(new AbstractMap.SimpleImmutableEntry(this.a, this));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onResult: removed: ");
        sb.append(zRemove);
        sb.append(", result: ");
        sb.append(str);
        sb.append(", code: ");
        sb.append(i);
        C0HQY.LIZ("MiDetectHelper# ", StringBuilderCache.release(sb));
    }
}
