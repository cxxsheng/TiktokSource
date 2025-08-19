package X;

import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.live.FansStruct;
import com.ss.android.ugc.aweme.feed.model.live.LiveRoomStruct;
import com.ss.android.ugc.aweme.feed.model.live.RoomFeedCellStruct;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Feu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C399610Feu {

    @SerializedName("room")
    public final LiveRoomStruct LIZ;

    @SerializedName("tag")
    public final String LIZIZ;

    @SerializedName("tag_id")
    public final Long LIZJ;

    @SerializedName("distance")
    public final String LIZLLL;

    @SerializedName("icon")
    public final UrlModel LJ;

    @SerializedName("type")
    public final Integer LJFF;

    @SerializedName("fans_struct")
    public final FansStruct LJI;

    @SerializedName("rawdata")
    public final String LJII;

    @SerializedName("vs_distribute_type")
    public final Integer LJIIIIZZ;

    @SerializedName("libfinsert_task_id")
    public final String LJIIIZ;

    @SerializedName("preview_video_status")
    public final Integer LJIIJ;
    public RoomFeedCellStruct LJIIJJI;
    public IRoom LJIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C399610Feu)) {
            return false;
        }
        C399610Feu c399610Feu = (C399610Feu) obj;
        return Intrinsics.areEqual(this.LIZ, c399610Feu.LIZ) && Intrinsics.areEqual(this.LIZIZ, c399610Feu.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c399610Feu.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c399610Feu.LIZLLL) && Intrinsics.areEqual(this.LJ, c399610Feu.LJ) && Intrinsics.areEqual(this.LJFF, c399610Feu.LJFF) && Intrinsics.areEqual(this.LJI, c399610Feu.LJI) && Intrinsics.areEqual(this.LJII, c399610Feu.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c399610Feu.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c399610Feu.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c399610Feu.LJIIJ);
    }

    public final int hashCode() {
        LiveRoomStruct liveRoomStruct = this.LIZ;
        int iHashCode = (liveRoomStruct == null ? 0 : liveRoomStruct.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Long l = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        UrlModel urlModel = this.LJ;
        int iHashCode5 = (iHashCode4 + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        Integer num = this.LJFF;
        int iHashCode6 = (iHashCode5 + (num == null ? 0 : num.hashCode())) * 31;
        FansStruct fansStruct = this.LJI;
        int iHashCode7 = (iHashCode6 + (fansStruct == null ? 0 : fansStruct.hashCode())) * 31;
        String str3 = this.LJII;
        int iHashCode8 = (iHashCode7 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num2 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str4 = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num3 = this.LJIIJ;
        return iHashCode10 + (num3 != null ? num3.hashCode() : 0);
    }

    public final String toString() {
        return "FamiliarFeedRoomCellStruct(room=" + this.LIZ + ", tag=" + this.LIZIZ + ", tagId=" + this.LIZJ + ", distance=" + this.LIZLLL + ", icon=" + this.LJ + ", type=" + this.LJFF + ", fansStruct=" + this.LJI + ", rawRoom=" + this.LJII + ", vsDistributeType=" + this.LJIIIIZZ + ", insertTaskId=" + this.LJIIIZ + ", previewVideoStatus=" + this.LJIIJ + ')';
    }

    public final String LIZIZ() {
        return this.LJII;
    }

    public C399610Feu() {
        this(null, null, null, null, null, 0, null, null, 0, null, 0);
    }

    public final IRoom LIZJ() {
        Object objCreateFailure;
        if (this.LJIIL == null) {
            try {
                this.LJIIL = (IRoom) C09E0.LIZ().fromJson(this.LJII, IRoom.class);
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.be.fam8", "grostr5", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Result.m1869exceptionOrNullimpl(objCreateFailure);
        }
        return this.LJIIL;
    }

    public final RoomFeedCellStruct LIZ() {
        long jLongValue;
        int iIntValue;
        if (this.LJIIJJI == null) {
            try {
                RoomFeedCellStruct roomFeedCellStruct = new RoomFeedCellStruct();
                roomFeedCellStruct.room = this.LIZ;
                roomFeedCellStruct.tag = this.LIZIZ;
                Long l = this.LIZJ;
                if (l != null) {
                    jLongValue = l.longValue();
                } else {
                    jLongValue = 0;
                }
                roomFeedCellStruct.tagId = jLongValue;
                roomFeedCellStruct.distance = this.LIZLLL;
                roomFeedCellStruct.icon = this.LJ;
                Integer num = this.LJFF;
                int iIntValue2 = 0;
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = 0;
                }
                roomFeedCellStruct.type = iIntValue;
                roomFeedCellStruct.mFansStruct = this.LJI;
                roomFeedCellStruct.rawRoom = LIZJ();
                Integer num2 = this.LJIIIIZZ;
                if (num2 != null) {
                    iIntValue2 = num2.intValue();
                }
                roomFeedCellStruct.vsDistributeType = iIntValue2;
                roomFeedCellStruct.insertTaskId = this.LJIIIZ;
                this.LJIIJJI = roomFeedCellStruct;
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.be.fam8", "gasrofecelstr5", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        RoomFeedCellStruct roomFeedCellStruct2 = this.LJIIJJI;
        if (roomFeedCellStruct2 == null) {
            return new RoomFeedCellStruct();
        }
        return roomFeedCellStruct2;
    }

    public C399610Feu(LiveRoomStruct liveRoomStruct, String str, Long l, String str2, UrlModel urlModel, Integer num, FansStruct fansStruct, String str3, Integer num2, String str4, Integer num3) {
        this.LIZ = liveRoomStruct;
        this.LIZIZ = str;
        this.LIZJ = l;
        this.LIZLLL = str2;
        this.LJ = urlModel;
        this.LJFF = num;
        this.LJI = fansStruct;
        this.LJII = str3;
        this.LJIIIIZZ = num2;
        this.LJIIIZ = str4;
        this.LJIIJ = num3;
    }
}
