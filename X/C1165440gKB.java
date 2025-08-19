package X;

import android.content.Context;
import android.text.SpannableString;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.SearchSugEntity;
import com.ss.android.ugc.aweme.discover.model.suggest.Word;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.mob.TrendingWordsShowMobEvent;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gKB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1165440gKB extends RecyclerView.ViewHolder implements InterfaceC1165450gKC, InterfaceC891270Yr4 {
    public static final int e = (int) C850710XIs.LIZIZ(100);
    public final TextView a;
    public final LinearLayout b;
    public final InterfaceC1164900gJJ c;
    public final Context d;

    public final void h2() {
        LinearLayout linearLayout = this.b;
        if (linearLayout != null) {
            C1165510gKI.LIZ(0, R.color.__res_0x7f060007, linearLayout);
        }
        TextView textView = this.a;
        if (textView != null) {
            C1165510gKI.LIZIZ(textView, 0, R.color.TextPrimary);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1165440gKB(View itemView, InterfaceC1164900gJJ interfaceC1164900gJJ) {
        FragmentActivity fragmentActivity;
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.c = interfaceC1164900gJJ;
        Context context = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.d = context;
        C0YN2.LJIIJ(itemView, e, true, true, true, true);
        this.a = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._280_res_0x7f0abd90);
        this.b = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.dpj);
        Context context2 = itemView.getContext();
        if (context2 instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) context2;
        } else {
            fragmentActivity = null;
        }
        C891590Yra c891590YraLIZ = C891280Yr5.LIZ(fragmentActivity);
        if (c891590YraLIZ != null) {
            c891590YraLIZ.a.add(new WeakReference<>(this));
            h2();
        }
    }

    @Override // X.InterfaceC1165450gKC
    public final void LLZLLLL(final SearchSugEntity searchSugEntity, final String str, final String str2, final String str3, final int i) {
        String searchEnterFrom;
        String id;
        if (searchSugEntity == null) {
            return;
        }
        SpannableString spannableStringLJ = C1345890l1E.LJ(0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.d, R.color.__res_0x7f061af1), searchSugEntity.LIZ(), searchSugEntity.LIZLLL());
        TextView textView = this.a;
        if (textView != null) {
            textView.setText(spannableStringLJ);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, new View.OnClickListener() { // from class: X.06Ui
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC1657706Ui.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC1657706Ui viewOnClickListenerC1657706Ui, View view) {
                String simpleName;
                InterfaceC1164900gJJ interfaceC1164900gJJ = viewOnClickListenerC1657706Ui.a.c;
                if (interfaceC1164900gJJ != null) {
                    interfaceC1164900gJJ.jQ(searchSugEntity, str, str2, str3, i);
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1657706Ui.toString());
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
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.d.com5.hol.guesssug.SearchGuessSugViewHolder$bind$1", "com_ss_android_ugc_aweme_discover_commodity_holder_guesssug_SearchGuessSugViewHolder$bind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        if (!searchSugEntity.LJIIIIZZ()) {
            searchSugEntity.LJIIL(true);
            TrendingWordsShowMobEvent trendingWordsShowMobEvent = new TrendingWordsShowMobEvent();
            trendingWordsShowMobEvent.LLIIL("sug");
            trendingWordsShowMobEvent.LLF("recom_sug");
            InterfaceC1164900gJJ interfaceC1164900gJJ = this.c;
            String strJK = null;
            if (interfaceC1164900gJJ != null) {
                searchEnterFrom = interfaceC1164900gJJ.getSearchEnterFrom();
            } else {
                searchEnterFrom = null;
            }
            trendingWordsShowMobEvent.LJZI(searchEnterFrom);
            Word wordLJI = searchSugEntity.LJI();
            if (wordLJI != null) {
                id = wordLJI.getId();
            } else {
                id = null;
            }
            trendingWordsShowMobEvent.LJJIJIL(id);
            trendingWordsShowMobEvent.LJJLIIIJ(str);
            trendingWordsShowMobEvent.LJLLLLLL(str2);
            InterfaceC1164900gJJ interfaceC1164900gJJ2 = this.c;
            if (interfaceC1164900gJJ2 != null) {
                strJK = interfaceC1164900gJJ2.JK();
            }
            trendingWordsShowMobEvent.LJZ(strJK);
            trendingWordsShowMobEvent.LLIIIZ(searchSugEntity.LIZ());
            trendingWordsShowMobEvent.LLIIJLIL(Integer.valueOf(i));
            trendingWordsShowMobEvent.LJLJLJ();
            trendingWordsShowMobEvent.post();
        }
    }
}
