package X;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;

/* renamed from: X.059L, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C059L {

    @SerializedName("ban_rule")
    public String LIZ = "<font color=#8A8B91>近期内有过违规记录（如14天内有过直播中断及封禁、30天内曾被回收电脑直播权限等），请继续遵守《抖音社区自律公约》和《直播行为规范》，当你无违规记录超过上述对应处置周期后可再次申请电脑直播权限。如有疑问，可前往反馈入口咨询。</font>";

    @SerializedName("fans_rule")
    public ArrayList<String> LIZIZ;

    public final String LIZ() {
        return this.LIZ;
    }

    public final ArrayList<String> LIZIZ() {
        return this.LIZIZ;
    }

    public C059L() {
        ArrayList<String> arrayList = new ArrayList<>();
        arrayList.add("<font color=#8A8B91>1. 单app粉丝数统计以上述数据为准；</font><font color=#FE8099>部分抖音app内展示粉丝数目为与抖音账号绑定的各app累计粉丝数值。<font/>");
        arrayList.add("<font color=#8A8B91>2. 若其他app粉丝数达到1000，也可使用其他app账号登录。</font>");
        this.LIZIZ = arrayList;
    }
}
