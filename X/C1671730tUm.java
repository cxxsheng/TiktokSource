package X;

import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.0tUm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1671730tUm {
    public AbstractC1671740tUn LIZ;
    public final C1671750tUo LIZIZ = new C1671750tUo();

    public final void LIZJ() {
        AbstractC1671740tUn abstractC1671740tUn = this.LIZ;
        if (abstractC1671740tUn != null) {
            abstractC1671740tUn.LJ();
        }
    }

    public final void LIZLLL() {
        AbstractC1671740tUn abstractC1671740tUn = this.LIZ;
        if (abstractC1671740tUn != null) {
            abstractC1671740tUn.LJFF();
        }
    }

    public final void LJ() {
        AbstractC1671740tUn abstractC1671740tUn = this.LIZ;
        if (abstractC1671740tUn != null) {
            abstractC1671740tUn.LJI();
        }
    }

    public final void LJFF() {
        AbstractC1671740tUn abstractC1671740tUn = this.LIZ;
        if (abstractC1671740tUn != null) {
            abstractC1671740tUn.LJII();
        }
    }

    public final void LIZIZ() {
        AbstractC1671740tUn abstractC1671740tUn = this.LIZ;
        if (abstractC1671740tUn != null) {
            EventBusWrapper.unregister(abstractC1671740tUn);
        }
        C1671750tUo c1671750tUo = this.LIZIZ;
        Iterator it = ((LinkedHashMap) c1671750tUo.LIZ).entrySet().iterator();
        while (it.hasNext()) {
            ((AbstractC1671740tUn) ((Map.Entry) it.next()).getValue()).LIZLLL();
        }
        ((LinkedHashMap) c1671750tUo.LIZ).clear();
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x007a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(android.view.View r9, com.ss.android.ugc.aweme.feed.model.Aweme r10, com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams r11) {
        /*
            r8 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "aweme"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = "params"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            r0 = 0
            r8.LIZ = r0
            java.lang.String r0 = "KEY_SHARED_ALBUM_MEDIA"
            java.lang.Object r6 = r10.getOtherParam(r0)
            X.0Lm4 r6 = (X.C556930Lm4) r6
            if (r6 != 0) goto L1d
            return
        L1d:
            X.0tUo r7 = r8.LIZIZ
            r7.getClass()
            boolean r0 = r6.LJIIJ()
            r5 = 2
            r4 = 1
            if (r0 != 0) goto L7a
            boolean r0 = r6.LJIIJJI()
            if (r0 == 0) goto L72
            r3 = 1
        L31:
            java.util.Map<java.lang.Integer, X.0tUn> r1 = r7.LIZ
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            java.util.LinkedHashMap r1 = (java.util.LinkedHashMap) r1
            java.lang.Object r2 = r1.get(r0)
            X.0tUn r2 = (X.AbstractC1671740tUn) r2
            if (r2 != 0) goto L53
            if (r3 == r4) goto L6c
            if (r3 == r5) goto L66
            com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.sharedalbum.SharedAlbumInvalidViewHolder r2 = new com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.sharedalbum.SharedAlbumInvalidViewHolder
            r2.<init>(r9, r11)
        L4a:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r3)
            java.util.Map<java.lang.Integer, X.0tUn> r0 = r7.LIZ
            r0.put(r1, r2)
        L53:
            r2.LIZJ()
            android.view.ViewGroup r9 = (android.view.ViewGroup) r9
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(r9)
            android.view.View r0 = r2.b
            r9.addView(r0)
            r2.LIZ(r6)
            r8.LIZ = r2
            return
        L66:
            com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.sharedalbum.SharedAlbumVideoViewHolder r2 = new com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.sharedalbum.SharedAlbumVideoViewHolder
            r2.<init>(r9, r11)
            goto L4a
        L6c:
            com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.sharedalbum.SharedAlbumPhotoViewHolder r2 = new com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.sharedalbum.SharedAlbumPhotoViewHolder
            r2.<init>(r9, r11)
            goto L4a
        L72:
            boolean r0 = r6.LJIIL()
            if (r0 == 0) goto L7a
            r3 = 2
            goto L31
        L7a:
            r3 = 3
            goto L31
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1671730tUm.LIZ(android.view.View, com.ss.android.ugc.aweme.feed.model.Aweme, com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams):void");
    }
}
