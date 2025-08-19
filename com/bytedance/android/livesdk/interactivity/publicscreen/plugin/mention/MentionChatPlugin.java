package com.bytedance.android.livesdk.interactivity.publicscreen.plugin.mention;

import X.AbstractC1587520rIx;
import X.AbstractC1588240rK7;
import X.C1577820r3J;
import X.C1588350rKI;
import X.InterfaceC1585630rFu;
import X.InterfaceC1588250rK8;
import X.InterfaceC1588360rKJ;
import X.InterfaceC1588530rKa;
import X.InterfaceC1588880rL9;
import X.InterfaceC1702406ep;
import com.bytedance.android.livesdk.interactivity.api.PublicScreenContext;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.PublicScreenConfig$InterceptorType;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class MentionChatPlugin extends AbstractC1588240rK7 {
    public final DataCenter b;
    public InterfaceC1588360rKJ c;
    public final Lazy d;
    public InterfaceC1588880rL9 e;
    public final boolean f;
    public final C1588350rKI g;

    @Override // X.AbstractC1588240rK7
    public final void LJIILLIIL() {
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.0rKI] */
    public MentionChatPlugin(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.b = dataCenter;
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(18));
        Boolean bool = Boolean.FALSE;
        Object obj = dataCenter.get("data_is_anchor", (String) null);
        Boolean bool2 = (Boolean) (obj instanceof Boolean ? obj : null);
        this.f = (bool2 != null ? bool2 : bool).booleanValue();
        this.g = new InterfaceC1588530rKa() { // from class: X.0rKI
            @Override // X.InterfaceC1588530rKa
            public final void LIZJ(AbstractC1588420rKP model) {
                Intrinsics.checkNotNullParameter(model, "model");
            }

            @Override // X.InterfaceC1588530rKa
            public final void LIZLLL(AbstractC1588420rKP model) {
                Intrinsics.checkNotNullParameter(model, "model");
            }

            {
                PublicScreenConfig$InterceptorType publicScreenConfig$InterceptorType = PublicScreenConfig$InterceptorType.MentionChat;
            }

            @Override // X.InterfaceC1588530rKa
            public final boolean LIZIZ(AbstractC1587520rIx<?> abstractC1587520rIx) {
                return this.LIZ.LJIIZILJ(abstractC1587520rIx);
            }

            /* JADX WARN: Removed duplicated region for block: B:25:0x0061  */
            /* JADX WARN: Removed duplicated region for block: B:36:0x0081  */
            /* JADX WARN: Removed duplicated region for block: B:39:0x00ab  */
            @Override // X.InterfaceC1588530rKa
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean LIZ(final X.AbstractC1587520rIx<?> r10, com.bytedance.android.livesdk.interactivity.api.publicscreen.listener.ShowArea r11) {
                /*
                    r9 = this;
                    java.lang.String r0 = "showArea"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
                    com.bytedance.android.livesdk.interactivity.publicscreen.plugin.mention.MentionChatPlugin r0 = r9.LIZ
                    X.0rKJ r2 = r0.c
                    r8 = 0
                    if (r2 != 0) goto Ld
                    return r8
                Ld:
                    com.bytedance.android.livesdk.interactivity.api.publicscreen.listener.ShowArea r0 = com.bytedance.android.livesdk.interactivity.api.publicscreen.listener.ShowArea.Fold
                    if (r11 == r0) goto Lc7
                    boolean r0 = X.C1577820r3J.LIZIZ(r10)
                    if (r0 == 0) goto Lc7
                    com.bytedance.android.livesdk.interactivity.publicscreen.plugin.mention.MentionChatPlugin r0 = r9.LIZ
                    boolean r0 = r0.LJIIZILJ(r10)
                    r3 = 1
                    if (r0 == 0) goto L21
                    return r3
                L21:
                    kotlin.Lazy r0 = com.bytedance.android.livesdk.interactivity.api.publicscreen.utils.PublicScreenABHelper.LIZ
                    com.bytedance.android.livesdk.interactivity.publicscreen.plugin.mention.MentionChatPlugin r0 = r9.LIZ
                    boolean r0 = r0.f
                    if (r0 == 0) goto Lbb
                    kotlin.Lazy r0 = com.bytedance.android.livesdk.interactivity.api.publicscreen.utils.PublicScreenABHelper.LJJJ
                    java.lang.Object r1 = r0.getValue()
                    java.lang.Integer r1 = (java.lang.Integer) r1
                    java.lang.String r0 = "<get-anchorMentionChatShowStyle>(...)"
                L33:
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                    int r0 = r1.intValue()
                    r5 = 2
                    if (r0 == r3) goto Lae
                    if (r0 != r5) goto Lb9
                    com.bytedance.android.livesdk.interactivity.publicscreen.plugin.mention.MentionChatPlugin r0 = r9.LIZ
                    X.0rL9 r1 = r0.e
                    if (r1 == 0) goto Lb9
                    X.0rKx r0 = new X.0rKx
                    r0.<init>(r10, r1)
                    boolean r7 = r2.LIZ(r0)
                L4e:
                    com.bytedance.android.livesdk.interactivity.publicscreen.plugin.mention.MentionChatPlugin r0 = r9.LIZ
                    r0.getClass()
                    com.bytedance.android.live.base.model.user.IBaseUser r0 = r10.LJJIFFI()
                    java.lang.String r6 = ""
                    if (r0 == 0) goto L61
                    java.lang.String r2 = r0.getIdString()
                    if (r2 != 0) goto L62
                L61:
                    r2 = r6
                L62:
                    java.lang.Class<com.bytedance.android.live.user.IMiddlewareUserService> r0 = com.bytedance.android.live.user.IMiddlewareUserService.class
                    com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
                    com.bytedance.android.live.user.IMiddlewareUserService r0 = (com.bytedance.android.live.user.IMiddlewareUserService) r0
                    if (r0 == 0) goto L7f
                    com.bytedance.android.livesdk.user.IMiddlewareUserCenter r0 = r0.user()
                    if (r0 == 0) goto L7f
                    com.bytedance.android.live.base.model.user.IBaseUser r0 = r0.getCurrentUser()
                    if (r0 == 0) goto L7f
                    java.lang.String r0 = r0.getIdString()
                    if (r0 == 0) goto L7f
                    r6 = r0
                L7f:
                    if (r7 == 0) goto Lab
                    java.lang.String r1 = "suspend"
                L83:
                    java.util.LinkedHashMap r4 = new java.util.LinkedHashMap
                    r4.<init>()
                    java.lang.String r0 = "mention_user_id"
                    r4.put(r0, r2)
                    java.lang.String r0 = "to_user_id"
                    r4.put(r0, r6)
                    java.lang.String r0 = "message_style"
                    r4.put(r0, r1)
                    com.bytedance.android.livesdk.log.MiddlewareLiveLogger r2 = com.bytedance.android.livesdk.log.MiddlewareLiveLogger.inst()
                    java.lang.Object[] r1 = new java.lang.Object[r5]
                    java.lang.Class<com.bytedance.android.livesdkapi.depend.model.live.IRoom> r0 = com.bytedance.android.livesdkapi.depend.model.live.IRoom.class
                    r1[r8] = r0
                    java.lang.Class<X.0Aj3> r0 = X.C274780Aj3.class
                    r1[r3] = r0
                    java.lang.String r0 = "livesdk_audience_mentioned_message"
                    r2.sendLog(r0, r4, r1)
                    return r7
                Lab:
                    java.lang.String r1 = "normal"
                    goto L83
                Lae:
                    com.bytedance.android.livesdk.interactivity.publicscreen.plugin.mention.MentionChatPlugin r0 = r9.LIZ
                    com.bytedance.ies.sdk.widgets.DataCenter r2 = r0.b
                    java.lang.String r1 = "data_mention_message_show_in_public_screen"
                    kotlin.Unit r0 = kotlin.Unit.INSTANCE
                    r2.lambda$put$1(r1, r0)
                Lb9:
                    r7 = 0
                    goto L4e
                Lbb:
                    kotlin.Lazy r0 = com.bytedance.android.livesdk.interactivity.api.publicscreen.utils.PublicScreenABHelper.LJJIZ
                    java.lang.Object r1 = r0.getValue()
                    java.lang.Integer r1 = (java.lang.Integer) r1
                    java.lang.String r0 = "<get-audienceMentionChatShowStyle>(...)"
                    goto L33
                Lc7:
                    return r8
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1588350rKI.LIZ(X.0rIx, com.bytedance.android.livesdk.interactivity.api.publicscreen.listener.ShowArea):boolean");
            }
        };
    }

    public final boolean LJIIZILJ(AbstractC1587520rIx<?> abstractC1587520rIx) {
        T t2 = abstractC1587520rIx.LIZIZ;
        if (t2 == 0 || ((Set) this.d.getValue()).contains(Long.valueOf(t2.getMessageId()))) {
            return true;
        }
        if (C1577820r3J.LIZIZ(abstractC1587520rIx)) {
            ((Set) this.d.getValue()).add(Long.valueOf(t2.getMessageId()));
            return false;
        }
        return false;
    }

    @Override // X.AbstractC1588240rK7
    public final void LJIILL(InterfaceC1585630rFu publicScreenContext) {
        PublicScreenContext publicScreenContext2;
        Intrinsics.checkNotNullParameter(publicScreenContext, "publicScreenContext");
        if ((publicScreenContext instanceof PublicScreenContext) && (publicScreenContext2 = (PublicScreenContext) publicScreenContext) != null) {
            ((InterfaceC1702406ep) publicScreenContext2.j.LIZ(publicScreenContext2, PublicScreenContext.x[8])).LIZ(new ALambdaS916S0100000_32(this, 842));
            publicScreenContext2.Zk1().LIZ(new ALambdaS916S0100000_32(this, 843));
        }
        this.e = publicScreenContext.LLJI();
        PublicScreenConfig$InterceptorType type = PublicScreenConfig$InterceptorType.MentionChat;
        C1588350rKI interceptor = this.g;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        InterfaceC1588250rK8 interfaceC1588250rK8 = this.a;
        if (interfaceC1588250rK8 != null) {
            interfaceC1588250rK8.Xn0(type, interceptor);
        }
        publicScreenContext.dY().LIZ(new ALambdaS916S0100000_32(this, 844));
    }
}
