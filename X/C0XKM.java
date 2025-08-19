package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.ies.ezlist.adapter.EzListAdapter;
import com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.newprivacylist.BlockType;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XKM, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XKM extends EzViewHolder<C0XKL> {
    @Override // com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder
    public final View createView(Context context, LayoutInflater layoutInflater, ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d29fd, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder
    public final void onBind(C0XKL item, int i, List list) {
        String str;
        C0XKN c0xkn;
        C0XKK c0xkk;
        Intrinsics.checkNotNullParameter(item, "item");
        super.onBind(item, i, list);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.unt);
        if (textView != null) {
            EzListAdapter<Object, C0XKL> adapter = getAdapter();
            Integer numValueOf = null;
            if ((adapter instanceof C0XKN) && (c0xkn = (C0XKN) adapter) != null && (c0xkk = c0xkn.f2437m) != null) {
                numValueOf = Integer.valueOf(c0xkk.d);
            }
            int type = BlockType.NOT_SEE.getType();
            if (numValueOf != null && numValueOf.intValue() == type) {
                str = "这里的人发布的内容不会推荐给我";
            } else {
                int type2 = BlockType.NOT_SHOW.getType();
                if (numValueOf != null && numValueOf.intValue() == type2) {
                    str = "这里的人看不到我发布的内容";
                } else {
                    str = "";
                }
            }
            textView.setText(str);
        }
    }
}
