package X;

import android.util.LruCache;
import com.bytedance.ies.android.rifle.Rifle;
import com.bytedance.ies.android.rifle.loader.IRiflePreRenderHandler;
import com.bytedance.ies.android.rifle.loader.RifleLoaderBuilder;
import com.bytedance.ies.bullet.service.base.IPreRenderCallback;
import com.bytedance.ies.bullet.service.base.PoolResult;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* renamed from: X.0qD9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1545480qD9 {
    public static final C1545480qD9 LIZ = new C1545480qD9();
    public static final C1545520qDD LIZIZ = new LruCache<String, IRiflePreRenderHandler>() { // from class: X.0qDD
        @Override // android.util.LruCache
        public final void entryRemoved(boolean z, String str, IRiflePreRenderHandler iRiflePreRenderHandler, IRiflePreRenderHandler iRiflePreRenderHandler2) {
            IRiflePreRenderHandler iRiflePreRenderHandler3 = iRiflePreRenderHandler;
            if (iRiflePreRenderHandler3 != null) {
                iRiflePreRenderHandler3.remove();
            }
        }
    };

    public final IRiflePreRenderHandler LIZ(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return LIZIZ.get(url);
    }

    public final IRiflePreRenderHandler LIZIZ(RifleLoaderBuilder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        IPreRenderCallback iPreRenderCallback = new IPreRenderCallback() { // from class: X.0qDH
            @Override // com.bytedance.ies.bullet.service.base.IPreRenderCallback
            public final void onFailed(PoolResult result, String str) {
                Intrinsics.checkNotNullParameter(result, "result");
            }

            @Override // com.bytedance.ies.bullet.service.base.IPreRenderCallback
            public final void onSuccess(String sessionId) {
                Intrinsics.checkNotNullParameter(sessionId, "sessionId");
            }
        };
        KProperty[] kPropertyArr = RifleLoaderBuilder.LJJJIL;
        builder.getClass();
        IRiflePreRenderHandler iRiflePreRenderHandlerPreRender$rifle_api_release = Rifle.Companion.getInstance().preRender$rifle_api_release(builder, iPreRenderCallback, null);
        if (iRiflePreRenderHandlerPreRender$rifle_api_release == null) {
            return null;
        }
        LIZIZ.put(builder.LJJJ, iRiflePreRenderHandlerPreRender$rifle_api_release);
        return iRiflePreRenderHandlerPreRender$rifle_api_release;
    }
}
