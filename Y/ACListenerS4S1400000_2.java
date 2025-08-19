package Y;

import X.C0XNL;
import X.C13450058b;
import X.C1447205el;
import X.C1447405en;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.DialogFragment;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.dux.sheet.DuxActionSheet;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.commercialize.bottomsheet.FeedConvertFeedbackSheetComponent;
import com.ss.android.ugc.aweme.commercialize.hybrid.AdFeedbackServiceImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.ConvertPopupInfo;
import com.ss.android.ugc.aweme.im.abtest.ImChatStorageCleanSetting;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS39S1100100_2;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes23.dex */
public class ACListenerS4S1400000_2 implements View.OnClickListener {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public String s0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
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
            case 5:
                onClick$5(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS4S1400000_2 aCListenerS4S1400000_2, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS4S1400000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S1400000_2.class.getName());
            LIZ$0(aCListenerS4S1400000_2, view);
        }
    }

    public static final void onClick$1(ACListenerS4S1400000_2 aCListenerS4S1400000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS4S1400000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S1400000_2.class.getName());
            LIZ$1(aCListenerS4S1400000_2, view);
        }
    }

    public static final void onClick$2(ACListenerS4S1400000_2 aCListenerS4S1400000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS4S1400000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S1400000_2.class.getName());
            LIZ$2(aCListenerS4S1400000_2, view);
        }
    }

    public static final void onClick$3(ACListenerS4S1400000_2 aCListenerS4S1400000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS4S1400000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S1400000_2.class.getName());
            LIZ$3(aCListenerS4S1400000_2, view);
        }
    }

    public static final void onClick$4(ACListenerS4S1400000_2 aCListenerS4S1400000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS4S1400000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S1400000_2.class.getName());
            LIZ$4(aCListenerS4S1400000_2, view);
        }
    }

    public static final void onClick$5(ACListenerS4S1400000_2 aCListenerS4S1400000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS4S1400000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S1400000_2.class.getName());
            LIZ$5(aCListenerS4S1400000_2, view);
        }
    }

    public static void LIZ$1(ACListenerS4S1400000_2 aCListenerS4S1400000_2, View view) {
        String simpleName;
        AdFeedbackServiceImpl adFeedbackServiceImpl = (AdFeedbackServiceImpl) aCListenerS4S1400000_2.l1;
        Aweme aweme = (Aweme) aCListenerS4S1400000_2.l2;
        String str = aCListenerS4S1400000_2.s0;
        adFeedbackServiceImpl.getClass();
        AdFeedbackServiceImpl.LJIIJ(aweme, "otherclick", "quit_popup", str);
        ((AlertDialog) aCListenerS4S1400000_2.l3).dismiss();
        Runnable runnable = (Runnable) aCListenerS4S1400000_2.l4;
        if (runnable != null) {
            runnable.run();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S1400000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.hy.AdFeedbackServiceImpl$openDialog$1$1", "com_ss_android_ugc_aweme_commercialize_hybrid_AdFeedbackServiceImpl$openDialog$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS4S1400000_2 aCListenerS4S1400000_2, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS4S1400000_2.l1)) {
            ((C13450058b) aCListenerS4S1400000_2.l2).h2((Context) aCListenerS4S1400000_2.l3, aCListenerS4S1400000_2.s0);
            ((Function0) aCListenerS4S1400000_2.l4).invoke();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S1400000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.det4.q.double_column.rel6.ChapterViewHolder$setClickListener$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_feed_detail_page_panel_quick_double_column_related_ChapterViewHolder$setClickListener$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$0(ACListenerS4S1400000_2 aCListenerS4S1400000_2, View view) throws JSONException {
        JSONObject jSONObject;
        String simpleName;
        DuxToast.showText((Context) aCListenerS4S1400000_2.l1, ((ConvertPopupInfo) aCListenerS4S1400000_2.l2).getConfirmToast());
        ((DuxBasicPanel) aCListenerS4S1400000_2.l3).dismiss();
        ((FeedConvertFeedbackSheetComponent) aCListenerS4S1400000_2.l4).LJJLIIIJJIZ("otherclick", "confirm");
        try {
            jSONObject = new JSONObject(((Keva) ((FeedConvertFeedbackSheetComponent) aCListenerS4S1400000_2.l4).D.getValue()).getString(aCListenerS4S1400000_2.s0, "{}"));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.bot2.FeedConvertFeedbackSheetComponent$showConfirmDialog$3$1$2", "com_ss_android_ugc_aweme_commercialize_bottomsheet_FeedConvertFeedbackSheetComponent$showConfirmDialog$3$1$2__onClick$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
            jSONObject = new JSONObject();
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(String.valueOf(((ConvertPopupInfo) aCListenerS4S1400000_2.l2).getConvertType()));
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = new JSONObject();
        }
        jSONObjectOptJSONObject.put("is_confirm", true);
        jSONObject.put(String.valueOf(((ConvertPopupInfo) aCListenerS4S1400000_2.l2).getConvertType()), jSONObjectOptJSONObject);
        ((Keva) ((FeedConvertFeedbackSheetComponent) aCListenerS4S1400000_2.l4).D.getValue()).storeString(aCListenerS4S1400000_2.s0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S1400000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.bot2.FeedConvertFeedbackSheetComponent$showConfirmDialog$3$1$2", "com_ss_android_ugc_aweme_commercialize_bottomsheet_FeedConvertFeedbackSheetComponent$showConfirmDialog$3$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS4S1400000_2 aCListenerS4S1400000_2, View view) {
        String simpleName;
        ((AdFeedbackServiceImpl) aCListenerS4S1400000_2.l1).LJIIIZ((Activity) aCListenerS4S1400000_2.l2, (Aweme) aCListenerS4S1400000_2.l3, "landing_popup");
        AdFeedbackServiceImpl adFeedbackServiceImpl = (AdFeedbackServiceImpl) aCListenerS4S1400000_2.l1;
        Aweme aweme = (Aweme) aCListenerS4S1400000_2.l3;
        String str = aCListenerS4S1400000_2.s0;
        adFeedbackServiceImpl.getClass();
        AdFeedbackServiceImpl.LJIIJ(aweme, "otherclick", "enter_popup", str);
        ((AlertDialog) aCListenerS4S1400000_2.l4).dismiss();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S1400000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.hy.AdFeedbackServiceImpl$openDialog$1$2", "com_ss_android_ugc_aweme_commercialize_hybrid_AdFeedbackServiceImpl$openDialog$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$4(ACListenerS4S1400000_2 aCListenerS4S1400000_2, View view) {
        DialogFragment dialogFragment = (DialogFragment) ((Ref.ObjectRef) aCListenerS4S1400000_2.l1).element;
        if (dialogFragment != null) {
            dialogFragment.dismiss();
        }
        C1447205el c1447205el = (C1447205el) aCListenerS4S1400000_2.l2;
        long j = ((Ref.LongRef) aCListenerS4S1400000_2.l3).element;
        String str = aCListenerS4S1400000_2.s0;
        Function2 function2 = (Function2) aCListenerS4S1400000_2.l4;
        c1447205el.getClass();
        DuxActionSheet.Companion companion = DuxActionSheet.Companion;
        DuxActionSheet.DuxActionSheetBuilder duxActionSheetBuilder = new DuxActionSheet.DuxActionSheetBuilder();
        String strLJIILJJIL = ImChatStorageCleanSetting.LIZIZ().LJIILJJIL();
        String str2 = "";
        if (strLJIILJJIL == null) {
            strLJIILJJIL = "";
        }
        duxActionSheetBuilder.LIZ = strLJIILJJIL;
        String simpleName = null;
        duxActionSheetBuilder.LIZIZ = null;
        String strLJIILIIL = ImChatStorageCleanSetting.LIZIZ().LJIILIIL();
        if (strLJIILIIL != null) {
            str2 = strLJIILIIL;
        }
        duxActionSheetBuilder.addHighlightAction(str2, new ALambdaS39S1100100_2(function2, j, str, 0));
        duxActionSheetBuilder.build().show(c1447205el.LIZJ.getSupportFragmentManager(), (String) null);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S1400000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cleanstoragepage.ChatCleanStorageActivity$CleanDialogNoAttachment$show$content$1$2$2", "com_ss_android_ugc_aweme_im_business_cleanstoragepage_ChatCleanStorageActivity$CleanDialogNoAttachment$show$content$1$2$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$5(ACListenerS4S1400000_2 aCListenerS4S1400000_2, View view) {
        DialogFragment dialogFragment = (DialogFragment) ((Ref.ObjectRef) aCListenerS4S1400000_2.l1).element;
        if (dialogFragment != null) {
            dialogFragment.dismiss();
        }
        C1447405en c1447405en = (C1447405en) aCListenerS4S1400000_2.l2;
        long j = ((Ref.LongRef) aCListenerS4S1400000_2.l3).element;
        String str = aCListenerS4S1400000_2.s0;
        Function2 function2 = (Function2) aCListenerS4S1400000_2.l4;
        c1447405en.getClass();
        DuxActionSheet.Companion companion = DuxActionSheet.Companion;
        DuxActionSheet.DuxActionSheetBuilder duxActionSheetBuilder = new DuxActionSheet.DuxActionSheetBuilder();
        String strLJIILJJIL = ImChatStorageCleanSetting.LIZIZ().LJIILJJIL();
        String str2 = "";
        if (strLJIILJJIL == null) {
            strLJIILJJIL = "";
        }
        duxActionSheetBuilder.LIZ = strLJIILJJIL;
        String simpleName = null;
        duxActionSheetBuilder.LIZIZ = null;
        String strLJIILIIL = ImChatStorageCleanSetting.LIZIZ().LJIILIIL();
        if (strLJIILIIL != null) {
            str2 = strLJIILIIL;
        }
        duxActionSheetBuilder.addHighlightAction(str2, new ALambdaS39S1100100_2(function2, j, str, 1));
        duxActionSheetBuilder.build().show(c1447405en.LIZJ.getSupportFragmentManager(), (String) null);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S1400000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cleanstoragepage.ChatCleanStorageActivity$CleanDialogWithAttachment$show$content$1$3$2", "com_ss_android_ugc_aweme_im_business_cleanstoragepage_ChatCleanStorageActivity$CleanDialogWithAttachment$show$content$1$3$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS4S1400000_2(Object obj, Object obj2, Object obj3, Object obj4, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.l2 = obj2;
        this.l3 = obj3;
        this.l4 = obj4;
        this.s0 = str;
    }
}
