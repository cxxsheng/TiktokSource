package X;

import android.view.View;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.SelfFansGroup;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05d2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1436505d2 extends C1435605ct {
    public static final /* synthetic */ int g = 0;
    public final RelativeLayout d;
    public final DuxTextView e;
    public final DuxTextView f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1436505d2(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.d = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.content_layout);
        this.e = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.content);
        this.f = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.title);
    }

    @Override // X.C1435605ct
    public final void i2(SelfFansGroup selfFansGroup, int i) {
        String str;
        boolean z;
        this.a = selfFansGroup;
        this.b = i;
        DuxTextView duxTextView = this.f;
        String string = null;
        if (selfFansGroup != null) {
            str = selfFansGroup.LJIILJJIL;
        } else {
            str = null;
        }
        if (str != null && str.length() != 0) {
            if (selfFansGroup != null) {
                string = selfFansGroup.LJIILJJIL;
            }
        } else {
            string = this.itemView.getContext().getString(R.string.__res_0x7f11493a);
        }
        duxTextView.setText(string);
        if (selfFansGroup != null) {
            if (selfFansGroup.LJIIJ.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                this.d.setVisibility(8);
                IMViewExtKt.LIZIZ(this.d, (int) UIUtils.dip2Px(this.itemView.getContext(), 0.0f));
            } else {
                this.d.setVisibility(0);
                IMViewExtKt.LIZIZ(this.d, -2);
            }
            if (selfFansGroup.LJIIJJI.length() > 0) {
                this.e.setText(selfFansGroup.LJIIJJI);
                this.e.setVisibility(0);
            } else {
                this.e.setVisibility(8);
            }
        }
    }
}
