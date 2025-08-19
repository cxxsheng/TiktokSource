package X;

import android.content.Context;
import android.net.Uri;
import com.bytedance.android.anniex.ability.XBridgeHelper;
import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.android.anniex.model.LynxViewBuilderParams;
import com.bytedance.android.anniex.optimize.UsageLynxOptimize;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.monitorV2.lynx.jsb.LynxViewMonitorModule;
import com.bytedance.android.monitorV2.lynx.jsb.LynxViewProvider;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.platform.lynx.LynxBDXBridge;
import com.lynx.tasm.LynxViewBuilder;
import com.lynx.tasm.TemplateData;
import com.lynx.tasm.behavior.ui.krypton.LynxKryptonHelper;
import com.lynx.tasm.navigator.NavigationModule;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "千万不要这样用")
/* renamed from: X.0pkM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1527630pkM {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZJ(Uri uri, String str) {
        try {
            return uri.getQueryParameter(str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ann1.ut.lok27", "safgqpar1", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public static AnnieXLynxView LIZIZ(Context context, AnnieXLynxModel lynxModel) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lynxModel, "lynxModel");
        Uri uri = lynxModel.getOriginalUri();
        Intrinsics.checkNotNullParameter(uri, "uri");
        boolean booleanQueryParameter = uri.getBooleanQueryParameter("use_motion", false);
        LynxViewProvider lynxViewProvider = new LynxViewProvider(0);
        LynxViewBuilder lynxViewBuilderLIZIZ = lynxModel.getLynxViewBuilderParams().LIZIZ(lynxModel.getSessionId());
        lynxViewBuilderLIZIZ.registerModule(NavigationModule.NAME, NavigationModule.class, null);
        lynxViewBuilderLIZIZ.registerModule("hybridMonitor", LynxViewMonitorModule.class, lynxViewProvider);
        LynxBDXBridge lynxBDXBridgeLIZ = XBridgeHelper.LIZ(context, lynxModel, lynxViewBuilderLIZIZ);
        UsageLynxOptimize.LIZ(lynxModel.getLynxViewBuilderParams(), lynxViewBuilderLIZIZ, lynxModel.getUrl());
        AnnieXLynxView annieXLynxView = new AnnieXLynxView(context, lynxModel.getSessionId(), lynxModel.LIZJ, lynxViewBuilderLIZIZ);
        if (booleanQueryParameter) {
            C1547970qHA c1547970qHA = new C1547970qHA();
            LynxKryptonHelper lynxKryptonHelperLIZ = C1804620wx7.LIZ(annieXLynxView);
            if (lynxKryptonHelperLIZ != null) {
                lynxKryptonHelperLIZ.registerService(C1547970qHA.class, c1547970qHA);
            }
        }
        annieXLynxView.LJIILL(lynxBDXBridgeLIZ, lynxModel);
        annieXLynxView.setViewZoom(lynxModel.getLynxViewBuilderParams().LJIL);
        String lynxGroupName = lynxModel.getLynxViewBuilderParams().getLynxGroupName();
        if (lynxGroupName != null) {
            annieXLynxView.setGroupName(lynxGroupName);
        }
        lynxViewProvider.setView(annieXLynxView);
        return annieXLynxView;
    }

    public static AnnieXLynxModel LIZ(Uri templateUri, String bid, LynxViewBuilderParams lynxViewBuilderParams, String sessionId) {
        String string;
        Intrinsics.checkNotNullParameter(templateUri, "templateUri");
        Intrinsics.checkNotNullParameter(bid, "bid");
        Intrinsics.checkNotNullParameter(lynxViewBuilderParams, "lynxViewBuilderParams");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        if (!Intrinsics.areEqual(templateUri.getScheme(), "http") && !Intrinsics.areEqual(templateUri.getScheme(), "https")) {
            string = LIZJ(templateUri, "a_surl");
            if (string == null && (string = LIZJ(templateUri, "surl")) == null) {
                string = LIZJ(templateUri, "url");
            }
            return new AnnieXLynxModel(string, templateUri, bid, (TemplateData) null, (Object) null, lynxViewBuilderParams, sessionId, (TemplateData) null, (AnnieXLynxModel.ComparableByteArray) null, false, true, (AnnieXLynxModel.SSRHydrateConfig) null, (String) null, (AnnieXLynxModel.CompactConfig) null, 31640);
        }
        string = templateUri.toString();
        if (string == null) {
            string = templateUri.toString();
            Intrinsics.checkNotNullExpressionValue(string, "templateUri.toString()");
        }
        return new AnnieXLynxModel(string, templateUri, bid, (TemplateData) null, (Object) null, lynxViewBuilderParams, sessionId, (TemplateData) null, (AnnieXLynxModel.ComparableByteArray) null, false, true, (AnnieXLynxModel.SSRHydrateConfig) null, (String) null, (AnnieXLynxModel.CompactConfig) null, 31640);
    }
}
