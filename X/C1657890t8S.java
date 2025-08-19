package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel;

/* renamed from: X.0t8S, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1657890t8S extends QViewModel {
    public InterfaceC1681720tkt a;

    public final void Yk1(InterfaceC1681720tkt interfaceC1681720tkt) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ControlCenterVM: from ");
        sb.append(this.a);
        sb.append(" to ");
        sb.append(interfaceC1681720tkt);
        CrashlyticsWrapper.log("SeekBarMonitor", StringBuilderCache.release(sb));
        this.a = interfaceC1681720tkt;
    }
}
