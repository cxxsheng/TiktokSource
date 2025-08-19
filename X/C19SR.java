package X;

import android.view.ViewGroup;
import com.ss.android.ugc.aweme.feed.desc.ui.ScrollMentionTextView;
import com.ss.android.ugc.aweme.feed.mensa.model.MensaContext;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.19SR, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19SR extends C19TB {
    public static final C19SR LIZ = new C19SR();
    public static boolean LIZIZ;

    public static void LJIILJJIL(MensaContext mensaContext) {
        LIZIZ = true;
        ViewGroup viewGroup = C19RT.LJFF(mensaContext).LIZLLL;
        if (viewGroup != null) {
            viewGroup.performClick();
        }
    }

    @Override // X.C19TB
    public final void LIZLLL(MensaContext mContext) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        LIZIZ = false;
    }

    @Override // X.C19TB
    public final void LJFF(MensaContext mContext) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        LIZIZ = false;
    }

    @Override // X.C19TB
    public final void LJIIJ(MensaContext mContext) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        LJIIJJI(mContext);
    }

    @Override // X.C19TB
    public final void LJIIJJI(final MensaContext mContext) {
        ScrollMentionTextView scrollMentionTextView;
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        if (!LIZIZ && !mContext.isRendering() && (scrollMentionTextView = C19RT.LJFF(mContext).LIZ) != null) {
            TimonTransmit.android_view_View_post(scrollMentionTextView, new Runnable() { // from class: X.19SS
                public CallbackRunnable _d_p;

                /* JADX WARN: Removed duplicated region for block: B:40:0x00d1  */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void run() {
                    /*
                        r10 = this;
                        X.19SR r0 = X.C19SR.LIZ
                        com.ss.android.ugc.aweme.feed.mensa.model.MensaContext r5 = r1
                        r0.getClass()
                        androidx.fragment.app.FragmentActivity r6 = X.C19RT.LIZ(r5)
                        android.content.Intent r0 = r6.getIntent()
                        java.lang.String r4 = "is_long_desc"
                        r9 = 0
                        boolean r3 = r0.getBooleanExtra(r4, r9)
                        android.content.Intent r1 = r6.getIntent()
                        java.lang.String r0 = "id"
                        java.lang.String r1 = r1.getStringExtra(r0)
                        r2 = 0
                        if (r3 == 0) goto L4c
                        if (r1 == 0) goto L4c
                        com.ss.android.ugc.aweme.feed.model.Aweme r0 = X.C19RT.LIZIZ(r5)
                        if (r0 == 0) goto L114
                        java.lang.String r0 = r0.getAid()
                    L2f:
                        boolean r0 = android.text.TextUtils.equals(r1, r0)
                        if (r0 == 0) goto L4c
                        android.content.Intent r0 = r6.getIntent()
                        r0.removeExtra(r4)
                        X.0kJT r3 = r5.getDataCenter()
                        if (r3 == 0) goto L49
                        java.lang.String r1 = "is_auto_spread"
                        java.lang.Boolean r0 = java.lang.Boolean.TRUE
                        r3.bl1(r0, r1)
                    L49:
                        X.C19SR.LJIILJJIL(r5)
                    L4c:
                        com.ss.android.ugc.aweme.feed.mensa.model.MensaContext r3 = r1
                        X.0LvQ r1 = X.C1994307ko.b
                        androidx.fragment.app.FragmentActivity r0 = X.C19RT.LIZ(r3)
                        r1.getClass()
                        com.ss.android.ugc.aweme.feed.param.FeedParam r4 = X.C562730LvQ.LIZ(r0)
                        java.lang.String r0 = r4.getPreviousPage()
                        java.lang.String r5 = "true"
                        java.lang.String r7 = "need_auto_spread_desc"
                        r8 = 2
                        java.lang.String r6 = "promote_detail"
                        if (r0 == 0) goto Ld1
                        java.lang.String r1 = r4.getPreviousPage()
                        java.lang.String r0 = "getPreviousPage(...)"
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                        boolean r0 = kotlin.text.StringsKt.startsWith$default(r1, r6, r9, r8, r2)
                        if (r0 == 0) goto Ld1
                        java.util.HashMap<java.lang.String, java.lang.String> r0 = r4.logExtra
                        if (r0 == 0) goto La2
                        java.lang.Object r0 = r0.get(r7)
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r5)
                        if (r0 == 0) goto La2
                        java.lang.String r0 = r4.getAid()
                        if (r0 == 0) goto La2
                        java.lang.String r1 = r4.getAid()
                        com.ss.android.ugc.aweme.feed.model.Aweme r0 = X.C19RT.LIZIZ(r3)
                        if (r0 == 0) goto Lcf
                        java.lang.String r0 = r0.getAid()
                    L99:
                        boolean r0 = android.text.TextUtils.equals(r1, r0)
                        if (r0 == 0) goto La2
                        X.C19SR.LJIILJJIL(r3)
                    La2:
                        com.ss.android.ugc.aweme.feed.mensa.model.MensaContext r5 = r1
                        androidx.fragment.app.FragmentActivity r4 = X.C19RT.LIZ(r5)
                        android.content.Intent r0 = r4.getIntent()
                        java.lang.String r3 = "trigger_desc_spread_aid"
                        java.lang.String r1 = r0.getStringExtra(r3)
                        if (r1 == 0) goto Lce
                        com.ss.android.ugc.aweme.feed.model.Aweme r0 = X.C19RT.LIZIZ(r5)
                        if (r0 == 0) goto Lbe
                        java.lang.String r2 = r0.getAid()
                    Lbe:
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
                        if (r0 == 0) goto Lce
                        android.content.Intent r0 = r4.getIntent()
                        r0.removeExtra(r3)
                        X.C19SR.LJIILJJIL(r5)
                    Lce:
                        return
                    Lcf:
                        r0 = r2
                        goto L99
                    Ld1:
                        java.lang.String r0 = r4.getEnterFrom()
                        if (r0 == 0) goto La2
                        java.lang.String r1 = r4.getEnterFrom()
                        java.lang.String r0 = "getEnterFrom(...)"
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                        boolean r0 = kotlin.text.StringsKt.startsWith$default(r1, r6, r9, r8, r2)
                        if (r0 == 0) goto La2
                        java.util.HashMap<java.lang.String, java.lang.String> r0 = r4.extra
                        if (r0 == 0) goto La2
                        java.lang.Object r0 = r0.get(r7)
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r5)
                        if (r0 == 0) goto La2
                        java.lang.String r0 = r4.getAid()
                        if (r0 == 0) goto La2
                        java.lang.String r1 = r4.getAid()
                        com.ss.android.ugc.aweme.feed.model.Aweme r0 = X.C19RT.LIZIZ(r3)
                        if (r0 == 0) goto L112
                        java.lang.String r0 = r0.getAid()
                    L108:
                        boolean r0 = android.text.TextUtils.equals(r1, r0)
                        if (r0 == 0) goto La2
                        X.C19SR.LJIILJJIL(r3)
                        goto La2
                    L112:
                        r0 = r2
                        goto L108
                    L114:
                        r0 = r2
                        goto L2f
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C19SS.run():void");
                }
            });
        }
    }
}
