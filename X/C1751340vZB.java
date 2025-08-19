package X;

import com.ss.android.ugc.aweme.im.sdk.chat.input.audio.AudioTextStatus;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.0vZB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public class C1751340vZB implements InterfaceC1751580vZZ {
    public final /* synthetic */ C1751100vYn LIZ;

    public C1751340vZB(C1751100vYn c1751100vYn) {
        this.LIZ = c1751100vYn;
    }

    public final boolean LIZ(AudioTextStatus audioTextStatus, String str) {
        CopyOnWriteArrayList<InterfaceC1751380vZF> copyOnWriteArrayList = this.LIZ.LJ;
        boolean z = false;
        if (copyOnWriteArrayList != null) {
            Iterator<InterfaceC1751380vZF> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                if (it.next().LIZLLL(audioTextStatus, str)) {
                    z = true;
                }
            }
        }
        return z;
    }
}
