package X;

import android.os.Bundle;
import com.bytedance.android.live.vip.view.VipEmojiTemplatePanel;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fsy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1148570fsy {
    @JvmStatic
    public static VipEmojiTemplatePanel LIZ(String requestPage, String authorId, boolean z) {
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        Intrinsics.checkNotNullParameter(authorId, "authorId");
        VipEmojiTemplatePanel vipEmojiTemplatePanel = new VipEmojiTemplatePanel();
        Bundle bundle = new Bundle();
        bundle.putString("requestPage", requestPage);
        bundle.putString("authorId", authorId);
        bundle.putBoolean("darkMode", z);
        vipEmojiTemplatePanel.setArguments(bundle);
        return vipEmojiTemplatePanel;
    }
}
