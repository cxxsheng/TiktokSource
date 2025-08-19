package X;

import android.net.Uri;
import android.os.Handler;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.model.GeckoModel;
import com.bytedance.forest.utils.LoaderUtils;
import com.bytedance.forest.utils.UriParser;
import com.bytedance.geckox.GeckoGlobalManager;
import com.bytedance.geckox.settings.model.GlobalConfigSettings;
import com.bytedance.ies.android.loki_component.resource.ResourceLoader;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.component.DynamicComponentFetcher;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0qxx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class RunnableC1574500qxx implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C1574480qxv a;
    public final /* synthetic */ Uri b;
    public final /* synthetic */ String c;
    public final /* synthetic */ Handler d;
    public final /* synthetic */ DynamicComponentFetcher.LoadedHandler e;

    public RunnableC1574500qxx(C1574480qxv c1574480qxv, Uri uri, String str, TransmitHandler transmitHandler, DynamicComponentFetcher.LoadedHandler loadedHandler) {
        this.a = c1574480qxv;
        this.b = uri;
        this.c = str;
        this.d = transmitHandler;
        this.e = loadedHandler;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String queryParameter;
        GlobalConfigSettings.ResourceMeta resourceMeta;
        GlobalConfigSettings.CurrentLevelConfig config;
        Map<String, String> prefix2AccessKey;
        String queryParameter2 = this.b.getQueryParameter("channel");
        String queryParameter3 = this.b.getQueryParameter("bundle");
        C1574880qyZ c1574880qyZLIZ = C12ZD.LIZLLL.LIZ();
        if (c1574880qyZLIZ != null && c1574880qyZLIZ.LIZLLL() && (queryParameter2 == null || queryParameter2.length() == 0 || queryParameter3 == null || queryParameter3.length() == 0)) {
            C1574480qxv c1574480qxv = this.a;
            Uri uri = this.b;
            c1574480qxv.getClass();
            String path = uri.getPath();
            String strRelease = "";
            if (path == null) {
                path = "";
            }
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) path, new String[]{"/"}, false, 0, 6, (Object) null);
            if (!listSplit$default.isEmpty() && listSplit$default.size() >= 6) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append('/');
                sb.append((String) listSplit$default.get(1));
                sb.append('/');
                sb.append((String) listSplit$default.get(2));
                sb.append('/');
                sb.append((String) listSplit$default.get(3));
                sb.append('/');
                sb.append((String) listSplit$default.get(4));
                sb.append('/');
                sb.append((String) listSplit$default.get(5));
                strRelease = StringBuilderCache.release(sb);
            }
            GeckoGlobalManager geckoGlobalManagerInst = GeckoGlobalManager.inst();
            Intrinsics.checkNotNullExpressionValue(geckoGlobalManagerInst, "GeckoGlobalManager.inst()");
            GlobalConfigSettings globalSettings = geckoGlobalManagerInst.getGlobalSettings();
            String str = null;
            if (globalSettings != null && (resourceMeta = globalSettings.getResourceMeta()) != null && (config = resourceMeta.getConfig()) != null && (prefix2AccessKey = config.getPrefix2AccessKey()) != null) {
                str = prefix2AccessKey.get(strRelease);
            }
            if (LoaderUtils.INSTANCE.isNotNullOrEmpty(str)) {
                this.a.a = new ResourceLoader(new C1565490qjQ(str, 2));
            }
            GeckoModel channelBundleByPrefix = UriParser.INSTANCE.parseChannelBundleByPrefix(this.c, strRelease);
            if (channelBundleByPrefix != null) {
                queryParameter2 = channelBundleByPrefix.getChannel();
                queryParameter3 = channelBundleByPrefix.getBundle();
            }
        }
        Map<String, C1574560qy3> map = this.a.b;
        String queryParameter4 = this.b.getQueryParameter("surl");
        if (queryParameter4 != null && queryParameter4.length() != 0) {
            queryParameter = this.b.getQueryParameter("surl");
        } else {
            queryParameter = this.c;
        }
        C1574520qxz c1574520qxz = new C1574520qxz(queryParameter, this.b.getQueryParameter("base64"), this.b.getQueryParameter("component_type"), queryParameter2, queryParameter3, map, this.a.c);
        C1574570qy4 c1574570qy4 = new C1574570qy4();
        c1574570qy4.LIZ.LIZIZ = c1574520qxz;
        c1574570qy4.LIZ(new C1574550qy2());
        c1574570qy4.LIZ(new C1574530qy0(this.a.a));
        c1574570qy4.LIZ(new C2334031GHu());
        c1574570qy4.LIZ(new C2334041GHv());
        c1574570qy4.LIZ(new C1574620qy9());
        final InterfaceC1574630qyA interfaceC1574630qyA = this.a.a;
        c1574570qy4.LIZ(new AbstractC1574610qy8(interfaceC1574630qyA) { // from class: X.0qxy
            public final InterfaceC1574630qyA LIZIZ;

            @Override // X.AbstractC1574610qy8
            public final boolean LIZ() {
                C1574520qxz c1574520qxz2;
                Map<String, C1574560qy3> map2;
                C1574520qxz c1574520qxz3 = this.LIZ;
                String str2 = null;
                if (c1574520qxz3 != null) {
                    str2 = c1574520qxz3.LIZLLL;
                }
                if (str2 == null || str2.length() == 0 || (c1574520qxz2 = this.LIZ) == null || (map2 = c1574520qxz2.LIZ) == null || map2.get(str2) == null) {
                    return false;
                }
                return true;
            }

            @Override // X.AbstractC1574610qy8
            public final byte[] LIZIZ() {
                Map<String, C1574560qy3> map2;
                C1574560qy3 c1574560qy3;
                C1574520qxz c1574520qxz2 = this.LIZ;
                if (c1574520qxz2 != null && (map2 = c1574520qxz2.LIZ) != null && (c1574560qy3 = map2.get(c1574520qxz2.LIZLLL)) != null) {
                    Uri templateUri = Uri.parse(c1574560qy3.LIZJ());
                    Intrinsics.checkNotNullExpressionValue(templateUri, "templateUri");
                    boolean z = false;
                    if (Intrinsics.areEqual(templateUri.getScheme(), "sslocal")) {
                        String queryParameter5 = templateUri.getQueryParameter("surl");
                        String queryParameter6 = templateUri.getQueryParameter("base64");
                        C1574520qxz c1574520qxz3 = this.LIZ;
                        if (c1574520qxz3 != null && c1574520qxz3.LJI) {
                            z = true;
                        }
                        C1574520qxz c1574520qxz4 = new C1574520qxz(queryParameter5, queryParameter6, z, 57);
                        C1574570qy4 c1574570qy42 = new C1574570qy4();
                        c1574570qy42.LIZ.LIZIZ = c1574520qxz4;
                        c1574570qy42.LIZ(new C2334041GHv());
                        c1574570qy42.LIZ(new C1574620qy9());
                        return c1574570qy42.LIZ.LIZ();
                    }
                    String strLIZJ = c1574560qy3.LIZJ();
                    String strLIZIZ = c1574560qy3.LIZIZ();
                    C1574520qxz c1574520qxz5 = this.LIZ;
                    if (c1574520qxz5 != null && c1574520qxz5.LJI) {
                        z = true;
                    }
                    C1574520qxz c1574520qxz6 = new C1574520qxz(strLIZJ, strLIZIZ, z, 57);
                    C1574570qy4 c1574570qy43 = new C1574570qy4();
                    c1574570qy43.LIZ.LIZIZ = c1574520qxz6;
                    c1574570qy43.LIZ(new C1574620qy9());
                    c1574570qy43.LIZ(new C1574550qy2());
                    c1574570qy43.LIZ(new C1574530qy0(this.LIZIZ));
                    c1574570qy43.LIZ(new C2334031GHu());
                    c1574570qy43.LIZ(new C2334041GHv());
                    return c1574570qy43.LIZ.LIZ();
                }
                return null;
            }

            {
                Intrinsics.checkNotNullParameter(interfaceC1574630qyA, "resourceLoader");
                this.LIZIZ = interfaceC1574630qyA;
            }
        });
        try {
            final byte[] bArrLIZ = c1574570qy4.LIZ.LIZ();
            this.d.post(new Runnable() { // from class: X.0qy7
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    DynamicComponentFetcher.LoadedHandler loadedHandler = this.a.e;
                    if (loadedHandler != null) {
                        loadedHandler.onComponentLoaded(bArrLIZ, null);
                    }
                }
            });
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.a.loki_lynx.co.LokiDynamicComponentFetcher$loadDynamicComponent$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
            this.d.post(new Runnable() { // from class: X.0qy5
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    DynamicComponentFetcher.LoadedHandler loadedHandler = this.a.e;
                    if (loadedHandler != null) {
                        loadedHandler.onComponentLoaded(null, e);
                    }
                }
            });
        }
    }
}
