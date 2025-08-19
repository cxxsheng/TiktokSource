package X;

import Y.ACListenerS41S0200000_29;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.xr.widget.MayaAsyncImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lRF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1362020lRF extends AbstractC1362050lRI<Emoji> implements InterfaceC1362060lRJ {
    public final MayaAsyncImageView b;
    public final View c;
    public Emoji d;
    public final int e;
    public final int f;
    public final /* synthetic */ C1362030lRG g;

    @Override // X.InterfaceC1362060lRJ
    public final void k1(float f) {
        this.c.getLayoutParams().width = (int) (C1814130xCS.LIZ(12).floatValue() + ((C1814130xCS.LIZ(24).intValue() - C1814130xCS.LIZ(12).intValue()) * f));
        this.c.requestLayout();
    }

    @Override // X.AbstractC1362050lRI
    public final void h2(int i, List list) {
        Emoji emoji;
        String displayName;
        UrlModel staticUrl;
        String uri = null;
        if (list != null) {
            emoji = (Emoji) ((ArrayList) list).get(i);
        } else {
            emoji = null;
        }
        this.d = emoji;
        this.b.setPlaceHolderImage(R.drawable.__res_0x7f08755e);
        MayaAsyncImageView mayaAsyncImageView = this.b;
        Emoji emoji2 = this.d;
        if (emoji2 != null) {
            displayName = emoji2.getDisplayName();
        } else {
            displayName = null;
        }
        mayaAsyncImageView.setContentDescription(displayName);
        Emoji emoji3 = this.d;
        if (emoji3 != null && emoji3.getStaticUrl() != null) {
            MayaAsyncImageView mayaAsyncImageView2 = this.b;
            Emoji emoji4 = this.d;
            if (emoji4 != null && (staticUrl = emoji4.getStaticUrl()) != null) {
                uri = staticUrl.getUri();
            }
            mayaAsyncImageView2.LJI(Integer.valueOf(this.e), Integer.valueOf(this.f), uri);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.b, new ACListenerS41S0200000_29(this.g, this, 4));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1362020lRF(C1362030lRG c1362030lRG, Context context, ViewGroup parent) {
        super(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d4555, parent, false));
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.g = c1362030lRG;
        this.b = (MayaAsyncImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id._5dd_res_0x7f0acb83);
        this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id._5da_res_0x7f0acb80);
        this.e = C1814130xCS.LIZ(40).intValue();
        this.f = C1814130xCS.LIZ(40).intValue();
    }
}
