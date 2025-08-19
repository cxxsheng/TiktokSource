package X;

import com.bytedance.android.live.base.model.message.IBaseLiveMessage;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.livesdk.interactivity.api.PublicScreenContext;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.listener.ShowArea;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.plugin.FeaturePluginType;
import com.bytedance.android.livesdk.interactivity.publicscreen.panel.ChatLikeLinkedHashMap;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.disposables.CompositeDisposable;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.ALambdaS505S0200000_32;
import kotlin.jvm.internal.ALambdaS969S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rJv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1588120rJv implements C0UVR, OnMessageListener, InterfaceC1588520rKZ {
    public final PublicScreenContext a;
    public final DataCenter b;
    public final FeaturePluginType c;
    public IMessageManager d;
    public CompositeDisposable e;
    public final ChatLikeLinkedHashMap f;

    @Override // X.InterfaceC1588520rKZ
    public final void LIZIZ() {
    }

    @Override // X.InterfaceC1588520rKZ
    public final void LIZLLL() {
    }

    @Override // X.C0UVR
    public final void onLoad() {
    }

    @Override // X.C0UVR
    public final void onUnload() {
    }

    @Override // X.C0UVR
    public final FeaturePluginType getType() {
        return this.c;
    }

    @Override // X.C0UVR
    public final void onDestroy() {
        IMessageManager iMessageManager = this.d;
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(this);
        }
        this.a.tb0(this);
        CompositeDisposable compositeDisposable = this.e;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
        this.e = null;
    }

    @Override // X.C0UVR
    public final void onInit() {
        IMessageManager iMessageManager = (IMessageManager) this.b.get("data_message_manager");
        this.d = iMessageManager;
        if (iMessageManager != null) {
            iMessageManager.addMessageListener(MessageType.CHAT_LIKE.getIntType(), this);
        }
        IMessageManager iMessageManager2 = this.d;
        if (iMessageManager2 != null) {
            iMessageManager2.addMessageListener(MessageType.REALTIME_CHAT_LIKE.getIntType(), this);
        }
        this.a.zh0(this);
        this.e = new CompositeDisposable();
    }

    @Override // X.InterfaceC1588520rKZ
    public final void LJI(IBaseLiveMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
    }

    @Override // X.InterfaceC1588520rKZ
    public final void LJIIL(AbstractC1587520rIx<?> message) {
        Intrinsics.checkNotNullParameter(message, "message");
    }

    @Override // X.InterfaceC1588520rKZ
    public final void LJFF(AbstractC1587520rIx<?> abstractC1587520rIx) {
        long j;
        if ((abstractC1587520rIx instanceof InterfaceC1588040rJn) && this.f.containsKey((Object) Long.valueOf(abstractC1587520rIx.LJIILLIIL()))) {
            C2582509xU c2582509xULJIILIIL = abstractC1587520rIx.LJIILIIL();
            long j2 = 0;
            if (c2582509xULJIILIIL != null) {
                j = c2582509xULJIILIIL.f;
            } else {
                j = 0;
            }
            C2582509xU c2582509xU = (C2582509xU) this.f.get((Object) Long.valueOf(abstractC1587520rIx.LJIILLIIL()));
            if (c2582509xU != null) {
                j2 = c2582509xU.f;
            }
            if (j < j2) {
                abstractC1587520rIx.LJJIIZI = null;
            }
        }
    }

    @Override // X.InterfaceC1588520rKZ
    public final void LJIIJ(AbstractC1587520rIx<?> abstractC1587520rIx) {
        C2582509xU c2582509xU;
        InterfaceC1588040rJn interfaceC1588040rJn;
        Object obj = null;
        if (abstractC1587520rIx != null) {
            obj = abstractC1587520rIx.LIZIZ;
        }
        if ((obj instanceof InterfaceC1588040rJn) && (c2582509xU = (C2582509xU) this.f.get((Object) Long.valueOf(abstractC1587520rIx.LJIILLIIL()))) != null) {
            T t2 = abstractC1587520rIx.LIZIZ;
            if ((t2 instanceof InterfaceC1588040rJn) && (interfaceC1588040rJn = (InterfaceC1588040rJn) t2) != null) {
                interfaceC1588040rJn.setStatusInfo(c2582509xU);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        Map<Long, C2598009zz> map;
        InterfaceC1588610rKi value;
        Object obj;
        PropertyOwner propertyOwnerLIZIZ = null;
        if (iMessage instanceof C2597609zv) {
            C2597609zv c2597609zv = (C2597609zv) iMessage;
            if (c2597609zv.a != null && (!r0.isEmpty())) {
                IMessageManager iMessageManager = this.d;
                if (iMessageManager != null) {
                    iMessageManager.removeMessageListener(MessageType.CHAT_LIKE.getIntType(), this);
                }
                map = c2597609zv.a;
            } else {
                return;
            }
        } else if (iMessage instanceof C2597809zx) {
            map = ((C2597809zx) iMessage).a;
        } else {
            return;
        }
        if (map != null) {
            InterfaceC1587000rI7 interfaceC1587000rI7LIZ = C1578090r3k.LIZ();
            if (interfaceC1587000rI7LIZ != null) {
                propertyOwnerLIZIZ = interfaceC1587000rI7LIZ.LIZIZ();
            }
            for (Map.Entry<Long, C2598009zz> entry : map.entrySet()) {
                Long key = entry.getKey();
                Intrinsics.checkNotNullExpressionValue(key, "<get-key>(...)");
                long jLongValue = key.longValue();
                C2598009zz value2 = entry.getValue();
                if (value2 != null) {
                    this.f.putLikeCount(jLongValue, value2);
                }
                if (propertyOwnerLIZIZ != null && Long.valueOf(((C2582509xU) propertyOwnerLIZIZ.c).b).equals(entry.getKey()) && (obj = this.f.get((Object) entry.getKey())) != null) {
                    propertyOwnerLIZIZ.LIZJ(obj);
                }
            }
            Set<Long> setKeySet = map.keySet();
            if (!setKeySet.isEmpty() && (value = this.a.Pz0().getValue()) != null) {
                value.LIZJ(new ALambdaS505S0200000_32((Set) setKeySet, (Set<Long>) this, (C1588120rJv) 220), new ALambdaS969S0100000_32(this, 89));
            }
        }
    }

    @Override // X.InterfaceC1588520rKZ
    public final void LJ(AbstractC1587520rIx<?> message, ShowArea showArea) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(showArea, "showArea");
    }

    public C1588120rJv(DataCenter dc, PublicScreenContext publicScreenContext) {
        Intrinsics.checkNotNullParameter(publicScreenContext, "publicScreenContext");
        Intrinsics.checkNotNullParameter(dc, "dc");
        this.a = publicScreenContext;
        this.b = dc;
        this.c = FeaturePluginType.ChatLike;
        this.f = publicScreenContext.bl1().getValue();
    }
}
