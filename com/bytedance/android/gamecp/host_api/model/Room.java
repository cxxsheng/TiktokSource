package com.bytedance.android.gamecp.host_api.model;

import X.C19776212Iz;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2549409s9;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import X.InterfaceC264890AJo;
import Y.AObjectS332S0100000_43;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.host_api.model.toolbar.LiveToolbarData;
import com.bytedance.android.gamecp.host_api.model.toolbar.RoomGameData;
import com.bytedance.android.gamecp.host_api.model.toolbar.ToolbarComponentData;
import com.bytedance.android.gamecp.host_api.model.toolbar.ToolbarGameInfo;
import com.bytedance.android.gamecp.host_api.model.user.User;
import com.bytedance.android.gamecp.host_api.util.gson.GsonHelper;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.google.gson.reflect.TypeToken;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

@ProtoMessage("webcast.data.Room")
/* loaded from: classes51.dex */
public final class Room implements InterfaceC264890AJo, InterfaceC2508409lX {
    public static final C2549409s9 Companion = new Object() { // from class: X.09s9
    };
    public static final InterfaceC21248117ym<Room> META;
    public static final InterfaceC21252217zR meta_game_data;
    public static final InterfaceC21252217zR meta_toolbar_data;

    @SerializedName("game_data")
    public RoomGameData _roomGameData;

    @SerializedName("toolbar_data")
    public LiveToolbarData _toolbarData;
    public transient FlexDataNode dataNode;
    public long diggCount;
    public List<ToolbarGameInfo> gameInfoList;
    public Long hasGamePromote;
    public GameImageBundler iconBundle;
    public Long id;
    public String idStr;
    public Boolean isScreenRecord;

    @IgnoreProtoFieldCheck
    @SerializedName("message")
    public String message;
    public User owner;
    public String ownerUserId;
    public String promoteInstanceId;

    @IgnoreProtoFieldCheck
    @SerializedName("prompts")
    public String prompts;
    public String requestId;
    public Long roomId;
    public String streamUrl;
    public int userCount;

