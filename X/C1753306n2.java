package X;

import com.bytedance.android.livesdk.chatroom.vs_base.cache.historyprogress.ProgressApi;
import com.bytedance.android.livesdk.chatroom.vs_base.cache.historyprogress.ReplayProgressUtil;
import io.reactivex.Observable;

/* renamed from: X.06n2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1753306n2 implements C072I, C07VH {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.C072I
    public final long getLocalPlayProgress(long j) {
        return ReplayProgressUtil.LIZ(j).LIZ;
    }

    @Override // X.C072I
    public final Observable<Object> synPlayHistory(long j, long j2, int i) {
        if (C2308711FIk.LIZ) {
            return ((ProgressApi) AnonymousClass0701.LJIILIIL().getService(ProgressApi.class)).synPlayHistory(String.valueOf(j), String.valueOf(j2), i, "/aweme/v1/format/submit/history/");
        }
        return null;
    }
}
