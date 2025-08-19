package X;

import android.net.Uri;
import com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post.IMomentPost;

/* renamed from: X.0mV0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1402790mV0 extends AbstractC1402800mV1 {
    @Override // X.AbstractC1402800mV1
    public final Uri Z() {
        Uri uriLJIJI;
        InterfaceC1400690mRc interfaceC1400690mRc = this.a.LJI;
        if (interfaceC1400690mRc != null) {
            if (!(interfaceC1400690mRc instanceof InterfaceC1400710mRe)) {
                interfaceC1400690mRc = null;
            }
            InterfaceC1400710mRe interfaceC1400710mRe = (InterfaceC1400710mRe) interfaceC1400690mRc;
            if (interfaceC1400710mRe != null && (uriLJIJI = interfaceC1400710mRe.LJIJI(IMomentPost.SCENE.LOW_RES)) != null) {
                return uriLJIJI;
            }
        }
        InterfaceC1400690mRc interfaceC1400690mRc2 = this.a.LJI;
        if (interfaceC1400690mRc2 != null) {
            if (!(interfaceC1400690mRc2 instanceof InterfaceC1400710mRe)) {
                interfaceC1400690mRc2 = null;
            }
            InterfaceC1400710mRe interfaceC1400710mRe2 = (InterfaceC1400710mRe) interfaceC1400690mRc2;
            if (interfaceC1400710mRe2 != null) {
                return interfaceC1400710mRe2.LJIJI(IMomentPost.SCENE.HIGH_RES);
            }
        }
        return null;
    }
}
