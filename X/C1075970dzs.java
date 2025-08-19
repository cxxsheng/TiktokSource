package X;

import X.C0XNL;
import X.C1075980dzt;
import X.C1201010hFY;
import X.C792870Uwk;
import X.InterfaceC1075960dzr;
import X.InterfaceC1659530tB6;
import android.content.Context;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.dux.toast.PopupToast;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.feed.detail_page_panel.quick.presenter.aiparse.DPPAIParseChapterPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.aweme.ChapterInfo;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS378S0000000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0dzs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1075970dzs extends RecyclerView.Adapter<C1075980dzt> {
    public final List<ChapterInfo> a = new ArrayList();
    public final /* synthetic */ DPPAIParseChapterPresenter b;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.a).size();
    }

    public C1075970dzs(DPPAIParseChapterPresenter dPPAIParseChapterPresenter) {
        this.b = dPPAIParseChapterPresenter;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d07ce, parent, false);
        DPPAIParseChapterPresenter dPPAIParseChapterPresenter = this.b;
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        final C1075980dzt c1075980dzt = new C1075980dzt(dPPAIParseChapterPresenter, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        final DPPAIParseChapterPresenter dPPAIParseChapterPresenter2 = this.b;
        c1075980dzt.f = dPPAIParseChapterPresenter2.LJJIZ().getAweme();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1075980dzt.itemView, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.feed.detail_page_panel.quick.presenter.aiparse.DPPAIParseChapterPresenter$ChapterAdapter$onCreateViewHolder$1$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, DPPAIParseChapterPresenter$ChapterAdapter$onCreateViewHolder$1$1.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(DPPAIParseChapterPresenter$ChapterAdapter$onCreateViewHolder$1$1 dPPAIParseChapterPresenter$ChapterAdapter$onCreateViewHolder$1$1, View view) {
                String simpleName;
                FeedPlayerContext feedPlayerContext;
                boolean z;
                Video video;
                Video video2;
                int i2;
                if (!NoDoubleClickUtils.isDoubleClick(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) && c1075980dzt.h != -1.0f) {
                    InterfaceC1659530tB6 interfaceC1659530tB6 = dPPAIParseChapterPresenter2.LJJIZ().mFeedContext;
                    if (interfaceC1659530tB6 != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null) {
                        C1075980dzt c1075980dzt2 = c1075980dzt;
                        DPPAIParseChapterPresenter dPPAIParseChapterPresenter3 = dPPAIParseChapterPresenter2;
                        ChapterInfo chapterInfo = c1075980dzt2.g;
                        if (chapterInfo != null) {
                            int i3 = chapterInfo.timestamp;
                            if (i3 >= 0 && (i2 = chapterInfo.endTime) > 0 && i2 >= i3) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (z) {
                                feedPlayerContext.seek(dPPAIParseChapterPresenter3.LJJIJLIJ(), c1075980dzt2.h);
                                Aweme awemeLJJIJLIJ = dPPAIParseChapterPresenter3.LJJIJLIJ();
                                if (awemeLJJIJLIJ != null && (video2 = awemeLJJIJLIJ.getVideo()) != null) {
                                    int duration = (((int) ((c1075980dzt2.h * video2.getDuration()) / 100)) / 1000) * 1000;
                                    InterfaceC1075960dzr interfaceC1075960dzr = dPPAIParseChapterPresenter3.s;
                                    if (interfaceC1075960dzr != null) {
                                        ((C1201010hFY) interfaceC1075960dzr).e.postValue(Integer.valueOf(duration));
                                    }
                                }
                            } else {
                                feedPlayerContext.seek(dPPAIParseChapterPresenter3.LJJIJLIJ(), c1075980dzt2.h);
                                Aweme awemeLJJIJLIJ2 = dPPAIParseChapterPresenter3.LJJIJLIJ();
                                if (awemeLJJIJLIJ2 != null && (video = awemeLJJIJLIJ2.getVideo()) != null) {
                                    int duration2 = (((int) ((c1075980dzt2.h * video.getDuration()) / 100)) / 1000) * 1000;
                                    InterfaceC1075960dzr interfaceC1075960dzr2 = dPPAIParseChapterPresenter3.s;
                                    if (interfaceC1075960dzr2 != null) {
                                        ((C1201010hFY) interfaceC1075960dzr2).e.postValue(Integer.valueOf(duration2));
                                    }
                                }
                            }
                        }
                    }
                    DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
                    Context context = c1075980dzt.itemView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append((Object) c1075980dzt.itemView.getContext().getResources().getText(R.string.__res_0x7f111c79));
                    sb.append(C792870Uwk.LIZ.LIZ(C792870Uwk.LIZJ((int) c1075980dzt.i), false));
                    PopupToast popupToastLIZLLL = duxToastV2.LIZLLL(context, StringBuilderCache.release(sb), true, AFLambdaS378S0000000_20.get$arr$(126));
                    if (popupToastLIZLLL != null) {
                        popupToastLIZLLL.makeShow(3000, 48);
                    }
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(System.currentTimeMillis());
                        sb2.append(",2,");
                        sb2.append(dPPAIParseChapterPresenter$ChapterAdapter$onCreateViewHolder$1$1.toString());
                        sb2.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb2.append(simpleName);
                        sb2.append(',');
                        sb2.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb2.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.det4.q.pre.aiparse.DPPAIParseChapterPresenter$ChapterAdapter$onCreateViewHolder$1$1", "com_ss_android_ugc_aweme_feed_detail_page_panel_quick_presenter_aiparse_DPPAIParseChapterPresenter$ChapterAdapter$onCreateViewHolder$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        return c1075980dzt;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        Video video;
        int duration;
        int i2;
        C1075980dzt holder = (C1075980dzt) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        ChapterInfo chapterInfo = (ChapterInfo) ((ArrayList) this.a).get(i);
        int itemCount = getItemCount();
        holder.getClass();
        Intrinsics.checkNotNullParameter(chapterInfo, "chapterInfo");
        holder.g = chapterInfo;
        if (i == itemCount - 1) {
            IMExtKt.LJIIL(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), holder.itemView);
        } else {
            IMExtKt.LJIIL(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), holder.itemView);
        }
        holder.b.setText(C792870Uwk.LIZ.LIZ(C792870Uwk.LIZJ(chapterInfo.timestamp), false));
        StringBuilder sb = StringBuilderCache.get();
        sb.append(i + 1);
        sb.append('.');
        String strRelease = StringBuilderCache.release(sb);
        String str = chapterInfo.desc;
        String str2 = chapterInfo.detail;
        if (str != null && str.length() != 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append(StringsKt__StringsJVMKt.replace$default(str, "\n", " ", false, 4, (Object) null));
            strRelease = StringBuilderCache.release(sb2);
        } else if (str2 != null && str2.length() != 0) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(strRelease);
            sb3.append(StringsKt__StringsJVMKt.replace$default(str2, "\n", " ", false, 4, (Object) null));
            strRelease = StringBuilderCache.release(sb3);
        }
        holder.c.setText(strRelease);
        if (holder.j.v == i) {
            holder.d.setVisibility(0);
            DuxTextView duxTextView = holder.c;
            duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxTextView.getContext(), R.color.TextPrimary));
            holder.b.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(holder.c.getContext(), R.color.TextPrimary));
            if (!holder.e) {
                holder.d.playAnimation();
                holder.d.setRepeatCount(-1);
                holder.e = true;
            }
        } else {
            DuxTextView duxTextView2 = holder.c;
            duxTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxTextView2.getContext(), R.color.TextSecondary));
            holder.b.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(holder.c.getContext(), R.color.TextSecondary));
            holder.d.setVisibility(8);
            if (holder.e) {
                holder.d.cancelAnimation();
                holder.d.setProgress(0.0f);
                holder.e = false;
            }
        }
        holder.h = -1.0f;
        Aweme aweme = holder.f;
        if (aweme != null && (video = aweme.getVideo()) != null && (duration = video.getDuration()) > 0 && (i2 = chapterInfo.timestamp) < duration) {
            holder.h = ((i2 + holder.a) * 100.0f) / duration;
            holder.i = i2;
        }
    }
}
