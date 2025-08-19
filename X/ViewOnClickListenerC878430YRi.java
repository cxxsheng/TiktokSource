package X;

import android.content.res.Resources;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.model.MusicTag;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.mob.SearchResultClickMobEvent;
import com.ss.android.ugc.aweme.search.view.SearchImageView;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YRi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class ViewOnClickListenerC878430YRi extends AbsSearchViewHolder implements C0Z2E, View.OnClickListener, InterfaceC878500YRp {
    public static final /* synthetic */ int u = 0;
    public final C0YR9 h;
    public final SearchImageView i;
    public final ImageView j;
    public final TextView k;
    public final TextView l;

    /* renamed from: m, reason: collision with root package name */
    public final TextView f2596m;
    public final TextView n;
    public final TextView o;
    public final RecyclerView p;
    public Music q;
    public String r;
    public final ViewOnClickListenerC878510YRq s;

    /* renamed from: t, reason: collision with root package name */
    public String f2597t;

    @Override // X.C0Z2E
    public final void LJJLIIIJJIZ(int i, int i2, int i3) {
    }

    @Override // com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder
    public final View getView() {
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        return itemView;
    }

    @Override // X.InterfaceC878500YRp
    public final void K(int i) {
        if (i != 0) {
            if (i == 1) {
                u2("click_pause_music");
                return;
            }
            return;
        }
        u2("click_play_music");
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            t2(this, view);
        } else {
            OperateMonitor.onClick(view, ViewOnClickListenerC878430YRi.class.getName());
            t2(this, view);
        }
    }

    public final void u2(String str) {
        int iLLLIILIL;
        String mid;
        String str2 = LJJJIL().LJIIL;
        String str3 = LJJJIL().LJIILJJIL;
        String str4 = LJJJIL().LJII;
        String str5 = LJJJIL().LJIILLIIL;
        String str6 = LJJJIL().LJFF;
        int i = LJJJIL().LJIIZILJ;
        C0YR9 c0yr9 = this.h;
        if (c0yr9 == null || (iLLLIILIL = c0yr9.LLLIILIL()) < 0) {
            iLLLIILIL = 0;
        }
        SearchResultClickMobEvent searchResultClickMobEventLIZIZ = C862750XmA.LIZIZ(LJJJIL());
        searchResultClickMobEventLIZIZ.LJJIJIIJI(str4);
        searchResultClickMobEventLIZIZ.LJJLIIIJ(str3);
        searchResultClickMobEventLIZIZ.LJJLIIIJL(str5);
        searchResultClickMobEventLIZIZ.LJJLL(str2);
        searchResultClickMobEventLIZIZ.LJJZ(str6);
        searchResultClickMobEventLIZIZ.LJLLI("0");
        searchResultClickMobEventLIZIZ.LJZ("music");
        searchResultClickMobEventLIZIZ.LJJLIIJ(Integer.valueOf(i));
        Music music = this.q;
        List<MusicTag> musicTags = null;
        if (music != null) {
            mid = music.getMid();
        } else {
            mid = null;
        }
        searchResultClickMobEventLIZIZ.LJLI(mid);
        Music music2 = this.q;
        if (music2 != null) {
            musicTags = music2.getMusicTags();
        }
        searchResultClickMobEventLIZIZ.LJLLL(GsonUtil.toJson(musicTags));
        searchResultClickMobEventLIZIZ.LJJI("button_type", str);
        searchResultClickMobEventLIZIZ.LJJI("item_rank", String.valueOf(Integer.valueOf(getAdapterPosition())));
        searchResultClickMobEventLIZIZ.LJJI("music_num", String.valueOf(Integer.valueOf(iLLLIILIL)));
        Intrinsics.checkNotNull(searchResultClickMobEventLIZIZ, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseSearchResultMobEvent");
        searchResultClickMobEventLIZIZ.post();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewOnClickListenerC878430YRi(View itemView, C0YR9 c0yr9) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.h = c0yr9;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.nbh);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.iv_avatar);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        SearchImageView searchImageView = (SearchImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.i = searchImageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.m_5_res_0x7f0a597e);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.j = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2qi_res_0x7f0abaa6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.k = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2p3_res_0x7f0aba93);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.l = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._175_res_0x7f0ab71c);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.f2596m = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._3im_res_0x7f0abfb3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        this.n = textView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2ng_res_0x7f0aba2b);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.o = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.rut);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        this.p = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        this.f2597t = "";
        ViewOnClickListenerC878510YRq viewOnClickListenerC878510YRq = new ViewOnClickListenerC878510YRq((ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, i2(), c0yr9, this);
        viewOnClickListenerC878510YRq.e.Yk1(viewOnClickListenerC878510YRq.b, viewOnClickListenerC878510YRq);
        this.s = viewOnClickListenerC878510YRq;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, this);
        searchImageView.setDrawOutline(true);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x010b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void s2(java.lang.String r9, com.ss.android.ugc.aweme.music.model.Music r10) {
        /*
            Method dump skipped, instructions count: 347
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.ViewOnClickListenerC878430YRi.s2(java.lang.String, com.ss.android.ugc.aweme.music.model.Music):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0173  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void t2(X.ViewOnClickListenerC878430YRi r14, android.view.View r15) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 582
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.ViewOnClickListenerC878430YRi.t2(X.0YRi, android.view.View):void");
    }
}
