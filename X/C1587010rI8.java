package X;

import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.data.ShareItemStyle;
import com.bytedance.android.live.base.model.message.IItemShareMessage;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.PublicScreenConfig$ViewBinderType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rI8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1587010rI8 implements InterfaceC1588820rL3<AbstractC1586710rHe, C1587020rI9> {
    public final Function2<IItemShareMessage, Context, Unit> LIZ;
    public final PublicScreenConfig$ViewBinderType LIZIZ;

    @Override // X.InterfaceC1588820rL3
    public final PublicScreenConfig$ViewBinderType LIZJ() {
        return this.LIZIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1587010rI8(Function2<? super IItemShareMessage, ? super Context, Unit> onShareItemClick) {
        Intrinsics.checkNotNullParameter(onShareItemClick, "onShareItemClick");
        this.LIZ = onShareItemClick;
        this.LIZIZ = PublicScreenConfig$ViewBinderType.INTERACTIVITY_SHARE;
    }

    @Override // X.InterfaceC1588820rL3
    public final AbstractC1589150rLa LIZ(LayoutInflater layoutInflater, ViewGroup parent, InterfaceC1385405Np interfaceC1385405Np) throws Throwable {
        Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d3d18, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getLayoutParams() == null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new RecyclerView.LayoutParams(-1, -2));
        }
        return new C1587020rI9(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.LIZ);
    }

    @Override // X.InterfaceC1588820rL3
    public final void LIZLLL(AbstractC1589150rLa abstractC1589150rLa, AbstractC1588420rKP abstractC1588420rKP, int i, C1588990rLK c1588990rLK) {
        C1588870rL8.LIZ(this, abstractC1589150rLa, abstractC1588420rKP, i, c1588990rLK);
    }

    @Override // X.InterfaceC1588820rL3
    public final void LIZIZ(AbstractC1589150rLa abstractC1589150rLa, AbstractC1588420rKP abstractC1588420rKP, int i, C1588990rLK c1588990rLK) {
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        C1587020rI9 viewHolder = (C1587020rI9) abstractC1589150rLa;
        AbstractC1586710rHe item = (AbstractC1586710rHe) abstractC1588420rKP;
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(item, "item");
        viewHolder.i2(item, c1588990rLK);
        IItemShareMessage message = item.LJIIJJI;
        Intrinsics.checkNotNullParameter(message, "message");
        ShareItemStyle itemStyle = message.getItemStyle();
        if (itemStyle != null) {
            ImageUtil.loadImageWithRadius(viewHolder.l, itemStyle.icon, 0, 4);
            viewHolder.f3465m.setText(itemStyle.name);
            TextView textView = viewHolder.f3465m;
            try {
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(itemStyle.nameColor);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.pub.plu.mes56.psi", "gnacolint3", "java/lang/Exception", ProfileManager.VERSION);
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = -1;
            }
            textView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewHolder.n, new ACListenerS16S0200000_2(viewHolder, message, 142));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewHolder.itemView, viewHolder.e);
        }
    }
}
