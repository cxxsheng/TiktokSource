package X;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.webkit.WebView;
import com.bytedance.android.annie.api.AnnieHelper;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.annie.api.monitor.CommonLifecycle;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.LynxThreadStrategy;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0og2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1486510og2 {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final InterfaceC1614920s19 LIZ() {
        if (C1408260mdp.LIZ.getValue().booleanValue()) {
            return new InterfaceC1614920s19() { // from class: X.0ofw
                public HybridCard LIZ;
                public final Map<String, HybridCard> LIZIZ = new LinkedHashMap();

                @Override // X.InterfaceC1614920s19
                public final void LJFF(C1626990sKc c1626990sKc, String url) {
                    Intrinsics.checkNotNullParameter(url, "url");
                }

                @Override // X.InterfaceC1614920s19
                public final View LIZ() {
                    return this.LIZ;
                }

                @Override // X.InterfaceC1614920s19
                public final boolean LIZIZ() {
                    if (this.LIZ != null) {
                        return true;
                    }
                    return false;
                }

                @Override // X.InterfaceC1614920s19
                public final View LIZLLL() {
                    HybridCard hybridCard = this.LIZ;
                    if (hybridCard != null) {
                        return hybridCard.getHybridView();
                    }
                    return null;
                }

                @Override // X.InterfaceC1614920s19
                public final void release() {
                    Context context;
                    Context context2;
                    Activity activity;
                    HybridCard hybridCard = this.LIZ;
                    if (hybridCard != null) {
                        context = hybridCard.getContext();
                    } else {
                        context = null;
                    }
                    if (context instanceof Activity) {
                        HybridCard hybridCard2 = this.LIZ;
                        if (hybridCard2 != null) {
                            context2 = hybridCard2.getContext();
                        } else {
                            context2 = null;
                        }
                        if ((context2 instanceof Activity) && (activity = (Activity) context2) != null && activity.isFinishing()) {
                            HybridCard hybridCard3 = this.LIZ;
                            if (hybridCard3 != null) {
                                hybridCard3.release();
                            }
                            this.LIZ = null;
                            ((LinkedHashMap) this.LIZIZ).clear();
                        }
                    }
                }

                @Override // X.InterfaceC1614920s19
                public final void loadUrl(String url) {
                    Intrinsics.checkNotNullParameter(url, "url");
                    HybridCard hybridCard = this.LIZ;
                    if (hybridCard != null) {
                        HybridCard.loadSchema$default(hybridCard, AnnieHelper.createH5SchemeByUrl(url), null, 2, null);
                    }
                }

                @Override // X.InterfaceC1614920s19
                public final void LJI(String url, Map<String, ? extends Object> map) {
                    Intrinsics.checkNotNullParameter(url, "url");
                    loadUrl(url);
                }

                @Override // X.InterfaceC1614920s19
                public final void registerMethod(String name, BaseStatefulMethod.Provider provider) {
                    Intrinsics.checkNotNullParameter(name, "name");
                    Intrinsics.checkNotNullParameter(provider, "provider");
                    HybridCard hybridCard = this.LIZ;
                    if (hybridCard != null) {
                        hybridCard.registerMethod(name, provider);
                    }
                }

                @Override // X.InterfaceC1614920s19
                public final <T> void sendJsEvent(String event, T params) {
                    Intrinsics.checkNotNullParameter(event, "event");
                    Intrinsics.checkNotNullParameter(params, "params");
                    HybridCard hybridCard = this.LIZ;
                    if (hybridCard != null) {
                        hybridCard.sendJsEvent(event, params);
                    }
                }

                @Override // X.InterfaceC1614920s19
                public final void LJ(String url, Map map, C1626990sKc c1626990sKc) {
                    Intrinsics.checkNotNullParameter(url, "url");
                    loadUrl(url);
                }

                @Override // X.InterfaceC1614920s19
                public final void LIZJ(Activity activity, final String url, LynxThreadStrategy threadStrategy, final C1486500og1 c1486500og1) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    Intrinsics.checkNotNullParameter(url, "url");
                    Intrinsics.checkNotNullParameter(threadStrategy, "threadStrategy");
                    HybridCard hybridCard = (HybridCard) ((LinkedHashMap) this.LIZIZ).get("card_lynx");
                    if (hybridCard == null) {
                        IBaseBrowserService iBaseBrowserService = (IBaseBrowserService) ServiceManager.LJIIJ(IBaseBrowserService.class);
                        Uri uriCreateLynxSchemeByUrl = AnnieHelper.createLynxSchemeByUrl(url);
                        uriCreateLynxSchemeByUrl.buildUpon().appendQueryParameter("lynx_thread", "0");
                        hybridCard = iBaseBrowserService.getHybridCard(activity, uriCreateLynxSchemeByUrl, new CommonLifecycle(url) { // from class: X.0ofy
                            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                            public final void onLoadSuccess(View view) {
                                C1486500og1 c1486500og12;
                                super.onLoadSuccess(view);
                                if (view != null && (c1486500og12 = this.LIZ) != null) {
                                    c1486500og12.LJFF(view);
                                    c1486500og12.LIZLLL(view);
                                }
                            }

                            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                            public final void onLoadStart(View view, boolean z) {
                                super.onLoadStart(view, z);
                                if (view != null) {
                                    C1486500og1 c1486500og12 = this.LIZ;
                                }
                            }

                            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                            public final boolean onFallback(int i, String errorMessage) {
                                Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
                                C1486500og1 c1486500og12 = this.LIZ;
                                if (c1486500og12 != null) {
                                    c1486500og12.LIZ();
                                }
                                return super.onFallback(i, errorMessage);
                            }

                            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                            public final void onContainerError(View view, int i, String errorMessage) {
                                C1486500og1 c1486500og12;
                                Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
                                super.onContainerError(view, i, errorMessage);
                                if (view != null && (c1486500og12 = this.LIZ) != null) {
                                    c1486500og12.LJ(view, errorMessage);
                                }
                            }
                        });
                        this.LIZIZ.put("card_lynx", hybridCard);
                    }
                    this.LIZ = hybridCard;
                    Uri uriCreateLynxSchemeByUrl2 = AnnieHelper.createLynxSchemeByUrl(url);
                    uriCreateLynxSchemeByUrl2.buildUpon().appendQueryParameter("lynx_thread", "0");
                    this.LIZ = ((IBaseBrowserService) ServiceManager.LJIIJ(IBaseBrowserService.class)).getHybridCard(activity, uriCreateLynxSchemeByUrl2, new CommonLifecycle(url) { // from class: X.0ofz
                        @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                        public final void onLoadSuccess(View view) {
                            C1486500og1 c1486500og12;
                            super.onLoadSuccess(view);
                            if (view != null && (c1486500og12 = this.LIZ) != null) {
                                c1486500og12.LJFF(view);
                                c1486500og12.LIZLLL(view);
                            }
                        }

                        @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                        public final void onLoadStart(View view, boolean z) {
                            super.onLoadStart(view, z);
                            if (view != null) {
                                C1486500og1 c1486500og12 = this.LIZ;
                            }
                        }

                        @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                        public final boolean onFallback(int i, String errorMessage) {
                            Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
                            C1486500og1 c1486500og12 = this.LIZ;
                            if (c1486500og12 != null) {
                                c1486500og12.LIZ();
                            }
                            return super.onFallback(i, errorMessage);
                        }

                        @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                        public final void onContainerError(View view, int i, String errorMessage) {
                            C1486500og1 c1486500og12;
                            Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
                            super.onContainerError(view, i, errorMessage);
                            if (view != null && (c1486500og12 = this.LIZ) != null) {
                                c1486500og12.LJ(view, errorMessage);
                            }
                        }
                    });
                }

                @Override // X.InterfaceC1614920s19
                public final void LJII(Activity activity, final String url, final IBaseBrowserService.PageFinishedListener pageFinishedListener, final IBaseBrowserService.PageErrorListener pageErrorListener, String sourceSpm) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    Intrinsics.checkNotNullParameter(url, "url");
                    Intrinsics.checkNotNullParameter(sourceSpm, "sourceSpm");
                    HybridCard hybridCard = (HybridCard) ((LinkedHashMap) this.LIZIZ).get("card_h5");
                    if (hybridCard == null) {
                        hybridCard = ((IBaseBrowserService) ServiceManager.LJIIJ(IBaseBrowserService.class)).getHybridCard(activity, AnnieHelper.createH5SchemeByUrl(url), new CommonLifecycle() { // from class: X.0ofv
                            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                            public final void onLoadSuccess(View view) {
                                super.onLoadSuccess(view);
                                IBaseBrowserService.PageFinishedListener pageFinishedListener2 = pageFinishedListener;
                                if (pageFinishedListener2 != null) {
                                    Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.webkit.WebView");
                                    pageFinishedListener2.onPageFinished((WebView) view, url);
                                }
                            }

                            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                            public final void onLoadFail(View view, String str, String str2) {
                                IBaseBrowserService.PageErrorListener pageErrorListener2;
                                super.onLoadFail(view, str, str2);
                                if (view != null && (pageErrorListener2 = pageErrorListener) != null) {
                                    WebView webView = (WebView) view;
                                    if (str == null) {
                                        str = "";
                                    }
                                    if (str2 == null) {
                                        str2 = "";
                                    }
                                    pageErrorListener2.onReceiveError(webView, str, str2);
                                }
                            }
                        });
                        this.LIZIZ.put("card_h5", hybridCard);
                    }
                    this.LIZ = hybridCard;
                }
            };
        }
        return new C1486590ogA();
    }
}
