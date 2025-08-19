package X;

import Y.ACListenerS42S0100000_4;
import android.app.Activity;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.widget.ImageView;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.api.IMultipleContentService;
import com.ss.android.ugc.aweme.api.MultipleContentServiceDefaultImpl;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.favorites.presenter.CollectActionPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStatisStruct;
import com.ss.android.ugc.aweme.feed.model.MixStatusStruct;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.mix.model.MixVideoParam;
import com.ss.android.ugc.aweme.music.ui.CheckableImageView;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.ALambdaS506S0200000_33;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsJVMKt;
import org.greenrobot.eventbus.Subscribe;

@Deprecated(message = "待 参数整理 / 逻辑梳理")
/* renamed from: X.0uCu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1699090uCu implements InterfaceC1341470ku6, Observer<Boolean> {
    public final View a;
    public final CheckableImageView b;
    public final DuxTextView c;
    public final String d;
    public final String e;
    public final String f;
    public final MixVideoParam g;
    public final View.OnClickListener h;
    public final boolean i;
    public final Fragment j;
    public final Map<String, Object> k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public MixStruct f3657m;
    public final CollectActionPresenter n;
    public DuxPopupNotice o;
    public DuxPopover p;
    public String q;
    public View r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f3658t;

    public final void LIZJ() {
        Context context;
        CheckableImageView checkableImageView = this.b;
        if (checkableImageView != null) {
            boolean z = this.l;
            int i = R.drawable.__res_0x7f082f0e;
            if (!z && this.i && !TiktokSkinHelper.isNightMode()) {
                i = R.drawable.__res_0x7f082f15;
            }
            checkableImageView.setImageResource(i);
        }
        CheckableImageView checkableImageView2 = this.b;
        if (checkableImageView2 != null && (context = checkableImageView2.getContext()) != null) {
            if (this.l) {
                this.b.setColorFilter(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.Secondary));
            } else if (this.i) {
                this.b.setColorFilter(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextSecondary));
            } else {
                this.b.setColorFilter(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060289));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x009d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ() {
        /*
            Method dump skipped, instructions count: 1233
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1699090uCu.LIZIZ():void");
    }

    @Override // X.InterfaceC1341470ku6
    public final void onCollectFailed(Exception exc) {
        this.s = false;
        this.l = !this.l;
        LIZJ();
        LIZLLL(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(com.ss.android.ugc.aweme.feed.model.MixStruct r4) {
        /*
            r3 = this;
            r3.f3657m = r4
            r2 = 0
            if (r4 == 0) goto L19
            com.ss.android.ugc.aweme.feed.model.MixStatusStruct r0 = r4.status
            if (r0 == 0) goto L19
            int r1 = r0.isCollected()
            r0 = 1
            if (r1 != r0) goto L19
        L10:
            r3.l = r0
            r3.LIZJ()
            r3.LIZLLL(r2)
            return
        L19:
            r0 = 0
            goto L10
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1699090uCu.LIZ(com.ss.android.ugc.aweme.feed.model.MixStruct):void");
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        DuxPopover duxPopover = this.p;
        if (duxPopover != null && duxPopover.isShowing()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(duxPopover);
        }
        DuxPopupNotice duxPopupNotice = this.o;
        if (duxPopupNotice != null && duxPopupNotice.isShowing()) {
            duxPopupNotice.hide(DuxPopupNotice.HideReason.HIDE_MANUAL);
        }
    }

    @Subscribe
    public final void updateCollectStatus(C09C8 mixAddCollectEvent) {
        MixStruct mixStruct;
        MixStatusStruct mixStatusStruct;
        Intrinsics.checkNotNullParameter(mixAddCollectEvent, "mixAddCollectEvent");
        String str = mixAddCollectEvent.LIZ;
        if (str != null && (mixStruct = this.f3657m) != null && StringsKt__StringsJVMKt.equals$default(str, mixStruct.mixId, false, 2, null)) {
            MixStruct mixStruct2 = this.f3657m;
            if (mixStruct2 != null && (mixStatusStruct = mixStruct2.status) != null) {
                mixStatusStruct.setCollected(mixAddCollectEvent.LIZIZ);
            }
            LIZ(this.f3657m);
        }
    }

    public final void LIZLLL(boolean z) {
        String strLIZIZ;
        String packageName;
        ViewParent parent;
        Context context;
        DuxPopover duxPopover = this.p;
        if (duxPopover != null && !this.l && duxPopover.isShowing()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(duxPopover);
        }
        DuxPopupNotice duxPopupNotice = this.o;
        String name = null;
        if (duxPopupNotice != null && !this.l && duxPopupNotice.isShowing()) {
            duxPopupNotice.hide(DuxPopupNotice.HideReason.HIDE_MANUAL);
        }
        DuxTextView duxTextView = this.c;
        if (duxTextView != null) {
            if (z) {
                boolean z2 = this.l;
                if (C2264731Dds.LIZJ() && z2) {
                    try {
                        String strLIZIZ2 = C555070Lj4.LIZIZ(R.string.__res_0x7f115d24);
                        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(16384);
                        DuxTextView duxTextView2 = this.c;
                        if (duxTextView2 != null && (context = duxTextView2.getContext()) != null) {
                            packageName = context.getPackageName();
                        } else {
                            packageName = null;
                        }
                        accessibilityEventObtain.setPackageName(packageName);
                        DuxTextView duxTextView3 = this.c;
                        if (duxTextView3 != null) {
                            name = duxTextView3.getClass().getName();
                        }
                        accessibilityEventObtain.setClassName(name);
                        accessibilityEventObtain.setSource(this.c);
                        accessibilityEventObtain.getText().add(strLIZIZ2);
                        DuxTextView duxTextView4 = this.c;
                        if (duxTextView4 != null && (parent = duxTextView4.getParent()) != null) {
                            parent.requestSendAccessibilityEvent(this.c, accessibilityEventObtain);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mix1.mix33", "recol1acce", "java/lang/Exception", ProfileManager.VERSION);
                        ALog.e("MixAddCollectButton", e);
                    }
                }
            }
            if (this.l) {
                duxTextView.setText(C555070Lj4.LIZIZ(R.string.__res_0x7f115d2e));
                duxTextView.setContentDescription(C555070Lj4.LIZIZ(R.string.__res_0x7f115d2f));
                return;
            }
            MixStruct mixStruct = this.f3657m;
            if (mixStruct != null && C1699130uCy.LJIJJLI(mixStruct)) {
                strLIZIZ = C555070Lj4.LIZIZ(R.string.__res_0x7f115d2c);
            } else {
                strLIZIZ = C555070Lj4.LIZIZ(R.string.__res_0x7f115d28);
            }
            duxTextView.setText(strLIZIZ);
            duxTextView.setContentDescription(C555070Lj4.LIZIZ(R.string.__res_0x7f115d23));
            if (this.i) {
                duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxTextView.getContext(), R.color.TextPrimary));
            } else {
                duxTextView.setTextColor(C555070Lj4.LIZ(R.color.ConstTextInverse));
            }
        }
    }

    @Override // X.InterfaceC1341470ku6
    public final void onCollectSuccess(BaseResponse baseResponse) {
        String str;
        MixStruct mixInfo;
        long j;
        View view;
        Context context;
        Context context2;
        String uid;
        String str2;
        String mixId;
        User user;
        MixStatisStruct mixStatisStruct;
        Aweme awemeById;
        MixStruct mixInfo2;
        MixStatusStruct mixStatusStruct;
        MixStatusStruct mixStatusStruct2;
        this.s = false;
        boolean z = this.l;
        MixStruct mixStruct = this.f3657m;
        if (mixStruct != null && (mixStatusStruct2 = mixStruct.status) != null) {
            mixStatusStruct2.setCollected(z ? 1 : 0);
        }
        if (this.q != null && (awemeById = AwemeService.LJIJI().getAwemeById(this.q)) != null && (mixInfo2 = awemeById.getMixInfo()) != null && (mixStatusStruct = mixInfo2.status) != null) {
            mixStatusStruct.setCollected(z ? 1 : 0);
        }
        MixStruct mixStruct2 = this.f3657m;
        Context context3 = null;
        String enterSource = null;
        if (mixStruct2 != null) {
            str = mixStruct2.mixId;
        } else {
            str = null;
        }
        MixVideoParam mixVideoParam = this.g;
        if (mixVideoParam == null || (mixInfo = mixVideoParam.getMixInfo()) == null) {
            mixInfo = this.f3657m;
        }
        boolean z2 = this.l;
        long j2 = 0;
        if (mixInfo != null && (mixStatisStruct = mixInfo.statis) != null) {
            j = mixStatisStruct.collectNum;
        } else {
            j = 0;
        }
        if (z2) {
            j2 = j + 1;
        } else {
            long j3 = j - 1;
            if (j3 >= 0) {
                j2 = j3;
            }
        }
        EventBusWrapper.post(new C09C8(z ? 1 : 0, Long.valueOf(j2), str));
        if (this.l && !Keva.getRepo("mix_repo").getBoolean("mix_collect_remind_flag", false)) {
            View view2 = this.a;
            if (view2 != null && view2.getContext() != null) {
                ImageView imageView = new ImageView(this.a.getContext());
                imageView.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a.getContext(), R.color.ConstTextInverse));
                imageView.setScaleType(ImageView.ScaleType.FIT_XY);
                int iDip2Px = (int) UIUtils.dip2Px(this.a.getContext(), 6.0f);
                imageView.setPadding(iDip2Px, iDip2Px, iDip2Px, iDip2Px);
                imageView.setImageResource(R.drawable.__res_0x7f08489d);
            }
            Keva.getRepo("mix_repo").storeBoolean("mix_collect_remind_flag", true);
        }
        if (this.l) {
            DuxTextView duxTextView = this.c;
            if (duxTextView != null) {
                context2 = duxTextView.getContext();
            } else {
                context2 = null;
            }
            ViewUtils.getActivity(context2);
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", this.f);
            MixStruct mixStruct3 = this.f3657m;
            if (mixStruct3 != null && (user = mixStruct3.author) != null) {
                uid = user.getUid();
            } else {
                uid = null;
            }
            eventMapBuilderNewBuilder.appendParam("author_id", uid);
            eventMapBuilderNewBuilder.appendParam("group_id", this.q);
            eventMapBuilderNewBuilder.appendParam("material_type", "compilation");
            eventMapBuilderNewBuilder.appendParam("previous_page", this.e);
            MixStruct mixStruct4 = this.f3657m;
            if (mixStruct4 != null) {
                str2 = mixStruct4.mixId;
            } else {
                str2 = null;
            }
            eventMapBuilderNewBuilder.appendParam("compilation_id", str2);
            Map<String, String> mobParam = eventMapBuilderNewBuilder.builder();
            MixVideoParam mixVideoParam2 = this.g;
            if (mixVideoParam2 != null && mixVideoParam2.isXTabPage()) {
                IMultipleContentService iMultipleContentServiceLIZLLL = MultipleContentServiceDefaultImpl.LIZLLL();
                View view3 = this.a;
                MixVideoParam mixVideoParam3 = this.g;
                if (mixVideoParam3 == null || (mixId = mixVideoParam3.getMixId()) == null) {
                    mixId = "";
                }
                String str3 = this.f;
                MixVideoParam mixVideoParam4 = this.g;
                if (mixVideoParam4 != null) {
                    enterSource = mixVideoParam4.getEnterSource();
                }
                this.p = IMultipleContentService.DefaultImpls.showCollectionToast$default(iMultipleContentServiceLIZLLL, view3, 0, 0, "3", mixId, false, str3, enterSource, null, 256, null);
            } else {
                CheckableImageView checkableImageView = this.b;
                if (checkableImageView != null) {
                    context3 = checkableImageView.getContext();
                }
                Activity activity = ViewUtils.getActivity(context3);
                DuxPopupNotice duxPopupNotice = this.o;
                if (duxPopupNotice != null) {
                    duxPopupNotice.hide(DuxPopupNotice.HideReason.HIDE_MANUAL);
                }
                DuxPopupNotice.Companion companion = DuxPopupNotice.Companion;
                Intrinsics.checkNotNull(activity);
                DuxPopupNotice.Builder builder = new DuxPopupNotice.Builder(activity, C19362010iF.LIZIZ);
                builder.setLeftTextAttrs(AFLambdaS387S0000000_29.get$arr$(150));
                builder.setLeftIconAttrs(AFLambdaS387S0000000_29.get$arr$(151));
                builder.setRightIconAttrs(new ALambdaS885S0100000_1(activity, 222));
                builder.setRightTextAttrs(new ALambdaS886S0100000_2(activity, 294));
                View view4 = this.r;
                if (view4 != null) {
                    builder.setAnchorView(view4);
                    builder.setYOffset(0);
                } else {
                    builder.setParentView(this.a);
                    builder.setYOffset(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 70, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                }
                builder.setPopViewClickAction(new ALambdaS506S0200000_33(activity, this, 44));
                DuxPopupNotice duxPopupNoticeBuild = builder.build();
                duxPopupNoticeBuild.show();
                this.o = duxPopupNoticeBuild;
            }
            Intrinsics.checkNotNull(mobParam);
            Intrinsics.checkNotNullParameter(mobParam, "mobParam");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("show_favourite_hint", mobParam, "com.ss.android.ugc.aweme.mix.MixAddCollectButton", "com.ss.android.ugc.aweme.mix.MixAddCollectButton", "mobPopAppearance", "(Ljava/util/Map;)V", "0");
        }
        if (!z && (view = this.a) != null && (context = view.getContext()) != null) {
            DuxToast.showText(context, "取消收藏成功");
        }
    }

    public C1699090uCu(View view, CheckableImageView checkableImageView, DuxTextView duxTextView, String str, String str2, String enterFrom, MixVideoParam mixVideoParam, boolean z, Fragment fragment, Map map, int i) {
        duxTextView = (i & 4) != 0 ? null : duxTextView;
        mixVideoParam = (i & 64) != 0 ? null : mixVideoParam;
        z = (i & 512) != 0 ? true : z;
        fragment = (i & 1024) != 0 ? null : fragment;
        map = (i & 2048) != 0 ? null : map;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.a = view;
        this.b = checkableImageView;
        this.c = duxTextView;
        this.d = str;
        this.e = str2;
        this.f = enterFrom;
        this.g = mixVideoParam;
        this.h = null;
        this.i = z;
        this.j = fragment;
        this.k = map;
        CollectActionPresenter collectActionPresenter = new CollectActionPresenter();
        this.n = collectActionPresenter;
        this.f3658t = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(700));
        EventBusWrapper.register(this);
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS42S0100000_4(this, 423));
        }
        if (checkableImageView != null) {
            checkableImageView.setOnStateChangeListener(new InterfaceC1334110kiE() { // from class: X.0uCv
                @Override // X.InterfaceC1334110kiE
                public final void onAnimationEnd() {
                    this.LIZ.LIZLLL(true);
                }

                @Override // X.InterfaceC1334110kiE
                public final void onStateChange(int i2) {
                    if (i2 == 1) {
                        this.LIZ.LIZJ();
                    }
                }
            });
        }
        collectActionPresenter.LJJ(this);
        Activity activity = ViewUtils.getActivity(view);
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        NextLiveData<Boolean> nextLiveData = ((C1321610kO4) ViewModelProviders.of((FragmentActivity) activity).get(C1321610kO4.class)).a;
        Activity activity2 = ViewUtils.getActivity(view);
        Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        nextLiveData.observe((ComponentActivity) activity2, this);
    }
}
