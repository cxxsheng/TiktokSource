package X;

import com.ss.android.ugc.aweme.newmoment.NewMomentEnterEditParam;
import com.ss.android.ugc.aweme.shortvideo.RecordPerfData;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.record.RecordRatioApiComponent;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RWy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public class C701530RWy extends AbstractC753930Tb2 {
    public final Function0<InterfaceC688630Qt0> a;
    public final Function0<InterfaceC690940Qwj> b;
    public final Function0<C0R23> c;
    public final Function0<RecordRatioApiComponent> d;
    public final Function0<InterfaceC687550QrG> e;
    public final NewMomentEnterEditParam f;
    public ShortVideoContext g;
    public long h;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:163:0x052d  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0562  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0567  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x05a8  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x05e2  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0609  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x066a  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0676  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0680  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x069e  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x071a  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0776  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x078e  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0881  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0889  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x088d A[PHI: r1
      0x088d: PHI (r1v66 java.lang.String) = (r1v65 java.lang.String), (r1v68 java.lang.String) binds: [B:242:0x088a, B:237:0x087f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:245:0x088f  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0891  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0894  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0897  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x089a  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x089e  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x093c  */
    /* JADX WARN: Type inference failed for: r0v48, types: [android.content.Intent] */
    /* JADX WARN: Type inference failed for: r13v17, types: [android.os.Parcelable] */
    /* JADX WARN: Type inference failed for: r13v35 */
    /* JADX WARN: Type inference failed for: r13v45 */
    @Override // X.AbstractC753930Tb2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(X.C0T42 r55, X.C0R93 r56) {
        /*
            Method dump skipped, instructions count: 2396
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C701530RWy.LIZJ(X.0T42, X.0R93):void");
    }

    public final ShortVideoContext LIZLLL() {
        ShortVideoContext shortVideoContext = this.g;
        if (shortVideoContext != null) {
            return shortVideoContext;
        }
        Intrinsics.throwUninitializedPropertyAccessException("shortVideoContext");
        return null;
    }

    public void LJ() {
        LIZLLL().E6 = new RecordPerfData("camera_record_photo", Long.valueOf(this.h));
    }

    public /* synthetic */ C701530RWy(Function0 function0, Function0 function02, Function0 function03, Function0 function04, Function0 function05) {
        this(function0, function02, function03, function04, function05, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C701530RWy(Function0<? extends InterfaceC688630Qt0> stickerApi, Function0<? extends InterfaceC690940Qwj> beautyApi, Function0<? extends C0R23> filterApi, Function0<? extends RecordRatioApiComponent> recordRatioApi, Function0<? extends InterfaceC687550QrG> cameraApi, NewMomentEnterEditParam newMomentEnterEditParam) {
        Intrinsics.checkNotNullParameter(stickerApi, "stickerApi");
        Intrinsics.checkNotNullParameter(beautyApi, "beautyApi");
        Intrinsics.checkNotNullParameter(filterApi, "filterApi");
        Intrinsics.checkNotNullParameter(recordRatioApi, "recordRatioApi");
        Intrinsics.checkNotNullParameter(cameraApi, "cameraApi");
        this.a = stickerApi;
        this.b = beautyApi;
        this.c = filterApi;
        this.d = recordRatioApi;
        this.e = cameraApi;
        this.f = newMomentEnterEditParam;
        this.h = System.currentTimeMillis();
    }
}
