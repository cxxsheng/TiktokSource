package Y;

import X.C0KYC;
import X.C0R84;
import X.C0R8F;
import X.C1339120kqJ;
import X.C1G59;
import X.InterfaceC1759540vmP;
import android.graphics.Bitmap;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes9.dex */
public class AOSubscribeS0S1213100_16 implements ObservableOnSubscribe {
    public final int $t;
    public int i4;
    public int i5;
    public int i6;
    public long j7;
    public Object l1;
    public Object l2;
    public String s0;
    public boolean z3;

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter observableEmitter) {
        switch (this.$t) {
            case 0:
                subscribe$0(this, observableEmitter);
                break;
            case 1:
                subscribe$1(this, observableEmitter);
                break;
        }
    }

    public static final void subscribe$1(AOSubscribeS0S1213100_16 aOSubscribeS0S1213100_16, final ObservableEmitter observableEmitter) {
        final C0R84 c0r84 = (C0R84) aOSubscribeS0S1213100_16.l1;
        final int i = aOSubscribeS0S1213100_16.i4;
        final int i2 = aOSubscribeS0S1213100_16.i5;
        final String str = aOSubscribeS0S1213100_16.s0;
        final long j = aOSubscribeS0S1213100_16.j7;
        InterfaceC1759540vmP interfaceC1759540vmP = (InterfaceC1759540vmP) aOSubscribeS0S1213100_16.l2;
        boolean z = aOSubscribeS0S1213100_16.z3;
        int i3 = aOSubscribeS0S1213100_16.i6;
        c0r84.getClass();
        Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.JPEG;
        ((C0KYC) c0r84.LIZIZ()).LIZIZ = compressFormat;
        final String strLIZIZ = ((C0KYC) c0r84.LIZIZ()).LIZIZ();
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start shotScreenForPhoto photoPath: ");
        sb.append(strLIZIZ);
        C1G59.LJIILJJIL(c1339120kqJ, "PhotoShoot", StringBuilderCache.release(sb));
        c0r84.a.LJJ(strLIZIZ, i, i2, compressFormat, null, new Function2() { // from class: X.0R88
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                boolean z2;
                int i4;
                int i5;
                C0R84 c0r842 = c0r84;
                int i6 = i;
                int i7 = i2;
                String str2 = strLIZIZ;
                String str3 = str;
                long j2 = j;
                ObservableEmitter observableEmitter2 = observableEmitter;
                Bitmap bitmap = (Bitmap) obj;
                Integer num = (Integer) obj2;
                c0r842.getClass();
                if (bitmap != null && num.intValue() == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                C698080RJr.LIZIZ(LiveAudienceAvatarConfig.DEFAULT, Boolean.valueOf(z2), num, null, null, false, true, false, "single_normal_effect");
                ShortVideoContext shortVideoContext = c0r842.j;
                if (shortVideoContext != null && shortVideoContext.LJJJI()) {
                    i5 = i6;
                    i4 = i7;
                } else {
                    i4 = i6;
                    i5 = i7;
                }
                C0R8G c0r8g = new C0R8G(i4, i5, str2, bitmap, str3, num.intValue());
                c0r8g.LJIIJ = j2;
                c0r8g.LJIIJJI = System.currentTimeMillis();
                C1339120kqJ c1339120kqJ2 = C1339120kqJ.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("bitmap ret shotScreenForPhoto by origin bitmap callback");
                sb2.append(i6);
                sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                sb2.append(i7);
                C1G59.LJIILJJIL(c1339120kqJ2, "PhotoShoot", StringBuilderCache.release(sb2));
                observableEmitter2.onNext(c0r8g);
                observableEmitter2.onComplete();
                return Unit.INSTANCE;
            }
        }, interfaceC1759540vmP, z, i3);
    }

    public static final void subscribe$0(AOSubscribeS0S1213100_16 aOSubscribeS0S1213100_16, ObservableEmitter observableEmitter) {
        C0R84 c0r84 = (C0R84) aOSubscribeS0S1213100_16.l1;
        int i = aOSubscribeS0S1213100_16.i4;
        int i2 = aOSubscribeS0S1213100_16.i5;
        InterfaceC1759540vmP interfaceC1759540vmP = (InterfaceC1759540vmP) aOSubscribeS0S1213100_16.l2;
        boolean z = aOSubscribeS0S1213100_16.z3;
        String str = aOSubscribeS0S1213100_16.s0;
        long j = aOSubscribeS0S1213100_16.j7;
        int i3 = aOSubscribeS0S1213100_16.i6;
        c0r84.getClass();
        Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.JPEG;
        ((C0KYC) c0r84.LIZIZ()).LIZIZ = compressFormat;
        String strLIZIZ = ((C0KYC) c0r84.LIZIZ()).LIZIZ();
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start shotScreenForPhoto photoPath: ");
        sb.append(strLIZIZ);
        C1G59.LJIILJJIL(c1339120kqJ, "PhotoShoot", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("start shotScreenForPhoto by glcache: ");
        sb2.append(i);
        sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb2.append(i2);
        sb2.append(", photoPath: ");
        sb2.append(strLIZIZ);
        C1G59.LJIILJJIL(c1339120kqJ, "PhotoShoot", StringBuilderCache.release(sb2));
        c0r84.a.LJIIZILJ(strLIZIZ, i, i2, compressFormat, interfaceC1759540vmP, z, new C0R8F(c0r84, i, i2, strLIZIZ, str, j, observableEmitter, compressFormat, interfaceC1759540vmP, z, i3), i3);
    }

    public AOSubscribeS0S1213100_16(int i, int i2, int i3, long j, InterfaceC1759540vmP interfaceC1759540vmP, C0R84 c0r84, String str, boolean z, int i4) {
        this.$t = i4;
        if (i4 != 0) {
            this.l1 = c0r84;
            this.i4 = i;
            this.i5 = i2;
            this.s0 = str;
            this.j7 = j;
            this.l2 = interfaceC1759540vmP;
            this.z3 = z;
            this.i6 = i3;
            return;
        }
        this.l1 = c0r84;
        this.i4 = i;
        this.i5 = i2;
        this.l2 = interfaceC1759540vmP;
        this.z3 = z;
        this.s0 = str;
        this.j7 = j;
        this.i6 = i3;
    }
}
