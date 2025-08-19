package Y;

import X.C705360Ret;
import com.ss.android.ugc.aweme.shortvideo.model.ExtraEffectFrameItem;
import java.util.concurrent.Callable;
import kotlin.Unit;

/* loaded from: classes9.dex */
public class ACallableS1S1103000_16 implements Callable {
    public final int $t;
    public int i2;
    public int i3;
    public int i4;
    public Object l1;
    public String s0;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS1S1103000_16 aCallableS1S1103000_16) {
        if (aCallableS1S1103000_16.i2 == 0) {
            ((C705360Ret) aCallableS1S1103000_16.l1).LJIIZILJ.setFirstFrameWithEffect(new ExtraEffectFrameItem(aCallableS1S1103000_16.s0, aCallableS1S1103000_16.i3, aCallableS1S1103000_16.i4, 1));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00ae  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$1(Y.ACallableS1S1103000_16 r5) {
        /*
            java.lang.Object r0 = r5.l1
            X.0R5n r0 = (X.C694400R5n) r0
            X.0Qey r1 = r0.c
            if (r1 == 0) goto L11
            boolean r0 = r1.isShowing()
            if (r0 == 0) goto L11
            r1.dismiss()
        L11:
            int r0 = r5.i2
            r4 = 0
            if (r0 == 0) goto L4c
            X.0kqJ r2 = X.C1339120kqJ.LIZIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "takePhoto  fail, ret="
            r1.append(r0)
            int r0 = r5.i2
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "XmojiTakePhotoComponent"
            X.C1G59.LIZLLL(r2, r0, r1)
            java.lang.Object r0 = r5.l1
            X.0R5n r0 = (X.C694400R5n) r0
            android.content.Context r1 = X.C2274291DtI.LJFF(r0)
            java.lang.String r0 = "拍摄失败,请稍后重试"
            com.bytedance.common.utility.UIUtils.displayToast(r1, r0)
            java.lang.Object r0 = r5.l1
            X.0R5n r0 = (X.C694400R5n) r0
            X.0Qyv<java.lang.Integer> r1 = r0.g
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
            r1.LJFF(r0)
        L49:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L4c:
            java.lang.Object r0 = r5.l1
            X.0R5n r0 = (X.C694400R5n) r0
            com.ss.android.ugc.aweme.im.service.model.AIEmojiRouteParam r0 = r0.e
            if (r0 == 0) goto Lae
            com.ss.android.ugc.aweme.im.service.IIMService r0 = com.ss.android.ugc.aweme.im.IMProxy.get()
            com.ss.android.ugc.aweme.im.service.service.IImEmojiService r1 = r0.getEmojiService()
            java.lang.Object r0 = r5.l1
            X.0R5n r0 = (X.C694400R5n) r0
            com.ss.android.ugc.aweme.im.service.model.AIEmojiRouteParam r0 = r0.e
            java.lang.String r0 = r0.getArtID()
            if (r0 != 0) goto L6a
            java.lang.String r0 = ""
        L6a:
            boolean r0 = r1.hasReachLimit(r0)
            if (r0 == 0) goto Lae
            java.lang.Object r0 = r5.l1
            X.0R5n r0 = (X.C694400R5n) r0
            android.app.Activity r3 = X.C2274291DtI.LJ(r0)
            java.lang.Object r0 = r5.l1
            X.0R5n r0 = (X.C694400R5n) r0
            android.app.Activity r2 = X.C2274291DtI.LJ(r0)
            java.lang.Object r0 = r5.l1
            X.0R5n r0 = (X.C694400R5n) r0
            com.ss.android.ugc.aweme.im.service.model.AIEmojiRouteParam r0 = r0.e
            java.lang.Boolean r1 = r0.isFestival()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto Laa
            r0 = 2131821668(0x7f110464, float:1.9276086E38)
        L95:
            java.lang.String r0 = r2.getString(r0)
            com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory.LIZJ(r3, r0)
            java.lang.Object r0 = r5.l1
            X.0R5n r0 = (X.C694400R5n) r0
            X.0Qyv<java.lang.Integer> r1 = r0.g
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
            r1.LJFF(r0)
            goto L49
        Laa:
            r0 = 2131821667(0x7f110463, float:1.9276084E38)
            goto L95
        Lae:
            java.lang.Object r0 = r5.l1
            X.0R5n r0 = (X.C694400R5n) r0
            X.0R5p r3 = r0.f
            java.lang.String r2 = r5.s0
            int r1 = r5.i3
            int r0 = r5.i4
            r3.h31(r1, r0, r2)
            java.lang.Object r0 = r5.l1
            X.0R5n r0 = (X.C694400R5n) r0
            X.0Qyv<java.lang.Integer> r1 = r0.g
            r0 = 2
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1.LJFF(r0)
            goto L49
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS1S1103000_16.call$1(Y.ACallableS1S1103000_16):java.lang.Object");
    }

    public ACallableS1S1103000_16(int i, Object obj, String str, int i2, int i3, int i4) {
        this.$t = i4;
        this.i2 = i;
        this.l1 = obj;
        this.s0 = str;
        this.i3 = i2;
        this.i4 = i3;
    }
}
