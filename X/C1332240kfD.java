package X;

import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.dmt.ui.widget.util.FontName;
import com.bytedance.lighten.core.listener.ImageDisplayListener;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.trends.ab.TrendsLargeFontAdaptMusicDetailAB;
import com.ss.android.ugc.aweme.utils.StepMobType;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS386S0000000_28;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0kfD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1332240kfD extends C1331520ke3 {
    public long A;
    public UrlModel B;
    public int C;
    public final String w;
    public final Function0<Unit> x;
    public final DmtTextView y;
    public final Lazy z;

    @Override // X.AbstractC874340YBp
    public final boolean o2(String str, Video video) {
        Intrinsics.checkNotNullParameter(video, "video");
        return false;
    }

    @Override // X.C1331520ke3
    public final void t2() {
        Function0<Unit> function0 = this.x;
        if (function0 != null) {
            function0.invoke();
        }
        z2(AFLambdaS386S0000000_28.get$arr$(95));
    }

    @Override // X.C1331520ke3
    public final void u2(Throwable th) {
        z2(new ALambdaS912S0100000_28(th, 294));
    }

    @Override // X.C1331520ke3
    public final void v2(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.A = SystemClock.elapsedRealtime();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void z2(Function1<? super C1334710kjC, Unit> function1) {
        String aid;
        if (this.A > 0) {
            C1334710kjC c1334710kjC = new C1334710kjC();
            c1334710kjC.LJFF = SystemClock.elapsedRealtime() - this.A;
            C1332260kfF c1332260kfF = new C1332260kfF();
            c1332260kfF.LIZ = this.C;
            Aweme aweme = (Aweme) this.a;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            c1332260kfF.LJ = aid;
            UrlModel urlModel = this.B;
            if (urlModel != null) {
                Integer width = urlModel.getWidth();
                Intrinsics.checkNotNullExpressionValue(width, "getWidth(...)");
                c1332260kfF.LIZIZ = width.intValue();
                Integer height = urlModel.getHeight();
                Intrinsics.checkNotNullExpressionValue(height, "getHeight(...)");
                c1332260kfF.LIZJ = height.intValue();
                c1332260kfF.LIZLLL = urlModel.getUri();
            }
            c1334710kjC.LJII = c1332260kfF;
            function1.invoke(c1334710kjC);
            InterfaceC1335140kjt interfaceC1335140kjtLIZIZ = C1332420kfV.LIZIZ(Integer.valueOf(this.itemView.getContext().hashCode()));
            if (interfaceC1335140kjtLIZIZ != null) {
                interfaceC1335140kjtLIZIZ.LIZ(StepMobType.COVER, c1334710kjC);
            }
            this.A = -1L;
        }
    }

    public static void A2(DmtTextView dmtTextView, int i) {
        dmtTextView.setBackground(null);
        dmtTextView.setEllipsize(null);
        dmtTextView.setMaxWidth(UserPublishActiveness.INVALID_VALUE);
        dmtTextView.setText((CharSequence) null);
        ViewExtensionsKt.LJIIIIZZ(dmtTextView);
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        dmtTextView.setEllipsize(TextUtils.TruncateAt.END);
                        dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView.getContext(), R.color.TextReverse));
                        dmtTextView.setFontType(FontName.MEDIUM);
                        dmtTextView.setBackgroundResource(R.drawable.__res_0x7f08173a);
                        return;
                    }
                    return;
                }
                dmtTextView.setEllipsize(TextUtils.TruncateAt.END);
                dmtTextView.setText(R.string.__res_0x7f114fd1);
                dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView.getContext(), R.color.TextReverse));
                dmtTextView.setFontType(FontName.MEDIUM);
                dmtTextView.setBackgroundResource(R.drawable.__res_0x7f08173b);
                return;
            }
            dmtTextView.setText(R.string.__res_0x7f114fc4);
            dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView.getContext(), R.color.white));
            dmtTextView.setBackgroundResource(R.drawable.__res_0x7f080f30);
            dmtTextView.setFontType(FontName.REGULAR);
            return;
        }
        dmtTextView.setMaxWidth(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 80, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        dmtTextView.setFontType(FontName.REGULAR);
    }

    @Override // X.AbstractC874340YBp
    public final void m2(UrlModel urlModel, String str, ImageDisplayListener imageDisplayListener) {
        super.m2(urlModel, str, imageDisplayListener);
        this.B = urlModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1332240kfD(View itemView, InterfaceC1477705jg interfaceC1477705jg, Function0 function0) {
        super(itemView, "single_song", interfaceC1477705jg);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.w = "single_song";
        this.x = function0;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.xkx);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        DmtTextView dmtTextView = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.y = dmtTextView;
        this.z = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(itemView, 470));
        this.A = -1L;
        this.C = -1;
        if (TrendsLargeFontAdaptMusicDetailAB.LIZ()) {
            dmtTextView.setTextSize(12.0f);
            ViewExtensionFunctionsKt.updateLayoutSize(-1, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), dmtTextView);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0187  */
    @Override // X.C1331520ke3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void r2(int r20, com.ss.android.ugc.aweme.feed.model.Aweme r21, boolean r22) {
        /*
            Method dump skipped, instructions count: 408
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1332240kfD.r2(int, com.ss.android.ugc.aweme.feed.model.Aweme, boolean):void");
    }
}
