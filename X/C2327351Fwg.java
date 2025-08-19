package X;

import com.bytedance.services.apm.api.EnsureManager;
import com.larus.business.markdown.api.depend.IMarkdownEnsureManager;
import com.larus.business.markdown.api.depend.IMarkdownLogger;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Fwg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2327351Fwg {
    public final C2327341Fwf LIZ = new IMarkdownEnsureManager() { // from class: X.1Fwf
        @Override // com.larus.business.markdown.api.depend.IMarkdownEnsureManager
        public final void ensureNotReachHere(Throwable t2, String msg) {
            Intrinsics.checkNotNullParameter(t2, "t");
            Intrinsics.checkNotNullParameter(msg, "msg");
            EnsureManager.ensureNotReachHere(t2, msg);
        }
    };
    public final C1209500hTF LIZIZ = new IMarkdownLogger() { // from class: X.0hTF
        @Override // com.larus.business.markdown.api.depend.IMarkdownLogger
        public final void v(String tag, String str) {
            Intrinsics.checkNotNullParameter(tag, "tag");
        }

        @Override // com.larus.business.markdown.api.depend.IMarkdownLogger
        public final void d(String tag, String str) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            if (str != null) {
                C1200500hEj.LIZIZ(tag, str);
            }
        }

        @Override // com.larus.business.markdown.api.depend.IMarkdownLogger
        public final void e(String tag, String str) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            C1200500hEj.LJ(tag, str, null);
        }

        @Override // com.larus.business.markdown.api.depend.IMarkdownLogger
        public final void i(String tag, String str) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            if (str != null) {
                C1200500hEj.LJII(tag, str);
            }
        }

        @Override // com.larus.business.markdown.api.depend.IMarkdownLogger
        public final void w(String tag, String str) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            C1200500hEj.LJIIIIZZ(tag, str);
        }

        @Override // com.larus.business.markdown.api.depend.IMarkdownLogger
        public final void w(String tag, Throwable th) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            C1200500hEj.LJIIIZ(tag, null, th);
        }

        @Override // com.larus.business.markdown.api.depend.IMarkdownLogger
        public final void w(String tag, String str, Throwable th) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            C1200500hEj.LJIIIIZZ(tag, str);
        }

        @Override // com.larus.business.markdown.api.depend.IMarkdownLogger
        public final void e(String tag, String str, Throwable th) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            C1200500hEj.LJ(tag, str, th);
        }
    };
}
