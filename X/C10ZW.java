package X;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.util.TypedValue;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import bytekn.foundation.logger.Log;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.dmt.ui.common.CenterImageSpan;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.mate.add.MateButton;
import com.ss.android.ugc.aweme.profile.experiment.ProfileRelationManageOptimizeEnable;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import com.ss.android.ugc.aweme.social.experiment.MateAndFollowCoexistExp;
import com.ss.android.ugc.aweme.social.relation.utils.AddMateUtils;
import com.ss.android.ugc.aweme.utils.RelationLog;
import com.ss.ugc.aweme.MateRelationStructData;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.10ZW, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10ZW {
    public static final int LIZJ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 36, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public final InterfaceC19308610Zd LIZ;
    public Pair<String, MateRelationStructData> LIZIZ;

    public final boolean LIZJ() {
        if (!LJ() && !LJI()) {
            return false;
        }
        return true;
    }

    public final MateButton LIZIZ() {
        if (MateAndFollowCoexistExp.LIZ()) {
            return this.LIZ.LJIIZILJ().getSecond();
        }
        return this.LIZ.LJIIZILJ().getFirst();
    }

    public final boolean LJI() {
        boolean zLJI = ViewUtils.LJI(LIZIZ());
        boolean zLJI2 = ViewUtils.LJI(this.LIZ.LJI());
        if (MateAndFollowCoexistExp.LIZ() && zLJI && zLJI2) {
            return true;
        }
        return false;
    }

    public final void LJIIL() {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        if (MateAndFollowCoexistExp.LIZ()) {
            ViewGroup.LayoutParams layoutParams = this.LIZ.LIZIZ().getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.leftMargin = 0;
            }
        }
    }

    public final boolean LIZLLL() {
        boolean z;
        int iLIZ = LIZ(3);
        int iLJIIJ = LJIIJ();
        Log log = Log.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isAdaptedForSmallScreen calculateOneBtnWidth = ");
        sb.append(iLIZ);
        sb.append(", oneButtonMinWidth = ");
        sb.append(iLJIIJ);
        sb.append(", result = ");
        if (iLIZ < iLJIIJ) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        log.d("ProfileMateBtnController", StringBuilderCache.release(sb));
        if (iLIZ < iLJIIJ) {
            return true;
        }
        return false;
    }

    public final boolean LJFF() {
        boolean zLJI = ViewUtils.LJI(this.LIZ.LJIIJ());
        Log log = Log.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isMateFollowSendMsgCoexist sendMsgBtnVisible = ");
        sb.append(zLJI);
        log.d("ProfileMateBtnController", StringBuilderCache.release(sb));
        if (LJ() && zLJI) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJ() {
        /*
            r6 = this;
            com.ss.android.ugc.aweme.mate.add.MateButton r0 = r6.LIZIZ()
            boolean r4 = com.ss.android.ugc.aweme.base.utils.ViewUtils.LJI(r0)
            X.10Zd r0 = r6.LIZ
            android.view.ViewGroup r1 = r0.LIZIZ()
            boolean r0 = com.ss.android.ugc.aweme.base.utils.ViewUtils.LJI(r1)
            r5 = 1
            if (r0 == 0) goto L28
            com.bytedance.ies.ugc.aweme.dito.utils.DitoUIUtils r0 = com.bytedance.ies.ugc.aweme.dito.utils.DitoUIUtils.INSTANCE
            java.util.List r1 = r0.getChildren(r1)
            boolean r0 = r1 instanceof java.util.Collection
            if (r0 == 0) goto L53
            r0 = r1
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L53
        L28:
            r3 = 0
        L29:
            bytekn.foundation.logger.Log r2 = bytekn.foundation.logger.Log.INSTANCE
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "isMateFollowCoexist mateButtonVisible = "
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = ", followRelatedBtnVisible = "
            r1.append(r0)
            r1.append(r3)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "ProfileMateBtnController"
            r2.d(r0, r1)
            boolean r0 = com.ss.android.ugc.aweme.social.experiment.MateAndFollowCoexistExp.LIZ()
            if (r0 == 0) goto L6b
            if (r4 == 0) goto L6b
            if (r3 == 0) goto L6b
            return r5
        L53:
            java.util.Iterator r1 = r1.iterator()
        L57:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L28
            java.lang.Object r0 = r1.next()
            android.view.View r0 = (android.view.View) r0
            boolean r0 = com.ss.android.ugc.aweme.base.utils.ViewUtils.LJI(r0)
            if (r0 == 0) goto L57
            r3 = 1
            goto L29
        L6b:
            r5 = 0
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C10ZW.LJ():boolean");
    }

    public final void LJIILJJIL() {
        TextView textViewLJIIJ = this.LIZ.LJIIJ();
        Context context = textViewLJIIJ.getContext();
        Drawable drawable = ContextCompat.getDrawable(context, R.drawable.__res_0x7f082aac);
        if (drawable != null) {
            ProfileLargeFontModeUtil.LIZ.getClass();
            drawable.setBounds(0, 0, ProfileLargeFontModeUtil.LJIILIIL(16), ProfileLargeFontModeUtil.LJIILIIL(16));
            DrawableCompat.setTint(drawable, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextPrimary));
        } else {
            drawable = null;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
        spannableStringBuilder.setSpan(new CenterImageSpan(drawable), 0, 1, 1);
        textViewLJIIJ.setText(spannableStringBuilder);
    }

    public final int LJIIJ() {
        Paint paint;
        float f = 8;
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        int i = AddMateUtils.LIZ;
        int i2 = AddMateUtils.LIZ;
        int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        TextView textView = LIZIZ().getTextView();
        if (textView == null || (paint = textView.getPaint()) == null) {
            paint = new Paint();
        }
        int iMeasureText = (int) paint.measureText("通过申请");
        int iRoundToInt3 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        int i3 = iRoundToInt + i2 + iRoundToInt2 + iMeasureText + iRoundToInt3;
        Log log = Log.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("oneButtonFixedMinWidth leftMargin = ");
        sb.append(iRoundToInt);
        sb.append(", iconWidth = ");
        sb.append(i2);
        sb.append(", marginIconAndTextWidth = ");
        sb.append(iRoundToInt2);
        sb.append(", textWidth = ");
        sb.append(iMeasureText);
        sb.append(", rightMargin = ");
        sb.append(iRoundToInt3);
        sb.append(", result = ");
        sb.append(i3);
        log.d("ProfileMateBtnController", StringBuilderCache.release(sb));
        return i3;
    }

    public final void LJIIJJI() {
        int i;
        int i2;
        int width;
        int width2;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        if (!MateAndFollowCoexistExp.LIZ()) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = this.LIZ.LIZIZ().getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.leftMargin = C10ZV.L1;
        }
        int i3 = 3;
        int i4 = 0;
        if (LJFF()) {
            if (LIZLLL()) {
                Log.INSTANCE.d("ProfileMateBtnController", "resizeBtnSize show 3 button coexist with small screen");
                if (ProfileRelationManageOptimizeEnable.LIZ()) {
                    width = LJIIJ();
                } else {
                    int i5 = PandaViewUtils.LJII * 2;
                    if (!ViewUtils.LJI(this.LIZ.LJIIIIZZ()) && !ViewUtils.LJI(this.LIZ.LJIILJJIL())) {
                        i2 = 0;
                    } else {
                        i2 = C10ZV.y1 + C10ZV.L1;
                    }
                    width = ((((this.LIZ.getRootView().getWidth() - i5) - i2) - LIZJ) - (C10ZV.L1 * 5)) / 2;
                }
                LIZIZ().getLayoutParams().width = width;
                ViewGroup.LayoutParams layoutParams2 = this.LIZ.LJIIJ().getLayoutParams();
                if (ProfileRelationManageOptimizeEnable.LIZ()) {
                    int i6 = PandaViewUtils.LJII * 2;
                    if (ViewUtils.LJI(this.LIZ.LJIIIIZZ()) || ViewUtils.LJI(this.LIZ.LJIILJJIL())) {
                        i4 = C10ZV.y1 + C10ZV.L1;
                    }
                    width2 = ((((this.LIZ.getRootView().getWidth() - i6) - i4) - LJIIJ()) - (C10ZV.L1 * 5)) / 2;
                } else {
                    width2 = LIZJ;
                }
                layoutParams2.width = width2;
                return;
            }
            Log.INSTANCE.d("ProfileMateBtnController", "resizeBtnSize show 3 button coexist with normal screen");
            int iLIZ = LIZ(3);
            LIZIZ().getLayoutParams().width = iLIZ;
            this.LIZ.LJIIJ().getLayoutParams().width = iLIZ;
            return;
        }
        if (LJI()) {
            Log log = Log.INSTANCE;
            log.d("ProfileMateBtnController", "resizeBtnSize show with mate luna coexist");
            int i7 = PandaViewUtils.LJII * 2;
            if (!ViewUtils.LJI(this.LIZ.LJIIIIZZ()) && !ViewUtils.LJI(this.LIZ.LJIILJJIL())) {
                i = 0;
            } else {
                i = C10ZV.y1 + C10ZV.L1;
            }
            if (ViewUtils.LJI(this.LIZ.LIZLLL())) {
                i4 = C10ZV.y1;
            } else {
                i3 = 2;
            }
            int i8 = ((i3 * 2) - 1) * C10ZV.L1;
            int width3 = ((((this.LIZ.getRootView().getWidth() - i7) - i) - i4) - i8) / 2;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("calculateBtnWidthForMateLunaCoexist totalWidth = ");
            sb.append(this.LIZ.getRootView().getWidth());
            sb.append(", containerTwoMarginWidth = ");
            sb.append(i7);
            sb.append(", rightIconAndHalfMarginWidth = ");
            sb.append(i);
            sb.append(", msgIconWidth = ");
            sb.append(i4);
            sb.append(", btnMargins = ");
            sb.append(i8);
            sb.append(", result = ");
            sb.append(width3);
            log.d("ProfileMateBtnController", StringBuilderCache.release(sb));
            LIZIZ().getLayoutParams().width = width3;
            this.LIZ.LJI().getLayoutParams().width = width3;
            return;
        }
        Log.INSTANCE.d("ProfileMateBtnController", "resizeBtnSize show mate follow coexist");
        LIZIZ().getLayoutParams().width = LIZ(2);
    }

    public C10ZW(InterfaceC19308610Zd ability) {
        Intrinsics.checkNotNullParameter(ability, "ability");
        this.LIZ = ability;
        this.LIZIZ = new Pair<>(null, null);
    }

    public final int LIZ(int i) {
        int i2;
        if (i != 2) {
        }
        int i3 = PandaViewUtils.LJII * 2;
        if (!ViewUtils.LJI(this.LIZ.LJIIIIZZ()) && !ViewUtils.LJI(this.LIZ.LJIILJJIL())) {
            i2 = 0;
        } else {
            i2 = C10ZV.y1 + C10ZV.L1;
        }
        int i4 = ((i * 2) - 1) * C10ZV.L1;
        int width = (((this.LIZ.getRootView().getWidth() - i3) - i2) - i4) / i;
        Log log = Log.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("calculateOneBtnWidth buttonCount = ");
        sb.append(i);
        sb.append(", totalWidth = ");
        sb.append(this.LIZ.getRootView().getWidth());
        sb.append(", containerTwoMarginWidth = ");
        sb.append(i3);
        sb.append(", rightIconAndHalfMarginWidth = ");
        sb.append(i2);
        sb.append(", btnMargins = ");
        sb.append(i4);
        sb.append(", result = ");
        sb.append(width);
        log.d("ProfileMateBtnController", StringBuilderCache.release(sb));
        return width;
    }

    public final void LJIIIZ(int i, int i2) {
        if (!C19362310iI.LIZIZ.LJI().LIZIZ() && !MateAndFollowCoexistExp.LIZ()) {
            return;
        }
        Log log = Log.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onFollowStatusChange followStatus = ");
        sb.append(i);
        sb.append(", followerStatus = ");
        sb.append(i2);
        log.d("ProfileMateBtnController", StringBuilderCache.release(sb));
        User user = this.LIZ.getUser();
        if (i == 0) {
            C19308410Zb.LIZ(user);
            if (C10YQ.LJ(user)) {
                log.d("ProfileMateBtnController", "onFollowStatusChange markNotMate as unFollow but mate");
                C19308410Zb.LJFF(user);
            }
        }
        if (!C10YQ.LIZLLL(user)) {
            log.d("ProfileMateBtnController", "onFollowStatusChange clear mateInfo as not HitAddMateLimit");
            C19308410Zb.LIZ(user);
        }
        this.LIZIZ = TuplesKt.to(null, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIILIIL(int r8, int r9) {
        /*
            r7 = this;
            boolean r0 = X.C10YQ.LIZ()
            r6 = 0
            r1 = 1
            if (r0 == 0) goto L66
            r0 = 2
            if (r8 != r0) goto L66
            if (r9 != r1) goto L66
            boolean r0 = com.ss.android.ugc.aweme.social.experiment.MateAndFollowCoexistExp.LIZ()
            if (r0 != 0) goto L66
            X.10Zd r0 = r7.LIZ
            boolean r0 = r0.LJIJ()
            if (r0 != 0) goto L66
            r5 = 1
        L1c:
            X.10Zd r0 = r7.LIZ
            com.ss.android.ugc.aweme.profile.model.User r2 = r0.getUser()
            if (r2 == 0) goto L64
            boolean r0 = com.ss.android.ugc.aweme.social.experiment.MateAndFollowCoexistExp.LIZ()
            if (r0 == 0) goto L64
            boolean r4 = r7.LJII(r8, r9)
            int r1 = r2.getFollowStatus()
            int r0 = r2.getFollowerStatus()
            boolean r3 = r7.LJII(r1, r0)
            bytekn.foundation.logger.Log r2 = bytekn.foundation.logger.Log.INSTANCE
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "isMateShowingOrWillShow willShow = "
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = ", isShowing = "
            r1.append(r0)
            r1.append(r3)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "ProfileMateBtnController"
            r2.d(r0, r1)
            if (r4 != 0) goto L5d
            if (r3 == 0) goto L64
        L5d:
            r0 = 1
        L5e:
            if (r5 != 0) goto L62
            if (r0 == 0) goto L63
        L62:
            r6 = 1
        L63:
            return r6
        L64:
            r0 = 0
            goto L5e
        L66:
            r5 = 0
            goto L1c
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C10ZW.LJIILIIL(int, int):boolean");
    }

    public final void LJIIIIZZ(int i, int i2) {
        User user;
        int mateStatus;
        int mateApplyForward;
        long mateCreateTime;
        if (!C19362310iI.LIZIZ.LJI().LIZIZ() && !MateAndFollowCoexistExp.LIZ()) {
            return;
        }
        Log log = Log.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onFakeFollow fakeFollowStatus = ");
        sb.append(i);
        sb.append(", fakeFollowerStatus = ");
        sb.append(i2);
        log.d("ProfileMateBtnController", StringBuilderCache.release(sb));
        if (i != 0 || (user = this.LIZ.getUser()) == null) {
            return;
        }
        String uid = user.getUid();
        MateRelationStructData mateRelationStructData = new MateRelationStructData();
        MateRelationStructData mateRelation = user.getMateRelation();
        int mateApplyReverse = 0;
        if (mateRelation != null) {
            mateStatus = mateRelation.getMateStatus();
        } else {
            mateStatus = 0;
        }
        mateRelationStructData.setMateStatus(mateStatus);
        MateRelationStructData mateRelation2 = user.getMateRelation();
        if (mateRelation2 != null) {
            mateApplyForward = mateRelation2.getMateApplyForward();
        } else {
            mateApplyForward = 0;
        }
        mateRelationStructData.setMateApplyForward(mateApplyForward);
        MateRelationStructData mateRelation3 = user.getMateRelation();
        if (mateRelation3 != null) {
            mateApplyReverse = mateRelation3.getMateApplyReverse();
        }
        mateRelationStructData.setMateApplyReverse(mateApplyReverse);
        MateRelationStructData mateRelation4 = user.getMateRelation();
        if (mateRelation4 != null) {
            mateCreateTime = mateRelation4.getMateCreateTime();
        } else {
            mateCreateTime = 0;
        }
        mateRelationStructData.setMateCreateTime(mateCreateTime);
        this.LIZIZ = TuplesKt.to(uid, mateRelationStructData);
        User user2 = this.LIZ.getUser();
        if (user2 != null) {
            C19308410Zb.LJFF(user2);
        }
    }

    public final boolean LJII(int i, int i2) {
        User user = this.LIZ.getUser();
        if (user == null) {
            return false;
        }
        if (!C10YQ.LIZ()) {
            RelationLog.i("AddMateLogicUtils", "未命中开关");
            return false;
        }
        if (!AccountProxyService.userService().isLogin()) {
            RelationLog.i("AddMateLogicUtils", "未登录");
            return false;
        }
        if (user.isBusinessAccount()) {
            RelationLog.i("AddMateLogicUtils", "对方为B类账号");
            return false;
        }
        if (C10YQ.LJFF(user) && (!C19362310iI.LIZIZ.LJFF() || (!C10YQ.LJ(user) && !(!this.LIZ.LJIJ())))) {
            RelationLog.i("AddMateLogicUtils", "音乐人账号检察不通过");
            return false;
        }
        if (C10YQ.LIZIZ(user)) {
            RelationLog.i("AddMateLogicUtils", "对方已被拉黑或已拉黑我");
            return false;
        }
        if (C10YQ.LJ(user)) {
            RelationLog.i("AddMateLogicUtils", "对方是我的好友");
            return true;
        }
        if (ABManager.getInstance().getBooleanValue(true, "profile_unfloat_mate_add_approve_applied_button", 31744, false)) {
            RelationLog.i("AddMateLogicUtils", "命中主页加朋友按钮强制不上浮");
            return false;
        }
        if (C10YQ.LJI(user)) {
            RelationLog.i("AddMateLogicUtils", "对方已请求加我为好友");
            return true;
        }
        if (!C10YQ.LIZLLL(user)) {
            RelationLog.i("AddMateLogicUtils", "未命中对方加朋友限制范围");
            return false;
        }
        if (AccountProxyService.userService().getCurUser().socialNegativeUser == 0 && user.socialNegativeUser == 0) {
            if (i == 2 && i2 == 1) {
                RelationLog.i("AddMateLogicUtils", "与对方互关");
                return true;
            }
            if (C19298010Vb.LIZ()) {
                RelationLog.i("AddMateLogicUtils", "放开私密账号限制");
            } else if (user.isSecret() && !C19315810an.LIZIZ(user)) {
                RelationLog.i("AddMateLogicUtils", "对方是未关注的私密账号");
                return false;
            }
            String enterFrom = this.LIZ.getEnterFrom();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("enterFrom = ");
            sb.append(enterFrom);
            RelationLog.i("AddMateLogicUtils", StringBuilderCache.release(sb));
            String strLJJ = this.LIZ.LJJ();
            if (SettingsManager.getInstance().getBooleanValue("add_mate_button_float", true) && !Intrinsics.areEqual(strLJJ, "follow_card") && (Intrinsics.areEqual(strLJJ, "big_card") || C10YQ.LIZJ(enterFrom) || C1DCZ.LIZIZ.LIZ().LIZJ(user, "AddMateLogicUtils"))) {
                RelationLog.i("AddMateLogicUtils", "命中加朋友按钮上浮条件");
                return true;
            }
            RelationLog.i("AddMateLogicUtils", "未命中加朋友按钮上浮条件");
            return false;
        }
        RelationLog.i("AddMateLogicUtils", "当前账号或访问的客态账号是负向账号");
        return false;
    }
}
