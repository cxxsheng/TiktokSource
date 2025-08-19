package X;

import Y.AObjectS165S0100000_28;
import android.util.TypedValue;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.teen.commonfeed.feedwidget.view.TeenMultiSegmentMaskView;
import com.ss.android.ugc.aweme.teen.commonfeed.quick.longdesc.base.TeenLongDescContext;
import com.ss.android.ugc.aweme.teen.commonfeed.quick.viewmodel.TeenLongDescVM;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0kAJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1313080kAJ implements InterfaceC1312940kA5 {
    public static final C1313080kAJ LIZIZ = new C1313080kAJ();

    @Override // X.InterfaceC1312940kA5
    public final void LIZIZ(Aweme aweme, TeenLongDescContext context) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.InterfaceC1312940kA5
    public final boolean LIZJ(Aweme aweme, TeenLongDescContext context) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(context, "context");
        return false;
    }

    public static void LJ(TeenLongDescContext teenLongDescContext) {
        TeenMultiSegmentMaskView teenMultiSegmentMaskView = teenLongDescContext.LIZJ().LJ;
        if (teenMultiSegmentMaskView == null || teenMultiSegmentMaskView.getVisibility() != 0) {
            return;
        }
        if (teenLongDescContext.LIZIZ().LJIIJ) {
            teenMultiSegmentMaskView.LIZ(LIZLLL(teenLongDescContext.LIZIZ().LJIIIZ));
        } else {
            teenMultiSegmentMaskView.LIZ(LIZLLL(teenLongDescContext.LIZIZ().LJIIIIZZ));
        }
    }

    public static List LIZLLL(int i) {
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#14000000");
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#40000000");
        float f = 60;
        return CollectionsKt__CollectionsKt.listOf((Object[]) new C10940049n[]{new C10940049n(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), TuplesKt.to(0, Integer.valueOf(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor))), new C10940049n(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), TuplesKt.to(Integer.valueOf(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor), Integer.valueOf(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2))), new C10940049n(i, TuplesKt.to(Integer.valueOf(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#57000000"))))});
    }

    @Override // X.InterfaceC1312940kA5
    public final void LIZ(Fragment fragment, TeenLongDescContext context) {
        MutableLiveData<TeenLongDescVM.Status> mutableLiveData;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(context, "context");
        TeenLongDescVM teenLongDescVM = context.LJ;
        if (teenLongDescVM != null && (mutableLiveData = teenLongDescVM.a) != null) {
            mutableLiveData.observe(fragment, new AObjectS165S0100000_28(context, 248));
        }
    }
}
