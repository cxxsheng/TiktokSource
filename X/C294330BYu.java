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
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.utils.TimeUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.BuiltinFetcher;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0BYu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C294330BYu extends C0XF0<C293730BWm, C294350BYw> {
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
    public C294330BYu(boolean z, Function1<? super ILinkPlayerInfoBridge, Unit> onInvite) {
        Intrinsics.checkNotNullParameter(onInvite, "onInvite");
        this.b = z;
        this.c = onInvite;
    }

    @Override // X.C0XF0
    public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3d3d, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C294350BYw(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // X.C0XF0
    public final void LIZIZ(RecyclerView.ViewHolder viewHolder, C293730BWm c293730BWm) {
        IImageModel avatarThumb;
        int i;
        String realNickName;
        String strLJJIII;
        int i2;
        String str;
        String str2;
        String str3;
        final C294350BYw holder = (C294350BYw) viewHolder;
        C293730BWm item = c293730BWm;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge = item.LIZ;
        HSImageView hSImageView = holder.a;
        IBaseUser user = iLinkPlayerInfoBridge.getUser();
        if (user != null) {
            avatarThumb = user.getAvatarThumb();
        } else {
            avatarThumb = null;
        }
        ImageUtil.LJIIL(hSImageView, avatarThumb);
        View view = holder.b;
        if (iLinkPlayerInfoBridge.isActive()) {
            i = 0;
        } else {
            i = 8;
        }
        view.setVisibility(i);
        TextView textView = holder.c;
        IBaseUser user2 = iLinkPlayerInfoBridge.getUser();
        if (user2 != null) {
            realNickName = user2.getRealNickName();
        } else {
            realNickName = null;
        }
        textView.setText(realNickName);
        if (iLinkPlayerInfoBridge.isInviting()) {
            holder.e.setVisibility(0);
            holder.d.setVisibility(8);
            SimpleDraweeView simpleDraweeView = holder.f;
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("https://");
            sb.append("lf1-webcastcdn-tos.douyinstatic.com");
            sb.append("/obj/live-android/ttlive_invite_list_calling.webp");
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(StringBuilderCache.release(sb));
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
            simpleDraweeView.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
            TimonTransmit.android_view_View_postDelayed(holder.f, new Runnable() { // from class: X.0BYy
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    holder.e.setVisibility(8);
                    holder.d.setVisibility(0);
                }
            }, 30000L);
            iLinkPlayerInfoBridge.setInviting(false);
        }
        TextView textView2 = holder.d;
        boolean zLJII = LJII(iLinkPlayerInfoBridge);
        if (zLJII) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS6S0300000_4(this, holder, iLinkPlayerInfoBridge, 6));
            strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a221);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, null);
            strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a225);
        }
        textView2.setText(strLJJIII);
        if (zLJII) {
            i2 = R.drawable.__res_0x7f08633b;
        } else {
            i2 = R.drawable.__res_0x7f086312;
        }
        textView2.setBackgroundResource(i2);
        if (!iLinkPlayerInfoBridge.isHasExposed()) {
            boolean z = this.b;
            IBaseUser user3 = iLinkPlayerInfoBridge.getUser();
            Intrinsics.checkNotNull(user3);
            String idString = user3.getIdString();
            boolean zIsActive = iLinkPlayerInfoBridge.isActive();
            boolean zLJII2 = LJII(iLinkPlayerInfoBridge);
            IBaseUser user4 = iLinkPlayerInfoBridge.getUser();
            Intrinsics.checkNotNull(user4);
            C295180Bar.LJIIIZ(idString, "mutual", z, zIsActive, zLJII2, user4.isSubscriber());
            boolean z2 = this.b;
            IBaseUser user5 = iLinkPlayerInfoBridge.getUser();
            Intrinsics.checkNotNull(user5);
            String inviteeId = user5.getIdString();
            boolean zIsActive2 = iLinkPlayerInfoBridge.isActive();
            boolean zLJII3 = LJII(iLinkPlayerInfoBridge);
            Intrinsics.checkNotNullParameter(inviteeId, "inviteeId");
            if (!C295180Bar.LJIIIIZZ()) {
                HashMap map = new HashMap();
                if (z2) {
                    str = "voice_live";
                } else {
                    str = "video_live";
                }
                map.put("live_type", str);
                C295180Bar.LJJIII(Integer.valueOf(((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene()), null, map);
                C295180Bar.LJJIJIIJI(Integer.valueOf(((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene()), map);
                inviteeId.toString();
                map.put("invitee_id", inviteeId);
                if (zIsActive2) {
                    str2 = "online";
                } else {
                    str2 = BuiltinFetcher.BUILTIN_DIR;
                }
                map.put("online_status", str2);
                if (zLJII3) {
                    str3 = ProfileManager.VERSION;
                } else {
                    str3 = "0";
                }
                map.put("icon_type", str3);
                C295180Bar.LJJIJLIJ("livesdk_audience_invitee_show", map, new Object[0]);
            }
            iLinkPlayerInfoBridge.setHasExposed(true);
        }
    }
}
