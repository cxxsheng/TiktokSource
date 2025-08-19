package X;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.webkit.WebView;
import com.android.ttcjpaysdk.ktextension.CJSchemaExtensionKt;
import com.bytedance.android.anniex.web.AnnieXWebKit;
import com.bytedance.android.anniex.web.api.AnnieXWebApi;
import com.bytedance.android.anniex.web.api.AnnieXWebModelBuilder;
import com.bytedance.android.anniex.web.api.IAnnieXWebLifecycle;
import com.bytedance.android.anniex.web.model.AnnieXWebModel;
import com.bytedance.caijing.sdk.infra.base.api.container.annieXCard.CJAnnieWebCardContext;
import com.bytedance.caijing.sdk.infra.base.api.container.annieXCard.CJAnnieWebCardModel;
import com.bytedance.caijing.sdk.infra.base.api.container.annieXCard.ICJAnnieWebCard;
import com.bytedance.caijing.sdk.infra.base.api.container.annieXCard.ICJAnnieWebCardFactory;
import com.bytedance.caijing.sdk.infra.base.api.container.annieXCard.ICJAnnieXWebCardLifeCycle;
import com.bytedance.caijing.sdk.infra.base.api.container.dependency.depend.IBaseCtxDepend;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0phW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1525870phW implements ICJAnnieWebCardFactory {
    public final CJAnnieWebCardContext a;
    public final CJAnnieWebCardModel b;
    public AnnieXWebModel c;

    @Override // com.bytedance.caijing.sdk.infra.base.api.container.IRelease
    public final void release() {
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.container.annieXCard.ICJAnnieWebCardFactory
    public final ICJAnnieWebCard getWebCard() {
        if (this.c == null) {
            this.c = LIZLLL(this.b);
        }
        return new ICJAnnieWebCard() { // from class: X.0phV
            public final AnnieXWebKit a;

            @Override // com.bytedance.caijing.sdk.infra.base.api.container.annieXCard.ICJAnnieWebCard
            public final boolean isPreRender() {
                return false;
            }

            @Override // com.bytedance.caijing.sdk.infra.base.api.container.annieXCard.ICJAnnieWebCard
            public final View getWebView() {
                return this.a.getWebView();
            }

            @Override // com.bytedance.caijing.sdk.infra.base.api.container.annieXCard.ICJAnnieWebCard
            public final void onHide() {
                this.a.onHide();
            }

            @Override // com.bytedance.caijing.sdk.infra.base.api.container.annieXCard.ICJAnnieWebCard
            public final void onShow() {
                this.a.onShow();
            }

            @Override // com.bytedance.caijing.sdk.infra.base.api.container.IRelease
            public final void release() {
                this.a.destroy();
            }

            @Override // com.bytedance.caijing.sdk.infra.base.api.container.annieXCard.ICJAnnieWebCard
            public final String getContainerID() {
                AnnieXWebModel annieXWebModel = this.b.c;
                if (annieXWebModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("annieXWebModel");
                    annieXWebModel = null;
                }
                return annieXWebModel.d;
            }

            @Override // com.bytedance.caijing.sdk.infra.base.api.container.dependency.ICJContextProvider
            public final <T extends IBaseCtxDepend> void removeCtx(Class<T> clazz) {
                Intrinsics.checkNotNullParameter(clazz, "clazz");
                this.a.getContextProviderFactory().removeProvider(clazz);
            }

            @Override // com.bytedance.caijing.sdk.infra.base.api.container.annieXCard.ICJAnnieWebCard
            public final void setWindowProps(Map<String, ? extends Object> map) {
                if (map == null) {
                    return;
                }
                this.a.updateGlobalProps(map);
            }

            {
                this.a = AnnieXWebApi.INSTANCE.createWebView(this.b.a.getContext(), "cj_web_card");
            }

            @Override // com.bytedance.caijing.sdk.infra.base.api.container.dependency.ICJContextProvider
            public final <T extends IBaseCtxDepend> T getCtx(Class<T> clazz) {
                Intrinsics.checkNotNullParameter(clazz, "clazz");
                return (T) this.a.getContextProviderFactory().provideInstance(clazz);
            }

            @Override // com.bytedance.caijing.sdk.infra.base.api.container.annieXCard.ICJAnnieWebCard
            public final void loadUrl(final ICJAnnieXWebCardLifeCycle iCJAnnieXWebCardLifeCycle) {
                AnnieXWebKit annieXWebKit = this.a;
                Context context = this.b.a.getContext();
                this.b.getClass();
                IAnnieXWebLifecycle iAnnieXWebLifecycle = new IAnnieXWebLifecycle() { // from class: X.0plR
                    @Override // com.bytedance.android.anniex.web.api.IAnnieXWebLifecycle
                    public final void onLoadStart(String str, WebView webView) {
                        ICJAnnieXWebCardLifeCycle iCJAnnieXWebCardLifeCycle2 = iCJAnnieXWebCardLifeCycle;
                        if (iCJAnnieXWebCardLifeCycle2 != null) {
                            iCJAnnieXWebCardLifeCycle2.onLoadStart(str, webView);
                        }
                    }

                    @Override // com.bytedance.android.anniex.web.api.IAnnieXWebLifecycle
                    public final void onLoadUriSuccess(String str, WebView webView) {
                        ICJAnnieXWebCardLifeCycle iCJAnnieXWebCardLifeCycle2 = iCJAnnieXWebCardLifeCycle;
                        if (iCJAnnieXWebCardLifeCycle2 != null) {
                            iCJAnnieXWebCardLifeCycle2.onLoadUriSuccess(str, webView);
                        }
                    }

                    @Override // com.bytedance.android.anniex.web.api.IAnnieXWebLifecycle
                    public final void onRuntimeReady(String str, WebView webView) {
                        ICJAnnieXWebCardLifeCycle iCJAnnieXWebCardLifeCycle2 = iCJAnnieXWebCardLifeCycle;
                        if (iCJAnnieXWebCardLifeCycle2 != null) {
                            iCJAnnieXWebCardLifeCycle2.onRuntimeReady(str, webView);
                        }
                    }

                    @Override // com.bytedance.android.anniex.web.api.IAnnieXWebLifecycle
                    public final void onViewDestroy(String str, WebView webView, Throwable th) {
                        ICJAnnieXWebCardLifeCycle iCJAnnieXWebCardLifeCycle2 = iCJAnnieXWebCardLifeCycle;
                        if (iCJAnnieXWebCardLifeCycle2 != null) {
                            iCJAnnieXWebCardLifeCycle2.onViewDestroy(str, webView, th);
                        }
                    }

                    @Override // com.bytedance.android.anniex.web.api.IAnnieXWebLifecycle
                    public final void onLoadFail(String str, WebView webView, Throwable e) {
                        Intrinsics.checkNotNullParameter(e, "e");
                        ICJAnnieXWebCardLifeCycle iCJAnnieXWebCardLifeCycle2 = iCJAnnieXWebCardLifeCycle;
                        if (iCJAnnieXWebCardLifeCycle2 != null) {
                            iCJAnnieXWebCardLifeCycle2.onLoadFail(str, webView, e);
                        }
                    }
                };
                AnnieXWebModel annieXWebModel = this.b.c;
                if (annieXWebModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("annieXWebModel");
                    annieXWebModel = null;
                }
                annieXWebKit.loadUri(context, iAnnieXWebLifecycle, annieXWebModel, new ContextProviderFactory());
            }

            @Override // com.bytedance.caijing.sdk.infra.base.api.container.dependency.ICJContextProvider
            public final <T extends IBaseCtxDepend> void putCtx(Class<T> clazz, T t2) {
                Intrinsics.checkNotNullParameter(clazz, "clazz");
                this.a.getContextProviderFactory().registerHolder(clazz, t2);
            }

            @Override // com.bytedance.caijing.sdk.infra.base.api.container.annieXCard.ICJAnnieWebCard
            public final void sendEvent(String eventName, Object obj) {
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                this.a.sendEvent(eventName, obj);
            }
        };
    }

    public static AnnieXWebModel LIZLLL(CJAnnieWebCardModel cJAnnieWebCardModel) {
        Set<String> queryParameterNames;
        List<String> listFilterNotNull;
        Intrinsics.checkNotNullParameter(cJAnnieWebCardModel, "<this>");
        String queryParameter = CJSchemaExtensionKt.getQueryParameter(cJAnnieWebCardModel.getSchema(), "url");
        if (queryParameter == null) {
            queryParameter = "";
        }
        AnnieXWebModel annieXWebModelLIZIZ = AnnieXWebModelBuilder.LIZIZ(new AnnieXWebModelBuilder(null, "cj_web_card", null, 5, null), queryParameter, cJAnnieWebCardModel.getGlobalProps(), 112);
        Uri uri = cJAnnieWebCardModel.getUri();
        if (uri != null && (queryParameterNames = uri.getQueryParameterNames()) != null && (listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(queryParameterNames)) != null) {
            for (String str : listFilterNotNull) {
                Map<String, String> mapLIZ = annieXWebModelLIZIZ.LIZ();
                String queryParameter2 = uri.getQueryParameter(str);
                if (queryParameter2 == null) {
                    queryParameter2 = "";
                }
                mapLIZ.put(str, queryParameter2);
            }
        }
        return annieXWebModelLIZIZ;
    }

    public C1525870phW(CJAnnieWebCardContext cardContext, CJAnnieWebCardModel cardModel) {
        Intrinsics.checkNotNullParameter(cardContext, "cardContext");
        Intrinsics.checkNotNullParameter(cardModel, "cardModel");
        this.a = cardContext;
        this.b = cardModel;
        this.c = LIZLLL(cardModel);
    }
}
