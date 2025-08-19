package X;

import Y.ACListenerS18S0200000_4;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.model.BdpPoiInfo;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08OI, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08OI extends RecyclerView.ViewHolder {
    public BdpPoiInfo a;
    public final /* synthetic */ C08OJ b;

    public final void h2(BdpPoiInfo bdpPoiInfo) {
        String string;
        int i;
        this.a = bdpPoiInfo;
        if (bdpPoiInfo != null) {
            C08OJ c08oj = this.b;
            View view = this.itemView;
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nk__res_0x7f0a5b3f);
            if (TextUtils.isEmpty(bdpPoiInfo.poiName)) {
                string = this.itemView.getContext().getString(R.string.__res_0x7f115970);
            } else {
                string = bdpPoiInfo.poiName;
            }
            textView.setText(string);
            String friendlyDistanceString = bdpPoiInfo.toFriendlyDistanceString(view.getContext());
            int i2 = 8;
            int i3 = 0;
            if (friendlyDistanceString != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nk8).setVisibility(0);
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nk8)).setText(friendlyDistanceString);
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nk8).setVisibility(8);
            }
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nk6)).setText(bdpPoiInfo.poiAddress);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nk7);
            if (!TextUtils.isEmpty(friendlyDistanceString) && !TextUtils.isEmpty(bdpPoiInfo.poiAddress)) {
                i2 = 0;
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(i2);
            boolean zAreEqual = Intrinsics.areEqual(c08oj.h, this.a);
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nk__res_0x7f0a5b3f)).setSelected(zAreEqual);
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nk8)).setSelected(zAreEqual);
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nk6)).setSelected(zAreEqual);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nk7);
            if (zAreEqual) {
                i = 1715243263;
            } else {
                i = 1711276032;
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setBackgroundColor(i);
            ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nk9);
            if (!zAreEqual) {
                i3 = 4;
            }
            imageView.setVisibility(i3);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C08OI(C08OJ c08oj, ViewGroup parent) {
        super(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2579, parent, false));
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.b = c08oj;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, new ACListenerS18S0200000_4(c08oj, this, 378));
    }
}
