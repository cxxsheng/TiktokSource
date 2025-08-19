package com.bytedance.android.live.liveinteract.multiscene;

import X.C07WH;
import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2596709zm;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.chatroom.model.interact.IRoomBattleThemeParam;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class RoomBattleThemeParam extends FlexModelBase<IRoomBattleThemeParam> implements IRoomBattleThemeParam, InterfaceC2508409lX, C07WH {
    public static final C2596709zm Companion = new C2596709zm();
    public static final InterfaceC21248117ym<RoomBattleThemeParam> META;
    public static final InterfaceC21252217zR meta_theme_description;
    public static final InterfaceC21252217zR meta_theme_id;
    public static final InterfaceC21252217zR meta_theme_title;
    public static final InterfaceC21252217zR meta_theme_type;

    @SerializedName("theme_description")
    public String themeDescription;

    @SerializedName("theme_id")
    public long themeId;

    @SerializedName("theme_title")
    public String themeTitle;

    @SerializedName("theme_type")
    public int themeType;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RoomBattleThemeParam(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        getDataNode().initWith(reader, META);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IRoomBattleThemeParam
    public String getThemeDescription() {
        return (String) getDataNode().get(meta_theme_description, null);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IRoomBattleThemeParam
    public long getThemeId() {
        return ((Long) getDataNode().get(meta_theme_id, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IRoomBattleThemeParam
    public String getThemeTitle() {
        return (String) getDataNode().get(meta_theme_title, null);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IRoomBattleThemeParam
    public void setThemeDescription(String str) {
        getDataNode().set(meta_theme_description, str);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IRoomBattleThemeParam
    public void setThemeId(long j) {
        getDataNode().set(meta_theme_id, Long.valueOf(j));
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IRoomBattleThemeParam
    public void setThemeTitle(String str) {
        getDataNode().set(meta_theme_title, str);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IRoomBattleThemeParam
    public void setThemeType(int i) {
        getDataNode().set(meta_theme_type, Integer.valueOf(i));
    }

    public RoomBattleThemeParam() {
        super(IRoomBattleThemeParam.class);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IRoomBattleThemeParam
    public int getThemeType() {
        return ((Integer) getDataNode().get(meta_theme_type, Integer.valueOf(RoomBattleThemeType.UNKNOWN.getValue()))).intValue();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RoomBattleThemeParam(themeId=");
        sb.append(getThemeId());
        sb.append(", themeType=");
        sb.append(getThemeType());
        sb.append(", themeTitle=");
        sb.append(getThemeTitle());
        sb.append(", themeDescription=");
        sb.append(getThemeDescription());
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("theme_id", 1, C0A2Z.LIZJ, null);
        meta_theme_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("theme_type", 2, C260330A2a.LIZJ, null);
        meta_theme_type = c21247917yk2;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("theme_title", 3, c260390A2g, null);
        meta_theme_title = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("theme_description", 4, c260390A2g, null);
        meta_theme_description = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk4, c21247917yk2, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(RoomBattleThemeParam.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.RoomBattleThemeParam");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247817yj(RoomBattleThemeParam.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
