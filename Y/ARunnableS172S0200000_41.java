package Y;

import X.C0HKM;
import X.C11IC;
import X.C20329314Zs;
import X.C20330714a6;
import X.C20330814a7;
import X.InterfaceC20329414Zt;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.CommonHttpException;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sync.exc.SyncApiException;
import com.bytedance.sync.exc.SyncIOException;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.message.redPoint.RedPointManager;
import com.ss.android.ugc.aweme.notice.api.bean.FollowTabNoticeEvent;
import com.ss.android.ugc.aweme.notice.api.bean.NoticeCount;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes37.dex */
public class ARunnableS172S0200000_41 implements Runnable {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
            case 3:
                run$3(this);
                break;
            case 4:
                run$4(this);
                break;
            case 5:
                run$5(this);
                break;
            case 6:
                run$6(this);
                break;
            case 7:
                run$7(this);
                break;
            case 8:
                run$8(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$7(ARunnableS172S0200000_41 aRunnableS172S0200000_41) {
        ((RedPointManager) aRunnableS172S0200000_41.l0).handleMsg((Message) aRunnableS172S0200000_41.l1);
    }

    public static final void run$6(ARunnableS172S0200000_41 aRunnableS172S0200000_41) {
        Message message = (Message) aRunnableS172S0200000_41.l0;
        FollowTabNoticeEvent followTabNoticeEvent = (FollowTabNoticeEvent) aRunnableS172S0200000_41.l1;
        if (message.what == 1) {
            followTabNoticeEvent.LIZJ = true;
            EventBusWrapper.postSticky(followTabNoticeEvent);
        } else {
            EventBusWrapper.post(followTabNoticeEvent);
        }
    }

    public static final void run$2(ARunnableS172S0200000_41 aRunnableS172S0200000_41) throws JSONException {
        Exception e = (Exception) aRunnableS172S0200000_41.l0;
        C11IC c11ic = (C11IC) aRunnableS172S0200000_41.l1;
        Intrinsics.checkNotNullParameter(e, "$e");
        if (e instanceof CommonHttpException) {
            if (c11ic != null) {
                ((C20330714a6) c11ic).LIZIZ(new SyncIOException(((CommonHttpException) e).getResponseCode(), e.getMessage(), e));
                return;
            }
            return;
        }
        if (c11ic == null) {
            return;
        }
        ((C20330714a6) c11ic).LIZIZ(new SyncIOException(1, e.getMessage(), e));
    }

    public static final void run$3(ARunnableS172S0200000_41 aRunnableS172S0200000_41) throws JSONException {
        C20330814a7 c20330814a7 = (C20330814a7) aRunnableS172S0200000_41.l0;
        C11IC c11ic = (C11IC) aRunnableS172S0200000_41.l1;
        if (c20330814a7 == null) {
            if (c11ic != null) {
                ((C20330714a6) c11ic).LIZIZ(new SyncApiException(1, "unknown error"));
                return;
            }
            return;
        }
        if (c20330814a7.LIZIZ() != 0) {
            if (c11ic == null) {
                return;
            }
            ((C20330714a6) c11ic).LIZIZ(new SyncApiException(c20330814a7.LIZIZ(), c20330814a7.LIZ()));
            return;
        }
        if (c11ic == null) {
            return;
        }
        ((C20330714a6) c11ic).LIZJ();
    }

    public static final void run$4(ARunnableS172S0200000_41 aRunnableS172S0200000_41) throws JSONException {
        Exception e = (Exception) aRunnableS172S0200000_41.l0;
        C11IC c11ic = (C11IC) aRunnableS172S0200000_41.l1;
        Intrinsics.checkNotNullParameter(e, "$e");
        if (e instanceof CommonHttpException) {
            if (c11ic != null) {
                ((C20330714a6) c11ic).LIZIZ(new SyncIOException(((CommonHttpException) e).getResponseCode(), e.getMessage(), e));
                return;
            }
            return;
        }
        if (c11ic == null) {
            return;
        }
        ((C20330714a6) c11ic).LIZIZ(new SyncIOException(1, e.getMessage(), e));
    }

    public static final void run$5(ARunnableS172S0200000_41 aRunnableS172S0200000_41) throws JSONException {
        C20330814a7 c20330814a7 = (C20330814a7) aRunnableS172S0200000_41.l0;
        C11IC c11ic = (C11IC) aRunnableS172S0200000_41.l1;
        if (c20330814a7 == null) {
            if (c11ic != null) {
                ((C20330714a6) c11ic).LIZIZ(new SyncApiException(1, "unknown error"));
                return;
            }
            return;
        }
        if (c20330814a7.LIZIZ() != 0) {
            if (c11ic == null) {
                return;
            }
            ((C20330714a6) c11ic).LIZIZ(new SyncApiException(c20330814a7.LIZIZ(), c20330814a7.LIZ()));
            return;
        }
        if (c11ic == null) {
            return;
        }
        ((C20330714a6) c11ic).LIZJ();
    }

    public static final void run$8(ARunnableS172S0200000_41 aRunnableS172S0200000_41) {
        RedPointManager redPointManager = (RedPointManager) aRunnableS172S0200000_41.l0;
        NoticeCount noticeCount = (NoticeCount) aRunnableS172S0200000_41.l1;
        redPointManager.getClass();
        int group = noticeCount.getGroup();
        if (group != 40 && group != 41) {
            if (noticeCount.getGroup() == 53) {
                PlatformAbility.LIZIZ.getFollowFeed().LJIILLIIL(noticeCount.getCount());
                return;
            }
            return;
        }
        PlatformAbility.LIZIZ.getFollowFeed().LJIJI(noticeCount.getCount());
    }

    public static final void run$0(ARunnableS172S0200000_41 aRunnableS172S0200000_41) {
        C20329314Zs topic = (C20329314Zs) aRunnableS172S0200000_41.l0;
        C11IC c11ic = (C11IC) aRunnableS172S0200000_41.l1;
        Intrinsics.checkNotNullParameter(topic, "$topic");
        try {
            C20330814a7 c20330814a7LJJLIIIJJIZ = ((InterfaceC20329414Zt) C0HKM.LIZ(InterfaceC20329414Zt.class)).LJJLIIIJJIZ(topic);
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "CustomTopicMgr_unsubscribeTopic$lambda-5");
            transmitHandler.post(new ARunnableS172S0200000_41(c20330814a7LJJLIIIJJIZ, c11ic, 3));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.sy.v4.top6.CustomTopicMgr", "unsubscribeTopic$lambda-5", "java/lang/Exception", ProfileManager.VERSION);
            TransmitHandler transmitHandler2 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler2, "CustomTopicMgr_unsubscribeTopic$lambda-5");
            transmitHandler2.post(new ARunnableS172S0200000_41(e, c11ic, 2));
        }
    }

    public static final void run$1(ARunnableS172S0200000_41 aRunnableS172S0200000_41) {
        C20329314Zs topic = (C20329314Zs) aRunnableS172S0200000_41.l0;
        C11IC c11ic = (C11IC) aRunnableS172S0200000_41.l1;
        Intrinsics.checkNotNullParameter(topic, "$topic");
        try {
            C20330814a7 c20330814a7LJJII = ((InterfaceC20329414Zt) C0HKM.LIZ(InterfaceC20329414Zt.class)).LJJII(topic);
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "CustomTopicMgr_subscribeTopic$lambda-2");
            transmitHandler.post(new ARunnableS172S0200000_41(c20330814a7LJJII, c11ic, 5));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.sy.v4.top6.CustomTopicMgr", "subscribeTopic$lambda-2", "java/lang/Exception", ProfileManager.VERSION);
            TransmitHandler transmitHandler2 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler2, "CustomTopicMgr_subscribeTopic$lambda-2");
            transmitHandler2.post(new ARunnableS172S0200000_41(e, c11ic, 4));
        }
    }

    public ARunnableS172S0200000_41(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
