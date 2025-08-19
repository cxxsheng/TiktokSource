package X;

import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.annie.api.monitor.CommonLifecycle;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.browser.webview.fragment.BaseWebDialogFragment;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ActivityUtil;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.platform.IMiddlewareHostAction;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* renamed from: X.0oYa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public abstract class AbstractC1481890oYa implements InterfaceC1481940oYf, InterfaceC1449530niO {
    public BaseWebDialogFragment createPopupFragment(Uri uri) {
        return null;
    }

    public String getUrlByMap(Map<String, String> map) {
        return null;
    }

    public boolean showPopup(Context context, LiveDialogFragment liveDialogFragment) {
        return false;
    }

    public boolean useAnnie(Uri uri) {
        String queryParameter = uri.getQueryParameter("engine_type");
        if (TextUtils.equals(queryParameter, "old")) {
            return false;
        }
        if (TextUtils.equals(queryParameter, "new")) {
            return true;
        }
        return new SSettingKey<Boolean>() { // from class: X.0oYe
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue();
    }

    private boolean enqueueInterceptor(Uri uri) {
        String str = (String) ((HashMap) C5790027l.LIZ(uri)).get("need_enqueue");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enqueueInterceptor: needEnqueue ");
        sb.append(str);
        ALogger.i("BaseHybridHandler", StringBuilderCache.release(sb));
        if (new SSettingKey<Integer>() { // from class: X.04TT
        }.getValue().intValue() > 0 && !TextUtils.isEmpty(str) && TextUtils.equals(str, ProfileManager.VERSION)) {
            return true;
        }
        return false;
    }

    public boolean handlePopupSchema(Context context, Uri uri) {
        return handlePopupSchemaWithOrientationChange(context, uri, null, null);
    }

    @Override // X.InterfaceC1481940oYf
    public IHybridComponent createPopupFragment(Uri uri, Context context) {
        String url = getUrl(uri);
        if (uri == null || StringUtils.isEmpty(url)) {
            return null;
        }
        String queryParameter = uri.getQueryParameter("type");
        if (queryParameter == null) {
            queryParameter = "";
        }
        int iHashCode = queryParameter.hashCode();
        if (iHashCode != 106852524) {
            if (iHashCode == 110066619) {
                queryParameter.equals("fullscreen");
            }
        } else if (queryParameter.equals("popup")) {
            return ((IBaseBrowserService) ServiceManager.getService(IBrowserService.class)).showHybridDialog(context, uri, null);
        }
        return null;
    }

    public boolean handlePopupSchemaDefault(Context context, Uri uri, Context context2) {
        return showPopup(context2, createPopupFragment(uri));
    }

    public void reportTaskTrace(InterfaceC1481910oYc interfaceC1481910oYc, String str, HashMap<String, String> map) {
        if (interfaceC1481910oYc != null && !TextUtils.isEmpty(str)) {
            interfaceC1481910oYc.cv(str, map);
        }
    }

    public static int optInt(Uri uri, String str, int i) throws NumberFormatException {
        try {
            String queryParameter = uri.getQueryParameter(str);
            Objects.requireNonNull(queryParameter);
            i = Integer.parseInt(queryParameter);
            return i;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.sc.bas71", "optint3", "java/lang/Exception", ProfileManager.VERSION);
            return i;
        }
    }

    public static String optString(Uri uri, String str, String str2) {
        try {
            String queryParameter = uri.getQueryParameter(str);
            Objects.requireNonNull(queryParameter);
            return queryParameter;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.sc.bas71", "optstr", "java/lang/Exception", ProfileManager.VERSION);
            return str2;
        }
    }

    public boolean handlePopupSchemaWithOrientationChange(final Context context, final Uri uri, final DialogInterface.OnDismissListener onDismissListener, final Bundle bundle) {
        if (TextUtils.equals(optString(uri, "orientation", ""), "portrait")) {
            RxBus.LIZJ().LIZ(new C1139804Rd(1, "source_vs_lynx", 0));
            TransmitHandler transmitHandler = new TransmitHandler();
            QmiHandler.setName2(transmitHandler, "BaseHybridHandler_handlePopupSchemaWithOrientationChange_handler");
            transmitHandler.postDelayed(new Runnable() { // from class: X.0oYd
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$handlePopupSchemaWithOrientationChange$0(context, uri, onDismissListener, bundle);
                }
            }, 500L);
            return true;
        }
        return lambda$handlePopupSchemaWithOrientationChange$0(context, uri, onDismissListener, bundle);
    }

    /* renamed from: handlePopupSchema, reason: merged with bridge method [inline-methods] */
    public boolean lambda$handlePopupSchemaWithOrientationChange$0(Context context, Uri uri, DialogInterface.OnDismissListener onDismissListener, Bundle bundle) {
        boolean z;
        C1481970oYi c1481970oYi;
        if (optInt(uri, "is_will_finish", 0) == 1) {
            z = true;
        } else {
            z = false;
        }
        if (C1481610oY8.LIZ().booleanValue()) {
            c1481970oYi = new C1481970oYi();
        } else {
            c1481970oYi = null;
        }
        if (TextUtils.equals(optString(uri, "orientation", ""), "portrait")) {
            RxBus.LIZJ().LIZ(new C1139804Rd(1, "source_vs_lynx", 0));
        }
        if (c1481970oYi != null) {
            c1481970oYi.LIZJ = uri;
            c1481970oYi.LIZLLL("OPEN_CONTAINER_START");
        }
        Context contextLIZJ = ActivityUtil.LIZJ(context, z);
        if (contextLIZJ == null) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("当前有效的activity为: ");
        sb.append(contextLIZJ);
        ALogger.i("BaseHybridHandler", StringBuilderCache.release(sb));
        if (enqueueInterceptor(uri)) {
            return handlePopupSchemaEnqueue(uri, c1481970oYi, contextLIZJ, bundle, onDismissListener);
        }
        return handlePopupSchemaNormal(uri, c1481970oYi, contextLIZJ, bundle, onDismissListener);
    }

    private boolean handlePopupSchemaNormal(final Uri uri, final C1481970oYi c1481970oYi, Context context, Bundle bundle, DialogInterface.OnDismissListener onDismissListener) {
        if ((useAnnie(uri) || C1722906i8.LIZ.getValue().booleanValue()) && ((IBaseBrowserService) ServiceManager.getService(IBrowserService.class)).showHybridDialog(context, uri, new CommonLifecycle() { // from class: X.0oYj
            public View LIZ;

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onPrepareComponentStart() {
                C1481970oYi c1481970oYi2 = c1481970oYi;
                if (c1481970oYi2 != null) {
                    c1481970oYi2.LIZLLL("PREPARE_COMPONENT");
                }
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onLoadSuccess(View view) {
                C1481970oYi c1481970oYi2 = c1481970oYi;
                if (c1481970oYi2 != null) {
                    c1481970oYi2.LIZLLL("ON_PAGE_FINISH");
                    c1481970oYi2.LJI();
                }
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onLoadStart(View view, boolean z) {
                C1481970oYi c1481970oYi2 = c1481970oYi;
                if (c1481970oYi2 != null) {
                    c1481970oYi2.LIZLLL("LOAD_URL");
                }
                if (uri.getQueryParameter("ec_register_lynx_lifecycle") != null) {
                    IMiddlewareHostAction iMiddlewareHostAction = (IMiddlewareHostAction) ServiceManager.getService(IMiddlewareHostAction.class);
                    if (view != null) {
                        this.LIZ = view;
                    }
                    if (iMiddlewareHostAction != null) {
                        iMiddlewareHostAction.notifyECHalfPageStart(uri, this.LIZ, Boolean.valueOf(z));
                    }
                }
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onAttachView(View view, IHybridComponent.HybridType hybridType, String str) {
                super.onAttachView(view, hybridType, str);
                this.LIZ = view;
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onPrepareInitDataStart(String str, String str2, boolean z) {
                C1481970oYi c1481970oYi2 = c1481970oYi;
                if (c1481970oYi2 != null) {
                    c1481970oYi2.LIZLLL("PREPARE_DATA");
                }
            }
        }, bundle, onDismissListener) != null) {
            return true;
        }
        return showPopup(context, createPopupFragment(uri));
    }

    private boolean handlePopupSchemaEnqueue(Uri uri, C1481970oYi c1481970oYi, Context context, Bundle bundle, DialogInterface.OnDismissListener onDismissListener) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handlePopupSchemaEnqueue: uri ");
        sb.append(uri);
        ALogger.i("BaseHybridHandler", StringBuilderCache.release(sb));
        HashMap<String, String> map = new HashMap<>();
        map.put("uri", uri.toString());
        InterfaceC1481910oYc interfaceC1481910oYc = (InterfaceC1481910oYc) C1486650ogG.LIZ(C1635900sYz.LJIIJ().LIZ, InterfaceC1481910oYc.class);
        if (interfaceC1481910oYc != null) {
            ALogger.i("BaseHybridHandler", "handlePopupSchemaEnqueue:Profit.getTaskCenterService().addPanel ");
            reportTaskTrace(interfaceC1481910oYc, "handle_popup_schema", map);
            interfaceC1481910oYc.WU(context, uri, bundle, new C1481900oYb(this, interfaceC1481910oYc, map, onDismissListener));
            return true;
        }
        ALogger.e("BaseHybridHandler", "handlePopupSchemaEnqueue:Profit.getTaskCenterService() == null---handlePopupSchemaNormal ");
        return handlePopupSchemaNormal(uri, c1481970oYi, context, bundle, onDismissListener);
    }
}
