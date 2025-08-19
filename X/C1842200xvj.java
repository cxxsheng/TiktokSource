package X;

import Y.ACListenerS16S0200000_2;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS180S0101000_36;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xvj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1842200xvj extends RecyclerView.ViewHolder {
    public final Function1<C1842120xvb, Unit> a;
    public final AvatarImageView b;
    public C1842120xvb c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C1842200xvj(View itemView, C1842210xvk c1842210xvk, Function1<? super C1842120xvb, Unit> onClickItem) {
        LinearLayout.LayoutParams layoutParams;
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(onClickItem, "onClickItem");
        this.a = onClickItem;
        AvatarImageView avatarImageView = (AvatarImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.avatar_iv);
        this.b = avatarImageView;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS16S0200000_2(itemView, this, 684));
        if (c1842210xvk != null) {
            int i = c1842210xvk.LIZLLL;
            ViewGroup.LayoutParams layoutParams2 = avatarImageView.getLayoutParams();
            if (layoutParams2 instanceof LinearLayout.LayoutParams) {
                layoutParams = (LinearLayout.LayoutParams) layoutParams2;
            } else {
                layoutParams = null;
            }
            List<Integer> list = c1842210xvk.LJ;
            if (list != null) {
                if (list.size() == 4) {
                    if (layoutParams != null) {
                        layoutParams.setMargins(list.get(0).intValue(), list.get(1).intValue(), list.get(2).intValue(), list.get(3).intValue());
                    }
                } else {
                    IMLog2.LIZJ(IMModuleTag.PICKER, "avatarSize margin error");
                }
            }
            List<Integer> list2 = c1842210xvk.LJFF;
            if (list2 != null) {
                if (list2.size() == 4) {
                    if (layoutParams != null) {
                        layoutParams.width = list2.get(0).intValue() + i + list2.get(2).intValue();
                        layoutParams.height = i + list2.get(1).intValue() + list2.get(3).intValue();
                    }
                    avatarImageView.setPadding(list2.get(0).intValue(), list2.get(1).intValue(), list2.get(2).intValue(), list2.get(3).intValue());
                } else {
                    IMLog2.LIZJ(IMModuleTag.PICKER, "avatarSize padding error");
                }
            } else {
                new ALambdaS180S0101000_36(layoutParams, i, 6);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(avatarImageView, layoutParams);
        }
    }
}
