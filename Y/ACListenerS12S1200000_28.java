package Y;

import X.C0VSS;
import X.C0XNL;
import X.C1325420kUD;
import X.InterfaceC1477705jg;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.challenge.ui.header.widget.BasicInfoWidget;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.discover.model.CommerceChallengeTask;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.material.IFamiliarVideoCutService;
import com.ss.android.ugc.aweme.material.model.MaterialStruct;
import com.ss.android.ugc.aweme.material.service.FamiliarVideoCutServiceImpl;
import com.ss.android.ugc.aweme.music.viewholder.TemplateViewHolder;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.CutsameDataItem;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.NewMvItem;
import com.ss.android.ugc.aweme.utils.ZoomAnimationUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public class ACListenerS12S1200000_28 implements View.OnClickListener {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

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
        }
    }

    public static final void onClick$0(ACListenerS12S1200000_28 aCListenerS12S1200000_28, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS12S1200000_28, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS12S1200000_28.class.getName());
            LIZ$0(aCListenerS12S1200000_28, view);
        }
    }

    public static final void onClick$1(ACListenerS12S1200000_28 aCListenerS12S1200000_28, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS12S1200000_28, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS12S1200000_28.class.getName());
            LIZ$1(aCListenerS12S1200000_28, view);
        }
    }

    public static final void onClick$2(ACListenerS12S1200000_28 aCListenerS12S1200000_28, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS12S1200000_28, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS12S1200000_28.class.getName());
            LIZ$2(aCListenerS12S1200000_28, view);
        }
    }

    public static void LIZ$1(ACListenerS12S1200000_28 aCListenerS12S1200000_28, View view) {
        String uid;
        User author;
        aCListenerS12S1200000_28.getClass();
        String str = aCListenerS12S1200000_28.s0;
        String str2 = ((TemplateViewHolder) aCListenerS12S1200000_28.l1).i;
        if (str2 == null) {
            str2 = "";
        }
        CutsameDataItem cutsameDataItem = ((NewMvItem) aCListenerS12S1200000_28.l2).getCutsameDataItem();
        if (cutsameDataItem == null || (author = cutsameDataItem.getAuthor()) == null || (uid = author.getUid()) == null) {
            uid = "";
        }
        String strValueOf = String.valueOf(((NewMvItem) aCListenerS12S1200000_28.l2).getId());
        IFamiliarVideoCutService iFamiliarVideoCutServiceLJIJJ = FamiliarVideoCutServiceImpl.LJIJJ();
        Context context = ((TemplateViewHolder) aCListenerS12S1200000_28.l1).h.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C1325420kUD.LIZ(str, str2, uid, "mv", strValueOf, ((TemplateViewHolder) aCListenerS12S1200000_28.l1).o, iFamiliarVideoCutServiceLJIJJ.LJIILJJIL(context));
        TemplateViewHolder templateViewHolder = (TemplateViewHolder) aCListenerS12S1200000_28.l1;
        InterfaceC1477705jg interfaceC1477705jg = templateViewHolder.k;
        String simpleName = null;
        if (interfaceC1477705jg != null) {
            Aweme aweme = templateViewHolder.p;
            if (aweme != null) {
                aweme.setRepostFromGroupId(templateViewHolder.i);
            } else {
                aweme = null;
            }
            interfaceC1477705jg.onClick(view, aweme, ((TemplateViewHolder) aCListenerS12S1200000_28.l1).j);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS12S1200000_28.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mu.vie.TemplateViewHolder$bindAwemeTemplate$1", "com_ss_android_ugc_aweme_music_viewholder_TemplateViewHolder$bindAwemeTemplate$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS12S1200000_28 aCListenerS12S1200000_28, View view) {
        String uid;
        aCListenerS12S1200000_28.getClass();
        String str = aCListenerS12S1200000_28.s0;
        String str2 = ((TemplateViewHolder) aCListenerS12S1200000_28.l1).i;
        if (str2 == null) {
            str2 = "";
        }
        User userLIZ = ((MaterialStruct) aCListenerS12S1200000_28.l2).LIZ();
        if (userLIZ == null || (uid = userLIZ.getUid()) == null) {
            uid = "";
        }
        String strLJFF = ((MaterialStruct) aCListenerS12S1200000_28.l2).LJFF();
        if (strLJFF == null) {
            strLJFF = "";
        }
        IFamiliarVideoCutService iFamiliarVideoCutServiceLJIJJ = FamiliarVideoCutServiceImpl.LJIJJ();
        Context context = ((TemplateViewHolder) aCListenerS12S1200000_28.l1).h.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C1325420kUD.LIZ(str, str2, uid, "jianying", strLJFF, ((TemplateViewHolder) aCListenerS12S1200000_28.l1).o, iFamiliarVideoCutServiceLJIJJ.LJIILJJIL(context));
        TemplateViewHolder templateViewHolder = (TemplateViewHolder) aCListenerS12S1200000_28.l1;
        InterfaceC1477705jg interfaceC1477705jg = templateViewHolder.k;
        String simpleName = null;
        if (interfaceC1477705jg != null) {
            Aweme aweme = templateViewHolder.p;
            if (aweme != null) {
                aweme.setRepostFromGroupId(templateViewHolder.i);
            } else {
                aweme = null;
            }
            interfaceC1477705jg.onClick(view, aweme, ((TemplateViewHolder) aCListenerS12S1200000_28.l1).j);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS12S1200000_28.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mu.vie.TemplateViewHolder$bindLvTemplate$2", "com_ss_android_ugc_aweme_music_viewholder_TemplateViewHolder$bindLvTemplate$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$0(ACListenerS12S1200000_28 aCListenerS12S1200000_28, View view) {
        String exampleAwemes;
        String string;
        CommerceChallengeTask commerceChallengeTask = ((Challenge) aCListenerS12S1200000_28.l1).getCommerceChallengeTask();
        String simpleName = null;
        if (commerceChallengeTask != null) {
            exampleAwemes = commerceChallengeTask.getExampleAwemes();
        } else {
            exampleAwemes = null;
        }
        CommerceChallengeTask commerceChallengeTask2 = ((Challenge) aCListenerS12S1200000_28.l1).getCommerceChallengeTask();
        if (commerceChallengeTask2 != null) {
            commerceChallengeTask2.setExampleAwemes(null);
        }
        ((BasicInfoWidget) aCListenerS12S1200000_28.l2).LJIJI().b.getProcessId();
        ((BasicInfoWidget) aCListenerS12S1200000_28.l2).LJIJI().b.getCid();
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(((BasicInfoWidget) aCListenerS12S1200000_28.l2).LJIILL(), "aweme://user/header/preview");
        C0VSS c0vss = new C0VSS();
        SmartImageView smartImageView = ((BasicInfoWidget) aCListenerS12S1200000_28.l2).n;
        if (smartImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAvatar");
            smartImageView = null;
        }
        c0vss.LIZ.putParcelable("extra_zoom_info", ZoomAnimationUtils.LIZ(smartImageView));
        c0vss.LIZ.putFloat("wh_ratio", 0.1f);
        c0vss.LIZ.putBoolean("enable_download_img", false);
        c0vss.LIZ.putSerializable("challenge_info", (Challenge) aCListenerS12S1200000_28.l1);
        c0vss.LIZ.putString("process_id", ((BasicInfoWidget) aCListenerS12S1200000_28.l2).LJIJI().b.getProcessId());
        String[] strArr = new String[1];
        if (TextUtils.isEmpty(aCListenerS12S1200000_28.s0)) {
            string = new Uri.Builder().scheme("res").path(String.valueOf(R.drawable.legacy_img_challenge_cover)).build().toString();
        } else {
            string = aCListenerS12S1200000_28.s0;
        }
        strArr[0] = string;
        c0vss.LIZ.putStringArray("uri", strArr);
        smartRouteBuildRoute.withParam(c0vss.LIZ);
        smartRouteBuildRoute.withAnimation(0, 0);
        smartRouteBuildRoute.open();
        CommerceChallengeTask commerceChallengeTask3 = ((Challenge) aCListenerS12S1200000_28.l1).getCommerceChallengeTask();
        if (commerceChallengeTask3 != null) {
            commerceChallengeTask3.setExampleAwemes(exampleAwemes);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS12S1200000_28.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cha2.ui.he.w.BasicInfoWidget$observeAvatar$2$1", "com_ss_android_ugc_aweme_challenge_ui_header_widget_BasicInfoWidget$observeAvatar$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS12S1200000_28(Object obj, Object obj2, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.l2 = obj2;
        this.s0 = str;
    }
}
