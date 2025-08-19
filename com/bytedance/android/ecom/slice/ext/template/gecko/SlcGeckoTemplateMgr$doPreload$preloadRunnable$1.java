package com.bytedance.android.ecom.slice.ext.template.gecko;

import X.C1896850zLs;
import com.bytedance.android.ecom.arch.slice.debug.SlcDebug;
import com.bytedance.android.ecom.arch.slice.utils.SlcLogUtil;
import com.bytedance.android.ecom.slice.ext.template.gecko.loader.SlcGeckoLoaderHelper;
import com.bytedance.android.ecom.slice.ext.template.gecko.loader.SlcGeckoTemplateCache;
import com.bytedance.android.ecom.slice.ext.template.gecko.loader.SlcTemplateLoadContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.Forest;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS921S0100000_37;

/* loaded from: classes32.dex */
public final class SlcGeckoTemplateMgr$doPreload$preloadRunnable$1 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ Function0 a;
    public final /* synthetic */ String b;
    public final /* synthetic */ Map c;
    public final /* synthetic */ Forest d;

    @Override // java.lang.Runnable
    public final void run() {
        SlcGeckoChannelPreloadInfo slcGeckoChannelPreloadInfo = (SlcGeckoChannelPreloadInfo) this.a.invoke();
        List<SlcTemplatePreloadInfo> preloadList = slcGeckoChannelPreloadInfo.getPreloadList();
        if (preloadList != null && !preloadList.isEmpty()) {
            SlcGeckoTemplateCache slcGeckoTemplateCache = SlcGeckoTemplateMgr.LJI;
            slcGeckoTemplateCache.LJ.put(this.b, slcGeckoChannelPreloadInfo);
            for (final SlcTemplatePreloadInfo slcTemplatePreloadInfo : slcGeckoChannelPreloadInfo.getPreloadList()) {
                final String url = slcTemplatePreloadInfo.getUrl();
                if (url != null) {
                    SlcGeckoTemplateMgr slcGeckoTemplateMgr = SlcGeckoTemplateMgr.INSTANCE;
                    if (SlcGeckoTemplateMgr.LJI.LIZ(url) == null) {
                        Runnable runnable = new Runnable() { // from class: com.bytedance.android.ecom.slice.ext.template.gecko.SlcGeckoTemplateMgr$doPreload$preloadRunnable$1$run$1
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                String templateNameByUrl;
                                try {
                                    String name = slcTemplatePreloadInfo.getName();
                                    if (name != null && name.length() != 0) {
                                        templateNameByUrl = slcTemplatePreloadInfo.getName();
                                    } else {
                                        templateNameByUrl = SlcGeckoLoaderHelper.INSTANCE.getTemplateNameByUrl(url);
                                    }
                                    if (templateNameByUrl.length() > 0) {
                                        SlcTemplateLoadContext slcTemplateLoadContext = new SlcTemplateLoadContext(this.a.b, true, url, templateNameByUrl, "", C1896850zLs.LIZ(false, false, 7));
                                        SlcGeckoTemplateMgr$doPreload$preloadRunnable$1 slcGeckoTemplateMgr$doPreload$preloadRunnable$1 = this.a;
                                        slcTemplateLoadContext.LIZ = slcGeckoTemplateMgr$doPreload$preloadRunnable$1.c;
                                        SlcGeckoTemplateMgr.INSTANCE.LIZIZ(slcGeckoTemplateMgr$doPreload$preloadRunnable$1.d, slcTemplateLoadContext, true);
                                    }
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.a.eco.sl.ext2.tem.ge.SlcGeckoTemplateMgr$doPreload$preloadRunnable$1$run$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                    SlcLogUtil.INSTANCE.e(new ALambdaS921S0100000_37(e, 22));
                                    SlcDebug.ensureNotReachHere(e, e.getMessage());
                                }
                            }
                        };
                        slcGeckoTemplateMgr.getClass();
                        SlcGeckoTemplateMgr.LIZJ.execute(runnable);
                    }
                }
            }
        }
    }

    public SlcGeckoTemplateMgr$doPreload$preloadRunnable$1(Forest forest, String str, Map map, Function0 function0) {
        this.a = function0;
        this.b = str;
        this.c = map;
        this.d = forest;
    }
}
