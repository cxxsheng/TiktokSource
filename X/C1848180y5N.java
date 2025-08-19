package X;

import android.util.LruCache;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.sdk.core.AwemeImManager;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.ChatPrivacySettingTipHelper;
import com.ss.android.ugc.aweme.im.sdk.share.helper.IMChatShareHelper;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.share.utils.IMShareUtils;
import com.ss.android.ugc.aweme.setting.serverpush.model.ChatBlockSetting;
import com.ss.android.ugc.aweme.setting.serverpush.model.ChatPermission;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y5N, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1848180y5N extends C1743100vLt implements InterfaceC821540W4n {
    public static final C1848180y5N LIZ = new C1848180y5N();

    @Override // X.InterfaceC821540W4n
    public final int LIZIZ() {
        return AwemeImManager.instance().getProxy().getIMSetting().LIZIZ;
    }

    @Override // X.InterfaceC821540W4n
    public final boolean LIZLLL() {
        return C1754050vdY.LJ().LJI("key_enable_save_to_album");
    }

    @Override // X.InterfaceC821540W4n
    public final ChatPermission LJ() {
        ChatPermission chatPermissionLJIIIIZZ = C1754050vdY.LJ().LJIIIIZZ();
        Intrinsics.checkNotNullExpressionValue(chatPermissionLJIIIIZZ, "getChatPermission(...)");
        return chatPermissionLJIIIIZZ;
    }

    @Override // X.InterfaceC821540W4n
    public final int LJIIL() {
        return C1754050vdY.LJ().LIZ.getInt("read_switch_status", 0);
    }

    @Override // X.InterfaceC821540W4n
    public final void LJIILIIL() {
        C1754050vdY.LJ().LJJLJLI("key_has_operated_enable_rec_emoticon", true);
    }

    @Override // X.InterfaceC821540W4n
    public final boolean LJIILLIIL() {
        return C1754050vdY.LJ().LJII("key_enable_rec_emoticon");
    }

    @Override // X.InterfaceC821540W4n
    public final boolean LJIJ() {
        return C1754050vdY.LJ().LJI("key_enable_send_msg_nl");
    }

    @Override // X.InterfaceC821540W4n
    public final boolean LJIJJLI() {
        return C1754050vdY.LJ().LIZ.getBoolean("key_chat_setting_every_protected", false);
    }

    @Override // X.InterfaceC821540W4n
    public final boolean LJJI() {
        List<C1845030y0I> listLIZJ = C1845010y0G.LIZJ();
        if (listLIZJ != null) {
            return listLIZJ.isEmpty();
        }
        return true;
    }

    @Override // X.InterfaceC821540W4n
    public final ChatBlockSetting LJIIJ() {
        C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
        c1754050vdYLJ.getClass();
        try {
            return (ChatBlockSetting) GsonUtil.LJ(ChatBlockSetting.class, c1754050vdYLJ.LIZ.getString("key_chat_block_setting", null));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.ims", "gcha3blset", "java/lang/Exception", ProfileManager.VERSION);
            C559630LqQ.LJ(e);
            return null;
        }
    }

    @Override // X.InterfaceC821540W4n
    public final List<IMContact> LJIIZILJ(boolean z) {
        return IMShareUtils.LIZJ(z);
    }

    @Override // X.InterfaceC821540W4n
    public final void LIZ(String str) {
        C1754050vdY.LJ().LIZ.storeString("key_chat_block_setting", str);
    }

    @Override // X.InterfaceC821540W4n
    public final void LIZJ(boolean z) {
        C1754050vdY.LJ().LIZ.storeBoolean("key_enable_ai_double", z);
    }

    @Override // X.InterfaceC821540W4n
    public final void LJII(boolean z) {
        C1754050vdY.LJ().LIZ.storeBoolean("key_enable_screen_shot_share", z);
    }

    @Override // X.InterfaceC821540W4n
    public final void LJIIIIZZ(boolean z) {
        C1754050vdY.LJ().LJJLJLI("key_enable_save_to_album", z);
    }

    @Override // X.InterfaceC821540W4n
    public final void LJIILJJIL(boolean z) {
        C1754050vdY.LJ().LJJLJLI("key_enable_send_msg_nl", z);
    }

    @Override // X.InterfaceC821540W4n
    public final void LJIILL(int i) {
        IMKevaConfig.Companion.getClass();
        C1750190vXK.LIZ().setGroupAIOptimizeSwitch(i);
    }

    @Override // X.InterfaceC821540W4n
    public final void LJIJI(boolean z) {
        C1754050vdY.LJ().LJJLJLI("key_enable_auto_audio_to_text", z);
    }

    @Override // X.InterfaceC821540W4n
    public final void LJIJJ(boolean z) {
        C1754050vdY.LJ().LJJLJLI("key_enable_rec_emoticon", z);
    }

    @Override // X.InterfaceC821540W4n
    public final void LJIL(boolean z) {
        C1754050vdY.LJ().LIZ.storeBoolean("key_chat_setting_every_protected", z);
        Lazy lazy = ChatPrivacySettingTipHelper.LIZ;
    }

    @Override // X.InterfaceC821540W4n
    public final void LJIIIZ(String chatPermission) {
        Intrinsics.checkNotNullParameter(chatPermission, "chatPermission");
        ChatPermission chatPermissionLJIIIIZZ = C1754050vdY.LJ().LJIIIIZZ();
        Intrinsics.checkNotNullExpressionValue(chatPermissionLJIIIIZZ, "getChatPermission(...)");
        try {
            if (!Intrinsics.areEqual(chatPermissionLJIIIIZZ, (ChatPermission) GsonUtil.LJ(ChatPermission.class, chatPermission))) {
                C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
                c1754050vdYLJ.LIZLLL = null;
                c1754050vdYLJ.LIZ.storeString("key_chat_permission", chatPermission);
                Lazy lazy = ChatPrivacySettingTipHelper.LIZ;
                C1754050vdY.LJ().LIZ.storeStringSet("key_chat_privacy_setting_tip_closed_session", null);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("resetCloseRecord, sessionClosedRecordCache.size = ");
                Lazy lazy2 = ChatPrivacySettingTipHelper.LIZ;
                sb.append(((LruCache) lazy2.getValue()).size());
                IMLog.LIZ(StringBuilderCache.release(sb));
                ((LruCache) lazy2.getValue()).evictAll();
            }
            Lazy lazy3 = ChatPrivacySettingTipHelper.LIZ;
            C1754270vdu.LIZ().LJ(chatPermission);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.se.ims22", "secha3pe", "java/lang/Exception", ProfileManager.VERSION);
            C559630LqQ.LJI(e, false, false, 14);
        }
    }

    @Override // X.InterfaceC821540W4n
    public final void LJI(C1082790eAs targetInfo, SimpleDraweeView view) {
        Intrinsics.checkNotNullParameter(targetInfo, "targetInfo");
        Intrinsics.checkNotNullParameter(view, "view");
        IMShareUtils.LJI(targetInfo, view);
    }

    @Override // X.InterfaceC821540W4n
    public final void LJFF(List<? extends IMContact> totalContacts, List<? extends IMContact> contacts) {
        Intrinsics.checkNotNullParameter(totalContacts, "totalContacts");
        Intrinsics.checkNotNullParameter(contacts, "contacts");
        IMChatShareHelper.LIZ.getClass();
        IMChatShareHelper.LJIIIIZZ(contacts);
    }

    @Override // X.InterfaceC821540W4n
    public final List<C1082790eAs> LJJ(Aweme aweme, String enterForm) {
        List<C1082790eAs> listLIZIZ;
        Intrinsics.checkNotNullParameter(enterForm, "enterForm");
        C1844780xzt c1844780xztLIZ = C1845010y0G.LIZ();
        if (c1844780xztLIZ != null && (listLIZIZ = c1844780xztLIZ.LIZIZ()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listLIZIZ) {
                if (((C1082790eAs) obj).LIZ() != 1 || PlatformAbility.LIZIZ.getFlowBiz().LJ(aweme, enterForm)) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        }
        return null;
    }
}
