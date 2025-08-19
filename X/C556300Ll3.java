package X;

import Y.ACListenerS40S0100000_2;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.following.reminder.bean.UpdateSettingDataType;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ll3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C556300Ll3 extends BaseAdapter<C556320Ll5> {
    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        return ((C556320Ll5) this.mItems.get(i)).LIZLLL.getValue();
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i == UpdateSettingDataType.USER.getValue()) {
            return new C556310Ll4(parent);
        }
        if (i == UpdateSettingDataType.TITLE.getValue()) {
            return new C0LZG(parent);
        }
        return new C556310Ll4(parent);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof C556310Ll4) {
            C556310Ll4 c556310Ll4 = (C556310Ll4) holder;
            Object obj = this.mItems.get(i);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            C556320Ll5 data = (C556320Ll5) obj;
            c556310Ll4.getClass();
            Intrinsics.checkNotNullParameter(data, "data");
            User user = data.LIZ;
            if (user != null) {
                c556310Ll4.c.setText(UserNameUtils.LIZIZ(user, ""));
                c556310Ll4.b.LJI(data.LIZ.getAvatarThumb(), (int) UIUtils.dip2Px(c556310Ll4.b.getContext(), 48.0f), (int) UIUtils.dip2Px(c556310Ll4.b.getContext(), 48.0f), "", false);
                if (data.LIZJ) {
                    ImageView imageView = c556310Ll4.d;
                    imageView.setImageDrawable(ContextCompat.getDrawable(imageView.getContext(), R.drawable.__res_0x7f081fff));
                } else {
                    ImageView imageView2 = c556310Ll4.d;
                    imageView2.setImageDrawable(ContextCompat.getDrawable(imageView2.getContext(), R.drawable.__res_0x7f082000));
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c556310Ll4.itemView, new ACListenerS40S0100000_2(data, 2231));
            }
        }
        if (holder instanceof C0LZG) {
            C0LZG c0lzg = (C0LZG) holder;
            Object obj2 = this.mItems.get(i);
            Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
            C556320Ll5 data2 = (C556320Ll5) obj2;
            c0lzg.getClass();
            Intrinsics.checkNotNullParameter(data2, "data");
            String str = data2.LIZIZ;
            if (str != null) {
                c0lzg.b.setText(str);
            }
        }
    }
}
