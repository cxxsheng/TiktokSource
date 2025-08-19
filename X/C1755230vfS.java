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
import com.common.utils.UExKt;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.groupupgrade.GroupUpgradeItemBlock;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.model.GroupUpgradeInfoResponse;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.model.TaskListItem;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vfS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1755230vfS extends C1755250vfU implements InterfaceC1755150vfK {
    @Override // X.C1755250vfU, X.C1755260vfV, X.AbstractC1832310xfm, X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.C1755260vfV
    /* renamed from: LJJJ */
    public final LinearLayout.LayoutParams LJJIJL() {
        return new LinearLayout.LayoutParams(-1, -2);
    }

    @Override // X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block
    public final void onCreate() {
        super.onCreate();
        LJIJJLI("group_upgrade_info_response", new AbstractC1832210xfc<GroupUpgradeInfoResponse>() { // from class: X.0vfT
            {
                super(true);
            }

            @Override // X.AbstractC1832210xfc
            public final void LIZIZ(GroupUpgradeInfoResponse groupUpgradeInfoResponse) {
                List<TaskListItem> taskList;
                GroupUpgradeInfoResponse groupUpgradeInfoResponse2 = groupUpgradeInfoResponse;
                this.LIZIZ.LJJIL();
                if (groupUpgradeInfoResponse2 != null && (taskList = groupUpgradeInfoResponse2.getTaskList()) != null) {
                    C1755230vfS c1755230vfS = this.LIZIZ;
                    Iterator<T> it = taskList.iterator();
                    while (it.hasNext()) {
                        GroupUpgradeItemBlock groupUpgradeItemBlock = new GroupUpgradeItemBlock((TaskListItem) it.next());
                        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, UExKt.LIZIZ(52));
                        c1755230vfS.getClass();
                        if (((ArrayList) c1755230vfS.s).size() > 0) {
                            C1755310vfa c1755310vfa = new C1755310vfa(new C0FQ7(null, null, 0, 63));
                            groupUpgradeItemBlock.c = c1755310vfa;
                            c1755230vfS.LJJIIZ(c1755310vfa, true);
                            c1755230vfS.LJJIIJZLJL(groupUpgradeItemBlock, layoutParams, true);
                        } else {
                            c1755230vfS.LJJIIJZLJL(groupUpgradeItemBlock, layoutParams, true);
                        }
                        IMModuleTag iMModuleTag = IMModuleTag.GROUP_SETTING;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("block added, child = ");
                        sb.append(GroupUpgradeItemBlock.class.getSimpleName());
                        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                    }
                }
            }
        });
    }

    @Override // X.InterfaceC1755150vfK
    public final void LJII(Conversation conversation) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
    }

    @Override // X.InterfaceC1755150vfK
    public final void LIZLLL(Conversation conversation, UpdateConversationInfo updateConversationInfo) {
        C1755140vfJ.LIZ(this, conversation, updateConversationInfo);
    }

    @Override // X.C1755260vfV, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block
    public final View LJIIZILJ(Context context, ViewGroup.MarginLayoutParams layoutConfig) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(layoutConfig, "layoutConfig");
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d16f6, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return viewInflate;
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
