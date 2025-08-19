package X;

import android.graphics.Typeface;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.PoiClassFilterOptionStruct;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.PoiOptionStruct;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0got, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public class C1184480got extends AbsSearchViewHolder {
    public PoiClassFilterOptionStruct h;
    public final int i;
    public final int j;
    public String k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public PoiOptionStruct f3013m;

    public void s2(PoiClassFilterOptionStruct struct, int i) {
        PoiOptionStruct poiOptionStruct;
        String str;
        Intrinsics.checkNotNullParameter(struct, "struct");
        this.h = struct;
        List<PoiOptionStruct> list = struct.optionStructList;
        if (list != null) {
            poiOptionStruct = list.get(i);
        } else {
            poiOptionStruct = null;
        }
        this.f3013m = poiOptionStruct;
        this.k = struct.logName;
        if (poiOptionStruct == null || (str = poiOptionStruct.logValue) == null) {
            str = "";
        }
        this.l = str;
    }

    public final void u2(TextView textView, boolean z) {
        Intrinsics.checkNotNullParameter(textView, "textView");
        if (z) {
            textView.setTextColor(this.i);
            textView.setTypeface(Typeface.defaultFromStyle(1));
        } else {
            textView.setTextColor(this.j);
            textView.setTypeface(Typeface.defaultFromStyle(0));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1184480got(View itemView, InterfaceC1184530goy itemClickListener, C1184470gos innerClickListener) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(itemClickListener, "itemClickListener");
        Intrinsics.checkNotNullParameter(innerClickListener, "innerClickListener");
        this.i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(itemView.getContext(), R.color.__res_0x7f060156);
        this.j = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(itemView.getContext(), R.color.__res_0x7f060198);
    }

    public static void t2(SmartImageView imageView, PoiOptionStruct struct, boolean z) {
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        Intrinsics.checkNotNullParameter(struct, "struct");
        if (z) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(struct.imgSelectedUrl);
            lightenImageRequestBuilderLoad.into(imageView);
            lightenImageRequestBuilderLoad.display();
        } else if (C0Z8X.LIZ(imageView.getContext())) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(struct.imgDarkUnselectedUrl);
            lightenImageRequestBuilderLoad2.into(imageView);
            lightenImageRequestBuilderLoad2.display();
        } else {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad3 = Lighten.load(struct.imgUnselectedUrl);
            lightenImageRequestBuilderLoad3.into(imageView);
            lightenImageRequestBuilderLoad3.display();
        }
    }
}
