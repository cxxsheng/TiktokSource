package X;

import android.os.Bundle;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneEnum;
import com.bytedance.android.livesdk.vscore_api.paidlive.scope.IPaidScope;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.paidlive.PaidLiveCallback;
import com.bytedance.android.livesdkapi.paidlive.PreviewPlayClientGetter;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07U7, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07U7 implements InterfaceC1913307Uq, C07VH {
    public static final ArrayList<PaidSceneEnum> e = CollectionsKt__CollectionsKt.arrayListOf(PaidSceneEnum.PAID_ROOM, PaidSceneEnum.SUBSCRIBE_ROOM, PaidSceneEnum.PAID_CAMERA, PaidSceneEnum.PAID_PRIVILEGE_CAMERA);
    public final IPaidScope a;
    public PaidLiveCallback b;
    public PreviewPlayClientGetter c;
    public C07UU d;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1913307Uq
    public final ILivePlayerClient J7() {
        PreviewPlayClientGetter previewPlayClientGetter = this.c;
        if (previewPlayClientGetter != null) {
            return previewPlayClientGetter.previewPlayerClient();
        }
        return null;
    }

    public C07U7(IPaidScope scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.a = scope;
        if (!scope.getPaidSceneViewEntry().isReplay()) {
            C07NN.LIZIZ(scope).Lg(InterfaceC1913307Uq.class, this);
        }
    }

    public final void LIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PaidLivePresenterCallbackDispatchAbility(");
        sb.append(hashCode());
        sb.append(')');
        ALogger.i(StringBuilderCache.release(sb), msg);
    }

    @Override // X.InterfaceC1913307Uq
    public final void LLJJ(Bundle bundle) {
        C07UU c07uu;
        long roomId;
        InterfaceC1162204Zt<Room> interfaceC1162204ZtLIZIZ;
        Room value;
        PaidLiveCallback paidLiveCallback = this.b;
        if (paidLiveCallback != null) {
            paidLiveCallback.LLJJ(bundle);
        }
        if (bundle != null && bundle.getBoolean("paid_share_stream_url_invalid", false) && (c07uu = this.d) != null) {
            C07OB roomContext = this.a.getPaidScopeDataProvider().getRoomContext();
            if (roomContext != null && (interfaceC1162204ZtLIZIZ = C1915807Vp.LIZIZ(roomContext)) != null && (value = interfaceC1162204ZtLIZIZ.getValue()) != null) {
                roomId = value.getRoomId();
            } else {
                roomId = 0;
            }
            c07uu.LJII(1, 0L, roomId, "");
        }
    }
}
