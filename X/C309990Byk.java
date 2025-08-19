package X;

import android.content.Context;
import android.net.Uri;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livesdk.schema.interfaces.ILiveActionHandler;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Byk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C309990Byk {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(int i, Context context, String url) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        C2359291HGy.LIZLLL().sendLog("livesdk_live_takepage_function_component_description_page_show");
        String versionName = ((IHostContext) ServiceManager.LJIIJ(IHostContext.class)).getVersionName();
        ILiveActionHandler iLiveActionHandlerActionHandler = ((IRoomService) ServiceManager.LJIIJ(IRoomService.class)).actionHandler();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sslocal://webcast_webview?hide_nav_bar=1&trans_status_bar=1&status_bar_color=black&web_bg_color=%23ffffffff&title=小程序组件说明&url=");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(url);
        sb2.append("?engine_type=old&app_version=");
        sb2.append(versionName);
        sb2.append("&status_bar_height=");
        sb2.append(C1621630sBy.LJJIJ(C1621630sBy.LJJII()));
        sb2.append("&is_talent_tab=");
        sb2.append(i);
        sb.append(Uri.encode(StringBuilderCache.release(sb2)));
        iLiveActionHandlerActionHandler.handle(context, StringBuilderCache.release(sb));
    }
}
