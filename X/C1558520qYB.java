package X;

import android.content.Context;
import com.bytedance.android.anniex.assemble.AnnieX;
import com.bytedance.ies.bullet.base.BulletSdk;
import com.bytedance.ies.bullet.core.BulletEnv;
import com.bytedance.ies.bullet.service.base.api.BaseServiceContext;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.ies.bullet.service.base.lynx.ILynxKitService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.openplatform.auth.AnnieXAuthLynxCard;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qYB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1558520qYB {
    public static void LIZ(Context context, String from, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(from, "from");
        if (AnnieXAuthLynxCard.LJ) {
            return;
        }
        if (z && AnnieXAuthLynxCard.LJFF) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("initAnnieX initialing, from=");
            sb.append(from);
            C535900KtF.LJ("AnnieXAuthLynxCard", StringBuilderCache.release(sb));
            return;
        }
        AnnieXAuthLynxCard.LJFF = true;
        try {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("initAnnieX start,  from=");
            sb2.append(from);
            C535900KtF.LJ("AnnieXAuthLynxCard", StringBuilderCache.release(sb2));
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (C1314010kBo.LIZ().LIZIZ()) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("initAnnieX ensureLynxInitialized,from=");
                sb3.append(from);
                C535900KtF.LJ("AnnieXAuthLynxCard", StringBuilderCache.release(sb3));
                AnnieX.INSTANCE.ensureLynxInitialized(context);
            } else {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("initAnnieX  BulletSdk.ensureDefaultBidReady,from=");
                sb4.append(from);
                C535900KtF.LJ("AnnieXAuthLynxCard", StringBuilderCache.release(sb4));
                BulletSdk bulletSdk = BulletSdk.INSTANCE;
                if (!bulletSdk.isDefaultBidReady()) {
                    bulletSdk.ensureDefaultBidReady(context);
                }
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                ILynxKitService iLynxKitService = (ILynxKitService) ServiceCenter.Companion.instance().get(ILynxKitService.class);
                if (iLynxKitService != null && !iLynxKitService.ready()) {
                    BulletEnv.Companion companion = BulletEnv.Companion;
                    iLynxKitService.initKit(new C1521720pap(new BaseServiceContext(companion.getInstance().getApplication(), companion.getInstance().LIZ), "default_bid"));
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("initAnnieX  init ILynxKitService,from=");
                    sb5.append(from);
                    sb5.append(", cost time=");
                    sb5.append(System.currentTimeMillis() - jCurrentTimeMillis2);
                    C535900KtF.LJ("AnnieXAuthLynxCard", StringBuilderCache.release(sb5));
                }
            }
            C535900KtF.LJ("AnnieXAuthLynxCard", "initAnnieX end, from=" + from + " time=" + (System.currentTimeMillis() - jCurrentTimeMillis));
            AnnieXAuthLynxCard.LJ = true;
        } finally {
            try {
            } finally {
            }
        }
    }
}
