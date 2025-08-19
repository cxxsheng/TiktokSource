package com.byted.mgl.merge.ext.engine.sonic.loader;

import android.net.Uri;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sonic.base.SonicApp;
import com.bytedance.sonic.base.service.io.ISonicResolver;
import com.bytedance.sonic.base.service.io.SonicLoaderService;
import com.tt.miniapp.jsbridge.JsLoaderBase;
import kotlin.jvm.internal.ALambdaS180S1200000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class SonicLoader implements SonicLoaderService {
    public final String TAG;
    public final JsLoaderBase jsLoaderBase;

    @Override // com.bytedance.sonic.base.service.SonicService
    public void onDestroy() {
        SonicLoaderService.DefaultImpls.onDestroy(this);
    }

    @Override // com.bytedance.sonic.base.service.SonicService
    public void onPause() {
        SonicLoaderService.DefaultImpls.onPause(this);
    }

    @Override // com.bytedance.sonic.base.service.SonicService
    public void onResume() {
        SonicLoaderService.DefaultImpls.onResume(this);
    }

    @Override // com.bytedance.sonic.base.service.SonicService
    public void onInit(SonicApp sonicApp) {
        SonicLoaderService.DefaultImpls.onInit(this, sonicApp);
    }

    public SonicLoader(JsLoaderBase jsLoaderBase) {
        Intrinsics.checkNotNullParameter(jsLoaderBase, "jsLoaderBase");
        this.jsLoaderBase = jsLoaderBase;
        this.TAG = "SonicLoader";
    }

    @Override // com.bytedance.sonic.base.service.io.SonicLoaderService
    public byte[] loadSync(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        if (path.length() == 0) {
            return null;
        }
        return this.jsLoaderBase.loadPkgFileData(path, true, false).getOrThrow().data;
    }

    @Override // com.bytedance.sonic.base.service.io.SonicLoaderService
    public Uri loadMedia(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        Uri uriLoadMedia = this.jsLoaderBase.loadMedia(url);
        if (uriLoadMedia == null) {
            String str = this.TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("loadMedia null result, url:");
            sb.append(url);
            BdpLogger.e(str, StringBuilderCache.release(sb));
            return null;
        }
        return uriLoadMedia;
    }

    @Override // com.bytedance.sonic.base.service.io.SonicLoaderService
    public void load(String path, ISonicResolver info) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(info, "info");
        BdpLogger.i(this.TAG, "loader_load: ", path);
        this.jsLoaderBase.asyncLoadPkgFile(path).map(new ALambdaS180S1200000_11(info, this, path, 0)).start();
    }

    @Override // com.bytedance.sonic.base.service.io.SonicLoaderService
    public void loadUrl(String url, ISonicResolver resolver) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(resolver, "resolver");
        BdpLogger.i(this.TAG, "loader_loadUrl: ", url);
        this.jsLoaderBase.asyncLoadUrl(url).map(new ALambdaS180S1200000_11(resolver, this, url, 1)).start();
    }
}
