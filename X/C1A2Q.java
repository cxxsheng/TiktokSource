package X;

import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.core.util.Preconditions;
import androidx.emoji2.text.EmojiCompat;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.Arrays;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* renamed from: X.1A2Q, reason: invalid class name */
/* loaded from: classes41.dex */
public final class C1A2Q {
    public C0EV9<Boolean> LIZ;

    public C1A2Q() {
        C0EV9<Boolean> c0ev9LIZ;
        if (EmojiCompat.LJIIJ != null) {
            c0ev9LIZ = LIZ();
        } else {
            c0ev9LIZ = null;
        }
        this.LIZ = c0ev9LIZ;
    }

    public final C0EV9<Boolean> LIZ() {
        EmojiCompat emojiCompatLIZ = EmojiCompat.LIZ();
        if (emojiCompatLIZ.LIZIZ() == 1) {
            return new C1A2T(true);
        }
        Boolean bool = Boolean.FALSE;
        C388910F6o.LJIILIIL();
        final ParcelableSnapshotMutableState parcelableSnapshotMutableStateLJ = C388910F6o.LJ(bool, C385960Exz.LIZ);
        C1A2N c1a2n = new C1A2N() { // from class: X.1A2R
            @Override // X.C1A2N
            public final void LIZ() {
                this.LIZ = C1A2U.LIZ;
            }

            @Override // X.C1A2N
            public final void LIZIZ() {
                parcelableSnapshotMutableStateLJ.setValue(Boolean.TRUE);
                this.LIZ = new C1A2T(true);
            }
        };
        Preconditions.checkNotNull(c1a2n, "initCallback cannot be null");
        ((ReentrantReadWriteLock) emojiCompatLIZ.LIZ).writeLock().lock();
        try {
            if (emojiCompatLIZ.LIZJ != 1 && emojiCompatLIZ.LIZJ != 2) {
                emojiCompatLIZ.LIZIZ.add(c1a2n);
            } else {
                TransmitHandler transmitHandler = emojiCompatLIZ.LIZLLL;
                int i = emojiCompatLIZ.LIZJ;
                Preconditions.checkNotNull(c1a2n, "initCallback cannot be null");
                transmitHandler.post(new C1A2K(Arrays.asList(c1a2n), i, null));
            }
            return parcelableSnapshotMutableStateLJ;
        } finally {
            ((ReentrantReadWriteLock) emojiCompatLIZ.LIZ).writeLock().unlock();
        }
    }
}
