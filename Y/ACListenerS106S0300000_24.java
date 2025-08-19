package Y;

import X.C1078030e3C;
import X.C1078120e3L;
import X.C21629419e5;
import X.InterfaceC1078140e3N;
import X.InterfaceC2238708j8;
import X.ViewOnClickListenerC1241204md;
import android.app.Activity;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.sheet.DuxActionSheet;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.List;
import kotlin.jvm.internal.ALambdaS600S0200000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public class ACListenerS106S0300000_24 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) throws Resources.NotFoundException {
        switch (this.$t) {
            case 0:
                onClick$0(this, dialogInterface, i);
                break;
            case 1:
                onClick$1(this, dialogInterface, i);
                break;
        }
    }

    public static final void onClick$1(ACListenerS106S0300000_24 aCListenerS106S0300000_24, DialogInterface dialogInterface, int i) {
        InterfaceC2238708j8 interfaceC2238708j8 = (InterfaceC2238708j8) aCListenerS106S0300000_24.l0;
        if (interfaceC2238708j8 != null) {
            interfaceC2238708j8.onInternalEvent(new C21629419e5(2, (Aweme) aCListenerS106S0300000_24.l1));
        }
        if (((Activity) aCListenerS106S0300000_24.l2).isFinishing()) {
            dialogInterface.dismiss();
        }
    }

    public static final void onClick$0(ACListenerS106S0300000_24 aCListenerS106S0300000_24, DialogInterface dialog, int i) throws Resources.NotFoundException {
        String string;
        Resources resources;
        String string2;
        String string3;
        Resources resources2;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        Object obj = ((List) aCListenerS106S0300000_24.l0).get(i);
        FragmentActivity fragmentActivity = ((C1078030e3C) aCListenerS106S0300000_24.l1).B;
        String string4 = null;
        if (fragmentActivity != null && (resources2 = fragmentActivity.getResources()) != null) {
            string = resources2.getString(R.string.__res_0x7f1160e4);
        } else {
            string = null;
        }
        if (Intrinsics.areEqual(obj, string)) {
            C1078120e3L.LIZIZ("click");
            C1078030e3C c1078030e3C = (C1078030e3C) aCListenerS106S0300000_24.l1;
            Comment comment = (Comment) aCListenerS106S0300000_24.l2;
            FragmentActivity fragmentActivity2 = c1078030e3C.B;
            if (fragmentActivity2 != null && fragmentActivity2.getSupportFragmentManager() != null) {
                FragmentManager supportFragmentManager = c1078030e3C.B.getSupportFragmentManager();
                DuxActionSheet.Companion companion = DuxActionSheet.Companion;
                DuxActionSheet.DuxActionSheetBuilder duxActionSheetBuilder = new DuxActionSheet.DuxActionSheetBuilder();
                Resources resources3 = c1078030e3C.B.getResources();
                if (resources3 != null) {
                    string2 = resources3.getString(R.string.__res_0x7f1160ea);
                } else {
                    string2 = null;
                }
                duxActionSheetBuilder.LIZ = null;
                duxActionSheetBuilder.LIZIZ = string2;
                Resources resources4 = c1078030e3C.B.getResources();
                if (resources4 != null && (string3 = resources4.getString(R.string.__res_0x7f1160e4)) != null) {
                    duxActionSheetBuilder.addHighlightAction(string3, new ALambdaS600S0200000_24(c1078030e3C, comment, 10));
                }
                ViewOnClickListenerC1241204md listener = new View.OnClickListener() { // from class: X.04md
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ViewEventTracker.onViewClick(view);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view);
                        } else {
                            OperateMonitor.onClick(view, ViewOnClickListenerC1241204md.class.getName());
                            LIZ(this, view);
                        }
                    }

                    public static void LIZ(ViewOnClickListenerC1241204md viewOnClickListenerC1241204md, View view) {
                        String simpleName;
                        viewOnClickListenerC1241204md.getClass();
                        C1078120e3L.LIZIZ("cancel");
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(viewOnClickListenerC1241204md.toString());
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
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.not.me.CommentMergeAdapter$muteCommentNoticeAnyMore$1$1$2", "com_ss_android_ugc_aweme_notice_merge_CommentMergeAdapter$muteCommentNoticeAnyMore$1$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                };
                Intrinsics.checkNotNullParameter(listener, "listener");
                duxActionSheetBuilder.LJ = listener;
                duxActionSheetBuilder.build().show(supportFragmentManager, (String) null);
            }
        } else {
            Object obj2 = ((List) aCListenerS106S0300000_24.l0).get(i);
            FragmentActivity fragmentActivity3 = ((C1078030e3C) aCListenerS106S0300000_24.l1).B;
            if (fragmentActivity3 != null && (resources = fragmentActivity3.getResources()) != null) {
                string4 = resources.getString(R.string.__res_0x7f110fad);
            }
            if (Intrinsics.areEqual(obj2, string4)) {
                final C1078030e3C c1078030e3C2 = (C1078030e3C) aCListenerS106S0300000_24.l1;
                final Comment comment2 = (Comment) aCListenerS106S0300000_24.l2;
                if (c1078030e3C2.B != null) {
                    c1078030e3C2.LLLLZIL(comment2, false, c1078030e3C2.z, new InterfaceC1078140e3N() { // from class: X.0e3J
                        @Override // X.InterfaceC1078140e3N
                        public final void LIZ(Throwable th) {
                            C819590Vyk.LJFF(c1078030e3C2.B, th, R.string.__res_0x7f110af3);
                        }

                        @Override // X.InterfaceC1078140e3N
                        public final void success(boolean z) {
                            String awemeId;
                            if (z) {
                                DuxToast.showText(c1078030e3C2.B, R.string.__res_0x7f110af3);
                                return;
                            }
                            DuxToast.showText(c1078030e3C2.B, R.string.__res_0x7f110af6);
                            c1078030e3C2.LLLLZLL(comment2, false);
                            Object[] objArr = new Object[2];
                            Comment comment3 = comment2;
                            if (comment3 != null) {
                                awemeId = comment3.getAwemeId();
                            } else {
                                awemeId = null;
                            }
                            objArr[0] = awemeId;
                            objArr[1] = Boolean.FALSE;
                            EventBusWrapper.post(new C1051100dLl(10, objArr));
                        }
                    });
                }
            }
        }
        dialog.dismiss();
    }

    public ACListenerS106S0300000_24(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj2;
        this.l1 = obj3;
        this.l2 = obj;
    }
}
