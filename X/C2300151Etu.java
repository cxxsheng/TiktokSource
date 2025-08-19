package X;

import android.app.Application;
import android.content.Context;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.larus.business.markdown.api.MarkdownService;
import com.larus.business.markdown.api.model.IMarkwonStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Etu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class C2300151Etu {
    public final C1IMM LIZ;
    public MarkdownService LIZIZ;
    public IMarkwonStruct LIZJ;
    public IMarkwonStruct LIZLLL;

    public C2300151Etu(C1IMM config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = config;
    }

    public final MarkdownService LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (this.LIZIZ == null && this.LIZIZ == null) {
            MarkdownService.Companion companion = MarkdownService.Companion;
            MarkdownService markdownServiceCreateService = companion.createService();
            if (markdownServiceCreateService != null) {
                this.LIZ.LIZJ.getClass();
                Application application = ApplicationHolder.getApplication();
                Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
                markdownServiceCreateService.init(application, this.LIZ);
                markdownServiceCreateService.registerLinkResolver(this.LIZ.LIZ.LIZJ());
            } else {
                markdownServiceCreateService = null;
            }
            this.LIZIZ = markdownServiceCreateService;
            companion.initLogger(this.LIZ.LIZJ.LIZIZ);
            companion.initEnsureManager(this.LIZ.LIZJ.LIZ);
        }
        return this.LIZIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:43:0x011b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List LIZIZ(final X.C2300151Etu r20, java.lang.String r21, android.view.ViewGroup r22, com.ss.android.ugc.aweme.search.ai.basecore.component.LoadingIndicatorSpan r23, boolean r24, boolean r25, java.util.List r26, kotlin.jvm.functions.Function5 r27, kotlin.jvm.functions.Function1 r28, final kotlin.jvm.functions.Function3 r29, kotlin.jvm.functions.Function2 r30, final java.util.Map r31) {
        /*
            Method dump skipped, instructions count: 289
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2300151Etu.LIZIZ(X.1Etu, java.lang.String, android.view.ViewGroup, com.ss.android.ugc.aweme.search.ai.basecore.component.LoadingIndicatorSpan, boolean, boolean, java.util.List, kotlin.jvm.functions.Function5, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function2, java.util.Map):java.util.List");
    }
}
