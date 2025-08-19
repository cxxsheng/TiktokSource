package X;

import com.bytedance.android.livehostapi.business.IMiddlewareHostSocial;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BXK, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BXK implements Function2<List<? extends IMiddlewareHostSocial.InviteFriendsConfig.Friend>, IRoom, Unit> {
    public final /* synthetic */ Function2<List<? extends IMiddlewareHostSocial.InviteFriendsConfig.Friend>, IRoom, Unit> a;

    /* JADX WARN: Multi-variable type inference failed */
    public C0BXK(Function2<? super List<? extends IMiddlewareHostSocial.InviteFriendsConfig.Friend>, ? super IRoom, Unit> function2) {
        this.a = function2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Unit invoke(List<? extends IMiddlewareHostSocial.InviteFriendsConfig.Friend> p1, IRoom p2) {
        Intrinsics.checkNotNullParameter(p1, "p1");
        Intrinsics.checkNotNullParameter(p2, "p2");
        this.a.invoke(p1, p2);
        return Unit.INSTANCE;
    }
}
