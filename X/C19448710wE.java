package X;

import Y.ACListenerS40S0100000_2;
import Y.AConsumerS125S0100000_38;
import Y.AFunctionS470S0100000_38;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.os.IBinder;
import android.os.Message;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.animation.PathInterpolatorCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.helios.statichook.window.WindowViewHook;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.bizlogic.maintain.remark.RemarkEditDialogConfig;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.profile.ProfileServiceImpl;
import com.ss.android.ugc.aweme.profile.model.BlockStruct;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS137S0101000_38;
import kotlin.jvm.internal.ALambdaS43S0001000_29;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10wE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19448710wE implements InterfaceC1254204oj, InterfaceC19444010vT, WeakHandler.IHandler {
    public final User a;
    public final Context b;
    public final View c;
    public final String d;
    public final String e;
    public final String f;
    public final C19448810wF g;
    public Function1<? super View, Unit> h;
    public final WeakHandler i;

    public final int LJ() {
        CommentService.LIZ.getClass();
        CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
        Context context = this.b;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        if (commentServiceLLLL.LJJII((FragmentActivity) context)) {
            return 2;
        }
        CommentService commentServiceLLLL2 = CommentServiceImpl.LLLL();
        Context context2 = this.b;
        Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        if (commentServiceLLLL2.LJJIJIL((FragmentActivity) context2)) {
            return 1;
        }
        return 0;
    }

    public final String LJII() {
        User user = this.a;
        if (user != null && user.getUserNotShow() == 2) {
            return AnonymousClass1164.LIZIZ.LJIJI().LIZLLL(this.a);
        }
        User user2 = this.a;
        if (user2 != null && user2.getUserNotShow() == 1) {
            return AnonymousClass1164.LIZIZ.LJIJI().LIZIZ(this.a);
        }
        return "";
    }

    public final String LJIIIIZZ() {
        User user = this.a;
        if (user != null && C192188100p.LIZ(1, user) == 1) {
            return AnonymousClass1164.LIZIZ.LJIJI().LJIIIZ(this.a);
        }
        User user2 = this.a;
        if (user2 != null && C192188100p.LIZ(1, user2) == 0) {
            return AnonymousClass1164.LIZIZ.LJIJI().LJIIZILJ(this.a);
        }
        return "";
    }

    @Override // X.InterfaceC19444010vT
    public final void show() {
        boolean z;
        float f;
        final C19448810wF c19448810wF = this.g;
        View parent = this.c;
        c19448810wF.getClass();
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (!c19448810wF.LJIILIIL) {
            c19448810wF.LJIILIIL = true;
            IBinder windowToken = parent.getWindowToken();
            Intrinsics.checkNotNullExpressionValue(windowToken, "getWindowToken(...)");
            if (c19448810wF.LJFF == null) {
                WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
                layoutParams.width = -1;
                layoutParams.height = -1;
                layoutParams.format = -3;
                layoutParams.type = 1000;
                layoutParams.token = windowToken;
                View view = new View(c19448810wF.LIZ);
                c19448810wF.LJFF = view;
                view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c19448810wF.LIZ, R.color.__res_0x7f060265));
                view.setFitsSystemWindows(false);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(c19448810wF, 1623));
                view.setOnKeyListener(new View.OnKeyListener() { // from class: X.10wJ
                    @Override // android.view.View.OnKeyListener
                    public final boolean onKey(View view2, int i, KeyEvent keyEvent) {
                        if (i == 4) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(c19448810wF);
                            return true;
                        }
                        return false;
                    }
                });
                WindowManager windowManager = c19448810wF.LIZLLL;
                View view2 = c19448810wF.LJFF;
                WindowViewHook.onWindowViewAdded(new Object[]{view2, layoutParams});
                windowManager.addView(view2, layoutParams);
            }
            int[] iArr = new int[2];
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(parent, iArr);
            int[] iArr2 = new int[2];
            iArr2[0] = (UIUtils.getScreenWidth(c19448810wF.LIZ) - UnitUtils.dp2px(8.0d)) - c19448810wF.LJI;
            if (UIUtils.getScreenHeight(c19448810wF.LIZ) - (iArr[1] + (parent.getHeight() + UnitUtils.dp2px(8.0d))) > c19448810wF.LJII) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                ImageView imageView = c19448810wF.LJIIJ;
                if (imageView != null) {
                    imageView.setVisibility(0);
                }
                ImageView imageView2 = c19448810wF.LJIIIZ;
                if (imageView2 != null) {
                    imageView2.setVisibility(8);
                }
                iArr2[1] = iArr[1] + parent.getHeight();
            } else {
                ImageView imageView3 = c19448810wF.LJIIJ;
                if (imageView3 != null) {
                    imageView3.setVisibility(8);
                }
                ImageView imageView4 = c19448810wF.LJIIIZ;
                if (imageView4 != null) {
                    imageView4.setVisibility(0);
                }
                iArr2[1] = (iArr[1] - c19448810wF.LJII) - (UnitUtils.dp2px(8.0d) * 3);
            }
            Pair pair = new Pair(iArr2, Boolean.valueOf(z));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(c19448810wF, parent, 0, ((int[]) pair.getFirst())[0], ((int[]) pair.getFirst())[1]);
            c19448810wF.LJIIL = ((Boolean) pair.getSecond()).booleanValue();
            boolean zBooleanValue = ((Boolean) pair.getSecond()).booleanValue();
            c19448810wF.getContentView().setPivotX(c19448810wF.LJI);
            View contentView = c19448810wF.getContentView();
            if (zBooleanValue) {
                f = 0.0f;
            } else {
                f = c19448810wF.LJII;
            }
            contentView.setPivotY(f);
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(c19448810wF.getContentView(), "scaleX", 0.0f, 1.0f);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(c19448810wF.getContentView(), "scaleY", 0.0f, 1.0f);
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(c19448810wF.getContentView(), "alpha", 0.0f, 1.0f);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3);
            animatorSet.setInterpolator(PathInterpolatorCompat.create(0.3f, 1.4f, 0.7f, 1.0f));
            animatorSet.setDuration(300L);
            animatorSet.start();
        }
    }

    @Override // X.InterfaceC19444010vT
    public final void LIZJ(int i) {
        int iLIZJ;
        if (i == R.id.bhn) {
            int iLIZJ2 = this.g.LIZJ(R.id.bhn);
            if (iLIZJ2 != -1) {
                this.g.LJ(iLIZJ2);
                return;
            }
            return;
        }
        if (i == R.id.bhm) {
            int iLIZJ3 = this.g.LIZJ(R.id.bhm);
            if (iLIZJ3 == -1) {
                return;
            }
            this.g.LJ(iLIZJ3);
            return;
        }
        if (i != R.id.bhi || (iLIZJ = this.g.LIZJ(R.id.bhi)) == -1) {
            return;
        }
        this.g.LJ(iLIZJ);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.graphics.drawable.Drawable LJFF(int r4) {
        /*
            r3 = this;
            com.bytedance.ies.abmock.SettingsManager r2 = com.bytedance.ies.abmock.SettingsManager.getInstance()
            java.lang.String r1 = "more_option_icon_replace_settings"
            r0 = 1
            boolean r0 = r2.getBooleanValue(r1, r0)
            r2 = 0
            if (r0 != 0) goto Lf
            return r2
        Lf:
            r0 = 2131365393(0x7f0a0e11, float:1.835065E38)
            if (r4 != r0) goto L40
            r0 = 2131242476(0x7f082dec, float:1.8101345E38)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L1b:
            if (r0 == 0) goto L30
            int r1 = r0.intValue()
            android.content.Context r0 = r3.b
            android.graphics.drawable.Drawable r0 = androidx.core.content.ContextCompat.getDrawable(r0, r1)
            if (r0 == 0) goto L30
            androidx.core.graphics.drawable.DrawableCompat.wrap(r0)
            android.graphics.drawable.Drawable r2 = r0.mutate()
        L30:
            android.content.Context r1 = r3.b
            int r0 = r3.LJIIIZ(r4)
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(r1, r0)
            if (r2 == 0) goto L3f
            androidx.core.graphics.drawable.DrawableCompat.setTint(r2, r0)
        L3f:
            return r2
        L40:
            r0 = 2131365387(0x7f0a0e0b, float:1.8350638E38)
            if (r4 != r0) goto L4d
            r0 = 2131242418(0x7f082db2, float:1.8101227E38)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            goto L1b
        L4d:
            r0 = 2131365388(0x7f0a0e0c, float:1.835064E38)
            if (r4 != r0) goto L30
            r0 = 2131242920(0x7f082fa8, float:1.8102245E38)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            goto L1b
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19448710wE.LJFF(int):android.graphics.drawable.Drawable");
    }

    public final int LJIIIZ(int i) {
        if (i != R.id.bhm && i != R.id.bhn && i != R.id.bhi) {
            if (i == R.id.bhj) {
                User user = this.a;
                if (user != null && user.getUserNotShow() == 2) {
                    int iLJ = LJ();
                    if (iLJ != 1) {
                        if (iLJ != 2) {
                            return R.color.TextReverse;
                        }
                        return R.color.TextPrimary;
                    }
                    return R.color.ConstTextInverse;
                }
                User user2 = this.a;
                if (user2 != null && user2.getUserNotShow() == 1) {
                    return R.color.__res_0x7f0601e7;
                }
                return -1;
            }
            if (i == R.id.bhk) {
                User user3 = this.a;
                if (user3 != null && C192188100p.LIZ(1, user3) == 1) {
                    int iLJ2 = LJ();
                    if (iLJ2 != 1) {
                        if (iLJ2 != 2) {
                            return R.color.TextReverse;
                        }
                        return R.color.TextPrimary;
                    }
                    return R.color.ConstTextInverse;
                }
                User user4 = this.a;
                if (user4 != null && C192188100p.LIZ(1, user4) == 0) {
                    return R.color.__res_0x7f0601e7;
                }
                return -1;
            }
            return -1;
        }
        int iLJ3 = LJ();
        if (iLJ3 != 1) {
            if (iLJ3 != 2) {
                return R.color.TextReverse;
            }
            return R.color.TextPrimary;
        }
        return R.color.ConstTextInverse;
    }

    @Override // X.InterfaceC19444010vT
    public final void LIZIZ(int i) {
        if (i == R.id.bhn) {
            if (this.g.LIZJ(R.id.bhn) == -1 && RelationService.INSTANCE.remarkNameService().LIZ(this.a)) {
                C19448810wF c19448810wF = this.g;
                C19449010wH c19449010wH = new C19449010wH();
                c19449010wH.LIZ = R.id.bhn;
                c19449010wH.LJ = LJIIIZ(R.id.bhn);
                c19449010wH.LIZIZ = LJI(R.id.bhn);
                c19449010wH.LIZJ = LJFF(R.id.bhn);
                String string = this.b.getString(R.string.__res_0x7f117b00);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                c19449010wH.LIZ(string);
                c19448810wF.LIZ(new C19448910wG(c19449010wH), 1);
                return;
            }
            return;
        }
        if (i == R.id.bhm) {
            if (IMProxy.get().isImReduction() || this.g.LIZJ(R.id.bhm) != -1) {
                return;
            }
            C19448810wF c19448810wF2 = this.g;
            C19449010wH c19449010wH2 = new C19449010wH();
            c19449010wH2.LIZ = R.id.bhm;
            c19449010wH2.LJ = LJIIIZ(R.id.bhm);
            c19449010wH2.LIZIZ = LJI(R.id.bhm);
            String string2 = this.b.getString(R.string.__res_0x7f116c9c);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            c19449010wH2.LIZ(string2);
            c19448810wF2.LIZ(new C19448910wG(c19449010wH2), 0);
            return;
        }
        if (i != R.id.bhi || this.g.LIZJ(R.id.bhi) != -1) {
            return;
        }
        C19448810wF c19448810wF3 = this.g;
        C19449010wH c19449010wH3 = new C19449010wH();
        c19449010wH3.LIZ = R.id.bhi;
        c19449010wH3.LJ = LJIIIZ(R.id.bhi);
        c19449010wH3.LIZIZ = LJI(R.id.bhi);
        c19449010wH3.LIZJ = LJFF(R.id.bhi);
        String string3 = this.b.getString(R.string.__res_0x7f110fa9);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        c19449010wH3.LIZ(string3);
        c19448810wF3.LIZ(new C19448910wG(c19449010wH3), 1);
    }

    public final int LJI(int i) {
        if (i == R.id.bhm) {
            int iLJ = LJ();
            if (iLJ != 1) {
                if (iLJ != 2) {
                    return R.drawable.__res_0x7f08089b;
                }
                return R.drawable.__res_0x7f080899;
            }
            return R.drawable.__res_0x7f08089a;
        }
        if (i == R.id.bhn) {
            int iLJ2 = LJ();
            if (iLJ2 != 1) {
                if (iLJ2 != 2) {
                    return R.drawable.__res_0x7f080896;
                }
                return R.drawable.__res_0x7f080894;
            }
            return R.drawable.__res_0x7f080895;
        }
        if (i == R.id.bhi) {
            int iLJ3 = LJ();
            if (iLJ3 != 1) {
                if (iLJ3 != 2) {
                    return R.drawable.__res_0x7f08080a;
                }
                return R.drawable.__res_0x7f080808;
            }
            return R.drawable.__res_0x7f080809;
        }
        if (i == R.id.bhj) {
            User user = this.a;
            if (user != null && user.getUserNotShow() == 2) {
                int iLJ4 = LJ();
                if (iLJ4 != 1) {
                    if (iLJ4 != 2) {
                        return R.drawable.__res_0x7f08089f;
                    }
                    return R.drawable.__res_0x7f08089d;
                }
                return R.drawable.__res_0x7f08089e;
            }
            User user2 = this.a;
            if (user2 != null && user2.getUserNotShow() == 1) {
                return R.drawable.__res_0x7f08081e;
            }
            return -1;
        }
        if (i == R.id.bhk) {
            User user3 = this.a;
            if (user3 != null && user3.getUserNotShow() == 2) {
                int iLJ5 = LJ();
                if (iLJ5 != 1) {
                    if (iLJ5 != 2) {
                        return R.drawable.__res_0x7f08089f;
                    }
                    return R.drawable.__res_0x7f08089d;
                }
                return R.drawable.__res_0x7f08089e;
            }
            User user4 = this.a;
            if (user4 != null && user4.getUserNotShow() == 1) {
                return R.drawable.__res_0x7f08081e;
            }
            return -1;
        }
        return -1;
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        Object obj;
        if (message != null) {
            obj = message.obj;
        } else {
            obj = null;
        }
        if (obj instanceof ApiServerException) {
            ApiServerException apiServerException = (ApiServerException) obj;
            if (!TextUtils.isEmpty(apiServerException.getErrorMsg())) {
                DmtToast.makeNegativeToast(AppContextManager.INSTANCE.getApplicationContext(), apiServerException.getErrorMsg()).show();
                return;
            } else {
                DmtToast.makeNegativeToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f11167f).show();
                return;
            }
        }
        if (obj instanceof Exception) {
            DmtToast.makeNegativeToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f11b48d).show();
            return;
        }
        if (!(obj instanceof BlockStruct)) {
            return;
        }
        int blockStatus = ((BlockStruct) obj).getBlockStatus();
        if (blockStatus != 0) {
            if (blockStatus == 1) {
                User user = this.a;
                if (user != null) {
                    user.setUserNotShow(2);
                }
                DmtToast.makePositiveToast(AppContextManager.INSTANCE.getApplicationContext(), this.b.getString(R.string.__res_0x7f110948, AnonymousClass1164.LIZIZ.LJIJI().LIZIZ(this.a))).show();
            }
        } else {
            User user2 = this.a;
            if (user2 != null) {
                user2.setUserNotShow(1);
            }
            DmtToast.makePositiveToast(AppContextManager.INSTANCE.getApplicationContext(), this.b.getString(R.string.__res_0x7f11093b, AnonymousClass1164.LIZIZ.LJIJI().LIZIZ(this.a))).show();
        }
        this.g.LJI(R.id.bhj, LJIIIZ(R.id.bhj), LJI(R.id.bhj), LJII());
    }

    @Override // X.InterfaceC1254204oj
    public final void LIZ(View v) {
        int i;
        Intrinsics.checkNotNullParameter(v, "v");
        if (this.h != null) {
            int id = v.getId();
            if (id != R.id.bhm && id != R.id.bhn && id != R.id.bhi) {
                if (id == R.id.bhj) {
                    String str = this.d;
                    String enterFrom = this.e;
                    User user = this.a;
                    String str2 = this.f;
                    Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                    if (user != null) {
                        int userNotShow = user.getUserNotShow();
                        if (userNotShow != 1) {
                            if (userNotShow == 2) {
                                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                                eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
                                eventMapBuilderNewBuilder.appendParam("previous_page", str);
                                eventMapBuilderNewBuilder.appendParam("to_user_id", user.getUid());
                                eventMapBuilderNewBuilder.appendParam("is_friend", ObjectExtKt.toInt(C1DCZ.LIZIZ.LIZ().LJI(user, "click_exclude")));
                                TrackerAttributionWrapper.mobClickHelperOnEventV3("click_unexclude", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.statistics.CommentActionStatistics", "com.ss.android.ugc.aweme.comment.statistics.CommentActionStatistics", "sendBlockOtherSee", "(Ljava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/aweme/profile/model/User;Ljava/lang/String;)V", "0");
                            }
                        } else {
                            EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                            eventMapBuilderNewBuilder2.appendParam("enter_from", enterFrom);
                            eventMapBuilderNewBuilder2.appendParam("previous_page", str);
                            eventMapBuilderNewBuilder2.appendParam("enter_method", str2);
                            eventMapBuilderNewBuilder2.appendParam("to_user_id", user.getUid());
                            eventMapBuilderNewBuilder2.appendParam("is_friend", ObjectExtKt.toInt(C1DCZ.LIZIZ.LIZ().LJI(user, "click_exclude")));
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("click_exclude", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.comment.statistics.CommentActionStatistics", "com.ss.android.ugc.aweme.comment.statistics.CommentActionStatistics", "sendBlockOtherSee", "(Ljava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/aweme/profile/model/User;Ljava/lang/String;)V", "0");
                        }
                    }
                    C10WS c10ws = new C10WS();
                    c10ws.LIZ = this.d;
                    c10ws.LIZIZ = this.e;
                    c10ws.LIZJ = this.f;
                    c10ws.LJ = 32;
                    c10ws.LIZLLL = true;
                    User user2 = this.a;
                    if (user2 != null) {
                        ProfileServiceImpl.LIZ().showBlockSeeMeDialogForCustom(this.b, user2, this.i, null, null, c10ws);
                    }
                } else if (id == R.id.bhk) {
                    User user3 = this.a;
                    if (user3 != null && C192188100p.LIZ(1, user3) == 1) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    int i2 = 1 ^ i;
                    Observable.just(this.a).map(new AFunctionS470S0100000_38(new ALambdaS43S0001000_29(i2, 6), 7)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS137S0101000_38(this, i2, 0), 34), new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(this, 227), 34));
                } else {
                    return;
                }
            } else {
                Function1<? super View, Unit> function1 = this.h;
                if (function1 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mICommentMoreSelectAction");
                    function1 = null;
                }
                function1.invoke(v);
            }
        }
        this.g.LIZIZ();
    }

    @Override // X.InterfaceC19444010vT
    public final void LIZLLL(User user, TextView view, String str, String str2) {
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(view, "view");
        if (ObjectExtKt.tryAsFragmentActivity(view.getContext()) != null) {
            RemarkEditDialogConfig.Builder builder = new RemarkEditDialogConfig.Builder();
            builder.LIZ = user;
            RemarkEditDialogConfig remarkEditDialogConfigLIZ = builder.LIZ();
            C854750XYg c854750XYg = new C854750XYg();
            c854750XYg.LIZ = str;
            c854750XYg.LIZIZ = "";
            c854750XYg.LIZJ = str2;
            RelationService.INSTANCE.socialProfileService().LIZIZ(remarkEditDialogConfigLIZ, c854750XYg.LIZ());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0149  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C19448710wE(com.ss.android.ugc.aweme.profile.model.User r7, android.content.Context r8, android.view.View r9, java.lang.String r10, boolean r11, java.lang.String r12) {
        /*
            Method dump skipped, instructions count: 406
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19448710wE.<init>(com.ss.android.ugc.aweme.profile.model.User, android.content.Context, android.view.View, java.lang.String, boolean, java.lang.String):void");
    }
}
