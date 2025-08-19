package X;

import com.bytedance.android.livesdk.chatroom.msgboard.DressListTextConfig;
import com.bytedance.android.livesdk.chatroom.msgboard.DressListTextConfig__ProtoDecoder;
import com.bytedance.android.livesdk.chatroom.msgboard.VSMsgBoardCommentListSyncData;
import com.bytedance.android.livesdk.chatroom.msgboard.VSMsgBoardCommentListSyncData__ProtoDecoder;
import com.bytedance.android.livesdk.chatroom.msgboard.VSMsgBoardDress;
import com.bytedance.android.livesdk.chatroom.msgboard.VSMsgBoardDress__ProtoDecoder;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;

/* renamed from: X.0AXt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C268580AXt extends AbstractC21246917ya {
    public static final C09TZ LJ = new AbstractC21247017yb(0) { // from class: X.09TZ
        @Override // X.AbstractC21247017yb
        public final AbstractC21246917ya LIZ() {
            return C268580AXt.LJFF;
        }
    };
    public static final C268580AXt LJFF = new C268580AXt();
    public final Set<Class<?>> LIZJ = SetsKt__SetsKt.setOf((Object[]) new Class[]{DressListTextConfig.class, VSMsgBoardCommentListSyncData.class, VSMsgBoardDress.class, C268590AXu.class, C2577809wj.class, C0AKA.class});
    public final Set<String> LIZLLL = SetsKt__SetsKt.setOf((Object[]) new String[]{"webcast.data.DressListTextConfig", "webcast.im.CommentsSyncData", "webcast.data.LiuYanDress", "webcast.im.LikeEggSyncData", "webcast.im.LikeEggTrayColor", "webcast.im.LikeEggJumpDetail"});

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
        DressListTextConfig__ProtoDecoder.Companion.getClass();
        VSMsgBoardCommentListSyncData__ProtoDecoder.Companion.getClass();
        VSMsgBoardDress__ProtoDecoder.Companion.getClass();
        return MapsKt__MapsKt.hashMapOf(TuplesKt.to(DressListTextConfig.class, DressListTextConfig__ProtoDecoder.META), TuplesKt.to(VSMsgBoardCommentListSyncData.class, VSMsgBoardCommentListSyncData__ProtoDecoder.META), TuplesKt.to(VSMsgBoardDress.class, VSMsgBoardDress__ProtoDecoder.META), TuplesKt.to(C268590AXu.class, C268590AXu.n), TuplesKt.to(C2577809wj.class, C2577809wj.d), TuplesKt.to(C0AKA.class, C0AKA.e));
    }
}
