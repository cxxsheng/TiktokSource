package X;

import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vfM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public class C1755170vfM extends C1755260vfV implements InterfaceC1755150vfK {
    @Override // X.C1755260vfV, X.AbstractC1832310xfm, X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.C1755260vfV, X.AbstractC1832310xfm
    public final /* bridge */ /* synthetic */ ViewGroup.MarginLayoutParams LJJIJL() {
        return LJJIJL();
    }

    public C1755200vfP LJJJI() {
        C1755200vfP c1755200vfP = new C1755200vfP();
        LJJIIZ(c1755200vfP, true);
        return c1755200vfP;
    }

    @Override // X.C1755260vfV
    /* renamed from: LJJJ */
    public final LinearLayout.LayoutParams LJJIJL() {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.leftMargin = C0FDZ.LIZ(16);
        layoutParams.rightMargin = C0FDZ.LIZ(16);
        layoutParams.bottomMargin = C0FDZ.LIZ(16);
        return layoutParams;
    }

    @Override // X.InterfaceC1755150vfK
    public final void LJII(Conversation conversation) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
    }

    @Override // X.InterfaceC1755150vfK
    public final void LIZLLL(Conversation conversation, UpdateConversationInfo updateConversationInfo) {
        InterfaceC1755150vfK interfaceC1755150vfK;
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        C1755140vfJ.LIZ(this, conversation, updateConversationInfo);
        for (ByteXGenericLifecycleObserver byteXGenericLifecycleObserver : this.s) {
            if ((byteXGenericLifecycleObserver instanceof InterfaceC1755150vfK) && (interfaceC1755150vfK = (InterfaceC1755150vfK) byteXGenericLifecycleObserver) != null) {
                interfaceC1755150vfK.LIZLLL(conversation, updateConversationInfo);
            }
        }
    }

    @Override // X.InterfaceC1755150vfK
    public final void onUpdateConversation(Conversation conversation, int i) {
        InterfaceC1755150vfK interfaceC1755150vfK;
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        for (ByteXGenericLifecycleObserver byteXGenericLifecycleObserver : this.s) {
            if ((byteXGenericLifecycleObserver instanceof InterfaceC1755150vfK) && (interfaceC1755150vfK = (InterfaceC1755150vfK) byteXGenericLifecycleObserver) != null) {
                interfaceC1755150vfK.onUpdateConversation(conversation, i);
            }
        }
    }
}