    public static /* synthetic */ void getDataNode$annotations() {
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final RoomGameData getRoomGameData() {
        return this._roomGameData;
    }

    public final LiveToolbarData getToolbarData() {
        return this._toolbarData;
    }

    public final RoomGameData get_roomGameData() {
        return this._roomGameData;
    }

    public final LiveToolbarData get_toolbarData() {
        return this._toolbarData;
    }

    public final void setRoomGameData(RoomGameData roomGameData) {
        this._roomGameData = roomGameData;
    }

    public final void setToolbarData(LiveToolbarData liveToolbarData) {
        this._toolbarData = liveToolbarData;
    }

    public final void set_roomGameData(RoomGameData roomGameData) {
        this._roomGameData = roomGameData;
    }

    public final void set_toolbarData(LiveToolbarData liveToolbarData) {
        this._toolbarData = liveToolbarData;
    }

    public final long getDiggCount() {
        return this.diggCount;
    }

    public final Long getHasGamePromote() {
        return this.hasGamePromote;
    }

    public final String getIdStr() {
        return this.idStr;
    }

    public final String getMessage() {
        return this.message;
    }

    public final User getOwner() {
        return this.owner;
    }

    public final String getOwnerUserId() {
        return this.ownerUserId;
    }

    public final String getPromoteInstanceId() {
        return this.promoteInstanceId;
    }

    public final String getPrompts() {
        return this.prompts;
    }

    public final String getRequestId() {
        return this.requestId;
    }

    public final Long getRoomId() {
        return this.roomId;
    }

    public final String getStreamUrl() {
        return this.streamUrl;
    }

    public final int getUserCount() {
        return this.userCount;
    }

    public final Boolean isScreenRecord() {
        return this.isScreenRecord;
    }

    public final List<ToolbarGameInfo> getGameInfoList() {
        if (this.gameInfoList == null) {
            parseToolbarData();
        }
        return this.gameInfoList;
    }

    public final GameImageBundler getIconBundle() {
        if (this.iconBundle == null) {
            initGameImageBundler();
        }
        return this.iconBundle;
    }

    public long getId() {
        Long l = this.id;
        if (l != null) {
            return l.longValue();
        }
        return 0L;
    }

    public final ToolbarGameInfo getIntroducingGame() {
        List<ToolbarGameInfo> gameInfoList = getGameInfoList();
        Object obj = null;
        if (gameInfoList == null) {
            return null;
        }
        Iterator<T> it = gameInfoList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((ToolbarGameInfo) next).g) {
                obj = next;
                break;
            }
        }
        return (ToolbarGameInfo) obj;
    }

    public Room() {
        this.id = 0L;
        this.hasGamePromote = 0L;
        this.roomId = 0L;
        this.ownerUserId = "0";
        this.userCount = -1;
        this.diggCount = -1L;
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.09s9] */
    static {
        C21247917yk c21247917yk = new C21247917yk("toolbar_data", 205, new C21247617yh("webcast.data.ToolBarData"), AFLambdaS301S0000000_5.get$arr$(98));
        meta_toolbar_data = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("game_data", 307, new C21247617yh("webcast.data.RoomGameData"), AFLambdaS301S0000000_5.get$arr$(97));
        meta_game_data = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(Room.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.Room");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(Room.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    private final void initGameImageBundler() {
        String str;
        JSONObject jSONObjectOptJSONObject;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        try {
            if (!isGameCPRoom()) {
                return;
            }
            ToolbarGameInfo introducingGame = getIntroducingGame();
            if (introducingGame != null && (str = introducingGame.e) != null && (!StringsKt__StringsKt.isBlank(str)) && (jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("game_icon_bundler")) != null && (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject)) != null) {
                this.iconBundle = (GameImageBundler) new Gson().fromJson(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, GameImageBundler.class);
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.hos11.mo.roo3", "initGameImageBundler", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    private final void parseToolbarData() {
        List<ToolbarComponentData> toolbarDataList;
        JsonElement jsonElement;
        Object next;
        JsonObject asJsonObject;
        LiveToolbarData toolbarData = getToolbarData();
        if (toolbarData != null && (toolbarDataList = toolbarData.getToolbarDataList()) != null) {
            Iterator<T> it = toolbarDataList.iterator();
            while (true) {
                jsonElement = null;
                if (it.hasNext()) {
                    next = it.next();
                    if (((ToolbarComponentData) next).getId() == 5) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            ToolbarComponentData toolbarComponentData = (ToolbarComponentData) next;
            if (toolbarComponentData != null) {
                try {
                    JsonElement jsonElement2 = C19776212Iz.LIZLLL.parse(toolbarComponentData.getExtraData());
                    if (jsonElement2 != null) {
                        asJsonObject = jsonElement2.getAsJsonObject();
                    } else {
                        asJsonObject = null;
                    }
                    Gson gson = GsonHelper.get();
                    if (asJsonObject != null) {
                        jsonElement = asJsonObject.get("game_info");
                    }
                    this.gameInfoList = (List) GsonHelper.get().fromJson(gson.toJson(jsonElement), new TypeToken<ArrayList<ToolbarGameInfo>>() { // from class: X.0AJn
                    }.getType());
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.g.hos11.mo.roo3", "patoo2d", "java/lang/Throwable", ProfileManager.VERSION);
                    this.gameInfoList = CollectionsKt__CollectionsKt.emptyList();
                }
            }
        }
    }

    public final boolean isGameCPRoom() {
        List<ToolbarComponentData> toolbarDataList;
        Long l = this.hasGamePromote;
        if (l != null && l.longValue() == 1) {
            return true;
        }
        LiveToolbarData toolbarData = getToolbarData();
        if (toolbarData == null || (toolbarDataList = toolbarData.getToolbarDataList()) == null) {
            return false;
        }
        if ((toolbarDataList instanceof Collection) && toolbarDataList.isEmpty()) {
            return false;
        }
        Iterator<T> it = toolbarDataList.iterator();
        while (it.hasNext()) {
            if (((ToolbarComponentData) it.next()).getId() == 5) {
                return true;
            }
        }
        return false;
    }

    public final void setDiggCount(long j) {
        this.diggCount = j;
    }

    public final void setGameInfoList(List<ToolbarGameInfo> list) {
        this.gameInfoList = list;
    }

    public final void setHasGamePromote(Long l) {
        this.hasGamePromote = l;
    }

    public final void setIconBundle(GameImageBundler gameImageBundler) {
        this.iconBundle = gameImageBundler;
    }

    public final void setId(Long l) {
        this.id = l;
    }

    public final void setIdStr(String str) {
        this.idStr = str;
    }

    public final void setMessage(String str) {
        this.message = str;
    }

    public final void setOwner(User user) {
        this.owner = user;
    }

    public final void setOwnerUserId(String str) {
        this.ownerUserId = str;
    }

    public final void setPromoteInstanceId(String str) {
        this.promoteInstanceId = str;
    }

    public final void setPrompts(String str) {
        this.prompts = str;
    }

    public final void setRequestId(String str) {
        this.requestId = str;
    }

    public final void setRoomId(Long l) {
        this.roomId = l;
    }

    public final void setScreenRecord(Boolean bool) {
        this.isScreenRecord = bool;
    }

    public final void setStreamUrl(String str) {
        this.streamUrl = str;
    }

    public final void setUserCount(int i) {
        this.userCount = i;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Room(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.id = 0L;
        this.hasGamePromote = 0L;
        this.roomId = 0L;
        this.ownerUserId = "0";
        this.userCount = -1;
        this.diggCount = -1L;
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
    }
}
