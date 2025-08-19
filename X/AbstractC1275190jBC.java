package X;

import android.view.FrameMetrics;

/* renamed from: X.0jBC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public abstract class AbstractC1275190jBC {
    public boolean isDispatchBegin;

    public void doFrame(String str, long j, long j2) {
    }

    public void onFrameMetricsAvailable(String str, long j, int i) {
    }

    public void onFrameMetricsAvailable(String str, FrameMetrics frameMetrics, int i) {
    }

    public boolean isDispatchBegin() {
        return this.isDispatchBegin;
    }

    public void dispatchBegin(String str) {
        this.isDispatchBegin = true;
    }

    public void dispatchEnd(long j, long j2, long j3, long j4, boolean z) {
        this.isDispatchBegin = false;
    }
}
