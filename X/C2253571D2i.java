package X;

import android.animation.Animator;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.fp.compat.ConsumerC;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.RelationDynamicLabel;
import com.ss.android.ugc.aweme.feed.model.RelationLabelUser;
import com.ss.android.ugc.aweme.feed.recommend.list.view.FamiliarRecommendUsersDialog;
import com.ss.android.ugc.aweme.feed.recommend.model.FRTagInfo;
import com.ss.android.ugc.aweme.feed.recommend.postscript.FRPostscriptGuideBeat;
import com.ss.android.ugc.aweme.feed.recommend.postscript.FRPostscriptGuideBeatV2;
import com.ss.android.ugc.aweme.feed.recommend.postscript.FRPostscriptUtils;
import com.ss.android.ugc.aweme.feed.recommend.utils.FamiliarRecommendMobUtils;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FamiliarFeedCommonExtensionsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.FriendRecommendInfoStruct;
import com.ss.ugc.aweme.FriendRecommendLabelUserStruct;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.StringsKt___StringsKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import t.TimonTransmit;

/* renamed from: X.1D2i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2253571D2i extends C827630WRy {

    /* renamed from: t, reason: collision with root package name */
    public static final int f4682t = UnitUtils.dp2px(C2253681D2t.LIZ()) * 2;
    public static final int u = UnitUtils.dp2px(6.0d);
    public static final int v = UnitUtils.dp2px(37.0d);
    public AppCompatImageView a;
    public C552800LfP b;
    public C552800LfP c;
    public LinearLayout d;
    public View e;
    public SmartImageView f;
    public SmartImageView g;
    public DmtTextView h;
    public C1D2Z i;
    public final ArrayList<String> j;
    public final ArrayList<C19903612nP> k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public String f4683m;
    public boolean n;
    public FRTagInfo o;
    public final transient AtomicBoolean p;
    public Animator q;
    public int r;
    public final C03XQ s;

    @Override // X.C827630WRy
    public final void LIZ() {
        View view = this.e;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        EventBusWrapper.register(this);
        AccountProxyService.userService().addUserChangeListener(this.s);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        EventBusWrapper.unregister(this);
        AccountProxyService.userService().removeUserChangeListener(this.s);
    }

    private final LinearLayout.LayoutParams getHeartIconParam() {
        int iDp2px = UnitUtils.dp2px(16.0d);
        Integer numLJ = C19452010wl.LIZIZ.LIZ().LJ(Integer.valueOf(iDp2px));
        if (numLJ != null) {
            iDp2px = numLJ.intValue();
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(iDp2px, iDp2px);
        int iDp2px2 = UnitUtils.dp2px(6.0d);
        layoutParams.gravity = 17;
        layoutParams.leftMargin = iDp2px2;
        layoutParams.rightMargin = UnitUtils.dp2px(2.0d);
        layoutParams.topMargin = iDp2px2;
        layoutParams.bottomMargin = iDp2px2;
        return layoutParams;
    }

    @Override // X.C827630WRy
    public final void LIZJ() {
        FRTagInfo fRTagInfo;
        if (!this.n && (fRTagInfo = this.o) != null) {
            CopyOnWriteArraySet<String> copyOnWriteArraySet = C2253501D2b.LIZ;
            if (C2253501D2b.LIZIZ(fRTagInfo.LIZ, this.l)) {
                FamiliarRecommendMobUtils.LJIIJ(fRTagInfo.LIZ, fRTagInfo.LIZJ, "show", this.l, this.f4683m, "friends_watching_show_button");
                LJIIIZ();
            }
        }
        this.n = false;
    }

    public final void LJIIL() {
        ViewGroup.LayoutParams layoutParams;
        int i;
        ViewGroup.LayoutParams layoutParams2;
        C552800LfP c552800LfP = this.c;
        ViewGroup.MarginLayoutParams marginLayoutParams = null;
        if (c552800LfP != null) {
            layoutParams = c552800LfP.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            C552800LfP c552800LfP2 = this.c;
            if (c552800LfP2 != null && (layoutParams2 = c552800LfP2.getLayoutParams()) != null) {
                i = layoutParams2.width;
            } else {
                i = 0;
            }
            marginLayoutParams.rightMargin = (-i) - C1214150hak.LIZIZ(this.c);
        }
        C552800LfP c552800LfP3 = this.c;
        if (c552800LfP3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c552800LfP3, marginLayoutParams);
        }
        C552800LfP c552800LfP4 = this.c;
        if (c552800LfP4 != null) {
            c552800LfP4.setVisibility(4);
        }
        C552800LfP c552800LfP5 = this.c;
        if (c552800LfP5 != null) {
            c552800LfP5.setAlpha(0.0f);
        }
    }

    private final int getTextMaxWidth() {
        int i;
        int i2;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        if (this.r == Integer.MIN_VALUE) {
            if (C234000oZ.LIZ()) {
                int iMin = Math.min(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 230, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), (UIUtils.getScreenWidth(getContext()) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 103, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                C552800LfP c552800LfP = this.b;
                if (c552800LfP != null && (layoutParams2 = c552800LfP.getLayoutParams()) != null) {
                    i = layoutParams2.width;
                } else {
                    i = 0;
                }
                C552800LfP c552800LfP2 = this.c;
                if (c552800LfP2 != null && (layoutParams = c552800LfP2.getLayoutParams()) != null) {
                    i2 = layoutParams.width;
                } else {
                    i2 = 0;
                }
                this.r = (iMin - v) - Math.max(i, i2);
            } else {
                this.r = UnitUtils.dp2px(202.0d) - v;
            }
        }
        return RangesKt___RangesKt.coerceAtLeast(this.r, 0);
    }

    public final void LJIIIZ() {
        final SmartImageView smartImageView;
        if (this.p.get()) {
            return;
        }
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        FragmentActivity fragmentActivityLIZJ = IMExtensionsKt.LIZJ(context);
        if (fragmentActivityLIZJ != null && (smartImageView = this.f) != null && smartImageView.getVisibility() == 0 && 1 != 0) {
            if (C1212710hYQ.LIZ()) {
                if (!FRPostscriptGuideBeatV2.LJ.LIZIZ()) {
                    return;
                }
            } else if (!FRPostscriptGuideBeat.LJ.LIZIZ()) {
                return;
            }
            DuxPopover.Builder builder = new DuxPopover.Builder(fragmentActivityLIZJ);
            String strLJFF = C967230bAU.LIZIZ().LJFF();
            if (strLJFF == null || !(!StringsKt__StringsKt.isBlank(strLJFF))) {
                strLJFF = "留下你的想法吧";
            }
            builder.setBubbleText(strLJFF);
            InterfaceC1036180cxh interfaceC1036180cxh = new InterfaceC1036180cxh() { // from class: X.1D2w
                @Override // X.InterfaceC1036180cxh
                public final void bubbleShow() {
                    if (C1212710hYQ.LIZ()) {
                        FRPostscriptGuideBeatV2.LJ.getClass();
                        ((C1D5L) FRPostscriptGuideBeatV2.LJFF.getValue()).trigger();
                        ((C1D5L) FRPostscriptGuideBeatV2.LJI.getValue()).trigger();
                    }
                    FRPostscriptGuideBeat.LJ.getClass();
                    ((C1D5L) FRPostscriptGuideBeat.LJFF.getValue()).trigger();
                    ((C1D5L) FRPostscriptGuideBeat.LJI.getValue()).trigger();
                }
            };
            builder.getClass();
            builder.LJIJJLI = interfaceC1036180cxh;
            builder.setBgColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(fragmentActivityLIZJ, R.color.__res_0x7f0601d2));
            final DuxPopover duxPopoverBuild = builder.build();
            this.p.set(true);
            TimonTransmit.android_view_View_postDelayed(this, new Runnable() { // from class: X.0Wbd
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    duxPopoverBuild.show(smartImageView, 48, true, 0.0f, 0, -MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    this.p.set(false);
                }
            }, 600L);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onFamiliarRecommendRelationChangeEvent(C1023840cdn event) {
        Intrinsics.checkNotNullParameter(event, "event");
        LJIIJ(event.LIZJ, event.LIZ);
    }

    public static boolean LJI(FRTagInfo fRTagInfo) {
        RelationDynamicLabel relationLabel = fRTagInfo.LIZ.getRelationLabel();
        if (relationLabel != null && relationLabel.getType() == 75) {
            Set<String> set = FRPostscriptUtils.LIZ;
            if (FRPostscriptUtils.LIZLLL(fRTagInfo.LIZ)) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2253571D2i(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.j = new ArrayList<>();
        this.k = new ArrayList<>();
        this.l = "";
        this.f4683m = "";
        this.p = new AtomicBoolean(false);
        this.r = Integer.MIN_VALUE;
        this.s = new C03XQ("FRTagViewV2", new ALambdaS932S0100000_48(this, 124));
    }

    @Override // X.C827630WRy
    public final boolean LIZLLL(Aweme aweme) {
        CopyOnWriteArraySet<String> copyOnWriteArraySet = C2253501D2b.LIZ;
        if (!C2253501D2b.LIZJ(aweme)) {
            View view = this.e;
            if (view != null) {
                view.setVisibility(8);
            }
            return false;
        }
        if (aweme != null && !TextUtils.isEmpty(aweme.getAid())) {
            C2253501D2b.LIZIZ.add(aweme.getAid());
        }
        View view2 = this.e;
        if (view2 != null) {
            view2.setVisibility(0);
        }
        View view3 = this.e;
        if (view3 != null) {
            view3.setAlpha(1.0f);
            return true;
        }
        return true;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onFamiliarSelfRecommendStatusChangeEvent(C19450610wX event) {
        Aweme aweme;
        Intrinsics.checkNotNullParameter(event, "event");
        FRTagInfo fRTagInfo = this.o;
        if (fRTagInfo != null && (aweme = fRTagInfo.LIZ) != null && Intrinsics.areEqual(event.LIZ, aweme.getAid())) {
            Set<String> set = C2253541D2f.LIZ;
            C2253541D2f.LIZJ(Boolean.valueOf(event.LIZIZ), aweme, false);
        }
        if (!event.LIZIZ) {
            LJIIJ(event.LIZ, null);
        }
    }

    @Override // X.C827630WRy, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.rec2.ui.FamiliarRecommendTagViewV2", "com_ss_android_ugc_aweme_feed_recommend_ui_FamiliarRecommendTagViewV2_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onSubmitPostscriptEvent(C547230LRm event) {
        String str;
        Intrinsics.checkNotNullParameter(event, "event");
        FRTagInfo fRTagInfo = this.o;
        if (fRTagInfo == null || !TextUtils.equals(event.LIZIZ.LIZ, fRTagInfo.LIZ.getAid())) {
            return;
        }
        if (event.LIZ) {
            Aweme aweme = fRTagInfo.LIZ;
            if (aweme.friendRecommendInfo == null) {
                aweme.friendRecommendInfo = new FriendRecommendInfoStruct();
            }
            FriendRecommendInfoStruct friendRecommendInfoStruct = fRTagInfo.LIZ.friendRecommendInfo;
            if (friendRecommendInfoStruct != null) {
                Set<String> set = FRPostscriptUtils.LIZ;
                FriendRecommendLabelUserStruct friendRecommendLabelUserStructLIZ = FRPostscriptUtils.LIZ(friendRecommendInfoStruct.primaryLabelUser);
                friendRecommendLabelUserStructLIZ.recommendPostscript = event.LIZIZ.LIZIZ;
                friendRecommendInfoStruct.primaryLabelUser = friendRecommendLabelUserStructLIZ;
            }
            FRTagInfo fRTagInfoLIZ = FRTagInfo.Companion.LIZ(fRTagInfo.LIZ);
            Aweme aweme2 = fRTagInfoLIZ.LIZ;
            FriendRecommendLabelUserStruct friendRecommendLabelUserStruct = fRTagInfoLIZ.LIZJ;
            String str2 = this.l;
            String str3 = this.f4683m;
            C2253611D2m c2253611D2m = FamiliarRecommendUsersDialog.Companion;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            c2253611D2m.getClass();
            if (C2253611D2m.LIZ(context)) {
                str = "friends_like_list_head_button";
            } else {
                str = "friends_watching_show_button";
            }
            FamiliarRecommendMobUtils.LJIIJ(aweme2, friendRecommendLabelUserStruct, "send", str2, str3, str);
            this.o = fRTagInfoLIZ;
        } else {
            Aweme aweme3 = fRTagInfo.LIZ;
            FriendRecommendInfoStruct friendRecommendInfoStruct2 = aweme3.friendRecommendInfo;
            if (friendRecommendInfoStruct2 != null) {
                friendRecommendInfoStruct2.primaryLabelUser = null;
            }
            this.o = FRTagInfo.Companion.LIZ(aweme3);
        }
        FRTagInfo fRTagInfo2 = this.o;
        if (fRTagInfo2 != null) {
            LJ(fRTagInfo2, this.l, this.f4683m);
        }
    }

    public final StringBuilder LJIIIIZZ(FRTagInfo fRTagInfo) {
        StringBuilder sb = new StringBuilder("\u200e");
        C1D2Z c1d2z = this.i;
        if (c1d2z != null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            c1d2z.LJFF(context, sb, fRTagInfo);
        }
        StringBuilder sb2 = new StringBuilder();
        C1D2Z c1d2z2 = this.i;
        if (c1d2z2 != null) {
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            String strLIZJ = c1d2z2.LIZJ(context2, fRTagInfo.LIZIZ.size(), fRTagInfo);
            if (strLIZJ != null) {
                sb2.append(strLIZJ);
            }
        }
        DmtTextView dmtTextView = this.h;
        if (dmtTextView != null) {
            StringBuilder sb3 = new StringBuilder();
            if (fRTagInfo.LIZJ == null) {
                String string = sb2.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                TextPaint paint = dmtTextView.getPaint();
                Intrinsics.checkNotNullExpressionValue(paint, "getPaint(...)");
                float fMeasureText = paint.measureText("... ");
                float fMeasureText2 = paint.measureText(sb.toString());
                LJII(new StringBuilder(string), dmtTextView);
                Iterator<C19903612nP> it = this.k.iterator();
                float f = 0.0f;
                while (it.hasNext()) {
                    f += it.next().LIZIZ;
                }
                if (fMeasureText2 + f > getTextMaxWidth()) {
                    int iDp2px = UnitUtils.dp2px(40.0d);
                    while (fMeasureText2 + fMeasureText + f > getTextMaxWidth() && fMeasureText2 > iDp2px) {
                        int i = -1;
                        if (Character.isLowSurrogate(StringsKt___StringsKt.last(sb))) {
                            int length = sb.length() - 1;
                            if (length >= 0) {
                                while (true) {
                                    int i2 = length - 1;
                                    if (Character.isHighSurrogate(sb.charAt(length))) {
                                        i = length;
                                        break;
                                    }
                                    if (i2 < 0) {
                                        break;
                                    }
                                    length = i2;
                                }
                            }
                            sb.delete(i, sb.length());
                        } else {
                            sb.deleteCharAt(sb.length() - 1);
                        }
                        fMeasureText2 = paint.measureText(sb.toString());
                    }
                    sb.append("... ");
                }
                sb3.append((CharSequence) sb);
            }
            float fMeasureText3 = dmtTextView.getPaint().measureText(sb3.toString());
            String string2 = sb2.toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            StringBuilder sbLJFF = LJFF(dmtTextView, sb3, string2);
            Iterator<C19903612nP> it2 = this.k.iterator();
            while (it2.hasNext()) {
                fMeasureText3 += it2.next().LIZIZ;
            }
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams((int) fMeasureText3, -2);
            layoutParams.leftMargin = UnitUtils.dp2px(4.0d);
            layoutParams.gravity = 16;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtTextView, layoutParams);
            return sbLJFF;
        }
        return new StringBuilder();
    }

    public final void LJII(StringBuilder sb, TextView textView) {
        this.j.clear();
        this.k.clear();
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        C1D32.LJI(context, string, this.j);
        Iterator<String> it = this.j.iterator();
        while (it.hasNext()) {
            String next = it.next();
            if (!EmojiServiceProxy.get().LJ(next).isEmpty()) {
                this.k.add(new C19903612nP(next, C1D32.LIZJ(textView, next), true));
            } else {
                this.k.add(new C19903612nP(next, textView.getPaint().measureText(next), false));
            }
        }
    }

    public final void LJIIJ(String str, String str2) {
        Long lValueOf;
        FRTagInfo fRTagInfo = this.o;
        if (fRTagInfo != null) {
            if (!Intrinsics.areEqual(fRTagInfo.LIZ.getAid(), str)) {
                List<FriendRecommendLabelUserStruct> list = fRTagInfo.LIZIZ;
                if ((list instanceof Collection) && list.isEmpty()) {
                    return;
                }
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    RelationLabelUser relationLabelUser = ((FriendRecommendLabelUserStruct) it.next()).user;
                    if (relationLabelUser != null) {
                        lValueOf = Long.valueOf(relationLabelUser.getUid());
                    } else {
                        lValueOf = null;
                    }
                    if (Intrinsics.areEqual(String.valueOf(lValueOf), str2)) {
                    }
                }
                return;
            }
            FRTagInfo fRTagInfoLIZ = FRTagInfo.Companion.LIZ(fRTagInfo.LIZ);
            LJ(fRTagInfoLIZ, this.l, this.f4683m);
            this.o = fRTagInfoLIZ;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Iterable, java.util.List] */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.util.List] */
    public final void LJIIJJI(FRTagInfo fRTagInfo, final C552800LfP c552800LfP) {
        int iCoerceAtMost;
        ?? arrayList;
        UrlModel avatarThumb;
        RelationLabelUser relationLabelUser;
        if (fRTagInfo.LIZIZ.isEmpty()) {
            if (c552800LfP != null) {
                c552800LfP.setVisibility(8);
            }
            AppCompatImageView appCompatImageView = this.a;
            if (appCompatImageView != null) {
                appCompatImageView.setVisibility(0);
                return;
            }
            return;
        }
        AppCompatImageView appCompatImageView2 = this.a;
        if (appCompatImageView2 != null) {
            appCompatImageView2.setVisibility(8);
        }
        if (c552800LfP != null) {
            c552800LfP.setVisibility(0);
        }
        if (fRTagInfo.LIZJ != null) {
            iCoerceAtMost = 1;
        } else {
            iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(fRTagInfo.LIZIZ.size(), 3);
        }
        if (c552800LfP == null) {
            return;
        }
        c552800LfP.LIZIZ(C2253681D2t.LIZ(), iCoerceAtMost);
        FriendRecommendLabelUserStruct friendRecommendLabelUserStruct = fRTagInfo.LIZJ;
        if (friendRecommendLabelUserStruct == null || (relationLabelUser = friendRecommendLabelUserStruct.user) == null || (arrayList = CollectionsKt__CollectionsJVMKt.listOf(relationLabelUser)) == 0) {
            List listTake = CollectionsKt___CollectionsKt.take(fRTagInfo.LIZIZ, iCoerceAtMost);
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listTake, 10));
            Iterator it = listTake.iterator();
            while (it.hasNext()) {
                arrayList.add(((FriendRecommendLabelUserStruct) it.next()).user);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        for (RelationLabelUser relationLabelUser2 : arrayList) {
            if (relationLabelUser2 != null && (avatarThumb = relationLabelUser2.getAvatarThumb()) != null) {
                arrayList2.add(avatarThumb);
            }
        }
        Iterator it2 = arrayList2.iterator();
        final int i = 0;
        while (it2.hasNext()) {
            Object next = it2.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            FrescoHelper.loadBitmapSynchronized((UrlModel) next, 0, 0, new ConsumerC() { // from class: X.0LfV
                @Override // com.ss.android.ugc.aweme.base.fp.compat.ConsumerC
                public final void accept(Object obj) {
                    final Bitmap bitmap = (Bitmap) obj;
                    if (bitmap != null) {
                        final C552800LfP c552800LfP2 = c552800LfP;
                        final int i3 = i;
                        FamiliarFeedCommonExtensionsKt.LIZIZ(new Runnable() { // from class: X.0LfT
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                c552800LfP2.LIZJ(bitmap, Integer.valueOf(i3));
                            }
                        });
                    }
                }
            });
            i = i2;
        }
        int i3 = f4682t;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams((i3 * iCoerceAtMost) - (u * (iCoerceAtMost - 1)), i3);
        layoutParams.gravity = 17;
        int iDp2px = UnitUtils.dp2px(4.0d);
        layoutParams.leftMargin = iDp2px;
        layoutParams.topMargin = iDp2px;
        layoutParams.bottomMargin = iDp2px;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c552800LfP, layoutParams);
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0165 A[EDGE_INSN: B:108:0x0165->B:79:0x0165 BREAK  A[LOOP:1: B:83:0x0176->B:110:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0165 A[EDGE_INSN: B:108:0x0165->B:79:0x0165 BREAK  A[LOOP:1: B:83:0x0176->B:110:?]] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x017c  */
    @Override // X.C827630WRy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(com.ss.android.ugc.aweme.feed.model.Aweme r18, java.lang.String r19, java.lang.String r20) {
        /*
            Method dump skipped, instructions count: 489
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2253571D2i.LIZIZ(com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String, java.lang.String):void");
    }

    public final StringBuilder LJFF(DmtTextView dmtTextView, StringBuilder sb, String str) {
        TextPaint paint = dmtTextView.getPaint();
        Intrinsics.checkNotNullExpressionValue(paint, "getPaint(...)");
        float fMeasureText = paint.measureText("...");
        float fMeasureText2 = paint.measureText(sb.toString());
        StringBuilder sb2 = new StringBuilder();
        sb2.append((CharSequence) sb);
        LJII(new StringBuilder(str), dmtTextView);
        float fMeasureText3 = paint.measureText(sb.toString());
        Iterator<C19903612nP> it = this.k.iterator();
        while (it.hasNext()) {
            fMeasureText3 += it.next().LIZIZ;
        }
        if (fMeasureText2 > getTextMaxWidth()) {
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            StringsKt.clear(sb);
            return LJFF(dmtTextView, sb, string);
        }
        if (fMeasureText3 <= getTextMaxWidth()) {
            Iterator<C19903612nP> it2 = this.k.iterator();
            while (it2.hasNext()) {
                sb2.append(it2.next().LIZ);
            }
            Intrinsics.checkNotNull(sb2);
            return sb2;
        }
        int size = this.k.size() - 1;
        while (fMeasureText3 + fMeasureText > getTextMaxWidth() && size >= 0) {
            C19903612nP c19903612nP = this.k.get(size);
            Intrinsics.checkNotNullExpressionValue(c19903612nP, "get(...)");
            C19903612nP c19903612nP2 = c19903612nP;
            if (this.k.get(size).LIZJ || (size > 0 && (fMeasureText3 - c19903612nP2.LIZIZ) + fMeasureText > getTextMaxWidth())) {
                fMeasureText3 -= this.k.remove(size).LIZIZ;
                size--;
            } else {
                float fMeasureText4 = c19903612nP2.LIZIZ;
                float f = fMeasureText3 - fMeasureText4;
                StringBuilder sb3 = new StringBuilder(c19903612nP2.LIZ);
                while (fMeasureText3 + fMeasureText > getTextMaxWidth() && sb3.length() > 0) {
                    if (Character.isLowSurrogate(StringsKt___StringsKt.last(sb3))) {
                        int i = -1;
                        int length = sb3.length() - 1;
                        if (length >= 0) {
                            while (true) {
                                int i2 = length - 1;
                                if (Character.isHighSurrogate(sb3.charAt(length))) {
                                    i = length;
                                    break;
                                }
                                if (i2 < 0) {
                                    break;
                                }
                                length = i2;
                            }
                        }
                        sb3.delete(i, sb3.length());
                    } else {
                        sb3.deleteCharAt(sb3.length() - 1);
                    }
                    fMeasureText4 = paint.measureText(sb3.toString());
                    fMeasureText3 = f + fMeasureText4;
                }
                String string2 = sb3.toString();
                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                c19903612nP2.LIZ = string2;
                c19903612nP2.LIZIZ = fMeasureText4;
            }
        }
        if (!C619602Nb.LIZ(this.k)) {
            C19903612nP c19903612nP3 = (C19903612nP) CollectionsKt___CollectionsKt.last((List) this.k);
            c19903612nP3.LIZIZ += fMeasureText;
            String str2 = c19903612nP3.LIZ + "...";
            Intrinsics.checkNotNullParameter(str2, "<set-?>");
            c19903612nP3.LIZ = str2;
        }
        Iterator<C19903612nP> it3 = this.k.iterator();
        while (it3.hasNext()) {
            sb2.append(it3.next().LIZ);
        }
        Intrinsics.checkNotNull(sb2);
        return sb2;
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x0386  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x03d6  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x03f0  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x03f3  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x02c8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(com.ss.android.ugc.aweme.feed.recommend.model.FRTagInfo r15, java.lang.String r16, java.lang.String r17) {
        /*
            Method dump skipped, instructions count: 1098
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2253571D2i.LJ(com.ss.android.ugc.aweme.feed.recommend.model.FRTagInfo, java.lang.String, java.lang.String):void");
    }
}
