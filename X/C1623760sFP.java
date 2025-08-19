package X;

import com.bytedance.android.live.room.api.messagewindow.process.MsgWindowAdjustSource;
import io.reactivex.disposables.CompositeDisposable;
import java.util.HashMap;

/* renamed from: X.0sFP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1623760sFP implements InterfaceC1623790sFS {
    public final HashMap<MsgWindowAdjustSource, C1623740sFN> LIZ = new HashMap<>();
    public final CompositeDisposable LIZIZ = new CompositeDisposable();

    @Override // X.InterfaceC1623790sFS
    public final HashMap<MsgWindowAdjustSource, C1623740sFN> getConfigs() {
        return this.LIZ;
    }
}
