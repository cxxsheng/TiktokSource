package X;

import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.ss.android.excitingvideo.jsbridge.IJsBridge;
import com.ss.android.excitingvideo.jsbridge.IJsBridgeMethod;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.18tQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public abstract class AbstractC21469718tQ extends AbstractC1506330pC0 {
    public abstract IJsBridgeMethod LIZIZ();

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC21469718tQ(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, final InterfaceC537170KvI iReturn) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        LIZIZ().handle(params, new IJsBridge() { // from class: X.18tP
            @Override // com.ss.android.excitingvideo.jsbridge.IJsBridge
            public final Context getContext() {
                return this.LIZ.getContext();
            }

            @Override // com.ss.android.excitingvideo.jsbridge.IJsBridge
            public final void invokeJsCallback(JSONObject jSONObject) {
                iReturn.onRawSuccess(jSONObject);
            }

            @Override // com.ss.android.excitingvideo.jsbridge.IJsBridge
            public final void sendJsEvent(String str, JSONObject jSONObject) {
                if (str == null || jSONObject == null) {
                    return;
                }
                this.LIZ.sendEvent(str, jSONObject);
            }
        });
    }
}
