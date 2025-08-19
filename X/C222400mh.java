package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;

@SettingsKey("im_new_message_tips_delay_time")
/* renamed from: X.00mh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C222400mh {
    public static final long LIZ;

    static {
        new C222400mh();
        LIZ = SettingsManager.getInstance().getLongValue("im_new_message_tips_delay_time", PageSessionHandleDelay.DEFAULT);
    }
}
