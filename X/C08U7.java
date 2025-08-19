package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuideDialogFragmentHeaderView;
import com.ss.android.ugc.awemepushapi.PushGuideSelection;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08U7, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08U7 extends RecyclerView.Adapter<C08U5> {
    public final boolean a;
    public final C08U6 b;
    public List<PushGuideSelection> c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<PushGuideSelection> list = this.c;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public C08U7(PushGuideDialogFragmentHeaderView callback, boolean z) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.a = z;
        this.b = callback;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1be2, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C08U5(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.a);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        PushGuideSelection pushGuideSelection;
        int i2;
        C08U5 viewHolder2 = (C08U5) viewHolder;
        Intrinsics.checkNotNullParameter(viewHolder2, "viewHolder");
        List<PushGuideSelection> list = this.c;
        if (list != null) {
            pushGuideSelection = list.get(i);
        } else {
            pushGuideSelection = null;
        }
        C08U6 callback = this.b;
        viewHolder2.getClass();
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (pushGuideSelection != null) {
            viewHolder2.b.setText(pushGuideSelection.getTitle());
            boolean z = true;
            if (pushGuideSelection.getSelected() != 1) {
                z = false;
            }
            viewHolder2.e = z;
            if (viewHolder2.a) {
                if (z) {
                    ImageView imageView = viewHolder2.c;
                    if (imageView != null) {
                        imageView.setVisibility(0);
                    }
                    viewHolder2.c.setImageResource(R.drawable.__res_0x7f08183a);
                } else {
                    ImageView imageView2 = viewHolder2.c;
                    if (imageView2 != null) {
                        imageView2.setVisibility(8);
                    }
                }
                SmartImageView smartImageView = viewHolder2.g;
                if (smartImageView != null) {
                    smartImageView.setVisibility(0);
                }
                SmartImageView smartImageView2 = viewHolder2.g;
                if (smartImageView2 != null) {
                    LightenImageRequestBuilder lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_im_LightenLancet_load((Object) pushGuideSelection.getIconUrl());
                    lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load.LIZLLL(C10K4.LIZ(99));
                    lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load.into(smartImageView2);
                    lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load.display();
                }
            } else {
                ImageView imageView3 = viewHolder2.c;
                if (z) {
                    i2 = R.drawable.im_ic_selected_red;
                } else {
                    i2 = R.drawable.im_ic_member_unselected_light;
                }
                imageView3.setImageResource(i2);
            }
        }
        if (i == 0) {
            viewHolder2.d.setVisibility(8);
        }
        viewHolder2.f = callback;
        if (viewHolder2.e) {
            callback.onSelected(viewHolder2.getAdapterPosition());
        }
    }
}
