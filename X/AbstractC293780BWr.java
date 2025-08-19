package X;

import android.app.Activity;
import com.bytedance.android.livehostapi.business.IMiddlewareHostSocial;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BWr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public abstract class AbstractC293780BWr extends C0BX7<AbstractC293770BWq> {
    public abstract void LIZLLL(boolean z);

    public abstract void LJ();

    public abstract void LJFF();

    public abstract void LJI(int i, List<? extends IMiddlewareHostSocial.InviteFriendsConfig.Friend> list, Function2<? super List<? extends IMiddlewareHostSocial.InviteFriendsConfig.Friend>, ? super IRoom, Unit> function2);

    public abstract void LJII(Activity activity);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC293780BWr(AbstractC293770BWq view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
    }
}
