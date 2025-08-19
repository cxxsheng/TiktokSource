package X;

import android.graphics.drawable.Animatable;
import com.facebook.imagepipeline.request.ImageRequest;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import org.json.JSONException;

/* renamed from: X.0z0m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1883770z0m extends C1886880z5n {
    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
    public final void onFinalImageSet(final String str, final Object obj, final Animatable animatable) {
        ThreadPoolHelper.getDefaultExecutor().submit(new Runnable() { // from class: X.0z0n
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                super/*com.facebook.drawee.controller.BaseControllerListener*/.onFinalImageSet(str, obj, animatable);
            }
        });
    }

    @Override // X.C1886880z5n, X.C1883800z0p, com.facebook.drawee.controller.BaseControllerListener
    public final void onFinalImageSet(final String str, final Object obj, final Animatable animatable, final ImageRequest imageRequest, final Map<Object, Object> map) {
        ThreadPoolHelper.getDefaultExecutor().submit(new Runnable() { // from class: X.0z0l
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                super/*X.0z5n*/.onFinalImageSet(str, obj, animatable, imageRequest, map);
            }
        });
    }
}
