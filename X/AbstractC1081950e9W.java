package X;

import android.util.TypedValue;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.sdk.share.panel.viewmodel.SharePanelViewModel;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0e9W, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public abstract class AbstractC1081950e9W extends RecyclerView.ViewHolder {
    public final C1033410ctE a;
    public IMContact b;
    public final SharePanelViewModel c;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00e5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onAttachedToWindow() {
        /*
            r12 = this;
            com.ss.android.ugc.aweme.im.sdk.share.panel.viewmodel.SharePanelViewModel r0 = r12.c
            java.util.Set r1 = r0.LIZLLL()
            com.ss.android.ugc.aweme.im.service.model.IMContact r0 = r12.b
            boolean r0 = kotlin.collections.CollectionsKt.contains(r1, r0)
            if (r0 != 0) goto L8e
            java.lang.String r0 = X.C1848800y6N.LIZ
            int r0 = r12.getAdapterPosition()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r0)
            com.ss.android.ugc.aweme.im.service.model.IMContact r6 = r12.b
            com.im.platform.PlatformAbility r0 = com.im.platform.PlatformAbility.LIZIZ
            com.im.platform.aweme.ug.IShareAbility r1 = r0.getShare()
            com.ss.android.ugc.aweme.im.sdk.share.panel.viewmodel.SharePanelViewModel r0 = r12.c
            com.ss.android.ugc.aweme.sharer.ui.SharePackage r0 = r0.b
            com.ss.android.ugc.aweme.feed.model.Aweme r7 = r1.extractAwemeFromSharePackage(r0)
            r8 = 0
            com.ss.android.ugc.aweme.im.sdk.share.panel.viewmodel.SharePanelViewModel r0 = r12.c
            com.ss.android.ugc.aweme.sharer.ui.SharePackage r0 = r0.b
            r3 = 0
            if (r0 == 0) goto Le8
            android.os.Bundle r1 = r0.getExtras()
            if (r1 == 0) goto Le8
            java.lang.String r0 = "enter_from"
            java.lang.String r9 = r1.getString(r0)
        L3c:
            com.ss.android.ugc.aweme.im.sdk.share.panel.viewmodel.SharePanelViewModel r0 = r12.c
            com.ss.android.ugc.aweme.sharer.ui.SharePackage r0 = r0.b
            if (r0 == 0) goto L50
            android.os.Bundle r1 = r0.getExtras()
            if (r1 == 0) goto L50
            java.lang.String r0 = "enter_method"
            java.lang.String r10 = r1.getString(r0)
            if (r10 != 0) goto L52
        L50:
            java.lang.String r10 = ""
        L52:
            r0 = 2
            kotlin.Pair[] r2 = new kotlin.Pair[r0]
            kotlin.Pair r4 = new kotlin.Pair
            java.lang.String r1 = "show_type"
            java.lang.String r0 = "parallel_recent_share"
            r4.<init>(r1, r0)
            r2[r8] = r4
            kotlin.Pair r1 = new kotlin.Pair
            com.ss.android.ugc.aweme.im.sdk.share.panel.viewmodel.SharePanelViewModel r0 = r12.c
            com.ss.android.ugc.aweme.sharer.ui.SharePackage r0 = r0.b
            if (r0 == 0) goto L75
            java.lang.String r4 = r0.getItemType()
            if (r4 == 0) goto L75
            int r0 = r4.hashCode()
            switch(r0) {
                case -1724877616: goto L9c;
                case -1106436609: goto La7;
                case 102340: goto Lb0;
                case 3322092: goto Lbb;
                case 93227207: goto Lc6;
                case 401060824: goto Ld1;
                case 1801713807: goto Ldc;
                default: goto L75;
            }
        L75:
            com.ss.android.ugc.aweme.im.sdk.share.panel.viewmodel.SharePanelViewModel r0 = r12.c
            com.ss.android.ugc.aweme.sharer.ui.SharePackage r0 = r0.b
            if (r0 == 0) goto L7f
            java.lang.String r3 = r0.getItemType()
        L7f:
            java.lang.String r0 = "share_content_type"
            r1.<init>(r0, r3)
            r0 = 1
            r2[r0] = r1
            java.util.HashMap r11 = kotlin.collections.MapsKt.hashMapOf(r2)
            X.C1848800y6N.LJLJL(r5, r6, r7, r8, r9, r10, r11)
        L8e:
            com.ss.android.ugc.aweme.im.service.model.IMContact r1 = r12.b
            if (r1 == 0) goto L9b
            com.ss.android.ugc.aweme.im.sdk.share.panel.viewmodel.SharePanelViewModel r0 = r12.c
            java.util.Set r0 = r0.LIZLLL()
            r0.add(r1)
        L9b:
            return
        L9c:
            java.lang.String r0 = "share_by_single"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L75
            java.lang.String r3 = "single_forward"
            goto L7f
        La7:
            java.lang.String r0 = "comment_share"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto Le5
            goto L75
        Lb0:
            java.lang.String r0 = "gif"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L75
            java.lang.String r3 = "emoji"
            goto L7f
        Lbb:
            java.lang.String r0 = "live"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L75
            java.lang.String r3 = "live_card"
            goto L7f
        Lc6:
            java.lang.String r0 = "aweme"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L75
            java.lang.String r3 = "share_video"
            goto L7f
        Ld1:
            java.lang.String r0 = "share_merge"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L75
            java.lang.String r3 = "combine_forward"
            goto L7f
        Ldc:
            java.lang.String r0 = "hotspot_comment_share"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto Le5
            goto L75
        Le5:
            java.lang.String r3 = "share_comment"
            goto L7f
        Le8:
            r9 = r3
            goto L3c
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC1081950e9W.onAttachedToWindow():void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1081950e9W(View itemView, C1033410ctE sharePanelHeadContext) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(sharePanelHeadContext, "sharePanelHeadContext");
        this.a = sharePanelHeadContext;
        this.c = sharePanelHeadContext.LIZIZ.LIZIZ;
    }

    public final void h2(View view, TextView textView) {
        boolean z;
        if (!this.a.LIZIZ.LIZ.LIZIZ) {
            return;
        }
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        if (platformAbility.getShare().enableElderMode()) {
            if (textView != null) {
                C1081990e9a.LIZ(textView, Float.valueOf(18.0f));
                return;
            }
            return;
        }
        if (textView != null) {
            C0MR5.LIZ(textView);
        }
        float f = platformAbility.getFont().getFontMode().LIZ;
        if (f == platformAbility.getFont().LIZLLL()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (view != null) {
                C1081990e9a.LIZIZ(view, null, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 76, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, 13);
            }
        } else {
            if (f != platformAbility.getFont().LJ() || view == null) {
                return;
            }
            C1081990e9a.LIZIZ(view, null, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 84, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, 13);
        }
    }
}
