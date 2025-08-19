package X;

import androidx.fragment.app.FragmentManager;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.api.IRoomModuleService;
import com.bytedance.android.livesdk.linkvideo.IUILinkVideoManager;
import com.bytedance.android.livesdk.linkvideo.ui.LinkVideoIntroduceDialog;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0B9n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C287760B9n implements IUILinkVideoManager {
    public static final C287760B9n LIZ = new C287760B9n();

    @Override // com.bytedance.android.livesdk.linkvideo.IUILinkVideoManager
    public final void goLinkVideoDialog(String str, FragmentManager manager) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        ALogger.d("UILinkVideoManager", "关联视频：goLinkVideoDialog");
        IRoomModuleService iRoomModuleService = (IRoomModuleService) ServiceManager.getService(IRoomModuleService.class);
        if (iRoomModuleService != null) {
            iRoomModuleService.showLinkVideoDialog(manager, 1, str, 0L);
        }
    }

    @Override // com.bytedance.android.livesdk.linkvideo.IUILinkVideoManager
    public final void goIntroduceDialog(FragmentManager manager, String pageData, boolean z) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        Intrinsics.checkNotNullParameter(pageData, "pageData");
        ALogger.d("UILinkVideoManager", "介绍页面：goIntroduceDialog");
        LinkVideoIntroduceDialog.Companion.getClass();
        LinkVideoIntroduceDialog.extra = pageData;
        LinkVideoIntroduceDialog.isShowOptLayout = z;
        new LinkVideoIntroduceDialog().show(manager, "LinkVideoIntroduceDialog");
    }

    @Override // com.bytedance.android.livesdk.linkvideo.IUILinkVideoManager
    public final void goItemVideoPreview(Long l, String str, FragmentManager manager) {
        long jLongValue;
        Intrinsics.checkNotNullParameter(manager, "manager");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("预览关联视频：goItemVideoPreview, itemId=");
        sb.append(l);
        ALogger.d("UILinkVideoManager", StringBuilderCache.release(sb));
        IRoomModuleService iRoomModuleService = (IRoomModuleService) ServiceManager.getService(IRoomModuleService.class);
        if (iRoomModuleService != null) {
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            iRoomModuleService.showLinkVideoDialog(manager, 3, str, jLongValue);
        }
    }
}
