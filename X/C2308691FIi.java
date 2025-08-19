package X;

import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.effectplatform.EffectPlatformExtension;
import com.ss.android.ugc.aweme.services.effect.EffectService;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FIi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2308691FIi {
    public C0GU1 LIZ;
    public final C2308681FIh LIZIZ;

    public C2308691FIi(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZIZ = new C2308681FIh();
    }

    public final void LIZ(String sticker, IFetchEffectListener listener) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!TextUtils.isEmpty(sticker)) {
            Application application = C2317371Fga.LIZ;
            Intrinsics.checkNotNullExpressionValue(application, "application");
            C0GU1 c0gu1LIZIZ = EffectPlatformExtension.LIZIZ(application, true, null);
            C2317371Fga.LIZLLL(true);
            this.LIZ = c0gu1LIZIZ;
            C2308681FIh c2308681FIh = this.LIZIZ;
            if (c2308681FIh.a == null) {
                c2308681FIh.a = EffectService.getInstance();
            }
            EffectService effectService = c2308681FIh.a;
            if (effectService != null) {
                effectService.fetchEffectWithMusicBind(this.LIZ, sticker, "", listener);
            }
        }
    }
}
