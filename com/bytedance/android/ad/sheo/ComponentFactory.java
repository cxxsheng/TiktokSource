package com.bytedance.android.ad.sheo;

import android.content.Context;
import android.view.View;
import com.bytedance.android.ad.sheo.behavior.SHBehavior;
import com.bytedance.android.ad.sheo.behavior.video.SHVideoBehavior;
import com.bytedance.android.ad.sheo.behavior.video.SHVideoBehaviorWrapper;
import com.bytedance.android.ad.sheo.components.SHBlurComponent;
import com.bytedance.android.ad.sheo.components.SHCustomComponent;
import com.bytedance.android.ad.sheo.components.SHFrameLayoutComponent;
import com.bytedance.android.ad.sheo.components.SHImageComponent;
import com.bytedance.android.ad.sheo.components.SHTextComponent;
import com.bytedance.android.ad.sheo.components.custom.video.SHVideoComponent;
import com.bytedance.android.ad.sheo.components.progressbar.SHProgressButtonComponent;
import com.bytedance.android.ad.sheo.components.ratingbar.SHRatingBarComponent;
import com.bytedance.android.ad.sheo.components.swiper.SHSwiperComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Constructor;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class ComponentFactory {
    public final SHComponent<? extends View> createComponent(Context context, SHEngine engine, int i) {
        SHBehavior<? extends View> sHBehaviorNewInstance;
        Constructor<? extends SHBehavior<? extends View>> constructor;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(engine, "engine");
        switch (i) {
            case 0:
                return new SHFrameLayoutComponent(context, engine);
            case 1:
                return new SHFrameLayoutComponent(context, engine);
            case 2:
                return new SHFrameLayoutComponent(context, engine);
            case 3:
                return new SHFrameLayoutComponent(context, engine);
            case 4:
                return new SHTextComponent(context, engine);
            case 5:
                return new SHImageComponent(context, engine);
            case 6:
                return new SHProgressButtonComponent(context, engine);
            case 7:
                return new SHRatingBarComponent(context, engine);
            case 8:
                return new SHSwiperComponent(context, engine);
            case 9:
                return new SHCustomComponent(context, engine);
            case 10:
            default:
                try {
                    Class<? extends SHBehavior<? extends View>> behaviorConstructor$sheo_core_release = engine.getBehaviorConstructor$sheo_core_release(i);
                    if (behaviorConstructor$sheo_core_release != null && (constructor = behaviorConstructor$sheo_core_release.getConstructor(new Class[0])) != null) {
                        sHBehaviorNewInstance = constructor.newInstance(new Object[0]);
                    } else {
                        sHBehaviorNewInstance = null;
                    }
                    if (i != 10 || !(sHBehaviorNewInstance instanceof SHVideoBehavior)) {
                        return null;
                    }
                    return new SHVideoComponent(context, engine, new SHVideoBehaviorWrapper((SHVideoBehavior) sHBehaviorNewInstance));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.ad.sheo.ComponentFactory", "ccom2", "java/lang/Exception", ProfileManager.VERSION);
                    return null;
                }
            case 11:
                return new SHBlurComponent(context, engine);
        }
    }
}
