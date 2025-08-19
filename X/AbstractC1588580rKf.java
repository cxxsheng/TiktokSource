package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomRecyclableWidget;
import com.bytedance.android.livesdk.interactivity.api.PublicScreenContext;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.utils.TextMessageTracer;
import com.bytedance.android.livesdk.interactivity.publicscreen.repository.BaseMessageRepoManager;
import com.bytedance.android.livesdk.interactivity.publicscreen.repository.IPSMessageRepoManager;
import com.bytedance.android.livesdk.interactivity.publicscreen.repository.NormalMessageRepoManager;
import com.bytedance.android.livesdk.interactivity.publicscreen.strategy.updater.DynamicSpeedMessageUpdaterV2;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rKf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public abstract class AbstractC1588580rKf extends MiddlewareRoomRecyclableWidget {
    public PublicScreenContext a;
    public C1589640rMN b;
    public C1589640rMN c;
    public IPSMessageRepoManager d;
    public BaseMessageRepoManager e;

    @Override // com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public void onUnload() {
        TextMessageTracer textMessageTracer = TextMessageTracer.LIZ;
        TextMessageTracer.LJJIFFI("base widget onUnload");
        this.a = null;
        this.b = null;
        this.d = null;
    }

    public final C1589580rMH Ig() {
        BaseMessageRepoManager normalMessageRepoManager;
        PublicScreenContext publicScreenContext = this.a;
        IPSMessageRepoManager iPSMessageRepoManager = this.d;
        IPSMessageRepoManager iPSMessageRepoManager2 = iPSMessageRepoManager;
        if (iPSMessageRepoManager == null) {
            TextMessageTracer textMessageTracer = TextMessageTracer.LIZ;
            TextMessageTracer.LJJIFFI("use default RepoManager");
            BaseMessageRepoManager baseMessageRepoManager = this.e;
            iPSMessageRepoManager2 = baseMessageRepoManager;
            if (baseMessageRepoManager == null) {
                if (this.dataCenter != null) {
                    DataCenter dataCenter = this.dataCenter;
                    Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
                    normalMessageRepoManager = new NormalMessageRepoManager(dataCenter, Jg());
                } else {
                    normalMessageRepoManager = new BaseMessageRepoManager() { // from class: X.0rKg
                    };
                }
                this.e = normalMessageRepoManager;
                iPSMessageRepoManager2 = normalMessageRepoManager;
            }
        }
        DynamicSpeedMessageUpdaterV2 messageUpdater = Jg().LJIJJ;
        Intrinsics.checkNotNullExpressionValue(messageUpdater, "messageUpdater");
        AbstractC1590110rN8 messageWaitBuffer = Jg().LJIJJLI;
        Intrinsics.checkNotNullExpressionValue(messageWaitBuffer, "messageWaitBuffer");
        C1589640rMN config = Jg();
        Intrinsics.checkNotNullParameter(config, "config");
        if (publicScreenContext != null) {
            return new C1588510rKY(publicScreenContext, iPSMessageRepoManager2, messageUpdater, messageWaitBuffer, config);
        }
        return new C1589580rMH(iPSMessageRepoManager2, messageUpdater, messageWaitBuffer, config);
    }

    public final C1589640rMN Jg() {
        C1589640rMN c1589640rMNLIZIZ = this.b;
        if (c1589640rMNLIZIZ == null) {
            TextMessageTracer textMessageTracer = TextMessageTracer.LIZ;
            TextMessageTracer.LJJIFFI("use default TextMessageConfig");
            c1589640rMNLIZIZ = this.c;
            if (c1589640rMNLIZIZ == null) {
                DataCenter dataCenter = this.dataCenter;
                if (dataCenter != null) {
                    Object obj = dataCenter.get("data_is_anchor", (String) Boolean.FALSE);
                    Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                    c1589640rMNLIZIZ = C1589600rMJ.LIZIZ((IRoom) this.dataCenter.get("data_room"), ((Boolean) obj).booleanValue());
                } else {
                    c1589640rMNLIZIZ = C1589600rMJ.LIZIZ(null, false);
                }
                Intrinsics.checkNotNull(c1589640rMNLIZIZ);
                this.c = c1589640rMNLIZIZ;
            }
        }
        return c1589640rMNLIZIZ;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002b A[PHI: r6
      0x002b: PHI (r6v4 X.0rPs) = (r6v1 X.0rPs), (r6v5 X.0rPs) binds: [B:11:0x0029, B:7:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0108  */
    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onLoad(java.lang.Object[] r8) {
        /*
            Method dump skipped, instructions count: 319
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC1588580rKf.onLoad(java.lang.Object[]):void");
    }
}
