package X;

import com.bytedance.android.gamecp.business.gamebind.TencentGameBindManager;
import com.bytedance.android.gamecp.host_api.service.IGameBindPanelActionListener;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11fZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19600211fZ implements IGameBindPanelActionListener {
    public final /* synthetic */ Ref.ObjectRef<String> LIZ;
    public final /* synthetic */ String LIZIZ;
    public final /* synthetic */ String LIZJ;
    public final /* synthetic */ String LIZLLL;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.gamecp.host_api.service.IGameBindPanelActionListener
    public final void onJumpToBindPageSuccess(String way) {
        Intrinsics.checkNotNullParameter(way, "way");
        this.LIZ.element = way;
        String str = this.LIZIZ;
        String str2 = this.LIZJ;
        Lazy lazy = TencentGameBindManager.LIZ;
        JSONObject jSONObjectLIZ = TencentGameBindManager.LIZ(this.LIZLLL);
        try {
            jSONObjectLIZ.put("bind_way", way);
            jSONObjectLIZ.put("jump_type", "choose");
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.gam8.TencentGameBindManager$showPlatformPage$1", "onJumpToBindPageSuccess", "org/json/JSONException", ProfileManager.VERSION);
        }
        C11SP.LIZ("doulink_tx_jump_succeed", str, str2, jSONObjectLIZ);
    }

    @Override // com.bytedance.android.gamecp.host_api.service.IGameBindPanelActionListener
    public final void onNotInstalled(String platform) {
        String str;
        Intrinsics.checkNotNullParameter(platform, "platform");
        if (Intrinsics.areEqual(platform, "0")) {
            str = "wechat_uninstall";
        } else if (Intrinsics.areEqual(platform, ProfileManager.VERSION)) {
            str = "qq_uninstall";
        } else {
            return;
        }
        String str2 = this.LIZIZ;
        String str3 = this.LIZJ;
        Lazy lazy = TencentGameBindManager.LIZ;
        JSONObject jSONObjectLIZ = TencentGameBindManager.LIZ(this.LIZLLL);
        try {
            jSONObjectLIZ.put("way", str);
            jSONObjectLIZ.put("jump_type", "choose");
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.gam8.TencentGameBindManager$showPlatformPage$1", "onNotInstalled", "org/json/JSONException", ProfileManager.VERSION);
        }
        C11SP.LIZ("doulink_tx_bind_uninstall", str2, str3, jSONObjectLIZ);
    }

    @Override // com.bytedance.android.gamecp.host_api.service.IGameBindPanelActionListener
    public final void onError(String way, String errorMsg) {
        Intrinsics.checkNotNullParameter(way, "way");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        String str = this.LIZIZ;
        String str2 = this.LIZJ;
        Lazy lazy = TencentGameBindManager.LIZ;
        JSONObject jSONObjectLIZ = TencentGameBindManager.LIZ(this.LIZLLL);
        try {
            jSONObjectLIZ.put("way", "others");
            jSONObjectLIZ.put("jump_type", "choose");
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.gam8.TencentGameBindManager$showPlatformPage$1", "oer", "org/json/JSONException", ProfileManager.VERSION);
        }
        C11SP.LIZ("doulink_tx_bind_uninstall", str, str2, jSONObjectLIZ);
    }

    public C19600211fZ(Ref.ObjectRef<String> objectRef, String str, String str2, String str3) {
        this.LIZ = objectRef;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
    }
}
