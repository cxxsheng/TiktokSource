package X;

import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.im.core.client.ConversationModelImpl;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMFixTalkBackDetailPageSetting;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingSwitchBlock;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.utils.report.ImAbNewReportV2Experiment;
import java.util.HashMap;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vfD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1755080vfD extends CommonSettingSwitchBlock {
    public ConversationModelImpl y;

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingSwitchBlock, X.AbstractC1755130vfI, X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJ() {
        /*
            r3 = this;
            X.14qf r1 = X.C1723450uqC.LIZ()
            java.lang.String r0 = r3.f3733t
            com.bytedance.im.core.model.Conversation r0 = r1.LJII(r0)
            androidx.appcompat.widget.SwitchCompat r2 = r3.LJJIJL()
            if (r0 == 0) goto L1b
            boolean r1 = r0.isStickTop()
            r0 = 1
            if (r1 != r0) goto L1b
        L17:
            r2.setChecked(r0)
            return
        L1b:
            r0 = 0
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1755080vfD.LJJJ():void");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingSwitchBlock, X.AbstractC1755130vfI
    public final void LJJIIZI() {
        super.LJJIIZI();
        this.y = C1754620veT.LIZ(this.f3733t);
        LJJJ();
        if (IMFixTalkBackDetailPageSetting.LIZ()) {
            LJIILJJIL().setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: X.0xkJ
                @Override // android.view.View.AccessibilityDelegate
                public void onInitializeAccessibilityEvent(View host, AccessibilityEvent event) {
                    Intrinsics.checkNotNullParameter(host, "host");
                    Intrinsics.checkNotNullParameter(event, "event");
                    if (!host.isEnabled()) {
                        return;
                    }
                    super.onInitializeAccessibilityEvent(host, event);
                }

                @Override // android.view.View.AccessibilityDelegate
                public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfo info) {
                    String strRelease;
                    Intrinsics.checkNotNullParameter(host, "host");
                    Intrinsics.checkNotNullParameter(info, "info");
                    super.onInitializeAccessibilityNodeInfo(host, info);
                    if (this.LIZ.LJJIJL().isChecked()) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(this.LIZ.s.LIZ);
                        sb.append("已开启");
                        strRelease = StringBuilderCache.release(sb);
                    } else {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(this.LIZ.s.LIZ);
                        sb2.append("已关闭");
                        strRelease = StringBuilderCache.release(sb2);
                    }
                    info.setContentDescription(strRelease);
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1755080vfD(C0FQ7 data) {
        super(data);
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingSwitchBlock
    public final void LJJIZ(final boolean z) {
        String str;
        LJIILJJIL().setEnabled(false);
        if (z) {
            str = "on";
        } else {
            str = "off";
        }
        if (ImAbNewReportV2Experiment.LIZ()) {
            C1752820vbZ c1752820vbZ = new C1752820vbZ(this.f3733t);
            c1752820vbZ.LJII();
            c1752820vbZ.LIZJ("to_status", str);
            c1752820vbZ.report();
        } else {
            new C1854550yFe();
            C1854550yFe.LLILLJJLI(this.f3733t, "group", str, "chat_top_click", "chat_setting", "", ConversationExtKt.LJJJLZIJ(C1723450uqC.LIZ().LJII(this.f3733t)), new HashMap());
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        ConversationModelImpl conversationModelImpl = this.y;
        if (conversationModelImpl != null) {
            final String str2 = this.f3733t;
            conversationModelImpl.LJIIJJI(z, new AbstractC1834280xix<Conversation>(str2) { // from class: X.0xiu
                @Override // X.AbstractC1834280xix
                public final C1834290xiy LIZ() {
                    String str3;
                    if (z) {
                        str3 = "on";
                    } else {
                        str3 = "off";
                    }
                    return new C1834290xiy("v1/conversation/set_setting_info", jCurrentTimeMillis, "stick_top", "GroupStickTopBlock", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("to_status", str3)));
                }

                @Override // X.AbstractC1834280xix, com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError) {
                    super.onFailure(iMError);
                    C398470Fd4.LIZJ(this.b.LJIILJJIL().getContext(), iMError, true);
                    this.b.LJIILJJIL().setEnabled(true);
                    this.b.LJJJ();
                }

                @Override // X.AbstractC1834280xix, com.bytedance.im.core.client.callback.IRequestListener
                public final void onSuccess(Object obj) {
                    super.onSuccess(obj);
                    this.b.LJIILJJIL().setEnabled(true);
                    this.b.LJJJ();
                }
            });
        }
    }

    @Override // X.AbstractC1755130vfI, X.InterfaceC1755150vfK
    public final void onUpdateConversation(Conversation conversation, int i) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        LJJJ();
    }
}
