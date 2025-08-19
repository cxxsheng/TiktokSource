package Y;

import X.C20311014Sr;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.sdk.providedservices.InternalMessageSplitService;
import com.ss.android.ugc.aweme.notice.api.bean.FollowTabNoticeEvent;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import org.greenrobot.eventbus.EventBus;

/* loaded from: classes37.dex */
public class ARunnableS164S0000000_41 implements Runnable {
    public final int $t;

    @Override // java.lang.Runnable
    public final void run() {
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
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public ARunnableS164S0000000_41(int i) {
        this.$t = i;
    }

    public static final void run$0(ARunnableS164S0000000_41 aRunnableS164S0000000_41) {
        PlatformAbility.LIZIZ.getFollowFeed().LJIJJ();
    }

    public static final void run$1(ARunnableS164S0000000_41 aRunnableS164S0000000_41) {
        PlatformAbility.LIZIZ.getAwemeMain().request();
    }

    public static final void run$2(ARunnableS164S0000000_41 aRunnableS164S0000000_41) {
        PlatformAbility.LIZIZ.getFollowFeed().LJIILL();
    }

    public static final void run$4(ARunnableS164S0000000_41 aRunnableS164S0000000_41) {
        EventBus.getDefault().removeStickyEvent(FollowTabNoticeEvent.class);
    }

    public static final void run$6(ARunnableS164S0000000_41 aRunnableS164S0000000_41) {
        ProcessLifecycleOwner.get().getLifecycle().addObserver(C20311014Sr.b);
    }

    public static final void run$7(ARunnableS164S0000000_41 aRunnableS164S0000000_41) {
        PlatformAbility.LIZIZ.getSocialNotice().LJIIJ(null);
    }

    public static final void run$3(ARunnableS164S0000000_41 aRunnableS164S0000000_41) {
        if (InternalMessageSplitService.createIInternalMessageSplitServicebyMonsterPlugin(false).isImPageSplitToFamiliar()) {
            EventBusWrapper.post(new Object() { // from class: X.155q
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01a8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01b7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01f6 A[EXC_TOP_SPLITTER, PHI: r12 r13
      0x01f6: PHI (r12v8 X.0v0Y) = (r12v6 X.0v0Y), (r12v10 X.0v0Y) binds: [B:92:0x01f4, B:87:0x01e8] A[DONT_GENERATE, DONT_INLINE]
      0x01f6: PHI (r13v4 int) = (r13v3 int), (r13v9 int) binds: [B:92:0x01f4, B:87:0x01e8] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x013b A[PHI: r12 r13 r15
      0x013b: PHI (r12v13 int) = (r12v18 int), (r12v20 int) binds: [B:53:0x0139, B:41:0x011f] A[DONT_GENERATE, DONT_INLINE]
      0x013b: PHI (r13v13 long) = (r13v19 long), (r13v22 long) binds: [B:53:0x0139, B:41:0x011f] A[DONT_GENERATE, DONT_INLINE]
      0x013b: PHI (r15v3 java.io.File) = (r15v4 java.io.File), (r15v5 java.io.File) binds: [B:53:0x0139, B:41:0x011f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01e7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void run$5(Y.ARunnableS164S0000000_41 r18) {
        /*
            Method dump skipped, instructions count: 655
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ARunnableS164S0000000_41.run$5(Y.ARunnableS164S0000000_41):void");
    }
}
