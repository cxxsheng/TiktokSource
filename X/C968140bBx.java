package X;

import com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive;
import com.ss.android.ugc.aweme.plugin.xground.player.api.DependCallBack;
import java.util.Map;

/* renamed from: X.0bBx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C968140bBx implements DependCallBack {
    public final /* synthetic */ IXPlayApiForLive.DependCallBack LIZ;

    public C968140bBx(IXPlayApiForLive.DependCallBack dependCallBack) {
        this.LIZ = dependCallBack;
    }

    @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.DependCallBack
    public final void onResult(int i, String str, Map<String, String> map) {
        IXPlayApiForLive.DependCallBack dependCallBack = this.LIZ;
        if (dependCallBack != null) {
            dependCallBack.onResult(i, str, map);
        }
    }
}
