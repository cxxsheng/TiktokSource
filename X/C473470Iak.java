package X;

import android.content.Context;
import com.byted.mgl.merge.service.api.host.IMglHostAppService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;

/* renamed from: X.0Iak, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C473470Iak {
    public static Context LIZ() {
        return ((IMglHostAppService) BdpManager.getInst().getService(IMglHostAppService.class)).getHostApplication();
    }
}
