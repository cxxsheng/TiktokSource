package X;

import android.content.Context;
import androidx.appcompat.widget.AppCompatTextView;
import com.bytedance.im.core.model.Conversation;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yNT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1859400yNT extends AbstractC1859420yNV {
    public final Context LJ;
    public final AbstractC1859050yMu LJFF;
    public final Conversation LJI;
    public final AppCompatTextView LJII;
    public Long LJIIIIZZ;

    @Override // X.AbstractC1859420yNV
    public final int LJ() {
        return 4;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00c2  */
    @Override // X.AbstractC1859420yNV
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(int r8, kotlin.jvm.functions.Function1<? super java.lang.CharSequence, kotlin.Unit> r9) {
        /*
            Method dump skipped, instructions count: 347
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1859400yNT.LIZIZ(int, kotlin.jvm.functions.Function1):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1859400yNT(Context context, AbstractC1859050yMu session, Conversation conversation, AppCompatTextView sessionTextView) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        Intrinsics.checkNotNullParameter(sessionTextView, "sessionTextView");
        this.LJ = context;
        this.LJFF = session;
        this.LJI = conversation;
        this.LJII = sessionTextView;
    }
}
