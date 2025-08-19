package X;

import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.InjectionViewModelKt;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomState;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SayHelloContent;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.aweme.views.InterceptTouchLinearLayout;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.0MbL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public class C575760MbL extends BasicViewHolder<C0MP3> {
    public InterceptTouchLinearLayout M4;
    public AbstractC1712810uZ2 N4;
    public final InterfaceC1702290uI4 O4;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final boolean G3() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final boolean R2(boolean z) {
        return false;
    }

    public final InterceptTouchLinearLayout p4() {
        InterceptTouchLinearLayout interceptTouchLinearLayout = this.M4;
        if (interceptTouchLinearLayout != null) {
            return interceptTouchLinearLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("rootLayout");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void s3() {
        super.s3();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.wt6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        InterceptTouchLinearLayout interceptTouchLinearLayout = (InterceptTouchLinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(interceptTouchLinearLayout, "<set-?>");
        this.M4 = interceptTouchLinearLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C575760MbL(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.O4 = (InterfaceC1702290uI4) InjectionViewModelKt.LIZJ(this, "message_handle_compatible");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void L3(ChatRoomState chatRoomState) {
        boolean z;
        Intrinsics.checkNotNullParameter(chatRoomState, "chatRoomState");
        super.L3(chatRoomState);
        InterceptTouchLinearLayout interceptTouchLinearLayoutP4 = p4();
        if (chatRoomState != ChatRoomState.NORMAL) {
            z = true;
        } else {
            z = false;
        }
        interceptTouchLinearLayoutP4.setIntercept(z);
    }

    @Subscribe
    public final void onDeleteMessage(C0MQ2 event) {
        AbstractC1712810uZ2 abstractC1712810uZ2;
        Intrinsics.checkNotNullParameter(event, "event");
        SessionInfo sessionInfo = this.n4;
        if (sessionInfo != null && sessionInfo.isSameConversation(event.LIZ) && (abstractC1712810uZ2 = this.N4) != null) {
            abstractC1712810uZ2.LIZIZ();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean q4(com.bytedance.im.core.model.Message r6, com.ss.android.ugc.aweme.im.sdk.chat.model.SayHelloContent r7) {
        /*
            r5 = this;
            boolean r0 = X.C575770MbM.LIZ()
            r3 = 0
            if (r0 == 0) goto L4f
            X.0uI4 r0 = r5.O4
            if (r0 == 0) goto L58
            boolean r1 = r0.LIZIZ()
        Lf:
            if (r6 == 0) goto L95
            com.ss.android.ugc.aweme.im.service.IIMInternalService r0 = com.ss.android.ugc.aweme.im.sdk.providedservices.IMInternalService.createIIMInternalServicebyMonsterPlugin(r3)
            X.1Cpa r0 = r0.getExperimentService()
            r0.LJJJ()
            if (r1 != 0) goto L95
            java.util.List r1 = r7.getEmojiList(r6)
            java.util.List r2 = r7.getJokerEmojiList(r6)
            r4 = 1
            if (r1 == 0) goto L4d
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto L4d
            java.util.List r0 = X.C0G0D.LIZ(r1)
            int r1 = r0.size()
            r0 = 3
            if (r1 < r0) goto L4d
            r1 = 1
        L3b:
            if (r2 == 0) goto L4b
            boolean r0 = r2.isEmpty()
            if (r0 != 0) goto L4b
            r0 = 0
        L44:
            r0 = r0 ^ 1
            if (r1 != 0) goto L5a
            if (r0 != 0) goto L93
            return r3
        L4b:
            r0 = 1
            goto L44
        L4d:
            r1 = 0
            goto L3b
        L4f:
            X.0uI4 r0 = r5.O4
            if (r0 == 0) goto L58
            boolean r1 = r0.LJ()
            goto Lf
        L58:
            r1 = 0
            goto Lf
        L5a:
            if (r0 != 0) goto L93
            if (r1 == 0) goto L93
            r0 = 0
        L5f:
            java.lang.String r2 = "itemView"
            if (r0 == 0) goto L7b
            X.0uZ2 r1 = r5.N4
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.sayhello.SayHelloNewDelegate
            if (r0 != 0) goto L7a
            if (r1 == 0) goto L6e
            r1.LIZJ(r3)
        L6e:
            com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.sayhello.SayHelloNewDelegate r1 = new com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.sayhello.SayHelloNewDelegate
            android.view.View r0 = r5.itemView
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
            r1.<init>(r0)
            r5.N4 = r1
        L7a:
            return r4
        L7b:
            X.0uZ2 r1 = r5.N4
            boolean r0 = r1 instanceof X.C308130Bvk
            if (r0 != 0) goto L7a
            if (r1 == 0) goto L86
            r1.LIZJ(r3)
        L86:
            X.0Bvk r1 = new X.0Bvk
            android.view.View r0 = r5.itemView
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
            r1.<init>(r0)
            r5.N4 = r1
            return r4
        L93:
            r0 = 1
            goto L5f
        L95:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C575760MbL.q4(com.bytedance.im.core.model.Message, com.ss.android.ugc.aweme.im.sdk.chat.model.SayHelloContent):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    /* renamed from: o4, reason: merged with bridge method [inline-methods] */
    public void r2(C0MP3 item, int i, List<Object> payloads) {
        View view;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.r2(item, i, payloads);
        Message message = item.LIZ;
        SayHelloContent sayHelloContent = (SayHelloContent) item.LIZIZ;
        if (sayHelloContent != null) {
            if (!q4(message, sayHelloContent)) {
                p4().setVisibility(8);
                Object parent = p4().getParent();
                if ((parent instanceof FrameLayout) && (view = (View) parent) != null) {
                    view.setVisibility(8);
                    ViewExtensionFunctionsKt.setMargin(view, 0, 0, 0, 0);
                    return;
                }
                return;
            }
            AbstractC1712810uZ2 abstractC1712810uZ2 = this.N4;
            if (abstractC1712810uZ2 != null) {
                abstractC1712810uZ2.LJIIIIZZ = this.n4;
                abstractC1712810uZ2.LIZ(message, this.x1, sayHelloContent, i);
            }
        }
    }
}
