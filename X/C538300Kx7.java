package X;

import android.app.Activity;
import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.timon.permission.storage.callback.TimonMediaCallback;
import com.bytedance.timon.permission.storage.constant.MediaPickType;
import com.bytedance.timon.permission.storage.constant.ResultCode;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Kx7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C538300Kx7 {
    public final Activity LIZ;
    public final MediaPickType LIZIZ;
    public final boolean LIZJ;
    public final Intent LIZLLL;
    public final TimonMediaCallback<Intent> LJ;

    public final void LIZ() {
        boolean z;
        TimonMediaCallback<Intent> timonMediaCallback;
        if (this.LIZ != null && this.LJ != null) {
            z = true;
        } else {
            z = false;
        }
        if (!z && (timonMediaCallback = this.LJ) != null) {
            timonMediaCallback.LIZ(ResultCode.ArgumentError.getValue(), null, null);
        }
        if (this.LIZLLL != null) {
            Activity activity = this.LIZ;
            if (activity == null) {
                Intrinsics.throwNpe();
            }
            Intent intent = this.LIZLLL;
            TimonMediaCallback<Intent> timonMediaCallback2 = this.LJ;
            if (timonMediaCallback2 == null) {
                Intrinsics.throwNpe();
            }
            if (activity instanceof FragmentActivity) {
                C538480KxP.LIZ((FragmentActivity) activity, intent, new C538260Kx3(null, timonMediaCallback2));
                return;
            } else {
                timonMediaCallback2.LIZ(ResultCode.ArgumentError.getValue(), null, "context 不是一个 FragmentActivity");
                return;
            }
        }
        Activity activity2 = this.LIZ;
        if (activity2 == null) {
            Intrinsics.throwNpe();
        }
        MediaPickType mediaPickType = this.LIZIZ;
        boolean z2 = this.LIZJ;
        final TimonMediaCallback<Intent> timonMediaCallback3 = this.LJ;
        if (timonMediaCallback3 == null) {
            Intrinsics.throwNpe();
        }
        Intent intent2 = new Intent("android.intent.action.OPEN_DOCUMENT");
        intent2.addCategory("android.intent.category.OPENABLE");
        intent2.setType(mediaPickType.getValue());
        if (Intrinsics.areEqual(mediaPickType.getValue(), "image/* video/*")) {
            intent2.putExtra("android.intent.extra.MIME_TYPES", new String[]{"image/*", "video/*"});
        }
        if (z2) {
            intent2.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
        }
        if (activity2 instanceof FragmentActivity) {
            C538480KxP.LIZ((FragmentActivity) activity2, intent2, new InterfaceC538280Kx5<Pair<? extends Integer, ? extends Intent>>() { // from class: X.0Kx4
                @Override // X.InterfaceC538280Kx5
                public final void invoke(Pair<? extends Integer, ? extends Intent> pair) {
                    Pair<? extends Integer, ? extends Intent> pair2 = pair;
                    timonMediaCallback3.LIZ(pair2.getFirst().intValue(), pair2.getSecond(), null);
                }
            });
        } else {
            timonMediaCallback3.LIZ(ResultCode.ArgumentError.getValue(), null, "context 不是一个 FragmentActivity");
        }
    }

    public C538300Kx7(C538310Kx8 c538310Kx8) {
        this.LIZ = c538310Kx8.LIZ;
        this.LIZIZ = c538310Kx8.LIZIZ;
        this.LIZJ = c538310Kx8.LIZJ;
        this.LIZLLL = c538310Kx8.LIZLLL;
        this.LJ = c538310Kx8.LJ;
    }
}
