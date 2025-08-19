package X;

import android.content.Context;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.widget.RoundedLinearLayout;
import com.bytedance.android.ec.model.response.anchorv3.AdInfoStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionDiscountLabel;
import com.bytedance.android.ec.model.response.anchorv3.SeckillInfo;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv3.view.AnchorV3GuessULikeFeedbackView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cx0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C334390Cx0 extends RelativeLayout implements InterfaceC2163308Su {
    public static final C0CSA j = new Object() { // from class: X.0CSA
    };
    public Map<Integer, View> a;
    public Disposable b;
    public C332620Cu9 c;
    public String d;
    public boolean e;
    public String f;
    public long g;
    public boolean h;
    public boolean i;

    public final View LIZ(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.v.AnchorV3GuessULikeProductView", "com_bytedance_android_shopping_anchorv3_view_AnchorV3GuessULikeProductView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C334390Cx0(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        C2162908Sq.LIZ(context, R.layout.__res_0x7f0d0cb5, this, true);
        View viewLIZ = LIZ(R.id.aoe);
        if (viewLIZ != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(viewLIZ, new View.OnLongClickListener() { // from class: X.055Z
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        return LIZ(this, view);
                    }
                    OperateMonitor.onLongClick(view, C055Z.class.getName());
                    return LIZ(this, view);
                }

                public static boolean LIZ(C055Z c055z, View view) {
                    String simpleName;
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",3,");
                            sb.append(c055z.toString());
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
                        CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.v.AnchorV3GuessULikeProductView$onLongClick$1", "com_bytedance_android_shopping_anchorv3_view_AnchorV3GuessULikeProductView$onLongClick$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    C334390Cx0 c334390Cx0 = c055z.a;
                    c334390Cx0.d = "long_press";
                    ((AnchorV3GuessULikeFeedbackView) c334390Cx0.LIZ(R.id.apn)).H1(c055z.a, null, true);
                    if (Boolean.TRUE != null) {
                        return true;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }
            });
        }
        View viewLIZ2 = LIZ(R.id.m4s);
        if (viewLIZ2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(viewLIZ2, new View.OnLongClickListener() { // from class: X.055Z
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        return LIZ(this, view);
                    }
                    OperateMonitor.onLongClick(view, C055Z.class.getName());
                    return LIZ(this, view);
                }

                public static boolean LIZ(C055Z c055z, View view) {
                    String simpleName;
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",3,");
                            sb.append(c055z.toString());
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
                        CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.v.AnchorV3GuessULikeProductView$onLongClick$1", "com_bytedance_android_shopping_anchorv3_view_AnchorV3GuessULikeProductView$onLongClick$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    C334390Cx0 c334390Cx0 = c055z.a;
                    c334390Cx0.d = "long_press";
                    ((AnchorV3GuessULikeFeedbackView) c334390Cx0.LIZ(R.id.apn)).H1(c055z.a, null, true);
                    if (Boolean.TRUE != null) {
                        return true;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }
            });
        }
        this.e = ECAppInfoService.INSTANCE.fontLargeScale();
        this.d = "";
        this.g = SystemClock.elapsedRealtime();
        this.h = true;
    }

    public final void LIZJ(SeckillInfo seckillInfo, List<PromotionDiscountLabel> list) {
        boolean z;
        int i;
        PromotionDiscountLabel promotionDiscountLabel;
        if (seckillInfo != null && seckillInfo.isInSecKill()) {
            z = true;
        } else {
            z = false;
        }
        if (!z && (list == null || list.isEmpty())) {
            LIZ(R.id.pjk).setVisibility(8);
            return;
        }
        LIZ(R.id.pjk).setVisibility(0);
        View viewLIZ = LIZ(R.id.aof);
        if (seckillInfo != null && seckillInfo.isInSecKill()) {
            i = 0;
        } else {
            i = 8;
        }
        viewLIZ.setVisibility(i);
        if (list != null && (promotionDiscountLabel = (PromotionDiscountLabel) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null) {
            LIZ(R.id.fk6).setVisibility(0);
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LIZ(R.id.fk6), R.id.as_)).setText(promotionDiscountLabel.getTag());
        } else {
            LIZ(R.id.fk6).setVisibility(8);
        }
    }

    public static void LIZLLL(int i, View view, RoundedLinearLayout roundedLinearLayout) {
        int iIndexOfChild = roundedLinearLayout.indexOfChild(view);
        if (iIndexOfChild != 1 && i != iIndexOfChild) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(roundedLinearLayout, view);
            roundedLinearLayout.addView(view, i);
        }
    }

    public final void LJ(Function1 function1, String str, Integer num) {
        AdInfoStruct adInfoStructLIZ;
        if (LIZ(R.id.apn).getVisibility() == 0) {
            ((AnchorV3GuessULikeFeedbackView) LIZ(R.id.apn)).H1(this, ProfileManager.VERSION, false);
            return;
        }
        if (function1 != null) {
            function1.invoke(num);
        }
        C334460Cx7 c334460Cx7 = C334460Cx7.LIZ;
        C332620Cu9 c332620Cu9 = this.c;
        Long lValueOf = Long.valueOf(SystemClock.elapsedRealtime() - this.g);
        c334460Cx7.getClass();
        C334460Cx7.LIZIZ("click", c332620Cu9, lValueOf, str);
        C332620Cu9 c332620Cu92 = this.c;
        if (c332620Cu92 != null) {
            adInfoStructLIZ = c332620Cu92.LIZ();
        } else {
            adInfoStructLIZ = null;
        }
        C334460Cx7.LIZJ("click", adInfoStructLIZ);
    }

    public static void LJFF(View view, int i, int i2, int i3, int i4) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.LayoutParams layoutParams = null;
        if (view != null) {
            layoutParams = view.getLayoutParams();
        }
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            if (i > -1) {
                marginLayoutParams.leftMargin = C357840Dtj.LIZIZ(Integer.valueOf(i));
            }
            if (i2 > -1) {
                marginLayoutParams.topMargin = C357840Dtj.LIZIZ(Integer.valueOf(i2));
            }
            if (i3 > -1) {
                marginLayoutParams.rightMargin = C357840Dtj.LIZIZ(Integer.valueOf(i3));
            }
            if (i4 > -1) {
                marginLayoutParams.bottomMargin = C357840Dtj.LIZIZ(Integer.valueOf(i4));
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x02d5  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x03b0  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x03d4  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x03f5 A[PHI: r10
      0x03f5: PHI (r10v1 java.lang.String) = (r10v0 java.lang.String), (r10v5 java.lang.String) binds: [B:139:0x03f1, B:95:0x02c3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:144:0x03fa A[PHI: r9 r10
      0x03fa: PHI (r9v2 java.util.List<com.bytedance.android.ec.model.response.anchorv3.PromotionProductServiceStruct>) = 
      (r9v1 java.util.List<com.bytedance.android.ec.model.response.anchorv3.PromotionProductServiceStruct>)
      (r9v4 java.util.List<com.bytedance.android.ec.model.response.anchorv3.PromotionProductServiceStruct>)
     binds: [B:142:0x03f6, B:98:0x02cd] A[DONT_GENERATE, DONT_INLINE]
      0x03fa: PHI (r10v2 java.lang.String) = (r10v1 java.lang.String), (r10v4 java.lang.String) binds: [B:142:0x03f6, B:98:0x02cd] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:159:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x02cf  */
    /* JADX WARN: Type inference failed for: r7v12, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v8, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v9, types: [T, java.lang.String] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(final com.bytedance.android.shopping.anchorv3.guessulike.model.ItemCardRecommendReasonStruct r19, com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct r20, boolean r21, final java.lang.Integer r22, final java.lang.String r23, final X.C332610Cu8 r24, boolean r25) {
        /*
            Method dump skipped, instructions count: 1144
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C334390Cx0.LIZIZ(com.bytedance.android.shopping.anchorv3.guessulike.model.ItemCardRecommendReasonStruct, com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct, boolean, java.lang.Integer, java.lang.String, X.0Cu8, boolean):void");
    }
}
