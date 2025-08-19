package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardType;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bgF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C986920bgF extends AbstractC988190biI implements InterfaceC986930bgG {
    public static final /* synthetic */ int f = 0;
    public final C985910bec e;

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
    public final int layoutId() {
        return R.layout.__res_0x7f0d26a3;
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
    public final void onBindData(C2Model c2Model, C2ItemViewHolder c2ItemViewHolder) {
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard, com.ss.android.ugc.aweme.o.c2feed.core.callback.IC2ClickListener
    public final void onClick(C2Model c2Model, C2ItemViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard, com.ss.android.ugc.aweme.o.c2feed.core.callback.IC2ClickListener
    public final boolean onLongClick(C2Model c2Model, C2ItemViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C986920bgF(C985910bec vhContext) {
        super(vhContext.LIZJ, vhContext.LIZLLL);
        Intrinsics.checkNotNullParameter(vhContext, "vhContext");
        this.e = vhContext;
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
    public final boolean isMeetCondition(C2Model c2Model) {
        if ((c2Model instanceof NearbyC2CardData) && C986890bgC.LIZ((NearbyC2CardData) c2Model) == NearbyC2CardType.VIDEO_CARD) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC986930bgG
    public final View LIZJ(Context context, ViewGroup parent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        C990190blW.LIZLLL.getClass();
        return C990190blW.LJIIIZ(context, R.layout.__res_0x7f0d26a3, parent);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0059  */
    @Override // X.AbstractC988210biK
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder LIZLLL(android.view.View r8, com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard r9) {
        /*
            r7 = this;
            java.lang.String r0 = "itemView"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "mDisplayListener"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            X.0bwY r6 = new X.0bwY
            X.0bec r5 = r7.e
            r0 = 2131367692(0x7f0a170c, float:1.8355313E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r8, r0)
            if (r0 == 0) goto L59
            android.graphics.drawable.Drawable r2 = r0.getBackground()
            if (r2 == 0) goto L59
            boolean r0 = r2 instanceof android.graphics.drawable.GradientDrawable
            if (r0 == 0) goto L59
            android.graphics.drawable.GradientDrawable r2 = (android.graphics.drawable.GradientDrawable) r2
            if (r2 == 0) goto L59
            int r1 = android.os.Build.VERSION.SDK_INT
            r0 = 24
            if (r1 < r0) goto L3d
            float r0 = r2.getCornerRadius()
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
        L33:
            if (r0 == 0) goto L59
            float r0 = r0.floatValue()
        L39:
            r6.<init>(r9, r8, r5, r0)
            return r6
        L3d:
            android.content.res.Resources r1 = r8.getResources()     // Catch: java.lang.Exception -> L4d
            r0 = 2131167385(0x7f070899, float:1.7949042E38)
            float r0 = r1.getDimension(r0)     // Catch: java.lang.Exception -> L4d
            java.lang.Float r0 = java.lang.Float.valueOf(r0)     // Catch: java.lang.Exception -> L4d
            goto L33
        L4d:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.bi.c2.f.hol.nea165"
            java.lang.String r2 = "gcarrad1"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        L59:
            r0 = 1090519040(0x41000000, float:8.0)
            float r0 = com.bytedance.dux.tools.DuxUnitExtensionKt.dp2px(r0)
            goto L39
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C986920bgF.LIZLLL(android.view.View, com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard):com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder");
    }
}
