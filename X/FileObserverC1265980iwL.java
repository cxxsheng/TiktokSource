package X;

import android.os.FileObserver;
import java.io.File;

/* renamed from: X.0iwL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class FileObserverC1265980iwL extends FileObserver {
    public final File LIZ;
    public final /* synthetic */ RunnableC1265310ivG LIZIZ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileObserverC1265980iwL(RunnableC1265310ivG runnableC1265310ivG, File file) {
        super(file.getAbsolutePath(), 264);
        this.LIZIZ = runnableC1265310ivG;
        this.LIZ = file;
    }

    @Override // android.os.FileObserver
    public void onEvent(int i, String str) {
        if ((i & 8) != 0) {
            this.LIZIZ.LJII();
        }
    }
}
