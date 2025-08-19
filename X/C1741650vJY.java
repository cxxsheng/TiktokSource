package X;

import android.content.Context;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.emoji.shop.Author;
import com.ss.android.ugc.aweme.emoji.store.author.AuthorEmojiListActivity;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vJY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1741650vJY {
    public static void LIZ(Context context, Author author, int i, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(author, "author");
        Intent intent = new Intent(context, (Class<?>) AuthorEmojiListActivity.class);
        intent.putExtra("author_info", author);
        intent.putExtra("author_sec_uid", author.getSecUid());
        intent.putExtra("call_type", i);
        intent.putExtra("chat_type", str);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
    }
}
