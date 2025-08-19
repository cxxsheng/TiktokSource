package X;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.impl.ViewLayoutModuleConfig;
import com.ss.android.ugc.aweme.search.model.ColorModel;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZHW, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0ZHW extends BaseModule {
    public final ViewLayoutModuleConfig d;
    public FrameLayout e;
    public LinearLayout f;

    public C0ZHW(ViewLayoutModuleConfig viewLayoutModuleConfig) {
        this.d = viewLayoutModuleConfig;
    }

    public final void I0(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        FrameLayout frameLayout = this.e;
        if (frameLayout != null) {
            frameLayout.addView(view);
        }
    }

    public final void J0(FrameLayout frameLayout) {
        ColorModel backgroundColor;
        String light;
        ViewLayoutModuleConfig viewLayoutModuleConfig = this.d;
        if (viewLayoutModuleConfig != null && (backgroundColor = viewLayoutModuleConfig.getBackgroundColor()) != null) {
            if (TiktokSkinHelper.isNightMode()) {
                light = backgroundColor.getDark();
            } else {
                light = backgroundColor.getLight();
            }
            if (light != null && light.length() != 0) {
                try {
                    frameLayout.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(light));
                } catch (IllegalArgumentException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.fee1.mod1.pag.mod.im.vie36", "ubacol", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                    C1181120gjT.LIZJ("ViewLayoutModule", "fail to set background color", e);
                }
            }
        }
        this.e = frameLayout;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void u(C0ZHL moduleContext) {
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.u(moduleContext);
        FrameLayout frameLayout = new FrameLayout(moduleContext.LIZ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new FrameLayout.LayoutParams(-1, -1));
        J0(frameLayout);
        this.f = new LinearLayout(moduleContext.LIZ);
    }
}
