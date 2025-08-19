package Y;

import X.C0L3Z;
import X.C0XNL;
import X.C1280360jJX;
import X.C1307760k1j;
import X.C1543300q9d;
import X.C1753570vcm;
import X.C20694715ri;
import X.C538250Kx2;
import X.C541430L5e;
import X.C541440L5f;
import X.C545160LJn;
import X.InterfaceC1094210eTI;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.android.rifle.xbridge.utils.upload.MediaModel;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.bytedance.timon.permission.storage.TimonMedia;
import com.bytedance.timon.permission.storage.callback.TimonMediaCallback;
import com.bytedance.timon.permission.storage.constant.ResultCode;
import com.bytedance.timon.permission.storage.constant.TimonMediaType;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.autoretry.AutoRetryController;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShootTogetherContent;
import com.ss.android.ugc.aweme.im.sdk.widget.IMShootTogetherFeedDetailDialog;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.publish.PublishFailDialogShowStyleConfig;
import com.ss.android.ugc.aweme.shortvideo.subtitle.UtteranceWithWords;
import com.ss.android.ugc.aweme.shortvideo.ui.PublishFailBannerView;
import com.ss.android.ugc.aweme.teen.host.ui.PluginLoadingDialogFragment;
import com.ss.android.ugc.aweme.teen.host.utils.TeenPluginManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import defpackage.v2;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS354S0300000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class ACListenerS13S0300000_12 implements View.OnClickListener {
    public final int $t;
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
            case 5:
                onClick$5(this, view);
                break;
            case 6:
                onClick$6(this, view);
                break;
        }
    }

    public static final void onClick$1(ACListenerS13S0300000_12 aCListenerS13S0300000_12, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS13S0300000_12, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS13S0300000_12.class.getName());
            LIZ$0(aCListenerS13S0300000_12, view);
        }
    }

    public static final void onClick$2(ACListenerS13S0300000_12 aCListenerS13S0300000_12, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS13S0300000_12, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS13S0300000_12.class.getName());
            LIZ$1(aCListenerS13S0300000_12, view);
        }
    }

    public static final void onClick$3(ACListenerS13S0300000_12 aCListenerS13S0300000_12, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS13S0300000_12, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS13S0300000_12.class.getName());
            LIZ$2(aCListenerS13S0300000_12, view);
        }
    }

    public static final void onClick$4(ACListenerS13S0300000_12 aCListenerS13S0300000_12, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS13S0300000_12, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS13S0300000_12.class.getName());
            LIZ$3(aCListenerS13S0300000_12, view);
        }
    }

    public static final void onClick$5(ACListenerS13S0300000_12 aCListenerS13S0300000_12, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS13S0300000_12, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS13S0300000_12.class.getName());
            LIZ$4(aCListenerS13S0300000_12, view);
        }
    }

    public static final void onClick$6(ACListenerS13S0300000_12 aCListenerS13S0300000_12, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS13S0300000_12, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS13S0300000_12.class.getName());
            LIZ$5(aCListenerS13S0300000_12, view);
        }
    }

    public static void LIZ$1(ACListenerS13S0300000_12 aCListenerS13S0300000_12, View view) {
        C20694715ri c20694715ri = (C20694715ri) aCListenerS13S0300000_12.l0;
        Context context = (Context) aCListenerS13S0300000_12.l1;
        InterfaceC1094210eTI interfaceC1094210eTI = (InterfaceC1094210eTI) aCListenerS13S0300000_12.l2;
        c20694715ri.getClass();
        String simpleName = null;
        if (!interfaceC1094210eTI.isInstalled(context)) {
            DmtToast.makeNeutralToast(context, interfaceC1094210eTI.LJIIIZ(context), 0).show();
        } else {
            final ALambdaS354S0300000_42 aLambdaS354S0300000_42 = new ALambdaS354S0300000_42(c20694715ri, interfaceC1094210eTI, context, 2);
            Activity activityLIZIZ = C1280360jJX.LIZIZ(context);
            C538250Kx2 c538250Kx2 = new C538250Kx2(TimonMediaType.IMAGE);
            c538250Kx2.LIZJ = c20694715ri.LIZ.getShareBitmap(null);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(new SimpleDateFormat("yyyyMMdd_HHmmssSS", Locale.US).format(new Date()));
            sb.append(".png");
            c538250Kx2.LIZIZ = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(Environment.DIRECTORY_PICTURES);
            sb2.append(File.separator);
            sb2.append("douyin");
            c538250Kx2.LJFF = StringBuilderCache.release(sb2);
            TimonMedia.insertAlbum(activityLIZIZ, c538250Kx2, new TimonMedia.ExtraInfo("bpea-hotspot_long_image_share_jsb_request_permission", true, true, null, false), new TimonMediaCallback<Uri>() { // from class: X.0Kvb
                @Override // com.bytedance.timon.permission.storage.callback.TimonMediaCallback
                public final void LIZ(int i, Uri uri, String str) {
                    if (i == ResultCode.RESULT_OK.getValue()) {
                        aLambdaS354S0300000_42.invoke(Boolean.TRUE, null);
                    } else {
                        aLambdaS354S0300000_42.invoke(Boolean.FALSE, str);
                    }
                }
            });
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb3 = new StringBuilder();
                sb3.append(System.currentTimeMillis());
                sb3.append(",2,");
                sb3.append(aCListenerS13S0300000_12.toString());
                sb3.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb3.append(simpleName);
                sb3.append(',');
                sb3.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb3.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.hot.sha.lon4.pre.LongImageSharePresenter$getShareItemView$1", "com_ss_android_ugc_aweme_hotspot_share_longimage_presenter_LongImageSharePresenter$getShareItemView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS13S0300000_12 aCListenerS13S0300000_12, View view) {
        FragmentActivity fragmentActivity;
        Message message;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS13S0300000_12.l0)) {
            C1753570vcm c1753570vcm = (C1753570vcm) aCListenerS13S0300000_12.l1;
            Context context = c1753570vcm.d;
            if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null && (message = c1753570vcm.c) != null) {
                C0L3Z c0l3z = IMShootTogetherFeedDetailDialog.Companion;
                ShootTogetherContent msgContent = (ShootTogetherContent) aCListenerS13S0300000_12.l2;
                c0l3z.getClass();
                Intrinsics.checkNotNullParameter(msgContent, "msgContent");
                IMShootTogetherFeedDetailDialog iMShootTogetherFeedDetailDialog = new IMShootTogetherFeedDetailDialog();
                Bundle bundle = new Bundle();
                bundle.putSerializable(PushMessageHelper.KEY_MESSAGE, message);
                bundle.putSerializable("key_message_content", msgContent);
                iMShootTogetherFeedDetailDialog.setArguments(bundle);
                iMShootTogetherFeedDetailDialog.show(fragmentActivity.getSupportFragmentManager(), "IMShootTogetherFeedViewHolder");
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS13S0300000_12.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.msg3.f.IMShootTogetherFeedViewHolder$bindBottomComponent$lambda$20$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_im_sdk_msgdetail_feed_IMShootTogetherFeedViewHolder$bindBottomComponent$lambda$20$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS13S0300000_12 aCListenerS13S0300000_12, View view) {
        String simpleName;
        ((PublishFailBannerView) aCListenerS13S0300000_12.l0).LIZ();
        AutoRetryController.LJIIIIZZ(((AwemeDraft) aCListenerS13S0300000_12.l1).LJJIII());
        String jumpUrl = ((PublishFailDialogShowStyleConfig.ErrorCodeStyle) aCListenerS13S0300000_12.l2).getJumpUrl();
        if (jumpUrl != null && jumpUrl.equals("republish")) {
            ((PublishFailBannerView) aCListenerS13S0300000_12.l0).LIZIZ((AwemeDraft) aCListenerS13S0300000_12.l1);
        } else {
            SmartRouter.buildRoute(((PublishFailBannerView) aCListenerS13S0300000_12.l0).LJFF, ((PublishFailDialogShowStyleConfig.ErrorCodeStyle) aCListenerS13S0300000_12.l2).getJumpUrl()).open();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS13S0300000_12.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.PublishFailBannerView$bindDraft$3", "com_ss_android_ugc_aweme_shortvideo_ui_PublishFailBannerView$bindDraft$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$4(ACListenerS13S0300000_12 aCListenerS13S0300000_12, View view) {
        String simpleName;
        aCListenerS13S0300000_12.getClass();
        String str = TeenPluginManager.LIZ;
        TeenPluginManager.LIZ = "network_error_click_retry";
        C1307760k1j.LIZJ();
        TeenPluginManager.LJ = System.currentTimeMillis();
        if (NetworkUtils.isNetworkAvailable(((DmtStatusView) aCListenerS13S0300000_12.l0).getContext())) {
            ((PluginLoadingDialogFragment) aCListenerS13S0300000_12.l1).installPlugin();
            ((PluginLoadingDialogFragment) aCListenerS13S0300000_12.l1).showLoading(true);
        } else {
            ArrayList arrayList = new ArrayList();
            arrayList.add("-6.1");
            C1307760k1j.LIZIZ("fail", 0L, arrayList);
            ((PluginLoadingDialogFragment) aCListenerS13S0300000_12.l1).showLoading(false);
            ((DmtStatusView) aCListenerS13S0300000_12.l2).showError(false);
            DmtToast.makeNegativeToast(((DmtStatusView) aCListenerS13S0300000_12.l0).getContext(), R.string.__res_0x7f11880f).show();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS13S0300000_12.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.hos.ui.PluginLoadingDialogFragment$initStatusView$1$errorStatus$1", "com_ss_android_ugc_aweme_teen_host_ui_PluginLoadingDialogFragment$initStatusView$1$errorStatus$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$5(ACListenerS13S0300000_12 aCListenerS13S0300000_12, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS13S0300000_12.l0)) {
            ((C545160LJn) aCListenerS13S0300000_12.l1).b.LIZ(((UtteranceWithWords) aCListenerS13S0300000_12.l2).getStartTime() * 1000, ((UtteranceWithWords) aCListenerS13S0300000_12.l2).getEndTime() * 1000);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS13S0300000_12.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.sub9.ui.v2.ed.SubtitleEditableAdapter$EditableViewHolder$bind$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_tools_infini_subtitle_ui_v2_editor_SubtitleEditableAdapter$EditableViewHolder$bind$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x00f5 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00f2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onClick$0(Y.ACListenerS13S0300000_12 r12, android.view.View r13) {
        /*
            Method dump skipped, instructions count: 488
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS13S0300000_12.onClick$0(Y.ACListenerS13S0300000_12, android.view.View):void");
    }

    public static void LIZ$0(ACListenerS13S0300000_12 aCListenerS13S0300000_12, View view) {
        String simpleName;
        List<Integer> list;
        final C541430L5e c541430L5e = (C541430L5e) aCListenerS13S0300000_12.l0;
        if (!c541430L5e.f) {
            C541440L5f c541440L5f = (C541440L5f) aCListenerS13S0300000_12.l1;
            final int adapterPosition = c541440L5f.getAdapterPosition();
            MediaModel mediaModel = (MediaModel) aCListenerS13S0300000_12.l2;
            if (adapterPosition >= 0 && c541430L5e.c != null && (list = c541430L5e.b) != null && adapterPosition < ((ArrayList) list).size()) {
                List<Integer> list2 = c541430L5e.c;
                if (list2 == null) {
                    Intrinsics.throwNpe();
                }
                int iIndexOf = ((ArrayList) list2).indexOf(Integer.valueOf(adapterPosition));
                String str = "";
                if (iIndexOf >= 0) {
                    List<Integer> list3 = c541430L5e.b;
                    if (list3 == null) {
                        Intrinsics.throwNpe();
                    }
                    ((ArrayList) list3).set(adapterPosition, -1);
                    TextView textView = c541440L5f.b;
                    if (textView != null) {
                        textView.setText("");
                    }
                    TextView textView2 = c541440L5f.b;
                    if (textView2 != null) {
                        textView2.setBackgroundResource(R.drawable.__res_0x7f0852d4);
                    }
                    final View view2 = c541440L5f.d;
                    if (view2 != null) {
                        view2.animate().alpha(0.0f).setDuration(300L).withEndAction(new Runnable() { // from class: X.0L1x
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                view2.setVisibility(4);
                                view2.setAlpha(1.0f);
                                c541430L5e.notifyItemChanged(adapterPosition);
                            }
                        }).start();
                    }
                    SimpleDraweeView simpleDraweeView = c541440L5f.a;
                    if (simpleDraweeView != null) {
                        simpleDraweeView.animate().scaleY(1.0f).scaleX(1.0f).setDuration(300L).start();
                    }
                    List<String> list4 = c541430L5e.d;
                    if (list4 != null) {
                        ((ArrayList) list4).remove(iIndexOf);
                    }
                    List<Integer> list5 = c541430L5e.c;
                    if (list5 != null) {
                        ((ArrayList) list5).remove(Integer.valueOf(adapterPosition));
                    }
                    List<Integer> list6 = c541430L5e.c;
                    if (list6 == null) {
                        Intrinsics.throwNpe();
                    }
                    int size = ((ArrayList) list6).size();
                    while (iIndexOf < size) {
                        List<Integer> list7 = c541430L5e.c;
                        if (list7 == null) {
                            Intrinsics.throwNpe();
                        }
                        int iIntValue = ((Number) ((ArrayList) list7).get(iIndexOf)).intValue();
                        if (iIntValue >= 0) {
                            List<Integer> list8 = c541430L5e.b;
                            if (list8 == null) {
                                Intrinsics.throwNpe();
                            }
                            if (iIntValue < ((ArrayList) list8).size()) {
                                List<Integer> list9 = c541430L5e.b;
                                if (list9 == null) {
                                    Intrinsics.throwNpe();
                                }
                                ((ArrayList) list9).set(iIntValue, Integer.valueOf(iIndexOf));
                            }
                        }
                        if (size != c541430L5e.j - 1) {
                            c541430L5e.notifyItemChanged(iIntValue);
                        }
                        iIndexOf++;
                    }
                    if (size == c541430L5e.j - 1) {
                        c541430L5e.notifyDataSetChanged();
                    }
                    Function1<? super List<String>, Unit> function1 = c541430L5e.h;
                    if (function1 != null) {
                        function1.invoke(c541430L5e.d);
                    }
                } else {
                    List<Integer> list10 = c541430L5e.c;
                    if (list10 == null) {
                        Intrinsics.throwNpe();
                    }
                    int size2 = ((ArrayList) list10).size();
                    int i = c541430L5e.j;
                    if (size2 >= i) {
                        Context context = c541430L5e.i;
                        String string = context.getString(R.string.__res_0x7f1113a1, Integer.valueOf(i));
                        Intrinsics.checkExpressionValueIsNotNull(string, "mContext.getString(R.str…s_at_most, mMaxSelectNum)");
                        C1543300q9d.LJ(context, string, 0);
                    } else {
                        if (c541430L5e.d == null) {
                            c541430L5e.d = new ArrayList();
                        }
                        List<String> list11 = c541430L5e.d;
                        if (list11 != null) {
                            String str2 = mediaModel.b;
                            if (str2 != null) {
                                str = str2;
                            }
                            ((ArrayList) list11).add(str);
                        }
                        List<Integer> list12 = c541430L5e.c;
                        if (list12 != null) {
                            ((ArrayList) list12).add(Integer.valueOf(adapterPosition));
                        }
                        List<Integer> list13 = c541430L5e.c;
                        if (list13 == null) {
                            Intrinsics.throwNpe();
                        }
                        int size3 = ((ArrayList) list13).size() - 1;
                        TextView textView3 = c541440L5f.b;
                        if (textView3 != null) {
                            textView3.setText(String.valueOf(size3 + 1));
                        }
                        TextView textView4 = c541440L5f.b;
                        if (textView4 != null) {
                            textView4.setBackgroundResource(R.drawable.__res_0x7f0852d5);
                        }
                        List<Integer> list14 = c541430L5e.c;
                        if (list14 == null) {
                            Intrinsics.throwNpe();
                        }
                        final int size4 = ((ArrayList) list14).size();
                        List<Integer> list15 = c541430L5e.b;
                        if (list15 == null) {
                            Intrinsics.throwNpe();
                        }
                        ((ArrayList) list15).set(adapterPosition, Integer.valueOf(size4 - 1));
                        SimpleDraweeView simpleDraweeView2 = c541440L5f.a;
                        if (simpleDraweeView2 != null) {
                            simpleDraweeView2.animate().scaleY(1.1f).scaleX(1.1f).setDuration(300L).withEndAction(new Runnable() { // from class: X.0L5g
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i2 = size4;
                                    C541430L5e c541430L5e2 = c541430L5e;
                                    if (i2 == c541430L5e2.j) {
                                        c541430L5e2.notifyDataSetChanged();
                                    } else {
                                        c541430L5e2.notifyItemChanged(adapterPosition);
                                    }
                                    C541430L5e c541430L5e3 = c541430L5e;
                                    Function1<? super List<String>, Unit> function12 = c541430L5e3.h;
                                    if (function12 != null) {
                                        function12.invoke(c541430L5e3.d);
                                    }
                                }
                            }).start();
                        }
                        View view3 = c541440L5f.d;
                        if (view3 != null) {
                            view3.setAlpha(0.0f);
                            view3.setVisibility(0);
                            view3.animate().alpha(1.0f).setDuration(300L).start();
                        }
                    }
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS13S0300000_12.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.ie.a.rif.xb.ut.up.ImageChooseAdapter$onBindViewHolder$2", "com_bytedance_ies_android_rifle_xbridge_utils_upload_ImageChooseAdapter$onBindViewHolder$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS13S0300000_12(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
