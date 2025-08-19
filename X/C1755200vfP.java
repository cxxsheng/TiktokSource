package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vfP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public class C1755200vfP extends C1755260vfV implements InterfaceC1755150vfK {
    @Override // X.C1755260vfV, X.AbstractC1832310xfm, X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.C1755260vfV, X.AbstractC1832310xfm
    public final /* bridge */ /* synthetic */ ViewGroup.MarginLayoutParams LJJIJL() {
        return LJJIJL();
    }

    @Override // X.C1755260vfV
    /* renamed from: LJJJ */
    public final LinearLayout.LayoutParams LJJIJL() {
        return new LinearLayout.LayoutParams(-1, -2);
    }

    @Override // X.InterfaceC1755150vfK
    public final void LJII(Conversation conversation) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
    }

    @Override // X.C1755260vfV, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block
    public View LJIIZILJ(Context context, ViewGroup.MarginLayoutParams layoutConfig) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(layoutConfig, "layoutConfig");
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d16f6, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return viewInflate;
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

    public static void LJJJI(C1755200vfP c1755200vfP, Block block) {
        c1755200vfP.getClass();
        Intrinsics.checkNotNullParameter(block, "block");
        if (((ArrayList) c1755200vfP.s).size() > 0) {
            C1755310vfa c1755310vfa = new C1755310vfa(new C0FQ7(null, null, 0, 63));
            block.c = c1755310vfa;
            c1755200vfP.LJJIIZ(c1755310vfa, true);
            c1755200vfP.LJJIIZ(block, true);
        } else {
            c1755200vfP.LJJIIZ(block, true);
        }
        IMModuleTag iMModuleTag = IMModuleTag.GROUP_SETTING;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("block added, child = ");
        sb.append(block.getClass().getSimpleName());
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
    }
}
