package Y;

import X.AbstractC21421318lc;
import X.C1075280dyl;
import X.C19GS;
import X.C21421118la;
import X.C21569919Mw;
import X.InterfaceC21569119Mo;
import android.content.DialogInterface;
import android.text.TextUtils;
import bolts.Task;
import com.bytedance.dux.dialog.alert.DuxAlertDialog;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.feed.chapter.ChapterListDialogFragment;
import com.ss.android.ugc.aweme.feed.chapter.ChapterRecommendListDialogFragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.sandbox.activity.BaseScanAuthActivity;
import com.ss.android.ugc.aweme.sandbox.activity.DebugSettingActivity;
import com.ss.android.ugc.aweme.sandbox.data.DevelopApp;
import com.ss.android.ugc.aweme.sandbox.dialog.BaseAuthRemindDialog;
import com.ss.android.ugc.aweme.sandbox.dialog.RemindLoginDialog;
import com.ss.android.ugc.aweme.sandbox.dialog.UnbindRemindDialog;
import com.ss.android.ugc.aweme.sandbox.net.BindAwemeUserResponse;
import com.ss.android.ugc.aweme.sandbox.net.DevelopModeApi;
import com.ss.android.ugc.aweme.xigua.DownloadXiGuaHelper;
import com.tt.miniapp.debug.DebugSettingHelper;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public class ACListenerS564S0100000_44 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l0;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.$t) {
            case 0:
                onClick$0(this, dialogInterface, i);
                break;
            case 1:
                onClick$1(this, dialogInterface, i);
                break;
            case 2:
                onClick$2(this, dialogInterface, i);
                break;
            case 3:
                onClick$3(this, dialogInterface, i);
                break;
            case 4:
                onClick$4(this, dialogInterface, i);
                break;
            case 5:
                onClick$5(this, dialogInterface, i);
                break;
            case 6:
                onClick$6(this, dialogInterface, i);
                break;
            case 7:
                onClick$7(this, dialogInterface, i);
                break;
        }
    }

    public ACListenerS564S0100000_44(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onClick$2(ACListenerS564S0100000_44 aCListenerS564S0100000_44, DialogInterface dialogInterface, int i) {
        ((C19GS) aCListenerS564S0100000_44.l0).LJIJJLI("live_toast_click_cancel");
        dialogInterface.dismiss();
    }

    public static final void onClick$7(ACListenerS564S0100000_44 aCListenerS564S0100000_44, DialogInterface dialogInterface, int i) {
        ((DownloadXiGuaHelper) aCListenerS564S0100000_44.l0).LIZLLL(2);
    }

    public static final void onClick$5(ACListenerS564S0100000_44 aCListenerS564S0100000_44, DialogInterface dialogInterface, int i) {
        ((DuxAlertDialog) ((RemindLoginDialog) aCListenerS564S0100000_44.l0).LIZIZ.getValue()).dismiss();
        ALog.i("RemindLoginDialog", "click reject");
    }

    public static final void onClick$0(ACListenerS564S0100000_44 aCListenerS564S0100000_44, DialogInterface dialogInterface, int i) {
        Aweme aweme = ((ChapterListDialogFragment) aCListenerS564S0100000_44.l0).aweme;
        if (aweme != null) {
            aweme.recommendChapterInfo = null;
        }
        IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
        if (iAwemeServiceLJIJI != null) {
            iAwemeServiceLJIJI.LLIIIZ(((ChapterListDialogFragment) aCListenerS564S0100000_44.l0).aweme);
        }
        dialogInterface.dismiss();
        ((ChapterListDialogFragment) aCListenerS564S0100000_44.l0).dismiss();
        ((ChapterListDialogFragment) aCListenerS564S0100000_44.l0).chapterDialogDismissBean.LIZ = 3;
    }

    public static final void onClick$1(ACListenerS564S0100000_44 aCListenerS564S0100000_44, DialogInterface dialogInterface, int i) {
        Aweme aweme = ((ChapterRecommendListDialogFragment) aCListenerS564S0100000_44.l0).aweme;
        if (aweme != null) {
            aweme.recommendChapterInfo = null;
        }
        IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
        if (iAwemeServiceLJIJI != null) {
            iAwemeServiceLJIJI.LLIIIZ(((ChapterRecommendListDialogFragment) aCListenerS564S0100000_44.l0).aweme);
        }
        dialogInterface.dismiss();
        ((ChapterRecommendListDialogFragment) aCListenerS564S0100000_44.l0).dismiss();
        ChapterRecommendListDialogFragment chapterRecommendListDialogFragment = (ChapterRecommendListDialogFragment) aCListenerS564S0100000_44.l0;
        C1075280dyl c1075280dyl = chapterRecommendListDialogFragment.chapterDialogDismissBean;
        c1075280dyl.LIZ = 3;
        Function2<? super Boolean, ? super C1075280dyl, Unit> function2 = chapterRecommendListDialogFragment.updateCallback;
        if (function2 != null) {
            function2.invoke(Boolean.FALSE, c1075280dyl);
        }
    }

    public static final void onClick$4(ACListenerS564S0100000_44 aCListenerS564S0100000_44, DialogInterface dialogInterface, int i) {
        ALog.i("BaseAuthRemindDialog", "click reject");
        ((DuxAlertDialog) ((BaseAuthRemindDialog) aCListenerS564S0100000_44.l0).LIZIZ.getValue()).dismiss();
        AbstractC21421318lc abstractC21421318lc = ((BaseAuthRemindDialog) aCListenerS564S0100000_44.l0).LIZ.e;
        if (abstractC21421318lc != null) {
            Task.callInBackground(new ACallableS431S0100000_44(abstractC21421318lc, 14));
        }
    }

    public static final void onClick$3(ACListenerS564S0100000_44 aCListenerS564S0100000_44, DialogInterface dialogInterface, int i) {
        ALog.i("BaseAuthRemindDialog", "click confirm");
        ((DuxAlertDialog) ((BaseAuthRemindDialog) aCListenerS564S0100000_44.l0).LIZIZ.getValue()).dismiss();
        AbstractC21421318lc abstractC21421318lc = ((BaseAuthRemindDialog) aCListenerS564S0100000_44.l0).LIZ.e;
        if (abstractC21421318lc != null) {
            Task.callInBackground(new ACallableS431S0100000_44(abstractC21421318lc, 13));
        }
        final BaseScanAuthActivity baseScanAuthActivity = ((BaseAuthRemindDialog) aCListenerS564S0100000_44.l0).LIZ;
        AbstractC21421318lc abstractC21421318lc2 = baseScanAuthActivity.e;
        abstractC21421318lc2.getClass();
        if (abstractC21421318lc2 instanceof C21421118la) {
            C21569919Mw c21569919MwLJ = C21569919Mw.LJ();
            InterfaceC21569119Mo interfaceC21569119Mo = new InterfaceC21569119Mo() { // from class: X.19Mm
                @Override // X.InterfaceC21569119Mo
                public final void onSuccess() {
                    baseScanAuthActivity.a4();
                }

                @Override // X.InterfaceC21569119Mo
                public final void onFail(int i2, String msg) {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    baseScanAuthActivity.Z3(i2);
                }
            };
            c21569919MwLJ.getClass();
            Task.callInBackground(new ACallableS137S0200000_44(abstractC21421318lc2, c21569919MwLJ, 15)).continueWith(new AContinuationS321S0200000_44(interfaceC21569119Mo, abstractC21421318lc2, 5), Task.UI_THREAD_EXECUTOR);
            return;
        }
        C21569919Mw c21569919MwLJ2 = C21569919Mw.LJ();
        InterfaceC21569119Mo interfaceC21569119Mo2 = new InterfaceC21569119Mo() { // from class: X.19Mn
            @Override // X.InterfaceC21569119Mo
            public final void onSuccess() {
                baseScanAuthActivity.a4();
            }

            @Override // X.InterfaceC21569119Mo
            public final void onFail(int i2, String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                baseScanAuthActivity.Z3(i2);
            }
        };
        c21569919MwLJ2.getClass();
        Task.callInBackground(new ACallableS431S0100000_44(abstractC21421318lc2, 33)).continueWith(new AContinuationS321S0200000_44(interfaceC21569119Mo2, abstractC21421318lc2, 6), Task.UI_THREAD_EXECUTOR);
    }

    public static final void onClick$6(ACListenerS564S0100000_44 aCListenerS564S0100000_44, DialogInterface dialogInterface, int i) {
        ((DuxAlertDialog) ((UnbindRemindDialog) aCListenerS564S0100000_44.l0).LIZIZ.getValue()).dismiss();
        C21569919Mw c21569919MwLJ = C21569919Mw.LJ();
        final String appId = ((UnbindRemindDialog) aCListenerS564S0100000_44.l0).LIZ.X3().getAppId();
        final boolean isSandbox = ((UnbindRemindDialog) aCListenerS564S0100000_44.l0).LIZ.X3().getIsSandbox();
        final UnbindRemindDialog unbindRemindDialog = (UnbindRemindDialog) aCListenerS564S0100000_44.l0;
        InterfaceC21569119Mo interfaceC21569119Mo = new InterfaceC21569119Mo() { // from class: X.19Mu
            @Override // X.InterfaceC21569119Mo
            public final void onSuccess() {
                DebugSettingActivity debugSettingActivity = unbindRemindDialog.LIZ;
                debugSettingActivity.getClass();
                C21569919Mw c21569919MwLJ2 = C21569919Mw.LJ();
                String appId2 = debugSettingActivity.X3().getAppId();
                c21569919MwLJ2.getClass();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("unBindSuccess, fromUser:");
                sb.append(true);
                ALog.d("DevelopManager", StringBuilderCache.release(sb));
                List<DevelopApp> listLIZJ = c21569919MwLJ2.LIZJ();
                Iterator<DevelopApp> it = listLIZJ.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    DevelopApp next = it.next();
                    if (TextUtils.equals(next.getAppId(), appId2)) {
                        listLIZJ.remove(next);
                        break;
                    }
                }
                DebugSettingHelper.getSpecificVersionSp(ApplicationHolder.getApplication()).edit().remove(appId2).apply();
                DebugSettingHelper.geDebugConsoleSp(ApplicationHolder.getApplication()).edit().remove(appId2).apply();
                debugSettingActivity.finish();
            }

            @Override // X.InterfaceC21569119Mo
            public final void onFail(int i2, String str) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("unbind user fail, code=");
                sb.append(i2);
                sb.append(", msg=");
                sb.append(str);
                ALog.e("UnbindRemindDialog", StringBuilderCache.release(sb));
            }
        };
        c21569919MwLJ.getClass();
        Task.callInBackground(new Callable<BindAwemeUserResponse>() { // from class: X.19Mv
            @Override // java.util.concurrent.Callable
            public final BindAwemeUserResponse call() {
                ALog.i("DevelopManager", "do unbind debug aweme user");
                return DevelopModeApi.LIZLLL(appId, isSandbox);
            }
        }).continueWith(new AContinuationS688S0100000_44(interfaceC21569119Mo, 11), Task.UI_THREAD_EXECUTOR);
        ALog.i("UnbindRemindDialog", "click confirm");
    }
}
