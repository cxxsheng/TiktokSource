package X;

import android.content.Context;
import android.content.Intent;
import androidx.collection.RenamedLruCache;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.sharemergepage.ShareMergeOpenPath;
import com.ss.android.ugc.aweme.im.business.sharemergepage.ShareMergeShowActivity;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ma8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C575010Ma8 {
    public static void LIZ(Context context, Message msg, ShareMergeOpenPath shareMergeOpenPath) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intent intent = new Intent(context, (Class<?>) ShareMergeShowActivity.class);
        msg.getContent();
        if (C231500oA.LIZIZ) {
            intent.putExtra("msgId", msg.getMsgId());
            intent.putExtra("msg", msg);
            RenamedLruCache<Long, Message> renamedLruCache = ShareMergeShowActivity.h;
            if (renamedLruCache != null) {
                renamedLruCache.put(Long.valueOf(msg.getMsgId()), msg);
            }
        } else {
            intent.putExtra("msg", msg);
        }
        if (shareMergeOpenPath != null) {
            RenamedLruCache<Long, Message> renamedLruCache2 = ShareMergeShowActivity.h;
            intent.putExtra("share_merge_open_path", shareMergeOpenPath);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
    }
}
