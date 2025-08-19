package X;

import Y.AObjectS175S0100000_38;
import android.content.Context;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.mate.matelist.experiment.EnableSimpleMateListStyle;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import defpackage.v2;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.10pM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19406110pM extends FrameLayout {
    public final Lazy a;
    public final Lazy b;
    public C375070EgQ c;
    public int d;
    public final AObjectS175S0100000_38 e;

    private final TextView getTvSubTitle() {
        return (TextView) this.b.getValue();
    }

    private final TextView getTvTitle() {
        return (TextView) this.a.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19406110pM(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 440));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 439));
        this.d = -1;
        this.e = new AObjectS175S0100000_38(this, 115);
        View.inflate(context, R.layout.__res_0x7f0d1333, this);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mat1.mat32.sea.ui.mat33", "com_ss_android_ugc_aweme_mate_matelist_search_ui_MateListSearchItemCenterArea_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(C375070EgQ c375070EgQ, int i) {
        int i2;
        int i3;
        Pair pair;
        int i4;
        int i5;
        this.d = i;
        if (c375070EgQ == null) {
            return;
        }
        this.c = c375070EgQ;
        User user = c375070EgQ.LIZ;
        IMUser iMUser = c375070EgQ.LIZIZ;
        String str = c375070EgQ.LIZJ;
        if (EnableSimpleMateListStyle.LIZ()) {
            String strLIZLLL = UserNameUtils.LIZLLL(user);
            if (strLIZLLL.length() > 0) {
                i4 = 2;
            } else {
                i4 = 1;
            }
            C19406210pN c19406210pN = new C19406210pN(i4);
            if (i4 == 2) {
                i5 = 1;
            } else {
                i5 = 0;
            }
            C19406210pN c19406210pN2 = new C19406210pN(i5);
            if (i5 == 1) {
                c19406210pN2.LIZJ = "名字：";
            }
            if (!StringsKt__StringsKt.isBlank(str) && iMUser != null) {
                int searchType = iMUser.getSearchType();
                if (searchType != 3) {
                    if (searchType == 5) {
                        c19406210pN.LIZIZ = true;
                    }
                } else if (strLIZLLL.length() == 0) {
                    c19406210pN.LIZIZ = true;
                } else {
                    c19406210pN2.LIZIZ = true;
                }
                pair = TuplesKt.to(c19406210pN, c19406210pN2);
            } else {
                pair = TuplesKt.to(c19406210pN, c19406210pN2);
            }
        } else {
            String strLIZLLL2 = UserNameUtils.LIZLLL(user);
            if (strLIZLLL2.length() > 0) {
                i2 = 2;
            } else {
                i2 = 1;
            }
            C19406210pN c19406210pN3 = new C19406210pN(i2);
            if (StringExtKt.isNotNullOrEmpty(user.getSignature())) {
                i3 = 4;
            } else {
                i3 = 0;
            }
            C19406210pN c19406210pN4 = new C19406210pN(i3);
            if (!StringsKt__StringsKt.isBlank(str) && iMUser != null) {
                int searchType2 = iMUser.getSearchType();
                if (searchType2 != 1) {
                    if (searchType2 != 3) {
                        if (searchType2 == 5) {
                            c19406210pN3.LIZ = 2;
                            c19406210pN3.LIZIZ = true;
                        }
                    } else if (strLIZLLL2.length() == 0) {
                        c19406210pN3.LIZ = 1;
                        c19406210pN3.LIZIZ = true;
                    } else {
                        c19406210pN4.LIZ = 1;
                        c19406210pN4.LIZIZ = true;
                        c19406210pN4.LIZJ = "名字：";
                    }
                } else {
                    c19406210pN4.LIZ = 3;
                    c19406210pN4.LIZIZ = true;
                    c19406210pN4.LIZJ = "抖音号：";
                }
                pair = TuplesKt.to(c19406210pN3, c19406210pN4);
            } else {
                pair = TuplesKt.to(c19406210pN3, c19406210pN4);
            }
        }
        C19406210pN c19406210pN5 = (C19406210pN) pair.getFirst();
        C19406210pN c19406210pN6 = (C19406210pN) pair.getSecond();
        LIZIZ(getTvTitle(), c375070EgQ, c19406210pN5);
        LIZIZ(getTvSubTitle(), c375070EgQ, c19406210pN6);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(android.widget.TextView r13, X.C375070EgQ r14, X.C19406210pN r15) {
        /*
            r12 = this;
            if (r14 == 0) goto L2d
            com.ss.android.ugc.aweme.profile.model.User r3 = r14.LIZ
            if (r3 == 0) goto L2d
            com.ss.android.ugc.aweme.im.service.model.IMUser r4 = r14.LIZIZ
            java.lang.String r6 = r14.LIZJ
            r5 = r15
            int r2 = r5.LIZ
            r1 = 1
            r10 = 0
            r8 = r13
            r7 = r12
            if (r2 == r1) goto L42
            r0 = 2
            if (r2 == r0) goto L2e
            r0 = 3
            if (r2 == r0) goto L5a
            r0 = 4
            if (r2 != r0) goto L8e
            if (r8 == 0) goto L2d
            java.lang.String r0 = r3.getSignature()
            r8.setText(r0)
        L25:
            int r0 = r5.LIZ
            if (r0 != 0) goto L2a
            r1 = 0
        L2a:
            com.ss.android.ugc.aweme.utils.ViewExtentionKt.LIZIZ(r8, r1)
        L2d:
            return
        L2e:
            java.lang.String r9 = com.ss.android.ugc.aweme.userservice.api.UserNameUtils.LIZLLL(r3)
            if (r4 == 0) goto L40
            java.lang.String r10 = r4.getRemarkPinyin()
            java.lang.String r11 = r4.getRemarkInitial()
        L3c:
            LIZJ(r4, r5, r6, r7, r8, r9, r10, r11)
            goto L8e
        L40:
            r11 = r10
            goto L3c
        L42:
            java.lang.String r9 = r3.getNickname()
            if (r9 != 0) goto L4a
            java.lang.String r9 = ""
        L4a:
            if (r4 == 0) goto L58
            java.lang.String r10 = r4.getNickNamePinyin()
            java.lang.String r11 = r4.getNickNameInitial()
        L54:
            LIZJ(r4, r5, r6, r7, r8, r9, r10, r11)
            goto L8e
        L58:
            r11 = r10
            goto L54
        L5a:
            java.lang.String r9 = X.C10W6.LIZLLL(r3)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r9)
            com.ss.android.ugc.aweme.im.service.IIMService r0 = com.ss.android.ugc.aweme.im.IMProxy.get()
            com.ss.android.ugc.aweme.im.service.service.IExternalContactService r0 = r0.getContactService()
            java.lang.String r3 = r0.convertChineseToPinyin(r9)
            java.util.Locale r2 = java.util.Locale.getDefault()
            java.lang.String r0 = "getDefault(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            java.lang.String r10 = r3.toLowerCase(r2)
            java.lang.String r0 = "toLowerCase(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r10, r0)
            com.ss.android.ugc.aweme.im.service.IIMService r0 = com.ss.android.ugc.aweme.im.IMProxy.get()
            com.ss.android.ugc.aweme.im.service.service.IExternalContactService r0 = r0.getContactService()
            java.lang.String r11 = r0.convertChineseToPinyinInitial(r9)
            LIZJ(r4, r5, r6, r7, r8, r9, r10, r11)
        L8e:
            if (r8 == 0) goto L2d
            goto L25
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19406110pM.LIZIZ(android.widget.TextView, X.0EgQ, X.10pN):void");
    }

    public static final void LIZJ(IMUser iMUser, C19406210pN c19406210pN, String str, C19406110pM c19406110pM, TextView textView, String str2, String str3, String str4) {
        Object objCreateFailure;
        if (iMUser != null && c19406210pN.LIZIZ) {
            String strConvertPinyinToChinese = IMProxy.get().getContactService().convertPinyinToChinese(str2, str3, str4, str);
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c19406110pM.getContext(), R.color.__res_0x7f060180);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(c19406210pN.LIZJ);
            sb.append(str2);
            String strRelease = StringBuilderCache.release(sb);
            int iLJI = C0G0D.LJI(Integer.valueOf(strRelease.length() - str2.length()));
            Object obj = null;
            if (StringsKt__StringsKt.contains$default((CharSequence) strConvertPinyinToChinese, (CharSequence) ".", false, 2, (Object) null)) {
                strConvertPinyinToChinese = StringsKt__StringsJVMKt.replace$default(strConvertPinyinToChinese, ".", "\\.", false, 4, (Object) null);
            }
            SpannableString spannableString = new SpannableString(strRelease);
            try {
                objCreateFailure = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(strConvertPinyinToChinese);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mat1.mat32.sea.ui.mat33", "ghigligkwo", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (!Result.m1872isFailureimpl(objCreateFailure)) {
                obj = objCreateFailure;
            }
            Pattern pattern = (Pattern) obj;
            if (pattern != null) {
                Matcher matcher = pattern.matcher(spannableString);
                if (matcher.find()) {
                    int iStart = matcher.start();
                    int iEnd = matcher.end();
                    if (iStart >= iLJI) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2), iStart, iEnd, 33);
                    }
                }
            }
            if (textView != null) {
                textView.setText(spannableString);
                return;
            }
            return;
        }
        if (EnableSimpleMateListStyle.LIZ()) {
            if (textView != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(c19406210pN.LIZJ);
                sb2.append(str2);
                textView.setText(StringBuilderCache.release(sb2));
                return;
            }
            return;
        }
        if (textView == null) {
            return;
        }
        textView.setText(str2);
    }
}
