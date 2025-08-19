package X;

import android.content.Intent;
import android.net.Uri;
import com.bytedance.timon.permission.storage.callback.TimonMediaCallback;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Kx3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C538260Kx3 implements InterfaceC538280Kx5<Pair<? extends Integer, ? extends Intent>> {
    public final /* synthetic */ Uri LIZ;
    public final /* synthetic */ TimonMediaCallback LIZIZ;

    @Override // X.InterfaceC538280Kx5
    public final void invoke(Pair<? extends Integer, ? extends Intent> pair) {
        Pair<? extends Integer, ? extends Intent> pair2 = pair;
        if (pair2.getSecond() != null) {
            Intent second = pair2.getSecond();
            if (second == null) {
                Intrinsics.throwNpe();
            }
            if (!second.filterEquals(new Intent())) {
                this.LIZIZ.LIZ(pair2.getFirst().intValue(), pair2.getSecond(), null);
                return;
            }
        }
        Intent intent = new Intent();
        intent.putExtra("android.intent.extra.STREAM", this.LIZ);
        this.LIZIZ.LIZ(pair2.getFirst().intValue(), intent, null);
    }

    public C538260Kx3(Uri uri, TimonMediaCallback timonMediaCallback) {
        this.LIZ = uri;
        this.LIZIZ = timonMediaCallback;
    }
}
