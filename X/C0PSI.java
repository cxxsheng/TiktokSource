package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdkapi.depend.message.UserChorusInfo;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PSI, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PSI extends RecyclerView.Adapter<C0PSJ> {
    public List<C0PRE> a = new ArrayList();

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3791, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C0PSJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        IImageModel avatarThumb;
        Boolean boolIsNeedPushRtc;
        String nickName;
        C0PSJ holder = (C0PSJ) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        C0PRE c0pre = this.a.get(i);
        if (c0pre != null) {
            holder.getClass();
            HSImageView hSImageView = holder.a;
            IBaseUser iBaseUser = c0pre.LIZIZ;
            if (iBaseUser != null) {
                avatarThumb = iBaseUser.getAvatarThumb();
            } else {
                avatarThumb = null;
            }
            boolean zBooleanValue = false;
            ImageUtil.LJ(hSImageView, avatarThumb, 0);
            TextView textView = holder.b;
            if (textView != null) {
                IBaseUser iBaseUser2 = c0pre.LIZIZ;
                if (iBaseUser2 == null || (nickName = iBaseUser2.getNickName()) == null) {
                    nickName = "";
                }
                textView.setText(nickName);
            }
            CheckBox checkBox = holder.c;
            if (checkBox != null) {
                UserChorusInfo userChorusInfo = c0pre.LIZ;
                if (userChorusInfo != null && (boolIsNeedPushRtc = userChorusInfo.isNeedPushRtc()) != null) {
                    zBooleanValue = boolIsNeedPushRtc.booleanValue();
                }
                checkBox.setChecked(zBooleanValue);
            }
        }
    }
}
