package X;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WYU, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WYU extends AbstractC829290WYi<C829320WYl> {
    @Override // X.AbstractC829290WYi
    public final C829320WYl LJJJJL() {
        try {
            return (C829320WYl) GsonProvider.CC.get().getGson().fromJson(GsonProvider.CC.get().getGson().toJson(this.a.LJ), C829320WYl.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.si.com3.ce.pad42", "pad", "java/lang/Exception", ProfileManager.VERSION);
            ALog.e("PadGameCellComponent", "error: " + e);
            return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0WYU(C849860XFl sContext) {
        super(sContext);
        Intrinsics.checkNotNullParameter(sContext, "sContext");
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final View LJJIJIIJI(Bundle bundle, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        C829310WYk c829310WYk = new C829310WYk(this.a);
        this.p = c829310WYk;
        return c829310WYk;
    }
}
