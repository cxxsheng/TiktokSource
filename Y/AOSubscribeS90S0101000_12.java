package Y;

import android.graphics.Bitmap;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.fp.compat.ConsumerC;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.comment.model.ImageModel;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class AOSubscribeS90S0101000_12 implements ObservableOnSubscribe {
    public final int $t;
    public int i1;
    public Object l0;

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter<String> observableEmitter) throws Throwable {
        switch (this.$t) {
            case 0:
                subscribe$0(this, observableEmitter);
                break;
            case 1:
                subscribe$1(this, observableEmitter);
                break;
        }
    }

    public AOSubscribeS90S0101000_12(ImageModel imageModel, int i) {
        this.$t = i;
        this.l0 = imageModel;
        this.i1 = 10485760;
    }

    public static final void subscribe$1(AOSubscribeS90S0101000_12 aOSubscribeS90S0101000_12, final ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        UrlModel urlModel = (UrlModel) aOSubscribeS90S0101000_12.l0;
        final int i = aOSubscribeS90S0101000_12.i1;
        FrescoHelper.loadBitmapSynchronized(urlModel, 0, 0, new ConsumerC() { // from class: X.0JgQ
            @Override // com.ss.android.ugc.aweme.base.fp.compat.ConsumerC
            public final void accept(Object obj) {
                Bitmap bitmap = (Bitmap) obj;
                if (!emitter.isDisposed()) {
                    if (bitmap == null) {
                        emitter.onError(new Throwable("load remote url fails"));
                    } else {
                        emitter.onNext(new C502480JgR(i, bitmap));
                        emitter.onComplete();
                    }
                }
            }
        });
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:32|(1:39)(2:36|(1:38))|40|(2:142|41)|49|132|50|53|(4:146|54|(1:58)|59)|(10:64|144|65|(1:67)|68|136|69|116|(1:118)(1:125)|119)(5:63|80|116|(0)(0)|119)) */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x012c, code lost:
    
        r2 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x012d, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, "c.s.a.u.aw.com4.h.ima6", "satfi", "java/lang/Exception", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        r1 = com.bytedance.memoryx.StringBuilderCache.get();
        r1.append("BdFileSystem.getFile error: ");
        r1.append(r2.getMessage());
        X.C1052230dNa.LIZ(com.bytedance.memoryx.StringBuilderCache.release(r1));
        r2 = com.ss.android.ugc.aweme.video.FileHelper.LJIIIZ("commentImage");
        r1 = com.bytedance.memoryx.StringBuilderCache.get();
        r1.append('{');
        r1.append(r9);
        r1.append("}_temp.jpeg");
        r3 = new java.io.File(r2, com.bytedance.memoryx.StringBuilderCache.release(r1));
     */
    /* JADX WARN: Removed duplicated region for block: B:113:0x02d5  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x031a  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x034b  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0245 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:147:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01aa A[Catch: Exception -> 0x020d, all -> 0x0261, TryCatch #11 {Exception -> 0x020d, all -> 0x0261, blocks: (B:54:0x0184, B:56:0x01aa, B:58:0x01b0, B:59:0x01c6, B:61:0x01d1, B:63:0x01d7, B:64:0x01ee), top: B:146:0x0184 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01d1 A[Catch: Exception -> 0x020d, all -> 0x0261, TryCatch #11 {Exception -> 0x020d, all -> 0x0261, blocks: (B:54:0x0184, B:56:0x01aa, B:58:0x01b0, B:59:0x01c6, B:61:0x01d1, B:63:0x01d7, B:64:0x01ee), top: B:146:0x0184 }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01fd A[Catch: Exception -> 0x020b, all -> 0x0241, TryCatch #12 {Exception -> 0x020b, all -> 0x0241, blocks: (B:65:0x01f3, B:67:0x01fd, B:68:0x0203), top: B:144:0x01f3 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void subscribe$0(Y.AOSubscribeS90S0101000_12 r16, io.reactivex.ObservableEmitter r17) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 858
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AOSubscribeS90S0101000_12.subscribe$0(Y.AOSubscribeS90S0101000_12, io.reactivex.ObservableEmitter):void");
    }

    public AOSubscribeS90S0101000_12(UrlModel urlModel, int i, int i2) {
        this.$t = i2;
        this.l0 = urlModel;
        this.i1 = i;
    }
}
