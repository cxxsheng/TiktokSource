package X;

import Y.ACListenerS6S0300000_4;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.utils.TimeUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BXz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C294120BXz extends C0XF0<C293730BWm, C0BY0> {
    public final boolean b;
    public final Function1<ILinkPlayerInfoBridge, Unit> c;

    public final boolean LJII(ILinkPlayerInfoBridge iLinkPlayerInfoBridge) {
        int iLJIIIZ = C0Q6W.LJIIIZ();
        if (iLinkPlayerInfoBridge.getLastInvitedTimeMillis() >= 0 && TimeUtil.LIZJ() - iLinkPlayerInfoBridge.getLastInvitedTimeMillis() <= iLJIIIZ * 1000) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C294120BXz(boolean z, Function1<? super ILinkPlayerInfoBridge, Unit> onInvite) {
        Intrinsics.checkNotNullParameter(onInvite, "onInvite");
        this.b = z;
        this.c = onInvite;
    }

    @Override // X.C0XF0
    public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3cce, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C0BY0(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // X.C0XF0
    public final void LIZIZ(RecyclerView.ViewHolder viewHolder, C293730BWm c293730BWm) {
        IImageModel avatarThumb;
        int i;
        String realNickName;
        IBaseUser user;
        C0BY0 holder = (C0BY0) viewHolder;
        C293730BWm item = c293730BWm;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge = item.LIZ;
        HSImageView hSImageView = holder.a;
        IBaseUser user2 = iLinkPlayerInfoBridge.getUser();
        String realNickName2 = null;
        if (user2 != null) {
            avatarThumb = user2.getAvatarThumb();
        } else {
            avatarThumb = null;
        }
        ImageUtil.LJIIL(hSImageView, avatarThumb);
        View view = holder.b;
        if (iLinkPlayerInfoBridge.isActive() && (user = iLinkPlayerInfoBridge.getUser()) != null && !user.isMysteryMan()) {
            i = 0;
        } else {
            i = 8;
        }
        view.setVisibility(i);
        TextView textView = holder.c;
        IBaseUser user3 = iLinkPlayerInfoBridge.getUser();
        if (user3 != null) {
            realNickName = user3.getRealNickName();
        } else {
            realNickName = null;
        }
        textView.setText(realNickName);
        if (LJII(iLinkPlayerInfoBridge)) {
            holder.c.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#E5161823"));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS6S0300000_4(this, holder, iLinkPlayerInfoBridge, 7));
            holder.d.setVisibility(8);
            holder.e.setVisibility(8);
            View view2 = holder.itemView;
            IBaseUser user4 = iLinkPlayerInfoBridge.getUser();
            if (user4 != null) {
                realNickName2 = user4.getRealNickName();
            }
            LiveAccessibilityHelper.LIZ(view2, String.valueOf(realNickName2));
        } else {
            String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a225);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, null);
            holder.c.setText(strLJJIII);
            holder.c.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#57161823"));
            holder.d.setVisibility(0);
            holder.e.setVisibility(0);
            View view3 = holder.itemView;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strLJJIII);
            sb.append(' ');
            IBaseUser user5 = iLinkPlayerInfoBridge.getUser();
            if (user5 != null) {
                realNickName2 = user5.getRealNickName();
            }
            sb.append(realNickName2);
            LiveAccessibilityHelper.LIZ(view3, StringBuilderCache.release(sb));
        }
        if (!iLinkPlayerInfoBridge.isHasExposed()) {
            boolean z = this.b;
            IBaseUser user6 = iLinkPlayerInfoBridge.getUser();
            Intrinsics.checkNotNull(user6);
            String idString = user6.getIdString();
            boolean zIsActive = iLinkPlayerInfoBridge.isActive();
            boolean zLJII = LJII(iLinkPlayerInfoBridge);
            IBaseUser user7 = iLinkPlayerInfoBridge.getUser();
            Intrinsics.checkNotNull(user7);
            C295180Bar.LJIIIZ(idString, "mutual", z, zIsActive, zLJII, user7.isSubscriber());
            iLinkPlayerInfoBridge.setHasExposed(true);
        }
    }
}
