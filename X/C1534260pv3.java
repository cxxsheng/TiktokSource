package X;

import android.content.Context;
import android.net.Uri;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.api.AnnieXApi;
import com.bytedance.android.anniex.api.AnnieXApiKt;
import com.bytedance.android.anniex.api.AnnieXLynxModelBuilder;
import com.bytedance.android.anniex.assemble.AnnieX;
import com.bytedance.android.anniex.container.util.ResUtil;
import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.android.anniex.model.LynxViewBuilderParams;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.anniex.ui.IAnnieXLifeCycle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.TemplateData;
import com.lynx.tasm.ThreadStrategyForRendering;
import com.ss.android.ugc.aweme.lvideo.theater.dynamic.exp.LvTheaterAnnieXReuseABExp;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pv3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1534260pv3 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(int i, AnnieXLynxView annieXLynxView, FrameLayout frameLayout) {
        ViewGroup.LayoutParams layoutParams;
        if (i > 0 && annieXLynxView != null && (layoutParams = annieXLynxView.getLayoutParams()) != null) {
            layoutParams.width = -1;
            ResUtil.INSTANCE.getClass();
            layoutParams.height = ResUtil.LIZ(i);
            if (annieXLynxView != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(annieXLynxView, layoutParams);
            }
            if (frameLayout != null) {
                frameLayout.requestLayout();
            }
        }
    }

    public static C1534270pv4 LIZ(TemplateData templateData, int i, Context context, Uri uri, String loadUrl, Map logParams, FrameLayout frameLayout, IAnnieXLifeCycle iAnnieXLifeCycle) {
        ThreadStrategyForRendering threadStrategyForRendering;
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(loadUrl, "loadUrl");
        Intrinsics.checkNotNullParameter(logParams, "logParams");
        if (frameLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
        }
        AnnieXLynxView annieXLynxViewLIZ = AnnieXApiKt.LIZ(AnnieX.INSTANCE, "default_bid", loadUrl);
        if (annieXLynxViewLIZ != null && templateData != null && ((Boolean) LvTheaterAnnieXReuseABExp.LIZ.getValue()).booleanValue()) {
            annieXLynxViewLIZ.updateData(templateData);
            if (annieXLynxViewLIZ.getParent() != null) {
                ViewParent parent = annieXLynxViewLIZ.getParent();
                if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
                }
            }
            if (frameLayout != null) {
                frameLayout.addView(annieXLynxViewLIZ);
            }
            LIZIZ(i, annieXLynxViewLIZ, frameLayout);
            return new C1534270pv4(annieXLynxViewLIZ, templateData, true);
        }
        if (((Boolean) LvTheaterAnnieXReuseABExp.LIZ.getValue()).booleanValue()) {
            threadStrategyForRendering = ThreadStrategyForRendering.MOST_ON_TASM;
        } else {
            threadStrategyForRendering = ThreadStrategyForRendering.ALL_ON_UI;
        }
        AnnieXLynxModelBuilder annieXLynxModelBuilder = new AnnieXLynxModelBuilder("default_bid", logParams, new LynxViewBuilderParams(false, threadStrategyForRendering, null, null, 0, 0, 1.0f, false, false, null, true, -1, -1, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), MapsKt__MapsKt.emptyMap(), null, false, true, false, false, null, false, 1.0f), false);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (templateData != null) {
            templateData.markState("serverProcess");
        }
        AnnieXLynxModel annieXLynxModelBuild = annieXLynxModelBuilder.build(uri, true, templateData, null, "");
        AnnieXLynxView annieXLynxViewCreateLynxView = AnnieXApi.INSTANCE.createLynxView(context, annieXLynxModelBuild);
        if (annieXLynxViewCreateLynxView != null) {
            annieXLynxViewCreateLynxView.markOpenTime(annieXLynxModelBuild, Long.valueOf(jCurrentTimeMillis));
            try {
                annieXLynxViewCreateLynxView.load(annieXLynxModelBuild, null, iAnnieXLifeCycle);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lv.th.dy.ann79.dyn40", "loannx", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        if (frameLayout != null) {
            frameLayout.addView(annieXLynxViewCreateLynxView);
        }
        LIZIZ(i, annieXLynxViewCreateLynxView, frameLayout);
        return new C1534270pv4(annieXLynxViewCreateLynxView, templateData, false);
    }
}
