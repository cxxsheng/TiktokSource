package Y;

import X.C146D;
import X.C1567810qnA;
import X.C1568580qoP;
import X.C1572500quj;
import X.C1673830tYA;
import X.C1678560tfn;
import X.C191Z;
import X.C21401418iP;
import X.C545990LMs;
import X.C929260aBF;
import X.InterfaceC1673490tXc;
import android.content.Context;
import androidx.fragment.app.Fragment;
import com.bytedance.ies.android.loki_api.event.ILokiBus;
import com.ss.android.ugc.aweme.ad.base.lifecycle.feed.AdFeedUIControlVM;
import com.ss.android.ugc.aweme.ad.base.lifecycle.player.AdFeedPlayerVM;
import com.ss.android.ugc.aweme.ad.download.api.handler.IJsAppDownloadManager;
import com.ss.android.ugc.aweme.commercialize.feed.loki.controller.migrator.mixcard.AdMixCardMigratorController;
import com.ss.android.ugc.aweme.commercialize.feed.mask.AdWebMaskDelegate;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public class AObjectS86S0200000_31 implements Observer {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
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
            case 3:
                onChanged$3(this, obj);
                break;
            case 4:
                onChanged$4(this, obj);
                break;
        }
    }

    public static final void onChanged$0(AObjectS86S0200000_31 aObjectS86S0200000_31, Object obj) {
        if (((C929260aBF) obj).LIZ) {
            Context context = ((Fragment) aObjectS86S0200000_31.l0).getContext();
            if (context != null) {
                ((IJsAppDownloadManager) aObjectS86S0200000_31.l1).LIZ(context);
                return;
            }
            return;
        }
        ((IJsAppDownloadManager) aObjectS86S0200000_31.l1).onPause();
    }

    public static final void onChanged$1(AObjectS86S0200000_31 aObjectS86S0200000_31, Object obj) {
        C191Z c191zLIZIZ;
        ILokiBus iLokiBusLIZ;
        Integer num = (Integer) obj;
        if (CommonAdDataBaseUtils.LJL(((C146D) aObjectS86S0200000_31.l0).getAweme()) && (c191zLIZIZ = ((InterfaceC1673490tXc) aObjectS86S0200000_31.l1).LIZIZ()) != null && (iLokiBusLIZ = c191zLIZIZ.LIZ()) != null) {
            JSONObject jSONObject = new JSONObject();
            Intrinsics.checkNotNull(num);
            iLokiBusLIZ.LJ("slidesVideoEndedEvent", jSONObject.put("index", num.intValue()));
        }
    }

    public static final void onChanged$2(AObjectS86S0200000_31 aObjectS86S0200000_31, Object obj) {
        VideoItemParams value;
        QLiveData<VideoItemParams> qLiveData;
        Aweme awemeLJJLIL = ((AdMixCardMigratorController) aObjectS86S0200000_31.l0).LJJLIL();
        String eventType = ((C146D) aObjectS86S0200000_31.l1).getEventType();
        FeedItemFragmentVM feedItemFragmentVM = ((AdMixCardMigratorController) aObjectS86S0200000_31.l0).W;
        if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.H0) != null) {
            value = qLiveData.getValue();
        } else {
            value = null;
        }
        C1678560tfn.LIZ("mp_show", awemeLJJLIL, eventType, value);
    }

    public static final void onChanged$4(AObjectS86S0200000_31 aObjectS86S0200000_31, Object obj) {
        IJsAppDownloadManager iJsAppDownloadManager;
        C1567810qnA c1567810qnA;
        IJsAppDownloadManager iJsAppDownloadManager2;
        if (((C929260aBF) obj).LIZ) {
            Context context = ((Fragment) aObjectS86S0200000_31.l0).getContext();
            if (context != null && (c1567810qnA = ((C1568580qoP) aObjectS86S0200000_31.l1).LIZ) != null && (iJsAppDownloadManager2 = c1567810qnA.LJII) != null) {
                iJsAppDownloadManager2.LIZ(context);
                return;
            }
            return;
        }
        C1567810qnA c1567810qnA2 = ((C1568580qoP) aObjectS86S0200000_31.l1).LIZ;
        if (c1567810qnA2 == null || (iJsAppDownloadManager = c1567810qnA2.LJII) == null) {
            return;
        }
        iJsAppDownloadManager.onPause();
    }

    public static final void onChanged$3(AObjectS86S0200000_31 aObjectS86S0200000_31, Object obj) {
        boolean z;
        C1673830tYA<String> c1673830tYA;
        C1673830tYA<C21401418iP> c1673830tYA2;
        C1673830tYA<C21401418iP> c1673830tYA3;
        C1673830tYA<String> c1673830tYA4;
        C1572500quj c1572500quj = (C1572500quj) obj;
        Aweme aweme = (Aweme) aObjectS86S0200000_31.l0;
        if (aweme != null && c1572500quj != null) {
            int i = c1572500quj.LIZ;
            if (i == 2) {
                z = true;
            } else {
                z = false;
            }
            String aid = null;
            if (z) {
                AdFeedPlayerVM adFeedPlayerVM = ((AdWebMaskDelegate.NewWebMaskDelegateProxy) aObjectS86S0200000_31.l1).LIZ;
                if (adFeedPlayerVM != null && (c1673830tYA4 = adFeedPlayerVM.n) != null) {
                    c1673830tYA4.postValue(aweme.getAid());
                }
                AdFeedUIControlVM adFeedUIControlVM = ((AdWebMaskDelegate.NewWebMaskDelegateProxy) aObjectS86S0200000_31.l1).LIZIZ;
                if (adFeedUIControlVM != null && (c1673830tYA3 = adFeedUIControlVM.e) != null) {
                    c1673830tYA3.postValue(new C21401418iP(true, (String) null, 6));
                }
                EventBusWrapper.post(new C545990LMs(true, ((Aweme) aObjectS86S0200000_31.l0).getAid()));
                return;
            }
            if (i != 0) {
                return;
            }
            AdFeedUIControlVM adFeedUIControlVM2 = ((AdWebMaskDelegate.NewWebMaskDelegateProxy) aObjectS86S0200000_31.l1).LIZIZ;
            if (adFeedUIControlVM2 != null && (c1673830tYA2 = adFeedUIControlVM2.e) != null) {
                c1673830tYA2.postValue(new C21401418iP(false, (String) null, 6));
            }
            if (Intrinsics.areEqual("bridge", c1572500quj.LIZIZ)) {
                AdWebMaskDelegate.NewWebMaskDelegateProxy newWebMaskDelegateProxy = (AdWebMaskDelegate.NewWebMaskDelegateProxy) aObjectS86S0200000_31.l1;
                Aweme aweme2 = (Aweme) aObjectS86S0200000_31.l0;
                AdFeedPlayerVM adFeedPlayerVM2 = newWebMaskDelegateProxy.LIZ;
                if (adFeedPlayerVM2 != null && (c1673830tYA = adFeedPlayerVM2.o) != null) {
                    if (aweme2 != null) {
                        aid = aweme2.getAid();
                    }
                    c1673830tYA.postValue(aid);
                }
            }
            EventBusWrapper.post(new C545990LMs(false, ((Aweme) aObjectS86S0200000_31.l0).getAid()));
        }
    }

    public AObjectS86S0200000_31(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
