package X;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.ss.android.ugc.aweme.common.keyboard.MeasureLinearLayout;
import com.ss.android.ugc.aweme.sharer.ui.ITipParams;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y2i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1846530y2i extends C1844300xz7 {
    public final ViewGroup LIZLLL;
    public final ViewGroup LJ;
    public final FrameLayout LJFF;
    public final boolean LJI;
    public final MeasureLinearLayout LJII;
    public final Map<String, Object> LJIIIIZZ;
    public final int LJIIIZ;
    public final View LJIIJ;
    public final LinearLayout LJIIJJI;
    public final int LJIIL;
    public final Lazy LJIILIIL;

    public final boolean LIZ() {
        return ((Boolean) this.LJIILIIL.getValue()).booleanValue();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C1846530y2i(Activity context, SharePackage sharePackage, ViewGroup headerContainer, ViewGroup editContainer, FrameLayout sendContainer, boolean z, MeasureLinearLayout rootContainer, Map extra, int i, ITipParams iTipParams, View view, LinearLayout linearLayout, int i2, int i3) {
        ITipParams iTipParams2 = iTipParams;
        View view2 = view;
        int i4 = i2;
        z = (i3 & 32) != 0 ? false : z;
        extra = (i3 & 128) != 0 ? new LinkedHashMap() : extra;
        int i5 = (i3 & 256) == 0 ? i : 0;
        iTipParams2 = (i3 & 512) != 0 ? null : iTipParams2;
        view2 = (i3 & 1024) != 0 ? null : view2;
        LinearLayout linearLayout2 = (i3 & 2048) == 0 ? linearLayout : null;
        i4 = (i3 & 4096) != 0 ? -1 : i4;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(headerContainer, "headerContainer");
        Intrinsics.checkNotNullParameter(editContainer, "editContainer");
        Intrinsics.checkNotNullParameter(sendContainer, "sendContainer");
        Intrinsics.checkNotNullParameter(rootContainer, "rootContainer");
        Intrinsics.checkNotNullParameter(extra, "extra");
        super(context, sharePackage, iTipParams2, 4);
        this.LIZLLL = headerContainer;
        this.LJ = editContainer;
        this.LJFF = sendContainer;
        this.LJI = z;
        this.LJII = rootContainer;
        this.LJIIIIZZ = extra;
        this.LJIIIZ = i5;
        this.LJIIJ = view2;
        this.LJIIJJI = linearLayout2;
        this.LJIIL = i4;
        this.LJIILIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 801));
    }
}
