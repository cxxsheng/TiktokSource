package X;

import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import bytekn.foundation.logger.Log;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.friends_story.card.view.Story2VideoErrorView;
import com.ss.android.ugc.aweme.feed.adapter.FeedRecallHelper;
import com.ss.android.ugc.aweme.feed.helper.SafetyControlManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tV0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1671870tV0 extends AbstractC1078480e3v {
    public C1668510tPa n;
    public Story2VideoErrorView o;

    @Override // X.AbstractC1078480e3v
    public final void unBind() {
        C1668510tPa c1668510tPa = this.n;
        if (c1668510tPa != null) {
            c1668510tPa.o.setValue(null);
        }
    }

    @Override // X.AbstractC1078480e3v
    public final void initView(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.o = (Story2VideoErrorView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._4e9_res_0x7f0ac57a);
    }

    @Override // X.AbstractC1078480e3v
    public final void T(C1078470e3u c1078470e3u) {
        String aid;
        C1668510tPa c1668510tPa;
        super.T(c1078470e3u);
        FeedRecallHelper feedRecallHelper = FeedRecallHelper.LIZ;
        Aweme aweme = this.j;
        String aid2 = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        feedRecallHelper.getClass();
        if (FeedRecallHelper.LIZIZ(aid) && (c1668510tPa = this.n) != null) {
            Aweme aweme2 = this.j;
            if (aweme2 != null) {
                aid2 = aweme2.getAid();
            }
            c1668510tPa.o.setValue(aid2);
        }
    }

    public final void X(final Aweme aweme) {
        Integer pageType;
        InterfaceC972203kL interfaceC972203kL = this.g.i;
        if (interfaceC972203kL != null && (pageType = interfaceC972203kL.getPageType()) != null) {
            int iIntValue = pageType.intValue();
            Log log = Log.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("videoPlayCheck before index = ");
            sb.append(this.g.LIZ());
            sb.append(", aid = ");
            sb.append(aweme.getAid());
            log.d("story2_check_pre", StringBuilderCache.release(sb));
            SafetyControlManager safetyControlManager = SafetyControlManager.LIZ;
            String str = this.h;
            C08E8 c08e8 = new C08E8() { // from class: X.0tUz
                @Override // X.C08E8
                public final void LIZ(String str2) {
                    if (str2 != null) {
                        Aweme aweme2 = aweme;
                        String aid = null;
                        if (aweme2 != null) {
                            aid = aweme2.getAid();
                        }
                        if (Intrinsics.areEqual(str2, aid)) {
                            C1671870tV0 c1671870tV0 = this;
                            FeedRecallHelper.LIZ.getClass();
                            FeedRecallHelper.LJIIIIZZ(str2);
                            C1668510tPa c1668510tPa = c1671870tV0.n;
                            if (c1668510tPa != null) {
                                c1668510tPa.o.setValue(str2);
                            }
                        }
                    }
                }
            };
            safetyControlManager.getClass();
            SafetyControlManager.LJIIL(aweme, str, iIntValue, c08e8);
        }
    }

    @Override // X.AbstractC1078480e3v
    public final void observeVM(Fragment fragment) {
        LiveData<Integer> liveDataZb;
        MutableLiveData mutableLiveData;
        MutableLiveData mutableLiveData2;
        MutableLiveData mutableLiveData3;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        C1668510tPa c1668510tPa = (C1668510tPa) ViewModelProviders.of(fragment).get(C1668510tPa.class);
        this.n = c1668510tPa;
        if (c1668510tPa != null && (mutableLiveData3 = c1668510tPa.u) != null) {
            mutableLiveData3.observe(fragment, new C986803mh(new ALambdaS917S0100000_33(this, 214)));
        }
        C1668510tPa c1668510tPa2 = this.n;
        if (c1668510tPa2 != null && (mutableLiveData2 = c1668510tPa2.C) != null) {
            mutableLiveData2.observe(fragment, new C986803mh(new ALambdaS917S0100000_33(this, 215)));
        }
        C1668510tPa c1668510tPa3 = this.n;
        if (c1668510tPa3 != null && (mutableLiveData = c1668510tPa3.D) != null) {
            mutableLiveData.observe(fragment, new C986803mh(new ALambdaS917S0100000_33(this, 213)));
        }
        InterfaceC986203mb interfaceC986203mb = this.l;
        if (interfaceC986203mb != null && (liveDataZb = interfaceC986203mb.zb()) != null) {
            liveDataZb.observe(fragment, new C986803mh(new ALambdaS917S0100000_33(this, 216)));
        }
    }
}
