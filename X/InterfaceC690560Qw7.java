package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.creativex.camerakit.camera.session.ICaptureSessionService;
import com.bytedance.creativex.camerakit.camera.session.PreviewRatio;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.shortvideo.record.AwemeCaptureSessionKey;
import com.ss.android.ugc.aweme.shortvideo.record.Ratio;
import com.ss.android.ugc.aweme.shortvideo.ui.component.BusinessSessionDataContainer;

/* renamed from: X.0Qw7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public interface InterfaceC690560Qw7 extends InterfaceC687550QrG {
    void Ep0(FilterBean filterBean, Float f);

    void I3(boolean z, boolean z2, boolean z3, Ratio ratio);

    void K8(Ratio ratio, boolean z, boolean z2);

    void LLLZL(String str);

    C694510R5y OR0();

    C694510R5y Qi1();

    boolean RE0();

    void WE(C691280QxH c691280QxH);

    C703690RcC aE();

    MutableLiveData cY0();

    BusinessSessionDataContainer ef1();

    C692300Qyv hO();

    void hc0(boolean z);

    void j40(FilterBean filterBean);

    @Override // X.C0R1H
    ICaptureSessionService<AwemeCaptureSessionKey> l0();

    C694510R5y oJ0();

    MutableLiveData t60();

    void xS(PreviewRatio previewRatio);

    void z3();
}
