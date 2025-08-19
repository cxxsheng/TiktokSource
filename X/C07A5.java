package X;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.arch.mvvm.Property;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.livesdk.chatroom.LiveRoomPermission;
import io.reactivex.Observable;
import io.reactivex.subjects.PublishSubject;
import java.util.List;

/* renamed from: X.07A5, reason: invalid class name */
/* loaded from: classes34.dex */
public interface C07A5 extends InterfaceC1445020nb7 {
    public static final C07AG M3 = C07AG.LIZ;

    PublishSubject EF0();

    void ST0();

    Observable<List<C07AL>> gV0(LiveRoomPermission... liveRoomPermissionArr);

    Property<User> getUser();

    Observable<List<C07AL>> gl0();

    PropertyOwner hk0();

    C1860407Ah isAdmin();
}
