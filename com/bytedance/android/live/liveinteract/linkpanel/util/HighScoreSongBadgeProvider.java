package com.bytedance.android.live.liveinteract.linkpanel.util;

import X.AbstractC296050BcG;
import X.AbstractC296070BcI;
import X.C296090BcK;
import X.InterfaceC295990BcA;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.message.model.IUserHighScoreSongTag;
import com.ss.android.ugc.aweme.R;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes52.dex */
public final class HighScoreSongBadgeProvider implements InterfaceC295990BcA<AbstractC296070BcI, IUserHighScoreSongTag> {
    public static WeakReference<IUserHighScoreSongTag> LIZJ;
    public static final HighScoreSongBadgeProvider LIZ = new HighScoreSongBadgeProvider();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(133));
    public static final C296090BcK LIZLLL = C296090BcK.LIZ;

    @Override // X.InterfaceC295990BcA
    public final /* synthetic */ String LIZLLL() {
        return "";
    }

    @Override // X.InterfaceC295990BcA
    public final AbstractC296050BcG LIZIZ() {
        return LIZLLL;
    }

    public final boolean LJ() {
        String highScoreSongCount;
        WeakReference<IUserHighScoreSongTag> weakReference = LIZJ;
        if (weakReference == null) {
            Intrinsics.throwUninitializedPropertyAccessException("data");
            weakReference = null;
        }
        IUserHighScoreSongTag iUserHighScoreSongTag = weakReference.get();
        if (iUserHighScoreSongTag == null || !((Boolean) LIZIZ.getValue()).booleanValue() || (highScoreSongCount = iUserHighScoreSongTag.getHighScoreSongCount()) == null || StringsKt__StringsKt.isBlank(highScoreSongCount) || Intrinsics.areEqual(iUserHighScoreSongTag.getHighScoreSongCount(), "0")) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC295990BcA
    public final View LIZ(Context context, ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d37f8, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0065  */
    @Override // X.InterfaceC295990BcA
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(android.view.View r9, kotlin.jvm.functions.Function1<? super android.view.View, kotlin.Unit> r10) {
        /*
            r8 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.ref.WeakReference<com.bytedance.android.livesdk.message.model.IUserHighScoreSongTag> r0 = com.bytedance.android.live.liveinteract.linkpanel.util.HighScoreSongBadgeProvider.LIZJ
            if (r0 != 0) goto Lf
            java.lang.String r0 = "data"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
        Lf:
            java.lang.Object r5 = r0.get()
            com.bytedance.android.livesdk.message.model.IUserHighScoreSongTag r5 = (com.bytedance.android.livesdk.message.model.IUserHighScoreSongTag) r5
            if (r5 != 0) goto L18
            return
        L18:
            r0 = 2131380276(0x7f0a4834, float:1.8380836E38)
            android.view.View r6 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r9, r0)
            r0 = 2131409116(0x7f0ab8dc, float:1.843933E38)
            android.view.View r4 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r9, r0)
            android.widget.TextView r4 = (android.widget.TextView) r4
            r0 = 2131384354(0x7f0a5822, float:1.8389108E38)
            android.view.View r3 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r9, r0)
            com.bytedance.android.live.core.widget.HSImageView r3 = (com.bytedance.android.live.core.widget.HSImageView) r3
            java.util.List r1 = r5.getBgColor()
            r7 = 0
            if (r1 == 0) goto L65
            java.util.ArrayList r2 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r0)
            r2.<init>(r0)
            java.util.Iterator r1 = r1.iterator()
        L47:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L5f
            java.lang.Object r0 = r1.next()
            java.lang.String r0 = (java.lang.String) r0
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(r0)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r2.add(r0)
            goto L47
        L5f:
            int[] r2 = kotlin.collections.CollectionsKt.toIntArray(r2)
            if (r2 != 0) goto L67
        L65:
            int[] r2 = new int[r7]
        L67:
            int r1 = r2.length
            r0 = 1
            if (r1 <= r0) goto L81
            android.graphics.drawable.GradientDrawable r1 = new android.graphics.drawable.GradientDrawable
            android.graphics.drawable.GradientDrawable$Orientation r0 = android.graphics.drawable.GradientDrawable.Orientation.LEFT_RIGHT
            r1.<init>(r0, r2)
            r1.setShape(r7)
            r0 = 1104674816(0x41d80000, float:27.0)
            float r0 = X.C1621630sBy.LIZIZ(r0)
            r1.setCornerRadius(r0)
            r6.setBackground(r1)
        L81:
            java.lang.String r0 = r5.getHighScoreSongCount()
            r4.setText(r0)
            java.lang.String r0 = r5.getIcon()
            android.net.Uri r0 = android.net.Uri.parse(r0)
            com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils.LJIILJJIL(r3, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.linkpanel.util.HighScoreSongBadgeProvider.LIZJ(android.view.View, kotlin.jvm.functions.Function1):void");
    }
}
