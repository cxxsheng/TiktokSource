package X;

import android.content.Context;
import androidx.appcompat.widget.AppCompatTextView;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.lighten.loader.SmartImageView;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yNP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public class C1859360yNP extends AbstractC1859420yNV {
    public final Context LJ;
    public final AbstractC1859050yMu LJFF;
    public final Conversation LJI;
    public final SmartImageView LJII;
    public final AppCompatTextView LJIIIIZZ;

    @Override // X.AbstractC1859420yNV
    public int LJ() {
        return 10;
    }

    @Override // X.AbstractC1859420yNV
    public final boolean LJII() {
        if (LJ() == 10) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC1859420yNV
    public Set<C1753490vce> LIZ() {
        return SetsKt__SetsKt.mutableSetOf(new C1753490vce(11, true));
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x0169  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.CharSequence LJIIIIZZ() {
        /*
            Method dump skipped, instructions count: 465
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1859360yNP.LJIIIIZZ():java.lang.CharSequence");
    }

    @Override // X.AbstractC1859420yNV
    public void LIZIZ(int i, Function1<? super CharSequence, Unit> hintGetCallBack) {
        Intrinsics.checkNotNullParameter(hintGetCallBack, "hintGetCallBack");
        hintGetCallBack.invoke(LJIIIIZZ());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1859360yNP(Context context, AbstractC1859050yMu session, Conversation conversation, SmartImageView sessionIcon, AppCompatTextView sessionTextView) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(sessionIcon, "sessionIcon");
        Intrinsics.checkNotNullParameter(sessionTextView, "sessionTextView");
        this.LJ = context;
        this.LJFF = session;
        this.LJI = conversation;
        this.LJII = sessionIcon;
        this.LJIIIIZZ = sessionTextView;
    }
}
