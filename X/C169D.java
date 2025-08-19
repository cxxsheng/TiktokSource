package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.feed.anchor.framework.constant.AnchorAnimationType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.poi.anchor.v2.goods.GoodsFeedAnchorV2;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.AnchorTextInfo;
import com.ss.ugc.aweme.CommonAnchorBasicInfoStruct;
import com.ss.ugc.aweme.CommonAnchorStruct;

/* renamed from: X.169D, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C169D implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ GoodsFeedAnchorV2 a;

    public C169D(GoodsFeedAnchorV2 goodsFeedAnchorV2) {
        this.a = goodsFeedAnchorV2;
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
            if (!(!TextUtils.isEmpty(str)) && (c1025120cfr = this.a.F) != null) {
                AnchorAnimationType anchorAnimationType = AnchorAnimationType.Double;
                InterfaceC21562519Ka interfaceC21562519KaLJIIIIZZ = C207705169k.LJIIIIZZ(c1025120cfr);
                if (interfaceC21562519KaLJIIIIZZ != null) {
                    interfaceC21562519KaLJIIIIZZ.L(anchorAnimationType);
                }
            }
        }
    }
}
