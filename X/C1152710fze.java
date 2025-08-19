package X;

import O.O;
import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.core.model.context.IContextProvider;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckycat.impl.browser.LuckyCatBrowserActivity;
import com.bytedance.ug.sdk.luckycat.impl.lynx.LuckyCatLynxActivity;
import com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogAdapterCatConfig;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0fze, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1152710fze implements ILuckyDogAdapterCatConfig {
    public static final C1152710fze LIZ = new C1152710fze();

    @Override // com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogAdapterCatConfig
    public final String getCurrentLuckyCatUrl(Activity activity) {
        BulletContext bulletContext;
        String string;
        ISchemaData schemaData;
        Uri originUrl;
        IContextProvider provider;
        IBulletContainer iBulletContainer;
        if (activity == null) {
            LuckyDogLogger.i("LuckyDogAdapterCatConfig", "getCurrentLuckyCatUrl() topActivity为空，return");
            return "";
        }
        String queryParameter = null;
        if (activity instanceof LuckyCatBrowserActivity) {
            LuckyDogLogger.i("LuckyDogAdapterCatConfig", "getCurrentLuckyCatUrl() 为LuckyCatBrowserActivity页面");
            C1157030g6c c1157030g6c = ((LuckyCatBrowserActivity) activity).u;
            if (c1157030g6c instanceof C1157030g6c) {
                queryParameter = c1157030g6c.g;
            }
        } else if (activity instanceof LuckyCatLynxActivity) {
            LuckyDogLogger.i("LuckyDogAdapterCatConfig", "getCurrentLuckyCatUrl() LuckyCatLynxActivity页面");
            queryParameter = ((LuckyCatLynxActivity) activity).getCurUrl();
        } else if (activity instanceof AbsBulletContainerActivity) {
            LuckyDogLogger.i("LuckyDogAdapterCatConfig", "getCurrentLuckyCatUrl() 为ug容器");
            try {
                ContextProviderFactory contextProviderFactory = ((AbsBulletContainerActivity) activity).getContextProviderFactory();
                if (contextProviderFactory != null && (provider = contextProviderFactory.getProvider(IBulletContainer.class)) != null && (iBulletContainer = (IBulletContainer) provider.provideInstance()) != null) {
                    bulletContext = iBulletContainer.getBulletContext();
                } else {
                    bulletContext = null;
                }
                if (bulletContext == null || (schemaData = bulletContext.getSchemaData()) == null || (originUrl = schemaData.getOriginUrl()) == null) {
                    string = null;
                } else {
                    string = originUrl.toString();
                }
                LuckyDogLogger.i("LuckyDogAdapterCatConfig", O.C("getCurrentLuckyCatUrl() 为ug容器，oriUrl = ", string));
                if (string != null) {
                    queryParameter = Uri.parse(string).getQueryParameter("surl");
                    if (TextUtils.isEmpty(queryParameter)) {
                        queryParameter = Uri.parse(string).getQueryParameter("url");
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.lu.luc14", "gculuc1cat3ur", "java/lang/Throwable", ProfileManager.VERSION);
                LuckyDogLogger.i("LuckyDogAdapterCatConfig", th.getLocalizedMessage());
            }
        }
        LuckyDogLogger.i("LuckyDogAdapterCatConfig", O.C("getCurrentLuckyCatUrl() return，url = ", queryParameter));
        if (queryParameter == null) {
            return "";
        }
        return queryParameter;
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogAdapterCatConfig
    public final void sendEventToLuckyCatWebView(String str, JSONObject jSONObject) throws JSONException {
        C0WDG.LIZ.LJIIIIZZ(str, jSONObject);
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogAdapterCatConfig
    public final void sendEventToLynxView(final String str, final JSONObject jSONObject) {
        if (str == null) {
            return;
        }
        Activity topActivity = ActivityStack.getTopActivity();
        if (topActivity instanceof AbsBulletContainerActivity) {
            try {
                ((AbsBulletContainerActivity) topActivity).onEvent(new IEvent() { // from class: X.0fzg
                    @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                    public final String getName() {
                        return str;
                    }

                    @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                    public final Object getParams() {
                        return jSONObject;
                    }
                });
                return;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.lu.luc14", "senetlyv", "java/lang/Throwable", ProfileManager.VERSION);
                ALog.e("LuckyDogAdapterCatConfig", th.getLocalizedMessage(), th);
                return;
            }
        }
        C1155940g4r.LJIIIIZZ(str, jSONObject);
    }
}
