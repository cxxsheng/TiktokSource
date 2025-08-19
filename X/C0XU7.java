package X;

import android.app.Activity;
import android.net.Uri;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0XU7, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XU7 extends BulletContainerView implements C0CXT {
    public final ContextProviderFactory a;
    public final C0XU7 b;

    public final ContextProviderFactory getContextProvider() {
        return this.a;
    }

    @Override // X.C0CXT
    public View getView() {
        return this.b;
    }

    @Override // com.bytedance.ies.bullet.ui.common.BulletContainerView, com.bytedance.ies.bullet.ui.common.BulletCardView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.dy.ckl.AwemeLynxView", "com_ss_android_ugc_dynamic_cklynx_AwemeLynxView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJJ(C1570650qrk c1570650qrk, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        loadUri(uri, null, this.a, c1570650qrk);
    }

    @Override // X.C0CXT
    public final void sendEvent(final String name, final Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(name, "name");
        super.onEvent(new IEvent(name, map) { // from class: X.01Z3
            public final String LIZ;
            public final Object LIZIZ;

            @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
            public final String getName() {
                return this.LIZ;
            }

            @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
            public final Object getParams() {
                return this.LIZIZ;
            }

            {
                this.LIZ = name;
                JSONObject jSONObject = new JSONObject();
                if (map != null) {
                    for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
                        jSONObject.put(entry.getKey(), entry.getValue());
                    }
                }
                this.LIZIZ = jSONObject;
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0XU7(ContextProviderFactory contextProvider, Activity activity) {
        super(activity, null, 0);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(contextProvider, "contextProvider");
        this.a = contextProvider;
        this.b = this;
    }
}
