package X;

import X.C0MI7;
import X.C1105170eky;
import Y.ACListenerS32S0200000_19;
import Y.AContinuationS687S0100000_42;
import Y.AObjectS191S0200000_19;
import Y.AObjectS331S0100000_42;
import Y.AObjectS64S1100000_42;
import Y.ARunnableS378S0100000_42;
import android.animation.ObjectAnimator;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.core.widget.ImageViewCompat;
import androidx.fragment.app.FragmentActivity;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.GoldBoosterKtxKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.experiment.FollowTabRedPointStableOpt;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.homepage.touch.IMsgReachService;
import com.ss.android.ugc.aweme.homepage.touch.ab.MsgReachFrameConfigAB;
import com.ss.android.ugc.aweme.im.NotificationManager;
import com.ss.android.ugc.aweme.im.service.INotificationManager;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.notice.NoticeCountServiceImpl;
import com.ss.android.ugc.aweme.setting.ab.NoticeSettingsPageSubtitleConfig;
import com.ss.android.ugc.aweme.setting.ab.PushSettingPermissionGuideSettings;
import com.ss.android.ugc.aweme.setting.api.PushPermissionGuidePuller;
import com.ss.android.ugc.aweme.setting.model.PushPermissionGuideDialogData;
import com.ss.android.ugc.aweme.setting.serverpush.model.PushSettings;
import com.ss.android.ugc.aweme.setting.serverpush.pushsettings.UpdateLivePushOpenEvent;
import com.ss.android.ugc.aweme.setting.ui.SettingBottomPushCheckDialog;
import com.ss.android.ugc.aweme.story2.NoticeSettingsPageChoosePanelItemTextConfig;
import com.ss.android.ugc.aweme.story2.NoticeSettingsPageChosenItemTextConfig;
import com.ss.android.ugc.aweme.story2.NoticeSettingsPageNoneItemConfirmDialogConfirmBtnTextConfig;
import com.ss.android.ugc.aweme.story2.NoticeSettingsPageNoneItemConfirmDialogDescTextConfig;
import com.ss.android.ugc.aweme.story2.NoticeSettingsPageNoneItemConfirmDialogTitleTextConfig;
import com.ss.android.ugc.aweme.story2.NoticeSettingsPageOnlyFriendItemConfirmDialogDescTextConfig;
import com.ss.android.ugc.aweme.task.core.api.IUploadCallback;
import com.ss.android.ugc.aweme.task.core.impl.TaskServiceImpl;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.awemepushapi.PermissionType;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import t.TimonTransmit;

