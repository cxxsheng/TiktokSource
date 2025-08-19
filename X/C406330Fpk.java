package X;

import com.bytedance.android.gamecp.common.setting.SettingKey;
import com.bytedance.gamecenter.base.multicdn.GDownloadMultiCDNConfig;
import java.util.ArrayList;

/* renamed from: X.0Fpk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C406330Fpk extends SettingKey<GDownloadMultiCDNConfig> {
    public static final C406330Fpk LIZ = new C406330Fpk();

    public C406330Fpk() {
        super("live_gamecp_download_sup_multi_cdn_abtest", "下载链路支持多cdn竞速下载", new GDownloadMultiCDNConfig(0, new ArrayList()), new GDownloadMultiCDNConfig(0, new ArrayList()));
    }
}
