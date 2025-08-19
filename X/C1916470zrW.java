package X;

import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.locallife.poi.dito.poi.entity.PoiTag;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zrW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1916470zrW {
    public final View LIZ;
    public final DuxTextView LIZIZ;
    public final DuxTextView LIZJ;

    public C1916470zrW(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.LIZ = itemView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tyo);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "itemView.findViewById(R.id.poi_detail_tag_text)");
        this.LIZIZ = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.typ);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "itemView.findViewById(R.…il_tag_text_place_holder)");
        this.LIZJ = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
    }

    public final void LIZ(PoiTag poiTag, int i, int i2) {
        Intrinsics.checkNotNullParameter(poiTag, "poiTag");
        String displayText = poiTag.getDisplayText();
        this.LIZJ.setText(displayText);
        this.LIZIZ.setText(displayText);
        DuxTextView duxTextView = this.LIZIZ;
        String string = "";
        if (i == i2) {
            Context context = this.LIZ.getContext();
            Object[] objArr = new Object[1];
            String displayText2 = poiTag.getDisplayText();
            if (displayText2 != null) {
                string = displayText2;
            }
            objArr[0] = string;
            string = context.getString(R.string.__res_0x7f116b02, objArr);
        } else {
            String displayText3 = poiTag.getDisplayText();
            if (displayText3 != null) {
                string = displayText3;
            }
        }
        duxTextView.setContentDescription(string);
        if (i == i2) {
            C09FK.LIZIZ(this.LIZIZ, 17.0f);
            this.LIZIZ.setTypeface(Typeface.create("PingFangSC", 1));
        } else {
            C09FK.LIZIZ(this.LIZIZ, 15.0f);
            this.LIZIZ.setTypeface(Typeface.create("PingFangSC", 0));
        }
    }
}
