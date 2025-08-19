package X;

import android.content.Context;
import android.net.Uri;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.api.AnnieXApi;
import com.bytedance.android.anniex.api.AnnieXLynxModelBuilder;
import com.bytedance.android.anniex.assemble.AnnieX;
import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.android.anniex.model.LynxViewBuilderParams;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.TemplateData;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OEB, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OEB {
    public static final /* synthetic */ int LIZ = 0;

    public static C0OEC LIZ(Context context, String scheme, C892540Yt7 c892540Yt7, TemplateData templateData) {
        TemplateData templateDataFromString = templateData;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(scheme, "scheme");
        AnnieX.INSTANCE.ensureLynxInitialized(context);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Uri uri = Uri.parse(scheme);
        LynxViewBuilderParams.Companion companion = LynxViewBuilderParams.Companion;
        Intrinsics.checkNotNull(uri);
        AnnieXLynxModelBuilder annieXLynxModelBuilder = new AnnieXLynxModelBuilder("default_bid", linkedHashMap, companion.parseUri(uri), false);
        if (templateDataFromString == null) {
            templateDataFromString = TemplateData.fromString("");
            Intrinsics.checkNotNullExpressionValue(templateDataFromString, "fromString(...)");
        }
        AnnieXLynxModel annieXLynxModelBuild = annieXLynxModelBuilder.build(uri, true, templateDataFromString, null, "playlet");
        AnnieXLynxView annieXLynxViewCreateLynxView = AnnieXApi.INSTANCE.createLynxView(context, annieXLynxModelBuild);
        if (annieXLynxViewCreateLynxView != null) {
            try {
                annieXLynxViewCreateLynxView.load(annieXLynxModelBuild, null, c892540Yt7);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.de.ut.epi5", "geannxv", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        if (annieXLynxViewCreateLynxView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(annieXLynxViewCreateLynxView, layoutParams);
        }
        return new C0OEC(annieXLynxViewCreateLynxView, annieXLynxModelBuild);
    }
}
