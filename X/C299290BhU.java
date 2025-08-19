package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.revenue.guestlink.ui.GiftMarqueeContainer;
import com.bytedance.android.livesdk.message.model.GiftMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BhU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C299290BhU implements InterfaceC299020Bh3 {
    public final InterfaceC299320BhX LIZ;
    public final C0C8C LIZIZ;
    public IMessageManager LIZJ;
    public final List<GiftMessage> LIZLLL;
    public final Lazy LJ;

    @Override // X.InterfaceC299020Bh3
    public final void reset() {
        ALogger.i("GiftMarqueeViewController", "reset");
        ((ArrayList) this.LIZLLL).clear();
        this.LIZ.clear();
    }

    public final void LIZIZ() {
        IMessageManager value;
        InterfaceC1702406ep<IMessageManager> interfaceC1702406epLJIIL;
        C0CIP c0cipLIZIZ = C309360Bxj.LIZIZ();
        if (c0cipLIZIZ != null && (interfaceC1702406epLJIIL = c0cipLIZIZ.LJIIL()) != null) {
            value = interfaceC1702406epLJIIL.getValue();
        } else {
            value = null;
        }
        this.LIZJ = value;
        if (value != null) {
            value.addMessageListener(MessageType.GIFT.getIntType(), (OnMessageListener) this.LJ.getValue());
        }
    }

    @Override // X.InterfaceC299020Bh3
    public final void onDetach() {
        IMessageManager iMessageManager = this.LIZJ;
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener((OnMessageListener) this.LJ.getValue());
        }
        ((ArrayList) this.LIZLLL).clear();
        this.LIZ.LIZ();
        this.LIZ.clear();
    }

    public static String LIZ(GiftMessage giftMessage) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(giftMessage.getGiftId());
        sb.append('-');
        sb.append(giftMessage.getGroupId());
        sb.append('-');
        sb.append(giftMessage.getGroupCount());
        String strRelease = StringBuilderCache.release(sb);
        IBaseUser fromUser = giftMessage.getFromUser();
        if (fromUser != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append('_');
            sb2.append(fromUser.getWebcastId());
            strRelease = StringBuilderCache.release(sb2);
        }
        IBaseUser toUser = giftMessage.getToUser();
        if (toUser != null) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(strRelease);
            sb3.append('_');
            sb3.append(toUser.getWebcastId());
            return StringBuilderCache.release(sb3);
        }
        return strRelease;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0BhV] */
    public C299290BhU(GiftMarqueeContainer giftMarqueeContainer, C0C8C outerScopeProvider) {
        Intrinsics.checkNotNullParameter(giftMarqueeContainer, "giftMarqueeContainer");
        Intrinsics.checkNotNullParameter(outerScopeProvider, "outerScopeProvider");
        this.LIZ = giftMarqueeContainer;
        this.LIZIZ = outerScopeProvider;
        giftMarqueeContainer.LJFF(new InterfaceC299260BhR() { // from class: X.0BhV
            @Override // X.InterfaceC299260BhR
            public final void LIZ() {
                ALogger.d("GiftMarqueeViewController", "onMarqueeCompleted");
                if (!this.LIZ.LIZLLL.isEmpty()) {
                    GiftMessage giftMessage = (GiftMessage) CollectionsKt___CollectionsKt.first((List) this.LIZ.LIZLLL);
                    ((ArrayList) this.LIZ.LIZLLL).remove(giftMessage);
                    this.LIZ.LIZ.LIZIZ(giftMessage);
                }
            }
        });
        this.LIZLLL = new ArrayList();
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 114));
    }
}
