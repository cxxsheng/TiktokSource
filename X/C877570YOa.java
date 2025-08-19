package X;

import android.content.Context;
import android.view.View;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YOa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public class C877570YOa implements InterfaceC867880XuR, InterfaceC867580Xtx {
    public final C0YOX LIZ;
    public final C960403iR LIZIZ;
    public Aweme LIZJ;
    public final View LIZLLL;

    @Override // X.InterfaceC867580Xtx
    public void LIZ() {
    }

    @Override // X.InterfaceC867880XuR
    public void LIZIZ(View v, Aweme aweme) {
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
    }

    public void LIZJ() {
    }

    public void LIZLLL() {
    }

    public void LJIJI() {
    }

    @Override // X.InterfaceC867580Xtx
    public void onPlayCompleted() {
    }

    @Override // X.InterfaceC867580Xtx
    public void onPlayProgressChange(String str, long j, long j2) {
    }

    @Override // X.InterfaceC867580Xtx
    public final void onRenderFirstFrame() {
        throw null;
    }

    @Override // X.InterfaceC867880XuR
    public void onResume() {
    }

    @Override // X.InterfaceC867880XuR
    public void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
    }

    public final AwemeRawAd LJIILLIIL() {
        Aweme aweme = this.LIZJ;
        if (aweme != null) {
            return AwemeRawAdExtensions.LIZIZ(aweme);
        }
        return null;
    }

    public final Context LJIIZILJ() {
        return this.LIZ.LIZ.getContext();
    }

    public Pair<Boolean, Long> LJIJ() {
        return TuplesKt.to(Boolean.FALSE, 0L);
    }

    public void LJIILL(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.LIZJ = aweme;
    }

    public C877570YOa(C0YOX searchAdElementParam) {
        Intrinsics.checkNotNullParameter(searchAdElementParam, "searchAdElementParam");
        this.LIZ = searchAdElementParam;
        this.LIZIZ = searchAdElementParam.LIZIZ;
        this.LIZLLL = searchAdElementParam.LIZ;
    }
}
