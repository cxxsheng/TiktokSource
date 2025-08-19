package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.NullValueException;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.global.config.settings.pojo.UrlModel;
import java.util.List;

/* renamed from: X.0b84, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C965730b84 implements C1IW2 {
    public final /* synthetic */ UrlModel LIZ;

    @Override // X.C1IW2
    public final int getHeight() {
        try {
            Integer height = this.LIZ.getHeight();
            if (height != null) {
                return height.intValue();
            }
            return 0;
        } catch (NullValueException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.glo.con1.set1.IMSettingUtils$wrap$1", "ghe", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return 0;
        }
    }

    @Override // X.C1IW2
    public final String getUri() {
        try {
            return this.LIZ.getUri();
        } catch (NullValueException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.glo.con1.set1.IMSettingUtils$wrap$1", "guri", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    @Override // X.C1IW2
    public final String getUrlKey() {
        try {
            return this.LIZ.getUrlKey();
        } catch (NullValueException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.glo.con1.set1.IMSettingUtils$wrap$1", "getUrlKey", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    @Override // X.C1IW2
    public final List<String> getUrlList() {
        try {
            return this.LIZ.getUrlList();
        } catch (NullValueException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.glo.con1.set1.IMSettingUtils$wrap$1", "getUrlList", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    @Override // X.C1IW2
    public final int getWidth() {
        try {
            Integer width = this.LIZ.getWidth();
            if (width != null) {
                return width.intValue();
            }
            return 0;
        } catch (NullValueException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.glo.con1.set1.IMSettingUtils$wrap$1", "gwid1", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return 0;
        }
    }

    public C965730b84(UrlModel urlModel) {
        this.LIZ = urlModel;
    }
}
