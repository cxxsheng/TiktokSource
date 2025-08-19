package X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bd.im.model.xr.XrMobParams;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.PanelApi;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uoh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1722520uoh extends AbstractC1718440ui7 {
    public final XrMobParams LJIIJ;

    @Override // X.AbstractC1722200uoB
    public final int LIZLLL() {
        return 15;
    }

    @Override // X.AbstractC1718440ui7, X.AbstractC1722200uoB
    public final int LJ() {
        return R.drawable.im_input_chat_audio_call;
    }

    @Override // X.AbstractC1718440ui7, X.AbstractC1722200uoB
    public final int LJFF() {
        return R.string.__res_0x7f113bcc;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1722520uoh(XrMobParams xrMobParams, InputPanelParams params) {
        super(params);
        Intrinsics.checkNotNullParameter(xrMobParams, "xrMobParams");
        Intrinsics.checkNotNullParameter(params, "params");
        this.LJIIJ = xrMobParams;
    }

    @Override // X.AbstractC1722200uoB
    public final boolean LJII(Context context, Fragment fragment) {
        Intrinsics.checkNotNullParameter(context, "context");
        String str = C1848800y6N.LIZ;
        C1848800y6N.LJIJI(this.LIZ.LIZ.getConversationId(), "audio", "panel", GeckoXAdapter.INVALID_BUCKET_ID, this.LIZ.LIZ.isGroupChat());
        Object obj = null;
        if (context instanceof FragmentActivity) {
            RipsScene ripsScene = RipsScene.ChatRoom;
            Object obj2 = (InputApi) RipsDslKt.getRipsService(context, InputApi.class, ripsScene);
            if (obj2 != null && (obj2 instanceof InterfaceC1722550uok)) {
                obj = obj2;
            } else {
                Object obj3 = (PanelApi) RipsDslKt.getRipsService(context, PanelApi.class, ripsScene);
                if (obj3 instanceof InterfaceC1722550uok) {
                    obj = obj3;
                }
                obj = (InterfaceC1722550uok) obj;
            }
        }
        InterfaceC1722550uok interfaceC1722550uok = (InterfaceC1722550uok) obj;
        if (interfaceC1722550uok != null) {
            interfaceC1722550uok.clickAudioCall(this.LJIIJ, this.LJ);
            return true;
        }
        return true;
    }
}
