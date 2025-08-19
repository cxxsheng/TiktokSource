package X;

import com.bytedance.android.livesdk.interactivity.service.model.CommentConfig;
import com.bytedance.android.livesdk.interactivity.service.model.ICommunityRoom;
import com.bytedance.android.livesdk.interactivity.service.model.ICommunityRoomAuthStatus;
import com.bytedance.android.livesdk.interactivity.service.model.ICommunityUser;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;

/* renamed from: X.0A2W, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0A2W extends AbstractC21246917ya {
    public static final C2420609Tt LJ = new AbstractC21247017yb(0) { // from class: X.09Tt
        @Override // X.AbstractC21247017yb
        public final AbstractC21246917ya LIZ() {
            return C0A2W.LJFF;
        }
    };
    public static final C0A2W LJFF = new C0A2W();
    public final Set<Class<?>> LIZJ = SetsKt__SetsKt.setOf((Object[]) new Class[]{ICommunityRoom.class, ICommunityRoomAuthStatus.class, ICommunityUser.class, CommentConfig.class});
    public final Set<String> LIZLLL = SetsKt__SetsKt.setOf((Object[]) new String[]{"webcast.data.Room", "webcast.data.RoomAuthStatus", "webcast.data.User", "webcast.data.CommentBox"});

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
        ICommunityRoom.Companion.getClass();
        ICommunityRoomAuthStatus.Companion.getClass();
        ICommunityUser.Companion.getClass();
        return MapsKt__MapsKt.hashMapOf(TuplesKt.to(ICommunityRoom.class, ICommunityRoom.Companion.LIZLLL), TuplesKt.to(ICommunityRoomAuthStatus.class, C0AC8.LJIIIZ), TuplesKt.to(ICommunityUser.class, ICommunityUser.Companion.LIZJ), TuplesKt.to(CommentConfig.class, CommentConfig.d));
    }
}
