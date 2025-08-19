package X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Region;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.loader.SmartCircleImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.CircleImageView;
import com.ss.android.ugc.aweme.discover.model.CommentInfo;
import com.ss.android.ugc.aweme.discover.model.ProductRecommendInfo;
import com.ss.android.ugc.aweme.discover.ui.RelatedUserLayout;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import com.ss.android.ugc.aweme.widget.OverlapAvatar;
import defpackage.v2;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0YNQ, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YNQ implements C0YK6 {
    public final Integer LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;

    @Override // X.C0YK6
    public final View getContainerView() {
        return LIZJ();
    }

    public final View LIZJ() {
        Object value = this.LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    public final DmtTextView LIZLLL() {
        Object value = this.LIZLLL.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DmtTextView) value;
    }

    @Override // X.C0YK6
    public final boolean LIZ(ProductRecommendInfo recommendInfo) {
        Intrinsics.checkNotNullParameter(recommendInfo, "recommendInfo");
        if (recommendInfo.getCommentInfo() != null) {
            return true;
        }
        return false;
    }

    public C0YNQ(ViewGroup container, Integer num) {
        Intrinsics.checkNotNullParameter(container, "container");
        this.LIZ = num;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(container, 155));
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 259));
        this.LIZJ = lazy;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 260));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 261));
        Object value = lazy.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((OverlapAvatar) value).setImageViewCreator(new InterfaceC2141708Km() { // from class: X.0YNR
            @Override // X.InterfaceC2141708Km
            public final InterfaceC2141808Kn LIZ(final Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new InterfaceC2141808Kn(context) { // from class: X.0YNS
                    public final RelatedUserLayout LIZ;

                    @Override // X.InterfaceC2141808Kn
                    public final View LIZ() {
                        return this.LIZ;
                    }

                    {
                        this.LIZ = new RelatedUserLayout(context, null, 6);
                        new SmartCircleImageView(context);
                        C938603ev.LIZ(18);
                        C938603ev.LIZ(18);
                    }
                };
            }
        });
    }

    @Override // X.C0YK6
    public final void LIZIZ(ProductRecommendInfo recommendInfo, int i) {
        List<UrlModel> avatarList;
        String text;
        boolean z;
        RelatedUserLayout relatedUserLayout;
        final boolean z2;
        Intrinsics.checkNotNullParameter(recommendInfo, "recommendInfo");
        CommentInfo commentInfo = recommendInfo.getCommentInfo();
        if (commentInfo == null || (((avatarList = commentInfo.getAvatarList()) == null || avatarList.isEmpty()) && ((text = commentInfo.getText()) == null || text.length() == 0))) {
            LIZJ().setVisibility(8);
            return;
        }
        LIZJ().setVisibility(0);
        Object value = this.LIZJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        OverlapAvatar overlapAvatar = (OverlapAvatar) value;
        List<UrlModel> avatarList2 = commentInfo.getAvatarList();
        overlapAvatar.getClass();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(overlapAvatar);
        if (avatarList2 != null && !avatarList2.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            overlapAvatar.setVisibility(8);
        } else {
            overlapAvatar.setVisibility(0);
            InterfaceC2141708Km interfaceC2141708Km = overlapAvatar.a;
            Context context = overlapAvatar.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            InterfaceC2141808Kn interfaceC2141808KnLIZ = interfaceC2141708Km.LIZ(context);
            View viewLIZ = interfaceC2141808KnLIZ.LIZ();
            if ((viewLIZ instanceof RelatedUserLayout) && (relatedUserLayout = (RelatedUserLayout) viewLIZ) != null) {
                if (avatarList2 != null && !avatarList2.isEmpty()) {
                    relatedUserLayout.setVisibility(0);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(relatedUserLayout);
                    Iterator<Integer> it = RangesKt___RangesKt.downTo(avatarList2.size() - 1, 0).iterator();
                    while (it.hasNext()) {
                        int iNextInt = ((IntIterator) it).nextInt();
                        UrlModel urlModel = avatarList2.get(iNextInt);
                        final Context context2 = relatedUserLayout.getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        final int i2 = relatedUserLayout.a;
                        final int i3 = relatedUserLayout.b;
                        final int i4 = relatedUserLayout.c;
                        if (iNextInt > 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        CircleImageView circleImageView = new CircleImageView(context2, i2, i3, i4, z2) { // from class: X.04HM
                            public final int r;
                            public final int s;

                            /* renamed from: t, reason: collision with root package name */
                            public final int f1171t;
                            public final boolean u;
                            public final Path v;

                            @Override // com.facebook.drawee.view.DraweeView, android.widget.ImageView, android.view.View
                            public final void onDetachedFromWindow() {
                                super.onDetachedFromWindow();
                                ImageStopLossLanect.clearImage(this);
                            }

                            @Override // com.ss.android.ugc.aweme.base.ui.CircleImageView, android.widget.ImageView, android.view.View
                            public final void onDraw(Canvas canvas) {
                                Intrinsics.checkNotNullParameter(canvas, "canvas");
                                if (this.u) {
                                    this.v.reset();
                                    float f = -this.f1171t;
                                    int i5 = this.r;
                                    this.v.addCircle(f + (i5 / 2.0f), i5 / 2.0f, (i5 / 2.0f) + this.s, Path.Direction.CW);
                                    canvas.clipPath(this.v, Region.Op.DIFFERENCE);
                                    this.v.close();
                                }
                                super.onDraw(canvas);
                            }

                            @Override // com.ss.android.ugc.aweme.base.ui.CircleImageView, com.ss.android.ugc.aweme.base.ui.AnimatedImageView, com.ss.android.ugc.aweme.base.ui.RemoteImageView, com.facebook.drawee.view.SimpleDraweeView, com.facebook.drawee.view.GenericDraweeView, com.facebook.drawee.view.DraweeView, android.view.View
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
                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.HollowBorderCircleImageView", "com_ss_android_ugc_aweme_discover_ui_HollowBorderCircleImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                                    }
                                    return zBooleanValue;
                                }
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(context2);
                                Intrinsics.checkNotNullParameter(context2, "context");
                                this.r = i2;
                                this.s = i3;
                                this.f1171t = i4;
                                this.u = z2;
                                this.v = new Path();
                            }
                        };
                        int i5 = relatedUserLayout.a;
                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i5, i5);
                        layoutParams.setMargins(relatedUserLayout.c * iNextInt, 0, 0, 0);
                        layoutParams.gravity = 16;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(circleImageView, layoutParams);
                        GenericDraweeHierarchy hierarchy = circleImageView.getHierarchy();
                        ScalingUtils.ScaleType scaleType = ScalingUtils.ScaleType.FIT_START;
                        hierarchy.setActualImageScaleType(scaleType);
                        hierarchy.setActualImageScaleType(scaleType);
                        hierarchy.setFailureImage(relatedUserLayout.d);
                        hierarchy.setPlaceholderImage(relatedUserLayout.d);
                        FrescoHelper.LJIIJJI(urlModel, circleImageView);
                        relatedUserLayout.addView(circleImageView);
                    }
                } else {
                    relatedUserLayout.setVisibility(8);
                }
            }
            overlapAvatar.addView(interfaceC2141808KnLIZ.LIZ());
        }
        Integer num = this.LIZ;
        if (num != null) {
            int iIntValue = num.intValue();
            try {
                DmtTextView dmtTextViewLIZLLL = LIZLLL();
                Context context3 = LIZLLL().getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                dmtTextViewLIZLLL.setTextColor(C1184560gp1.LIZIZ(context3, R.color.__res_0x7f060198, iIntValue, false));
                Object value2 = this.LJ.getValue();
                Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
                Context context4 = LIZLLL().getContext();
                Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                ((DmtTextView) value2).setTextColor(C1184560gp1.LIZIZ(context4, R.color.__res_0x7f060198, iIntValue, false));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.hol.opt.rec2.com353", "bi", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        DmtTextView dmtTextViewLIZLLL2 = LIZLLL();
        Object value3 = this.LJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
        C302970BnQ.LIZ(dmtTextViewLIZLLL2, (TextView) value3, commentInfo.getText(), commentInfo.getTextSplitIndex());
    }
}
