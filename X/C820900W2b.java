package X;

import com.ss.android.ugc.aweme.setting.ui.PrivacyManagerLiveSettingFragment;

/* renamed from: X.0W2b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C820900W2b implements InterfaceC1407190mc6 {
    public final /* synthetic */ PrivacyManagerLiveSettingFragment LIZ;
    public final /* synthetic */ String LIZIZ;

    @Override // X.InterfaceC1407190mc6
    public final void LIZ(boolean z) {
    }

    @Override // X.InterfaceC1407190mc6
    public final void onStatusChanged(int i) {
        this.LIZ.e.LJ();
        if (i != -1) {
            this.LIZ.uV(i, this.LIZIZ);
        }
    }

    public C820900W2b(PrivacyManagerLiveSettingFragment privacyManagerLiveSettingFragment, String str) {
        this.LIZ = privacyManagerLiveSettingFragment;
        this.LIZIZ = str;
    }
}
