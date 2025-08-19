package Y;

import X.C07NM;
import X.C07VQ;
import X.InterfaceC1912107Ue;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.livesdkapi.depend.model.live.IQuality;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.uicomponent.toast.UIToastUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public class AObjectS74S1200000_3 implements Observer {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
        }
    }

    public static final void onChanged$0(AObjectS74S1200000_3 aObjectS74S1200000_3, Object obj) {
        String currentResolution;
        ILivePlayerClient currentClient = LivePlatformPlayerManager.getCurrentClient();
        String sdkKey = null;
        if (currentClient != null) {
            currentResolution = currentClient.getCurrentResolution();
        } else {
            currentResolution = null;
        }
        IQuality iQuality = ((C07VQ) aObjectS74S1200000_3.l1).c;
        if (iQuality != null) {
            sdkKey = iQuality.getSdkKey();
        }
        if (Intrinsics.areEqual(currentResolution, sdkKey)) {
            C07NM c07nm = (C07NM) aObjectS74S1200000_3.l2;
            if (c07nm != null) {
                c07nm.LIZIZ();
            }
            ((C07VQ) aObjectS74S1200000_3.l1).LIZIZ("changeToPaidResolution success");
            ((C07VQ) aObjectS74S1200000_3.l1).b = aObjectS74S1200000_3.s0;
        }
        ((C07VQ) aObjectS74S1200000_3.l1).getDataCenter().removeObserver(((C07VQ) aObjectS74S1200000_3.l1).d);
        ((C07VQ) aObjectS74S1200000_3.l1).getDataCenter().removeObserver(((C07VQ) aObjectS74S1200000_3.l1).e);
    }

    public static final void onChanged$1(AObjectS74S1200000_3 aObjectS74S1200000_3, Object obj) {
        InterfaceC1912107Ue interfaceC1912107UeLIZ = ((C07VQ) aObjectS74S1200000_3.l1).LIZ();
        if (interfaceC1912107UeLIZ != null) {
            interfaceC1912107UeLIZ.n4();
        }
        C07NM c07nm = (C07NM) aObjectS74S1200000_3.l2;
        if (c07nm != null) {
            c07nm.LIZIZ();
        }
        ((C07VQ) aObjectS74S1200000_3.l1).LIZIZ("returnToOriginResolution success");
        UIToastUtil uIToastUtil = UIToastUtil.LIZ;
        FragmentActivity activityContext = ((C07VQ) aObjectS74S1200000_3.l1).a.getPaidScopeDataProvider().getActivityContext();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("清晰度已切换至");
        sb.append(aObjectS74S1200000_3.s0);
        UIToastUtil.showTextToast$default(uIToastUtil, (Context) activityContext, StringBuilderCache.release(sb), 0, false, false, 28, (Object) null);
        ((C07VQ) aObjectS74S1200000_3.l1).getDataCenter().removeObserver(((C07VQ) aObjectS74S1200000_3.l1).d);
        ((C07VQ) aObjectS74S1200000_3.l1).getDataCenter().removeObserver(((C07VQ) aObjectS74S1200000_3.l1).e);
    }

    public AObjectS74S1200000_3(C07VQ c07vq, C07NM c07nm, String str, int i) {
        this.$t = i;
        this.l1 = c07vq;
        this.l2 = c07nm;
        this.s0 = str;
    }
}
