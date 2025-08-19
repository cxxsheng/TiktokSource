package X;

import X.C0XNL;
import X.C0Z1B;
import X.C1164320gIN;
import X.C1165010gJU;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.core.ISmartImageView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.DraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.discover.model.Position;
import com.ss.android.ugc.aweme.discover.model.SearchSugEntity;
import com.ss.android.ugc.aweme.discover.model.suggest.SugExtraInfo;
import com.ss.android.ugc.aweme.discover.model.suggest.Word;
import com.ss.android.ugc.aweme.discover.widget.SugCompletionView;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.mob.SugArrowClickMobEvent;
import com.ss.android.ugc.aweme.search.mob.TrendingWordsClickMobEvent;
import com.ss.android.ugc.aweme.search.mob.TrendingWordsShowMobEvent;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.List;
import kotlin.jvm.internal.ALambdaS499S0200000_26;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0gJU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public class C1165010gJU extends RecyclerView.ViewHolder implements InterfaceC1165160gJj {
    public static final /* synthetic */ int f = 0;
    public final InterfaceC1164900gJJ a;
    public SearchSugEntity b;
    public int c;
    public String d;
    public final Context e;

    public boolean h2() {
        return !C0Z8X.LIZ(this.itemView.getContext());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1165010gJU(final View itemView, InterfaceC1164900gJJ interfaceC1164900gJJ, C1163790gHW c1163790gHW) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = interfaceC1164900gJJ;
        this.d = "";
        ((SugCompletionView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.nm3)).setKeyboardDismissHandler(c1163790gHW);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.nm3), new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.discover.adapter.sug.SearchRichSugUserViewHolder$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, SearchRichSugUserViewHolder$1.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(SearchRichSugUserViewHolder$1 searchRichSugUserViewHolder$1, View view) {
                String id;
                FragmentActivity fragmentActivity;
                C1165010gJU c1165010gJU = searchRichSugUserViewHolder$1.a;
                SearchSugEntity searchSugEntity = c1165010gJU.b;
                String simpleName = null;
                if (searchSugEntity != null) {
                    Context context = itemView.getContext();
                    if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
                        C0Z1B.LIZIZ(fragmentActivity, new ALambdaS499S0200000_26(searchSugEntity, fragmentActivity, 9));
                    }
                    EventBusWrapper.post(new C1164320gIN(searchSugEntity.LIZ()));
                    int i = c1165010gJU.c;
                    SugArrowClickMobEvent sugArrowClickMobEvent = new SugArrowClickMobEvent();
                    Word wordLJI = searchSugEntity.LJI();
                    if (wordLJI != null) {
                        id = wordLJI.getId();
                    } else {
                        id = null;
                    }
                    sugArrowClickMobEvent.LJJIJIL(id);
                    sugArrowClickMobEvent.LLIIL("sug");
                    sugArrowClickMobEvent.LLIIJLIL(Integer.valueOf(i));
                    sugArrowClickMobEvent.LLIIIZ(searchSugEntity.LIZ());
                    sugArrowClickMobEvent.LLF("enrich_sug");
                    sugArrowClickMobEvent.appendExtraParams(searchSugEntity.LIZIZ());
                    sugArrowClickMobEvent.post();
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(searchRichSugUserViewHolder$1.toString());
                        sb.append(',');
                        if (view != null) {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ada.sug1.SearchRichSugUserViewHolder$1", "com_ss_android_ugc_aweme_discover_adapter_sug_SearchRichSugUserViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(itemView, new AbstractC1070060dqL() { // from class: X.0gJ7
            @Override // X.AbstractC1070060dqL
            public final void LIZLLL(MotionEvent motionEvent, View view) {
                C1165010gJU c1165010gJU;
                SearchSugEntity searchSugEntity;
                String id;
                if (!NoDoubleClickUtils.isDoubleClick(view) && view != null && ViewCompat.isAttachedToWindow(view) && (searchSugEntity = (c1165010gJU = this.b).b) != null) {
                    InterfaceC1164900gJJ interfaceC1164900gJJ2 = c1165010gJU.a;
                    if (interfaceC1164900gJJ2 != null) {
                        String str = c1165010gJU.d;
                        int i = c1165010gJU.c;
                        Long realClickTime = this.a;
                        Intrinsics.checkNotNullExpressionValue(realClickTime, "realClickTime");
                        interfaceC1164900gJJ2.Tp(searchSugEntity, str, i, null, realClickTime.longValue(), null);
                    }
                    int i2 = c1165010gJU.c;
                    TrendingWordsClickMobEvent trendingWordsClickMobEvent = new TrendingWordsClickMobEvent();
                    Word wordLJI = searchSugEntity.LJI();
                    if (wordLJI != null) {
                        id = wordLJI.getId();
                    } else {
                        id = null;
                    }
                    trendingWordsClickMobEvent.LJJIJIL(id);
                    trendingWordsClickMobEvent.LLIIL("sug");
                    trendingWordsClickMobEvent.LLIIIZ(searchSugEntity.LIZ());
                    trendingWordsClickMobEvent.LLIIJLIL(Integer.valueOf(i2));
                    trendingWordsClickMobEvent.LLF("enrich_sug");
                    trendingWordsClickMobEvent.appendExtraParams(searchSugEntity.LIZIZ());
                    TrendingWordsClickMobEvent trendingWordsClickMobEvent2 = trendingWordsClickMobEvent;
                    trendingWordsClickMobEvent2.LJLJLJ();
                    trendingWordsClickMobEvent2.LJ("session_id", C1166270gLW.LIZ(), InterfaceC1992507kW.LIZ);
                    trendingWordsClickMobEvent2.post();
                }
            }
        });
        Context context = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.e = context;
        if (context instanceof FragmentActivity) {
            C1168140gOX.LJIJJLI((FragmentActivity) context);
        }
        if (C1168140gOX.LJIIJ(context)) {
            Context context2 = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            Drawable drawableLIZIZ = C1166390gLi.LIZIZ(R.drawable.__res_0x7f082d8c, 0, context2);
            if (drawableLIZIZ != null) {
                ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.kbl)).setImageDrawable(drawableLIZIZ);
            }
            Context context3 = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            Drawable drawableLIZIZ2 = C1166390gLi.LIZIZ(R.drawable.__res_0x7f082adf, 0, context3);
            if (drawableLIZIZ2 != null) {
                ((AppCompatImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.nm3)).setImageDrawable(drawableLIZIZ2);
            }
        }
    }

    @Override // X.InterfaceC1165160gJj
    public final void LLFZ(final int i, final SearchSugEntity searchSugEntity, String str, String str2) {
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        String richSugNickname;
        String richSugAvatarUri;
        if (searchSugEntity != null && searchSugEntity.LJ() != null) {
            this.b = searchSugEntity;
            this.c = i;
            String str3 = "";
            if (str == null) {
                str = "";
            }
            this.d = str;
            String strLIZ = searchSugEntity.LIZ();
            List<Position> listLIZLLL = searchSugEntity.LIZLLL();
            if (h2()) {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.e, R.color.__res_0x7f061af1);
            } else {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.e, R.color.__res_0x7f061af0);
            }
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._3cg_res_0x7f0abebc)).setText(C1345890l1E.LJ(0, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, strLIZ, listLIZLLL));
            SugExtraInfo sugExtraInfoLJ = searchSugEntity.LJ();
            if (sugExtraInfoLJ != null) {
                richSugNickname = sugExtraInfoLJ.getRichSugNickname();
            } else {
                richSugNickname = null;
            }
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.w0m)).setText(richSugNickname);
            SugExtraInfo sugExtraInfoLJ2 = searchSugEntity.LJ();
            if (sugExtraInfoLJ2 != null && (richSugAvatarUri = sugExtraInfoLJ2.getRichSugAvatarUri()) != null && richSugAvatarUri.length() != 0) {
                String richSugAvatarUri2 = sugExtraInfoLJ2.getRichSugAvatarUri();
                if (richSugAvatarUri2 != null) {
                    str3 = richSugAvatarUri2;
                }
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(str3);
                lightenImageRequestBuilderLoad.into((ISmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.iv_avatar));
                lightenImageRequestBuilderLoad.callerId("SearchRichSugViewHolder");
                lightenImageRequestBuilderLoad.display();
                int richSugUserType = sugExtraInfoLJ2.getRichSugUserType();
                if (richSugUserType != -1) {
                    if (richSugUserType != 0) {
                        if (richSugUserType == 1) {
                            ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.ml7)).setVisibility(0);
                            ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.ml7)).setImageResource(R.drawable.__res_0x7f0831db);
                        }
                    } else {
                        ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.ml7)).setVisibility(0);
                        ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.ml7)).setImageResource(R.drawable.__res_0x7f0831de);
                    }
                } else {
                    ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.ml7)).setVisibility(8);
                }
            } else {
                ((DraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.iv_avatar)).setController(null);
                ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.ml7)).setVisibility(8);
            }
            TimonTransmit.android_view_View_post(this.itemView, new Runnable() { // from class: X.0gIo
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String id;
                    int i2 = i;
                    SearchSugEntity searchSugEntity2 = searchSugEntity;
                    if (searchSugEntity2 != null && !searchSugEntity2.LJIIIIZZ()) {
                        searchSugEntity2.LJIIL(true);
                        TrendingWordsShowMobEvent trendingWordsShowMobEvent = new TrendingWordsShowMobEvent();
                        Word wordLJI = searchSugEntity2.LJI();
                        if (wordLJI != null) {
                            id = wordLJI.getId();
                        } else {
                            id = null;
                        }
                        trendingWordsShowMobEvent.LJJIJIL(id);
                        trendingWordsShowMobEvent.LLIIL("sug");
                        trendingWordsShowMobEvent.LLIIIZ(searchSugEntity2.LIZ());
                        trendingWordsShowMobEvent.LLIIJLIL(Integer.valueOf(i2));
                        trendingWordsShowMobEvent.LLF("enrich_sug");
                        trendingWordsShowMobEvent.appendExtraParams(searchSugEntity2.LIZIZ());
                        TrendingWordsShowMobEvent trendingWordsShowMobEvent2 = trendingWordsShowMobEvent;
                        trendingWordsShowMobEvent2.LJLJLJ();
                        trendingWordsShowMobEvent2.LJ("session_id", C1166270gLW.LIZ(), InterfaceC1992507kW.LIZ);
                        trendingWordsShowMobEvent2.post();
                    }
                }
            });
        }
    }
}
