package X;

import android.app.Activity;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;

/* renamed from: X.0Bvu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C308230Bvu extends BaseStatelessMethod<C308240Bvv, Object> {
    public final SettingKey<Boolean> a;
    public final Activity b;
    public final DataCenter c;

    public C308230Bvu(Activity activity, DataCenter dataCenter) {
        Boolean bool = Boolean.TRUE;
        SettingKey<Boolean> settingKey = new SettingKey<>("live_fix_gotolive_jsb_ctx_mml", "修复GotoLiveMethod context内测泄露", bool, bool);
        this.a = settingKey;
        if (!settingKey.getValue().booleanValue()) {
            this.b = activity;
        }
        this.c = dataCenter;
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
    public final Object invoke(C308240Bvv c308240Bvv, CallContext callContext) {
        C308240Bvv c308240Bvv2 = c308240Bvv;
        if (!this.a.getValue().booleanValue()) {
            ((IRoomService) ServiceManager.getService(IRoomService.class)).gotoLiveByProfile(this.b, this.c, c308240Bvv2.LIZ, c308240Bvv2.LIZIZ, c308240Bvv2.LIZJ);
            return null;
        }
        Activity activityLIZ = C1295704vQ.LIZ(callContext.getContext());
        if (activityLIZ == null) {
            return null;
        }
        ((IRoomService) ServiceManager.getService(IRoomService.class)).gotoLiveByProfile(activityLIZ, this.c, c308240Bvv2.LIZ, c308240Bvv2.LIZIZ, c308240Bvv2.LIZJ);
        return null;
    }
}
