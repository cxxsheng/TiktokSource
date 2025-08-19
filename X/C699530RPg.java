package X;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RPg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C699530RPg implements InterfaceC692370Qz2 {
    public final Context LIZ;
    public final ShortVideoContext LIZIZ;
    public final Function1<C0RVK<?>, Unit> LIZJ;
    public C0RVK LIZLLL;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0082  */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.0RQL] */
    @Override // X.InterfaceC692370Qz2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final <T> com.ss.android.ugc.aweme.sticker.dispatcher.inteceptor.InterceptResult LIZ(final X.C0RVK<T> r8) {
        /*
            r7 = this;
            java.lang.String r0 = "request"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            X.0RVK r0 = r7.LIZLLL
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r8)
            r3 = 1
            r2 = 0
            if (r0 != 0) goto L82
            boolean r0 = r8 instanceof X.C700680RTr
            if (r0 == 0) goto L82
            r0 = r8
            X.0RTr r0 = (X.C700680RTr) r0
            com.ss.android.ugc.effectmanager.effect.model.Effect r0 = r0.LIZ
            java.util.List r1 = r0.getTags()
            if (r1 != 0) goto L23
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
        L23:
            java.lang.String r0 = "strong_beat"
            boolean r0 = r1.contains(r0)
            if (r0 == 0) goto L82
            com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r0 = r7.LIZIZ
            java.lang.String r0 = r0.d
            if (r0 == 0) goto L82
            int r0 = r0.length()
            if (r0 == 0) goto L82
            com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r0 = r7.LIZIZ
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r0.n
            if (r0 == 0) goto L82
            X.0Tsv r0 = X.C2268221DjV.LIZ()
            X.1AOH r1 = r0.LJLJLLL()
            com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r0 = r7.LIZIZ
            java.lang.String r0 = r0.getMusicPath()
            java.lang.String r0 = r1.LJFF(r0)
            boolean r0 = com.ss.android.ugc.tools.utils.FileUtils.LIZJ(r0)
            if (r0 != 0) goto L82
            r0 = 1
        L56:
            r6 = 0
            if (r0 == 0) goto L84
            r7.LIZLLL = r8
            X.0Tsv r0 = X.C2268221DjV.LIZ()
            X.1AOH r5 = r0.LJLJLLL()
            android.content.Context r4 = r7.LIZ
            com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r0 = r7.LIZIZ
            java.lang.String r2 = r0.d
            if (r2 != 0) goto L6d
            java.lang.String r2 = ""
        L6d:
            com.ss.android.ugc.aweme.base.model.UrlModel r1 = r0.n
            java.lang.String r0 = "mMusicStrongBeatUrl"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            X.0RQL r0 = new X.0RQL
            r0.<init>()
            r5.LJJJJLL(r4, r2, r1, r0)
            com.ss.android.ugc.aweme.sticker.dispatcher.inteceptor.InterceptResult r0 = new com.ss.android.ugc.aweme.sticker.dispatcher.inteceptor.InterceptResult
            r0.<init>(r3, r6)
            return r0
        L82:
            r0 = 0
            goto L56
        L84:
            com.ss.android.ugc.aweme.sticker.dispatcher.inteceptor.InterceptResult r0 = new com.ss.android.ugc.aweme.sticker.dispatcher.inteceptor.InterceptResult
            r0.<init>(r2, r6)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C699530RPg.LIZ(X.0RVK):com.ss.android.ugc.aweme.sticker.dispatcher.inteceptor.InterceptResult");
    }

    public C699530RPg(AppCompatActivity context, ShortVideoContext shortVideoContext, Function1 beatMusicDownloadCallback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(beatMusicDownloadCallback, "beatMusicDownloadCallback");
        this.LIZ = context;
        this.LIZIZ = shortVideoContext;
        this.LIZJ = beatMusicDownloadCallback;
    }
}
