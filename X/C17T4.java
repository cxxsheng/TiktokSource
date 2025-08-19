package X;

import com.bytedance.android.livesdk.chatroom.model.ILuckyBoxReceiveResult;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17T4, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17T4 {

    @SerializedName("box_id")
    public final String LIZ;

    @SerializedName("box_status")
    public final int LIZIZ;

    @SerializedName("box_type")
    public final int LIZJ;

    @SerializedName("coin_count")
    public final int LIZLLL;

    @SerializedName("sender")
    public final C17T3 LJ;

    @SerializedName("description_list")
    public final List<C21075217Sp> LJFF;

    @SerializedName("activity_id")
    public final String LJI;

    @SerializedName("business_type")
    public final long LJII;

    @SerializedName("count_down")
    public final String LJIIIIZZ;

    @SerializedName("delay_time")
    public final String LJIIIZ;

    @SerializedName("send_time")
    public final String LJIIJ;

    @SerializedName("display_duration")
    public final String LJIIJJI;

    @SerializedName("available_time")
    public final String LJIIL;

    @SerializedName("expire_time")
    public final String LJIILIIL;

    @SerializedName("join_frozen_duration")
    public final String LJIILJJIL;

    @SerializedName("receive_result")
    public final ILuckyBoxReceiveResult.LuckyBoxResult LJIILL;

    @SerializedName("is_show_result")
    public final String LJIILLIIL;

    @SerializedName("is_show_surprise_result")
    public final String LJIIZILJ;

    @SerializedName("detail")
    public final String LJIJ;

    @SerializedName("biz_extra")
    public final String LJIJI;

    public C17T4(String id, int i, int i2, int i3, C17T3 sender, List<C21075217Sp> descriptionList, String activityId, long j, String countDown, String waitDuration, String sendTime, String displayDuration, String availableTime, String expireTime, String joinFrozenDuration, ILuckyBoxReceiveResult.LuckyBoxResult luckyBoxResult, String isShowResult, String isShowSurpriseResult, String str, String str2) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(sender, "sender");
        Intrinsics.checkNotNullParameter(descriptionList, "descriptionList");
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        Intrinsics.checkNotNullParameter(countDown, "countDown");
        Intrinsics.checkNotNullParameter(waitDuration, "waitDuration");
        Intrinsics.checkNotNullParameter(sendTime, "sendTime");
        Intrinsics.checkNotNullParameter(displayDuration, "displayDuration");
        Intrinsics.checkNotNullParameter(availableTime, "availableTime");
        Intrinsics.checkNotNullParameter(expireTime, "expireTime");
        Intrinsics.checkNotNullParameter(joinFrozenDuration, "joinFrozenDuration");
        Intrinsics.checkNotNullParameter(isShowResult, "isShowResult");
        Intrinsics.checkNotNullParameter(isShowSurpriseResult, "isShowSurpriseResult");
        this.LIZ = id;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = i3;
        this.LJ = sender;
        this.LJFF = descriptionList;
        this.LJI = activityId;
        this.LJII = j;
        this.LJIIIIZZ = countDown;
        this.LJIIIZ = waitDuration;
        this.LJIIJ = sendTime;
        this.LJIIJJI = displayDuration;
        this.LJIIL = availableTime;
        this.LJIILIIL = expireTime;
        this.LJIILJJIL = joinFrozenDuration;
        this.LJIILL = luckyBoxResult;
        this.LJIILLIIL = isShowResult;
        this.LJIIZILJ = isShowSurpriseResult;
        this.LJIJ = str;
        this.LJIJI = str2;
    }
}
