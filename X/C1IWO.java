package X;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.1IWO, reason: invalid class name */
/* loaded from: classes50.dex */
public final class C1IWO {

    @SerializedName("name")
    public final String LIZ = "挑战";

    @SerializedName("join_desc")
    public final String LIZIZ = "加入挑战";

    @SerializedName("create_flash_mob")
    public final String LIZJ = "发起新挑战";

    @SerializedName("flash_mob_title_hint")
    public final String LIZLLL = "写下你发起的挑战";

    @SerializedName("default_random_topics")
    public final ArrayList<String> LJ = CollectionsKt__CollectionsKt.arrayListOf("晒出相册里最新一张照片", "说一件今天让你开心的事", "比比今天谁的宠物最粘人", "晒出最近拍的一个视频", "晒出你的今日穿搭", "发一张喝醉的照片", "你今天穿了什么鞋子", "说一件今天让你生气的事", "给此时此刻离你最近的人拍个照");

    @SerializedName("load_friends_count")
    public final int LJFF = 100;

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LJFF;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final ArrayList<String> LIZLLL() {
        return this.LJ;
    }
}
