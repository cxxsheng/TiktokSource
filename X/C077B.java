package X;

import android.net.Uri;
import android.text.TextUtils;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.room.api.IReportService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.model.ReportConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.077B, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C077B implements C070I, C07VH {
    @Override // X.C070I
    public final void LIZLLL() {
    }

    @Override // X.C070I
    public final void LJIIIIZZ() {
    }

    @Override // X.C070I
    public final void LJIIIZ() {
    }

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.C070I
    public final String LIZ() {
        String value = C1956907em.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return value;
    }

    @Override // X.C070I
    public final boolean LIZJ() {
        ReportConfig value = C18558078n.LIZ.getValue();
        if (value != null && value.personalCardConfig != null) {
            return true;
        }
        return false;
    }

    @Override // X.C070I
    public final boolean LJFF() {
        C077C c077c;
        ReportConfig value = C18558078n.LIZ.getValue();
        if (value == null || (c077c = value.personalCardConfig) == null || !c077c.LJFF) {
            return false;
        }
        return true;
    }

    @Override // X.C070I
    public final boolean LJII() {
        C077C c077c;
        ReportConfig value = C18558078n.LIZ.getValue();
        if (value == null || (c077c = value.personalCardConfig) == null || !c077c.LIZ) {
            return false;
        }
        return true;
    }

    @Override // X.C070I
    public final void LJIIJ(Uri.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        Map<String, ? extends String> value = C1186404dn.LIZ.getValue();
        if (value != null) {
            for (Map.Entry<String, ? extends String> entry : value.entrySet()) {
                builder.appendQueryParameter(entry.getKey(), entry.getValue());
            }
        }
    }

    @Override // X.C070I
    public final String getRequestPage(String str, String str2) {
        IReportService iReportService = (IReportService) ServiceManager.getService(IReportService.class);
        if (iReportService != null) {
            return iReportService.getRequestPage(str, str2);
        }
        return null;
    }

    @Override // X.C070I
    public final void LIZIZ(HSImageView hSImageView, TextView textView) {
        C077C c077c;
        ReportConfig value = C18558078n.LIZ.getValue();
        if (value != null && (c077c = value.personalCardConfig) != null) {
            if (c077c.LJ) {
                UIUtils.setViewVisibility(hSImageView, 0);
                ImageLoader.LJIIJ(hSImageView, value.personalCardConfig.LIZLLL);
            } else {
                UIUtils.setViewVisibility(hSImageView, 8);
            }
            if (!TextUtils.isEmpty(value.personalCardConfig.LIZIZ)) {
                UIUtils.setText(textView, value.personalCardConfig.LIZIZ);
            }
            if (!TextUtils.isEmpty(value.personalCardConfig.LIZJ)) {
                try {
                    int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(value.personalCardConfig.LIZJ);
                    if (textView != null) {
                        textView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.li.ch.vs_1.bu.vsr3", "conrbut", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
        }
    }

    @Override // X.C070I
    public final String getReportType(String str, String str2, boolean z) {
        IReportService iReportService = (IReportService) ServiceManager.getService(IReportService.class);
        if (iReportService != null) {
            return iReportService.getReportType(str, str2, z);
        }
        return null;
    }
}
