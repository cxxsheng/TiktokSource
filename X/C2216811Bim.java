package X;

import com.dragon.reader.lib.dispatcher.IReceiver;
import com.dragon.reader.lib.drawlevel.view.AbsReaderLayout;
import com.dragon.reader.lib.model.TaskEndArgs;
import com.dragon.reader.lib.util.ReaderLog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import t.TimonTransmit;

/* renamed from: X.1Bim, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public class C2216811Bim implements IReceiver<TaskEndArgs> {
    public final /* synthetic */ AbsReaderLayout a;

    public C2216811Bim(AbsReaderLayout absReaderLayout) {
        this.a = absReaderLayout;
    }

    @Override // com.dragon.reader.lib.dispatcher.IReceiver
    public final void onReceive(TaskEndArgs taskEndArgs) {
        this.a.readerClient.getRawDataObservable().unregister(this);
        ReaderLog.i("收到TaskEndArgs消息，延迟200ms启动自动阅读", new Object[0]);
        TimonTransmit.android_view_View_postDelayed(this.a, new Runnable() { // from class: X.1Bin
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ReaderLog.i("延迟200ms启动自动阅读", new Object[0]);
                this.a.a.framePager.startAutoPage();
            }
        }, 200L);
    }
}
