package X;

import Y.ACListenerS1S0201000_2;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.poi.model.PoiTagRateTagStruct;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.057g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C13429057g extends C13428057f {
    public final List<PoiTagRateTagStruct> LJFF;
    public final int LJI;
    public int LJII;

    @Override // X.C13428057f, X.C05L9
    public final int LIZ() {
        int i = 0;
        for (PoiTagRateTagStruct poiTagRateTagStruct : this.LJFF) {
            Context context = this.LIZ;
            ViewGroup viewGroup = null;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d291f, (ViewGroup) null), R.id.yui);
            if (textView != null) {
                textView.setText(poiTagRateTagStruct.getText());
            }
            int iCeil = this.LJII + ((int) Math.ceil(((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r3, R.id.yui)).getPaint().measureText(poiTagRateTagStruct.getText()))) + DimensUtilKt.getDp(24) + DimensUtilKt.getDp(1) + DimensUtilKt.getDp(8);
            int dp = this.LJI + iCeil + DimensUtilKt.getDp(8);
            ViewGroup viewGroup2 = this.LIZIZ;
            if (viewGroup2 != null) {
                viewGroup = viewGroup2;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("parent");
            }
            if (dp > viewGroup.getWidth()) {
                break;
            }
            i++;
            this.LJII = iCeil;
        }
        return i;
    }

    @Override // X.C13428057f, X.C05L9
    public final View LIZIZ(int i) throws Throwable {
        Context context = this.LIZ;
        ViewGroup viewGroup = null;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        ViewGroup viewGroup2 = this.LIZIZ;
        if (viewGroup2 != null) {
            viewGroup = viewGroup2;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("parent");
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d291f, viewGroup, false);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.yui);
        if (textView != null) {
            textView.setText(this.LJFF.get(i).getText());
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.yui), new ACListenerS1S0201000_2(i, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this, 44));
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "apply(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13429057g(List<PoiTagRateTagStruct> dataList, int i) {
        super(dataList);
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        this.LJFF = dataList;
        this.LJI = i;
    }
}
