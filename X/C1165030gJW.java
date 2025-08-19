package X;

import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.ISmartImageView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.suggest.SugExtraInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gJW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1165030gJW extends AbstractC1164990gJS {
    public static final /* synthetic */ int i = 0;

    @Override // X.AbstractC1164990gJS
    public final void i2(SugExtraInfo sugExtraInfo) {
        String richSugHeaderImg;
        if (sugExtraInfo == null || (richSugHeaderImg = sugExtraInfo.getRichSugHeaderImg()) == null) {
            richSugHeaderImg = "";
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(richSugHeaderImg);
        lightenImageRequestBuilderLoad.into((ISmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.v8__res_0x7f0a915c));
        lightenImageRequestBuilderLoad.callerId("SearchRichSugViewHolder");
        lightenImageRequestBuilderLoad.display();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1165030gJW(View itemView, InterfaceC1164900gJJ interfaceC1164900gJJ) {
        super(itemView, interfaceC1164900gJJ);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }
}
