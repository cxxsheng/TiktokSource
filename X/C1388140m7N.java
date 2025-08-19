package X;

import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.annie.api.data.subscribe.GsonUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.FlashbackSchemaInfo;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LaunchConfig;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LaunchConfigKt;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.RemoteFlashbackEntranceInfoKt;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS502S0200000_29;
import kotlin.jvm.internal.ALambdaS79S0201000_29;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0m7N, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1388140m7N {
    public static final List<InterfaceC1388170m7Q> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC1388170m7Q[]{new InterfaceC1388170m7Q() { // from class: X.0m7P
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v0 */
        /* JADX WARN: Type inference failed for: r2v2, types: [android.net.Uri] */
        @Override // X.InterfaceC1388170m7Q
        public final C1388120m7L LIZ(FragmentActivity ctx, Bundle bundle, String url) {
            String queryParameter;
            String queryParameter2;
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            int i = 6;
            try {
                i = Uri.parse(url);
                if (i == 0 || !Intrinsics.areEqual(i.getQueryParameter("type"), "editor") || (queryParameter = i.getQueryParameter("data")) == null || queryParameter.length() == 0 || (queryParameter2 = i.getQueryParameter("composer_config")) == null || queryParameter2.length() == 0) {
                    return null;
                }
                try {
                    String strDecode = Uri.decode(queryParameter);
                    if (strDecode == null || strDecode.length() == 0) {
                        return null;
                    }
                    String queryParameter3 = i.getQueryParameter("composer_feature");
                    GsonUtil.LIZ.getClass();
                    LaunchConfig launchConfig = (LaunchConfig) GsonUtil.LIZ(strDecode, LaunchConfig.class);
                    String queryParameter4 = i.getQueryParameter("memories_info");
                    SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(ctx, "//studio/edit_video/?type=memories_edit");
                    smartRouteBuildRoute.withParam("memories_info", queryParameter4);
                    smartRouteBuildRoute.withParam("launch_config", strDecode);
                    smartRouteBuildRoute.withParam("composer_config", queryParameter2);
                    smartRouteBuildRoute.withParam("composer_feature", queryParameter3);
                    smartRouteBuildRoute.open();
                    return new C1388120m7L(launchConfig, true);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.qr.ha.pas.act35", "paur", "java/lang/Exception", ProfileManager.VERSION);
                    CrashlyticsWrapper.log(6, "Tools-Client.album.memories", Log.getStackTraceString(e));
                    return null;
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.qr.ha.pas.act35", "paur", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.log(i, "Tools-Client.album.memories", Log.getStackTraceString(e2));
            }
            return null;
        }
    }, new InterfaceC1388170m7Q() { // from class: X.0m7O
        @Override // X.InterfaceC1388170m7Q
        public final C1388120m7L LIZ(FragmentActivity ctx, Bundle bundle, String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            try {
                Uri uri = Uri.parse(url);
                String queryParameter = uri.getQueryParameter("gid");
                if (queryParameter == null) {
                    return null;
                }
                return new C1388120m7L(LaunchConfigKt.launcherConfig(new ALambdaS79S0201000_29(Integer.parseInt(queryParameter), bundle, uri, 4)), false);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.qr.ha.pas.pus39", "paur", "java/lang/Exception", ProfileManager.VERSION);
                ALog.d("Tools-Client.album.memories", "uri parse error");
                return null;
            }
        }
    }, new InterfaceC1388170m7Q() { // from class: X.0m7M
        @Override // X.InterfaceC1388170m7Q
        public final C1388120m7L LIZ(FragmentActivity ctx, Bundle bundle, String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            LaunchConfig playerLaunchConfig = RemoteFlashbackEntranceInfoKt.toPlayerLaunchConfig(url);
            if (playerLaunchConfig != null) {
                C1388090m7I.LIZ(playerLaunchConfig, bundle);
                return new C1388120m7L(playerLaunchConfig, false);
            }
            return null;
        }
    }, new InterfaceC1388170m7Q() { // from class: X.0m7K
        @Override // X.InterfaceC1388170m7Q
        public final C1388120m7L LIZ(FragmentActivity ctx, Bundle bundle, String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            FlashbackSchemaInfo flashbackSchemaInfo = FlashbackSchemaInfo.Companion.toFlashbackSchemaInfo(url);
            if (flashbackSchemaInfo == null) {
                return null;
            }
            return new C1388120m7L(LaunchConfigKt.launcherConfig(new ALambdaS502S0200000_29(flashbackSchemaInfo, bundle, 55)), false);
        }
    }});
}
