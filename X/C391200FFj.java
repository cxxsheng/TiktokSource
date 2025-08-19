package X;

import android.content.Context;
import android.content.res.Resources;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.infra.utils.DuxUnitExtensionKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.mate.common.guide.MateListGuideVM;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FFj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C391200FFj {
    public static final /* synthetic */ int LIZ = 0;

    public static C0FGY LIZ(final Context context, final MateListGuideVM mateListGuideVM) {
        Intrinsics.checkNotNullParameter(context, "context");
        final String str = "暂无朋友申请";
        final boolean z = false;
        return new C0FGY(CollectionsKt__CollectionsJVMKt.listOf(0), new Function1<Integer, View>() { // from class: com.ss.android.ugc.aweme.mate.common.guide.MateGuideHelper$createEmptyCellAdapter$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ View invoke(Integer num) {
                String strLIZIZ;
                float f;
                int i;
                String strLIZ;
                num.intValue();
                DuxTextView duxTextView = new DuxTextView(context, null, 0);
                boolean z2 = z;
                MateListGuideVM mateListGuideVM2 = mateListGuideVM;
                Context context2 = context;
                String str2 = str;
                String str3 = "";
                if (z2) {
                    if (mateListGuideVM2 != null && (strLIZ = mateListGuideVM2.Zk1().LIZ()) != null) {
                        str3 = strLIZ;
                    }
                    if (str3.length() != 0) {
                        str2 = str3;
                    }
                    duxTextView.setText(str2);
                } else {
                    if (mateListGuideVM2 != null && (strLIZIZ = mateListGuideVM2.Zk1().LIZIZ()) != null) {
                        str3 = strLIZIZ;
                    }
                    if (str3.length() != 0) {
                        str2 = str3;
                    }
                    duxTextView.setText(str2);
                }
                duxTextView.setGravity(17);
                if (!z2) {
                    f = 17.0f;
                } else {
                    f = 14.0f;
                }
                duxTextView.setTextSize(f);
                Resources resources = context2.getResources();
                if (z2) {
                    i = R.color.__res_0x7f060198;
                } else {
                    i = R.color.TextPrimary;
                }
                duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, i));
                duxTextView.setPadding(0, 0, 0, (int) DuxUnitExtensionKt.LJ(8));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView, new ViewGroup.LayoutParams(-1, (int) DuxUnitExtensionKt.LJ(168)));
                return duxTextView;
            }
        });
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [X.0FFk, android.view.View] */
    public static C0FGY LIZIZ(final Context context, MateListGuideVM mateListGuideVM) {
        Intrinsics.checkNotNullParameter(context, "context");
        ?? r4 = new FrameLayout(context) { // from class: X.0FFk
            public final Lazy a;
            public final Lazy b;

            private final TextView getTvSubtitle() {
                return (TextView) this.b.getValue();
            }

            private final TextView getTvTitle() {
                return (TextView) this.a.getValue();
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, null, 0);
                Intrinsics.checkNotNullParameter(context, "context");
                this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 345));
                this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 344));
                View.inflate(context, R.layout.__res_0x7f0d23c3, this);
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mat1.com.gu.MateEmptyCellEmptyView", "com_ss_android_ugc_aweme_mate_common_guide_MateEmptyCellEmptyView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }

            public final void LIZ(MateListGuideVM mateListGuideVM2) {
                String strLIZ;
                String strLIZIZ;
                String str = "暂无朋友";
                String str2 = "";
                TextView tvTitle = getTvTitle();
                boolean z = true;
                if (tvTitle != null) {
                    if (mateListGuideVM2 == null || (strLIZIZ = mateListGuideVM2.Zk1().LIZIZ()) == null) {
                        strLIZIZ = "";
                    }
                    if (strLIZIZ.length() != 0) {
                        str = strLIZIZ;
                    }
                    tvTitle.setText(str);
                }
                if (mateListGuideVM2 == null || (strLIZ = mateListGuideVM2.Zk1().LIZ()) == null) {
                    strLIZ = "";
                }
                if (strLIZ.length() != 0) {
                    str2 = strLIZ;
                }
                TextView tvSubtitle = getTvSubtitle();
                if (tvSubtitle != null) {
                    tvSubtitle.setText(str2);
                }
                TextView tvSubtitle2 = getTvSubtitle();
                if (tvSubtitle2 != null) {
                    if (str2.length() <= 0) {
                        z = false;
                    }
                    ViewExtentionKt.LIZIZ(tvSubtitle2, z);
                }
            }
        };
        r4.LIZ(mateListGuideVM);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r4, new ViewGroup.LayoutParams(-1, -2));
        return new C0FGY(CollectionsKt__CollectionsJVMKt.listOf(0), new ALambdaS892S0100000_8((C391210FFk) r4, 315));
    }
}
