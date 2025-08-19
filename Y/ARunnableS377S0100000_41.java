package Y;

import X.AbstractC20343414c9;
import X.C0HKM;
import X.C14U2;
import X.C14ZM;
import X.C157O;
import X.C1867460yaT;
import X.C20328414Zj;
import X.C20329214Zr;
import X.C20331914aI;
import X.C20332414aN;
import X.C20332614aP;
import X.C20334314ag;
import X.C20446214sj;
import X.InterfaceC20315814Un;
import X.InterfaceC20333014aT;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.rewarded.lynx.event.BroadcastJsEventCenter;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sync.v4.protocal.Bucket;
import com.bytedance.sync.v4.protocal.TopicType;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.AppImageUri;
import com.ss.android.ugc.aweme.global.config.settings.SettingsManagerProxy;
import com.ss.android.ugc.aweme.notice.api.bean.FollowTabNoticeEvent;
import com.ss.android.ugc.aweme.notice.api.bean.NoticeList;
import com.ss.android.ugc.aweme.socialnotice.bean.MultiNoticeResponse;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public class ARunnableS377S0100000_41 implements Runnable {
    public final int $t;
    public Object l0;

    public static final void run$3(ARunnableS377S0100000_41 aRunnableS377S0100000_41) {
        ((SettingsManagerProxy) aRunnableS377S0100000_41.l0).lambda$addApplicationWatchers$0();
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalAccessException, IllegalArgumentException {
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
            case 9:
                run$9(this);
                break;
            case 10:
                run$10(this);
                break;
            case 11:
                run$11(this);
                break;
            case 12:
                run$12(this);
                break;
            case 13:
                run$13(this);
                break;
            case 14:
                run$14(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$10(ARunnableS377S0100000_41 aRunnableS377S0100000_41) {
        ((C14U2) aRunnableS377S0100000_41.l0).execute();
    }

    public static final void run$4(ARunnableS377S0100000_41 aRunnableS377S0100000_41) {
        ((C157O) aRunnableS377S0100000_41.l0).LJFF();
    }

    public static final void run$12(ARunnableS377S0100000_41 aRunnableS377S0100000_41) {
        Function0 tmp0 = (Function0) aRunnableS377S0100000_41.l0;
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke();
    }

    public static final void run$13(ARunnableS377S0100000_41 aRunnableS377S0100000_41) {
        PlatformAbility.LIZIZ.getSocialNotice().LJIIJ((MultiNoticeResponse) aRunnableS377S0100000_41.l0);
    }

    public static final void run$5(ARunnableS377S0100000_41 aRunnableS377S0100000_41) {
        C157O c157o = (C157O) aRunnableS377S0100000_41.l0;
        c157o.LJII(c157o.LIZJ());
    }

    public static final void run$7(ARunnableS377S0100000_41 aRunnableS377S0100000_41) {
        FollowTabNoticeEvent followTabNoticeEvent = (FollowTabNoticeEvent) aRunnableS377S0100000_41.l0;
        followTabNoticeEvent.LIZJ = true;
        EventBusWrapper.postSticky(followTabNoticeEvent);
    }

    public static final void run$0(ARunnableS377S0100000_41 aRunnableS377S0100000_41) {
        AbstractC20343414c9 receiver = (AbstractC20343414c9) aRunnableS377S0100000_41.l0;
        BroadcastJsEventCenter broadcastJsEventCenter = BroadcastJsEventCenter.INSTANCE;
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        CopyOnWriteArrayList<AbstractC20343414c9> copyOnWriteArrayList = BroadcastJsEventCenter.LIZ;
        if (copyOnWriteArrayList.contains(receiver)) {
            copyOnWriteArrayList.remove(receiver);
        }
    }

    public static final void run$1(ARunnableS377S0100000_41 aRunnableS377S0100000_41) {
        AbstractC20343414c9 receiver = (AbstractC20343414c9) aRunnableS377S0100000_41.l0;
        BroadcastJsEventCenter broadcastJsEventCenter = BroadcastJsEventCenter.INSTANCE;
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        CopyOnWriteArrayList<AbstractC20343414c9> copyOnWriteArrayList = BroadcastJsEventCenter.LIZ;
        if (!copyOnWriteArrayList.contains(receiver)) {
            copyOnWriteArrayList.add(receiver);
        }
    }

    public static final void run$6(ARunnableS377S0100000_41 aRunnableS377S0100000_41) {
        if (((NoticeList) aRunnableS377S0100000_41.l0).getResponseFrom() == 1) {
            PlatformAbility.LIZIZ.getFollowFeed().LJIILL();
        }
    }

    public static final void run$8(ARunnableS377S0100000_41 aRunnableS377S0100000_41) {
        C1867460yaT c1867460yaT = (C1867460yaT) aRunnableS377S0100000_41.l0;
        c1867460yaT.getClass();
        c1867460yaT.LJJIL(AppImageUri.parse(R.drawable.__res_0x7f080979));
    }

    public static final void run$9(ARunnableS377S0100000_41 aRunnableS377S0100000_41) {
        C1867460yaT c1867460yaT = (C1867460yaT) aRunnableS377S0100000_41.l0;
        c1867460yaT.getClass();
        c1867460yaT.LJJIL(AppImageUri.parse(R.drawable.__res_0x7f080978));
    }

    public static final void run$11(ARunnableS377S0100000_41 aRunnableS377S0100000_41) {
        C20446214sj c20446214sj = (C20446214sj) aRunnableS377S0100000_41.l0;
        c20446214sj.getClass();
        c20446214sj.LIZ = PlatformAbility.LIZIZ.getApplication().LIZIZ(true).observeOn(Schedulers.io()).subscribe(new AConsumerS128S0100000_41(c20446214sj, 65));
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x00cb, code lost:
    
        if (0 != 0) goto L57;
     */
    /* JADX WARN: Removed duplicated region for block: B:5:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void run$14(Y.ARunnableS377S0100000_41 r9) throws java.lang.IllegalAccessException, java.lang.IllegalArgumentException {
        /*
            Method dump skipped, instructions count: 232
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ARunnableS377S0100000_41.run$14(Y.ARunnableS377S0100000_41):void");
    }

    public static final void run$2(ARunnableS377S0100000_41 aRunnableS377S0100000_41) {
        C20332414aN this$0 = (C20332414aN) aRunnableS377S0100000_41.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        C20332614aP.LIZJ(Intrinsics.stringPlus(this$0.LIZJ, "sync upstream msg to server"));
        if (this$0.LIZLLL.compareAndSet(true, false)) {
            try {
                ((InterfaceC20333014aT) C0HKM.LIZ(InterfaceC20333014aT.class)).LIZIZ();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.sy.v4.upstream.BusinessMsgSenderV4", "deleteUnExceptedMsg", "java/lang/Exception", ProfileManager.VERSION);
                C20329214Zr.LIZJ().ensureNotReachHere(e, "execute sql failed when deleteMsgWhichBusinessNotExist");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        if (((InterfaceC20315814Un) C0HKM.LIZ(InterfaceC20315814Un.class)).LIZLLL()) {
            C20332614aP.LIZJ(Intrinsics.stringPlus(this$0.LIZJ, "there is msg in dequeue, ignore this request"));
            return;
        }
        C20328414Zj deviceInfo = ((C14ZM) C0HKM.LIZ(C14ZM.class)).getDeviceInfo();
        InterfaceC20333014aT interfaceC20333014aT = (InterfaceC20333014aT) C0HKM.LIZ(InterfaceC20333014aT.class);
        try {
            Intrinsics.checkNotNullExpressionValue(deviceInfo, "deviceInfo");
            List<C20334314ag> listLJIIZILJ = interfaceC20333014aT.LJIIZILJ(deviceInfo);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listLJIIZILJ) {
                if (((C20334314ag) obj).LIZLLL == TopicType.SpecTopic) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                C20334314ag c20334314ag = (C20334314ag) it.next();
                arrayList2.add(TuplesKt.to(c20334314ag.LJ, c20334314ag));
            }
            Map map = MapsKt__MapsKt.toMap(arrayList2);
            Bucket bucket = Bucket.Device;
            this$0.LIZ(bucket, deviceInfo, (C20334314ag) map.get(bucket));
            Bucket bucket2 = Bucket.User;
            this$0.LIZ(bucket2, deviceInfo, (C20334314ag) map.get(bucket2));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sy.v4.upstream.BusinessMsgSenderV4", "dosenms", "java/lang/Throwable", ProfileManager.VERSION);
            C20331914aI.LIZLLL(th, null);
        }
    }

    public ARunnableS377S0100000_41(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
