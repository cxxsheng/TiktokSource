package X;

import android.os.FileObserver;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0iwC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class FileObserverC1265890iwC extends FileObserver {
    public final /* synthetic */ C1265320ivH LIZ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileObserverC1265890iwC(C1265320ivH c1265320ivH, String str) {
        super(str, 1032);
        this.LIZ = c1265320ivH;
    }

    @Override // android.os.FileObserver
    public void onEvent(int i, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("disaster: FileObserver event=");
        sb.append(i);
        StringBuilderCache.release(sb);
        if ((i & 8) != 0 || (i & 1024) != 0) {
            if (this.LIZ.LIZLLL) {
                this.LIZ.LIZLLL = false;
            } else {
                HandlerThreadC1252510iac.postDelayed(new Runnable() { // from class: X.0ix5
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.LIZ.LJIIZILJ();
                    }
                }, 100L);
            }
        }
    }
}
