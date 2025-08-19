package X;

import X.InterfaceC2394209Jp;
import Y.ACListenerS6S0300000_4;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.dux.banner.BannerData;
import com.bytedance.dux.banner.BannerViewHolder;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09Jj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public abstract class AbstractC2393609Jj<D extends InterfaceC2394209Jp> extends BannerViewHolder {
    public final Fragment h;
    public final C09HI i;
    public final C2394009Jn j;
    public final View k;
    public D l;

    @Override // com.bytedance.dux.banner.BannerViewHolder
    public final void playDone() {
        super.playDone();
        C2394009Jn c2394009Jn = this.j;
        if (c2394009Jn != null) {
            c2394009Jn.f = getCurrentPosition();
            c2394009Jn.g = System.currentTimeMillis();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x014f  */
    @Override // com.bytedance.dux.banner.BannerViewHolder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onSelect() {
        /*
            Method dump skipped, instructions count: 338
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC2393609Jj.onSelect():void");
    }

    @Override // com.bytedance.dux.banner.BannerViewHolder
    public void onBind(BannerData data) {
        D d;
        Intrinsics.checkNotNullParameter(data, "data");
        if ((data instanceof InterfaceC2394209Jp) && (d = (D) data) != null) {
            this.l = d;
            View itemView = this.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS6S0300000_4(itemView, data, this, 46));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC2393609Jj(Fragment fragment, C09HI trackVM, C2394009Jn bannerVM, View view) {
        super(view);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(trackVM, "trackVM");
        Intrinsics.checkNotNullParameter(bannerVM, "bannerVM");
        Intrinsics.checkNotNullParameter(view, "view");
        this.h = fragment;
        this.i = trackVM;
        this.j = bannerVM;
        this.k = view;
    }
}
