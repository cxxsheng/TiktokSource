package X;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.poi.model.PoiItem;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMFixTalkBackDetailPageSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.location.poi.PoiViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.162M, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C162M extends C162R<PoiItem> implements Observer<Integer> {
    public final TextView b;
    public final TextView c;
    public final ImageView d;
    public int e;
    public PoiItem f;
    public final /* synthetic */ C162L g;

    @Override // X.InterfaceC1858980yMn
    public final void detachView() {
        this.g.b.d.removeObserver(this);
    }

    @Override // X.InterfaceC1858980yMn
    public final void n() {
        PoiItem poiItem = this.f;
        if (poiItem != null) {
            C162S<PoiItem> c162s = this.g.d;
            String str = poiItem.a;
            if (str == null) {
                str = "";
            }
            C162P<PoiItem> c162p = new C162P<>(getAdapterPosition(), poiItem, str);
            c162s.getClass();
            if (!c162s.f.contains(c162p.LIZIZ)) {
                c162s.f.add(c162p.LIZIZ);
                c162s.d.add(c162p);
            }
        }
        C162L c162l = this.g;
        c162l.b.d.observe(c162l.a, this);
    }

    public final void h2() {
        int iIntValue;
        boolean z;
        PoiViewModel poiViewModel = this.g.b;
        int i = this.e;
        Integer value = poiViewModel.d.getValue();
        if (value != null) {
            iIntValue = value.intValue();
        } else {
            iIntValue = poiViewModel.e;
        }
        if (i == iIntValue) {
            z = true;
            C1707880uR5.LJFF(this.d);
        } else {
            z = false;
            C1707880uR5.LJ(this.d);
        }
        if (IMFixTalkBackDetailPageSetting.LIZ()) {
            if (z) {
                View view = this.itemView;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("已选中");
                sb.append((Object) this.b.getText());
                sb.append((Object) this.c.getText());
                C1435805cv.LIZIZ(view, StringBuilderCache.release(sb));
                return;
            }
            View view2 = this.itemView;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append((Object) this.b.getText());
            sb2.append((Object) this.c.getText());
            C1435805cv.LIZIZ(view2, StringBuilderCache.release(sb2));
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        h2();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C162M(C162L c162l, View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.g = c162l;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.k_c_res_0x7f0a4c91);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.b = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.k__);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.c = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.k_d_res_0x7f0a4c92);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.d = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.e = -1;
    }
}
