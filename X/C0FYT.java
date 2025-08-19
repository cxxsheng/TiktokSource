package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomFeedData;
import com.google.gson.annotations.SerializedName;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.0FYT, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FYT {

    @SerializedName("operation_label")
    public C0FYU LIZ;

    @SerializedName("room")
    public Room LIZIZ;

    @SerializedName("feed_background_image")
    public ImageModel LIZLLL;

    @SerializedName("priority_display")
    public boolean LJFF;

    @SerializedName("schema")
    public String LIZJ = "";

    @SerializedName("module_name")
    public String LJ = "";

    public final C384960EwN LIZ() {
        String strValueOf;
        String str;
        String strLIZJ;
        String strLIZ;
        String str2;
        String str3;
        String nickName;
        Long lValueOf;
        User owner;
        RoomFeedData roomFeedData;
        String moduleTitle;
        User owner2;
        User owner3;
        ImageModel avatarMedium;
        List<String> urls;
        ImageModel cover;
        List<String> urls2;
        ImageModel imageModelLIZIZ;
        List<String> urls3;
        Room room = this.LIZIZ;
        String str4 = "";
        if (room == null || (strValueOf = String.valueOf(room.getId())) == null) {
            strValueOf = "";
        }
        C0FYU c0fyu = this.LIZ;
        if (c0fyu == null || (imageModelLIZIZ = c0fyu.LIZIZ()) == null || (urls3 = imageModelLIZIZ.getUrls()) == null || (str = (String) CollectionsKt___CollectionsKt.first((List) urls3)) == null) {
            str = "";
        }
        C0FYU c0fyu2 = this.LIZ;
        if (c0fyu2 == null || (strLIZJ = c0fyu2.LIZJ()) == null) {
            strLIZJ = "";
        }
        C0FYU c0fyu3 = this.LIZ;
        if (c0fyu3 == null || (strLIZ = c0fyu3.LIZ()) == null) {
            strLIZ = "4D03081A";
        }
        C384970EwO c384970EwO = new C384970EwO(str, strLIZJ, strLIZ);
        Room room2 = this.LIZIZ;
        if (room2 == null || (cover = room2.getCover()) == null || (urls2 = cover.getUrls()) == null || (str2 = (String) CollectionsKt___CollectionsKt.first((List) urls2)) == null) {
            str2 = "";
        }
        Room room3 = this.LIZIZ;
        if (room3 == null || (owner3 = room3.getOwner()) == null || (avatarMedium = owner3.getAvatarMedium()) == null || (urls = avatarMedium.getUrls()) == null || (str3 = (String) CollectionsKt___CollectionsKt.first((List) urls)) == null) {
            str3 = "";
        }
        Room room4 = this.LIZIZ;
        if (room4 == null || (owner2 = room4.getOwner()) == null || (nickName = owner2.getNickName()) == null) {
            nickName = "";
        }
        Room room5 = this.LIZIZ;
        if (room5 != null && (roomFeedData = room5.roomFeedData) != null && (moduleTitle = roomFeedData.getModuleTitle()) != null) {
            str4 = moduleTitle;
        }
        C0F0M c0f0m = new C0F0M(str3, nickName, str4);
        String str5 = this.LIZJ;
        boolean z = this.LJFF;
        HashMap map = new HashMap();
        map.put("module_name", this.LJ);
        Room room6 = this.LIZIZ;
        String userId = null;
        if (room6 != null) {
            lValueOf = Long.valueOf(room6.getId());
        } else {
            lValueOf = null;
        }
        map.put("room_id", String.valueOf(lValueOf));
        Room room7 = this.LIZIZ;
        if (room7 != null && (owner = room7.getOwner()) != null) {
            userId = owner.getUserId();
        }
        map.put("anchor_id", String.valueOf(userId));
        return new C384960EwN(strValueOf, c384970EwO, str2, c0f0m, str5, z, map);
    }
}
