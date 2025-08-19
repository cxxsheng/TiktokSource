package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.feed.anchor.framework.constant.AnchorAnimationType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.AnchorTextInfo;
import com.ss.ugc.aweme.CommonAnchorBasicInfoStruct;
import com.ss.ugc.aweme.CommonAnchorStruct;

/* renamed from: X.169C, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C169C implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C169B a;

    public C169C(C169B c169b) {
        this.a = c169b;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        C1025120cfr c1025120cfr;
        CommonAnchorStruct commonAnchorStruct;
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct;
        AnchorTextInfo anchorTextInfo;
        if (!TextUtils.isEmpty(C207705169k.LJ(this.a.k))) {
            Aweme aweme = this.a.k;
            if (aweme != null && (commonAnchorStruct = aweme.commonAnchor) != null && (commonAnchorBasicInfoStruct = commonAnchorStruct.basicInfo) != null && (anchorTextInfo = commonAnchorBasicInfoStruct.funcDesc) != null) {
                str = anchorTextInfo.content;
            } else {
                str = null;
            }
            if (!(!TextUtils.isEmpty(str)) && (c1025120cfr = this.a.D) != null) {
                AnchorAnimationType anchorAnimationType = AnchorAnimationType.Double;
                InterfaceC21562519Ka interfaceC21562519KaLJIIIIZZ = C207705169k.LJIIIIZZ(c1025120cfr);
                if (interfaceC21562519KaLJIIIIZZ != null) {
                    interfaceC21562519KaLJIIIIZZ.L(anchorAnimationType);
                }
            }
        }
    }
}
