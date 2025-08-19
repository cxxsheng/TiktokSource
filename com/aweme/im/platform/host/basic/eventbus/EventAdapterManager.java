package com.aweme.im.platform.host.basic.eventbus;

import X.C0CV1;
import X.C1008700cFN;
import X.C1050920dLT;
import X.C1232410i4C;
import X.C1232420i4D;
import X.C1402460mUT;
import X.C1407020mbp;
import X.C1731610v3M;
import X.C1847360y43;
import X.C1850720y9T;
import X.C1851020y9x;
import X.C1851160yAB;
import X.C1851260yAL;
import X.C1852780yCn;
import X.C1856480yIl;
import X.C1862180yRx;
import X.C1862190yRy;
import X.C1862210yS0;
import X.C1862240yS3;
import X.C1862250yS4;
import X.C1862260yS5;
import X.C205081156m;
import X.C205082156n;
import X.C21629419e5;
import X.C296270Bcc;
import X.C296280Bcd;
import X.C318770CUu;
import X.C381700Er7;
import X.C541720L6h;
import X.C871930Y2i;
import X.C960400azT;
import Y.AConsumerS123S0100000_36;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compliance.api.event.TeenageModeChangeEvent;
import com.ss.android.ugc.aweme.feed.event.DeleteAwemeEvent;
import com.ss.android.ugc.aweme.notice.api.bean.NotificationIndicator;
import com.ss.android.ugc.aweme.usercenter.model.ApiTable;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.disposables.Disposable;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.AFLambdaS394S0000000_36;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes31.dex */
public final class EventAdapterManager {
    public static final EventAdapterManager LIZ = new EventAdapterManager();
    public static final AtomicBoolean LIZIZ = new AtomicBoolean(false);
    public static Disposable LIZJ;
    public static boolean LIZLLL;

    @Subscribe(threadMode = ThreadMode.POSTING)
    public final void onBlockUserBaseEvent(C1232420i4D event) {
        Intrinsics.checkNotNullParameter(event, "event");
        EventBusWrapper.post(new Object() { // from class: X.0yRu
        });
    }

    @Subscribe(threadMode = ThreadMode.POSTING)
    public final void onCloneXEditSuccessEvent(C1862260yS5 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        EventBusWrapper.post(new Object() { // from class: X.0yAE
        });
    }

    @Subscribe(threadMode = ThreadMode.POSTING)
    public final void onCloneXGenerateSuccessEvent(C541720L6h event) {
        Intrinsics.checkNotNullParameter(event, "event");
        EventBusWrapper.post(new Object() { // from class: X.0yAF
        });
    }

    @Subscribe(threadMode = ThreadMode.POSTING)
    public final void onCloseFriendsIgnoreEvent(C318770CUu event) {
        Intrinsics.checkNotNullParameter(event, "event");
        final String str = event.LIZ;
        EventBusWrapper.post(new Object(str) { // from class: X.030p
            public final String LIZ;

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof C8160030p) && Intrinsics.areEqual(this.LIZ, ((C8160030p) obj).LIZ);
            }

            public final int hashCode() {
                String str2 = this.LIZ;
                if (str2 == null) {
                    return 0;
                }
                return str2.hashCode();
            }

            public final String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("CloseFriendsIgnoreEventStub(uid=");
                sb.append(this.LIZ);
                sb.append(')');
                return StringBuilderCache.release(sb);
            }

