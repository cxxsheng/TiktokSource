package X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.emoji.base.BaseEmoji;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.ImInputDrawerExp;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.IChatInputCompatible;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.PanelApi;
import com.ss.android.ugc.aweme.rips.ExposeApi;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ulA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1720330ulA extends AbstractC1718440ui7 {
    public final int LJIIJ;
    public Emoji LJIIJJI;
    public boolean LJIIL;

    @Override // X.AbstractC1722200uoB
    public final int LIZLLL() {
        return this.LJIIJ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1720330ulA(InputPanelParams params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
        this.LJIIJ = 22;
    }

    @Override // X.AbstractC1722200uoB
    public final boolean LJII(Context context, Fragment fragment) {
        Intrinsics.checkNotNullParameter(context, "context");
        Emoji emoji = this.LJIIJJI;
        if (emoji != null) {
            C1719980ukb.LIZIZ(this.LJIIJ, this.LIZ.LIZ.getConversationId());
            BaseEmoji baseEmoji = new BaseEmoji();
            baseEmoji.LIZLLL = emoji;
            baseEmoji.LJII = emoji.isSpecialEmojiType();
            baseEmoji.LJFF = "click_action_bar";
            if (ImInputDrawerExp.LIZ(Integer.valueOf(this.LIZ.LIZ.getChatType()))) {
                PanelApi panelApi = (PanelApi) RipsDslKt.getRipsService(context, PanelApi.class, RipsScene.ChatRoom);
                if (panelApi == null) {
                    return false;
                }
                panelApi.sendBigEmoji(null, baseEmoji, 8, -1, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("actionbar_show_notice", Boolean.valueOf(this.LJIIL))), "select");
                return true;
            }
            ExposeApi exposeApi = null;
            if (context instanceof FragmentActivity) {
                RipsScene ripsScene = RipsScene.ChatRoom;
                IChatInputCompatible iChatInputCompatible = (IChatInputCompatible) RipsDslKt.getRipsService(context, InputApi.class, ripsScene);
                if (iChatInputCompatible == null) {
                    ExposeApi exposeApi2 = (PanelApi) RipsDslKt.getRipsService(context, PanelApi.class, ripsScene);
                    if (exposeApi2 instanceof IChatInputCompatible) {
                        exposeApi = exposeApi2;
                    }
                    iChatInputCompatible = (IChatInputCompatible) exposeApi;
                    if (iChatInputCompatible == null) {
                        return true;
                    }
                }
                iChatInputCompatible.sendBigEmoji(null, baseEmoji, 8, -1, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("actionbar_show_notice", Boolean.valueOf(this.LJIIL))), "select");
                return true;
            }
            return true;
        }
        return true;
    }
}
