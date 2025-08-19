package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.interaction.api.service.LargeFontRule;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.relation.mate.operate.MateOperator;
import com.ss.android.ugc.aweme.socialrelation.relation.mate.operate.AddMateExtraParams;
import com.ss.android.ugc.aweme.socialrelation.relation.mate.operate.AddMateResponse;
import com.ss.android.ugc.aweme.socialrelation.relation.mate.operate.OperateMateResponse;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import com.ss.ugc.aweme.MateRelationStructData;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10l2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19379310l2 extends FrameLayout {
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public C19379510l4 f;

    private final View getAddMateContainer() {
        return (View) this.d.getValue();
    }

    private final ImageView getIvAddMateDesc() {
        return (ImageView) this.c.getValue();
    }

    private final User getTargetUser() {
        Function0<? extends User> function0 = this.f.LIZIZ;
        if (function0 != null) {
            return function0.invoke();
        }
        return null;
    }

    private final TextView getTvAddMate() {
        return (TextView) this.b.getValue();
    }

    private final TextView getTvAddMatePrefix() {
        return (TextView) this.a.getValue();
    }

    private final TextView getTvNormalText() {
        return (TextView) this.e.getValue();
    }

    public final void LIZLLL() {
        String strLJFF;
        TextView tvAddMate;
        User targetUser;
        MateRelationStructData mateRelation;
        C19379610l5 settings = C19362310iI.LIZIZ.LJJ().getSettings();
        if (!(!r1.LJIIIIZZ()) && (targetUser = getTargetUser()) != null && (mateRelation = targetUser.getMateRelation()) != null && mateRelation.getMateApplyReverse() == 1) {
            strLJFF = settings.LJI();
        } else {
            strLJFF = settings.LJFF();
        }
        if (strLJFF != null && (tvAddMate = getTvAddMate()) != null) {
            tvAddMate.setText(strLJFF);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x003a, code lost:
    
        if (r0.getMateApplyForward() == 1) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x003c, code lost:
    
        com.bytedance.ies.dmt.ui.toast.DmtToast.makeNeutralToast(com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE.getApplicationContext(), "已发送申请，请等待通过").show();
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x004b, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0072, code lost:
    
        if (kotlin.collections.CollectionsKt___CollectionsKt.contains(r0, r2) == true) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZIZ() {
        /*
            r5 = this;
            android.content.Context r1 = r5.getContext()
            java.lang.String r0 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            boolean r0 = com.ss.android.ugc.aweme.utils.NetworkUtils.isNetworkAvailable(r1)
            r4 = 0
            if (r0 != 0) goto L21
            com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE
            android.content.Context r1 = r0.getApplicationContext()
            r0 = 2131849159(0x7f116fc7, float:1.9331844E38)
            com.bytedance.ies.dmt.ui.toast.DmtToast r0 = com.bytedance.ies.dmt.ui.toast.DmtToast.makeNeutralToast(r1, r0)
            r0.show()
            return r4
        L21:
            X.10iI r0 = X.C19362310iI.LIZIZ
            boolean r0 = r0.LJIIIIZZ()
            r3 = 1
            if (r0 == 0) goto L4c
            com.ss.android.ugc.aweme.profile.model.User r0 = r5.getTargetUser()
            if (r0 == 0) goto L77
            com.ss.ugc.aweme.MateRelationStructData r0 = r0.getMateRelation()
            if (r0 == 0) goto L77
            int r0 = r0.getMateApplyForward()
            if (r0 != r3) goto L77
        L3c:
            com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE
            android.content.Context r1 = r0.getApplicationContext()
            java.lang.String r0 = "已发送申请，请等待通过"
            com.bytedance.ies.dmt.ui.toast.DmtToast r0 = com.bytedance.ies.dmt.ui.toast.DmtToast.makeNeutralToast(r1, r0)
            r0.show()
            return r4
        L4c:
            com.ss.android.ugc.aweme.profile.model.User r0 = r5.getTargetUser()
            if (r0 == 0) goto L75
            java.lang.String r2 = r0.getUid()
        L56:
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            java.lang.String r1 = r0.getCurUserId()
            java.util.Map<java.lang.String, X.10YS> r0 = X.C10VP.LIZIZ
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
            java.lang.Object r0 = r0.get(r1)
            X.10YS r0 = (X.C10YS) r0
            if (r0 == 0) goto L77
            java.util.Set<java.lang.String> r0 = r0.LIZ
            if (r0 == 0) goto L77
            boolean r0 = kotlin.collections.CollectionsKt.contains(r0, r2)
            if (r0 != r3) goto L77
            goto L3c
        L75:
            r2 = 0
            goto L56
        L77:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19379310l2.LIZIZ():boolean");
    }

    public final void LIZJ(boolean z) {
        View addMateContainer = getAddMateContainer();
        if (addMateContainer != null) {
            ViewExtentionKt.LIZIZ(addMateContainer, z);
        }
        TextView tvNormalText = getTvNormalText();
        if (tvNormalText != null) {
            ViewExtentionKt.LIZIZ(tvNormalText, !z);
        }
        if (z) {
            LIZLLL();
        }
    }

    public final void setContext(C19379510l4 context) {
        TextView tvNormalText;
        Intrinsics.checkNotNullParameter(context, "context");
        this.f = context;
        String str = context.LIZ;
        if (str != null && str.length() != 0 && (tvNormalText = getTvNormalText()) != null) {
            tvNormalText.setText(context.LIZ);
        }
    }

    public final void LJ(boolean z) {
        if (z) {
            String stringValue = SettingsManager.getInstance().getStringValue("storyV2_tab_not_mate_can_see_footer_hint", "未成为朋友时，最多可以查看 3 条{social_brand}");
            Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
            String string = BrandService.INSTANCE.getString(stringValue);
            TextView tvAddMatePrefix = getTvAddMatePrefix();
            if (tvAddMatePrefix != null) {
                tvAddMatePrefix.setText(string);
                return;
            }
            return;
        }
        String strLIZ = C1385350m2s.LIZ();
        TextView tvAddMatePrefix2 = getTvAddMatePrefix();
        if (tvAddMatePrefix2 == null) {
            return;
        }
        tvAddMatePrefix2.setText(strLIZ);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sto6.ui.oth.OtherStoryTabFooterView", "com_ss_android_ugc_aweme_storytab_ui_other_OtherStoryTabFooterView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(boolean z) {
        final User targetUser = getTargetUser();
        if (targetUser == null) {
            return;
        }
        String uid = targetUser.getUid();
        if (uid == null) {
            uid = "";
        }
        C19311510a6 c19311510a6 = new C19311510a6(uid);
        c19311510a6.LIZIZ = targetUser;
        AddMateExtraParams addMateExtraParams = new AddMateExtraParams();
        addMateExtraParams.LJ = z;
        addMateExtraParams.LJFF = !C19362310iI.LIZIZ.LJIIIIZZ();
        addMateExtraParams.LJIIIIZZ = "others_homepage";
        addMateExtraParams.LJIIIZ = "click_story_tab";
        C19379510l4 c19379510l4 = this.f;
        addMateExtraParams.LJIIJ = c19379510l4.LIZJ;
        addMateExtraParams.LIZ = 19;
        addMateExtraParams.LIZIZ = c19379510l4.LIZLLL;
        addMateExtraParams.LIZJ = -1;
        addMateExtraParams.LIZLLL = 19005;
        addMateExtraParams.LJI = "story_tab";
        C1DCZ.LIZIZ.LIZJ().LIZ();
        MateOperator.LIZ.LIZ(C0WV9.LIZ(getContext()), addMateExtraParams, c19311510a6, null, new InterfaceC19311910aA<AddMateResponse>() { // from class: X.10YR
            @Override // X.InterfaceC19311910aA
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC19311910aA
            public final void onRequestFailed(Throwable th) {
            }

            @Override // X.InterfaceC19311910aA
            public final void LIZ(OperateMateResponse operateMateResponse) {
                String uid2 = targetUser.getUid();
                String curUserId = AccountProxyService.userService().getCurUserId();
                LinkedHashMap linkedHashMap = (LinkedHashMap) C10VP.LIZIZ;
                Object c10ys = linkedHashMap.get(curUserId);
                if (c10ys == null) {
                    c10ys = new C10YS();
                    linkedHashMap.put(curUserId, c10ys);
                }
                Set<String> set = ((C10YS) c10ys).LIZ;
                if (uid2 == null) {
                    uid2 = "";
                }
                set.add(uid2);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19379310l2(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 839));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 838));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 837));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 836));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 840));
        this.f = new C19379510l4();
        View.inflate(context, R.layout.__res_0x7f0d2b85, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._349_res_0x7f0ac346);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ALambdaS922S0100000_38(this, 934));
        }
        ImageView ivAddMateDesc = getIvAddMateDesc();
        if (ivAddMateDesc != null) {
            ViewExtentionKt.LIZIZ(ivAddMateDesc, !C19362310iI.LIZIZ.LJIIIIZZ());
        }
        TextView tvAddMatePrefix = getTvAddMatePrefix();
        if (tvAddMatePrefix != null) {
            tvAddMatePrefix.setText(BrandService.INSTANCE.getString("非朋友最多查看 3 条{social_brand}"));
        }
        String strLIZ = C1385350m2s.LIZ();
        TextView tvAddMatePrefix2 = getTvAddMatePrefix();
        if (tvAddMatePrefix2 != null) {
            tvAddMatePrefix2.setText(strLIZ);
        }
        InterfaceC1383690m0C interfaceC1383690m0CLIZIZ = C19452010wl.LIZIZ.LIZIZ();
        TextView tvAddMatePrefix3 = getTvAddMatePrefix();
        LargeFontRule largeFontRule = LargeFontRule.MAX_115;
        interfaceC1383690m0CLIZIZ.LIZIZ(tvAddMatePrefix3, 13, largeFontRule);
        interfaceC1383690m0CLIZIZ.LIZIZ(getTvAddMate(), 13, largeFontRule);
        LIZLLL();
    }
}
