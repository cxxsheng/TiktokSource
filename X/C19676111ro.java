package X;

import android.os.Bundle;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.im.IMMessage;
import com.bytedance.android.gamecp.host_api.im.IMMessageListener;
import com.bytedance.android.gamecp.host_api.im.IMMessageListenerKt;
import com.bytedance.android.gamecp.host_api.im.LiveImType;
import com.bytedance.android.gamecp.host_api.service.depend.ILiveImService;
import com.bytedance.ies.sve_core.Store;
import com.bytedance.ies.sve_core.WidgetEffect;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.11ro, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19676111ro extends WidgetEffect implements C12BW, IMMessageListener {
    public final /* synthetic */ C0X5B d;
    public final long e;
    public final ArrayList<String> f;

    @Override // X.InterfaceC19675411rh
    public final void LIZ(InterfaceC19618211iT action) {
        Intrinsics.checkNotNullParameter(action, "action");
    }

    @Override // X.C12BW
    public final void autoDispose(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "<this>");
        this.d.autoDispose(disposable);
    }

    @Override // com.bytedance.ies.sve_core.WidgetEffect
    public final void LIZIZ() {
        if (this.e != 0) {
            Iterator<String> it = this.f.iterator();
            while (it.hasNext()) {
                String next = it.next();
                ILiveImService imService = HostProxy.getHostService().getLiveService().getImService();
                if (imService != null) {
                    imService.addMessageListener(this.e, next, this);
                }
            }
        }
    }

    @Override // com.bytedance.ies.sve_core.WidgetEffect
    public final void LIZJ() {
        ILiveImService imService;
        if (this.e != 0 && (imService = HostProxy.getHostService().getLiveService().getImService()) != null) {
            imService.removeMessageListener(this.e, this);
        }
        this.d.LIZ();
    }

    @Override // com.bytedance.android.gamecp.host_api.im.IMMessageListener
    public final void onMessage(LiveImType liveImType, IMMessage iMMessage) {
        IMMessageListener.DefaultImpls.onMessage(this, liveImType, iMMessage);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19676111ro(Store store, Bundle bundle) {
        long jLongValue;
        Long longOrNull;
        super(store);
        Intrinsics.checkNotNullParameter(store, "store");
        this.d = new C0X5B();
        String str = C19622211j7.LIZ(bundle, true).LJ;
        if (str != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str)) != null) {
            jLongValue = longOrNull.longValue();
        } else {
            jLongValue = 0;
        }
        this.e = jLongValue;
        this.f = CollectionsKt__CollectionsKt.arrayListOf(LiveImType.TEAM_PLAY_INTERACTIVE_BAR_MESSAGE.getWsMethod());
    }

    @Override // com.bytedance.android.gamecp.host_api.im.IMMessageListener
    public final void onMessage(String type, String msg) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onMessage ->>> type = ");
        sb.append(type);
        C19613611hj.LIZIZ("GameDetailIMDispatchEffect", StringBuilderCache.release(sb));
        if (Intrinsics.areEqual(type, LiveImType.TEAM_PLAY_INTERACTIVE_BAR_MESSAGE.getWsMethod())) {
            C19613611hj.LIZIZ("GameDetailIMDispatchEffect", "on receive message.");
            LIZLLL(C19637711lc.LIZ);
            LIZLLL(C19676211rp.LIZ);
            return;
        }
        IMMessageListenerKt.decode(this, type, msg);
    }
}
