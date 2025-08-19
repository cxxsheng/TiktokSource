package X;

import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.PoiClassFilterOptionStruct;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.PoiOptionStruct;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gor, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1184460gor extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public PoiClassFilterOptionStruct a;
    public final InterfaceC1184530goy b;
    public final boolean c;
    public TextView d;
    public TextView e;
    public SmartImageView f;
    public PoiOptionStruct g;
    public final C1184470gos h;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<PoiOptionStruct> list;
        PoiClassFilterOptionStruct poiClassFilterOptionStruct = this.a;
        if (poiClassFilterOptionStruct != null && (list = poiClassFilterOptionStruct.optionStructList) != null) {
            return list.size();
        }
        return 0;
    }

    public final void LLLLIL(PoiOptionStruct struct) {
        List<PoiOptionStruct> list;
        Intrinsics.checkNotNullParameter(struct, "struct");
        struct.isSelected = !struct.isSelected;
        PoiClassFilterOptionStruct poiClassFilterOptionStruct = this.a;
        if (poiClassFilterOptionStruct != null && (list = poiClassFilterOptionStruct.optionStructList) != null) {
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                PoiOptionStruct poiOptionStruct = (PoiOptionStruct) obj;
                if (Intrinsics.areEqual(poiOptionStruct.value, struct.value)) {
                    poiOptionStruct.isSelected = struct.isSelected;
                }
                i = i2;
            }
        }
        notifyDataSetChanged();
    }

    public final void LLLLJI(PoiOptionStruct struct) {
        List<PoiOptionStruct> list;
        Intrinsics.checkNotNullParameter(struct, "struct");
        PoiClassFilterOptionStruct poiClassFilterOptionStruct = this.a;
        if (poiClassFilterOptionStruct != null && (list = poiClassFilterOptionStruct.optionStructList) != null) {
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                PoiOptionStruct poiOptionStruct = (PoiOptionStruct) obj;
                poiOptionStruct.isSelected = Intrinsics.areEqual(poiOptionStruct.value, struct.value);
                i = i2;
            }
        }
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        PoiClassFilterOptionStruct poiClassFilterOptionStruct = this.a;
        if (poiClassFilterOptionStruct != null) {
            if (this.c) {
                ((C1184480got) holder).s2(poiClassFilterOptionStruct, i);
            } else {
                ((C1184480got) holder).s2(poiClassFilterOptionStruct, i);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (this.c) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2fd0, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
            return new C1184490gou(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.b, this.h);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2fcf, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "inflate(...)");
        return new C1184500gov(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, this.b, this.h);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0gos] */
    public C1184460gor(PoiClassFilterOptionStruct poiClassFilterOptionStruct, InterfaceC1184530goy itemClickListener, boolean z) {
        Intrinsics.checkNotNullParameter(itemClickListener, "itemClickListener");
        this.a = poiClassFilterOptionStruct;
        this.b = itemClickListener;
        this.c = z;
        this.h = new InterfaceC1184520gox() { // from class: X.0gos
            @Override // X.InterfaceC1184520gox
            public final void LIZJ(TextView textView) {
                Intrinsics.checkNotNullParameter(textView, "textView");
                C1184460gor c1184460gor = this.LIZ;
                if (c1184460gor.d == null) {
                    c1184460gor.d = textView;
                }
            }

            @Override // X.InterfaceC1184520gox
            public final void LIZIZ(TextView textView, PoiOptionStruct struct, int i) {
                Intrinsics.checkNotNullParameter(textView, "textView");
                Intrinsics.checkNotNullParameter(struct, "struct");
                TextView textView2 = this.LIZ.d;
                if (textView2 != null) {
                    textView2.setTextColor(i);
                }
                TextView textView3 = this.LIZ.d;
                if (textView3 != null) {
                    textView3.setTypeface(Typeface.defaultFromStyle(0));
                }
                TextView textView4 = this.LIZ.d;
                if (textView4 != null) {
                    textView4.invalidate();
                }
                this.LIZ.d = textView;
            }

            @Override // X.InterfaceC1184520gox
            public final void LIZ(TextView textView, SmartImageView icon, PoiOptionStruct struct, int i) {
                PoiOptionStruct poiOptionStruct;
                Intrinsics.checkNotNullParameter(textView, "textView");
                Intrinsics.checkNotNullParameter(icon, "icon");
                Intrinsics.checkNotNullParameter(struct, "struct");
                TextView textView2 = this.LIZ.e;
                if (textView2 != null) {
                    textView2.setTextColor(i);
                }
                TextView textView3 = this.LIZ.e;
                if (textView3 != null) {
                    textView3.setTypeface(Typeface.defaultFromStyle(0));
                }
                C1184460gor c1184460gor = this.LIZ;
                if (c1184460gor.f != null && (poiOptionStruct = c1184460gor.g) != null) {
                    if (C0Z8X.LIZ(icon.getContext())) {
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(poiOptionStruct.imgDarkUnselectedUrl);
                        lightenImageRequestBuilderLoad.into(c1184460gor.f);
                        lightenImageRequestBuilderLoad.display();
                    } else {
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(poiOptionStruct.imgUnselectedUrl);
                        lightenImageRequestBuilderLoad2.into(c1184460gor.f);
                        lightenImageRequestBuilderLoad2.display();
                    }
                }
                C1184460gor c1184460gor2 = this.LIZ;
                c1184460gor2.e = textView;
                c1184460gor2.f = icon;
                c1184460gor2.g = struct;
            }
        };
    }
}
