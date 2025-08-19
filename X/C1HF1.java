package X;

import com.bytedance.dux.banner.BannerData;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.util.List;

/* renamed from: X.1HF1, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HF1 implements BannerData {
    public final UrlModel a;
    public final List<String> b;
    public final Integer c;
    public final String d;

    @Override // com.bytedance.dux.banner.BannerData
    public final String getHolderKey() {
        return "poi_detail_card_banner";
    }

    public C1HF1(Integer num, UrlModel urlModel, List list, String str) {
        this.a = urlModel;
        this.b = list;
        this.c = num;
        this.d = str;
    }
}
