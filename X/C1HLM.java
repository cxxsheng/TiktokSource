package X;

import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.qrcode.presenter.IScanPresenter;
import com.ss.android.ugc.aweme.services.external.ability.IQRCodeScanner;
import com.ss.android.ugc.aweme.services.external.legacy.IMessageCenter;

/* renamed from: X.1HLM, reason: invalid class name */
/* loaded from: classes48.dex */
public interface C1HLM {
    String getFragmentTag();

    C1HLN getPageConfig();

    IMessageCenter.Listener getPatternListener();

    IQRCodeScanner.OnEnigmaScanListener getQRCodeListener();

    IScanPresenter getScanPresenter(FragmentActivity fragmentActivity);

    int getTabName();

    boolean needIcon();
}
