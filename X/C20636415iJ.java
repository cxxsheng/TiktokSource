package X;

import Y.ACListenerS40S0100000_2;
import Y.AUListenerS208S0200000_1;
import Y.AUListenerS225S0100000_42;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import com.GlobalProxyLancet;
import com.bytedance.dux.avatar.DuxAvatar;
import com.bytedance.dux.badge.DuxBadgeView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.AppImageUri;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.familiar.innerview.titlebar.BaseFamiliarTitleBarForm;
import com.ss.android.ugc.aweme.familiar.innerview.titlebar.FamiliarIMDotIcon;
import com.ss.android.ugc.aweme.im.sdk.providedservices.IMExternalMessageSplitService;
import com.ss.android.ugc.aweme.im.service.IIMMessageSplitService;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS401S0000000_42;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.15iJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20636415iJ extends BaseFamiliarTitleBarForm implements InterfaceC20638415id, InterfaceC556730Llk {
    public DuxBadgeView k;
    public DuxAvatar l;

    /* renamed from: m, reason: collision with root package name */
    public LinearLayout f4218m;
    public String n;
    public Integer o;
    public boolean p;
    public ValueAnimator q;
    public final List<C1853330yDg> r;

    @Override // com.ss.android.ugc.aweme.familiar.innerview.titlebar.BaseFamiliarTitleBarForm
    public final int LJFF() {
        return R.id.zub;
    }

    @Override // X.InterfaceC20638415id
    public final void LIZ() {
        LJIIIZ("onHeaderClose");
        this.p = true;
    }

    @Override // com.ss.android.ugc.aweme.familiar.innerview.titlebar.BaseFamiliarTitleBarForm, X.InterfaceC20637815iX
    public final void onDestroyView() {
        IIMMessageSplitService iIMMessageSplitServiceCreateIIMMessageSplitServicebyMonsterPlugin = IMExternalMessageSplitService.createIIMMessageSplitServicebyMonsterPlugin(false);
        if (iIMMessageSplitServiceCreateIIMMessageSplitServicebyMonsterPlugin != null) {
            iIMMessageSplitServiceCreateIIMMessageSplitServicebyMonsterPlugin.removeDataChangedListener(this);
        }
    }

    @Override // com.ss.android.ugc.aweme.familiar.innerview.titlebar.BaseFamiliarTitleBarForm, X.InterfaceC20637815iX
    public final void J0() {
        View view = this.g;
        if (view != null) {
            view.setVisibility(8);
        }
        FamiliarIMDotIcon familiarIMDotIcon = this.d;
        if (familiarIMDotIcon != null) {
            familiarIMDotIcon.setVisibility(8);
        }
        LinearLayout linearLayout = this.f4218m;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        DuxAvatar duxAvatar = this.l;
        if (duxAvatar != null) {
            duxAvatar.setVisibility(8);
        }
        DuxBadgeView duxBadgeView = this.k;
        if (duxBadgeView != null) {
            duxBadgeView.setVisibility(8);
        }
        onDestroyView();
    }

    @Override // com.ss.android.ugc.aweme.familiar.innerview.titlebar.BaseFamiliarTitleBarForm
    public final void LJII() {
        super.LJII();
        FamiliarIMDotIcon familiarIMDotIcon = this.d;
        if (familiarIMDotIcon != null) {
            familiarIMDotIcon.setVisibility(0);
        }
        LinearLayout linearLayout = this.f4218m;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
        if (this.p && IMExternalMessageSplitService.createIIMMessageSplitServicebyMonsterPlugin(false).hasUnreadSessionData()) {
            FamiliarIMDotIcon familiarIMDotIcon2 = this.d;
            if (familiarIMDotIcon2 != null) {
                familiarIMDotIcon2.setAlpha(0.0f);
            }
            this.o = 2;
        } else {
            LinearLayout linearLayout2 = this.f4218m;
            if (linearLayout2 != null) {
                linearLayout2.setAlpha(0.0f);
            }
            this.o = 1;
        }
        IIMMessageSplitService iIMMessageSplitServiceCreateIIMMessageSplitServicebyMonsterPlugin = IMExternalMessageSplitService.createIIMMessageSplitServicebyMonsterPlugin(false);
        if (iIMMessageSplitServiceCreateIIMMessageSplitServicebyMonsterPlugin != null) {
            iIMMessageSplitServiceCreateIIMMessageSplitServicebyMonsterPlugin.setDataChangedListener(this);
        }
    }

    @Override // com.ss.android.ugc.aweme.familiar.innerview.titlebar.BaseFamiliarTitleBarForm
    public final void LJIIIIZZ() {
        FamiliarIMDotIcon familiarIMDotIcon;
        LinearLayout linearLayout;
        DuxAvatar duxAvatar;
        DuxBadgeView duxBadgeView;
        ViewGroup viewGroup = this.c;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        if (viewGroup != null) {
            familiarIMDotIcon = (FamiliarIMDotIcon) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.h_z);
        } else {
            familiarIMDotIcon = null;
        }
        this.d = familiarIMDotIcon;
        ViewGroup viewGroup2 = this.c;
        if (viewGroup2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.h_y);
        }
        ViewGroup viewGroup3 = this.c;
        if (viewGroup3 != null) {
            linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup3, R.id.h_x);
        } else {
            linearLayout = null;
        }
        this.f4218m = linearLayout;
        if (linearLayout != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, linearLayout, AFLambdaS401S0000000_42.get$arr$(38));
        }
        ViewGroup viewGroup4 = this.c;
        if (viewGroup4 != null) {
            duxAvatar = (DuxAvatar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup4, R.id.h_u);
        } else {
            duxAvatar = null;
        }
        this.l = duxAvatar;
        if (duxAvatar != null) {
            AppCompatImageView backgroundImageView = duxAvatar.getBackgroundImageView();
            if (backgroundImageView != null) {
                backgroundImageView.setVisibility(8);
            }
            duxAvatar.setAvatarInset(0);
        }
        ViewGroup viewGroup5 = this.c;
        if (viewGroup5 != null) {
            duxBadgeView = (DuxBadgeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup5, R.id.h_w);
        } else {
            duxBadgeView = null;
        }
        this.k = duxBadgeView;
        if (duxBadgeView != null) {
            duxBadgeView.LJJ(12.0f, 18);
        }
        ViewGroup viewGroup6 = this.c;
        if (viewGroup6 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup6, R.id.h_k_res_0x7f0a3906);
        }
        this.g = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
        }
        View view = this.g;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(this, 1997));
        }
    }

    public static void LJIIIZ(String msg) {
        C20637415iT.LIZ.getClass();
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20636415iJ(C20612315eQ param) {
        super(param);
        Intrinsics.checkNotNullParameter(param, "param");
        this.o = 0;
        this.r = new ArrayList();
    }

    @Override // com.ss.android.ugc.aweme.familiar.innerview.titlebar.BaseFamiliarTitleBarForm, X.InterfaceC20637815iX
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        if (z) {
            C20637415iT c20637415iT = C20637415iT.LIZ;
            boolean z2 = false;
            int iMUnreadCount = IMExternalMessageSplitService.createIIMMessageSplitServicebyMonsterPlugin(false).getIMUnreadCount();
            if (this.p && IMExternalMessageSplitService.createIIMMessageSplitServicebyMonsterPlugin(false).hasUnreadSessionData()) {
                z2 = true;
            }
            c20637415iT.getClass();
            C20637415iT.LJFF(iMUnreadCount, z2);
        }
    }

    @Override // X.InterfaceC20638415id
    public final void LIZIZ(boolean z) {
        String str;
        ValueAnimator valueAnimator;
        this.p = false;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onHeaderOpen is trigger = ");
        sb.append(z);
        LJIIIZ(StringBuilderCache.release(sb));
        if (!z) {
            ValueAnimator valueAnimator2 = this.q;
            if (valueAnimator2 != null && valueAnimator2.isRunning() && (valueAnimator = this.q) != null) {
                valueAnimator.cancel();
            }
            FamiliarIMDotIcon familiarIMDotIcon = this.d;
            if (familiarIMDotIcon != null) {
                familiarIMDotIcon.setAlpha(1.0f);
            }
            LinearLayout linearLayout = this.f4218m;
            if (linearLayout != null) {
                linearLayout.setAlpha(0.0f);
            }
        }
        C20637415iT.LIZ.getClass();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_familiar");
        if (z) {
            str = "slide_down";
        } else {
            str = "auto_expand";
        }
        eventMapBuilderNewBuilder.appendParam("enter_method", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("familiar_chat_skylight_unfold", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.familiar.innerview.skylight.notification.FamiliarIMMigrateController", "com.ss.android.ugc.aweme.familiar.innerview.skylight.notification.FamiliarIMMigrateController", "mobFamiliarChatSkylightUnfold", "(Z)V", "0");
    }

    @Override // X.InterfaceC20638415id
    public final void LIZJ(float f) {
        this.p = true;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pull ration = ration avatarsData = ");
        sb.append(this.r);
        LJIIIZ(StringBuilderCache.release(sb));
        if (!((ArrayList) this.r).isEmpty()) {
            FamiliarIMDotIcon familiarIMDotIcon = this.d;
            if (familiarIMDotIcon != null) {
                familiarIMDotIcon.setAlpha(2 * f);
            }
            LinearLayout linearLayout = this.f4218m;
            if (linearLayout != null) {
                linearLayout.setAlpha(1 - (f * 2));
                return;
            }
            return;
        }
        FamiliarIMDotIcon familiarIMDotIcon2 = this.d;
        if (familiarIMDotIcon2 == null) {
            return;
        }
        familiarIMDotIcon2.setAlpha(1.0f);
    }

    @Override // X.InterfaceC556730Llk
    public final void eP0(List<C1853330yDg> finalList) {
        int i;
        Integer num;
        Integer num2;
        AppImageUri appImageUri;
        Object objLIZ;
        Intrinsics.checkNotNullParameter(finalList, "finalList");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onQuerySession before headerClose = ");
        sb.append(this.p);
        sb.append(" avatar data size = ");
        sb.append(finalList.size());
        sb.append(", avatarsData = ");
        sb.append(this.r);
        LJIIIZ(StringBuilderCache.release(sb));
        ((ArrayList) this.r).clear();
        List<C1853330yDg> list = this.r;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = finalList.iterator();
        while (true) {
            i = 0;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            C1853330yDg c1853330yDg = (C1853330yDg) next;
            if (c1853330yDg.LIZ.length() > 0 && c1853330yDg.LJFF != null && c1853330yDg.LJI > 0) {
                arrayList.add(next);
            }
        }
        ((ArrayList) list).addAll(arrayList.subList(0, Math.min(arrayList.size(), 1)));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onQuerySession after headerClose = ");
        sb2.append(this.p);
        sb2.append(" avatar data size = ");
        sb2.append(finalList.size());
        sb2.append(", avatarsData = ");
        sb2.append(this.r);
        LJIIIZ(StringBuilderCache.release(sb2));
        if (((ArrayList) this.r).size() > 0 && IMExternalMessageSplitService.createIIMMessageSplitServicebyMonsterPlugin(false).getIMUnreadCount() > 0) {
            for (Object obj : CollectionsKt___CollectionsKt.reversed(this.r)) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                final C1853330yDg c1853330yDg2 = (C1853330yDg) obj;
                AppImageUri appImageUri2 = c1853330yDg2.LJFF;
                UrlModel urlModelLIZLLL = null;
                if ((appImageUri2 != null && appImageUri2.LIZJ() != null) || ((appImageUri = c1853330yDg2.LJFF) != null && appImageUri.LIZLLL() != null)) {
                    AppImageUri appImageUri3 = c1853330yDg2.LJFF;
                    if (appImageUri3 == null || (objLIZ = appImageUri3.LIZJ()) == null) {
                        AppImageUri appImageUri4 = c1853330yDg2.LJFF;
                        if (appImageUri4 != null) {
                            urlModelLIZLLL = appImageUri4.LIZLLL();
                        }
                        objLIZ = C2227308hI.LIZ(urlModelLIZLLL);
                        Intrinsics.checkNotNullExpressionValue(objLIZ, "convert(...)");
                    }
                    if (!Intrinsics.areEqual(this.n, c1853330yDg2.LIZ)) {
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(objLIZ);
                        lightenImageRequestBuilderLoad.LIZLLL(C10K4.LIZ(100));
                        lightenImageRequestBuilderLoad.loadBitmap(new DummyImageLoadListener() { // from class: X.15iK
                            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                            public final void onFailed(Throwable th) {
                                C20636415iJ c20636415iJ = this.a;
                                if (c1853330yDg2.LIZLLL == 20) {
                                    DuxAvatar duxAvatar = c20636415iJ.l;
                                    if (duxAvatar != null) {
                                        duxAvatar.setAvatar(R.drawable.__res_0x7f082898);
                                        return;
                                    }
                                    return;
                                }
                                DuxAvatar duxAvatar2 = c20636415iJ.l;
                                if (duxAvatar2 == null) {
                                    return;
                                }
                                duxAvatar2.setAvatar(R.drawable.__res_0x7f081df7);
                            }

                            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                            public final void onCompleted(final Bitmap bitmap) {
                                if (bitmap != null) {
                                    final C20636415iJ c20636415iJ = this.a;
                                    String str = c1853330yDg2.LIZ;
                                    String str2 = c20636415iJ.n;
                                    if (str2 != null && str2.length() != 0 && !Intrinsics.areEqual(c20636415iJ.n, str)) {
                                        final ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                        valueAnimatorOfFloat.addUpdateListener(new AUListenerS225S0100000_42(c20636415iJ, 9));
                                        valueAnimatorOfFloat.setDuration(100L);
                                        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
                                        valueAnimatorOfFloat2.addUpdateListener(new AUListenerS225S0100000_42(c20636415iJ, 8));
                                        Intrinsics.checkNotNull(valueAnimatorOfFloat2);
                                        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat2, new Animator.AnimatorListener() { // from class: X.15iM
                                            public DelegateAnimatorListener _d_p;

                                            @Override // android.animation.Animator.AnimatorListener
                                            public final void onAnimationCancel(Animator animator) {
                                                Intrinsics.checkNotNullParameter(animator, "animator");
                                            }

                                            @Override // android.animation.Animator.AnimatorListener
                                            public final void onAnimationRepeat(Animator animator) {
                                                Intrinsics.checkNotNullParameter(animator, "animator");
                                            }

                                            @Override // android.animation.Animator.AnimatorListener
                                            public final void onAnimationStart(Animator animator) {
                                                Intrinsics.checkNotNullParameter(animator, "animator");
                                            }

                                            @Override // android.animation.Animator.AnimatorListener
                                            public final void onAnimationEnd(Animator animator) {
                                                Intrinsics.checkNotNullParameter(animator, "animator");
                                                DuxAvatar duxAvatar = c20636415iJ.l;
                                                if (duxAvatar != null) {
                                                    duxAvatar.setAvatar(bitmap);
                                                }
                                                valueAnimatorOfFloat.start();
                                            }
                                        });
                                        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat2, new Animator.AnimatorListener() { // from class: X.15iL
                                            public DelegateAnimatorListener _d_p;

                                            @Override // android.animation.Animator.AnimatorListener
                                            public final void onAnimationEnd(Animator animator) {
                                                Intrinsics.checkNotNullParameter(animator, "animator");
                                            }

                                            @Override // android.animation.Animator.AnimatorListener
                                            public final void onAnimationRepeat(Animator animator) {
                                                Intrinsics.checkNotNullParameter(animator, "animator");
                                            }

                                            @Override // android.animation.Animator.AnimatorListener
                                            public final void onAnimationStart(Animator animator) {
                                                Intrinsics.checkNotNullParameter(animator, "animator");
                                            }

                                            @Override // android.animation.Animator.AnimatorListener
                                            public final void onAnimationCancel(Animator animator) {
                                                Intrinsics.checkNotNullParameter(animator, "animator");
                                                DuxAvatar duxAvatar = c20636415iJ.l;
                                                if (duxAvatar != null) {
                                                    duxAvatar.setAvatar(bitmap);
                                                }
                                                valueAnimatorOfFloat.start();
                                            }
                                        });
                                        valueAnimatorOfFloat2.setDuration(100L);
                                        valueAnimatorOfFloat2.start();
                                    } else {
                                        DuxAvatar duxAvatar = c20636415iJ.l;
                                        if (duxAvatar != null) {
                                            duxAvatar.setAvatar(bitmap);
                                        }
                                    }
                                    c20636415iJ.n = str;
                                }
                            }
                        });
                    }
                } else if (c1853330yDg2.LIZLLL == 20) {
                    DuxAvatar duxAvatar = this.l;
                    if (duxAvatar != null) {
                        duxAvatar.setAvatar(R.drawable.__res_0x7f082898);
                    }
                } else {
                    DuxAvatar duxAvatar2 = this.l;
                    if (duxAvatar2 != null) {
                        duxAvatar2.setAvatar(R.drawable.__res_0x7f081df7);
                    }
                }
                i = i2;
            }
            if (this.p) {
                Integer num3 = this.o;
                if (((num3 != null && num3.intValue() == 1) || ((num2 = this.o) != null && num2.intValue() == 0)) && this.p) {
                    this.o = 2;
                    LJIIJ(this.f4218m, this.d);
                    return;
                }
                return;
            }
            return;
        }
        Integer num4 = this.o;
        if ((num4 != null && num4.intValue() == 2) || ((num = this.o) != null && num.intValue() == 0)) {
            this.o = 1;
            if (this.p) {
                LJIIJ(this.d, this.f4218m);
                return;
            }
            FamiliarIMDotIcon familiarIMDotIcon = this.d;
            if (familiarIMDotIcon != null) {
                familiarIMDotIcon.setAlpha(1.0f);
            }
            LinearLayout linearLayout = this.f4218m;
            if (linearLayout == null) {
                return;
            }
            linearLayout.setAlpha(0.0f);
        }
    }

    public final void LJIIJ(final View view, final View view2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("toShow = ");
        sb.append(view);
        sb.append(", toHide = ");
        sb.append(view2);
        LJIIIZ(StringBuilderCache.release(sb));
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS208S0200000_1(view, view2, 25));
        Intrinsics.checkNotNull(valueAnimatorOfFloat);
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.07uk
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
                View view3 = view;
                if (view3 != null) {
                    view3.setAlpha(0.0f);
                }
                View view4 = view2;
                if (view4 != null) {
                    view4.setAlpha(1.0f);
                }
            }
        });
        this.q = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(250L);
        ValueAnimator valueAnimator = this.q;
        if (valueAnimator != null) {
            valueAnimator.start();
        }
    }

    @Override // com.ss.android.ugc.aweme.familiar.innerview.titlebar.BaseFamiliarTitleBarForm
    public void onIMUnreadCountEvent(int i, boolean z) {
        int i2;
        FamiliarIMDotIcon familiarIMDotIcon = this.d;
        if (familiarIMDotIcon != null) {
            familiarIMDotIcon.setCount(i);
        }
        DuxBadgeView duxBadgeView = this.k;
        boolean z2 = false;
        if (duxBadgeView != null) {
            if (i > 0) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            duxBadgeView.setVisibility(i2);
        }
        DuxBadgeView duxBadgeView2 = this.k;
        if (duxBadgeView2 != null) {
            duxBadgeView2.setCount(Math.min(i, 99));
        }
        if (!z) {
            C20637415iT c20637415iT = C20637415iT.LIZ;
            LinearLayout linearLayout = this.f4218m;
            if (linearLayout != null && linearLayout.getAlpha() > 0.0f) {
                z2 = true;
            }
            c20637415iT.getClass();
            C20637415iT.LJFF(i, z2);
            c20637415iT.onIMUnreadCountEvent(i);
        }
        C20637415iT c20637415iT2 = C20637415iT.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("message data unread = ");
        sb.append(i);
        String msg = StringBuilderCache.release(sb);
        c20637415iT2.getClass();
        Intrinsics.checkNotNullParameter(msg, "msg");
    }
}
