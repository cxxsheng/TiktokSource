package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.commerce.sdk.legou_download.settings.DownloadTaskConfigStruct;

@SettingsKey("legou_download_task_config")
/* renamed from: X.0I75, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0I75 {
    public static final DownloadTaskConfigStruct LIZ;

    @Group(isDefault = true)
    public static final DownloadTaskConfigStruct LIZIZ;

    static {
        DownloadTaskConfigStruct downloadTaskConfigStruct = new DownloadTaskConfigStruct();
        LIZ = downloadTaskConfigStruct;
        LIZIZ = downloadTaskConfigStruct;
    }

    public static DownloadTaskConfigStruct LIZ() {
        DownloadTaskConfigStruct downloadTaskConfigStruct = (DownloadTaskConfigStruct) SettingsManager.getInstance().getValueSafely("legou_download_task_config", DownloadTaskConfigStruct.class, LIZIZ);
        if (downloadTaskConfigStruct == null) {
            return LIZ;
        }
        return downloadTaskConfigStruct;
    }
}
