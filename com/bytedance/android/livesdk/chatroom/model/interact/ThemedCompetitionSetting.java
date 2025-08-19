package com.bytedance.android.livesdk.chatroom.model.interact;

import X.C07WH;
import X.C0A2Z;
import X.C0AHQ;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2508709la;
import X.C260330A2a;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.ThemedCompetitionSetting")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class ThemedCompetitionSetting extends FlexModelBase<IThemedCompetitionSetting> implements IThemedCompetitionSetting, InterfaceC2508409lX, C07WH {
    public static final C2508709la Companion = new C2508709la();
    public static final InterfaceC21248117ym<ThemedCompetitionSetting> META;
    public static final InterfaceC21252217zR meta_can_edit_score;
    public static final InterfaceC21252217zR meta_custom_theme;
    public static final InterfaceC21252217zR meta_judges_open_id_list;
    public static final InterfaceC21252217zR meta_judges_user_id_list;
    public static final InterfaceC21252217zR meta_max_judges_count;
    public static final InterfaceC21252217zR meta_max_score;
    public static final InterfaceC21252217zR meta_max_win_count;
    public static final InterfaceC21252217zR meta_selection_type;
    public static final InterfaceC21252217zR meta_server_theme_list;
    public static final InterfaceC21252217zR meta_theme;
    public static final InterfaceC21252217zR meta_theme_type;
    public static final InterfaceC21252217zR meta_win_count;
    public final C0AHQ canEditScore$delegate;
    public final C0AHQ customTheme$delegate;
    public final C0AHQ judgesAwemeIdList$delegate;
    public final C0AHQ judgesOpenIdList$delegate;
    public final C0AHQ maxJudgesCount$delegate;
    public final C0AHQ maxScore$delegate;
    public final C0AHQ maxWinCount$delegate;
    public final C0AHQ selectionType$delegate;
    public final C0AHQ serverThemeList$delegate;
    public final C0AHQ theme$delegate;
    public final C0AHQ themeType$delegate;
    public final C0AHQ winCount$delegate;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ThemedCompetitionSetting(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        getDataNode().initWith(reader, META);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IThemedCompetitionSetting
    public boolean getCanEditScore() {
        return ((Boolean) getDataNode().get(meta_can_edit_score, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IThemedCompetitionSetting
    public String getCustomTheme() {
        return (String) getDataNode().get(meta_custom_theme, "");
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IThemedCompetitionSetting
    public long getMaxJudgesCount() {
        return ((Long) getDataNode().get(meta_max_judges_count, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IThemedCompetitionSetting
    public long getMaxScore() {
        return ((Long) getDataNode().get(meta_max_score, 100L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IThemedCompetitionSetting
    public long getMaxWinCount() {
        return ((Long) getDataNode().get(meta_max_win_count, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IThemedCompetitionSetting
    public String getTheme() {
        return (String) getDataNode().get(meta_theme, "");
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IThemedCompetitionSetting
    public long getWinCount() {
        return ((Long) getDataNode().get(meta_win_count, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IThemedCompetitionSetting
    public void setSelectionType(int i) {
        getDataNode().set(meta_selection_type, Integer.valueOf(i));
    }

    public ThemedCompetitionSetting() {
        super(IThemedCompetitionSetting.class);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IThemedCompetitionSetting
    public List<Long> getJudgesAwemeIdList() {
        return (List) getDataNode().get(meta_judges_user_id_list, CollectionsKt__CollectionsKt.emptyList());
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IThemedCompetitionSetting
    public List<String> getJudgesOpenIdList() {
        return (List) getDataNode().get(meta_judges_open_id_list, CollectionsKt__CollectionsKt.emptyList());
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IThemedCompetitionSetting
    public int getSelectionType() {
        return ((Integer) getDataNode().get(meta_selection_type, Integer.valueOf(SelectionType.UNKNOWN.getValue()))).intValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IThemedCompetitionSetting
    public List<String> getServerThemeList() {
        return (List) getDataNode().get(meta_server_theme_list, CollectionsKt__CollectionsKt.emptyList());
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IThemedCompetitionSetting
    public int getThemeType() {
        return ((Integer) getDataNode().get(meta_theme_type, Integer.valueOf(ThemeType.UNKNOWN.getValue()))).intValue();
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("theme", 1, c260390A2g, null);
        meta_theme = c21247917yk;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("theme_type", 2, c260330A2a, null);
        meta_theme_type = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("selection_type", 3, c260330A2a, null);
        meta_selection_type = c21247917yk3;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk("win_count", 4, c0a2z, null);
        meta_win_count = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("judges_user_id_list", 5, new C1607280rop(c0a2z), null);
        meta_judges_user_id_list = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("judges_open_id_list", 5000, new C1607280rop(c260390A2g), null);
        meta_judges_open_id_list = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("max_judges_count", 6, c0a2z, null);
        meta_max_judges_count = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("max_win_count", 7, c0a2z, null);
        meta_max_win_count = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("server_theme_list", 8, new C1607280rop(c260390A2g), null);
        meta_server_theme_list = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("custom_theme", 9, c260390A2g, null);
        meta_custom_theme = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("max_score", 10, c0a2z, null);
        meta_max_score = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("can_edit_score", 11, C260360A2d.LIZJ, null);
        meta_can_edit_score = c21247917yk12;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk4, c21247917yk9, c21247917yk5, c21247917yk11, c21247917yk10, c21247917yk, c21247917yk6, c21247917yk8, c21247917yk12, c21247917yk2, c21247917yk7};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ThemedCompetitionSetting.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.ThemedCompetitionSetting");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 12);
        META = new C21247817yj(ThemedCompetitionSetting.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
