package X;

import com.bytedance.android.livesdk.log.filter.IMiddlewareLiveDrawerFilter;
import com.bytedance.android.livesdk.log.model.LiveDrawerLog;

/* renamed from: X.0Aj4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C274790Aj4 extends AbstractC1816306xC<LiveDrawerLog> implements IMiddlewareLiveDrawerFilter<LiveDrawerLog> {
    public LiveDrawerLog LIZIZ;

    @Override // X.AbstractC1816306xC, com.bytedance.android.livesdk.log.filter.ILiveLogFilter
    public final void setData(Object obj) {
        this.LIZIZ = (LiveDrawerLog) obj;
    }
}
