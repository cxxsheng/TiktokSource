package Y;

import X.C039F;
import X.C0V3D;
import X.C0VXN;
import X.C792870Uwk;
import X.C809490ViS;
import X.C816270VtO;
import X.InterfaceC1659530tB6;
import android.content.Context;
import android.view.View;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.feed.quick.presenter.videoabstract.BaseFeedVideoAbstractPresenter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public class AObjectS27S0301000_19 implements Observer {
    public final int $t;
    public int i3;
    public Object l0;
    public Object l1;
    public Object l2;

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

    public static final void onChanged$0(AObjectS27S0301000_19 aObjectS27S0301000_19, Object obj) {
        NextLiveData<Boolean> nextLiveData;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        FeedPlayerContext feedPlayerContext;
        C0V3D c0v3d = (C0V3D) obj;
        if (Intrinsics.areEqual(c0v3d.LIZ, ((Aweme) aObjectS27S0301000_19.l0).getAid()) && c0v3d.LIZIZ == 2) {
            float f = (c0v3d.LIZJ * 100.0f) / aObjectS27S0301000_19.i3;
            VideoItemParams videoItemParams = ((C816270VtO) aObjectS27S0301000_19.l1).LIZJ;
            if (videoItemParams != null && (interfaceC1659530tB6 = videoItemParams.mFeedContext) != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null) {
                Aweme aweme = (Aweme) aObjectS27S0301000_19.l0;
                feedPlayerContext.seek(aweme, f);
                feedPlayerContext.LJJIL(aweme);
            }
            C809490ViS c809490ViS = (C809490ViS) aObjectS27S0301000_19.l2;
            if (c809490ViS != null && (nextLiveData = c809490ViS.a) != null) {
                nextLiveData.setValue(Boolean.TRUE);
            }
            C039F.LIZJ((Aweme) aObjectS27S0301000_19.l0);
        }
    }

    public static final void onChanged$1(AObjectS27S0301000_19 aObjectS27S0301000_19, Object obj) {
        NextLiveData<Boolean> nextLiveData;
        FeedPlayerContext feedPlayerContext;
        C0VXN c0vxn = (C0VXN) obj;
        if (Intrinsics.areEqual(c0vxn.LIZ, ((Aweme) aObjectS27S0301000_19.l0).getAid()) && c0vxn.LIZIZ == 2) {
            float f = (c0vxn.LIZJ * 100.0f) / aObjectS27S0301000_19.i3;
            InterfaceC1659530tB6 interfaceC1659530tB6 = ((BaseFeedVideoAbstractPresenter) aObjectS27S0301000_19.l1).LJJIZ().mFeedContext;
            if (interfaceC1659530tB6 != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null) {
                Aweme aweme = (Aweme) aObjectS27S0301000_19.l0;
                feedPlayerContext.seek(aweme, f);
                feedPlayerContext.LJJIL(aweme);
            }
            C809490ViS c809490ViS = (C809490ViS) ((BaseFeedVideoAbstractPresenter) aObjectS27S0301000_19.l1).u.getValue();
            if (c809490ViS != null && (nextLiveData = c809490ViS.a) != null) {
                nextLiveData.setValue(Boolean.TRUE);
            }
            C039F.LIZJ((Aweme) aObjectS27S0301000_19.l0);
            DmtToast dmtToast = ((BaseFeedVideoAbstractPresenter) aObjectS27S0301000_19.l1).f10058t;
            if (dmtToast != null) {
                dmtToast.cancel();
            }
            BaseFeedVideoAbstractPresenter baseFeedVideoAbstractPresenter = (BaseFeedVideoAbstractPresenter) aObjectS27S0301000_19.l1;
            Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
            StringBuilder sb = StringBuilderCache.get();
            sb.append((Object) ((View) aObjectS27S0301000_19.l2).getContext().getResources().getText(R.string.__res_0x7f111c79));
            sb.append(C792870Uwk.LIZ.LIZ(C792870Uwk.LIZJ((int) c0vxn.LIZJ), false));
            baseFeedVideoAbstractPresenter.f10058t = DmtToast.makeNeutralToast(applicationContext, StringBuilderCache.release(sb));
            DmtToast dmtToast2 = ((BaseFeedVideoAbstractPresenter) aObjectS27S0301000_19.l1).f10058t;
            if (dmtToast2 != null) {
                dmtToast2.show();
            }
            ((BaseFeedVideoAbstractPresenter) aObjectS27S0301000_19.l1).LJJJJLL("time_jump");
        }
    }

    public AObjectS27S0301000_19(int i, Object obj, Object obj2, Object obj3, int i2) {
        this.$t = i2;
        this.l0 = obj2;
        this.i3 = i;
        this.l1 = obj3;
        this.l2 = obj;
    }
}
