package X;

import com.ss.android.ugc.aweme.utils.IFpsMonitorListener;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jYV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1289640jYV implements IFpsMonitorListener {
    @Override // com.ss.android.ugc.aweme.utils.IFpsMonitorListener
    public void onStart(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // com.ss.android.ugc.aweme.utils.IFpsMonitorListener
    public void onStop(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // com.ss.android.ugc.aweme.utils.IFpsMonitorListener
    public void onDropFrameCount(float f) {
        IFpsMonitorListener.DefaultImpls.onDropFrameCount(this, f);
    }

    @Override // com.ss.android.ugc.aweme.utils.IFpsMonitorListener
    public void onPreStop(String str) {
        IFpsMonitorListener.DefaultImpls.onPreStop(this, str);
    }

    @Override // com.ss.android.ugc.aweme.utils.IFpsMonitorListener
    public void onSampleDismiss(String str) {
        IFpsMonitorListener.DefaultImpls.onSampleDismiss(this, str);
    }

    @Override // com.ss.android.ugc.aweme.utils.IFpsMonitorListener
    public void onPreStart(String str, boolean z) {
        IFpsMonitorListener.DefaultImpls.onPreStart(this, str, z);
    }
}
