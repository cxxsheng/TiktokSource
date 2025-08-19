package X;

import Y.ACallableS19S1100000_34;
import Y.AContinuationS679S0100000_34;
import android.content.SharedPreferences;
import android.os.Message;
import bolts.Task;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.emoji.clonex.fetcher.State;
import com.ss.android.ugc.aweme.emoji.clonex.model.CloneXDataState;
import com.ss.android.ugc.aweme.emoji.clonex.model.CloneXMultiEmojiRawData;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vM6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1743230vM6 extends AbstractC1743300vMD<CloneXMultiEmojiRawData> {
    public static final long LJIIIIZZ = (long) (C0LKU.LIZ().LJ() * 1000);
    public static final int LJIIIZ = C0LKU.LIZ().LIZJ();
    public final AbstractC1743300vMD<CloneXMultiEmojiRawData> LIZIZ;
    public final String LIZJ;
    public State LIZLLL;
    public final WeakHandler LJ;
    public int LJFF;
    public String LJI;
    public C1741500vJJ LJII;

    public final void LIZJ() {
        if (this.LIZLLL == State.RUNNING) {
            this.LIZLLL = State.FINISH;
        }
    }

    public final void LJFF() {
        if (this.LJFF < LJIIIZ) {
            this.LJ.postDelayed(new Runnable() { // from class: X.0vML
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1743230vM6 c1743230vM6 = this.a;
                    c1743230vM6.LIZLLL(c1743230vM6.LJI);
                }
            }, LJIIIIZZ);
        } else {
            IMLog.i("MultipleCloneXNetFetcher 重试次数超限");
            LJ(null);
        }
    }

    @Override // X.AbstractC1743300vMD
    public final void LIZIZ() {
        State state = this.LIZLLL;
        State state2 = State.RUNNING;
        if (state == state2) {
            return;
        }
        this.LIZLLL = state2;
        this.LJI = this.LIZ.LIZJ(this.LIZJ);
        C1739920vGl c1739920vGlLIZ = C1739920vGl.LIZ();
        String str = this.LIZJ;
        long jCurrentTimeMillis = System.currentTimeMillis();
        SharedPreferences.Editor editorEdit = c1739920vGlLIZ.LIZ.edit();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_clone_x_emoji_net_req_time_");
        sb.append(str);
        editorEdit.putLong(StringBuilderCache.release(sb), jCurrentTimeMillis).apply();
        LIZLLL(this.LJI);
    }

    @Override // X.AbstractC1743300vMD
    public final void LIZ(CloneXMultiEmojiRawData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZIZ.LIZ(data);
    }

    public final void LIZLLL(String str) {
        this.LJII = new C1741500vJJ();
        this.LJFF++;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MultipleCloneXNetFetcher 尝试请求， poll = ");
        sb.append(this.LJFF);
        IMLog.i(StringBuilderCache.release(sb));
        Task.call(new ACallableS19S1100000_34(this, str, 1), Task.BACKGROUND_EXECUTOR).continueWith(new AContinuationS679S0100000_34(this, 5), Task.UI_THREAD_EXECUTOR);
    }

    public final void LJ(String str) {
        this.LIZLLL = State.FINISH;
        this.LJFF = 0;
        IMLog.i("MultipleCloneXNetFetcher 请求失败");
        InterfaceC1743320vMF<T> interfaceC1743320vMF = this.LIZ;
        CloneXMultiEmojiRawData cloneXMultiEmojiRawData = new CloneXMultiEmojiRawData(null, null, null, 0, null, null);
        cloneXMultiEmojiRawData.setState(CloneXDataState.ERROR);
        interfaceC1743320vMF.LIZ(cloneXMultiEmojiRawData, this.LIZJ);
        C1741500vJJ c1741500vJJ = this.LJII;
        if (c1741500vJJ != null) {
            c1741500vJJ.LIZIZ("multi_clone_x_emoji_fetch", str, false);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1743230vM6(InterfaceC1743320vMF dataProvider, C1743250vM8 fileFetcher, String secUid) {
        super(dataProvider);
        Intrinsics.checkNotNullParameter(dataProvider, "dataProvider");
        Intrinsics.checkNotNullParameter(fileFetcher, "fileFetcher");
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        this.LIZIZ = fileFetcher;
        this.LIZJ = secUid;
        this.LIZLLL = State.RUNNABLE;
        WeakHandler weakHandler = new WeakHandler(new WeakHandler.IHandler() { // from class: X.0vMQ
            @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
            public final void handleMsg(Message message) {
            }
        });
        QmiHandler.setName2(weakHandler, "MultipleCloneXNetFetcher_<init>_weakHandler");
        this.LJ = weakHandler;
        this.LJFF = -1;
    }
}
