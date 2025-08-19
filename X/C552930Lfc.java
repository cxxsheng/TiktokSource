package X;

import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.business.chatbgandbubble.bg.ChatBGPreviewSettingDialog;
import com.ss.android.ugc.aweme.im.business.chatbgandbubble.bg.EnterChatBGPreviewParams;
import com.ss.android.ugc.aweme.im.business.wallpapersettingpage.WallpaperPreviewData;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lfc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C552930Lfc {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(FragmentActivity context, String str, WallpaperPreviewData chatBg, Map map) {
        FragmentManager supportFragmentManager;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(chatBg, "chatBg");
        if (str != null && StringExtKt.isNotNullOrEmpty(str)) {
            C552940Lfd c552940Lfd = ChatBGPreviewSettingDialog.Companion;
            EnterChatBGPreviewParams enterChatBGPreviewParams = new EnterChatBGPreviewParams(str, chatBg, map);
            c552940Lfd.getClass();
            ChatBGPreviewSettingDialog chatBGPreviewSettingDialog = new ChatBGPreviewSettingDialog();
            chatBGPreviewSettingDialog.setEnterParams(enterChatBGPreviewParams);
            chatBGPreviewSettingDialog.setArguments(new Bundle());
            try {
                if ((context instanceof FragmentActivity) && (supportFragmentManager = context.getSupportFragmentManager()) != null) {
                    chatBGPreviewSettingDialog.show(supportFragmentManager, "AIRecommendDialog");
                    C552950Lfe.LIZIZ(map);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.chatbgandbubble.bg.ChatBGHelper", "openSetChatBGDialog", "java/lang/Exception", ProfileManager.VERSION);
                C559630LqQ.LJI(e, false, false, 14);
            }
        }
    }
}
