package X;

import android.content.Context;
import android.view.View;
import com.bytedance.android.livesdk.livecommerce.iron.listheader.entry.IronListHeaderEntryLayout;
import com.bytedance.android.livesdk.livecommerce.iron.listheader.entry.IronListHeaderEntryView;
import com.bytedance.android.livesdk.livecommerce.network.response.ECPromotionEntry;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OAS, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OAS implements C08XW<IronListHeaderEntryView> {
    public List<ECPromotionEntry> LIZ;
    public Map<String, String> LIZIZ;
    public Integer LIZJ = 0;
    public final /* synthetic */ IronListHeaderEntryLayout LIZLLL;

    @Override // X.C08XW
    public final View LIZ() {
        Context context = this.LIZLLL.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new IronListHeaderEntryView(context);
    }

    public C0OAS(IronListHeaderEntryLayout ironListHeaderEntryLayout) {
        this.LIZLLL = ironListHeaderEntryLayout;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0089 A[PHI: r3 r4
      0x0089: PHI (r3v1 java.lang.String) = (r3v3 java.lang.String), (r3v4 java.lang.String) binds: [B:32:0x0075, B:30:0x0071] A[DONT_GENERATE, DONT_INLINE]
      0x0089: PHI (r4v1 int) = (r4v3 int), (r4v4 int) binds: [B:32:0x0075, B:30:0x0071] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0094  */
    @Override // X.C08XW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(int r9, android.view.View r10) {
        /*
            r8 = this;
            com.bytedance.android.livesdk.livecommerce.iron.listheader.entry.IronListHeaderEntryView r10 = (com.bytedance.android.livesdk.livecommerce.iron.listheader.entry.IronListHeaderEntryView) r10
            if (r10 == 0) goto L88
            com.bytedance.android.livesdk.livecommerce.iron.listheader.entry.IronListHeaderEntryLayout r6 = r8.LIZLLL
            android.widget.LinearLayout$LayoutParams r2 = new android.widget.LinearLayout$LayoutParams
            r0 = -2
            r2.<init>(r0, r0)
            r5 = 0
            if (r9 <= 0) goto L2a
            java.lang.Integer r1 = r8.LIZJ
            if (r1 == 0) goto L94
            int r0 = r1.intValue()
            if (r0 <= 0) goto L92
            r0 = 1
        L1a:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L94
        L24:
            int r0 = com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt.LIZJ(r1)
            r2.leftMargin = r0
        L2a:
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r10, r2)
            java.util.List<com.bytedance.android.livesdk.livecommerce.network.response.ECPromotionEntry> r0 = r8.LIZ
            if (r0 == 0) goto L90
            java.lang.Object r7 = r0.get(r9)
            com.bytedance.android.livesdk.livecommerce.network.response.ECPromotionEntry r7 = (com.bytedance.android.livesdk.livecommerce.network.response.ECPromotionEntry) r7
        L37:
            java.util.Map<java.lang.String, java.lang.String> r3 = r8.LIZIZ
            X.0OJ6 r0 = r6.c
            r10.LIZ(r7, r0, r3)
            if (r7 == 0) goto L8e
            int r1 = r7.getType()
            r0 = 3
            if (r1 != r0) goto L5a
            X.0OJ6 r1 = r6.c
            if (r1 == 0) goto L52
            X.0OAT r0 = new X.0OAT
            r0.<init>()
            r1.c = r0
        L52:
            com.bytedance.android.livesdk.livecommerce.view.ECLottieAnimationView r0 = r10.getLottieImageView()
            r6.b = r0
            if (r7 == 0) goto L8e
        L5a:
            java.util.List r2 = r7.getSubEntries()
            if (r2 == 0) goto L69
            kotlin.jvm.internal.ALambdaS288S0300000_14 r1 = new kotlin.jvm.internal.ALambdaS288S0300000_14
            r0 = 5
            r1.<init>(r6, r2, r3, r0)
            r10.setPopupWindow(r1)
        L69:
            int r4 = r7.getType()
            java.lang.String r3 = r7.getTrackName()
            if (r3 != 0) goto L89
        L73:
            java.lang.String r3 = ""
            if (r7 != 0) goto L89
            r2 = r5
        L78:
            X.0OJ6 r0 = r6.c
            if (r0 == 0) goto L7e
            X.0OLk r5 = r0.f
        L7e:
            X.0OIt r1 = new X.0OIt
            r1.<init>(r4, r3, r5, r2)
            java.lang.String r0 = "list_entry_show_event"
            com.bytedance.android.ec.core.opt.asynctask.AsyncTaskKt.asyncEventWithoutLibra(r0, r1)
        L88:
            return
        L89:
            java.util.Map r2 = r7.getTrackParams()
            goto L78
        L8e:
            r4 = -1
            goto L73
        L90:
            r7 = r5
            goto L37
        L92:
            r0 = 0
            goto L1a
        L94:
            r0 = 8
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            goto L24
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0OAS.LIZIZ(int, android.view.View):void");
    }
}
