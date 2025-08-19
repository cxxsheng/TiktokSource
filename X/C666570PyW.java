package X;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.layer.base.MicSeatScene;
import com.bytedance.android.live.liveinteract.multianchor.model.LinkmicPositionItem;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PyW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public class C666570PyW extends AbstractC663910PuE<C663620Ptl> {
    public C663620Ptl e;
    public HSImageView f;
    public View g;
    public ImageView h;

    public void LJJ() {
    }

    @Override // X.AbstractC663910PuE
    public IVoiceLiveTheme LJIJI() {
        C663620Ptl c663620Ptl = this.e;
        if (c663620Ptl != null) {
            return c663620Ptl.LIZJ;
        }
        return null;
    }

    @Override // X.AbstractC663290PtE, X.InterfaceC663840Pu7
    public void LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.LIZ(context);
        this.f = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILLIIL(), R.id._0_7_res_0x7f0ab14f);
        this.h = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILLIIL(), R.id._0___res_0x7f0ab1cd);
        this.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILLIIL(), R.id._0___res_0x7f0ab152);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILLIIL(), R.id._0___res_0x7f0ab154);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C666570PyW(MicSeatScene scene, InterfaceC664060PuT linkSeatAbilityProvider) {
        super(scene, linkSeatAbilityProvider);
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(linkSeatAbilityProvider, "linkSeatAbilityProvider");
    }

    @Override // X.InterfaceC663840Pu7
    /* renamed from: LJJI, reason: merged with bridge method [inline-methods] */
    public void LIZIZ(C663620Ptl itemData, int i) {
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        this.e = itemData;
        if (itemData.LJIIJJI == LinkmicPositionItem.LinkmicPositionStatus.LOCKED.ordinal()) {
            ImageView imageView = this.h;
            if (imageView != null) {
                UtilityKotlinExtentionsKt.LJIL(imageView);
            }
        } else {
            ImageView imageView2 = this.h;
            if (imageView2 != null) {
                UtilityKotlinExtentionsKt.LJIJI(imageView2);
            }
        }
        LJJ();
    }

    @Override // X.InterfaceC663840Pu7
    /* renamed from: LJJIFFI, reason: merged with bridge method [inline-methods] */
    public void LJIIIZ(C663620Ptl itemData, int i, Bundle payload) {
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        Intrinsics.checkNotNullParameter(payload, "payload");
        this.e = itemData;
    }
}
