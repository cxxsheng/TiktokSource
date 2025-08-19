package X;

import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecenter.base.GameCenterBase;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.GameCenterRouteCertDataUtil;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameHostDownLoadService;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.11Pa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public abstract class AbstractC19537111Pa extends AbstractC1506330pC0 implements C11N4 {
    public C11OZ a;

    public abstract void LIZIZ(Context context, JSONObject jSONObject, InterfaceC537170KvI interfaceC537170KvI);

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        } else if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        C11OZ c11oz = this.a;
        if (c11oz != null) {
            c11oz.LIZLLL();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
        C11OZ c11oz = this.a;
        if (c11oz != null) {
            c11oz.LIZ.LJ();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        C11OZ c11oz;
        if (getContext() != null && (c11oz = this.a) != null) {
            c11oz.LJ(getContext());
        }
    }

    @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.IReleasable, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
    public final void release() {
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle;
        try {
            if (this.a != null && getContext() != null) {
                Object context = getContext();
                if ((context instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) context) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
                    lifecycle.removeObserver(this);
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.gam66", "rel", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC19537111Pa(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
    }

    public final void init(Context context) {
        C11NS c11ns = new C11NS();
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        c11ns.LIZIZ = String.valueOf(appContextManager.getAppId());
        c11ns.LIZ = appContextManager.getAppName();
        c11ns.LIZLLL = GameCenterRouteCertDataUtil.LIZ;
        c11ns.LJ = GameCenterRouteCertDataUtil.LIZIZ;
        GameCenterBase.LJIIIIZZ().LJIIIZ(context, C19534811Od.LIZ.LIZ(), new C11NR(c11ns));
        this.a = new C11OZ(context, this);
    }

    @Override // X.C11N4
    public final void LJ(String str, JSONObject jSONObject) {
        if (str != null && jSONObject != null) {
            if (Intrinsics.areEqual("app_ad_event", str)) {
                String strOptString = jSONObject.optString("status");
                if (Intrinsics.areEqual("download_start", strOptString) || Intrinsics.areEqual("jump_install", strOptString)) {
                    return;
                }
            }
            sendEvent(str, jSONObject);
            ((IMergeMiniGameHostDownLoadService) ServiceManager.get().getService(IMergeMiniGameHostDownLoadService.class)).miniGameEvent(str, jSONObject);
        }
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        try {
            Context context = getContext();
            if (context == null) {
                return;
            }
            if (this.a == null) {
                init(context);
                if (getContext() != null) {
                    Object context2 = getContext();
                    if ((context2 instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) context2) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
                        lifecycle.addObserver(this);
                    }
                }
            }
            JSONObject jSONObjectOptJSONObject = params.optJSONObject("data");
            if (jSONObjectOptJSONObject == null) {
                return;
            }
            LIZIZ(context, jSONObjectOptJSONObject, iReturn);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.gam66", "h", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
