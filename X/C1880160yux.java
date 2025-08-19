package X;

import android.net.Uri;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.album.TarotProcessorScene;
import com.ss.android.ugc.aweme.album.importpipeline.core.v2.SyncProcessor;
import com.ss.android.ugc.aweme.album.importpipeline.tasks.image.TarotDraftCopyException;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.tools.draft.repository.DraftPathService;
import java.io.File;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS45S0200100_37;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* renamed from: X.0yux, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1880160yux extends SyncProcessor<C1879630yu6> {
    public final String LJ;

    @Override // X.InterfaceC376410Eia
    public final TarotProcessorScene LIZ() {
        return TarotProcessorScene.VideoPreCopyProcessorScene;
    }

    @Override // com.ss.android.ugc.aweme.album.importpipeline.core.v2.SyncProcessor
    public final Unit LJ(C1880290yvA c1880290yvA) {
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1880160yux(CoroutineScope scope) {
        super(scope);
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.LJ = TarotProcessorScene.VideoPreCopyProcessorScene.getScene();
    }

    public final Uri LJI(C1880220yv3 c1880220yv3, C1879630yu6 c1879630yu6) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        DraftPathService draftPathServiceLJ = C2268221DjV.LIZ().LJLL().LJ(c1880220yv3.LIZ);
        String str = c1880220yv3.LIZ;
        String str2 = c1879630yu6.LJI().LIZIZ.LJIILLIIL;
        DraftResourceType draftResourceType = DraftResourceType.INFINI_PREVIEW;
        String strLIZ = C1893310zGA.LIZ(str, str2, draftResourceType.getNameSpace());
        File fileLIZ = C1898770zOy.LIZ(strLIZ, true);
        if (fileLIZ.exists()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("copyFile: ");
            sb.append(strLIZ);
            sb.append(", has cache jump this copy task ");
            C1880170yuy.LIZ(StringBuilderCache.release(sb));
            Uri uriFromFile = Uri.fromFile(fileLIZ);
            Intrinsics.checkNotNullExpressionValue(uriFromFile, "fromFile(...)");
            return uriFromFile;
        }
        File fileLIZJ = draftPathServiceLJ.LIZJ(c1879630yu6.LJI().LIZIZ.LJIILLIIL, strLIZ, draftResourceType);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("copyFile: ");
        sb2.append(strLIZ);
        sb2.append(", srcFilePath:");
        sb2.append(c1879630yu6.LIZIZ.LJIILLIIL);
        sb2.append(", newFileName:");
        sb2.append(strLIZ);
        sb2.append(" cost time: ");
        sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
        C1880170yuy.LIZ(StringBuilderCache.release(sb2));
        if (fileLIZJ != null) {
            CreativeMonitorExperiment.LJII("tarot_pre_copy_duration", new ALambdaS45S0200100_37(jCurrentTimeMillis, this, fileLIZJ, 2));
            Uri uriFromFile2 = Uri.fromFile(fileLIZJ);
            Intrinsics.checkNotNullExpressionValue(uriFromFile2, "fromFile(...)");
            return uriFromFile2;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("copyFile: ");
        sb3.append(strLIZ);
        sb3.append(", copy file failed");
        C1880170yuy.LIZ(StringBuilderCache.release(sb3));
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("copyFile: ");
        sb4.append(strLIZ);
        sb4.append(", copy file failed");
        throw new TarotDraftCopyException(StringBuilderCache.release(sb4));
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0010  */
    @Override // com.ss.android.ugc.aweme.album.importpipeline.core.v2.SyncProcessor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZLLL(final X.C1880290yvA r3, final X.C1880220yv3 r4, X.C1879630yu6 r5, X.InterfaceC376400EiZ<X.C1879630yu6> r6, kotlin.coroutines.Continuation<? super X.C1879630yu6> r7) {
        /*
            r2 = this;
            X.0yu6 r5 = (X.C1879630yu6) r5
            if (r5 == 0) goto L24
            java.lang.Integer r0 = r4.LIZJ
            if (r0 == 0) goto L25
            int r1 = r0.intValue()
            r0 = 49
            if (r1 != r0) goto L25
        L10:
            X.0yu5 r0 = r5.LJI()
            boolean r0 = r0.LJFF
            if (r0 != 0) goto L32
            java.util.concurrent.Executor r1 = com.ss.android.ugc.aweme.album.importpipeline.DefaultSchedules.LIZJ()
            X.0yuA r0 = new X.0yuA
            r0.<init>()
            r1.execute(r0)
        L24:
            return r5
        L25:
            X.0Ted r1 = r5.LIZIZ
            boolean r0 = r1.LJIIL
            if (r0 != 0) goto L32
            boolean r0 = r1.LIZ()
            if (r0 != 0) goto L32
            goto L10
        L32:
            X.0yvG r1 = r4.LJFF
            if (r1 == 0) goto L24
            java.lang.String r0 = r2.LJ
            r1.LIZIZ(r4, r0)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1880160yux.LIZLLL(X.0yvA, X.0yv3, java.lang.Object, X.0EiZ, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
