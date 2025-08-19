package X;

import com.ss.android.ugc.aweme.frontier.ws.callback.WsDataReceiveListener;
import com.ss.android.ugc.aweme.utils.BoeUtils;

/* renamed from: X.1DFq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2257031DFq implements WsDataReceiveListener {
    public static final C2257031DFq a = new C2257031DFq();
    public static final int b;
    public static final int c;

    static {
        int i;
        if (BoeUtils.inst().isEnableBoe()) {
            i = 16778283;
        } else {
            i = 33554778;
        }
        b = i;
        BoeUtils.inst().isEnableBoe();
        c = 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00ee  */
    @Override // com.ss.android.ugc.aweme.frontier.ws.callback.WsDataReceiveListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onReceiveMsg(com.ss.android.ugc.aweme.frontier.ws.model.WsDataHolder r11) {
        /*
            Method dump skipped, instructions count: 357
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2257031DFq.onReceiveMsg(com.ss.android.ugc.aweme.frontier.ws.model.WsDataHolder):void");
    }
}
