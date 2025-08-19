package Y;

import X.C0WQW;
import X.C0XNL;
import X.C1695730u7U;
import X.C19607911go;
import X.C826930WPg;
import X.C836260WkX;
import X.C836270WkY;
import X.C850490XHw;
import X.C850500XHx;
import X.C850510XHy;
import X.InterfaceC827340WQv;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.format.model.SingleSong;
import com.bytedance.android.gamecp.business.EvaluationVideo;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.feed.component.PoiRateEntryScoreIconView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.ml.video.panel.viewholder.FrameViewHolder;
import com.ss.android.ugc.aweme.ml.video.panel.viewholder.SeqViewHolder;
import com.ss.android.ugc.aweme.ml.video.panel.viewmodel.FrameViewModel;
import com.ss.android.ugc.aweme.ml.video.panel.viewmodel.SeqViewModel;
import com.ss.android.ugc.aweme.poi.model.PoiTagRateGradeStruct;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import defpackage.v2;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public class ACListenerS6S0301000_20 implements View.OnClickListener {
    public final int $t;
    public int i3;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
            case 2:
                onClick$2(this, view);
                break;
            case 3:
                onClick$3(this, view);
                break;
            case 4:
                onClick$4(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS6S0301000_20 aCListenerS6S0301000_20, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS6S0301000_20, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS6S0301000_20.class.getName());
            LIZ$0(aCListenerS6S0301000_20, view);
        }
    }

    public static final void onClick$1(ACListenerS6S0301000_20 aCListenerS6S0301000_20, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS6S0301000_20, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS6S0301000_20.class.getName());
            LIZ$1(aCListenerS6S0301000_20, view);
        }
    }

    public static final void onClick$2(ACListenerS6S0301000_20 aCListenerS6S0301000_20, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS6S0301000_20, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS6S0301000_20.class.getName());
            LIZ$2(aCListenerS6S0301000_20, view);
        }
    }

    public static final void onClick$3(ACListenerS6S0301000_20 aCListenerS6S0301000_20, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS6S0301000_20, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS6S0301000_20.class.getName());
            LIZ$3(aCListenerS6S0301000_20, view);
        }
    }

    public static final void onClick$4(ACListenerS6S0301000_20 aCListenerS6S0301000_20, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS6S0301000_20, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS6S0301000_20.class.getName());
            LIZ$4(aCListenerS6S0301000_20, view);
        }
    }

    public static void LIZ$0(ACListenerS6S0301000_20 aCListenerS6S0301000_20, View view) {
        String simpleName;
        aCListenerS6S0301000_20.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("adapterPosition:");
        sb.append(((C836270WkY) aCListenerS6S0301000_20.l0).getAdapterPosition());
        ALogger.d("FormatLiveMusicChooseDialog", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("curPosition:");
        sb2.append(aCListenerS6S0301000_20.i3);
        ALogger.d("FormatLiveMusicChooseDialog", StringBuilderCache.release(sb2));
        if (aCListenerS6S0301000_20.i3 != ((C836270WkY) aCListenerS6S0301000_20.l0).getAdapterPosition()) {
            ALogger.d("FormatLiveMusicChooseDialog", "############error错误###############");
        }
        C836260WkX c836260WkX = (C836260WkX) aCListenerS6S0301000_20.l1;
        if (c836260WkX.b == aCListenerS6S0301000_20.i3) {
            InterfaceC827340WQv interfaceC827340WQv = c836260WkX.c;
            if (interfaceC827340WQv != null) {
                interfaceC827340WQv.onStop();
            }
            ((C836260WkX) aCListenerS6S0301000_20.l1).b = -1;
        } else {
            InterfaceC827340WQv interfaceC827340WQv2 = c836260WkX.c;
            if (interfaceC827340WQv2 != null) {
                interfaceC827340WQv2.LIZLLL((SingleSong) aCListenerS6S0301000_20.l2);
            }
            ((C836260WkX) aCListenerS6S0301000_20.l1).b = aCListenerS6S0301000_20.i3;
        }
        ((C836260WkX) aCListenerS6S0301000_20.l1).notifyDataSetChanged();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb3 = new StringBuilder();
                sb3.append(System.currentTimeMillis());
                sb3.append(",2,");
                sb3.append(aCListenerS6S0301000_20.toString());
                sb3.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb3.append(simpleName);
                sb3.append(',');
                sb3.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb3.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.for.l.ri.int1.edi.mus65.FormatLiveMusicChooseAdapter$ImageViewHolder$bind$6", "com_bytedance_android_format_live_rips_interaction_edit_musicpanel_FormatLiveMusicChooseAdapter$ImageViewHolder$bind$6_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS6S0301000_20 aCListenerS6S0301000_20, View view) {
        String simpleName;
        C826930WPg c826930WPg = (C826930WPg) aCListenerS6S0301000_20.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("aweme://aweme/detaillist/");
        sb.append(((EvaluationVideo) aCListenerS6S0301000_20.l1).a);
        sb.append("?ids=");
        sb.append((Object) ((C826930WPg) aCListenerS6S0301000_20.l0).b);
        String strRelease = StringBuilderCache.release(sb);
        int i = aCListenerS6S0301000_20.i3 + 1;
        c826930WPg.getClass();
        String string = C19607911go.LIZ(Integer.valueOf(i), strRelease, "promote_detail_author_test", "author_test").toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        HostProxy.getHostService().getHostAction().handleSchema(((RecyclerView.ViewHolder) aCListenerS6S0301000_20.l2).itemView.getContext(), string, new Bundle());
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS6S0301000_20.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.gam2.v.int14.GameAssessAdapter$onBindViewHolder$2", "com_bytedance_android_gamecp_business_gamedetail_view_intro_GameAssessAdapter$onBindViewHolder$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS6S0301000_20 aCListenerS6S0301000_20, View view) {
        String simpleName;
        Function1 function1 = (Function1) aCListenerS6S0301000_20.l0;
        if (function1 != null) {
            function1.invoke(Integer.valueOf(((PoiTagRateGradeStruct) ((List) aCListenerS6S0301000_20.l1).get(aCListenerS6S0301000_20.i3)).type));
        }
        PoiRateEntryScoreIconView poiRateEntryScoreIconView = (PoiRateEntryScoreIconView) aCListenerS6S0301000_20.l2;
        PoiTagRateGradeStruct poiTagRateGradeStruct = (PoiTagRateGradeStruct) ((List) aCListenerS6S0301000_20.l1).get(aCListenerS6S0301000_20.i3);
        int i = poiRateEntryScoreIconView.d + 1;
        poiRateEntryScoreIconView.d = i;
        if (poiTagRateGradeStruct.selectedUri != null) {
            if (poiRateEntryScoreIconView.c) {
                if (i > 1) {
                    int childCount = poiRateEntryScoreIconView.getChildCount();
                    for (int i2 = 0; i2 < childCount; i2++) {
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(poiRateEntryScoreIconView, i2);
                        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, "null cannot be cast to non-null type android.widget.FrameLayout");
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt((ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, 1);
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 != null) {
                            Animation animation = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.getAnimation();
                            if (animation != null) {
                                animation.cancel();
                            }
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.clearAnimation();
                        }
                    }
                    poiRateEntryScoreIconView.LIZIZ(poiTagRateGradeStruct, false);
                    TimonTransmit.android_view_View_postDelayed(poiRateEntryScoreIconView, new C0WQW(poiRateEntryScoreIconView.j), 400L);
                    Function1<? super Integer, Unit> function12 = poiRateEntryScoreIconView.g;
                    if (function12 != null) {
                        function12.invoke(Integer.valueOf(poiTagRateGradeStruct.type));
                    }
                } else {
                    poiRateEntryScoreIconView.LIZIZ(poiTagRateGradeStruct, true);
                }
            } else {
                Function1<? super Integer, Unit> function13 = poiRateEntryScoreIconView.g;
                if (function13 != null) {
                    function13.invoke(Integer.valueOf(poiTagRateGradeStruct.type));
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS6S0301000_20.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.com3.PoiRateEntryScoreIconView$setData$1$2", "com_ss_android_ugc_aweme_feed_component_PoiRateEntryScoreIconView$setData$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS6S0301000_20 aCListenerS6S0301000_20, View view) {
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS6S0301000_20.l0)) {
            SeqViewHolder seqViewHolder = (SeqViewHolder) aCListenerS6S0301000_20.l1;
            EpisodeInfoStructNew episodeInfoStructNew = (EpisodeInfoStructNew) aCListenerS6S0301000_20.l2;
            int i = aCListenerS6S0301000_20.i3;
            seqViewHolder.getClass();
            SeqViewModel seqViewModelLJI = C850490XHw.LJI(seqViewHolder);
            C850500XHx c850500XHxLJIIIIZZ = C850490XHw.LJIIIIZZ(seqViewHolder);
            Integer value = c850500XHxLJIIIIZZ.d.getValue();
            if (value == null || value.intValue() != 0) {
                String str = episodeInfoStructNew.awemeId;
                String str2 = "";
                if (str == null) {
                    str = "";
                }
                if (!Intrinsics.areEqual(str, c850500XHxLJIIIIZZ.a)) {
                    seqViewHolder.b = seqViewModelLJI.h;
                    String str3 = c850500XHxLJIIIIZZ.a;
                    if (str3 == null) {
                        str3 = "";
                    }
                    seqViewHolder.c = str3;
                    LifecycleOwner parent = seqViewHolder.getParent();
                    if (parent != null) {
                        C850490XHw.LJIIIIZZ(seqViewHolder).d.observe(parent, seqViewHolder.j);
                    }
                    c850500XHxLJIIIIZZ.a = episodeInfoStructNew.awemeId;
                    seqViewHolder.onBind(episodeInfoStructNew, i, null);
                    if (seqViewHolder.b >= 0) {
                        seqViewHolder.getAdapter().notifyItemChanged(seqViewHolder.b);
                    }
                    QLiveData<C850510XHy> qLiveData = c850500XHxLJIIIIZZ.f;
                    String str4 = seqViewModelLJI.d;
                    if (str4 == null) {
                        str4 = "";
                    }
                    String str5 = episodeInfoStructNew.awemeId;
                    if (str5 != null) {
                        str2 = str5;
                    }
                    qLiveData.postValue(new C850510XHy(episodeInfoStructNew.rank - 1, null, str4, str2, "seq"));
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS6S0301000_20.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.vi.pa.vie.SeqViewHolder$onBind$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_ml_video_panel_viewholder_SeqViewHolder$onBind$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$4(ACListenerS6S0301000_20 aCListenerS6S0301000_20, View view) {
        String simpleName;
        String str;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS6S0301000_20.l0)) {
            FrameViewHolder frameViewHolder = (FrameViewHolder) aCListenerS6S0301000_20.l1;
            Aweme aweme = (Aweme) aCListenerS6S0301000_20.l2;
            int i = aCListenerS6S0301000_20.i3;
            frameViewHolder.getClass();
            FrameViewModel frameViewModelLJFF = C850490XHw.LJFF(frameViewHolder);
            C850500XHx c850500XHxLJIIIIZZ = C850490XHw.LJIIIIZZ(frameViewHolder);
            Integer value = c850500XHxLJIIIIZZ.d.getValue();
            boolean z = true;
            if (value == null || value.intValue() != 0) {
                String strLJIJJ = C1695730u7U.LJIJJ(aweme);
                String str2 = c850500XHxLJIIIIZZ.a;
                if (str2 == null) {
                    str2 = "";
                }
                if (!Intrinsics.areEqual(strLJIJJ, str2)) {
                    if (frameViewModelLJFF.g != 2) {
                        z = false;
                    }
                    int i2 = frameViewModelLJFF.h;
                    c850500XHxLJIIIIZZ.a = C1695730u7U.LJIJJ(aweme);
                    frameViewHolder.onBind(i, aweme, CollectionsKt__CollectionsJVMKt.listOf("payload"));
                    if (i2 >= 0) {
                        frameViewHolder.getAdapter().notifyItemChanged(i2, "payload");
                    }
                    QLiveData<C850510XHy> qLiveData = c850500XHxLJIIIIZZ.f;
                    String strLJIIZILJ = C1695730u7U.LJIIZILJ(aweme);
                    String strLJIJJ2 = C1695730u7U.LJIJJ(aweme);
                    if (z) {
                        str = "series";
                    } else {
                        str = "frame";
                    }
                    qLiveData.postValue(new C850510XHy(i, aweme, strLJIIZILJ, strLJIJJ2, str));
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS6S0301000_20.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.vi.pa.vie.FrameViewHolder$onBind$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_ml_video_panel_viewholder_FrameViewHolder$onBind$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS6S0301000_20(Object obj, Object obj2, Object obj3, int i, int i2) {
        this.$t = i2;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
        this.i3 = i;
    }
}
