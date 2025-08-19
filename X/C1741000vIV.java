package X;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.emoji.aiemoji.AIEmojiModel;
import com.ss.android.ugc.aweme.emoji.clonex.CloneXEmojiManager;
import com.ss.android.ugc.aweme.emoji.elfemoji.ElfEmojiDataManager;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.page.self.SelfEmojiDataRepository;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.panel.EmoticonSourceManager;
import com.ss.android.ugc.aweme.emoji.experiment.ImAIEmojiExp;
import com.ss.android.ugc.aweme.emoji.smallemoji.online.OnlineSmallEmojiResManager;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import java.util.ArrayList;

/* renamed from: X.0vIV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1741000vIV {
    public static final C1741000vIV LIZIZ;
    public boolean LIZ = true;

    static {
        C1741000vIV c1741000vIV = C1741870vJu.LIZ;
        LIZIZ = C1741870vJu.LIZ;
    }

    public final void LIZJ() {
        PlatformAbility.LIZIZ.getLego().LJ(new C1743280vMB());
    }

    public final void LIZ() {
        SelfEmojiDataRepository selfEmojiDataRepository = SelfEmojiDataRepository.a;
        IMLog.i("SelfEmojiDataRepository", "EmoticonSourceManager 收藏表情数据清理");
        SelfEmojiDataRepository.b = -1;
        SelfEmojiDataRepository.l = null;
        SelfEmojiDataRepository.c = false;
        SelfEmojiDataRepository.d = -1;
        SelfEmojiDataRepository.e = false;
        SelfEmojiDataRepository.f9692m.clear();
        C1739990vGs.LIZ.clear();
        EmoticonSourceManager.LJFF.clear();
        ElfEmojiDataManager.LIZ.clear();
        ElfEmojiDataManager.LIZIZ.clear();
        synchronized (C1741020vIX.LIZ) {
            C1741020vIX.LIZIZ.clear();
            C1741020vIX.LIZJ.clear();
            C1741020vIX.LIZLLL.clear();
        }
        CloneXEmojiManager.a.getClass();
        CloneXEmojiManager.LIZ();
        C1741630vJW.LIZJ = false;
        if (ImAIEmojiExp.LIZ()) {
            AIEmojiModel.LIZLLL = -1;
            ((ArrayList) AIEmojiModel.LIZJ).clear();
        }
    }

    public final void LIZIZ() {
        String string = C1739920vGl.LIZ().LIZIZ.getString("last_login_user_id", "");
        BDNetworkTagContextProviderAdapter bDNetworkTagContextProviderAdapter = new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.emoji.core.AwemeEmojiManager$init$provider$1
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return 1;
            }
        };
        if (!TextUtils.equals(string, C1740940vIP.LIZJ()) || this.LIZ) {
            if (!PlatformAbility.LIZIZ.getAccount().isChildrenMode()) {
                OnlineSmallEmojiResManager.LJIILIIL.LJIILIIL(bDNetworkTagContextProviderAdapter);
            }
            SharedPreferences.Editor editorEdit = C1739920vGl.LIZ().LIZIZ.edit();
            String str = (String) C1740940vIP.LIZJ();
            str.toString();
            editorEdit.putString("last_login_user_id", str).commit();
            this.LIZ = false;
        }
    }
}
