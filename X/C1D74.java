package X;

import X.C08NJ;
import X.C0XNL;
import X.C10RI;
import X.C1D74;
import X.C1D77;
import X.C1D7A;
import X.C2237901Cbh;
import Y.ACListenerS42S0100000_4;
import Y.ACListenerS533S0100000_4;
import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ContextExtKt;
import com.bytedance.ies.ezpermission.EzPermission;
import com.bytedance.ies.ezpermission.core.EzPermissionRequestBuilder;
import com.bytedance.ies.ezpermission.core.PermissionOnPermanentDeniedListener;
import com.bytedance.ies.ezpermission.core.PermissionResultListener;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.ui.AvatarBtnItemType;
import com.ss.android.ugc.aweme.profile.ui.avatar.utils.ProfileAvatarDownloadHelper;
import com.ss.android.ugc.aweme.utils.permission.PermissionUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.1D74, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1D74 extends LinearLayout implements C1D73, ByteXGenericLifecycleObserver {
    public String a;
    public User b;
    public C08NJ c;
    public boolean d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public boolean i;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @Override // android.view.View, X.C1D73
    public String getTag() {
        return this.a;
    }

    private final LinearLayout getItemContainer() {
        return (LinearLayout) this.e.getValue();
    }

    private final DuxTextView getItemTv() {
        return (DuxTextView) this.g.getValue();
    }

    public final ProfileAvatarDownloadHelper getDownloadHelper() {
        return (ProfileAvatarDownloadHelper) this.h.getValue();
    }

    public final ImageView getItemIv() {
        return (ImageView) this.f.getValue();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        getDownloadHelper().LIZIZ.clear();
    }

    @Override // X.C1D73
    public final void LIZ() {
        this.d = true;
        LinearLayout itemContainer = getItemContainer();
        if (itemContainer != null) {
            itemContainer.setBackground(ResUtilKt.getDrawable(R.drawable.__res_0x7f084e73));
        }
    }

    public final void LJ() {
        LinearLayout itemContainer = getItemContainer();
        if (itemContainer != null) {
            itemContainer.setBackground(ResUtilKt.getDrawable(R.drawable.__res_0x7f084e72));
        }
    }

    public void setTag(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.a = str;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ui.ProfileAvatarDetailItemView", "com_ss_android_ugc_aweme_profile_ui_ProfileAvatarDetailItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1D74(Context context) throws Throwable {
        Lifecycle lifecycle;
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = "";
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 484));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 485));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 486));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 483));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2a27, this, true);
        setGravity(17);
        LifecycleOwner lifecycleOwner = ContextExtKt.getLifecycleOwner(context);
        if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.addObserver(this);
        }
    }

    public final void LIZIZ(String type) {
        ViewGroup.LayoutParams layoutParams;
        LinearLayout.LayoutParams layoutParams2;
        ImageView itemIv;
        ViewGroup.LayoutParams layoutParams3;
        ViewGroup.LayoutParams layoutParams4;
        LinearLayout.LayoutParams layoutParams5;
        Intrinsics.checkNotNullParameter(type, "type");
        setTag(type);
        boolean z = false;
        if (Intrinsics.areEqual(type, AvatarBtnItemType.DOWNLOAD_BUTTON.getType())) {
            ImageView itemIv2 = getItemIv();
            if (itemIv2 != null) {
                itemIv2.setImageDrawable(ResUtilKt.getDrawable(R.drawable.__res_0x7f0833b1));
            }
            ImageView itemIv3 = getItemIv();
            if (itemIv3 != null) {
                itemIv3.setColorFilter(-1);
            }
            ImageView itemIv4 = getItemIv();
            if (itemIv4 != null) {
                itemIv4.setVisibility(0);
            }
            DuxTextView itemTv = getItemTv();
            if (itemTv != null) {
                itemTv.setVisibility(8);
            }
        } else if (Intrinsics.areEqual(type, AvatarBtnItemType.DIGG_BUTTON.getType())) {
            ImageView itemIv5 = getItemIv();
            if (itemIv5 != null) {
                itemIv5.setImageDrawable(ResUtilKt.getDrawable(R.drawable.__res_0x7f084fa3));
            }
            ImageView itemIv6 = getItemIv();
            if (itemIv6 != null) {
                itemIv6.setVisibility(0);
            }
            DuxTextView itemTv2 = getItemTv();
            if (itemTv2 != null) {
                itemTv2.setVisibility(0);
            }
        } else if (Intrinsics.areEqual(type, AvatarBtnItemType.SHARE_BUTTON.getType())) {
            ImageView itemIv7 = getItemIv();
            if (itemIv7 != null) {
                itemIv7.setImageResource(R.drawable.__res_0x7f082ad1);
            }
            ImageView itemIv8 = getItemIv();
            if (itemIv8 != null) {
                itemIv8.setColorFilter(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f060095));
            }
            ImageView itemIv9 = getItemIv();
            if (itemIv9 != null) {
                itemIv9.setVisibility(0);
            }
            DuxTextView itemTv3 = getItemTv();
            if (itemTv3 != null) {
                itemTv3.setVisibility(0);
            }
            DuxTextView itemTv4 = getItemTv();
            if (itemTv4 != null) {
                itemTv4.setText(getResources().getString(R.string.__res_0x7f117ff1));
            }
        }
        DuxTextView itemTv5 = getItemTv();
        if (itemTv5 != null && itemTv5.getVisibility() == 8) {
            z = true;
        }
        ViewGroup.LayoutParams layoutParams6 = null;
        if (z && (itemIv = getItemIv()) != null) {
            ImageView itemIv10 = getItemIv();
            if (itemIv10 != null) {
                layoutParams3 = itemIv10.getLayoutParams();
            } else {
                layoutParams3 = null;
            }
            if ((layoutParams3 instanceof LinearLayout.LayoutParams) && (layoutParams5 = (LinearLayout.LayoutParams) layoutParams3) != null) {
                layoutParams5.setMarginStart(UnitUtils.dp2px(17.0d));
                layoutParams5.setMarginEnd(UnitUtils.dp2px(17.0d));
                layoutParams5.gravity = 17;
                layoutParams4 = layoutParams5;
            } else {
                ImageView itemIv11 = getItemIv();
                if (itemIv11 != null) {
                    layoutParams4 = itemIv11.getLayoutParams();
                } else {
                    layoutParams4 = null;
                }
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(itemIv, layoutParams4);
        }
        ImageView itemIv12 = getItemIv();
        if (itemIv12 != null) {
            ImageView itemIv13 = getItemIv();
            if (itemIv13 != null) {
                layoutParams = itemIv13.getLayoutParams();
            } else {
                layoutParams = null;
            }
            if ((layoutParams instanceof LinearLayout.LayoutParams) && (layoutParams2 = (LinearLayout.LayoutParams) layoutParams) != null) {
                layoutParams2.width = (int) UIUtils.dip2Px(getContext(), 16.0f);
                layoutParams2.height = (int) UIUtils.dip2Px(getContext(), 16.0f);
                layoutParams6 = layoutParams2;
            } else {
                ImageView itemIv14 = getItemIv();
                if (itemIv14 != null) {
                    layoutParams6 = itemIv14.getLayoutParams();
                }
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(itemIv12, layoutParams6);
        }
    }

    public final void LIZLLL(View view, boolean z) {
        Resources resources;
        int i;
        if (view == null) {
            return;
        }
        if (z) {
            resources = getResources();
            i = R.string.__res_0x7f116d14;
        } else {
            resources = getResources();
            i = R.string.__res_0x7f116d13;
        }
        final String string = resources.getString(i);
        Intrinsics.checkNotNull(string);
        C0HHR.LJ(view, new C0T9N() { // from class: X.0X5D
            @Override // X.C0T9N
            public final void LIZ(View view2, AccessibilityNodeInfoCompat info) {
                Intrinsics.checkNotNullParameter(info, "info");
                info.setClassName(Button.class.getName());
                info.setContentDescription(string);
            }
        });
    }

    public final void LIZJ(User user, C08NJ c08nj) {
        boolean z;
        int i;
        if (user == null) {
            return;
        }
        this.b = user;
        this.c = c08nj;
        String tag = getTag();
        AvatarBtnItemType avatarBtnItemType = AvatarBtnItemType.DIGG_BUTTON;
        if (Intrinsics.areEqual(tag, avatarBtnItemType.getType())) {
            C08NJ c08nj2 = this.c;
            if (c08nj2 != null) {
                z = c08nj2.LIZ;
            } else {
                z = false;
            }
            this.i = z;
            String string = getResources().getString(R.string.__res_0x7f116d13);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            if (this.i) {
                TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.1D75
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.LJ();
                    }
                });
                i = R.drawable.__res_0x7f084fa2;
            } else {
                i = R.drawable.__res_0x7f084fa3;
            }
            DuxTextView itemTv = getItemTv();
            if (itemTv != null) {
                itemTv.setText(string);
            }
            ImageView itemIv = getItemIv();
            if (itemIv != null) {
                itemIv.setImageDrawable(ResUtilKt.getDrawable(i));
            }
        }
        String tag2 = getTag();
        if (Intrinsics.areEqual(tag2, AvatarBtnItemType.DOWNLOAD_BUTTON.getType())) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.profile.ui.ProfileAvatarDetailItemView$setOnClickListener$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, ProfileAvatarDetailItemView$setOnClickListener$1.class.getName());
                        LIZ(this, view);
                    }
                }

                /* JADX WARN: Type inference failed for: r3v2, types: [X.1D76] */
                public static void LIZ(ProfileAvatarDetailItemView$setOnClickListener$1 profileAvatarDetailItemView$setOnClickListener$1, View view) {
                    String simpleName;
                    String uid;
                    profileAvatarDetailItemView$setOnClickListener$1.getClass();
                    if (!NoDoubleClickUtils.LIZ(view, 300L)) {
                        ImageView itemIv2 = profileAvatarDetailItemView$setOnClickListener$1.a.getItemIv();
                        if (itemIv2 != null) {
                            itemIv2.setImageDrawable(ResUtilKt.getDrawable(R.drawable.__res_0x7f084251));
                        }
                        final ImageView itemIv3 = profileAvatarDetailItemView$setOnClickListener$1.a.getItemIv();
                        final C1D74 c1d74 = profileAvatarDetailItemView$setOnClickListener$1.a;
                        final ?? r3 = new C1D7A() { // from class: X.1D76
                            @Override // X.C1D7A
                            public final void onAnimationCancel(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                            }

                            @Override // X.C1D7A
                            public final void onAnimationRepeat(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                            }

                            @Override // X.C1D7A
                            public final void onAnimationStart(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                            }

                            @Override // X.C1D7A
                            public final void onAnimationEnd(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                ImageView itemIv4 = c1d74.getItemIv();
                                if (itemIv4 != null) {
                                    itemIv4.setImageDrawable(ResUtilKt.getDrawable(R.drawable.__res_0x7f0833b1));
                                }
                            }
                        };
                        if (itemIv3 != null) {
                            ObjectAnimator objectAnimator = C1D77.LIZ;
                            if (objectAnimator != null) {
                                objectAnimator.start();
                            } else {
                                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(itemIv3, "rotation", 0.0f, 360.0f);
                                C1D77.LIZ = objectAnimatorOfFloat;
                                if (objectAnimatorOfFloat != null) {
                                    objectAnimatorOfFloat.setDuration(600L);
                                }
                                ObjectAnimator objectAnimator2 = C1D77.LIZ;
                                if (objectAnimator2 != null) {
                                    objectAnimator2.setRepeatCount(-1);
                                }
                                ObjectAnimator objectAnimator3 = C1D77.LIZ;
                                if (objectAnimator3 != null) {
                                    objectAnimator3.setInterpolator(new LinearInterpolator());
                                }
                                ObjectAnimator objectAnimator4 = C1D77.LIZ;
                                if (objectAnimator4 != null) {
                                    objectAnimator4.start();
                                }
                                ObjectAnimator objectAnimator5 = C1D77.LIZ;
                                if (objectAnimator5 != null) {
                                    TimonTransmit.android_animation_Animator_addListener(objectAnimator5, new Animator.AnimatorListener() { // from class: X.1D79
                                        public DelegateAnimatorListener _d_p;

                                        @Override // android.animation.Animator.AnimatorListener
                                        public final void onAnimationRepeat(Animator animation) {
                                            Intrinsics.checkNotNullParameter(animation, "animation");
                                            C1D7A c1d7a = r3;
                                            if (c1d7a != null) {
                                                c1d7a.onAnimationRepeat(animation);
                                            }
                                        }

                                        @Override // android.animation.Animator.AnimatorListener
                                        public final void onAnimationCancel(Animator animation) {
                                            Intrinsics.checkNotNullParameter(animation, "animation");
                                            itemIv3.setRotation(0.0f);
                                            C1D7A c1d7a = r3;
                                            if (c1d7a != null) {
                                                c1d7a.onAnimationCancel(animation);
                                            }
                                        }

                                        @Override // android.animation.Animator.AnimatorListener
                                        public final void onAnimationEnd(Animator animation) {
                                            Intrinsics.checkNotNullParameter(animation, "animation");
                                            itemIv3.setRotation(0.0f);
                                            C1D7A c1d7a = r3;
                                            if (c1d7a != null) {
                                                c1d7a.onAnimationEnd(animation);
                                            }
                                        }

                                        @Override // android.animation.Animator.AnimatorListener
                                        public final void onAnimationStart(Animator animation) {
                                            Intrinsics.checkNotNullParameter(animation, "animation");
                                            View view2 = itemIv3;
                                            view2.setScaleX(1.0f);
                                            view2.setScaleY(1.0f);
                                            view2.setRotation(0.0f);
                                            view2.setVisibility(0);
                                            C1D7A c1d7a = r3;
                                            if (c1d7a != null) {
                                                c1d7a.onAnimationStart(animation);
                                            }
                                        }
                                    });
                                }
                            }
                        }
                        HashMap map = new HashMap();
                        C1D74 c1d742 = profileAvatarDetailItemView$setOnClickListener$1.a;
                        map.put("enter_from", "others_homepage");
                        User user2 = c1d742.b;
                        if (user2 == null || (uid = user2.getUid()) == null) {
                            uid = "";
                        }
                        map.put("author_id", uid);
                        final ProfileAvatarDownloadHelper downloadHelper = profileAvatarDetailItemView$setOnClickListener$1.a.getDownloadHelper();
                        C1D74 c1d743 = profileAvatarDetailItemView$setOnClickListener$1.a;
                        final C08NJ c08nj3 = c1d743.c;
                        final ALambdaS879S0100000_48 aLambdaS879S0100000_48 = new ALambdaS879S0100000_48(c1d743, 487);
                        downloadHelper.getClass();
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("enter_method", "click_head_download");
                        for (Map.Entry entry : map.entrySet()) {
                            eventMapBuilderNewBuilder.appendParam((String) entry.getKey(), (String) entry.getValue());
                        }
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("download_info", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.ui.avatar.utils.ProfileAvatarDownloadHelper", "com.ss.android.ugc.aweme.profile.ui.avatar.utils.ProfileAvatarDownloadHelper", "downloadAvatar", "(Lcom/ss/android/ugc/aweme/profile/ui/avatar/model/ProfileAvatarPageParam;Ljava/util/HashMap;Lkotlin/jvm/functions/Function0;)V", "0");
                        if (!C10RI.LJIILIIL(downloadHelper.LIZ)) {
                            if (PermissionUtils.checkExternalStoragePermission(downloadHelper.LIZ) != 0) {
                                final C2237901Cbh c2237901Cbh = new C2237901Cbh(downloadHelper.LIZ);
                                EzPermissionRequestBuilder ezPermissionRequestBuilderWith = EzPermission.with(downloadHelper.LIZ, TokenCert.Companion.with("bpea-profile_header_detail_write_permission"));
                                ezPermissionRequestBuilderWith.permissions("android.permission.WRITE_EXTERNAL_STORAGE");
                                ezPermissionRequestBuilderWith.onPermanentDenied(new PermissionOnPermanentDeniedListener() { // from class: X.1D78
                                    @Override // com.bytedance.ies.ezpermission.core.PermissionOnPermanentDeniedListener
                                    public final void onPermanentDenied(List<String> deniedList, Continuation<? super Boolean> continuation) {
                                        Intrinsics.checkNotNullParameter(deniedList, "deniedList");
                                        Intrinsics.checkNotNullParameter(continuation, "continuation");
                                        c2237901Cbh.LIZ();
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(C0X1W.LIZLLL(downloadHelper.LIZ, R.string.__res_0x7f110662, R.string.__res_0x7f110cca, new ACListenerS533S0100000_4(continuation, 10), R.string.__res_0x7f111e64, new ACListenerS533S0100000_4(continuation, 11)));
                                    }
                                });
                                ezPermissionRequestBuilderWith.request(new PermissionResultListener() { // from class: X.0zI4
                                    @Override // com.bytedance.ies.ezpermission.core.PermissionResultListener
                                    public final void onResult(boolean z2, List<String> list, List<String> list2) {
                                        c2237901Cbh.LIZ();
                                        if (z2) {
                                            downloadHelper.LIZ(c08nj3, aLambdaS879S0100000_48);
                                        } else {
                                            aLambdaS879S0100000_48.invoke();
                                        }
                                    }
                                });
                            } else {
                                downloadHelper.LIZ(c08nj3, aLambdaS879S0100000_48);
                            }
                        }
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(profileAvatarDetailItemView$setOnClickListener$1.toString());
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ui.ProfileAvatarDetailItemView$setOnClickListener$1", "com_ss_android_ugc_aweme_profile_ui_ProfileAvatarDetailItemView$setOnClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            return;
        }
        if (Intrinsics.areEqual(tag2, avatarBtnItemType.getType())) {
            ImageView itemIv2 = getItemIv();
            if (itemIv2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ViewOnClickListenerC2370609An(itemIv2, this.i, this.b, this, new ALambdaS932S0100000_48(this, 388)));
            }
            LIZLLL(this, this.i);
            return;
        }
        if (!Intrinsics.areEqual(tag2, AvatarBtnItemType.SHARE_BUTTON.getType())) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS42S0100000_4(this, 485));
    }
}
