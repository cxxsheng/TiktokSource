package Y;

import X.C0IJF;
import X.C1295280jhb;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.friends.friendlist.FriendsListUtils;
import com.ss.android.ugc.aweme.friends.friendlist.v2.FriendListFileCache;
import com.ss.android.ugc.aweme.update.UpdateHelper;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public class AOSubscribeS773S0100000_27 implements ObservableOnSubscribe {
    public final int $t;
    public Object l0;

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter<Object> observableEmitter) throws Throwable {
        switch (this.$t) {
            case 0:
                subscribe$0(this, observableEmitter);
                break;
            case 1:
                subscribe$1(this, observableEmitter);
                break;
            case 2:
                subscribe$2(this, observableEmitter);
                break;
            case 3:
                subscribe$3(this, observableEmitter);
                break;
        }
    }

    public AOSubscribeS773S0100000_27(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void subscribe$3(AOSubscribeS773S0100000_27 aOSubscribeS773S0100000_27, ObservableEmitter observableEmitter) {
        UpdateHelper updateHelper = (UpdateHelper) aOSubscribeS773S0100000_27.l0;
        updateHelper.getClass();
        observableEmitter.onNext(C0IJF.LJIIL().LIZLLL(updateHelper.LIZLLL, "update_params", C1295280jhb.class));
    }

    public static final void subscribe$0(AOSubscribeS773S0100000_27 aOSubscribeS773S0100000_27, ObservableEmitter it) throws Throwable {
        Intrinsics.checkNotNullParameter(it, "it");
        FriendsListUtils.LIZ.LIZJ("文件缓存朋友uid");
        File fileLIZJ = FriendListFileCache.LIZJ();
        if (fileLIZJ == null) {
            it.onComplete();
            return;
        }
        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(fileLIZJ));
        Throwable th = null;
        try {
            outputStreamWriter.write(CollectionsKt___CollectionsKt.joinToString$default((List) aOSubscribeS773S0100000_27.l0, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
            CloseableKt.closeFinally(outputStreamWriter, null);
        } catch (Throwable th2) {
            try {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.fri.fri3.v2.FriendListFileCache$dumpFriendsUid$1", "sub1", "java/lang/Throwable", ProfileManager.VERSION);
            } catch (Throwable th3) {
                th = th3;
            }
            try {
                throw th2;
            } catch (Throwable th4) {
                th = th4;
                th = th2;
                CloseableKt.closeFinally(outputStreamWriter, th);
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00de  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void subscribe$1(Y.AOSubscribeS773S0100000_27 r11, io.reactivex.ObservableEmitter r12) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 233
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AOSubscribeS773S0100000_27.subscribe$1(Y.AOSubscribeS773S0100000_27, io.reactivex.ObservableEmitter):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0047  */
    /* JADX WARN: Type inference failed for: r0v6, types: [T, X.0GyR] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void subscribe$2(Y.AOSubscribeS773S0100000_27 r11, io.reactivex.ObservableEmitter r12) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 258
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AOSubscribeS773S0100000_27.subscribe$2(Y.AOSubscribeS773S0100000_27, io.reactivex.ObservableEmitter):void");
    }
}
