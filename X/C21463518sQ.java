package X;

import android.app.Activity;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.ad.rewarded.api.ILynxViewLoadListener;
import com.ss.android.excitingvideo.dynamicad.DynamicAdManager;
import com.ss.android.excitingvideo.model.LiveAd;
import com.ss.android.excitingvideo.model.VideoCacheModel;
import com.ss.android.excitingvideo.utils.extensions.ExtensionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.18sQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21463518sQ {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ(Activity activity, C0LU0 adCacheModel, C21465418sj config, final InterfaceC21466318ss callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(adCacheModel, "adCacheModel");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if ((adCacheModel.LIZ instanceof LiveAd) && !ExtensionsKt.checkLiveEnvAvailable()) {
            callback.onError(-1, "直播环境不可用");
            return;
        }
        if (!(activity instanceof LifecycleOwner)) {
            callback.onError(-2, "activity不是一个LifecycleOwner实例");
            return;
        }
        final C21463318sO c21463318sO = new C21463318sO(activity, adCacheModel, config, (LifecycleOwner) activity);
        ILynxViewLoadListener iLynxViewLoadListener = new ILynxViewLoadListener() { // from class: X.18sg
            @Override // com.bytedance.android.ad.rewarded.api.ILynxViewLoadListener
            public final void onSuccess() {
                callback.onSuccess(c21463318sO);
            }

            @Override // com.bytedance.android.ad.rewarded.api.ILynxViewLoadListener
            public final void onError(int i, String str) throws JSONException {
                callback.onError(Integer.valueOf(i), str);
                c21463318sO.release();
            }
        };
        VideoCacheModel.Builder builder = new VideoCacheModel.Builder();
        builder.videoAd(c21463318sO.d);
        c21463318sO.f = builder.build();
        c21463318sO.g = iLynxViewLoadListener;
        c21463318sO.d.getMonitorParams().setDynamicStartCurTime(System.currentTimeMillis());
        if (DynamicAdManager.getInstance().isEnableDynamic(c21463318sO.d, 5)) {
            c21463318sO.LIZLLL();
        } else {
            c21463318sO.LJ("dynamic is disabled", false, false);
        }
    }
}
