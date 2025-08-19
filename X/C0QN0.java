package X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0QN0, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0QN0 {
    public final List<C0QQ5<C1879630yu6>> LIZ;
    public Function1<? super Integer, Unit> LIZIZ;

    public final int LIZ() {
        float progress;
        Iterator it = ((ArrayList) this.LIZ).iterator();
        float f = 0.0f;
        float f2 = 0.0f;
        while (it.hasNext()) {
            C0QQ5 c0qq5 = (C0QQ5) it.next();
            if (c0qq5 != null) {
                progress = c0qq5.getProgress();
            } else {
                progress = 0.0f;
            }
            f2 += progress;
        }
        float size = (f2 / ((ArrayList) this.LIZ).size()) * 100;
        if (size >= 0.0f) {
            f = 100.0f;
            if (size <= 100.0f) {
                f = size;
            }
        }
        return (int) f;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C0QN0(com.ss.android.ugc.aweme.album.importpipeline.Tarot r6, com.ss.android.ugc.aweme.album.importpipeline.TarotV2 r7, java.util.List<? extends com.ss.android.ugc.aweme.mediachoose.helper.MediaModel> r8, androidx.lifecycle.LifecycleOwner r9) {
        /*
            r5 = this;
            java.lang.String r0 = "videosInfo"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "lifecycleOwner"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            r5.<init>()
            java.util.ArrayList r4 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r8, r0)
            r4.<init>(r0)
            java.util.Iterator r3 = r8.iterator()
        L1c:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L54
            java.lang.Object r2 = r3.next()
            com.ss.android.ugc.aweme.mediachoose.helper.MediaModel r2 = (com.ss.android.ugc.aweme.mediachoose.helper.MediaModel) r2
            java.lang.String r1 = "parse(...)"
            if (r6 == 0) goto L3d
            java.lang.String r0 = r2.getFileLocalUriPath()
            android.net.Uri r0 = android.net.Uri.parse(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            X.0QQ5 r0 = r6.LIZJ(r0)
            if (r0 != 0) goto L4e
        L3d:
            if (r7 == 0) goto L52
            java.lang.String r0 = r2.getFileLocalUriPath()
            android.net.Uri r0 = android.net.Uri.parse(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            X.0QQ5 r0 = r7.LIZJ(r0)
        L4e:
            r4.add(r0)
            goto L1c
        L52:
            r0 = 0
            goto L4e
        L54:
            r5.LIZ = r4
            java.util.Iterator r2 = r4.iterator()
        L5a:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L7e
            java.lang.Object r1 = r2.next()
            X.0QQ5 r1 = (X.C0QQ5) r1
            if (r6 == 0) goto L73
            if (r1 == 0) goto L5a
            X.0QN1 r0 = new X.0QN1
            r0.<init>()
            r1.LIZJ(r0)
            goto L5a
        L73:
            if (r1 == 0) goto L5a
            X.0QN2 r0 = new X.0QN2
            r0.<init>()
            r1.LJFF(r9, r0)
            goto L5a
        L7e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0QN0.<init>(com.ss.android.ugc.aweme.album.importpipeline.Tarot, com.ss.android.ugc.aweme.album.importpipeline.TarotV2, java.util.List, androidx.lifecycle.LifecycleOwner):void");
    }
}
