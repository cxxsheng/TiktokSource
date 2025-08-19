package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.tools.image.AVFrescoHelper;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0TIB, reason: invalid class name */
/* loaded from: classes11.dex */
public final /* synthetic */ class C0TIB implements Function1 {
    public final /* synthetic */ C0TIC a;
    public final /* synthetic */ long b;

    public /* synthetic */ C0TIB(C0TIC c0tic, long j) {
        this.a = c0tic;
        this.b = j;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        C0TIC c0tic = this.a;
        long j = this.b;
        Uri uri = (Uri) obj;
        if (c0tic.LIZIZ.u != null) {
            if (uri != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("generate bitmap success path: ");
                sb.append(uri);
                C03I7.LIZ(StringBuilderCache.release(sb));
                c0tic.LIZIZ.F.setVideoCoverPath(uri.toString());
                AVFrescoHelper.bindImage(c0tic.LIZIZ.u, uri.toString());
                if (c0tic.LIZIZ.x.getVisibility() == 0) {
                    AVFrescoHelper.bindImage(c0tic.LIZIZ.x, uri.toString());
                }
            } else {
                try {
                    C0TH7 c0th7 = c0tic.LIZIZ;
                    c0th7.u.setImageBitmap(c0th7.K);
                    if (c0tic.LIZIZ.x.getVisibility() == 0) {
                        C0TH7 c0th72 = c0tic.LIZIZ;
                        c0th72.x.setImageBitmap(c0th72.K);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.VideoPublishFragment$24", "lambda$onGetVideoCoverSuccess$0", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
        C0TH7 c0th73 = c0tic.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("load video cover time = ");
        sb2.append(System.currentTimeMillis() - j);
        c0th73.log(StringBuilderCache.release(sb2));
        return Unit.INSTANCE;
    }
}
