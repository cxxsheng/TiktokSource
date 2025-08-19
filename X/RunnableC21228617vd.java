package X;

import Y.ACListenerS17S0200000_3;
import android.graphics.drawable.NinePatchDrawable;
import android.text.Spannable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.profit.privilege.model.touch.PrivilegeEntranceInfo;
import com.bytedance.android.livesdk.chatroom.utils.ResizableImageLoader;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.mviview.GiftMVIDetailView;
import com.bytedance.android.livesdk.revenue.text.RevRenderConfig;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17vd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class RunnableC21228617vd implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ IText a;
    public final /* synthetic */ GiftMVIDetailView b;

    public RunnableC21228617vd(IText iText, GiftMVIDetailView giftMVIDetailView) {
        this.a = iText;
        this.b = giftMVIDetailView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC1639050se4 interfaceC1639050se4 = (InterfaceC1639050se4) C658270Pl8.LIZ(InterfaceC1639050se4.class);
        IText iText = this.a;
        RevRenderConfig revRenderConfig = RevRenderConfig.SyncDecodeContext;
        final GiftMVIDetailView giftMVIDetailView = this.b;
        interfaceC1639050se4.Oy0(iText, revRenderConfig, new InterfaceC1615550s2A() { // from class: X.17vU
            @Override // X.InterfaceC1615550s2A
            public final void LIZ(IImageModel image) {
                Intrinsics.checkNotNullParameter(image, "image");
            }

            @Override // X.InterfaceC1615550s2A
            public final void LIZIZ(final Spannable spannable, C1615560s2B info) {
                Intrinsics.checkNotNullParameter(spannable, "spannable");
                Intrinsics.checkNotNullParameter(info, "info");
                PrivilegeEntranceInfo privilegeEntranceInfo = giftMVIDetailView.LJJIII;
                if (privilegeEntranceInfo != null && privilegeEntranceInfo.canShowBgPop()) {
                    final GiftMVIDetailView giftMVIDetailView2 = giftMVIDetailView;
                    Disposable disposable = giftMVIDetailView2.LJJIFFI;
                    if (disposable != null && !disposable.isDisposed()) {
                        Disposable disposable2 = giftMVIDetailView2.LJJIFFI;
                        if (disposable2 != null) {
                            disposable2.dispose();
                        }
                        C1438100nPx c1438100nPx = giftMVIDetailView2.LJIJJLI;
                        if (c1438100nPx != null) {
                            c1438100nPx.LIZLLL();
                        }
                    }
                    IImageModel bubbleBackgroundImg = null;
                    final View viewInflate = LayoutInflater.from(giftMVIDetailView2.LJII).inflate(R.layout.__res_0x7f0d3c2b, (ViewGroup) null);
                    if (C1487180oh7.LIZ()) {
                        ViewGroup.LayoutParams layoutParams = viewInflate.getLayoutParams();
                        if (layoutParams != null) {
                            layoutParams.height = (int) C06SV.LIZ(giftMVIDetailView2.LJII, 43.0f);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewInflate, layoutParams);
                        } else {
                            return;
                        }
                    }
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.f0k);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS17S0200000_3(giftMVIDetailView2, spannable, 39));
                        int measuredWidth = giftMVIDetailView2.LJIJJLI().getMeasuredWidth();
                        TextView textView = giftMVIDetailView2.LJIILJJIL;
                        if (textView == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mDetailBtn");
                            textView = null;
                        }
                        C1638160scd.LIZJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, measuredWidth + textView.getPaddingLeft());
                    }
                    TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.f0l);
                    textView2.setText(spannable);
                    ResizableImageLoader.Companion companion = ResizableImageLoader.LIZLLL;
                    PrivilegeEntranceInfo privilegeEntranceInfo2 = giftMVIDetailView2.LJJIII;
                    if (privilegeEntranceInfo2 != null) {
                        bubbleBackgroundImg = privilegeEntranceInfo2.getBubbleBackgroundImg();
                    }
                    InterfaceC1606730rnw interfaceC1606730rnw = new InterfaceC1606730rnw() { // from class: X.17vi
                        @Override // X.InterfaceC1606730rnw
                        public final void onFail() {
                            giftMVIDetailView2.LJJII(spannable);
                        }

                        @Override // X.InterfaceC1606730rnw
                        public final void LIZ(NinePatchDrawable ninePatchDrawable) {
                            Intrinsics.checkNotNullParameter(ninePatchDrawable, "ninePatchDrawable");
                            GiftMVIDetailView giftMVIDetailView3 = giftMVIDetailView2;
                            View view = viewInflate;
                            Intrinsics.checkNotNull(view);
                            giftMVIDetailView3.LJIJI(spannable, view);
                        }
                    };
                    companion.getClass();
                    ResizableImageLoader.Companion.LIZ(textView2, bubbleBackgroundImg, interfaceC1606730rnw, 0.0f);
                    return;
                }
                giftMVIDetailView.LJJII(spannable);
            }
        });
    }
}
