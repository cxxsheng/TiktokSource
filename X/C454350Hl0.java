package X;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.push.PushBody;
import com.bytedance.push.PushImpl;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.ugc.awemepushlib.os.lifecycle.LifecycleCallbackAdapter;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONObject;

/* renamed from: X.0Hl0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C454350Hl0 extends LifecycleCallbackAdapter {
    public final /* synthetic */ JSONObject a;
    public final /* synthetic */ PushBody b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Context d;

    @Override // com.ss.android.ugc.awemepushlib.os.lifecycle.LifecycleCallbackAdapter, android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        ApplicationHolder.getApplication().unregisterActivityLifecycleCallbacks(this);
        C454080HkZ.LIZIZ(this.b.LIZIZ(), "activityOnResume", this.c, this.a);
        Worker.postMain(new Runnable() { // from class: X.0Hl1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                PushImpl pushImpl = C447300HZd.LIZ;
                C454350Hl0 c454350Hl0 = this.a;
                pushImpl.LJIIL(c454350Hl0.d, c454350Hl0.b, c454350Hl0.c, c454350Hl0.a);
            }
        });
    }

    @Override // com.ss.android.ugc.awemepushlib.os.lifecycle.LifecycleCallbackAdapter, android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        C454080HkZ.LIZIZ(this.b.LIZIZ(), "activityOnCreate", this.c, this.a);
    }

    public C454350Hl0(JSONObject jSONObject, PushBody pushBody, boolean z, Context context) {
        this.a = jSONObject;
        this.b = pushBody;
        this.c = z;
        this.d = context;
    }
}
