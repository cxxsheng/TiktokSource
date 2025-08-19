package X;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.profile.api.CollectionType;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.NewMvItem;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BPu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C291990BPu extends RecyclerView.ViewHolder implements InterfaceC1031000cpL {
    public final C292000BPv a;
    public final RemoteImageView b;
    public final DmtTextView c;
    public final DmtTextView d;
    public final ImageView e;
    public final ViewGroup f;
    public final DmtTextView g;
    public final DmtTextView h;
    public NewMvItem i;

    @Override // X.InterfaceC1031000cpL
    public final void K1() {
        C433370GsG.LIZJ(this.i, "collection_mv", CollectionType.TemplateCollectionType.getTabKeyWord());
    }

    public static String h2(long j) {
        if (j < ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
            String string = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f117d77, Long.valueOf(j));
            Intrinsics.checkNotNull(string);
            return string;
        }
        String string2 = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f117d79, Float.valueOf(j / 10000.0f));
        Intrinsics.checkNotNull(string2);
        return string2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C291990BPu(View itemView, C292000BPv adapter) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        this.a = adapter;
        this.b = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.b3);
        this.c = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._3d8_res_0x7f0abf00);
        this.d = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._3iu_res_0x7f0abfbb);
        this.e = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.miq);
        this.f = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ptp);
        this.g = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2rw_res_0x7f0abadc);
        this.h = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2rz_res_0x7f0abadf);
    }
}
