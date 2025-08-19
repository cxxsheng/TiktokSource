package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.ec.adapter.api.FloatExtra;
import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.adapter.api.IVideoFloatWindowAdapter;
import com.bytedance.android.ec.core.utils.ECUIExtensionsKt;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.window.base.common.uiext.ExtensionsKt;
import com.bytedance.android.ec.window.base.repository.vo.WindowV2ProductItemVO;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nix, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C605960Nix {
    public static final /* synthetic */ int LIZ = 0;

    static {
        ExtensionsKt.LIZ(106);
        ExtensionsKt.LIZ(106);
        ExtensionsKt.LIZ(2);
        ExtensionsKt.LIZ(12);
        ExtensionsKt.LIZ(100);
    }

    public static void LIZ(WindowV2ProductItemVO item, QContext context, HashMap params) {
        String strLJIIIIZZ;
        IAdapterService iAdapterService;
        IVideoFloatWindowAdapter liveWindowService;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        C601050Nb2 c601050Nb2 = item.w;
        if (c601050Nb2 != null && (strLJIIIIZZ = c601050Nb2.LJIIIIZZ()) != null && strLJIIIIZZ.length() != 0 && (iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class)) != null && (liveWindowService = iAdapterService.getLiveWindowService()) != null) {
            FragmentActivity fragmentActivityFindFragmentActivity = ECUIExtensionsKt.findFragmentActivity(context.context());
            if (!(fragmentActivityFindFragmentActivity instanceof FragmentActivity) || fragmentActivityFindFragmentActivity == null) {
                fragmentActivityFindFragmentActivity = context.activity();
            }
            FloatExtra floatExtra = new FloatExtra();
            floatExtra.setRequestPage("window");
            floatExtra.setEnterRoomId(Long.valueOf(Long.parseLong(strLJIIIIZZ)));
            floatExtra.setMobParams(params);
            liveWindowService.startShowFloat(fragmentActivityFindFragmentActivity, floatExtra);
            liveWindowService.toggleLiveAudio(false);
        }
    }
}
