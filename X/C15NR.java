package X;

import android.widget.ImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.im.sdk.abtest.ContinueChatIconSetting;
import com.ss.android.ugc.aweme.im.sdk.relations.ChatMilestoneUIManager;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.streak.settings.StreakIconSetting;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.15NR, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15NR {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(C15NS params) {
        Intrinsics.checkNotNullParameter(params, "params");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("zyh 加载火花  loadImageIconSync ");
        sb.append(params.LIZ);
        sb.append(' ');
        sb.append(params.LIZJ);
        IMLog.LIZ(StringBuilderCache.release(sb));
        WeakReference<ImageView> weakReference = params.LIZLLL;
        if (weakReference != null && weakReference.get() != null) {
            Map<String, Integer> map = StreakIconSetting.LIZ;
            ImageView imageView = null;
            if (StreakIconSetting.LIZ(params.LIZ, params.LIZIZ) == null) {
                Map<String, Object> map2 = ContinueChatIconSetting.LIZ;
                String level = params.LIZ;
                Intrinsics.checkNotNullParameter(level, "level");
                String strLIZ = ContinueChatIconSetting.LIZ(level);
                if ((strLIZ == null || strLIZ.length() == 0) && StringExtKt.isNotNullOrEmpty(level) && !StringsKt__StringsKt.contains$default((CharSequence) level, (CharSequence) "disable", false, 2, (Object) null) && !StringsKt__StringsKt.contains$default((CharSequence) level, (CharSequence) "gray", false, 2, (Object) null) && !StringsKt__StringsKt.contains$default((CharSequence) level, (CharSequence) "noValue", false, 2, (Object) null)) {
                    ContinueChatIconSetting.LIZ(LiveAudienceAvatarConfig.DEFAULT);
                }
            }
            WeakReference<ImageView> weakReference2 = params.LIZLLL;
            if (weakReference2 != null) {
                imageView = weakReference2.get();
            }
            String str = params.LIZ;
            if (C226600nN.LIZ && imageView != null) {
                imageView.setTag(R.id.k58, str);
            }
            Map<String, String> map3 = ChatMilestoneUIManager.LIZ;
            ChatMilestoneUIManager.LIZIZ(params.LIZ, params.LIZJ, false, new ALambdaS926S0100000_42(params, 298));
        }
    }
}
