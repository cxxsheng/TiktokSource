package com.bytedance.android.livesdk.link.model.compat;

import X.C07WH;
import X.C0A2Z;
import X.C1607300ror;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2512209m9;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.livesdk.link.model.IMultiPKModeInfo;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class CompatMultiPKModeInfo extends FlexModelBase<IMultiPKModeInfo> implements IMultiPKModeInfo, InterfaceC2508409lX, C07WH {
    public static final C2512209m9 Companion = new C2512209m9();
    public static final InterfaceC21248117ym<CompatMultiPKModeInfo> META;
    public static final InterfaceC21252217zR meta_battle_config_setting;
    public static final InterfaceC21252217zR meta_mode_tab;
    public static final InterfaceC21252217zR meta_open_user_id_to_team_id;
    public static final InterfaceC21252217zR meta_switch_source;
    public static final InterfaceC21252217zR meta_user_id_to_team_id;
    public static final InterfaceC21252217zR meta_version;

    @SerializedName("user_id_to_team_id")
    public final Map<Long, Long> _userIdToTeamId;

    @SerializedName("open_user_id_to_team_id")
    public final Map<String, Long> _userOpenIdToTeamId;

    @SerializedName("battle_config_setting")
    public final String battleConfigSettingStr;

    @SerializedName("mode_tab")
    public final int modeTab;

    @SerializedName("switch_source")
    public final int switchSource;

    @SerializedName("version")
    public final long version;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CompatMultiPKModeInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        getDataNode().initWith(reader, META);
    }

    @Override // com.bytedance.android.livesdk.link.model.IMultiPKModeInfo
    public String getBattleConfigSettingStr() {
        return (String) getDataNode().get(meta_battle_config_setting, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IMultiPKModeInfo
    public int getModeTab() {
        return ((Integer) getDataNode().get(meta_mode_tab, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IMultiPKModeInfo
    public int getSwitchSource() {
        return ((Integer) getDataNode().get(meta_switch_source, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IMultiPKModeInfo
    public long getVersion() {
        return ((Long) getDataNode().get(meta_version, 0L)).longValue();
    }

    public final Map<Long, Long> get_userIdToTeamId() {
        return (Map) getDataNode().get(meta_user_id_to_team_id, new LinkedHashMap());
    }

    public final Map<String, Long> get_userOpenIdToTeamId() {
        return (Map) getDataNode().get(meta_open_user_id_to_team_id, new LinkedHashMap());
    }

    public CompatMultiPKModeInfo() {
        super(IMultiPKModeInfo.class);
    }

    @Override // com.bytedance.android.livesdk.link.model.IMultiPKModeInfo
    public Map<String, Long> getRevUserIdToTeamId() {
        return UserIdCompat.Companion.userIdKeys(get_userIdToTeamId(), get_userOpenIdToTeamId());
    }

    static {
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("mode_tab", 1, c260330A2a, null);
        meta_mode_tab = c21247917yk;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("version", 3, c0a2z, null);
        meta_version = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("switch_source", 4, c260330A2a, null);
        meta_switch_source = c21247917yk3;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk("battle_config_setting", 6, c260390A2g, null);
        meta_battle_config_setting = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("open_user_id_to_team_id", 5000, new C1607300ror(c260390A2g, c0a2z), null);
        meta_open_user_id_to_team_id = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("user_id_to_team_id", 2, new C1607300ror(c0a2z, c0a2z), null);
        meta_user_id_to_team_id = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk5, c21247917yk4, c21247917yk, c21247917yk2, c21247917yk6};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(CompatMultiPKModeInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.MultiPKModeInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247817yj(CompatMultiPKModeInfo.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
