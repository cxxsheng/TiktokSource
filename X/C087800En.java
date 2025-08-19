package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;

@SettingsKey("familiar_feed_api_aids_length")
/* renamed from: X.00En, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C087800En {
    public static final int LIZ = SettingsManager.getInstance().getIntValue("familiar_feed_api_aids_length", CameraPositionSearchWaitTime.DEFAULT);
}
