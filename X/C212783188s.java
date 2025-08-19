package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.live.broadcast.dialog.AnnounceChooseDialog;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ActivityUtil;
import com.bytedance.android.livesdkapi.announcement.OpenAnnounceChooseConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.188s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C212783188s {
    public static void LIZ(OpenAnnounceChooseConfig config) {
        Context context;
        boolean z;
        String str;
        Intrinsics.checkNotNullParameter(config, "config");
        if (config.getContext() == null) {
            ActivityUtil.LIZ.getClass();
            context = ActivityUtil.LIZLLL();
        } else {
            context = config.getContext();
        }
        if (context != null && (context instanceof FragmentActivity)) {
            FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            try {
                Map<String, String> map = config.LJJ;
                Long lValueOf = null;
                if (map != null && (str = map.get("announcement_id")) != null && !Intrinsics.areEqual(str, "")) {
                    lValueOf = Long.valueOf(Long.parseLong(str));
                }
                AnnounceChooseDialog announceChooseDialog = new AnnounceChooseDialog();
                announceChooseDialog.setEnterFromType(config.getEnterFromType());
                announceChooseDialog.dialogCallback = config.getCallback();
                announceChooseDialog.setOuterChosenAnnouncementId(config.LJIJJ);
                Long l = config.LJIJJLI;
                if (l != null && l.longValue() != 0) {
                    lValueOf = config.LJIJJLI;
                }
                announceChooseDialog.setChosenLinkAnnounceId(lValueOf);
                announceChooseDialog.chooseConfig = config;
                announceChooseDialog.showNow(supportFragmentManager, announceChooseDialog.getTag());
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro.di.AnnounceChooseDialog$Companion", "op", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.e(AnnounceChooseDialog.tag, "get announcement_id error");
                return;
            }
        }
        String str2 = AnnounceChooseDialog.tag;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("create AnnounceChooseDialogOpt, invalid context: ");
        if (context == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        ALogger.e(str2, StringBuilderCache.release(sb));
    }
}
