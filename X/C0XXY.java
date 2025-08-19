package X;

import Y.ACListenerS57S0100000_20;
import Y.ACallableS407S0100000_20;
import Y.AContinuationS669S0100000_20;
import Y.AObjectS158S0100000_20;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.MutableLiveData;
import bolts.Task;
import com.bytedance.dux.radio.DuxRadio;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.c2recommend.FeedC2RecommendServiceImpl;
import com.ss.android.ugc.aweme.feed.api.IFeedC2RecommendService;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XXY, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XXY extends AbstractC854350XWs {
    public C0XX8 d;
    public C0XXG<C0XX8> e;
    public final AObjectS158S0100000_20 f;
    public final ACListenerS57S0100000_20 g;
    public final ACListenerS57S0100000_20 h;

    @Override // X.AbstractC854350XWs
    public final boolean LIZ() {
        IFeedC2RecommendService iFeedC2RecommendServiceLIZ = FeedC2RecommendServiceImpl.LIZ();
        if (C854460XXd.LIZIZ.LJIIIZ() && iFeedC2RecommendServiceLIZ.showEntranceExceptBottom()) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC854350XWs
    public final void LIZIZ() {
        C782350Ufm viewModel;
        MutableLiveData<Boolean> mutableLiveData;
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility != null && (viewModel = bottomTabAbility.getViewModel()) != null && (mutableLiveData = viewModel.a) != null) {
            mutableLiveData.removeObserver(this.f);
        }
    }

    @Override // X.AbstractC854350XWs
    public final void LJ() {
        C782350Ufm viewModel;
        MutableLiveData<Boolean> mutableLiveData;
        LJIIL();
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility != null && (viewModel = bottomTabAbility.getViewModel()) != null && (mutableLiveData = viewModel.a) != null) {
            mutableLiveData.observe(this.a.LIZ.requireActivity(), this.f);
        }
    }

    @Override // X.AbstractC854350XWs
    public final void LJFF() {
        Task.call(new ACallableS407S0100000_20(this, 4), ThreadPoolHelper.getIOExecutor()).continueWith(new AContinuationS669S0100000_20(this, 0), Task.UI_THREAD_EXECUTOR);
        C0XXG<C0XX8> c0xxg = this.e;
        if (c0xxg != null) {
            c0xxg.LIZ(this.g, this.h);
        }
    }

    public final void LJIIL() {
        String strLJIIIZ;
        Pair pair;
        C0XX8 c0xx8;
        C0XX8 c0xx82;
        List<C0XX8> listLIZLLL;
        List<C0XX8> listLIZLLL2;
        String strCurrentSelectTab;
        C0XX8 c0xx83;
        C0XX8 c0xx84;
        List<C0XX8> listLIZLLL3;
        List<C0XX8> listLIZLLL4;
        List<C0XX8> listLIZLLL5;
        C0XX8 c0xx85;
        C0XX8 c0xx86 = this.d;
        String strLJIIJ = null;
        if (c0xx86 != null && (listLIZLLL5 = c0xx86.LIZLLL()) != null && (c0xx85 = listLIZLLL5.get(0)) != null) {
            strLJIIIZ = c0xx85.LJIIIZ();
        } else {
            strLJIIIZ = null;
        }
        if (Intrinsics.areEqual(strLJIIIZ, "homepage_hot")) {
            C0XX8 c0xx87 = this.d;
            if (c0xx87 != null && (listLIZLLL4 = c0xx87.LIZLLL()) != null) {
                c0xx83 = listLIZLLL4.get(0);
            } else {
                c0xx83 = null;
            }
            C0XX8 c0xx88 = this.d;
            if (c0xx88 != null && (listLIZLLL3 = c0xx88.LIZLLL()) != null) {
                c0xx84 = listLIZLLL3.get(1);
            } else {
                c0xx84 = null;
            }
            pair = new Pair(c0xx83, c0xx84);
        } else {
            C0XX8 c0xx89 = this.d;
            if (c0xx89 != null && (listLIZLLL2 = c0xx89.LIZLLL()) != null) {
                c0xx8 = listLIZLLL2.get(1);
            } else {
                c0xx8 = null;
            }
            C0XX8 c0xx810 = this.d;
            if (c0xx810 != null && (listLIZLLL = c0xx810.LIZLLL()) != null) {
                c0xx82 = listLIZLLL.get(0);
            } else {
                c0xx82 = null;
            }
            pair = new Pair(c0xx8, c0xx82);
        }
        C0XX8 c0xx811 = (C0XX8) pair.getFirst();
        C0XX8 c0xx812 = (C0XX8) pair.getSecond();
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null) {
            strCurrentSelectTab = topTabAbility.currentSelectTab(true);
        } else {
            strCurrentSelectTab = null;
        }
        if (Intrinsics.areEqual(strCurrentSelectTab, "homepage_square")) {
            C854460XXd c854460XXd = C854460XXd.LIZIZ;
            View viewLIZIZ = c854460XXd.LIZIZ(this.e, true, 1);
            Intrinsics.checkNotNull(viewLIZIZ, "null cannot be cast to non-null type com.bytedance.dux.text.DuxTextView");
            TextView textView = (TextView) viewLIZIZ;
            if (c0xx811 != null) {
                strLJIIJ = c0xx811.LJIIJ();
            }
            String strLJIIIIZZ = LJIIIIZZ(strLJIIJ);
            if (strLJIIIIZZ == null) {
                strLJIIIIZZ = "单列";
            }
            textView.setText(strLJIIIIZZ);
            View viewLIZIZ2 = c854460XXd.LIZIZ(this.e, false, 1);
            Intrinsics.checkNotNull(viewLIZIZ2, "null cannot be cast to non-null type com.bytedance.dux.text.DuxTextView");
            ((TextView) viewLIZIZ2).setText("当前");
            View viewLIZIZ3 = c854460XXd.LIZIZ(this.e, true, 2);
            Intrinsics.checkNotNull(viewLIZIZ3, "null cannot be cast to non-null type com.bytedance.dux.radio.DuxRadio");
            ((DuxRadio) viewLIZIZ3).setChecked(false);
            View viewLIZIZ4 = c854460XXd.LIZIZ(this.e, false, 2);
            Intrinsics.checkNotNull(viewLIZIZ4, "null cannot be cast to non-null type com.bytedance.dux.radio.DuxRadio");
            ((DuxRadio) viewLIZIZ4).setChecked(true);
            return;
        }
        C854460XXd c854460XXd2 = C854460XXd.LIZIZ;
        View viewLIZIZ5 = c854460XXd2.LIZIZ(this.e, true, 1);
        Intrinsics.checkNotNull(viewLIZIZ5, "null cannot be cast to non-null type com.bytedance.dux.text.DuxTextView");
        ((TextView) viewLIZIZ5).setText("当前");
        View viewLIZIZ6 = c854460XXd2.LIZIZ(this.e, false, 1);
        Intrinsics.checkNotNull(viewLIZIZ6, "null cannot be cast to non-null type com.bytedance.dux.text.DuxTextView");
        TextView textView2 = (TextView) viewLIZIZ6;
        if (c0xx812 != null) {
            strLJIIJ = c0xx812.LJIIJ();
        }
        String strLJIIIIZZ2 = LJIIIIZZ(strLJIIJ);
        if (strLJIIIIZZ2 == null) {
            strLJIIIIZZ2 = "双列";
        }
        textView2.setText(strLJIIIIZZ2);
        View viewLIZIZ7 = c854460XXd2.LIZIZ(this.e, true, 2);
        Intrinsics.checkNotNull(viewLIZIZ7, "null cannot be cast to non-null type com.bytedance.dux.radio.DuxRadio");
        ((DuxRadio) viewLIZIZ7).setChecked(true);
        View viewLIZIZ8 = c854460XXd2.LIZIZ(this.e, false, 2);
        Intrinsics.checkNotNull(viewLIZIZ8, "null cannot be cast to non-null type com.bytedance.dux.radio.DuxRadio");
        ((DuxRadio) viewLIZIZ8).setChecked(false);
    }

    public final String LJIIIIZZ(String str) {
        if (str != null && str.length() != 0) {
            return C1345890l1E.LIZ(5, str, "...");
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0XXY(C0XX2 cContext) {
        super(cContext);
        Intrinsics.checkNotNullParameter(cContext, "cContext");
        this.f = new AObjectS158S0100000_20(this, 12);
        this.g = new ACListenerS57S0100000_20(cContext, 67);
        this.h = new ACListenerS57S0100000_20(cContext, 68);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC854350XWs
    public final View LIZLLL(Bundle bundle, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        String string = bundle.getString("module_type", "");
        C854460XXd c854460XXd = C854460XXd.LIZIZ;
        Intrinsics.checkNotNull(string);
        C0XXG<C0XX8> c0xxgLJIIIIZZ = c854460XXd.LJIIIIZZ(string, this.a);
        this.e = c0xxgLJIIIIZZ;
        if (c0xxgLJIIIIZZ instanceof View) {
            return (View) c0xxgLJIIIIZZ;
        }
        return null;
    }

    public static void LJI(String str, SmartImageView smartImageView, int i) {
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(str);
        ScaleType scaleType = ScaleType.FIT_CENTER;
        lightenImageRequestBuilderLoad.actualImageScaleType(scaleType);
        lightenImageRequestBuilderLoad.into(smartImageView);
        lightenImageRequestBuilderLoad.LJIILL = i;
        lightenImageRequestBuilderLoad.LJIJ = scaleType;
        lightenImageRequestBuilderLoad.display();
    }

    public final void LJIIJ(boolean z, C0XX8 c0xx8, C0XX8 c0xx82) {
        C0XXA c0xxaLIZ;
        String strLIZIZ;
        C0XXA c0xxaLIZ2;
        String strLIZIZ2;
        C0XXA c0xxaLIZ3;
        String strLIZ;
        C0XXA c0xxaLIZ4;
        String strLIZ2;
        if (z) {
            if (c0xx8 != null && (c0xxaLIZ4 = c0xx8.LIZ()) != null && (strLIZ2 = c0xxaLIZ4.LIZ()) != null) {
                C854460XXd c854460XXd = C854460XXd.LIZIZ;
                View viewLIZIZ = c854460XXd.LIZIZ(this.e, true, 0);
                Intrinsics.checkNotNull(viewLIZIZ, "null cannot be cast to non-null type com.bytedance.lighten.loader.SmartImageView");
                LJI(strLIZ2, (SmartImageView) viewLIZIZ, c854460XXd.LIZ(true));
            }
            if (c0xx82 != null && (c0xxaLIZ3 = c0xx82.LIZ()) != null && (strLIZ = c0xxaLIZ3.LIZ()) != null) {
                C854460XXd c854460XXd2 = C854460XXd.LIZIZ;
                View viewLIZIZ2 = c854460XXd2.LIZIZ(this.e, false, 0);
                Intrinsics.checkNotNull(viewLIZIZ2, "null cannot be cast to non-null type com.bytedance.lighten.loader.SmartImageView");
                LJI(strLIZ, (SmartImageView) viewLIZIZ2, c854460XXd2.LIZ(false));
                return;
            }
            return;
        }
        if (c0xx8 != null && (c0xxaLIZ2 = c0xx8.LIZ()) != null && (strLIZIZ2 = c0xxaLIZ2.LIZIZ()) != null) {
            C854460XXd c854460XXd3 = C854460XXd.LIZIZ;
            View viewLIZIZ3 = c854460XXd3.LIZIZ(this.e, true, 0);
            Intrinsics.checkNotNull(viewLIZIZ3, "null cannot be cast to non-null type com.bytedance.lighten.loader.SmartImageView");
            LJI(strLIZIZ2, (SmartImageView) viewLIZIZ3, c854460XXd3.LIZ(true));
        }
        if (c0xx82 == null || (c0xxaLIZ = c0xx82.LIZ()) == null || (strLIZIZ = c0xxaLIZ.LIZIZ()) == null) {
            return;
        }
        C854460XXd c854460XXd4 = C854460XXd.LIZIZ;
        View viewLIZIZ4 = c854460XXd4.LIZIZ(this.e, false, 0);
        Intrinsics.checkNotNull(viewLIZIZ4, "null cannot be cast to non-null type com.bytedance.lighten.loader.SmartImageView");
        LJI(strLIZIZ, (SmartImageView) viewLIZIZ4, c854460XXd4.LIZ(false));
    }
}
