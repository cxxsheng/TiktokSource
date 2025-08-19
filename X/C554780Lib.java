package X;

import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.music.model.MusicTag;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lib, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C554780Lib extends RecyclerView.Adapter<C554770Lia> {
    public final View.OnClickListener a;
    public final RecyclerView b;
    public final List<MusicTag> c;
    public boolean d;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.c).size();
    }

    public C554780Lib(View.OnClickListener onClickListener, RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(onClickListener, "onClickListener");
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        this.a = onClickListener;
        this.b = recyclerView;
        this.c = new ArrayList();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1e84, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C554770Lia(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        String tagColorLight;
        String tagTitleColorLight;
        String tagBorderColorLight;
        C554770Lia holder = (C554770Lia) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        MusicTag tag = (MusicTag) ((ArrayList) this.c).get(i);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, this.a);
        boolean z = this.d;
        Intrinsics.checkNotNullParameter(tag, "tag");
        TextView textView = holder.a;
        if (textView != null) {
            if (!z && TiktokSkinHelper.isNightMode()) {
                tagColorLight = tag.getTagColor();
                tagTitleColorLight = tag.getTagTitleColor();
                tagBorderColorLight = tag.getTagBorderColor();
            } else {
                tagColorLight = tag.getTagColorLight();
                tagTitleColorLight = tag.getTagTitleColorLight();
                tagBorderColorLight = tag.getTagBorderColorLight();
            }
            if (!TextUtils.isEmpty(tagTitleColorLight) && !TextUtils.isEmpty(tag.getTagTitle())) {
                textView.setText(tag.getTagTitle());
                textView.setTextColor(holder.h2(tagTitleColorLight));
            }
            Object tag2 = textView.getTag(R.id.run);
            boolean z2 = tag2 instanceof GradientDrawable;
            Object obj = tag2;
            if (!z2) {
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setShape(0);
                gradientDrawable.setCornerRadius(UIUtils.dip2Px(textView.getContext(), 2.0f));
                textView.setTag(R.id.run, gradientDrawable);
                obj = gradientDrawable;
            }
            GradientDrawable gradientDrawable2 = (GradientDrawable) obj;
            if (!TextUtils.isEmpty(tagBorderColorLight)) {
                gradientDrawable2.setStroke(holder.b, holder.h2(tagBorderColorLight));
            } else {
                gradientDrawable2.setStroke(0, 0);
            }
            if (!TextUtils.isEmpty(tagColorLight)) {
                gradientDrawable2.setColor(holder.h2(tagColorLight));
            } else {
                gradientDrawable2.setColor(0);
            }
            textView.setBackground(gradientDrawable2);
        }
    }
}
