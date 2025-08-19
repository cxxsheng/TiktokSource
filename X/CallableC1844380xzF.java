package X;

import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import java.util.concurrent.Callable;
import kotlin.Unit;

/* renamed from: X.0xzF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class CallableC1844380xzF<V> implements Callable {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;

    public CallableC1844380xzF(boolean z, String str, String str2) {
        this.a = z;
        this.b = str;
        this.c = str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.0y7D] */
    /* JADX WARN: Type inference failed for: r5v1, types: [int] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4 */
    @Override // java.util.concurrent.Callable
    public final Object call() {
        ?? LJFF;
        String str;
        if (this.a) {
            if (IMInternalProxy.get().getContactService().LJJIII("IncentiveChatMobHelper-inviteChatPanelShowEvent") > 0) {
                LJFF = 1;
            } else {
                LJFF = 0;
            }
        } else {
            LJFF = C1855070yGU.LIZIZ.LJII().LJFF();
        }
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        InterfaceC1866720yZH mobEvent = platformAbility.getMobEvent();
        ?? LJI = platformAbility.getMobEvent().LJI();
        String str2 = this.b;
        String str3 = this.c;
        if (IMExtensionsKt.isNonNullOrEmpty(str2)) {
            LJI.LJJIFFI("enter_from_first", str2);
        }
        if (IMExtensionsKt.isNonNullOrEmpty(str3)) {
            LJI.LJJIFFI("enter_from_second", str3);
        }
        if (this.a) {
            str = "private";
        } else {
            str = "group";
        }
        LJI.LJJIFFI("invite_type", str);
        LJI.LJIL(LJFF, "have_friends");
        mobEvent.onEventV3("invite_friends_panel_show", LJI.builder());
        return Unit.INSTANCE;
    }
}
