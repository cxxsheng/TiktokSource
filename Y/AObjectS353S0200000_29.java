package Y;

import X.C08VT;
import X.C1384900m29;
import X.InterfaceC756950Tfu;
import android.app.Activity;
import android.content.res.Resources;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.sticker.interact.animator.hashtag.HashTagStickerListView;
import com.ss.android.ugc.aweme.sticker.interact.animator.mention.AtFriendViewDelegate;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.progressbar.InfiniPlayControlComponentV2;
import com.ss.android.ugc.aweme.tools.infini.progressbar.InfiniProgressBarComponent;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes24.dex */
public class AObjectS353S0200000_29 implements C08VT {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) throws Resources.NotFoundException {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
        }
    }

    public static final void onChanged$1(AObjectS353S0200000_29 aObjectS353S0200000_29, Object obj) {
        Pair pair = (Pair) obj;
        if (!((InfiniWindowsPreviewApi) aObjectS353S0200000_29.l0).isPlaying()) {
            InfiniProgressBarComponent infiniProgressBarComponent = (InfiniProgressBarComponent) aObjectS353S0200000_29.l1;
            infiniProgressBarComponent.B0(new Pair<>(Integer.valueOf(((InterfaceC756950Tfu) infiniProgressBarComponent.f.getValue(infiniProgressBarComponent, InfiniProgressBarComponent.B[0])).LJJIJLIJ().indexOf(pair.getFirst())), Float.valueOf(0.0f)));
        }
    }

    public static final void onChanged$0(AObjectS353S0200000_29 aObjectS353S0200000_29, Object obj) {
        boolean z;
        boolean z2 = false;
        if (((Ref.IntRef) aObjectS353S0200000_29.l0).element == 1 && ((InfiniPlayControlComponentV2) aObjectS353S0200000_29.l1).u0().Ae().LJJIJLIJ().size() != 1) {
            z = true;
        } else {
            z = false;
        }
        if (((Ref.IntRef) aObjectS353S0200000_29.l0).element != 1 && ((InfiniPlayControlComponentV2) aObjectS353S0200000_29.l1).u0().Ae().LJJIJLIJ().size() == 1) {
            z2 = true;
        }
        if (z || z2) {
            ((InfiniPlayControlComponentV2) aObjectS353S0200000_29.l1).I0();
        }
        ((Ref.IntRef) aObjectS353S0200000_29.l0).element = ((InfiniPlayControlComponentV2) aObjectS353S0200000_29.l1).u0().Ae().LJJIJLIJ().size();
    }

    public static final void onChanged$2(AObjectS353S0200000_29 aObjectS353S0200000_29, Object obj) throws Resources.NotFoundException {
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor;
        Boolean bool = (Boolean) obj;
        AtFriendViewDelegate atFriendViewDelegate = ((C1384900m29) aObjectS353S0200000_29.l0).e;
        if (atFriendViewDelegate != null) {
            Intrinsics.checkNotNull(bool);
            atFriendViewDelegate.setUseDarkStyle(bool.booleanValue());
        }
        HashTagStickerListView hashTagStickerListView = ((C1384900m29) aObjectS353S0200000_29.l0).f;
        if (hashTagStickerListView != null) {
            Intrinsics.checkNotNull(bool);
            hashTagStickerListView.setUseDarkStyle(bool.booleanValue());
        }
        if (bool.booleanValue()) {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(((Activity) aObjectS353S0200000_29.l1).getResources(), R.color.TextReverse3);
        } else {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(((Activity) aObjectS353S0200000_29.l1).getResources(), R.color.__res_0x7f060097);
        }
        TextView textView = ((C1384900m29) aObjectS353S0200000_29.l0).g;
        if (textView != null) {
            textView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
        }
    }

    public AObjectS353S0200000_29(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
