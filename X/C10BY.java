package X;

import Y.ACListenerS50S0200000_38;
import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10BY, reason: invalid class name */
/* loaded from: classes33.dex */
public abstract class C10BY extends AbstractC192398108r<C19246010Bb> {
    public final ViewGroup c;
    public final SmartImageView d;
    public final DmtTextView e;
    public final DmtTextView f;

    public void i2(int i, int i2) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void h2(C19246010Bb c19246010Bb) {
        C19245910Ba c19245910Ba;
        String strLIZJ;
        String strLJ;
        Object objLIZJ;
        this.a = c19246010Bb;
        this.b = false;
        C19244810Ap c19244810Ap = c19246010Bb.LIZ;
        String strLJI = null;
        if (c19244810Ap != null && (objLIZJ = c19244810Ap.LIZJ()) != null && !(objLIZJ instanceof C19245910Ba)) {
            return;
        }
        C19244810Ap c19244810Ap2 = c19246010Bb.LIZ;
        if (c19244810Ap2 != null) {
            c19245910Ba = (C19245910Ba) c19244810Ap2.LIZJ();
        } else {
            c19245910Ba = null;
        }
        DmtTextView dmtTextView = this.e;
        if (dmtTextView != null) {
            if (c19245910Ba != null) {
                strLJ = c19245910Ba.LJ();
            } else {
                strLJ = null;
            }
            dmtTextView.setText(strLJ);
        }
        DmtTextView dmtTextView2 = this.f;
        if (dmtTextView2 != null) {
            if (c19245910Ba != null) {
                strLJI = c19245910Ba.LJI();
            }
            dmtTextView2.setText(strLJI);
        }
        if (c19245910Ba != null && (strLIZJ = c19245910Ba.LIZJ()) != null) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(strLIZJ);
            lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.RGB_565);
            lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.FOCUS_CROP);
            lightenImageRequestBuilderLoad.placeholder(R.drawable.__res_0x7f08476f);
            lightenImageRequestBuilderLoad.into(this.d);
            lightenImageRequestBuilderLoad.LJJJJI = c19245910Ba.LIZLLL();
            lightenImageRequestBuilderLoad.display();
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, new ACListenerS50S0200000_38(c19246010Bb, c19245910Ba, 27));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C10BY(ViewGroup parentView, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parentView.getContext()), i, parentView, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        this.c = parentView;
        this.d = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.svi);
        this.e = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.svl);
        this.f = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.svj);
    }
}
