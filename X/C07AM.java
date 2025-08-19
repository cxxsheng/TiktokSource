package X;

import Y.AObjectS296S0100000_3;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.base.model.user.UserAttr;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.LiveRoomPermission;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.disposables.CompositeDisposable;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07AM, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07AM implements Observer<KVData>, OnMessageListener {
    public final DataCenter a;
    public final Function1<Boolean, Unit> b;
    public final String c;
    public IMessageManager d;
    public final CompositeDisposable e;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String key;
        IUser iUser;
        UserAttr userAttr;
        KVData kVData = (KVData) obj;
        if (kVData != null && (key = kVData.getKey()) != null && key.hashCode() == -1741164106 && key.equals("data_user_in_room") && (iUser = (IUser) kVData.getData()) != null && (userAttr = iUser.getUserAttr()) != null && !userAttr.isAdmin()) {
            ALogger.i(this.c, "管理员权限被下掉了");
            Function1<Boolean, Unit> function1 = this.b;
            if (function1 != null) {
                function1.invoke(Boolean.FALSE);
            }
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        List<Integer> list;
        if (iMessage instanceof C1870807Eh) {
            Intrinsics.checkNotNull(iMessage, "null cannot be cast to non-null type com.bytedance.android.livesdk.message.model.AdminPrivilegeMessage");
            C1870807Eh c1870807Eh = (C1870807Eh) iMessage;
            if (((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().isAdmin()) {
                C07J1 c07j1 = c1870807Eh.a;
                if (c07j1 != null) {
                    int i = c07j1.LIZ;
                    int i2 = LiveRoomPermission.LJJI.LIZ;
                    if ((i != i2 || c07j1.LIZIZ != 2) && ((list = c07j1.LIZJ) == null || list.contains(Integer.valueOf(i2)))) {
                        return;
                    }
                } else {
                    return;
                }
            }
            ALogger.i(this.c, "录屏权限被下掉了");
            Function1<Boolean, Unit> function1 = this.b;
            if (function1 != null) {
                function1.invoke(Boolean.FALSE);
            }
        }
    }

    public C07AM(DataCenter dataCenter, AObjectS296S0100000_3 onChange) {
        Intrinsics.checkNotNullParameter(onChange, "onChange");
        this.a = dataCenter;
        this.b = onChange;
        this.c = "AdminRecordPermissionChanger";
        this.e = new CompositeDisposable();
    }
}
