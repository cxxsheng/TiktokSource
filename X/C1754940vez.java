package X;

import android.content.Context;
import android.os.Bundle;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chatprofilepage.item.SingleChatAlbumListBlock;
import com.ss.android.ugc.aweme.im.business.chatprofilepage.item.SingleChatMuteBlock;
import com.ss.android.ugc.aweme.im.business.chatprofilepage.item.SingleChatProfileBlock;
import com.ss.android.ugc.aweme.im.business.chatprofilepage.item.SingleChatShareAwemeListBlock;
import com.ss.android.ugc.aweme.im.business.chatprofilepage.item.SingleChatStickTopBlock;
import com.ss.android.ugc.aweme.im.format.model.FormatRoom;
import com.ss.android.ugc.aweme.im.format.model.Owner;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.ChatProfileLogger;
import com.ss.android.ugc.aweme.im.sdk.utils.report.ImAbNewReportV2Experiment;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vez, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1754940vez implements InterfaceC398910Fdm<C1755170vfM> {
    public final FormatRoom LIZ;
    public final boolean LIZIZ;
    public final Bundle LIZJ;

    @Override // X.InterfaceC398910Fdm
    public final void LIZ(C1755170vfM rootBlock) {
        Intrinsics.checkNotNullParameter(rootBlock, "rootBlock");
        C1755200vfP c1755200vfPLJJJI = rootBlock.LJJJI();
        final FormatRoom formatRoom = this.LIZ;
        final boolean z = this.LIZIZ;
        C1755200vfP.LJJJI(c1755200vfPLJJJI, new SingleChatProfileBlock(formatRoom, z) { // from class: X.0uRS
            public final FormatRoom w;
            public final boolean x;

            @Override // com.ss.android.ugc.aweme.im.business.chatprofilepage.item.SingleChatProfileBlock, X.AbstractC1755130vfI
            public final int LJJIJIIJIL() {
                return R.layout.__res_0x7f0d1221;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chatprofilepage.item.SingleChatProfileBlock, X.AbstractC1755130vfI, X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.ss.android.ugc.aweme.im.business.chatprofilepage.item.SingleChatProfileBlock
            public final void LJJIJL(IMUser imUser) {
                Intrinsics.checkNotNullParameter(imUser, "imUser");
                EventBusWrapper.post(new C1708090uRQ(LJIILJJIL().getContext()));
            }

            @Override // com.ss.android.ugc.aweme.im.business.chatprofilepage.item.SingleChatProfileBlock
            public final void LJJIJLIJ(IMUser imUser) {
                String nickName;
                Owner owner;
                Intrinsics.checkNotNullParameter(imUser, "imUser");
                super.LJJIJLIJ(imUser);
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILJJIL(), R.id.ob2);
                FormatRoom formatRoom2 = this.w;
                if (formatRoom2 == null || (owner = formatRoom2.getOwner()) == null || (nickName = owner.getNickName()) == null) {
                    nickName = "";
                }
                textView.setText(nickName);
                if (this.x) {
                    EventBusWrapper.post(new Object() { // from class: X.0uRR
                    });
                }
            }

            {
                this.w = formatRoom;
                this.x = z;
            }
        });
        C1755200vfP c1755200vfPLJJJI2 = rootBlock.LJJJI();
        C1755200vfP.LJJJI(c1755200vfPLJJJI2, new SingleChatMuteBlock() { // from class: X.0vex
            @Override // com.ss.android.ugc.aweme.im.business.chatprofilepage.item.SingleChatMuteBlock, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingSwitchBlock, X.AbstractC1755130vfI, X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.ss.android.ugc.aweme.im.business.chatprofilepage.item.SingleChatMuteBlock
            public final void LJJJ(boolean z2) {
                String str;
                HashMap map = new HashMap();
                C1708180uRZ.LIZJ(map, C1723450uqC.LIZ().LJII(this.f3733t));
                Set<String> setKeySet = this.z.LIZJ.keySet();
                Intrinsics.checkNotNullExpressionValue(setKeySet, "keySet(...)");
                C1754940vez c1754940vez = this.z;
                for (String str2 : setKeySet) {
                    map.put(str2, String.valueOf(c1754940vez.LIZJ.get(str2)));
                }
                if (ImAbNewReportV2Experiment.LIZ()) {
                    C1754720ved c1754720ved = new C1754720ved(this.f3733t);
                    c1754720ved.LJII();
                    c1754720ved.LJIIJ(z2);
                    c1754720ved.LIZLLL(map);
                    c1754720ved.report();
                    return;
                }
                new C1854550yFe();
                String str3 = this.f3733t;
                if (z2) {
                    str = "on";
                } else {
                    str = "off";
                }
                C1854550yFe.LLILLJJLI(str3, "ai_private", str, "chat_mute_click", "chat_setting", "", "", map);
            }
        });
        C1755200vfP.LJJJI(c1755200vfPLJJJI2, new SingleChatStickTopBlock() { // from class: X.0vey
            @Override // com.ss.android.ugc.aweme.im.business.chatprofilepage.item.SingleChatStickTopBlock, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingSwitchBlock, X.AbstractC1755130vfI, X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.ss.android.ugc.aweme.im.business.chatprofilepage.item.SingleChatStickTopBlock
            public final void LJJJ(boolean z2) {
                HashMap map = new HashMap();
                C1708180uRZ.LIZJ(map, C1723450uqC.LIZ().LJII(this.f3733t));
                Set<String> setKeySet = this.z.LIZJ.keySet();
                Intrinsics.checkNotNullExpressionValue(setKeySet, "keySet(...)");
                C1754940vez c1754940vez = this.z;
                for (String str : setKeySet) {
                    map.put(str, String.valueOf(c1754940vez.LIZJ.get(str)));
                }
                String str2 = "on";
                String str3 = "off";
                if (ImAbNewReportV2Experiment.LIZ()) {
                    C1752820vbZ c1752820vbZ = new C1752820vbZ(this.f3733t);
                    c1752820vbZ.LJII();
                    if (!z2) {
                        str2 = "off";
                    }
                    c1752820vbZ.LIZJ("to_status", str2);
                    c1752820vbZ.LIZLLL(map);
                    c1752820vbZ.report();
                    return;
                }
                new C1854550yFe();
                String str4 = this.f3733t;
                if (z2) {
                    str3 = "on";
                }
                C1854550yFe.LLILLJJLI(str4, "ai_private", str3, "chat_top_click", "chat_more_setting", "", "", map);
            }
        });
        C1755200vfP.LJJJI(rootBlock.LJJJI(), new C1755090vfE());
        C1755200vfP.LJJJI(rootBlock.LJJJI(), new SingleChatAlbumListBlock() { // from class: X.0FSh
            @Override // com.ss.android.ugc.aweme.im.business.chatprofilepage.item.SingleChatAlbumListBlock
            public final boolean LJJIJL(IMUser imUser) {
                Intrinsics.checkNotNullParameter(imUser, "imUser");
                return true;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chatprofilepage.item.SingleChatAlbumListBlock, X.AbstractC1755130vfI, X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }
        });
        C1755200vfP.LJJJI(rootBlock.LJJJI(), new SingleChatShareAwemeListBlock() { // from class: X.0FSg
            @Override // com.ss.android.ugc.aweme.im.business.chatprofilepage.item.SingleChatShareAwemeListBlock
            public final boolean LJJIJL(IMUser imUser) {
                Intrinsics.checkNotNullParameter(imUser, "imUser");
                return true;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chatprofilepage.item.SingleChatShareAwemeListBlock, X.AbstractC1755130vfI, X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }
        });
        if (!this.LIZIZ) {
            C1755200vfP.LJJJI(rootBlock.LJJJI(), new C1754900vev() { // from class: X.0vew
                @Override // X.C1754900vev, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock, X.AbstractC1755130vfI, X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    super.onStateChanged(lifecycleOwner, event);
                }

                @Override // X.C1754900vev, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock
                public final void LJJIZ() {
                    Context context = LJIILJJIL().getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    EventBusWrapper.post(new C775650UOa(context));
                    Object obj = LJIILLIIL().LIZ.get("chat_conversation");
                    if (obj == null || !(obj instanceof Conversation)) {
                        obj = null;
                    }
                    Conversation conversation = (Conversation) obj;
                    if (conversation == null) {
                        return;
                    }
                    HashMap map = new HashMap();
                    Set<String> setKeySet = this.z.LIZJ.keySet();
                    Intrinsics.checkNotNullExpressionValue(setKeySet, "keySet(...)");
                    C1754940vez c1754940vez = this.z;
                    for (String str : setKeySet) {
                        map.put(str, String.valueOf(c1754940vez.LIZJ.get(str)));
                    }
                    ChatProfileLogger.LJIIIZ(conversation, null, map, 2);
                }
            });
        }
        rootBlock.LJJIIZ(new C561970LuC() { // from class: X.0LuD
            @Override // X.C561970LuC, X.AbstractC1755130vfI, X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // X.C561970LuC
            public final void LJJIJL() {
                EventBusWrapper.post(new C0IUU("format_customer_service_click", new LinkedHashMap()));
            }
        }, true);
    }

    public C1754940vez(FormatRoom formatRoom, boolean z, Bundle logExtra) {
        Intrinsics.checkNotNullParameter(logExtra, "logExtra");
        this.LIZ = formatRoom;
        this.LIZIZ = z;
        this.LIZJ = logExtra;
    }
}
