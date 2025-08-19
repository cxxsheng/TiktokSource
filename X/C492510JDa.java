package X;

import Y.ARunnableS37S1200000_11;
import android.widget.CompoundButton;
import com.byted.mgl.merge.service.api.permission.MglServerPermission;
import com.byted.mgl.merge.service.api.permission.OnMiniGameAuthorizeEventListener;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.minigame.merge.miniapp.permission.PermissionSettingActivity;
import com.tt.miniapp.view.AppbrandSwitch;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.0JDa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C492510JDa implements OnMiniGameAuthorizeEventListener {
    public final /* synthetic */ MglServerPermission LIZ;
    public final /* synthetic */ CompoundButton LIZIZ;
    public final /* synthetic */ PermissionSettingActivity LIZJ;

    @Override // com.byted.mgl.merge.service.api.permission.OnMiniGameAuthorizeEventListener
    public final void onAuthorizeRejectResult(int i, String str) {
    }

    @Override // com.byted.mgl.merge.service.api.permission.OnMiniGameAuthorizeEventListener
    public final void onDialogClick(int i) {
    }

    @Override // com.byted.mgl.merge.service.api.permission.OnMiniGameAuthorizeEventListener
    public final void onDialogShow() {
    }

    @Override // com.byted.mgl.merge.service.api.permission.OnMiniGameAuthorizeEventListener
    public final void onDialogProtocolClick(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(HostAppInfoUtil.getInstance().getHostString(1008, "sslocal"));
        sb.append("://webview?url=");
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        PermissionSettingActivity permissionSettingActivity = this.LIZJ;
        C491450J8y.LJIIIZ(permissionSettingActivity.f, permissionSettingActivity, strRelease, null);
    }

    @Override // com.byted.mgl.merge.service.api.permission.OnMiniGameAuthorizeEventListener
    public void onDialogMobEvent(String str, JSONObject jSONObject) {
        BdpPool.runOnAsyncIfMain(new ARunnableS37S1200000_11(str, this, jSONObject, 2));
    }

    @Override // com.byted.mgl.merge.service.api.permission.OnMiniGameAuthorizeEventListener
    public final void onAuthorizeFail(int i, String str) {
        ((HashMap) this.LIZJ.h).put(this.LIZ.getScope(), Boolean.FALSE);
        this.LIZIZ.setChecked(false);
    }

    @Override // com.byted.mgl.merge.service.api.permission.OnMiniGameAuthorizeEventListener
    public final void onAuthorizeSuccess(boolean z, Map<String, Boolean> map) {
        ((HashMap) this.LIZJ.h).put(this.LIZ.getScope(), Boolean.TRUE);
        this.LIZIZ.setChecked(true);
    }

    public C492510JDa(PermissionSettingActivity permissionSettingActivity, MglServerPermission mglServerPermission, AppbrandSwitch appbrandSwitch) {
        this.LIZJ = permissionSettingActivity;
        this.LIZ = mglServerPermission;
        this.LIZIZ = appbrandSwitch;
    }
}
