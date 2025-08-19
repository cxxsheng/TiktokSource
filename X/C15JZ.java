package X;

import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.notification.IMPushSettingRepo;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.MessageTabPushBannerHandler;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15JZ, reason: invalid class name */
/* loaded from: classes38.dex */
public class C15JZ implements C15JY {
    @Override // X.C15JY
    public final void show() {
        ThreadPoolHelper.getScheduledExecutor().submit(new RunnableC971280bH1("chat_notify"));
    }

    @Override // X.C15JY
    public final boolean shouldShow() {
        Integer numLIZIZ;
        C0W5I c0w5iLIZIZ = IMPushSettingRepo.LIZIZ();
        if (c0w5iLIZIZ != null && (numLIZIZ = c0w5iLIZIZ.LIZIZ()) != null && numLIZIZ.intValue() == 0) {
            return true;
        }
        return false;
    }

    @Override // X.C15JY
    public final void LIZIZ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        MessageTabPushBannerHandler.Companion.LIZ("chat_notify", "close");
    }

    @Override // X.C15JY
    public void LIZ(View view) {
        String str;
        Intrinsics.checkNotNullParameter(view, "view");
        if (PlatformAbility.LIZIZ.getSettings().LJIILJJIL()) {
            str = "aweme://im_push_setting_manager";
        } else {
            str = "aweme://push_setting_manager";
        }
        C16ET c16etLIZ = C1726060uuP.LIZ(str, null);
        c16etLIZ.LJFF = "smart_router";
        c16etLIZ.LIZJ.putExtra("search_highlight_id", "im_private_push");
        c16etLIZ.LIZJ.putExtra("not_from_push_settings", ProfileManager.VERSION);
        c16etLIZ.LIZJ.putExtra("mob_value", MapsKt__MapsKt.hashMapOf(TuplesKt.to("previous_page", "message"), TuplesKt.to("enter_method", "message_tab_banner_click")));
        c16etLIZ.LIZIZ();
        MessageTabPushBannerHandler.Companion.LIZ("chat_notify", "click");
    }
}
