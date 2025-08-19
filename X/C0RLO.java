package X;

import androidx.lifecycle.LifecycleObserver;
import com.ss.android.ugc.aweme.shortvideo.scan.result.QRCodeItem;

/* renamed from: X.0RLO, reason: invalid class name */
/* loaded from: classes9.dex */
public interface C0RLO extends LifecycleObserver {
    void SK(QRCodeItem qRCodeItem, boolean z, String str, String str2, boolean z2);

    void hideLoading();

    void showLoading();
}
