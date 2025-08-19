package X;

import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.aidouble.SingleAIDoubleHelper;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingSwitchBlock;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.util.HashMap;

/* renamed from: X.0FSu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C394690FSu extends CommonSettingSwitchBlock {
    public IMUser y;

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingSwitchBlock, X.AbstractC1755130vfI, X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public C394690FSu() {
        super(new C0FQ7(C1740710vI2.LIZJ().getString(R.string.__res_0x7f113caa), null, 0, 62));
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingSwitchBlock, X.AbstractC1755130vfI
    public final void LJJIIZI() {
        super.LJJIIZI();
        Object obj = LJIILLIIL().LIZ.get("init_chat_profile");
        Object obj2 = null;
        if (obj != null) {
            if (!(obj instanceof IMUser)) {
                obj = null;
            }
            obj2 = obj;
        }
        IMUser iMUser = (IMUser) obj2;
        this.y = iMUser;
        if (SingleAIDoubleHelper.LJIIIZ(iMUser)) {
            LJJIIJ(0);
            LJJJ();
        } else {
            LJJIIJ(8);
        }
    }

    public final void LJJJ() {
        String string;
        LJJIJL().setChecked(SingleAIDoubleHelper.LJIIJ(LJJIJIIJI()));
        View viewLJIILJJIL = LJIILJJIL();
        if (LJJIJL().isChecked()) {
            string = LJJI().getString(R.string.__res_0x7f113a8d);
        } else {
            string = LJJI().getString(R.string.__res_0x7f113a8c);
        }
        C1435805cv.LIZIZ(viewLJIILJJIL, string);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingSwitchBlock
    public final void LJJIZ(final boolean z) {
        String str;
        if (NetworkUtils.isNetworkAvailable(C1740710vI2.LIZJ())) {
            Conversation conversationLJJIJIIJI = LJJIJIIJI();
            if (conversationLJJIJIIJI != null) {
                if (z) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                ConversationExtKt.LLLIIII(conversationLJJIJIIJI, "a:private_chat_ai_switch", str, new IRequestListener<Conversation>() { // from class: X.0FRz
                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onFailure(IMError iMError) {
                        C398470Fd4.LIZJ(this.a.LJJI(), iMError, true);
                        this.a.LJJJ();
                    }

                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onSuccess(Conversation conversation) {
                        String str2;
                        String uid;
                        new C1854550yFe();
                        C394690FSu c394690FSu = this.a;
                        String str3 = c394690FSu.f3733t;
                        if (z) {
                            str2 = "on";
                        } else {
                            str2 = "off";
                        }
                        IMUser iMUser = c394690FSu.y;
                        if (iMUser == null || (uid = iMUser.getUid()) == null) {
                            uid = "";
                        }
                        HashMap map = new HashMap();
                        map.put("enter_from", "chat_setting");
                        map.put("conversation_id", str3);
                        map.put("chat_type", "private");
                        map.put("to_status", str2);
                        map.put("to_user_id", uid);
                        C1866710yZG.LJFF("chat_ai_response_click", map);
                        this.a.LJJJ();
                    }
                });
                return;
            }
            return;
        }
        C1745020vOz.LJII(LJJI(), R.string.__res_0x7f113f8c, 0, 12);
        LJJJ();
    }
}
