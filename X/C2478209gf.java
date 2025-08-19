package X;

import com.bytedance.android.livesdk.chatroom.model.ISyncStreamResponseData;
import com.bytedance.android.livesdk.chatroom.model.SyncStreamResponseData;
import com.bytedance.android.livesdk.chatroom.model.SyncStreamResponseData__ProtoDecoder;
import com.bytedance.android.livesdk.chatroom.wgamex.CheckPermissionResponse;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;

/* renamed from: X.09gf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2478209gf extends AbstractC21246917ya {
    public static final C2420409Tr LJ = new AbstractC21247017yb(0) { // from class: X.09Tr
        @Override // X.AbstractC21247017yb
        public final AbstractC21246917ya LIZ() {
            return C2478209gf.LJFF;
        }
    };
    public static final C2478209gf LJFF = new C2478209gf();
    public final Set<Class<?>> LIZJ = SetsKt__SetsKt.setOf((Object[]) new Class[]{ISyncStreamResponseData.class, SyncStreamResponseData.class, C2450209c9.class, CheckPermissionResponse.class, C2478009gd.class});
    public final Set<String> LIZLLL = SetsKt__SetsKt.setOf((Object[]) new String[]{"webcast.api.im.SendSyncStreamInfoResponse.ResponseData", "webcast.game.api.CheckResponse.Data.PermissionItem", "webcast.game.api.CheckResponse.Data", "webcast.game.api.ConfigExtraResponse.Data"});

    @Override // X.AbstractC21246917ya
    public final Set<String> LIZIZ() {
        return this.LIZLLL;
    }

    @Override // X.AbstractC21246917ya
    public final Set<Class<?>> LIZJ() {
        return this.LIZJ;
    }

    @Override // X.AbstractC21246917ya
    public final Map<Class<?>, InterfaceC21248117ym<?>> LIZ() {
        SyncStreamResponseData__ProtoDecoder.Companion.getClass();
        InterfaceC21248117ym<SyncStreamResponseData> interfaceC21248117ym = SyncStreamResponseData__ProtoDecoder.META;
        return MapsKt__MapsKt.hashMapOf(TuplesKt.to(ISyncStreamResponseData.class, interfaceC21248117ym), TuplesKt.to(SyncStreamResponseData.class, interfaceC21248117ym), TuplesKt.to(C2450209c9.class, C2450209c9.d), TuplesKt.to(CheckPermissionResponse.class, CheckPermissionResponse.c), TuplesKt.to(C2478009gd.class, C2478009gd.e));
    }
}
