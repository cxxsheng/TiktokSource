package X;

import Y.ACListenerS63S0100000_26;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.search.ui.RoundSmartImageView;
import com.ss.android.ugc.aweme.search.visualsearch.model.DeconstructEntity;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0gxy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public abstract class AbstractC1190110gxy extends RecyclerView.ViewHolder {
    public final Context a;
    public final ViewGroup b;
    public final RoundSmartImageView c;
    public final DuxTextView d;
    public final DuxTextView e;
    public final LinearLayout f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public DeconstructEntity j;
    public int k;

    public AbstractC1190110gxy(Context context) {
        LinearLayout linearLayout = new LinearLayout(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new RecyclerView.LayoutParams(-2, C1190130gy0.LJFF));
        int i = C1190130gy0.LIZJ;
        linearLayout.setPadding(i, i, i, i);
        linearLayout.setGravity(16);
        linearLayout.setOrientation(0);
        Intrinsics.checkNotNullParameter(context, "context");
        super(linearLayout);
        this.a = context;
        this.b = linearLayout;
        RoundSmartImageView roundSmartImageView = new RoundSmartImageView(context, null);
        roundSmartImageView.setRadius(C1190130gy0.LIZIZ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(roundSmartImageView, new LinearLayout.LayoutParams(C1190130gy0.LIZLLL, C1190130gy0.LJ));
        roundSmartImageView.setBoarderColor(-1);
        this.c = roundSmartImageView;
        DuxTextView duxTextView = new DuxTextView(this.a, null, 0);
        duxTextView.setTextSpec(DuxTextView.TextSpec.P1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView, new LinearLayout.LayoutParams(-2, -2));
        duxTextView.setMaxWidth((int) C850710XIs.LIZIZ(132));
        duxTextView.setMaxLines(1);
        duxTextView.setSingleLine();
        duxTextView.setEllipsize(TextUtils.TruncateAt.END);
        duxTextView.getPaint().setFakeBoldText(true);
        duxTextView.setGravity(16);
        duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxTextView.getContext(), R.color.TextPrimary));
        this.d = duxTextView;
        DuxTextView duxTextView2 = new DuxTextView(this.a, null, 0);
        duxTextView2.setTextSpec(DuxTextView.TextSpec.P3);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView2, new LinearLayout.LayoutParams(-2, -2));
        duxTextView2.setGravity(16);
        duxTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxTextView2.getContext(), R.color.__res_0x7f060198));
        this.e = duxTextView2;
        LinearLayout linearLayout2 = new LinearLayout(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout2, new LinearLayout.LayoutParams(-2, -1));
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(16);
        linearLayout2.setPadding(i, 0, C1190130gy0.LIZ, 0);
        linearLayout2.addView(duxTextView);
        linearLayout2.addView(duxTextView2);
        this.f = linearLayout2;
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 1053));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 1054));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 1052));
        linearLayout.addView(roundSmartImageView);
        linearLayout.addView(linearLayout2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, new ACListenerS63S0100000_26(this, 72));
    }

    public final void h2(DeconstructEntity data, int i) {
        Drawable drawable;
        Intrinsics.checkNotNullParameter(data, "data");
        this.k = i;
        this.j = data;
        String imageLink = data.getImageLink();
        if (imageLink != null && !StringsKt__StringsKt.isBlank(imageLink)) {
            this.c.setVisibility(0);
            this.f.setPadding(C1190130gy0.LIZJ, 0, C1190130gy0.LIZ, 0);
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(imageLink);
            lightenImageRequestBuilderLoad.into(this.c);
            lightenImageRequestBuilderLoad.LJIIZILJ = (Drawable) this.i.getValue();
            lightenImageRequestBuilderLoad.display();
        } else {
            this.c.setVisibility(8);
            LinearLayout linearLayout = this.f;
            int i2 = C1190130gy0.LIZ;
            linearLayout.setPadding(i2, 0, i2, 0);
        }
        DuxTextView duxTextView = this.d;
        String entity = data.getEntity();
        String str = "";
        if (entity == null) {
            entity = "";
        }
        duxTextView.setText(entity);
        DuxTextView duxTextView2 = this.e;
        String reasonExplain = data.getReasonExplain();
        if (reasonExplain != null) {
            str = reasonExplain;
        }
        duxTextView2.setText(str);
        ViewGroup viewGroup = this.b;
        if (data.getSelected()) {
            drawable = (Drawable) this.g.getValue();
        } else {
            drawable = (Drawable) this.h.getValue();
        }
        viewGroup.setBackground(drawable);
    }
}
