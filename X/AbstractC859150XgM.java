package X;

import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.SmartAvatarImageView;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XgM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public abstract class AbstractC859150XgM extends AbstractC859160XgN {
    public SmartAvatarImageView a;
    public DuxTextView b;
    public DuxTextView c;
    public InterfaceC778360UYl d;

    @Override // com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder
    public void onViewCreated(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        super.onViewCreated(itemView);
        this.a = (SmartAvatarImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.wrr);
        this.b = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.goz);
        this.c = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.go0);
    }

    @Override // com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder
    /* renamed from: h2, reason: merged with bridge method [inline-methods] */
    public void onBind(InterfaceC778360UYl item, int i, List<? extends Object> list) {
        User user;
        Intrinsics.checkNotNullParameter(item, "item");
        super.onBind(item, i, list);
        this.d = item;
        if (item instanceof C784440Uj9) {
            user = ((C784440Uj9) item).LIZ;
        } else if (item instanceof C859470Xgs) {
            user = ((C859470Xgs) item).LIZ;
        } else {
            return;
        }
        if (user != null) {
            String strLIZIZ = UserNameUtils.LIZIZ(user, "");
            SmartAvatarImageView smartAvatarImageView = this.a;
            if (smartAvatarImageView != null) {
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(user.getAvatarThumb()));
                lightenImageRequestBuilderLoad.LIZLLL(C10K4.LIZ(100));
                lightenImageRequestBuilderLoad.resize(DimensUtilKt.LIZIZ(48), DimensUtilKt.LIZIZ(48));
                lightenImageRequestBuilderLoad.into(smartAvatarImageView);
                lightenImageRequestBuilderLoad.display();
                smartAvatarImageView.setContentDescription(strLIZIZ);
            }
            DuxTextView duxTextView = this.b;
            if (duxTextView != null) {
                duxTextView.setText(strLIZIZ);
            }
            DuxTextView duxTextView2 = this.c;
            if (duxTextView2 != null) {
                String strLJJIIJ = C19391710n2.LIZIZ.LJJIIJ(user);
                if (strLJJIIJ.length() == 0) {
                    duxTextView2.setVisibility(8);
                } else {
                    duxTextView2.setText(strLJJIIJ);
                    duxTextView2.setVisibility(0);
                }
            }
        }
    }
}
