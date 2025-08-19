package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.im.zoom.IMViewZoomContextWrapper;
import com.ss.android.ugc.aweme.im.zoom.IMViewZoomProxyActivityWrapper;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15jg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20644915jg extends LayoutInflater {
    public final LayoutInflater LIZ;
    public final LayoutInflater LIZIZ;

    @Override // android.view.LayoutInflater
    public final LayoutInflater cloneInContext(Context newContext) {
        Intrinsics.checkNotNullParameter(newContext, "newContext");
        LayoutInflater layoutInflaterCloneInContext = this.LIZ.cloneInContext(newContext);
        Intrinsics.checkNotNullExpressionValue(layoutInflaterCloneInContext, "cloneInContext(...)");
        return layoutInflaterCloneInContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20644915jg(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        if (context instanceof IMViewZoomProxyActivityWrapper) {
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(((IMViewZoomProxyActivityWrapper) context).a);
            Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
            this.LIZ = layoutInflaterFrom;
            LayoutInflater layoutInflaterCloneInContext = layoutInflaterFrom.cloneInContext(context);
            Intrinsics.checkNotNullExpressionValue(layoutInflaterCloneInContext, "cloneInContext(...)");
            this.LIZIZ = layoutInflaterCloneInContext;
            return;
        }
        if (context instanceof ActivityC20710815uJ) {
            LayoutInflater layoutInflaterFrom2 = LayoutInflater.from(((ActivityC20710815uJ) context).a);
            Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom2, "from(...)");
            this.LIZ = layoutInflaterFrom2;
            LayoutInflater layoutInflaterCloneInContext2 = layoutInflaterFrom2.cloneInContext(context);
            Intrinsics.checkNotNullExpressionValue(layoutInflaterCloneInContext2, "cloneInContext(...)");
            this.LIZIZ = layoutInflaterCloneInContext2;
            return;
        }
        if (context instanceof IMViewZoomContextWrapper) {
            LayoutInflater layoutInflaterFrom3 = LayoutInflater.from(((IMViewZoomContextWrapper) context).LIZ);
            Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom3, "from(...)");
            this.LIZ = layoutInflaterFrom3;
            LayoutInflater layoutInflaterCloneInContext3 = layoutInflaterFrom3.cloneInContext(context);
            Intrinsics.checkNotNullExpressionValue(layoutInflaterCloneInContext3, "cloneInContext(...)");
            this.LIZIZ = layoutInflaterCloneInContext3;
            return;
        }
        if (context instanceof C20710715uI) {
            LayoutInflater layoutInflaterFrom4 = LayoutInflater.from(((C20710715uI) context).LIZ);
            Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom4, "from(...)");
            this.LIZ = layoutInflaterFrom4;
            LayoutInflater layoutInflaterCloneInContext4 = layoutInflaterFrom4.cloneInContext(context);
            Intrinsics.checkNotNullExpressionValue(layoutInflaterCloneInContext4, "cloneInContext(...)");
            this.LIZIZ = layoutInflaterCloneInContext4;
            return;
        }
        LayoutInflater layoutInflaterFrom5 = LayoutInflater.from(context);
        Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom5, "from(...)");
        this.LIZ = layoutInflaterFrom5;
        this.LIZIZ = layoutInflaterFrom5;
    }

    @Override // android.view.LayoutInflater
    public final View inflate(int i, ViewGroup viewGroup) {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        if (ZoomUtils.LJIIJ(i, context)) {
            View viewInflate = this.LIZ.inflate(i, viewGroup);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            return viewInflate;
        }
        View viewInflate2 = this.LIZIZ.inflate(i, viewGroup);
        Intrinsics.checkNotNullExpressionValue(viewInflate2, "inflate(...)");
        return viewInflate2;
    }

    @Override // android.view.LayoutInflater
    public final View inflate(int i, ViewGroup viewGroup, boolean z) throws Throwable {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        if (ZoomUtils.LJIIJ(i, context)) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(this.LIZ, i, viewGroup, z);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
            return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(this.LIZIZ, i, viewGroup, z);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2;
    }
}
