package Y;

import X.AbstractC194740110t;
import X.C05NZ;
import X.C10X9;
import X.C10ZV;
import X.C1384205Nd;
import X.C19302210Wr;
import X.C19302310Ws;
import X.C19314610ab;
import X.C19358710hi;
import X.C19359710hs;
import X.C19401310oa;
import X.C19401410ob;
import X.C19442610vF;
import X.C430101f6;
import android.app.Activity;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.text.Editable;
import android.view.View;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.bizlogic.maintain.remark.dialog.RemarkEditDialogDelegate;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.livewallpaper.ui.LiveWallPaperPreviewActivity;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.guide.ProfileGuideBottomSheetDialogFragment;
import com.ss.android.ugc.aweme.profile.guide.ProfileGuideFillNicknameDialogFragment;
import com.ss.android.ugc.aweme.profile.guide.ProfileGuideFillUniqueIdDialogFragment;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.ui.BlackListActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes33.dex */
public class ACListenerS259S0200000_38 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) throws Resources.NotFoundException {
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
            case 8:
                onClick$8(this, dialogInterface, i);
                break;
            case 9:
                onClick$9(this, dialogInterface, i);
                break;
            case 10:
                onClick$10(this, dialogInterface, i);
                break;
            case 11:
                onClick$11(this, dialogInterface, i);
                break;
            case 12:
                onClick$12(this, dialogInterface, i);
                break;
            case 13:
                onClick$13(this, dialogInterface, i);
                break;
        }
    }

    public ACListenerS259S0200000_38(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ACListenerS259S0200000_38(X.C05NZ r2, X.C19314610ab r3, int r4) {
        /*
            r1 = this;
            r1.$t = r4
            if (r4 == 0) goto Ld
            r0 = r1
            r0.l0 = r2
            r0.l1 = r3
        L9:
            r0.<init>()
            return
        Ld:
            r0 = r1
            r0.l0 = r3
            r0.l1 = r2
            goto L9
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS259S0200000_38.<init>(X.05NZ, X.10ab, int):void");
    }

    public static final void onClick$0(ACListenerS259S0200000_38 aCListenerS259S0200000_38, DialogInterface dialogInterface, int i) {
        Function0<Unit> function0 = ((C19314610ab) aCListenerS259S0200000_38.l0).LIZIZ;
        if (function0 != null) {
            function0.invoke();
        }
        KeyboardUtils.dismissKeyboard(((C05NZ) aCListenerS259S0200000_38.l1).LIZ);
        dialogInterface.dismiss();
    }

    public static final void onClick$10(ACListenerS259S0200000_38 aCListenerS259S0200000_38, DialogInterface dialogInterface, int i) {
        BlackListActivity blackListActivity = (BlackListActivity) aCListenerS259S0200000_38.l0;
        User user = (User) aCListenerS259S0200000_38.l1;
        blackListActivity.getClass();
        PrivacyPermissionService.LIZIZ.LJJJLIIL(0, "隐私设置页", "点击取消按钮:不看Ta二次确认", BlackListActivity.X3(user));
    }

    public static final void onClick$4(ACListenerS259S0200000_38 aCListenerS259S0200000_38, DialogInterface dialogInterface, int i) {
        if (C19401310oa.LIZ[((ProfileGuideBottomSheetDialogFragment.QuitToastType) aCListenerS259S0200000_38.l0).ordinal()] == 1) {
            ((ProfileGuideFillNicknameDialogFragment) aCListenerS259S0200000_38.l1).mobAbandon();
            ((ProfileGuideFillNicknameDialogFragment) aCListenerS259S0200000_38.l1).dismiss(false);
        }
    }

    public static final void onClick$5(ACListenerS259S0200000_38 aCListenerS259S0200000_38, DialogInterface dialogInterface, int i) {
        if (C19401410ob.LIZ[((ProfileGuideBottomSheetDialogFragment.QuitToastType) aCListenerS259S0200000_38.l0).ordinal()] == 1) {
            ((ProfileGuideFillUniqueIdDialogFragment) aCListenerS259S0200000_38.l1).mobAbandon();
            ((ProfileGuideFillUniqueIdDialogFragment) aCListenerS259S0200000_38.l1).dismiss(false);
        }
    }

    public static final void onClick$7(ACListenerS259S0200000_38 aCListenerS259S0200000_38, DialogInterface dialog, int i) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        if (i == 0) {
            C10X9 c10x9 = (C10X9) aCListenerS259S0200000_38.l0;
            c10x9.i = true;
            ((C19442610vF) aCListenerS259S0200000_38.l1).LJIIIIZZ(c10x9.h);
        }
        dialog.dismiss();
    }

    public static final void onClick$8(ACListenerS259S0200000_38 aCListenerS259S0200000_38, DialogInterface dialogInterface, int i) {
        C10ZV c10zv = (C10ZV) aCListenerS259S0200000_38.l0;
        View view = (View) aCListenerS259S0200000_38.l1;
        if (i == 0) {
            c10zv.LJIIJJI(view);
        } else {
            c10zv.getClass();
        }
        dialogInterface.dismiss();
    }

    public static final void onClick$2(ACListenerS259S0200000_38 aCListenerS259S0200000_38, DialogInterface dialogInterface, int i) {
        ((RemarkEditDialogDelegate) aCListenerS259S0200000_38.l0).LIZLLL("cancel", "click");
        RemarkEditDialogDelegate remarkEditDialogDelegate = (RemarkEditDialogDelegate) aCListenerS259S0200000_38.l0;
        C1384205Nd c1384205Nd = (C1384205Nd) aCListenerS259S0200000_38.l1;
        remarkEditDialogDelegate.getClass();
        KeyboardUtils.dismissKeyboard(RemarkEditDialogDelegate.LIZ(c1384205Nd));
        dialogInterface.dismiss();
    }

    public static final void onClick$6(ACListenerS259S0200000_38 aCListenerS259S0200000_38, DialogInterface dialogInterface, int i) {
        String str;
        C19359710hs c19359710hs = (C19359710hs) aCListenerS259S0200000_38.l0;
        Activity activity = (Activity) aCListenerS259S0200000_38.l1;
        C19358710hi c19358710hi = c19359710hs.a;
        if (c19358710hi != null) {
            str = c19358710hi.LJI;
        } else {
            str = "";
        }
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(activity, "//following/clean");
        smartRouteBuildRoute.withParam("enter_from", str);
        smartRouteBuildRoute.open();
        dialogInterface.dismiss();
    }

    public static final void onClick$9(ACListenerS259S0200000_38 aCListenerS259S0200000_38, DialogInterface dialogInterface, int i) {
        BlackListActivity blackListActivity = (BlackListActivity) aCListenerS259S0200000_38.l0;
        User user = (User) aCListenerS259S0200000_38.l1;
        blackListActivity.getClass();
        PrivacyPermissionService.LIZIZ.LJJJLIIL(0, "隐私设置页", "点击确认按钮:不看Ta二次确认", BlackListActivity.X3(user));
        blackListActivity.p.LJ(1, user);
        blackListActivity.a4(user, "confirm_mute");
    }

    public static final void onClick$1(ACListenerS259S0200000_38 aCListenerS259S0200000_38, DialogInterface dialogInterface, int i) {
        String string;
        CharSequence hint;
        Editable text = ((C05NZ) aCListenerS259S0200000_38.l0).LIZ.getText();
        if (text != null) {
            string = text.toString();
        } else {
            string = null;
        }
        String str = "";
        if (string == null) {
            string = "";
        }
        C05NZ c05nz = (C05NZ) aCListenerS259S0200000_38.l0;
        if (string.length() == 0) {
            hint = c05nz.LIZ.getHint();
        } else {
            hint = string;
        }
        String string2 = hint.toString();
        Function1<String, Unit> function1 = ((C19314610ab) aCListenerS259S0200000_38.l1).LIZJ;
        if (function1 != null) {
            function1.invoke(string2);
        }
        ((C19314610ab) aCListenerS259S0200000_38.l1).getClass();
        Keva kevaLIZ = C430101f6.LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("greet_content_");
        sb.append((String) null);
        String strRelease = StringBuilderCache.release(sb);
        if (!StringsKt__StringsKt.isBlank(string)) {
            str = string;
        }
        kevaLIZ.storeString(strRelease, str);
        KeyboardUtils.dismissKeyboard(((C05NZ) aCListenerS259S0200000_38.l0).LIZ);
        dialogInterface.dismiss();
    }

    public static final void onClick$11(ACListenerS259S0200000_38 aCListenerS259S0200000_38, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        if (((LiveWallPaperPreviewActivity) aCListenerS259S0200000_38.l1).getResources().getString(R.string.__res_0x7f11230c).equals(((AbstractC194740110t) aCListenerS259S0200000_38.l0).LIZIZ(i))) {
            DmtDialog.Builder builder = new DmtDialog.Builder((LiveWallPaperPreviewActivity) aCListenerS259S0200000_38.l1);
            builder.setMessage(((LiveWallPaperPreviewActivity) aCListenerS259S0200000_38.l1).getResources().getString(R.string.__res_0x7f112319));
            builder.setPositiveButton(((LiveWallPaperPreviewActivity) aCListenerS259S0200000_38.l1).getResources().getString(R.string.__res_0x7f111e60), new ACListenerS566S0100000_47(aCListenerS259S0200000_38, 2));
            builder.setNegativeButton(((LiveWallPaperPreviewActivity) aCListenerS259S0200000_38.l1).getResources().getString(R.string.__res_0x7f110cca), (DialogInterface.OnClickListener) null);
            builder.create().showDefaultDialog();
        }
    }

    public static final void onClick$12(ACListenerS259S0200000_38 aCListenerS259S0200000_38, DialogInterface dialogInterface, int i) {
        String aid;
        PrivacyPermissionService.LIZIZ.LJJJLIIL(0, "长按面板", "点击确认按钮:不看Ta二次确认", ((User) aCListenerS259S0200000_38.l0).getUid());
        C19302210Wr c19302210Wr = (C19302210Wr) aCListenerS259S0200000_38.l1;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", ((C19302210Wr) aCListenerS259S0200000_38.l1).c);
        eventMapBuilderNewBuilder.appendParam("enter_method", ((C19302210Wr) aCListenerS259S0200000_38.l1).d);
        eventMapBuilderNewBuilder.appendParam("to_user_id", ((User) aCListenerS259S0200000_38.l0).getUid());
        Aweme aweme = ((C19302210Wr) aCListenerS259S0200000_38.l1).b;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        c19302210Wr.LIZ(eventMapBuilderNewBuilder);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("confirm_mute", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.privacy.longpress.LPPNotSeeHimAction", "com.ss.android.ugc.aweme.privacy.longpress.LPPNotSeeHimAction$doClick$1", "onClick", "(Landroid/content/DialogInterface;I)V", "0");
        ((C19302210Wr) aCListenerS259S0200000_38.l1).e.LJ(1, (User) aCListenerS259S0200000_38.l0);
    }

    public static final void onClick$13(ACListenerS259S0200000_38 aCListenerS259S0200000_38, DialogInterface dialogInterface, int i) {
        String aid;
        PrivacyPermissionService.LIZIZ.LJJJLIIL(0, "长按面板", "点击确认按钮:不看Ta二次确认", ((User) aCListenerS259S0200000_38.l0).getUid());
        C19302310Ws c19302310Ws = (C19302310Ws) aCListenerS259S0200000_38.l1;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", ((C19302310Ws) aCListenerS259S0200000_38.l1).c);
        eventMapBuilderNewBuilder.appendParam("enter_method", ((C19302310Ws) aCListenerS259S0200000_38.l1).d);
        eventMapBuilderNewBuilder.appendParam("to_user_id", ((User) aCListenerS259S0200000_38.l0).getUid());
        Aweme aweme = ((C19302310Ws) aCListenerS259S0200000_38.l1).b;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        c19302310Ws.LJ(eventMapBuilderNewBuilder);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("confirm_mute", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.privacy.longpress.NotSeeHimAction", "com.ss.android.ugc.aweme.privacy.longpress.NotSeeHimAction$doClick$1", "onClick", "(Landroid/content/DialogInterface;I)V", "0");
        ((C19302310Ws) aCListenerS259S0200000_38.l1).h.LJ(1, (User) aCListenerS259S0200000_38.l0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00e7  */
    /* JADX WARN: Type inference failed for: r0v32, types: [X.10YM] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onClick$3(Y.ACListenerS259S0200000_38 r10, android.content.DialogInterface r11, int r12) {
        /*
            Method dump skipped, instructions count: 240
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS259S0200000_38.onClick$3(Y.ACListenerS259S0200000_38, android.content.DialogInterface, int):void");
    }
}
