package X;

import com.ss.android.ugc.aweme.playable.feed.service.PlayableVideoServiceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0qpV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1569260qpV extends AbstractC1569050qpA {
    @Override // X.InterfaceC1519340pWz
    public final String getName() {
        return "playable_video_preload_task_cancel";
    }

    @Override // X.InterfaceC1519340pWz
    public final void LIZIZ(InterfaceC21510018zv component, JSONObject params, InterfaceC1565110qio iReturn) {
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        PlayableVideoServiceImpl.LJ().LIZLLL(params);
        iReturn.onSuccess("success");
    }
}