/* renamed from: X.15i2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public class C20634715i2 extends AmeBaseFragment implements C0W5M, C0W6B {
    public static final int[] H2 = {3, 0, 1, 2};
    public CommonItemView A;
    public CommonItemView B;
    public View C;
    public CommonItemView D;
    public CommonItemView E;
    public CommonItemView F;
    public CommonItemView G;
    public CommonItemView H;
    public View H0;
    public List<String> H1;
    public CommonItemView I;

    /* renamed from: J, reason: collision with root package name */
    public CommonItemView f4205J;
    public CommonItemView K;
    public CommonItemView L;
    public View L0;
    public String L1;
    public CommonItemView M;
    public CommonItemView N;

    /* renamed from: O, reason: collision with root package name */
    public CommonItemView f4206O;
    public CommonItemView P;
    public LinearLayout P0;
    public CommonItemView Q;
    public CommonItemView R;
    public CommonItemView S;
    public CommonItemView T;
    public CommonItemView U;
    public CommonItemView V;
    public ScrollView V0;
    public CommonItemView W;

    /* renamed from: X, reason: collision with root package name */
    public CommonItemView f4207X;

    /* renamed from: Y, reason: collision with root package name */
    public CommonItemView f4208Y;
    public CommonItemView Z;
    public View b1;
    public DuxTextView c;
    public TextView d;
    public LinearLayout e;
    public DmtTextView f;
    public LinearLayout g;
    public DuxTextView g1;
    public DmtTextView h;
    public LinearLayout j;
    public DmtTextView k;
    public LinearLayout l;

    /* renamed from: m, reason: collision with root package name */
    public DmtTextView f4209m;
    public DmtTextView n;
    public LinearLayout o;
    public LinearLayout p;
    public DuxTextView p1;
    public LinearLayout q;
    public LinearLayout r;
    public LinearLayout s;

    /* renamed from: t, reason: collision with root package name */
    public LinearLayout f4210t;
    public LinearLayout u;
    public DuxTextView u1;
    public LinearLayout v;
    public DuxTextView v1;
    public CommonItemView w;
    public CommonItemView x;
    public C0W5K x1;
    public CommonItemView y;
    public C0W6I y1;
    public CommonItemView z;
    public final Map<String, Integer> C1 = new HashMap();
    public boolean P1 = false;
    public int T1 = -1;
    public PushPermissionGuideDialogData V1 = null;
    public final Set<String> b2 = new HashSet();
    public final Set<View> g2 = new HashSet();
    public final C777602u3 p2 = (C777602u3) NoticeSettingsPageSubtitleConfig.LIZ.getValue();
    public boolean u2 = false;
    public boolean v2 = true;
    public boolean x2 = false;
    public boolean y2 = false;
    public final RunnableC20634815i3 C2 = new Runnable() { // from class: X.15i3
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            View view = this.a.L0;
            if (view != null) {
                ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(view, "backgroundAlpha", 255, 0);
                objectAnimatorOfInt.setDuration(250L);
                objectAnimatorOfInt.start();
            }
        }
    };
    public final RunnableC20634915i4 G2 = new Runnable() { // from class: X.15i4
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            View view = this.a.L0;
            if (view != null) {
                ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(view, "backgroundAlpha", 0, 255);
                objectAnimatorOfInt.setDuration(250L);
                objectAnimatorOfInt.start();
            }
        }
    };

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/setting/serverpush/v3/NoticeSettingManagerFragmentV3";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "NoticeSettingManagerFragmentV3";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.aweme.base.api.IBindEventBus
    public final boolean isRegisterEventBus() {
        return true;
    }

    @Override // X.C0W6B
    public final void onChangeFailed() {
        DuxToast.showToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f116154, (Drawable) null);
    }

    @Override // X.C0W6B
    public final void onChangeSuccess() {
        this.x1.sendRequest(new Object[0]);
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        TimonTransmit.android_view_View_removeCallbacks(this.V0, this.C2);
        TimonTransmit.android_view_View_removeCallbacks(this.V0, this.G2);
        super.onDestroyView();
        this.x1.unBindView();
    }

    public final boolean vV() {
        Integer num = (Integer) ((HashMap) this.C1).get("receive_push_range");
        if (num == null) {
            return false;
        }
        int iIntValue = num.intValue();
        if (iIntValue != 1 && iIntValue != 2 && iIntValue != 3 && iIntValue != 0) {
            return false;
        }
        return true;
    }

    public final void zV() {
        LinearLayout linearLayout = this.e;
        if (linearLayout != null) {
            xV(linearLayout, uV(this.f));
        }
        LinearLayout linearLayout2 = this.g;
        if (linearLayout2 != null) {
            xV(linearLayout2, uV(this.h));
        }
        LinearLayout linearLayout3 = this.j;
        if (linearLayout3 != null) {
            xV(linearLayout3, uV(this.k));
        }
        LinearLayout linearLayout4 = this.l;
        if (linearLayout4 != null) {
            xV(linearLayout4, uV(this.f4209m));
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        PushPermissionGuideDialogData pushPermissionGuideDialogData;
        super.onResume();
        this.P1 = false;
        if (C0HDD.LIZJ(getContext()) && this.T1 != -1 && (pushPermissionGuideDialogData = this.V1) != null) {
            Map<String, String> map = C0W50.LIZ;
            C0W50.LIZIZ(pushPermissionGuideDialogData.getResponse(), this.T1, "open");
            this.T1 = -1;
            this.V1 = null;
        }
        String str = this.L1;
        if (str != null && str.equals("item_familiar_unread_dot_notice")) {
            TimonTransmit.android_view_View_post(this.V0, new ARunnableS378S0100000_42(this, 23));
            TimonTransmit.android_view_View_postDelayed(this.V0, this.C2, 500L);
            TimonTransmit.android_view_View_postDelayed(this.V0, this.G2, 4750L);
        }
    }

    public static String uV(DmtTextView dmtTextView) {
        if (dmtTextView == null) {
            return "";
        }
        return dmtTextView.getText().toString();
    }

    @Override // X.C0W5M
    public final void onFailed(Exception exc) {
        DuxToast.showToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f116154, (Drawable) null);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onReceiveUpdateLivePushOpenEvent(UpdateLivePushOpenEvent updateLivePushOpenEvent) throws Resources.NotFoundException {
        if (updateLivePushOpenEvent == null) {
            return;
        }
        boolean zIsLivePushOpen = updateLivePushOpenEvent.isLivePushOpen();
        GV(zIsLivePushOpen ? 1 : 0, this.f4206O, "update_live_push");
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onReceiveUpdateVideoPushOpenEvent(C2007907n0 c2007907n0) throws Resources.NotFoundException {
        if (c2007907n0 == null) {
            return;
        }
        GV(c2007907n0.LIZ, this.f4206O, "update_live_push");
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onReceiveUpdateWhenToPushOpenEvent(C2008007n1 c2008007n1) {
        if (c2008007n1 == null) {
            return;
        }
        int i = c2008007n1.LIZ;
        CommonItemView commonItemView = this.Z;
        int i2 = 1;
        if (i != 0 && i != 1) {
            i2 = 0;
        }
        HV(i2, commonItemView);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v58, types: [java.lang.Long] */
    @Override // X.C0W5M
    public final void onSuccess(PushSettings pushSettings) throws Resources.NotFoundException {
        boolean z;
        int i;
        int i2;
        int i3;
        boolean z2;
        int iLLJL;
        boolean z3;
        boolean z4;
        int i4;
        int i5;
        boolean z5;
        Integer num;
        final String str;
        Object obj;
        Bundle arguments;
        String strValueOf;
        Integer numValueOf = Integer.valueOf(pushSettings.LLLZ());
        boolean z6 = false;
        if (numValueOf != null) {
            zV();
            if (numValueOf.intValue() == 0) {
                AV(this.l, uV(this.f4209m));
            } else if (numValueOf.intValue() == 1) {
                AV(this.e, uV(this.f));
            } else if (numValueOf.intValue() == 2) {
                AV(this.g, uV(this.h));
            } else if (numValueOf.intValue() == 3) {
                AV(this.j, uV(this.k));
            }
            if (((HashMap) this.C1).get("receive_push_range") != numValueOf) {
                ((HashMap) this.C1).put("receive_push_range", numValueOf);
                if (this.P1) {
                    Map<String, String> map = C0W50.LIZ;
                    C0W50.LIZ(numValueOf.intValue(), "receive_push_range");
                }
                boolean z7 = this.v2;
                if (!this.u2 && (arguments = getArguments()) != null) {
                    String string = arguments.getString("token");
                    final String string2 = arguments.getString("activity_id");
                    if (string != null && !string.isEmpty()) {
                        this.v2 = false;
                        if (numValueOf.intValue() != 1 && numValueOf.intValue() != 2 && numValueOf.intValue() != 3) {
                            if (z7 && getContext() != null) {
                                DuxToast.showText(getContext(), "打开来自朋友的通知，即可完成任务");
                            }
                        } else {
                            this.u2 = true;
                            final AObjectS331S0100000_42 aObjectS331S0100000_42 = new AObjectS331S0100000_42(this, 7);
                            HashMap map2 = new HashMap();
                            map2.put("token", string);
                            if (string2 == null) {
                                strValueOf = Long.valueOf(System.currentTimeMillis());
                            } else {
                                strValueOf = string2;
                            }
                            map2.put("unique_id", strValueOf);
                            TaskServiceImpl.LJJII().LJJIFFI(map2, new IUploadCallback() { // from class: com.ss.android.ugc.aweme.setting.serverpush.utils.IncentiveTaskUploadUtils$uploadTask$1
                                @Override // com.ss.android.ugc.aweme.task.core.api.IUploadCallback
                                public final void LIZ(Integer num2, List list, List list2, boolean z8) {
                                }

                                @Override // com.ss.android.ugc.aweme.task.core.api.IUploadCallback
                                public final void uploadTaskResult2(final boolean z8, List<String> list, List<C1105170eky> list2, final Integer num2, final String str2) {
                                    final String str3 = string2;
                                    final Function1<Boolean, Unit> function1 = aObjectS331S0100000_42;
                                    GoldBoosterKtxKt.LIZ(new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.setting.serverpush.utils.IncentiveTaskUploadUtils$uploadTask$1$uploadTaskResult2$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        /* JADX WARN: Multi-variable type inference failed */
                                        {
                                            super(0);
                                        }

                                        @Override // kotlin.jvm.functions.Function0
                                        public /* bridge */ /* synthetic */ Unit invoke() {
                                            if (z8) {
                                                StringBuilder sb = StringBuilderCache.get();
                                                sb.append("IncentiveTaskUploadUtils, 上报成功, taskId = ");
                                                sb.append(str3);
                                                C0MI7.LIZ(StringBuilderCache.release(sb));
                                                Function1<Boolean, Unit> function12 = function1;
                                                if (function12 != null) {
                                                    function12.invoke(Boolean.TRUE);
                                                }
                                            } else {
                                                Function1<Boolean, Unit> function13 = function1;
                                                if (function13 != null) {
                                                    function13.invoke(Boolean.FALSE);
                                                }
                                                if (IMExtensionsKt.isNonNullOrEmpty(str2)) {
                                                    DuxToast.showToast(AppContextManager.INSTANCE.getApplicationContext(), str2, 0);
                                                }
                                                StringBuilder sb2 = StringBuilderCache.get();
                                                sb2.append("IncentiveTaskUploadUtils, 上报失败, taskId = ");
                                                sb2.append(str3);
                                                sb2.append(", shareFailCode = ");
                                                sb2.append(num2);
                                                sb2.append(", message = ");
                                                sb2.append(str2);
                                                C0MI7.LIZ(StringBuilderCache.release(sb2));
                                            }
                                            return Unit.INSTANCE;
                                        }
                                    });
                                }
                            }, "https://activity-ag.awemeughun.com", "/aweme/ug/task/do_action");
                        }
                    }
                }
            }
        }
        GV(pushSettings.LJLLL(), this.w, "digg_push");
        GV(pushSettings.LJLJJLL(), this.x, "collect_push");
        GV(pushSettings.LJLJLLL(), this.y, "comment_push");
        GV(pushSettings.LLLLLL(), this.z, "mention_push");
        GV(pushSettings.LLJILJILJ(), this.A, "follow_push");
        GV(pushSettings.LLLLLJLJLL(), this.B, "mate_apply_push");
        if (pushSettings.LLIIL() == 1) {
            z = true;
        } else {
            z = false;
        }
        boolean disableProfileVisitor = C112O.LIZJ.getDisableProfileVisitor();
        C19512111Fk c19512111Fk = C19512111Fk.LIZIZ;
        boolean zShowProfileVisitorSwitch = c19512111Fk.showProfileVisitorSwitch(AccountProxyService.userService().getCurUser(), true);
        if ((z && !disableProfileVisitor && zShowProfileVisitorSwitch) || C821460W4f.LIZ()) {
            this.C.setVisibility(0);
            C0MI7.LIZ("NoticeSettingManagerFragment#updateBrowserAndProfileVisitorState: itemPushProfileVisitor.setVisible");
            HV(pushSettings.LLIIIILZ(), this.C);
        }
        HV(pushSettings.LLJJI(), this.D);
        int i6 = 8;
        if (pushSettings.LLII() == 0) {
            this.D.setVisibility(8);
        }
        HV(pushSettings.LLLLZIL(), this.E);
        if (!PlatformAbility.LIZIZ.getSettings().LJIILJJIL()) {
            HV(pushSettings.LLJLILLLLZIIL(), this.F);
            HV(pushSettings.LLJLIL(), this.G);
            HV(pushSettings.LLJLL(), this.H);
            HV(pushSettings.LLJZIJLIL(), this.I);
            int iLLJLLL = pushSettings.LLJLLL();
            if (iLLJLLL == 0 || iLLJLLL == 1) {
                i6 = 0;
            }
            this.K.setVisibility(i6);
            if (C821460W4f.LIZ()) {
                this.K.setVisibility(0);
            }
            HV(iLLJLLL, this.K);
        }
        HV(pushSettings.LLJJJJJIL(), this.L);
        HV(pushSettings.LLLLJ(), this.M);
        GV(pushSettings.l(), this.N, "update_video_push");
        GV(pushSettings.k(), this.f4206O, "update_live_push");
        HV(pushSettings.LLLZIIL(), this.P);
        HV(pushSettings.LLLZIL(), this.Q);
        HV(pushSettings.LLLZI(), this.R);
        HV(pushSettings.m(), this.S);
        HV(pushSettings.LJJLIIIJLJLI(), this.T);
        HV(pushSettings.LLZZZIL(), this.U);
        if ((C01AS.LIZ || C012U.LIZ) && !c19512111Fk.multiAccountReverseCloseEntrance2()) {
            HV(pushSettings.LLJJLIIIJLLLLLLLZ(), this.V);
        }
        HV(pushSettings.LLJ(), this.W);
        HV(pushSettings.n(), this.f4207X);
        HV(pushSettings.LLLLZI(), this.f4208Y);
        int iQ = pushSettings.q();
        CommonItemView commonItemView = this.Z;
        if (iQ != 0 && iQ != 1) {
            i = 0;
        } else {
            i = 1;
        }
        HV(i, commonItemView);
        FV(pushSettings.LLJILJIL(), this.H0);
        boolean zLJIIIZ = ((CommonItemView) this.H0).LJIIIZ();
        C2397141Ilx.LIZIZ.LJJIII().LJII(zLJIIIZ ? 1 : 0);
        if (zLJIIIZ) {
            NoticeCountServiceImpl.LIZIZ().pullUnReadSocialCount(new BDNetworkTagContextProviderAdapter(), !FollowTabRedPointStableOpt.LIZ(), 0);
            if (MsgReachFrameConfigAB.LIZ()) {
                IMsgReachService.l1.LJIIJ(C1021740caP.LIZJ, null);
            }
        }
        FV(pushSettings.LLILZIL(), this.L0);
        FamiliarTabService.INSTANCE.dotService().LJIL(Integer.valueOf(((CommonItemView) this.L0).LJIIIZ() ? 1 : 0));
        INotificationManager iNotificationManagerLIZ = NotificationManager.LIZ();
        if (pushSettings.LLZZ() == 0) {
            i2 = 0;
        } else {
            i2 = 1;
        }
        iNotificationManagerLIZ.LJJJI(Integer.valueOf(i2));
        INotificationManager iNotificationManagerLIZ2 = NotificationManager.LIZ();
        if (pushSettings.q() <= 1 && pushSettings.LLLLIL() != 0) {
            i3 = 1;
        } else {
            i3 = 0;
        }
        iNotificationManagerLIZ2.LJIL(Integer.valueOf(i3));
        C0W6O c0w6o = C0W6O.a;
        if (pushSettings.LLLLIL() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        C0W6O.b = z2;
        INotificationManager iNotificationManagerLIZ3 = NotificationManager.LIZ();
        if (pushSettings.q() > 1) {
            iLLJL = 0;
        } else {
            iLLJL = pushSettings.LLJL();
        }
        iNotificationManagerLIZ3.LJJIJIIJI(Integer.valueOf(iLLJL));
        INotificationManager iNotificationManagerLIZ4 = NotificationManager.LIZ();
        if (pushSettings.q() <= 1 && pushSettings.LLJLILLLLZIIL() == 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        iNotificationManagerLIZ4.LJIILJJIL(z3);
        INotificationManager iNotificationManagerLIZ5 = NotificationManager.LIZ();
        if (pushSettings.q() <= 1 && pushSettings.LLJLIL() == 1) {
            z4 = true;
        } else {
            z4 = false;
        }
        iNotificationManagerLIZ5.LJJIJLIJ(z4);
        INotificationManager iNotificationManagerLIZ6 = NotificationManager.LIZ();
        if (pushSettings.LLLZ() == 0) {
            i4 = 0;
        } else {
            i4 = 1;
        }
        iNotificationManagerLIZ6.LJIIJJI(Integer.valueOf(i4));
        INotificationManager iNotificationManagerLIZ7 = NotificationManager.LIZ();
        if (pushSettings.LLJIJIL() == 0) {
            i5 = 0;
        } else {
            i5 = 1;
        }
        iNotificationManagerLIZ7.LJJJJIZL(Integer.valueOf(i5));
        NotificationManager.LIZ().LJIILL(Integer.valueOf(pushSettings.LLJJI()));
        INotificationManager iNotificationManagerLIZ8 = NotificationManager.LIZ();
        if (pushSettings.LLJZ() == 1) {
            z5 = true;
        } else {
            z5 = false;
        }
        iNotificationManagerLIZ8.LJJIIZI(z5);
        if (!C0HDD.LIZJ(getContext()) && ((Boolean) PushSettingPermissionGuideSettings.LIZ.getValue()).booleanValue() && (num = (Integer) ((HashMap) this.C1).get("receive_push_range")) != null) {
            Bundle arguments2 = getArguments();
            if (arguments2 != null && arguments2.getBoolean("force_show_guide", false) && !this.x2) {
                z6 = true;
            }
            int iIntValue = num.intValue();
            AObjectS191S0200000_19 aObjectS191S0200000_19 = new AObjectS191S0200000_19(num, this, 8);
            if (z6 || C15IQ.LIZ) {
                PushPermissionGuidePuller.PushPermissionInterface pushPermissionInterface = PushPermissionGuidePuller.LIZ;
                if (iIntValue == 0) {
                    str = "enter_settings_not_receive";
                } else {
                    str = "enter_settings";
                }
                try {
                    String str2 = (String) BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.setting.api.PushPermissionGuidePuller$syncGetPushPermissionGuideData$requestTag$1$1
                        @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                        public final int triggerType() {
                            return 1;
                        }
                    }).second;
                    Result.m1866constructorimpl(str2);
                    obj = str2;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set.api.pus46", "sygpuspegud", "java/lang/Throwable", ProfileManager.VERSION);
                    Object objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                    obj = objCreateFailure;
                }
                boolean zM1872isFailureimpl = Result.m1872isFailureimpl(obj);
                Object obj2 = obj;
                if (zM1872isFailureimpl) {
                    obj2 = "";
                }
                String str3 = (String) obj2;
                PushPermissionGuidePuller.PushPermissionInterface pushPermissionInterface2 = PushPermissionGuidePuller.LIZ;
                Intrinsics.checkNotNull(str3);
                String type = PermissionType.PERMISSION_TYPE_FUNCTIONAL.getType();
                String json = GsonUtil.toJson(new Object(str) { // from class: X.12pC

                    @SerializedName("event_type")
                    public final String LIZ;

                    {
                        Intrinsics.checkNotNullParameter(str, "eventType");
                        this.LIZ = str;
                    }
                });
                Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
                pushPermissionInterface2.getPushPermissionGuideData(str3, "pull_permission", str, type, json).continueWith(new AContinuationS687S0100000_42(aObjectS191S0200000_19, 10), Task.UI_THREAD_EXECUTOR);
            }
        }
        if (!this.y2) {
            this.y2 = true;
            FragmentActivity activity = getActivity();
            if (activity != null) {
                C2251331CxM.LJ(this, this.V0, activity.getIntent());
            }
        }
    }

    public final void wV(View view, String str) {
        if (view == null) {
            return;
        }
        view.setTag(str);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS32S0200000_19(view, this, 46));
    }

    public final void BV(int i, String str) {
        if (this.y1 == null) {
            this.y1 = new C0W6I(true, false);
        }
        this.y1.LJJ(this);
        this.y1.sendRequest(str, Integer.valueOf(i));
    }

    public final void FV(int i, View view) {
        boolean z = true;
        if (i != 1) {
            z = false;
        }
        if (!this.P1) {
            ((CommonItemView) view).setChecked(z);
        }
        if (view.getTag() != null && !view.getTag().toString().equals("")) {
            String string = view.getTag().toString();
            ((HashMap) this.C1).put(string, Integer.valueOf(i));
        }
    }

    public static void xV(LinearLayout linearLayout, String str) {
        linearLayout.setBackgroundResource(R.drawable.__res_0x7f0858a1);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(linearLayout, 0);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(linearLayout, 1);
        ImageViewCompat.setImageTintList(imageView, ColorStateList.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(imageView.getContext(), R.color.TextSecondary)));
        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), R.color.TextPrimary));
        IV(linearLayout, str, linearLayout.getContext().getString(R.string.__res_0x7f111ef8));
    }

    public final void AV(LinearLayout linearLayout, String str) {
        if (linearLayout == null) {
            return;
        }
        zV();
        linearLayout.setBackgroundResource(R.drawable.__res_0x7f08589f);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(linearLayout, 0);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(linearLayout, 1);
        ImageViewCompat.setImageTintList(imageView, ColorStateList.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(imageView.getContext(), R.color.__res_0x7f060156)));
        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), R.color.__res_0x7f060156));
        IV(linearLayout, str, linearLayout.getContext().getString(R.string.__res_0x7f111ef6));
    }

    public final void HV(int i, View view) {
        boolean z;
        boolean z2 = false;
        if (i == 1) {
            z = true;
        } else {
            z = false;
        }
        ((CommonItemView) view).setChecked(z);
        if (view.getTag() != null && !view.getTag().toString().equals("")) {
            String string = view.getTag().toString();
            if (((HashMap) this.C1).get(string) != null && ((Integer) ((HashMap) this.C1).get(string)).intValue() == i) {
                return;
            }
            ((HashMap) this.C1).put(string, Integer.valueOf(i));
            if (!this.P1 || vV()) {
                return;
            }
            Map<String, String> map = C0W50.LIZ;
            if (i == 1) {
                z2 = true;
            }
            C0W50.LIZLLL(string, z2, "notification_setting");
        }
    }

    public final void EV(int i, String str) {
        if (i == 2) {
            C0W4A c0w4a = new C0W4A(getActivity());
            c0w4a.LIZIZ = getString(R.string.__res_0x7f117ede);
            String string = getString(R.string.__res_0x7f117ed1);
            if (string != null) {
                c0w4a.LIZJ = string;
            }
            c0w4a.LIZIZ(getString(R.string.__res_0x7f117ebd));
            c0w4a.LJFF = new AObjectS64S1100000_42(this, str, 0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(c0w4a.LIZ());
            return;
        }
        if (i == 3) {
            String string2 = (String) NoticeSettingsPageOnlyFriendItemConfirmDialogDescTextConfig.LIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(string2, "<get-innerValue>(...)");
            if (string2.isEmpty()) {
                string2 = getString(R.string.__res_0x7f117ed4);
            }
            C0W4A c0w4a2 = new C0W4A(getActivity());
            c0w4a2.LIZIZ = getString(R.string.__res_0x7f117ede);
            if (string2 != null) {
                c0w4a2.LIZJ = string2;
            }
            c0w4a2.LIZIZ(getString(R.string.__res_0x7f117ebd));
            c0w4a2.LJFF = new AObjectS64S1100000_42(this, str, 1);
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(c0w4a2.LIZ());
            return;
        }
        if (i != 0) {
            return;
        }
        String string3 = (String) NoticeSettingsPageNoneItemConfirmDialogTitleTextConfig.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(string3, "<get-innerValue>(...)");
        if (string3.isEmpty()) {
            string3 = getString(R.string.__res_0x7f117ed0);
        }
        String string4 = (String) NoticeSettingsPageNoneItemConfirmDialogDescTextConfig.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(string4, "<get-innerValue>(...)");
        if (string4.isEmpty()) {
            string4 = getString(R.string.__res_0x7f117ecc);
        }
        String string5 = (String) NoticeSettingsPageNoneItemConfirmDialogConfirmBtnTextConfig.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(string5, "<get-innerValue>(...)");
        if (string5.isEmpty()) {
            string5 = getString(R.string.__res_0x7f117ed3);
        }
        C0W4A c0w4a3 = new C0W4A(getActivity());
        c0w4a3.LIZIZ = string3;
        if (string4 != null) {
            c0w4a3.LIZJ = string4;
        }
        String cancelText = getString(R.string.__res_0x7f117ecd);
        Intrinsics.checkNotNullParameter(cancelText, "cancelText");
        c0w4a3.LJ = cancelText;
        c0w4a3.LIZIZ(string5);
        c0w4a3.LJFF = new AObjectS64S1100000_42(this, str, 2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(c0w4a3.LIZ());
    }

    /* JADX WARN: Removed duplicated region for block: B:155:0x0620  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0626  */
    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onViewCreated(android.view.View r40, android.os.Bundle r41) {
        /*
            Method dump skipped, instructions count: 1602
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20634715i2.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, Integer.valueOf(R.layout.__res_0x7f0d32d6).intValue(), viewGroup, false);
        this.L1 = getArguments().getString("push_to_item");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public static void IV(LinearLayout linearLayout, String str, String str2) {
        if (linearLayout == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str2);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append(str);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append(linearLayout.getContext().getString(R.string.__res_0x7f11016b));
        linearLayout.setContentDescription(StringBuilderCache.release(sb));
    }

    public final void CV(final String str, List list, final SettingBottomPushCheckDialog settingBottomPushCheckDialog) throws Resources.NotFoundException {
        final int iIntValue = ((Integer) ((HashMap) this.C1).get(str)).intValue();
        TypedArray typedArrayObtainTypedArray = getResources().obtainTypedArray(R.array.__res_0x7f030030);
        int length = typedArrayObtainTypedArray.length();
        String[] stringArray = (String[]) NoticeSettingsPageChoosePanelItemTextConfig.LIZIZ.getValue();
        if (stringArray == null) {
            stringArray = NoticeSettingsPageChoosePanelItemTextConfig.LIZ;
        }
        if (stringArray.length == 0 || stringArray.length != length) {
            stringArray = getResources().getStringArray(R.array.__res_0x7f030045);
        }
        C1291704um[] c1291704umArr = new C1291704um[stringArray.length];
        int i = 0;
        final int i2 = 0;
        while (i2 < stringArray.length) {
            final int resourceId = typedArrayObtainTypedArray.getResourceId(i2, i);
            c1291704umArr[H2[i2]] = new C1291704um(resourceId, stringArray[i2], i2, new View.OnClickListener() { // from class: X.15OG
                public final /* synthetic */ boolean f = false;

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C20634715i2 c20634715i2 = this.a;
                    int i3 = resourceId;
                    int i4 = iIntValue;
                    int i5 = i2;
                    SettingBottomPushCheckDialog settingBottomPushCheckDialog2 = settingBottomPushCheckDialog;
                    boolean z = this.f;
                    String str2 = str;
                    c20634715i2.getClass();
                    if (i3 == view.getId() && i4 != i5) {
                        settingBottomPushCheckDialog2.setChecked(view);
                        settingBottomPushCheckDialog2.dismiss();
                        if (z && i5 != 1) {
                            c20634715i2.EV(i5, str2);
                        } else {
                            c20634715i2.BV(i5, str2);
                        }
                    }
                }
            });
            i2++;
            i = 0;
        }
        typedArrayObtainTypedArray.recycle();
        ((ArrayList) list).addAll(Arrays.asList(c1291704umArr));
    }

    public final void GV(int i, CommonItemView commonItemView, String str) throws Resources.NotFoundException {
        String[] stringArray = (String[]) NoticeSettingsPageChosenItemTextConfig.LIZIZ.getValue();
        if (stringArray == null) {
            stringArray = NoticeSettingsPageChosenItemTextConfig.LIZ;
        }
        if (stringArray.length == 0) {
            stringArray = getResources().getStringArray(R.array.__res_0x7f030047);
        }
        int length = stringArray.length;
        if (i >= 0 && i < length) {
            commonItemView.setRightText(stringArray[i]);
            if (((HashMap) this.C1).get(str) != null && ((Integer) ((HashMap) this.C1).get(str)).intValue() == i) {
                return;
            }
            ((HashMap) this.C1).put(str, Integer.valueOf(i));
            if (!this.P1 || vV()) {
                return;
            }
            C0W50.LIZ(i, str);
        }
    }
}
