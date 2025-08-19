package Y;

import X.AbstractC21590819Ux;
import X.C0XNL;
import X.C1220130hkO;
import X.C19UQ;
import X.C21539119Ba;
import X.C21539219Bb;
import X.C21588019Tv;
import X.C21590619Uv;
import X.C21590719Uw;
import android.app.Activity;
import android.util.TypedValue;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToastCenterLocation;
import com.bytedance.dux.toast.DuxToastContent;
import com.bytedance.dux.toast.DuxToastLocation;
import com.bytedance.dux.toast.DuxToastTopLocation;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.AdFeedbackTag;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.ml.video.chapter.ChapterService;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes40.dex */
public class ACListenerS15S0301000_44 implements View.OnClickListener {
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
        }
    }

    public static final void onClick$0(ACListenerS15S0301000_44 aCListenerS15S0301000_44, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS15S0301000_44, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS15S0301000_44.class.getName());
            LIZ$0(aCListenerS15S0301000_44, view);
        }
    }

    public static final void onClick$1(ACListenerS15S0301000_44 aCListenerS15S0301000_44, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS15S0301000_44, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS15S0301000_44.class.getName());
            LIZ$1(aCListenerS15S0301000_44, view);
        }
    }

    public static void LIZ$1(ACListenerS15S0301000_44 aCListenerS15S0301000_44, View view) {
        int i;
        String simpleName = null;
        if (StringsKt__StringsJVMKt.equals$default(((AdFeedbackTag) aCListenerS15S0301000_44.l0).getId(), "4:13", false, 2, null)) {
            if (((AdFeedbackTag) aCListenerS15S0301000_44.l0).isSelect()) {
                ((C21539119Ba) aCListenerS15S0301000_44.l1).b.remove(aCListenerS15S0301000_44.i3 + 1);
            } else {
                List<AdFeedbackTag> list = ((C21539119Ba) aCListenerS15S0301000_44.l1).b;
                int i2 = aCListenerS15S0301000_44.i3 + 1;
                AdFeedbackTag adFeedbackTag = new AdFeedbackTag();
                adFeedbackTag.setItemType(3);
                list.add(i2, adFeedbackTag);
            }
            ((C21539119Ba) aCListenerS15S0301000_44.l1).notifyDataSetChanged();
        } else if (((AdFeedbackTag) aCListenerS15S0301000_44.l0).getSubAdFeedbackTag() != null) {
            int i3 = aCListenerS15S0301000_44.i3;
            C21539119Ba c21539119Ba = (C21539119Ba) aCListenerS15S0301000_44.l1;
            if ((c21539119Ba.c + i3) % 2 == 0) {
                i = 2;
            } else {
                i = 1;
            }
            int size = i + i3;
            if (size >= c21539119Ba.b.size()) {
                size = ((C21539119Ba) aCListenerS15S0301000_44.l1).b.size();
            }
            if (((AdFeedbackTag) aCListenerS15S0301000_44.l0).isSelect()) {
                C21539119Ba c21539119Ba2 = (C21539119Ba) aCListenerS15S0301000_44.l1;
                List<AdFeedbackTag> subAdFeedbackTag = ((AdFeedbackTag) aCListenerS15S0301000_44.l0).getSubAdFeedbackTag();
                c21539119Ba2.getClass();
                if (subAdFeedbackTag != null) {
                    Iterator<T> it = subAdFeedbackTag.iterator();
                    while (it.hasNext()) {
                        ((AdFeedbackTag) it.next()).setSelect(false);
                    }
                }
                ((C21539119Ba) aCListenerS15S0301000_44.l1).b.remove(size);
            } else {
                List<AdFeedbackTag> list2 = ((C21539119Ba) aCListenerS15S0301000_44.l1).b;
                AdFeedbackTag adFeedbackTag2 = new AdFeedbackTag();
                AdFeedbackTag adFeedbackTag3 = (AdFeedbackTag) aCListenerS15S0301000_44.l0;
                C21539119Ba c21539119Ba3 = (C21539119Ba) aCListenerS15S0301000_44.l1;
                adFeedbackTag2.setItemType(2);
                adFeedbackTag2.setSubAdFeedbackTag(adFeedbackTag3.getSubAdFeedbackTag());
                List<AdFeedbackTag> subAdFeedbackTag2 = adFeedbackTag3.getSubAdFeedbackTag();
                c21539119Ba3.getClass();
                if (subAdFeedbackTag2 != null) {
                    Iterator<T> it2 = subAdFeedbackTag2.iterator();
                    while (it2.hasNext()) {
                        ((AdFeedbackTag) it2.next()).setDetailItem(true);
                    }
                }
                list2.add(size, adFeedbackTag2);
            }
            ((C21539119Ba) aCListenerS15S0301000_44.l1).notifyDataSetChanged();
        }
        C21539119Ba c21539119Ba4 = (C21539119Ba) aCListenerS15S0301000_44.l1;
        Function1<? super AdFeedbackTag, Unit> function1 = c21539119Ba4.a;
        if (function1 != null) {
            function1.invoke(c21539119Ba4.b.get(aCListenerS15S0301000_44.i3));
        }
        AdFeedbackTag adFeedbackTag4 = (AdFeedbackTag) aCListenerS15S0301000_44.l0;
        adFeedbackTag4.setSelect(true ^ adFeedbackTag4.isSelect());
        ((C21539219Bb) aCListenerS15S0301000_44.l2).h2(((AdFeedbackTag) aCListenerS15S0301000_44.l0).isSelect(), ((AdFeedbackTag) aCListenerS15S0301000_44.l0).isDetailItem());
        Function0<Unit> function0 = ((C21539119Ba) aCListenerS15S0301000_44.l1).d;
        if (function0 != null) {
            function0.invoke();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS15S0301000_44.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.lon1.mod1.bu.har3.fee2.DislikePanelAdapter$onBindViewHolder$2", "com_ss_android_ugc_aweme_feed_long_press_panel_modules_business_hardad_feedback_DislikePanelAdapter$onBindViewHolder$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$0(ACListenerS15S0301000_44 aCListenerS15S0301000_44, View view) {
        String aid;
        DuxToastLocation duxToastTopLocation;
        String str;
        String aid2;
        String str2;
        String authorUid;
        String aid3;
        String str3;
        DuxToastLocation duxToastTopLocation2;
        aCListenerS15S0301000_44.getClass();
        ChapterService.Companion companion = ChapterService.Companion;
        ChapterService chapterService = companion.get();
        Aweme aweme = ((C19UQ) aCListenerS15S0301000_44.l0).LIZ;
        String simpleName = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        boolean zLJFF = chapterService.LJFF(((C19UQ) aCListenerS15S0301000_44.l0).LJFF, aid);
        Activity activityLIZ = C1220130hkO.LIZ(((C21590719Uw) aCListenerS15S0301000_44.l1).itemView.getContext());
        if (activityLIZ == null) {
            activityLIZ = ActivityStack.getValidTopActivity();
        }
        if (zLJFF) {
            DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
            Intrinsics.checkNotNull(activityLIZ);
            DuxToastContent.DuxToastTextContent duxToastTextContent = new DuxToastContent.DuxToastTextContent("已退出循环播放");
            C21590619Uv c21590619Uv = (C21590619Uv) aCListenerS15S0301000_44.l2;
            if (c21590619Uv != null && c21590619Uv.LIZ()) {
                duxToastTopLocation2 = new DuxToastCenterLocation(0, 0);
            } else {
                duxToastTopLocation2 = new DuxToastTopLocation(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 84, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
            duxToastV2.LJFF(activityLIZ, duxToastTextContent, null, duxToastTopLocation2, 3000, true, false, false);
            ((C21590719Uw) aCListenerS15S0301000_44.l1).s2(false);
            companion.get().LIZJ("click_button");
        } else {
            DuxToastV2 duxToastV22 = DuxToastV2.INSTANCE;
            Intrinsics.checkNotNull(activityLIZ);
            DuxToastContent.DuxToastTextContent duxToastTextContent2 = new DuxToastContent.DuxToastTextContent("已开启循环播放");
            C21590619Uv c21590619Uv2 = (C21590619Uv) aCListenerS15S0301000_44.l2;
            if (c21590619Uv2 != null && c21590619Uv2.LIZ()) {
                duxToastTopLocation = new DuxToastCenterLocation(0, 0);
            } else {
                duxToastTopLocation = new DuxToastTopLocation(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 84, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
            duxToastV22.LJFF(activityLIZ, duxToastTextContent2, null, duxToastTopLocation, 3000, true, false, false);
            ((C21590719Uw) aCListenerS15S0301000_44.l1).s2(true);
            C21588019Tv c21588019Tv = C21588019Tv.LIZ;
            Aweme aweme2 = ((C19UQ) aCListenerS15S0301000_44.l0).LIZ;
            int iIntValue = ((Number) AbstractC21590819Ux.i2(aCListenerS15S0301000_44.i3, aweme2, ((C21590719Uw) aCListenerS15S0301000_44.l1).o2()).getThird()).intValue() + 1;
            String str4 = ((C19UQ) aCListenerS15S0301000_44.l0).LJ;
            String str5 = "";
            if (str4 == null) {
                str4 = "";
            }
            C21590619Uv c21590619Uv3 = (C21590619Uv) aCListenerS15S0301000_44.l2;
            if (c21590619Uv3 != null) {
                str = c21590619Uv3.LIZIZ;
            } else {
                str = null;
            }
            boolean zJ2 = ((C21590719Uw) aCListenerS15S0301000_44.l1).j2();
            c21588019Tv.getClass();
            C21588019Tv.LJIIZILJ(iIntValue, aweme2, str4, str, zJ2);
            ChapterService chapterService2 = companion.get();
            Aweme aweme3 = ((C19UQ) aCListenerS15S0301000_44.l0).LIZ;
            if (aweme3 != null) {
                aid2 = aweme3.getAid();
            } else {
                aid2 = null;
            }
            C19UQ c19uq = (C19UQ) aCListenerS15S0301000_44.l0;
            int i = c19uq.LJFF;
            int i2 = c19uq.LJI;
            HashMap map = new HashMap();
            C21590619Uv c21590619Uv4 = (C21590619Uv) aCListenerS15S0301000_44.l2;
            C19UQ c19uq2 = (C19UQ) aCListenerS15S0301000_44.l0;
            C21590719Uw c21590719Uw = (C21590719Uw) aCListenerS15S0301000_44.l1;
            int i3 = aCListenerS15S0301000_44.i3;
            if (c21590619Uv4 == null || (str2 = c21590619Uv4.LIZIZ) == null) {
                str2 = "";
            }
            map.put("enter_from", str2);
            Aweme aweme4 = c19uq2.LIZ;
            if (aweme4 == null || (authorUid = aweme4.getAuthorUid()) == null) {
                authorUid = "";
            }
            map.put("author_id", authorUid);
            Aweme aweme5 = c19uq2.LIZ;
            if (aweme5 == null || (aid3 = aweme5.getAid()) == null) {
                aid3 = "";
            }
            map.put("group_id", aid3);
            map.put("chapter_index", Integer.valueOf(((Number) AbstractC21590819Ux.i2(i3, c19uq2.LIZ, c21590719Uw.o2()).getThird()).intValue() + 1));
            String str6 = c19uq2.LJ;
            if (str6 != null) {
                str5 = str6;
            }
            map.put("chapter_title", str5);
            if (c21590719Uw.j2()) {
                str3 = ProfileManager.VERSION;
            } else {
                str3 = "0";
            }
            map.put("is_landscape_status", str3);
            chapterService2.LJIILJJIL(i, i2, aid2, map);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS15S0301000_44.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.cha3.ChapterKnowledgeViewHolder$updateRightIconWhenSelected$2", "com_ss_android_ugc_aweme_feed_chapter_ChapterKnowledgeViewHolder$updateRightIconWhenSelected$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS15S0301000_44(int i, Object obj, Object obj2, Object obj3, int i2) {
        this.$t = i2;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
        this.i3 = i;
    }
}
