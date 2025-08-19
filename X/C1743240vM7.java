package X;

import Y.ACallableS19S1100000_34;
import Y.AContinuationS679S0100000_34;
import android.os.Message;
import bolts.Task;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.emoji.clonex.CloneXEmojiManager;
import com.ss.android.ugc.aweme.emoji.clonex.fetcher.State;
import com.ss.android.ugc.aweme.emoji.clonex.model.CloneXDataState;
import com.ss.android.ugc.aweme.emoji.clonex.model.CloneXEmojiRawData;
import com.ss.android.ugc.aweme.emoji.clonex.model.CloneXEmojiResponse;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vM7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1743240vM7 extends AbstractC1743300vMD<CloneXEmojiRawData> {
    public static final long LJII = (long) (C0LKU.LIZ().LJ() * 1000);
    public static final int LJIIIIZZ = C0LKU.LIZ().LIZJ();
    public final AbstractC1743300vMD<CloneXEmojiRawData> LIZIZ;
    public State LIZJ;
    public final WeakHandler LIZLLL;
    public int LJ;
    public String LJFF;
    public C1741500vJJ LJI;

    public final void LJFF() {
        if (this.LJ < LJIIIIZZ) {
            this.LIZLLL.postDelayed(new Runnable() { // from class: X.0vMK
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1743240vM7 c1743240vM7 = this.a;
                    c1743240vM7.LIZLLL(c1743240vM7.LJFF);
                }
            }, LJII);
        } else {
            LJ("retry times limit");
        }
    }

    @Override // X.AbstractC1743300vMD
    public final void LIZIZ() {
        this.LIZJ = State.RUNNING;
        this.LJFF = this.LIZ.LIZJ(null);
        C1739920vGl c1739920vGlLIZ = C1739920vGl.LIZ();
        c1739920vGlLIZ.LIZ.edit().putLong("key_clone_x_emoji_net_req_time", System.currentTimeMillis()).apply();
        LIZLLL(this.LJFF);
    }

    @Override // X.AbstractC1743300vMD
    /* renamed from: LIZJ, reason: merged with bridge method [inline-methods] */
    public final void LIZ(CloneXEmojiRawData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZIZ.LIZ(data);
    }

    public final void LIZLLL(String str) {
        this.LJ++;
        this.LJI = new C1741500vJJ();
        Task.call(new ACallableS19S1100000_34(this, str, 0), Task.BACKGROUND_EXECUTOR).continueWith(new AContinuationS679S0100000_34(this, 2), Task.UI_THREAD_EXECUTOR);
    }

    public final void LJ(String str) {
        this.LIZJ = State.FINISH;
        InterfaceC1743320vMF<T> interfaceC1743320vMF = this.LIZ;
        CloneXEmojiRawData cloneXEmojiRawData = new CloneXEmojiRawData(null, null, null, 0, null);
        cloneXEmojiRawData.setState(CloneXDataState.ERROR);
        interfaceC1743320vMF.LIZ(cloneXEmojiRawData, null);
        C1741500vJJ c1741500vJJ = this.LJI;
        if (c1741500vJJ != null) {
            c1741500vJJ.LIZIZ("clone_x_emoji_fetch", str, false);
        }
    }

    public final void LJI(CloneXEmojiResponse cloneXEmojiResponse) {
        this.LIZJ = State.READY;
        if (cloneXEmojiResponse.LJJLJLI() == 4) {
            CloneXEmojiRawData cloneXEmojiRawData = (CloneXEmojiRawData) this.LIZ.LJ(null);
            if (cloneXEmojiRawData != null) {
                CloneXEmojiRawData cloneXEmojiRawDataLIZ = C1743310vME.LIZ(cloneXEmojiRawData);
                cloneXEmojiRawDataLIZ.setState(CloneXDataState.NORMAL);
                this.LIZ.LIZ(cloneXEmojiRawDataLIZ, null);
            } else {
                LJ("cache is empty");
            }
        } else {
            CloneXEmojiRawData cloneXEmojiRawDataLIZIZ = C1743270vMA.LIZIZ(cloneXEmojiResponse);
            CloneXEmojiManager cloneXEmojiManager = CloneXEmojiManager.a;
            Long avatarVersion = cloneXEmojiRawDataLIZIZ.getAvatarVersion();
            cloneXEmojiManager.getClass();
            if (!CloneXEmojiManager.LIZJ(avatarVersion)) {
                IMLog.i("version版本不一致，重试中");
                LJFF();
                return;
            } else {
                this.LIZ.LIZ(cloneXEmojiRawDataLIZIZ, null);
                LIZ(cloneXEmojiRawDataLIZIZ);
            }
        }
        C1741500vJJ c1741500vJJ = this.LJI;
        if (c1741500vJJ != null) {
            c1741500vJJ.LIZIZ("clone_x_emoji_fetch", null, true);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1743240vM7(InterfaceC1743320vMF<CloneXEmojiRawData> dataProvider, AbstractC1743300vMD<CloneXEmojiRawData> fileFetcher) {
        super(dataProvider);
        Intrinsics.checkNotNullParameter(dataProvider, "dataProvider");
        Intrinsics.checkNotNullParameter(fileFetcher, "fileFetcher");
        this.LIZIZ = fileFetcher;
        this.LIZJ = State.RUNNABLE;
        WeakHandler weakHandler = new WeakHandler(new WeakHandler.IHandler() { // from class: X.0vMP
            @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
            public final void handleMsg(Message message) {
            }
        });
        QmiHandler.setName2(weakHandler, "CloneXNetFetcher_<init>_weakHandler");
        this.LIZLLL = weakHandler;
        this.LJ = -1;
    }
}
