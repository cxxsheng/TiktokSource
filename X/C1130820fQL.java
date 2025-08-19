package X;

import android.app.Activity;
import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.pendant_base.quick.ecom.EcomPendantRootUIModule;
import com.ss.android.ugc.pendant_base.view.GoldCountDownPendant;
import com.ss.android.ugc.pendant_base.view.gift.NewGiftPendant;
import com.ss.android.ugc.pendant_base.view.nita.VideoCountPendantNitaViewCreator;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fQL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1130820fQL implements InterfaceC1129470fOA {
    public WeakReference<Function0<String>> LIZ;
    public final QUIManager LIZIZ = new QUIManager();

    public static ViewOnClickListenerC1129930fOu LIZIZ(Context context) {
        boolean z;
        if (C1144030fle.LIZJ.isOpenOptPendant()) {
            Lazy lazy = VideoCountPendantNitaViewCreator.LIZ;
            Intrinsics.checkNotNullParameter(context, "context");
            C1147020fqT c1147020fqT = (C1147020fqT) VideoCountPendantNitaViewCreator.LIZ.getValue();
            if (c1147020fqT != null) {
                String str = c1147020fqT.a;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("container is null == ");
                if (c1147020fqT.b == null) {
                    z = true;
                } else {
                    z = false;
                }
                sb.append(z);
                ALog.i(str, StringBuilderCache.release(sb));
                ViewOnClickListenerC1129930fOu viewOnClickListenerC1129930fOu = c1147020fqT.b;
                if (viewOnClickListenerC1129930fOu != null) {
                    if ((context instanceof Activity) && !(viewOnClickListenerC1129930fOu.getContext() instanceof Activity)) {
                        Field field = C2305501F6b.LIZ;
                        C2305501F6b.LIZLLL((Activity) context, viewOnClickListenerC1129930fOu);
                    }
                    c1147020fqT.b = null;
                    return viewOnClickListenerC1129930fOu;
                }
                return new ViewOnClickListenerC1129930fOu(context);
            }
            return new ViewOnClickListenerC1129930fOu(context);
        }
        return new ViewOnClickListenerC1129930fOu(context);
    }

    @Override // X.InterfaceC1129470fOA
    public final C1130750fQE LIZ(C1130850fQO pendantConfig, Context context) {
        Intrinsics.checkNotNullParameter(pendantConfig, "pendantConfig");
        Intrinsics.checkNotNullParameter(context, "context");
        int i = C1129420fO5.LIZ[pendantConfig.LIZ.ordinal()];
        if (i != 1) {
            Function0<String> function0 = null;
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            return new GoldCountDownPendant(context);
                        }
                        NewGiftPendant newGiftPendant = new NewGiftPendant(context, pendantConfig.LIZ);
                        newGiftPendant.setTag(pendantConfig.LIZ.name());
                        return newGiftPendant;
                    }
                    if (pendantConfig.LJIILLIIL == 2) {
                        ViewOnClickListenerC1126890fK0 viewOnClickListenerC1126890fK0 = new ViewOnClickListenerC1126890fK0(context, true);
                        this.LIZIZ.init((QUIModule) new EcomPendantRootUIModule(viewOnClickListenerC1126890fK0, true), context, true);
                        this.LIZIZ.bind(EcomPendantRootUIModule.class, new C1130930fQW());
                        viewOnClickListenerC1126890fK0.setVisibility(4);
                        return viewOnClickListenerC1126890fK0;
                    }
                    ViewOnClickListenerC1129930fOu viewOnClickListenerC1129930fOuLIZIZ = LIZIZ(context);
                    WeakReference<Function0<String>> weakReference = this.LIZ;
                    if (weakReference != null) {
                        function0 = weakReference.get();
                    }
                    viewOnClickListenerC1129930fOuLIZIZ.setEventPageProvider(function0);
                    viewOnClickListenerC1129930fOuLIZIZ.setTag(pendantConfig.LIZ.name());
                    viewOnClickListenerC1129930fOuLIZIZ.setTopView(true);
                    return viewOnClickListenerC1129930fOuLIZIZ;
                }
                return new ViewOnClickListenerC1126870fJy(context);
            }
            ViewOnClickListenerC1129930fOu viewOnClickListenerC1129930fOuLIZIZ2 = LIZIZ(context);
            WeakReference<Function0<String>> weakReference2 = this.LIZ;
            if (weakReference2 != null) {
                function0 = weakReference2.get();
            }
            viewOnClickListenerC1129930fOuLIZIZ2.setEventPageProvider(function0);
            viewOnClickListenerC1129930fOuLIZIZ2.setTag(pendantConfig.LIZ.name());
            return viewOnClickListenerC1129930fOuLIZIZ2;
        }
        return new GoldCountDownPendant(context);
    }
}
