package X;

import android.os.Bundle;
import com.ss.android.ugc.aweme.emoji.experiment.DanmuEmojiSettingData;
import com.ss.android.ugc.aweme.im.business.danmuemojipage.DanmuEmojiEditDialog;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.service.model.mango.MangoShareTaskInfo;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0vBw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1736930vBw {
    @JvmStatic
    public static DanmuEmojiEditDialog LIZ(String str, String str2, String str3, String str4, DanmuEmojiSettingData danmuEmojiSettingData, SessionInfo sessionInfo, MangoShareTaskInfo mangoShareTaskInfo, String str5) {
        DanmuEmojiEditDialog danmuEmojiEditDialog = new DanmuEmojiEditDialog();
        Bundle bundle = new Bundle();
        bundle.putString("conversation_id", str);
        bundle.putString("enter_method", str2);
        bundle.putString("enter_from", str3);
        bundle.putString("enter_chat_from", str4);
        bundle.putSerializable("key_backup_data", danmuEmojiSettingData);
        bundle.putSerializable("session_info", sessionInfo);
        bundle.putSerializable("task_info", mangoShareTaskInfo);
        bundle.putString("style_id", str5);
        danmuEmojiEditDialog.setArguments(bundle);
        return danmuEmojiEditDialog;
    }
}
