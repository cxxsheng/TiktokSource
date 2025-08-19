package X;

import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.interactivity.comment.frequentchat.model.FrequentChatShowMode;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05Fa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1363105Fa extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final List<C1363505Fe> a;
    public final C05FZ b;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return this.a.get(i).LIZJ;
    }

    public C1363105Fa(List<C1363505Fe> mDataList, C05FZ callback) {
        Intrinsics.checkNotNullParameter(mDataList, "mDataList");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.a = mDataList;
        this.b = callback;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i != 1) {
            if (i != 2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("viewType{");
                sb.append(i);
                sb.append("}not supported");
                ALogger.e("FrequentChatListAdapter", StringBuilderCache.release(sb));
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d423b, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                return new C1363205Fb(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d41f5, parent, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
            return new C1363305Fc(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d423b, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
        return new C1363205Fb(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        C1363505Fe c1363505Fe = this.a.get(i);
        if (holder instanceof C1363205Fb) {
            final C1363205Fb c1363205Fb = (C1363205Fb) holder;
            c1363205Fb.a.setText(c1363505Fe.LIZ);
            FrequentChatShowMode frequentChatShowModeLJIILIIL = this.b.LJIILIIL();
            int[] iArr = C1363605Ff.LIZ;
            int i2 = iArr[frequentChatShowModeLJIILIIL.ordinal()];
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 == 3) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1363205Fb.d, null);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1363205Fb.c, null);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1363205Fb.a, null);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(c1363205Fb.e, new View.OnLongClickListener() { // from class: X.05FY
                            @Override // android.view.View.OnLongClickListener
                            public final boolean onLongClick(View view) {
                                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                    return LIZ(this, view);
                                }
                                OperateMonitor.onLongClick(view, C05FY.class.getName());
                                return LIZ(this, view);
                            }

                            public static boolean LIZ(C05FY c05fy, View view) {
                                String simpleName;
                                try {
                                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                        String strLIZ = v2.LIZ();
                                        StringBuilder sb = new StringBuilder();
                                        sb.append(System.currentTimeMillis());
                                        sb.append(",3,");
                                        sb.append(c05fy.toString());
                                        sb.append(',');
                                        if (view == null) {
                                            simpleName = null;
                                        } else {
                                            simpleName = view.getClass().getSimpleName();
                                        }
                                        sb.append(simpleName);
                                        sb.append(',');
                                        sb.append(strLIZ);
                                        C0XNL.LIZJ.LIZ(sb.toString());
                                    }
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.a.li.int.com4.fre16.pre.FrequentChatListAdapter$setChatBtnsAction$1$4", "com_bytedance_android_livesdk_interactivity_comment_frequentchat_presenter_FrequentChatListAdapter$setChatBtnsAction$1$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                                }
                                boolean z = true;
                                if (c05fy.a.getItemCount() <= 1) {
                                    z = false;
                                } else {
                                    c05fy.a.b.LJJJJ(c1363205Fb);
                                }
                                Boolean boolValueOf = Boolean.valueOf(z);
                                if (boolValueOf != null) {
                                    return boolValueOf.booleanValue();
                                }
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                            }
                        });
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1363205Fb.a, null);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(c1363205Fb.e, null);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1363205Fb.c, new ACListenerS16S0200000_2(this, c1363505Fe, 136));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1363205Fb.d, new ACListenerS16S0200000_2(this, c1363505Fe, 137));
                }
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1363205Fb.d, null);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1363205Fb.c, null);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(c1363205Fb.e, null);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1363205Fb.a, new ACListenerS16S0200000_2(this, c1363505Fe, 135));
            }
            int i3 = iArr[this.b.LJIILIIL().ordinal()];
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 == 3) {
                        UtilityKotlinExtentionsKt.LJIJI(c1363205Fb.d);
                        UtilityKotlinExtentionsKt.LJIJI(c1363205Fb.c);
                        UtilityKotlinExtentionsKt.LJIL(c1363205Fb.e);
                        return;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                UtilityKotlinExtentionsKt.LJIL(c1363205Fb.d);
                UtilityKotlinExtentionsKt.LJIL(c1363205Fb.c);
                UtilityKotlinExtentionsKt.LJIJI(c1363205Fb.e);
                return;
            }
            UtilityKotlinExtentionsKt.LJIJI(c1363205Fb.d);
            UtilityKotlinExtentionsKt.LJIJI(c1363205Fb.c);
            UtilityKotlinExtentionsKt.LJIJI(c1363205Fb.e);
            return;
        }
        if (!(holder instanceof C1363305Fc)) {
            return;
        }
        if (this.b.LJI()) {
            C1363305Fc c1363305Fc = (C1363305Fc) holder;
            c1363305Fc.a.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f08680f));
            c1363305Fc.b.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f061d5c));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS40S0100000_2(this, 728));
            return;
        }
        C1363305Fc c1363305Fc2 = (C1363305Fc) holder;
        c1363305Fc2.a.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f085f79));
        c1363305Fc2.b.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f061d68));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS40S0100000_2(this, 729));
    }
}
