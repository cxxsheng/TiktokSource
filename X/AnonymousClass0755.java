package X;

import android.content.Context;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.wrsc.WRDSManager;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0755, reason: invalid class name */
/* loaded from: classes34.dex */
public final class AnonymousClass0755 implements AnonymousClass0756, C07VH {
    public final AnonymousClass0756 a;

    @Override // X.AnonymousClass0756
    public final WRDSManager LIZ(long j) {
        return this.a.LIZ(j);
    }

    @Override // X.AnonymousClass0756
    public final IMessageManager LIZIZ(Context context, long j, String roomTag, WRDSManager wrdsManager, String anchorId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(roomTag, "roomTag");
        Intrinsics.checkNotNullParameter(wrdsManager, "wrdsManager");
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        return this.a.LIZIZ(context, j, roomTag, wrdsManager, anchorId);
    }

    @Override // X.AnonymousClass0756
    public final C07SE LIZJ() {
        return this.a.LIZJ();
    }

    @Override // X.AnonymousClass0756
    public final AnonymousClass0757 LIZLLL() {
        return this.a.LIZLLL();
    }

    @Override // X.AnonymousClass0756
    public final void LJFF(IMessageManager messageManager, String cursor) {
        Intrinsics.checkNotNullParameter(messageManager, "messageManager");
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        this.a.LJFF(messageManager, cursor);
    }

    @Override // X.AnonymousClass0756
    public final void LJII() {
        this.a.LJII();
    }

    @Override // X.AnonymousClass0756
    public final void LJIIIIZZ(IMessageManager messageManager) {
        Intrinsics.checkNotNullParameter(messageManager, "messageManager");
        this.a.LJIIIIZZ(messageManager);
    }

    @Override // X.AnonymousClass0756
    public final void LJIIIZ(IMessageManager messageManager, Map<String, String> customParams) {
        Intrinsics.checkNotNullParameter(messageManager, "messageManager");
        Intrinsics.checkNotNullParameter(customParams, "customParams");
        this.a.LJIIIZ(messageManager, customParams);
    }

    @Override // X.AnonymousClass0756
    public final void LJIIJ() {
        this.a.LJIIJ();
    }

    @Override // X.AnonymousClass0756
    public final IMessageManager LJIIJJI(DataCenter dataCenter) {
        return this.a.LJIIJJI(dataCenter);
    }

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.AnonymousClass0756
    public final IMessageManager provideSeekMessageManager(Context context, DataCenter dataCenter, boolean z, long j, long j2, int i, long j3) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.a.provideSeekMessageManager(context, dataCenter, false, j, j2, 4, j3);
    }

    public AnonymousClass0755(AnonymousClass0756 hostMessage) {
        Intrinsics.checkNotNullParameter(hostMessage, "hostMessage");
        this.a = hostMessage;
    }
}
