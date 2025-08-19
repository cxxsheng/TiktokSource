package com.aweme.storage.clean;

import X.C1CGB;
import android.content.Context;
import com.aweme.storage.experiments.SettingCleanNonSceneConfig;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import java.io.File;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes35.dex */
public final class DownloaderCleanCommonModule extends C1CGB {
    public final String LJFF;
    public final Set<String> LJI;

    @Override // X.C1CGB
    public final File LJ() {
        return new File(this.LJFF);
    }

    @Override // X.C1CGB, X.InterfaceC2221041Bpb
    public final long LIZ() {
        if (((Boolean) SettingCleanNonSceneConfig.LIZ.getValue()).booleanValue()) {
            return Downloader.getInstance(this.LIZ).clearAllDownloadCache(false, this.LJI);
        }
        return Downloader.getInstance(this.LIZ).clearAllDownloadCache(false, null);
    }

    @Override // X.C1CGB, X.InterfaceC2221041Bpb
    public final boolean LIZJ() {
        if (((Boolean) SettingCleanNonSceneConfig.LIZ.getValue()).booleanValue()) {
            Downloader.getInstance(this.LIZ).clearAllDownloadCache(true, this.LJI);
            return true;
        }
        Downloader.getInstance(this.LIZ).clearAllDownloadCache(true, null);
        return true;
    }

    public DownloaderCleanCommonModule(Context context, String str) {
        super(context, "downloader", "Download", "RESOURCE");
        this.LJI = new HashSet<String>() { // from class: com.aweme.storage.clean.DownloaderCleanCommonModule.1
            {
                add("tools_aigc_core_download_result");
            }
        };
        this.LJFF = str;
    }
}
