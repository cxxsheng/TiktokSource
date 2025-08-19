package X;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.openplatform.api.model.shelf.MicroAppLabel;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0oHt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1471540oHt extends BaseAdapter {
    public List<MicroAppLabel> a;

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        return this.a.size();
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i) {
        return this.a.get(i);
    }

    public C1471540oHt(List<MicroAppLabel> itemList) {
        Intrinsics.checkNotNullParameter(itemList, "itemList");
        this.a = itemList;
    }

    @Override // android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) throws Throwable {
        Context context;
        if (viewGroup != null) {
            context = viewGroup.getContext();
        } else {
            context = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d3f7d, viewGroup, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        C1471550oHu c1471550oHu = new C1471550oHu(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        MicroAppLabel label = this.a.get(i);
        Intrinsics.checkNotNullParameter(label, "label");
        String str = label.f;
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            HSImageView hSImageView = c1471550oHu.c;
            String str2 = label.f;
            Intrinsics.checkNotNull(str2);
            LiveImageUtils.loadImage(hSImageView, str2);
            UtilityKotlinExtentionsKt.LJIL(c1471550oHu.c);
            UtilityKotlinExtentionsKt.LJIJI(c1471550oHu.a);
            UtilityKotlinExtentionsKt.LJIJI(c1471550oHu.b);
            return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        }
        TextView textView = c1471550oHu.a;
        textView.setText(label.a);
        textView.setTextSize(label.b);
        textView.setTextColor(C333101Aw.LIZ(label.c));
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(C06SV.LIZ(textView.getContext(), 2.0f));
        gradientDrawable.setGradientType(0);
        gradientDrawable.setOrientation(GradientDrawable.Orientation.LEFT_RIGHT);
        gradientDrawable.setColors(new int[]{C333101Aw.LIZ(label.d), C333101Aw.LIZ(label.e)});
        textView.setBackground(gradientDrawable);
        textView.setPadding(UtilityKotlinExtentionsKt.LJIIJ(4), UtilityKotlinExtentionsKt.LJIIJ(3), UtilityKotlinExtentionsKt.LJIIJ(3), UtilityKotlinExtentionsKt.LJIIJ(4));
        UtilityKotlinExtentionsKt.LJIL(c1471550oHu.a);
        UtilityKotlinExtentionsKt.LJIJI(c1471550oHu.b);
        UtilityKotlinExtentionsKt.LJIJI(c1471550oHu.c);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
