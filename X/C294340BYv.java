package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.api.KtExtFunsKt;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.plantform.model.LinkPlayerInfo;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.INTERACT_TALK_INVITE_FRIENDS_INTERVAL;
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
import kotlin.jvm.internal.ALambdaS479S0200000_6;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0BYv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C294340BYv extends C0XF0<C0BXW, C294360BYx> {
    public final boolean b;
    public final Function1<LinkPlayerInfo, Unit> c;

    public static boolean LJII(LinkPlayerInfo linkPlayerInfo) {
        Integer value = INTERACT_TALK_INVITE_FRIENDS_INTERVAL.INSTANCE.getValue();
        if (linkPlayerInfo.lastInvitedTimeMillis >= 0 && TimeUtil.LIZJ() - linkPlayerInfo.lastInvitedTimeMillis <= value.intValue() * 1000) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C294340BYv(boolean z, Function1<? super LinkPlayerInfo, Unit> onInvite) {
        Intrinsics.checkNotNullParameter(onInvite, "onInvite");
        this.b = z;
        this.c = onInvite;
    }

    @Override // X.C0XF0
    public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3cff, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C294360BYx(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // X.C0XF0
    public final void LIZIZ(RecyclerView.ViewHolder viewHolder, C0BXW c0bxw) {
        IImageModel avatarThumb;
        int i;
        String realNickName;
        String strLJJIII;
        int i2;
        String idString;
        boolean zIsSubscriber;
        String str;
        String str2;
        String str3;
        final C294360BYx holder = (C294360BYx) viewHolder;
        C0BXW item = c0bxw;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        LinkPlayerInfo linkPlayerInfo = item.LIZ;
        HSImageView hSImageView = holder.a;
        IBaseUser user = linkPlayerInfo.getUser();
        String idString2 = null;
        if (user != null) {
            avatarThumb = user.getAvatarThumb();
        } else {
            avatarThumb = null;
        }
        ImageUtil.LJIIL(hSImageView, avatarThumb);
        View view = holder.b;
        if (linkPlayerInfo.isActive) {
            i = 0;
        } else {
            i = 8;
        }
        view.setVisibility(i);
        TextView textView = holder.c;
        IBaseUser user2 = linkPlayerInfo.getUser();
        if (user2 != null) {
            realNickName = user2.getRealNickName();
        } else {
            realNickName = null;
        }
        textView.setText(realNickName);
        if (linkPlayerInfo.isInviting) {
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
            TimonTransmit.android_view_View_postDelayed(holder.f, new Runnable() { // from class: X.0BYz
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    holder.e.setVisibility(8);
                    holder.d.setVisibility(0);
                }
            }, 30000L);
            linkPlayerInfo.isInviting = false;
        }
        TextView textView2 = holder.d;
        boolean zLJII = LJII(linkPlayerInfo);
        if (zLJII) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, C05F3.LIZ(500L, new ALambdaS479S0200000_6(this, linkPlayerInfo, 54)));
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
        if (!linkPlayerInfo.mHasExposed) {
            boolean z = this.b;
            IBaseUser user3 = linkPlayerInfo.getUser();
            if (user3 != null) {
                idString = user3.getIdString();
            } else {
                idString = null;
            }
            long j = KtExtFunsKt.parseLong(idString);
            boolean z2 = linkPlayerInfo.isActive;
            boolean zLJII2 = LJII(linkPlayerInfo);
            IBaseUser user4 = linkPlayerInfo.getUser();
            if (user4 != null) {
                zIsSubscriber = user4.isSubscriber();
            } else {
                zIsSubscriber = false;
            }
            C294060BXt.LIZJ(j, z, z2, zLJII2, zIsSubscriber);
            boolean z3 = this.b;
            IBaseUser user5 = linkPlayerInfo.getUser();
            if (user5 != null) {
                idString2 = user5.getIdString();
            }
            long j2 = KtExtFunsKt.parseLong(idString2);
            boolean z4 = linkPlayerInfo.isActive;
            boolean zLJII3 = LJII(linkPlayerInfo);
            if (!C294060BXt.LIZIZ()) {
                HashMap map = new HashMap();
                if (z3) {
                    str = "voice_live";
                } else {
                    str = "video_live";
                }
                map.put("live_type", str);
                C297250BeC.LJIIIZ(Integer.valueOf(((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene()), map);
                C297250BeC.LJIILIIL(Integer.valueOf(((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene()), map);
                map.put("invitee_id", String.valueOf(j2));
                if (z4) {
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
                C294060BXt.LJI("livesdk_audience_invitee_show", map, new Object[0]);
            }
            linkPlayerInfo.mHasExposed = true;
        }
    }
}
