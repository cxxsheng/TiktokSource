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
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.fp.compat.ConsumerC;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.RelationDynamicLabel;
import com.ss.android.ugc.aweme.feed.model.RelationLabelUser;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FamiliarFeedCommonExtensionsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt___StringsKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: X.1D2j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2253581D2j extends C827630WRy {
    public static final int q = UnitUtils.dp2px(C2253671D2s.LIZ()) * 2;
    public static final int r = UnitUtils.dp2px(6.0d);
    public static final int s = UnitUtils.dp2px(37.0d);
    public Aweme a;
    public AppCompatImageView b;
    public C552800LfP c;
    public C552800LfP d;
    public LinearLayout e;
    public View f;
    public SmartImageView g;
    public DmtTextView h;
    public C1D2Z i;
    public List<RelationLabelUser> j;
    public final ArrayList<String> k;
    public final ArrayList<C19903612nP> l;

    /* renamed from: m, reason: collision with root package name */
    public String f4684m;
    public final String n;
    public Animator o;
    public int p;

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        EventBusWrapper.register(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        EventBusWrapper.unregister(this);
    }

    @Override // X.C827630WRy
    public final void LIZ() {
        View view = this.f;
        if (view != null) {
            view.setVisibility(8);
        }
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

    public final void LJIIL() {
        ViewGroup.LayoutParams layoutParams;
        int i;
        ViewGroup.LayoutParams layoutParams2;
        C552800LfP c552800LfP = this.d;
        ViewGroup.MarginLayoutParams marginLayoutParams = null;
        if (c552800LfP != null) {
            layoutParams = c552800LfP.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            C552800LfP c552800LfP2 = this.d;
            if (c552800LfP2 != null && (layoutParams2 = c552800LfP2.getLayoutParams()) != null) {
                i = layoutParams2.width;
            } else {
                i = 0;
            }
            marginLayoutParams.rightMargin = (-i) - C1214150hak.LIZIZ(this.d);
        }
        C552800LfP c552800LfP3 = this.d;
        if (c552800LfP3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c552800LfP3, marginLayoutParams);
        }
        C552800LfP c552800LfP4 = this.d;
        if (c552800LfP4 != null) {
            c552800LfP4.setVisibility(4);
        }
        C552800LfP c552800LfP5 = this.d;
        if (c552800LfP5 != null) {
            c552800LfP5.setAlpha(0.0f);
        }
    }

    private final int getTextMaxWidth() {
        int i;
        int i2;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        if (this.p == Integer.MIN_VALUE) {
            if (C234000oZ.LIZ()) {
                int iMin = Math.min(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 230, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), (UIUtils.getScreenWidth(getContext()) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 103, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                C552800LfP c552800LfP = this.c;
                if (c552800LfP != null && (layoutParams2 = c552800LfP.getLayoutParams()) != null) {
                    i = layoutParams2.width;
                } else {
                    i = 0;
                }
                C552800LfP c552800LfP2 = this.d;
                if (c552800LfP2 != null && (layoutParams = c552800LfP2.getLayoutParams()) != null) {
                    i2 = layoutParams.width;
                } else {
                    i2 = 0;
                }
                this.p = (iMin - s) - Math.max(i, i2);
            } else {
                this.p = UnitUtils.dp2px(202.0d) - s;
            }
        }
        return RangesKt___RangesKt.coerceAtLeast(this.p, 0);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onFamiliarRecommendRelationChangeEvent(C1023840cdn event) {
        Intrinsics.checkNotNullParameter(event, "event");
        LJIIJ(event.LIZJ, event.LIZ);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onFamiliarSelfRecommendStatusChangeEvent(C19450610wX event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!event.LIZIZ) {
            LJIIJ(event.LIZ, null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2253581D2j(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.j = new ArrayList();
        this.k = new ArrayList<>();
        this.l = new ArrayList<>();
        this.f4684m = "";
        this.n = "";
        this.p = Integer.MIN_VALUE;
    }

    public static boolean LJI(RelationDynamicLabel relationDynamicLabel) {
        ArrayList arrayList;
        if (relationDynamicLabel != null && relationDynamicLabel.getType() == 75) {
            List<RelationLabelUser> userList = relationDynamicLabel.getUserList();
            if (userList != null) {
                arrayList = new ArrayList();
                for (Object obj : userList) {
                    if (C2253591D2k.LIZIZ((RelationLabelUser) obj)) {
                        arrayList.add(obj);
                    }
                }
            } else {
                arrayList = null;
            }
            if (C1748690vUu.LIZIZ(arrayList)) {
                return true;
            }
        }
        return false;
    }

    @Override // X.C827630WRy
    public final boolean LIZLLL(Aweme aweme) {
        CopyOnWriteArraySet<String> copyOnWriteArraySet = C2253501D2b.LIZ;
        if (!C2253501D2b.LIZJ(aweme)) {
            View view = this.f;
            if (view != null) {
                view.setVisibility(8);
            }
            return false;
        }
        if (aweme != null && !TextUtils.isEmpty(aweme.getAid())) {
            C2253501D2b.LIZIZ.add(aweme.getAid());
        }
        View view2 = this.f;
        if (view2 != null) {
            view2.setVisibility(0);
        }
        View view3 = this.f;
        if (view3 != null) {
            view3.setAlpha(1.0f);
            return true;
        }
        return true;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.rec2.ui.FamiliarRecommendTagView", "com_ss_android_ugc_aweme_feed_recommend_ui_FamiliarRecommendTagView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final StringBuilder LJIIIZ(Aweme aweme, RelationDynamicLabel relationDynamicLabel) {
        AccountProxyService.userService();
        StringBuilder sb = new StringBuilder();
        List<RelationLabelUser> userList = relationDynamicLabel.getUserList();
        if (userList == null) {
            return sb;
        }
        int size = userList.size();
        C1D2Z c1d2z = this.i;
        if (c1d2z != null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            relationDynamicLabel.getUserList();
            String strLIZIZ = c1d2z.LIZIZ(context, size, aweme);
            if (strLIZIZ != null) {
                sb.append(strLIZIZ);
            }
        }
        return sb;
    }

    public final void LJII(StringBuilder sb, TextView textView) {
        this.k.clear();
        this.l.clear();
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        C1D32.LJI(context, string, this.k);
        Iterator<String> it = this.k.iterator();
        while (it.hasNext()) {
            String next = it.next();
            if (!EmojiServiceProxy.get().LJ(next).isEmpty()) {
                this.l.add(new C19903612nP(next, C1D32.LIZJ(textView, next), true));
            } else {
                this.l.add(new C19903612nP(next, textView.getPaint().measureText(next), false));
            }
        }
    }

    public final void LJIIJ(String str, String str2) {
        String aid;
        RelationDynamicLabel relationLabel;
        List<RelationLabelUser> userList;
        Aweme aweme = this.a;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (!Intrinsics.areEqual(aid, str)) {
            Aweme aweme2 = this.a;
            if (aweme2 != null && (relationLabel = aweme2.getRelationLabel()) != null && (userList = relationLabel.getUserList()) != null) {
                if ((userList instanceof Collection) && userList.isEmpty()) {
                    return;
                }
                Iterator<T> it = userList.iterator();
                while (it.hasNext()) {
                    if (Intrinsics.areEqual(String.valueOf(((RelationLabelUser) it.next()).getUid()), str2)) {
                    }
                }
                return;
            }
            return;
        }
        LJ(this.a, this.f4684m);
    }

    public final StringBuilder LJIIIIZZ(StringBuilder sb, StringBuilder sb2) {
        DmtTextView dmtTextView = this.h;
        if (dmtTextView != null) {
            String string = sb2.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            TextPaint paint = dmtTextView.getPaint();
            Intrinsics.checkNotNullExpressionValue(paint, "getPaint(...)");
            float fMeasureText = paint.measureText("... ");
            float fMeasureText2 = paint.measureText(sb.toString());
            LJII(new StringBuilder(string), dmtTextView);
            Iterator<C19903612nP> it = this.l.iterator();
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
            float fMeasureText3 = dmtTextView.getPaint().measureText(sb.toString());
            String string2 = sb2.toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            StringBuilder sbLJFF = LJFF(dmtTextView, sb, string2);
            Iterator<C19903612nP> it2 = this.l.iterator();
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

    public final void LJIIJJI(RelationDynamicLabel relationDynamicLabel, final C552800LfP c552800LfP) {
        List<RelationLabelUser> userList;
        boolean z;
        List<RelationLabelUser> userList2;
        if (relationDynamicLabel != null) {
            userList = relationDynamicLabel.getUserList();
        } else {
            userList = null;
        }
        if (userList != null && !userList.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            if (c552800LfP != null) {
                c552800LfP.setVisibility(8);
            }
            AppCompatImageView appCompatImageView = this.b;
            if (appCompatImageView != null) {
                appCompatImageView.setVisibility(0);
                return;
            }
            return;
        }
        AppCompatImageView appCompatImageView2 = this.b;
        if (appCompatImageView2 != null) {
            appCompatImageView2.setVisibility(8);
        }
        if (c552800LfP != null) {
            c552800LfP.setVisibility(0);
        }
        int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(userList.size(), 3);
        int iCoerceAtMost2 = RangesKt___RangesKt.coerceAtMost(userList.size(), 3);
        int i = q;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams((i * iCoerceAtMost2) - (r * (iCoerceAtMost2 - 1)), i);
        layoutParams.gravity = 17;
        int iDp2px = UnitUtils.dp2px(4.0d);
        layoutParams.leftMargin = iDp2px;
        layoutParams.topMargin = iDp2px;
        layoutParams.bottomMargin = iDp2px;
        if (relationDynamicLabel == null || (userList2 = relationDynamicLabel.getUserList()) == null || c552800LfP == null) {
            return;
        }
        c552800LfP.LIZIZ(C2253671D2s.LIZ(), iCoerceAtMost);
        List listTake = CollectionsKt___CollectionsKt.take(userList2, iCoerceAtMost);
        if (listTake.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = listTake.iterator();
        while (it.hasNext()) {
            UrlModel avatarThumb = ((RelationLabelUser) it.next()).getAvatarThumb();
            if (avatarThumb != null) {
                arrayList.add(avatarThumb);
            }
        }
        Iterator it2 = arrayList.iterator();
        final int i2 = 0;
        while (it2.hasNext()) {
            Object next = it2.next();
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            FrescoHelper.loadBitmapSynchronized((UrlModel) next, 0, 0, new ConsumerC() { // from class: X.0LfU
                @Override // com.ss.android.ugc.aweme.base.fp.compat.ConsumerC
                public final void accept(Object obj) {
                    final Bitmap bitmap = (Bitmap) obj;
                    if (bitmap != null) {
                        final C552800LfP c552800LfP2 = c552800LfP;
                        final int i4 = i2;
                        FamiliarFeedCommonExtensionsKt.LIZIZ(new Runnable() { // from class: X.0LfS
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                c552800LfP2.LIZJ(bitmap, Integer.valueOf(i4));
                            }
                        });
                    }
                }
            });
            i2 = i3;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c552800LfP, layoutParams);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0111  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(com.ss.android.ugc.aweme.feed.model.Aweme r14, java.lang.String r15) {
        /*
            Method dump skipped, instructions count: 1125
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2253581D2j.LJ(com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00e9  */
    @Override // X.C827630WRy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(final com.ss.android.ugc.aweme.feed.model.Aweme r7, java.lang.String r8, java.lang.String r9) {
        /*
            r6 = this;
            java.lang.String r0 = "eventType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            r3 = 0
            if (r7 == 0) goto L22
            com.ss.android.ugc.aweme.feed.model.RelationDynamicLabel r0 = r7.getRelationLabel()
        Lc:
            boolean r0 = LJI(r0)
            if (r0 != 0) goto L24
            android.view.ViewParent r1 = r6.getParent()
            boolean r0 = r1 instanceof android.view.ViewGroup
            if (r0 == 0) goto L21
            android.view.ViewGroup r1 = (android.view.ViewGroup) r1
            if (r1 == 0) goto L21
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(r1)
        L21:
            return
        L22:
            r0 = r3
            goto Lc
        L24:
            if (r7 == 0) goto L3c
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r6.a
            if (r0 == 0) goto L2e
            java.lang.String r3 = r0.getAid()
        L2e:
            java.lang.String r0 = r7.getAid()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 == 0) goto L101
            com.ss.android.ugc.aweme.feed.model.RelationDynamicLabel r3 = r7.getRelationLabel()
        L3c:
            int r1 = r6.getVisibility()
            r0 = 8
            if (r1 == r0) goto L101
            java.util.List<com.ss.android.ugc.aweme.feed.model.RelationLabelUser> r0 = r6.j
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L101
            com.ss.android.ugc.aweme.account.service.IAccountUserService r5 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            java.util.List<com.ss.android.ugc.aweme.feed.model.RelationLabelUser> r1 = r6.j
            boolean r0 = r1 instanceof java.util.Collection
            if (r0 == 0) goto Ldf
            r0 = r1
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto Ldf
        L5f:
            if (r3 == 0) goto L101
            java.util.List r0 = r3.getUserList()
            if (r0 == 0) goto L101
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.Iterator r3 = r0.iterator()
        L70:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L93
            java.lang.Object r2 = r3.next()
            r0 = r2
            com.ss.android.ugc.aweme.feed.model.RelationLabelUser r0 = (com.ss.android.ugc.aweme.feed.model.RelationLabelUser) r0
            long r0 = r0.getUid()
            java.lang.String r1 = java.lang.String.valueOf(r0)
            java.lang.String r0 = r5.getCurUserId()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L70
            r4.add(r2)
            goto L70
        L93:
            boolean r0 = r4.isEmpty()
            if (r0 != 0) goto L101
            android.content.Context r0 = r6.getContext()
            boolean r0 = r0 instanceof androidx.appcompat.app.AppCompatActivity
            if (r0 == 0) goto L101
            android.content.Context r1 = r6.getContext()
            java.lang.String r0 = "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            androidx.core.app.ComponentActivity r1 = (androidx.core.app.ComponentActivity) r1
            androidx.lifecycle.Lifecycle r0 = r1.getLifecycle()
            androidx.lifecycle.Lifecycle$State r1 = r0.getCurrentState()
            androidx.lifecycle.Lifecycle$State r0 = androidx.lifecycle.Lifecycle.State.RESUMED
            if (r1 != r0) goto L101
            if (r7 == 0) goto Lcf
            com.ss.android.ugc.aweme.feed.model.RelationDynamicLabel r1 = r7.getRelationLabel()
            if (r1 == 0) goto Lcf
            boolean r0 = LJI(r1)
            if (r0 == 0) goto Lcf
            X.0lTx r0 = new X.0lTx
            r0.<init>()
            t.TimonTransmit.android_view_View_post(r6, r0)
            return
        Lcf:
            android.view.ViewParent r1 = r6.getParent()
            boolean r0 = r1 instanceof android.view.ViewGroup
            if (r0 == 0) goto L106
            android.view.ViewGroup r1 = (android.view.ViewGroup) r1
            if (r1 == 0) goto L106
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(r1)
            return
        Ldf:
            java.util.Iterator r2 = r1.iterator()
        Le3:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L5f
            java.lang.Object r0 = r2.next()
            com.ss.android.ugc.aweme.feed.model.RelationLabelUser r0 = (com.ss.android.ugc.aweme.feed.model.RelationLabelUser) r0
            long r0 = r0.getUid()
            java.lang.String r1 = java.lang.String.valueOf(r0)
            java.lang.String r0 = r5.getCurUserId()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto Le3
        L101:
            r6.a = r7
            r6.LJ(r7, r8)
        L106:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2253581D2j.LIZIZ(com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String, java.lang.String):void");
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
        Iterator<C19903612nP> it = this.l.iterator();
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
            Iterator<C19903612nP> it2 = this.l.iterator();
            while (it2.hasNext()) {
                sb2.append(it2.next().LIZ);
            }
            Intrinsics.checkNotNull(sb2);
            return sb2;
        }
        int size = this.l.size() - 1;
        while (fMeasureText3 + fMeasureText > getTextMaxWidth() && size >= 0) {
            C19903612nP c19903612nP = this.l.get(size);
            Intrinsics.checkNotNullExpressionValue(c19903612nP, "get(...)");
            C19903612nP c19903612nP2 = c19903612nP;
            if (this.l.get(size).LIZJ || (size > 0 && (fMeasureText3 - c19903612nP2.LIZIZ) + fMeasureText > getTextMaxWidth())) {
                fMeasureText3 -= this.l.remove(size).LIZIZ;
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
        if (!C619602Nb.LIZ(this.l)) {
            C19903612nP c19903612nP3 = (C19903612nP) CollectionsKt___CollectionsKt.last((List) this.l);
            c19903612nP3.LIZIZ += fMeasureText;
            String str2 = c19903612nP3.LIZ + "...";
            Intrinsics.checkNotNullParameter(str2, "<set-?>");
            c19903612nP3.LIZ = str2;
        }
        Iterator<C19903612nP> it3 = this.l.iterator();
        while (it3.hasNext()) {
            sb2.append(it3.next().LIZ);
        }
        Intrinsics.checkNotNull(sb2);
        return sb2;
    }
}
