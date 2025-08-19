package X;

import com.bytedance.android.live.base.model.ModelUtilsKt;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.google.gson.annotations.SerializedName;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0ADU, reason: invalid class name */
/* loaded from: classes51.dex */
public abstract class C0ADU extends AbstractC2434109Yy implements C0ADV {
    public long absTimeStamp;

    @IgnoreProtoFieldCheck
    @SerializedName("user")
    public User mFromUser;

    @IgnoreProtoFieldCheck
    @SerializedName("to_user")
    public User mToUser;

    @IgnoreProtoFieldCheck
    @SerializedName("log_id")
    public String mLogId = "";
    public final Map<Integer, Long> timeStampMap = new HashMap();

    public IBaseUser getFromUser() {
        return this.mFromUser;
    }

    public long getGiftTimeStamp() {
        return this.absTimeStamp;
    }

    public String getLogId() {
        return this.mLogId;
    }

    public Map<Integer, Long> getMaps() {
        return this.timeStampMap;
    }

    public long getTimeStamp() {
        return this.absTimeStamp;
    }

    public IBaseUser getToUser() {
        return this.mToUser;
    }

    public void setGiftTimeStamp(long j) {
        this.absTimeStamp = j;
    }

    public void setLogId(String str) {
        this.mLogId = str;
    }

    public void setTimeStamp(long j) {
        this.absTimeStamp = j;
    }

    public void setMaps(Map<Integer, Long> map) {
        this.timeStampMap.putAll(map);
    }

    public void setFromUser(IBaseUser iBaseUser) {
        this.mFromUser = (User) ModelUtilsKt.LIZ(User.class, iBaseUser);
    }

    public void setToUser(IBaseUser iBaseUser) {
        this.mToUser = (User) ModelUtilsKt.LIZ(User.class, iBaseUser);
    }

    public Long getStampByIndex(int i) {
        if (this.timeStampMap.containsKey(Integer.valueOf(i))) {
            return this.timeStampMap.get(Integer.valueOf(i));
        }
        return -1L;
    }

    public void setTimeStampMap(int i, long j) {
        this.timeStampMap.put(Integer.valueOf(i), Long.valueOf(j));
    }
}
