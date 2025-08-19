package X;

import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.proto.OPERATION_TYPE;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.module.digg.MultEmojiStruct;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uPo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1707090uPo extends RecyclerView.Adapter<C579410MhE> {
    public final Context a;
    public final boolean b;
    public final boolean c;
    public final List<C1707080uPn> d;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.d).size();
    }

    public /* synthetic */ C1707090uPo(Context context) {
        this(context, true, false);
    }

    public final void setData(List<? extends C1707080uPn> list) {
        ((ArrayList) this.d).clear();
        ((ArrayList) this.d).addAll(list);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup p0, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(p0, "p0");
        int i2 = C579410MhE.a;
        Context context = this.a;
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d18eb, p0, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C579410MhE(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        final boolean z;
        String strLIZ;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        final C579410MhE p0 = (C579410MhE) viewHolder;
        Intrinsics.checkNotNullParameter(p0, "p0");
        final C1707080uPn item = (C1707080uPn) ((ArrayList) this.d).get(i);
        boolean z2 = this.b;
        boolean z3 = this.c;
        p0.getClass();
        Intrinsics.checkNotNullParameter(item, "item");
        if (item instanceof C1707100uPp) {
            p0.itemView.setVisibility(4);
            return;
        }
        final String str = item.LIZJ;
        p0.itemView.setVisibility(0);
        UrlModel avatarThumb = item.LIZ.getAvatarThumb();
        if (avatarThumb == null) {
            p0.itemView.setVisibility(8);
        } else {
            ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(p0.itemView, R.id.avatar_iv)).setVisibility(0);
            ImFrescoHelper.LIZ((SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(p0.itemView, R.id.avatar_iv), avatarThumb, "BottomLikeItemViewHolder");
        }
        IMUser iMUser = item.LIZ;
        String str2 = item.LIZJ;
        Intrinsics.checkNotNullParameter(iMUser, "<this>");
        String strLJII = C579200Mgt.LJII("member.name.interact", iMUser, str2);
        if ((z2 || z3) && PlatformAbility.LIZIZ.getAccount().LIZIZ(item.LIZ.getUid())) {
            z = true;
        } else {
            z = false;
        }
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(p0.itemView, R.id.tv_name)).setText(strLJII);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(p0.itemView, R.id._25u_res_0x7f0abd0f);
        if (z) {
            if (PlatformAbility.LIZIZ.getApplication().isNightMode()) {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80161823");
            } else {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), R.color.__res_0x7f060198);
            }
            textView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
            textView.setVisibility(0);
        } else {
            textView.setVisibility(8);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(p0.itemView, new View.OnClickListener() { // from class: X.0uPm
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC1707070uPm.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC1707070uPm viewOnClickListenerC1707070uPm, View view) {
                String simpleName;
                viewOnClickListenerC1707070uPm.getClass();
                Context context = p0.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                if (!C1711270uWY.LIZ(context, str)) {
                    if (z) {
                        C1707080uPn c1707080uPn = item;
                        Message message = c1707080uPn.LIZLLL;
                        if (message != null) {
                            OPERATION_TYPE operation_type = OPERATION_TYPE.REMOVE_PROPERTY_ITEM;
                            String key = c1707080uPn.LIZIZ.getKey();
                            if (key == null) {
                                key = "";
                            }
                            C1712620uYj.LIZJ(operation_type, key, message, null, null, null);
                        }
                        EventBusWrapper.post(new Object() { // from class: X.0QXp
                        });
                    } else {
                        C579410MhE c579410MhE = p0;
                        C1707080uPn c1707080uPn2 = item;
                        Intrinsics.checkNotNull(view);
                        c579410MhE.getClass();
                        C579410MhE.h2(c1707080uPn2, view);
                    }
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ2 = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1707070uPm.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ2);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.readedpage.bot.BottomLikeItemViewHolder$bind$2", "com_ss_android_ugc_aweme_im_business_readedpage_bottom_BottomLikeItemViewHolder$bind$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        if (z2) {
            ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(p0.itemView, R.id.mxm)).setVisibility(0);
            C555440Ljf c555440Ljf = new C555440Ljf((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(p0.itemView, R.id.mxm));
            c555440Ljf.LIZ("cause_BottomLikeItemViewHolder");
            MultEmojiStruct multEmojiStruct = item.LIZIZ;
            if (multEmojiStruct == null) {
                strLIZ = null;
            } else {
                strLIZ = multEmojiStruct.LIZ();
            }
            FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
            frescoLoadParams.LIZLLL = strLIZ;
            ImFrescoHelper.LJJIJIIJI(frescoLoadParams);
        } else {
            ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(p0.itemView, R.id.mxm)).setVisibility(8);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(p0.itemView, R.id.avatar_iv), new ACListenerS16S0200000_2(p0, item, 661));
    }

    public C1707090uPo(Context context, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        this.b = z;
        this.c = z2;
        this.d = new ArrayList();
    }
}
