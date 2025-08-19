package X;

import com.bytedance.bdp.app.miniapp.pkg.config.AppConfig;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;

/* renamed from: X.0IYi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public interface InterfaceC472570IYi {
    void onAppConfigReady(AppConfig appConfig);

    void onAppExit(int i);

    void onFirstPaint();

    void onLaunchError(int i, String str);

    void onLaunchSuccess();

    void onMetaReady(MetaInfo metaInfo);
}
