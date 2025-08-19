package X;

import com.bytedance.android.livesdk.message.model.BackupSeiModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aNF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C936700aNF {
    public final InterfaceC936730aNI LIZ;
    public final C315230CHe LIZIZ;
    public final List<BackupSeiModel> LIZJ;
    public long LIZLLL;

    public C936700aNF(InterfaceC936730aNI callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = callback;
        this.LIZIZ = C0C3B.LIZ.getValue();
        this.LIZJ = new ArrayList();
    }
}
