package X;

import Y.ACListenerS29S1100000_2;
import Y.ACListenerS35S0200000_22;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.Appointment;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter;
import com.ss.android.ugc.aweme.xtab.skylight.LiveAnnouncementXtabViewHolder;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aTG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C940430aTG extends RecyclerViewWithFooterAdapter implements C1ER7 {
    public boolean d;
    public final String a = "homepage_xlive";
    public final String b = "card_cover";
    public final ArrayList<FeedItem> c = new ArrayList<>();
    public final Lazy e = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(1038));

    @Override // X.C1ER7
    public final void LJIILIIL() {
    }

    @Override // X.C1ER7
    public final boolean LJLLLL(List<? extends FeedItem> list) {
        return true;
    }

    @Override // X.C1ER7
    public final void LLII() {
        this.d = false;
    }

    @Override // X.C1ER7
    public final void LLJIJIL() {
    }

    @Override // X.C1ER7
    public final void onPageRefresh() {
    }

    @Override // X.C1ER7
    public final void LLLFFI() {
        notifyDataSetChanged();
    }

    @Override // X.C1ER7
    public final void LJIJJLI() {
        if (this.d) {
            notifyDataSetChanged();
        }
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemCount() {
        return this.c.size();
    }

    @Override // X.C1ER7
    public final void onSkyLightShow() {
        this.d = true;
        notifyDataSetChanged();
    }

    public C940430aTG() {
        setShowFooter(false);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindFooterViewHolder(RecyclerView.ViewHolder viewHolder) {
        if (!(viewHolder instanceof C1433405cX)) {
            return;
        }
        Object feedItem = this.e.getValue();
        viewHolder.getClass();
        Intrinsics.checkNotNullParameter(feedItem, "feedItem");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(RecyclerView.ViewHolder holder) {
        AbstractViewOnAttachStateChangeListenerC940390aTC abstractViewOnAttachStateChangeListenerC940390aTC;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if ((holder instanceof AbstractViewOnAttachStateChangeListenerC940390aTC) && (abstractViewOnAttachStateChangeListenerC940390aTC = (AbstractViewOnAttachStateChangeListenerC940390aTC) holder) != null) {
            abstractViewOnAttachStateChangeListenerC940390aTC.onViewRecycled();
        }
    }

    public final FeedItem LLLLIL(int i) {
        if (i != this.c.size() && getItemViewType(i) != Integer.MIN_VALUE) {
            if (i >= 0 && i < this.c.size()) {
                return this.c.get(i);
            }
            return null;
        }
        return (FeedItem) this.e.getValue();
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateFooterViewHolder(ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2297, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        final String str = this.a;
        final String str2 = this.b;
        return new AbstractViewOnAttachStateChangeListenerC940390aTC(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, str, str2) { // from class: X.05cX
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
            }

            @Override // X.AbstractViewOnAttachStateChangeListenerC940390aTC
            public final void h2(FeedItem feedItem) {
                Intrinsics.checkNotNullParameter(feedItem, "feedItem");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_centralized_page_show", (Map<String, String>) MapsKt__MapsKt.mapOf(TuplesKt.to("enter_from_merge", this.b), TuplesKt.to("enter_method", "card_cover_more"), TuplesKt.to("action_type", "click")), "com.ss.android.ugc.aweme.xtab.skylight.LiveXtabMoreFooterViewHolder", "com.ss.android.ugc.aweme.xtab.skylight.LiveXtabMoreFooterViewHolder", "firstDisplay", "(Lcom/bytedance/android/live/base/model/feed/FeedItem;)V", "0");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, str, str2);
                Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "mItemView");
                Intrinsics.checkNotNullParameter(str, "mEnterFromMerge");
                Intrinsics.checkNotNullParameter(str2, "mEnterMethod");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, new ACListenerS29S1100000_2(this, str, 42));
            }
        };
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0049  */
    @Override // X.C1ER7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJ(java.util.List<? extends com.bytedance.android.live.base.model.feed.FeedItem> r6) {
        /*
            r5 = this;
            java.util.ArrayList<com.bytedance.android.live.base.model.feed.FeedItem> r0 = r5.c
            r0.clear()
            if (r6 == 0) goto Lc
            java.util.ArrayList<com.bytedance.android.live.base.model.feed.FeedItem> r0 = r5.c
            r0.addAll(r6)
        Lc:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.xtab.LiveXtabMoreFooterUtils.LIZ
            java.util.ArrayList<com.bytedance.android.live.base.model.feed.FeedItem> r0 = r5.c
            int r4 = r0.size()
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.xtab.LiveXtabMoreFooterUtils.LIZ
            java.lang.Object r0 = r0.getValue()
            X.0aTI r0 = (X.C940450aTI) r0
            boolean r0 = r0.LIZ()
            if (r0 == 0) goto L49
            android.app.Application r0 = X.C442650HHg.LIZ()
            int r3 = X.C913390Zle.LIZIZ(r0)
            int r2 = com.ss.android.ugc.aweme.xtab.LiveXtabMoreFooterUtils.LIZIZ
            r0 = 86
            int r1 = X.C915890Zpg.LIZIZ(r0)
            int r1 = r1 * r4
            int r1 = r1 + r2
            boolean r0 = X.C0ZUU.LIZ()
            if (r0 == 0) goto L3c
            int r2 = com.ss.android.ugc.aweme.xtab.LiveXtabMoreFooterUtils.LIZJ
        L3c:
            r0 = 1
            int r4 = r4 - r0
            int r2 = r2 * r4
            int r1 = r1 + r2
            if (r1 < r3) goto L49
        L42:
            r5.setShowFooter(r0)
            r5.notifyDataSetChanged()
            return
        L49:
            r0 = 0
            goto L42
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C940430aTG.LJJJJ(java.util.List):void");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final long getItemId(int i) {
        if (getItemViewType(i) == Integer.MIN_VALUE) {
            return -2147483648L;
        }
        if (this.c.get(i).getRoom() != null) {
            return this.c.get(i).getRoom().getRoomId();
        }
        if (this.c.get(i).appointment != null) {
            return this.c.get(i).appointment.appointmentId;
        }
        return 0L;
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2296, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new LiveAnnouncementXtabViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.a, this.b, this.c);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) throws NumberFormatException {
        String str;
        String str2;
        String str3;
        String str4;
        if (!(viewHolder instanceof LiveAnnouncementXtabViewHolder)) {
            return;
        }
        FeedItem feedItem = this.c.get(i);
        LiveAnnouncementXtabViewHolder liveAnnouncementXtabViewHolder = (LiveAnnouncementXtabViewHolder) viewHolder;
        Intrinsics.checkNotNull(feedItem);
        liveAnnouncementXtabViewHolder.getClass();
        Intrinsics.checkNotNullParameter(feedItem, "feedItem");
        CompositeDisposable compositeDisposable = liveAnnouncementXtabViewHolder.i.LIZLLL;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
        Appointment appointment = feedItem.appointment;
        String str5 = null;
        if (appointment != null) {
            str = appointment.coverImgUrl;
        } else {
            str = null;
        }
        if (!TextUtils.isEmpty(str)) {
            FrescoHelper.bindImage(liveAnnouncementXtabViewHolder.e, str);
        } else {
            liveAnnouncementXtabViewHolder.e.setImageResource(R.drawable.__res_0x7f0843cb);
        }
        Appointment appointment2 = feedItem.appointment;
        if (appointment2 != null) {
            str2 = appointment2.title;
        } else {
            str2 = null;
        }
        String strRelease = "";
        if (!TextUtils.isEmpty(str2)) {
            liveAnnouncementXtabViewHolder.g.setText(str2);
        } else {
            liveAnnouncementXtabViewHolder.g.setText("");
        }
        if (feedItem.getRoom() != null) {
            boolean zS2 = LiveAnnouncementXtabViewHolder.s2(feedItem);
            int i2 = R.drawable.__res_0x7f084310;
            if (zS2) {
                TextView textView = liveAnnouncementXtabViewHolder.f;
                if (LiveAnnouncementXtabViewHolder.r2(feedItem)) {
                    str4 = "付费首播";
                } else {
                    str4 = "付费直播";
                }
                textView.setText(str4);
                if (!LiveAnnouncementXtabViewHolder.r2(feedItem)) {
                    i2 = R.drawable.__res_0x7f084311;
                }
                liveAnnouncementXtabViewHolder.f.setBackgroundResource(i2);
            } else if (LiveAnnouncementXtabViewHolder.r2(feedItem)) {
                liveAnnouncementXtabViewHolder.f.setText("首播中");
                liveAnnouncementXtabViewHolder.f.setBackgroundResource(R.drawable.__res_0x7f084310);
            } else {
                liveAnnouncementXtabViewHolder.f.setText("直播中");
                liveAnnouncementXtabViewHolder.f.setBackgroundResource(R.drawable.__res_0x7f084311);
            }
            liveAnnouncementXtabViewHolder.f.setVisibility(0);
        } else {
            Appointment appointment3 = feedItem.appointment;
            if (appointment3 != null) {
                str5 = appointment3.dueStartTime;
            }
            if (!TextUtils.isEmpty(str5)) {
                try {
                    Appointment appointment4 = feedItem.appointment;
                    if (appointment4 != null && (str3 = appointment4.dueStartTime) != null) {
                        long j = Long.parseLong(str3);
                        if (j > 0) {
                            long j2 = j * 1000;
                            TextView textView2 = liveAnnouncementXtabViewHolder.f;
                            StringBuilder sb = new StringBuilder();
                            Long lValueOf = Long.valueOf(j2);
                            if (lValueOf != null) {
                                GregorianCalendar gregorianCalendar = new GregorianCalendar();
                                gregorianCalendar.setTimeInMillis(lValueOf.longValue());
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                new GregorianCalendar().setTimeInMillis(jCurrentTimeMillis);
                                long jLongValue = lValueOf.longValue();
                                GregorianCalendar gregorianCalendar2 = new GregorianCalendar();
                                gregorianCalendar2.setTimeInMillis(jCurrentTimeMillis);
                                GregorianCalendar gregorianCalendar3 = new GregorianCalendar();
                                gregorianCalendar3.setTimeInMillis(jLongValue);
                                GregorianCalendar gregorianCalendar4 = new GregorianCalendar();
                                gregorianCalendar4.set(gregorianCalendar2.get(1), gregorianCalendar2.get(2), gregorianCalendar2.get(5));
                                GregorianCalendar gregorianCalendar5 = new GregorianCalendar();
                                gregorianCalendar5.set(gregorianCalendar3.get(1), gregorianCalendar3.get(2), gregorianCalendar3.get(5));
                                long timeInMillis = (gregorianCalendar5.getTimeInMillis() - gregorianCalendar4.getTimeInMillis()) / 86400000;
                                if (timeInMillis == 0) {
                                    strRelease = "今日";
                                } else if (timeInMillis == 1) {
                                    strRelease = "明日";
                                } else {
                                    GregorianCalendar gregorianCalendar6 = new GregorianCalendar();
                                    gregorianCalendar6.setTimeInMillis(lValueOf.longValue());
                                    GregorianCalendar gregorianCalendar7 = new GregorianCalendar();
                                    gregorianCalendar7.setTimeInMillis(System.currentTimeMillis());
                                    if (gregorianCalendar6.get(3) == gregorianCalendar7.get(3)) {
                                        lValueOf.longValue();
                                        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"本周日", "本周一", "本周二", "本周三", "本周四", "本周五", "本周六"});
                                        new GregorianCalendar().setTimeInMillis(lValueOf.longValue());
                                        Object obj = listListOf.get(r4.get(7) - 1);
                                        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                                        strRelease = (String) obj;
                                    } else {
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append(gregorianCalendar.get(2) + 1);
                                        sb2.append('-');
                                        sb2.append(gregorianCalendar.get(5));
                                        strRelease = StringBuilderCache.release(sb2);
                                    }
                                }
                            }
                            sb.append(strRelease);
                            sb.append(' ');
                            sb.append(C2527809of.LIZ(Long.valueOf(j2)));
                            textView2.setText(sb.toString());
                            liveAnnouncementXtabViewHolder.f.setBackgroundResource(R.drawable.__res_0x7f084314);
                            liveAnnouncementXtabViewHolder.f.setVisibility(0);
                        }
                    }
                } catch (NumberFormatException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xt.sky.liv233", "bitag", "java/lang/NumberFormatException", ProfileManager.VERSION);
                }
            } else {
                liveAnnouncementXtabViewHolder.f.setVisibility(8);
            }
        }
        liveAnnouncementXtabViewHolder.p2(feedItem);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(liveAnnouncementXtabViewHolder.itemView, new ACListenerS35S0200000_22(liveAnnouncementXtabViewHolder, feedItem, 41));
        liveAnnouncementXtabViewHolder.u2(feedItem);
        liveAnnouncementXtabViewHolder.j = feedItem;
    }
}
