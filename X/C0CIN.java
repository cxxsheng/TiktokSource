package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.livesdk.interact.VolumeAnimUtils;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CIN, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CIN extends RecyclerView.ViewHolder {
    public final HSImageView a;
    public final HSImageView b;
    public final HSImageView c;
    public ILinkPlayerInfoBridge d;
    public final VolumeAnimUtils e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0CIN(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.i___res_0x7f0a3faf);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (HSImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.i___res_0x7f0a3fb1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        HSImageView hSImageView = (HSImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.b = hSImageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.i___res_0x7f0a3fb0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.c = (HSImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.e = new VolumeAnimUtils(hSImageView);
    }

    public final void h2(boolean z) {
        boolean z2;
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge = this.d;
        if (iLinkPlayerInfoBridge != null && !C309430Bxq.LJJ(iLinkPlayerInfoBridge)) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            this.c.setVisibility(4);
            return;
        }
        if (z) {
            VolumeAnimUtils volumeAnimUtils = this.e;
            if (volumeAnimUtils != null) {
                volumeAnimUtils.stopWhenAnimEnd();
            }
            this.c.setVisibility(0);
            return;
        }
        this.c.setVisibility(4);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void i2(boolean r5) {
        /*
            r4 = this;
            com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge r0 = r4.d
            r3 = 1
            r1 = 0
            if (r0 == 0) goto Ld
            boolean r0 = X.C309430Bxq.LJJ(r0)
            if (r0 != 0) goto Ld
            return
        Ld:
            if (r5 != 0) goto L17
            com.bytedance.android.livesdk.interact.VolumeAnimUtils r0 = r4.e
            if (r0 == 0) goto L16
            r0.stopWhenAnimEnd()
        L16:
            return
        L17:
            com.bytedance.android.live.core.widget.HSImageView r0 = r4.b
            boolean r0 = r0.LJI()
            if (r0 != 0) goto L16
            com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge r0 = r4.d
            if (r0 == 0) goto L16
            int r0 = r0.getSilenceStatus()
            if (r0 != 0) goto L16
            com.bytedance.android.live.core.widget.HSImageView r0 = r4.b
            r0.setVisibility(r1)
            com.bytedance.android.livesdk.config.KtvAudioVolumeAnimConfig r2 = X.C0Q6W.LJJLIIIJ()
            com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge r0 = r4.d
            if (r0 == 0) goto L52
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r0.getUser()
            if (r0 == 0) goto L52
            int r1 = r0.getGender()
            if (r1 != r3) goto L4c
            java.lang.String r1 = r2.LIZIZ
        L44:
            com.bytedance.android.livesdk.interact.VolumeAnimUtils r0 = r4.e
            if (r0 == 0) goto L16
            r0.invalidateState(r1)
            return
        L4c:
            r0 = 2
            if (r1 != r0) goto L52
            java.lang.String r1 = r2.LJ
            goto L44
        L52:
            java.lang.String r1 = r2.LJII
            goto L44
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0CIN.i2(boolean):void");
    }
}
