package X;

import com.bytedance.android.btm.api.depend.IALogDepend;
import com.ss.android.agilelogger.ALog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19sL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21717819sL implements IALogDepend {
    @Override // com.bytedance.android.btm.api.depend.IALogDepend
    public final boolean isReady() {
        return ALog.isInitSuccess();
    }

    @Override // com.bytedance.android.btm.api.depend.ILogDepend
    public final void d(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        ALog.d(tag, msg);
    }

    @Override // com.bytedance.android.btm.api.depend.ILogDepend
    public final void e(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        ALog.e(tag, msg);
    }

    @Override // com.bytedance.android.btm.api.depend.ILogDepend
    public final void i(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        ALog.i(tag, msg);
    }

    @Override // com.bytedance.android.btm.api.depend.ILogDepend
    public final void v(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        ALog.v(tag, msg);
    }

    @Override // com.bytedance.android.btm.api.depend.ILogDepend
    public final void w(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        ALog.w(tag, msg);
    }
}
