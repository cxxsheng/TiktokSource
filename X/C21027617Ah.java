package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.revlink.impl.mergepk.pkbase.PkBaseDataContext;
import com.bytedance.android.live.revlink.impl.multianchor.feed.viewstate.FeedMultiPlayMode;
import com.bytedance.android.livesdk.link.model.IBattleConfigSetting;
import com.bytedance.android.livesdk.link.model.IBattleSelfSettingRate;
import com.bytedance.android.livesdk.link.model.IBattleTitleConfig;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Ah, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21027617Ah {
    public final C17AY LIZ;

    public C21027617Ah(C21031517Bu scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.LIZ = new C17AY(scope);
    }

    public static boolean LIZLLL(InterfaceC20910516lQ interfaceC20910516lQ) {
        IBattleConfigSetting battleConfigSetting;
        IBattleSelfSettingRate selfSettingRate;
        if (interfaceC20910516lQ == null || (battleConfigSetting = interfaceC20910516lQ.getBattleConfigSetting()) == null || (selfSettingRate = battleConfigSetting.getSelfSettingRate()) == null) {
            return false;
        }
        long pkValueType = selfSettingRate.getPkValueType();
        if (1 > pkValueType || pkValueType >= 100) {
            return false;
        }
        return true;
    }

    public static IImageModel LIZJ(C17D6 pkState, InterfaceC20910516lQ interfaceC20910516lQ) {
        IBattleTitleConfig punishConfig;
        Intrinsics.checkNotNullParameter(pkState, "pkState");
        if (interfaceC20910516lQ == null) {
            return null;
        }
        if (pkState instanceof C17D5) {
            IBattleTitleConfig titleConfig = interfaceC20910516lQ.getTitleConfig();
            if (titleConfig == null) {
                return null;
            }
            return titleConfig.getNewIcon();
        }
        if (!(pkState instanceof C17D4) || (punishConfig = interfaceC20910516lQ.getPunishConfig()) == null) {
            return null;
        }
        return punishConfig.getNewIcon();
    }

    public static String LIZIZ(C17D6 pkState, InterfaceC20910516lQ interfaceC20910516lQ) {
        String content;
        Intrinsics.checkNotNullParameter(pkState, "pkState");
        if (interfaceC20910516lQ == null) {
            return null;
        }
        if (pkState instanceof C17D5) {
            IBattleTitleConfig titleConfig = interfaceC20910516lQ.getTitleConfig();
            if (titleConfig == null) {
                return null;
            }
            return titleConfig.getContent();
        }
        if (!(pkState instanceof C17D4)) {
            return null;
        }
        IBattleTitleConfig punishConfig = interfaceC20910516lQ.getPunishConfig();
        if (punishConfig != null && (content = punishConfig.getContent()) != null && content.length() != 0) {
            return content;
        }
        C21000716zy c21000716zy = C21000716zy.LIZ;
        c21000716zy.getClass();
        return (String) C21000716zy.LJIIIIZZ.getValue(c21000716zy, C21000716zy.LIZIZ[6]);
    }

    public final FeedMultiPlayMode LIZ(InterfaceC20910516lQ interfaceC20910516lQ, Map<String, Long> map) {
        if (interfaceC20910516lQ == null) {
            return null;
        }
        IBattleConfigSetting battleConfigSetting = interfaceC20910516lQ.getBattleConfigSetting();
        if (battleConfigSetting != null && battleConfigSetting.getModType() == PkBaseDataContext.PKModType.Vote.getType()) {
            return FeedMultiPlayMode.VOTE;
        }
        IBattleConfigSetting battleConfigSetting2 = interfaceC20910516lQ.getBattleConfigSetting();
        if (battleConfigSetting2 != null && battleConfigSetting2.getModType() == PkBaseDataContext.PKModType.BreakThrough.getType()) {
            return FeedMultiPlayMode.BREAK_THROUGH;
        }
        this.LIZ.getClass();
        if (map != null && (!map.isEmpty())) {
            return FeedMultiPlayMode.TEAM_PK;
        }
        return FeedMultiPlayMode.PERSONAL_PK;
    }
}
