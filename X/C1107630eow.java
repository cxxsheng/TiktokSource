package X;

import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.specact.f2.KproActivityResponse;
import com.ss.android.ugc.campaign.host.event.CoinHotSwitchHelper;

/* renamed from: X.0eow, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1107630eow extends AbstractC806900VeH<KproActivityResponse> implements C0UKL {
    public final CoinHotSwitchHelper c;

    public C1107630eow() {
        if (ABManager.getInstance().getIntValue(true, "enabled_hot_switch_helper", 31744, 1) == 1) {
            this.c = new CoinHotSwitchHelper();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:106:0x0232, code lost:
    
        if (r4.LJJIIJZLJL == true) goto L74;
     */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01b1  */
    @org.greenrobot.eventbus.Subscribe(sticky = true, threadMode = org.greenrobot.eventbus.ThreadMode.MAIN)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onKProActivityResponseEvent(com.ss.android.ugc.aweme.specact.f2.KproActivityResponse r18) {
        /*
            Method dump skipped, instructions count: 641
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1107630eow.onKProActivityResponseEvent(com.ss.android.ugc.aweme.specact.f2.KproActivityResponse):void");
    }
}
