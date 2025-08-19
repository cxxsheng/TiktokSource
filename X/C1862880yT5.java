package X;

import X.C1747030vSE;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yT5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1862880yT5 implements Function0<Unit> {
    public final /* synthetic */ C1862820ySz a;
    public final /* synthetic */ String b;
    public final /* synthetic */ Message c;
    public final /* synthetic */ BaseContent d;
    public final /* synthetic */ InterfaceC1862950yTC e;

    @Override // kotlin.jvm.functions.Function0
    public final Unit invoke() {
        C1862820ySz c1862820ySz = this.a;
        if (c1862820ySz.LIZ <= 0) {
            c1862820ySz.LIZ = 1;
            GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
            String str = this.b;
            Intrinsics.checkNotNull(str);
            long sender = this.c.getSender();
            this.c.getSecSender();
            final String str2 = this.b;
            final BaseContent baseContent = this.d;
            final Message message = this.c;
            final C1862820ySz c1862820ySz2 = this.a;
            final InterfaceC1862950yTC interfaceC1862950yTC = this.e;
            GroupMemberManager.LJIIIIZZ(sender, new Function1<IMMember, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.hint.group.GroupDefaultHintGenerator$wrapContentMsgHint$callback$1$invoke$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(IMMember iMMember) {
                    if (iMMember != null) {
                        c1862820ySz2.LIZIZ = C1747030vSE.LJI(str2, baseContent, message, this, true, false);
                        interfaceC1862950yTC.refresh();
                    }
                    return Unit.INSTANCE;
                }
            }, str, "GroupDefaultHintGenerator-wrapGroupContentMsgHint");
        }
        return Unit.INSTANCE;
    }

    public C1862880yT5(C1862820ySz c1862820ySz, String str, Message message, BaseContent baseContent, InterfaceC1862950yTC interfaceC1862950yTC) {
        this.a = c1862820ySz;
        this.b = str;
        this.c = message;
        this.d = baseContent;
        this.e = interfaceC1862950yTC;
    }
}