            {
                this.LIZ = str;
            }
        });
    }

    @Subscribe(sticky = false)
    public final void onCreateCommandEvent(C1847360y43 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        EventBusWrapper.post(new Object() { // from class: X.0xwC
        });
    }

    @Subscribe(threadMode = ThreadMode.POSTING)
    public final void onDeleteAwemeEvent(DeleteAwemeEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        EventBusWrapper.post(new C1852780yCn(event.LIZ));
    }

    @Subscribe(threadMode = ThreadMode.POSTING)
    public final void onInteractiveSessionUpdateEvent(C1862250yS4 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        EventBusWrapper.post(new Object() { // from class: X.0yRz
        });
    }

    @Subscribe(threadMode = ThreadMode.POSTING)
    public final void onNoticeClearEvent(C205081156m event) {
        Intrinsics.checkNotNullParameter(event, "event");
        EventBusWrapper.post(new Object() { // from class: X.0yRs
        });
    }

    @Subscribe(threadMode = ThreadMode.POSTING)
    public final void onSceneEcomFetchMultiEvent(C205082156n event) {
        Intrinsics.checkNotNullParameter(event, "event");
        EventBusWrapper.post(new Object() { // from class: X.0yRt
        });
    }

    @Subscribe(priority = 1, threadMode = ThreadMode.POSTING)
    public final void onSchoolChangeEvent(C296280Bcd c296280Bcd) {
        EventBusWrapper.post(new Object() { // from class: X.0yAD
        });
    }

    @Subscribe(sticky = true, threadMode = ThreadMode.POSTING)
    public final void onSchoolDailyEvent(C296270Bcc event) {
        Intrinsics.checkNotNullParameter(event, "event");
        EventBusWrapper.postSticky(new C1851160yAB(event.LIZ));
    }

    @Subscribe(threadMode = ThreadMode.POSTING)
    public final void onSchoolDailyReadEvent(C0CV1 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        EventBusWrapper.post(new C1850720y9T(event.LIZ));
    }

    @Subscribe(threadMode = ThreadMode.POSTING)
    public final void onVideoEvent(C21629419e5 c21629419e5) {
        if (c21629419e5 == null) {
            return;
        }
        final Object obj = c21629419e5.LIZIZ;
        EventBusWrapper.post(new Object(obj) { // from class: X.0yS2
            public final Object LIZ;

            {
                this.LIZ = obj;
            }
        });
    }

    @Subscribe(threadMode = ThreadMode.POSTING)
    public final void onVideoPlayerStatus(C871930Y2i videoStatus) {
        Intrinsics.checkNotNullParameter(videoStatus, "videoStatus");
        EventBusWrapper.post(new C1731610v3M(videoStatus.LIZJ));
    }

    @Subscribe(threadMode = ThreadMode.POSTING)
    public final void onVideoRecordFragmentStartEvent(C1232410i4C c1232410i4C) {
        EventBusWrapper.post(new Object() { // from class: X.0yS1
        });
    }

    @Subscribe(threadMode = ThreadMode.POSTING)
    public final void onBlockChangedModel(C1050920dLT event) {
        Intrinsics.checkNotNullParameter(event, "event");
        EventBusWrapper.post(new C1851260yAL(event.LIZ, event.LIZIZ, event.LIZJ, event.LIZLLL));
    }

    @Subscribe(threadMode = ThreadMode.POSTING)
    public final void onCloseFriendChangeEvent(C1402460mUT event) {
        Intrinsics.checkNotNullParameter(event, "event");
        final List<String> list = event.LIZ;
        final List<String> list2 = event.LIZIZ;
        EventBusWrapper.post(new Object(list, list2) { // from class: X.0mUU
            public final List<String> LIZ;
            public final List<String> LIZIZ;

            {
                Intrinsics.checkNotNullParameter(list, "addUserList");
                Intrinsics.checkNotNullParameter(list2, "deleteUserList");
                this.LIZ = list;
                this.LIZIZ = list2;
            }
        });
    }

    @Subscribe(threadMode = ThreadMode.POSTING)
    public final void onCloseFriendsActionEvent(C1407020mbp event) {
        Intrinsics.checkNotNullParameter(event, "event");
        EventBusWrapper.post(new C1851020y9x(event.LIZ, event.LIZIZ));
    }

    @Subscribe(sticky = true, threadMode = ThreadMode.POSTING)
    public final void onMuteRemindEvent(C1862190yRy event) {
        Intrinsics.checkNotNullParameter(event, "event");
        EventBusWrapper.post(new C960400azT(event.LIZ, event.LIZIZ));
    }

    @Subscribe(threadMode = ThreadMode.POSTING)
    public final void onNotificationIndicator(NotificationIndicator event) {
        Intrinsics.checkNotNullParameter(event, "event");
        EventBusWrapper.post(new C1862180yRx(event.LIZ, event.LJ));
    }

    @Subscribe(threadMode = ThreadMode.POSTING)
    public final void onTabChangEvent(C1008700cFN event) {
        Intrinsics.checkNotNullParameter(event, "event");
        EventBusWrapper.post(new C1862210yS0(event.LIZ, event.LIZIZ));
    }

    @Subscribe(threadMode = ThreadMode.POSTING)
    public final void onTeenageModeChangeEvent(TeenageModeChangeEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        EventBusWrapper.post(new C1856480yIl(event.getStatus()));
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onUcColorRingDataNotReady(C1862240yS3 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        LIZJ = C381700Er7.LIZIZ.LJJII(ApiTable.ColorRing).subscribe(new AConsumerS123S0100000_36((Function1) AFLambdaS394S0000000_36.get$arr$(0), 0), new AConsumerS123S0100000_36((Function1) AFLambdaS353S0000000_1.get$arr$(1), 0));
    }
}
