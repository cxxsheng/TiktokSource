package com.bytedance.android.live.effect.sticker.api;

import X.C1430760nE7;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes13.dex */
public interface LiveEffectApi {
    @POST("/webcast/room/aigc_effect_background/task/check")
    Observable<C1430760nE7<CheckAigcBackgroundImageGenerateTaskByTaskIDResponse, Extra>> checkAigcBackgroundImageGenerateTaskByTaskID(@Query("task_id") String str);

    @POST("/webcast/room/aigc_effect_background/task/list")
    Observable<C1430760nE7<CheckAigcBackgroundImageGenerateTaskListByEffectIDResponse, Extra>> checkAigcBackgroundImageGenerateTaskListByEffectID(@Query("effect_id") String str);

    @POST("/webcast/room/aigc_effect_background/task/generate")
    Observable<C1430760nE7<CommitAigcBackgroundImageGenerateTaskResponse, Extra>> commitAigcBackgroundImageGenerateTask(@Query("effect_id") long j, @Query("prompt") String str, @Query("prompt_model") String str2, @Query("req_key") String str3);

    @POST("/webcast/room/interact_effect/query/")
    Observable<C1430760nE7<GetInteractStickerInfoResponse, Extra>> getInteractStickerInfo(@Query("room_id") long j, @Query("anchor_id") String str, @Query("rules") String str2, @Query("effect_id") long j2);

    @POST("/webcast/room/interact_effect/init/")
    Observable<C1430760nE7<NotifyInteractStickerInUseResponse, Extra>> notifyInteractStickerInUse(@Query("room_id") long j, @Query("anchor_id") String str, @Query("rules") String str2, @Query("effect_id") long j2);

    @POST("/webcast/room/interact_effect/update/")
    Observable<C1430760nE7<Object, Extra>> updateAnchorEffectStatus(@Query("room_id") long j, @Query("type") long j2, @Query("panel") String str, @Query("stickers") String str2);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class AigcTaskStatus {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ AigcTaskStatus[] $VALUES;
        public static final AigcTaskStatus FINISH;
        public static final AigcTaskStatus RUNNING;
        public final int value;

        public static EnumEntries<AigcTaskStatus> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static AigcTaskStatus[] values() {
            return (AigcTaskStatus[]) $VALUES.clone();
        }

        static {
            AigcTaskStatus aigcTaskStatus = new AigcTaskStatus("RUNNING", 0, 1);
            RUNNING = aigcTaskStatus;
            AigcTaskStatus aigcTaskStatus2 = new AigcTaskStatus("FINISH", 1, 2);
            FINISH = aigcTaskStatus2;
            AigcTaskStatus[] aigcTaskStatusArr = {aigcTaskStatus, aigcTaskStatus2};
            $VALUES = aigcTaskStatusArr;
            $ENTRIES = EnumEntriesKt.enumEntries(aigcTaskStatusArr);
        }

        public static AigcTaskStatus valueOf(String str) {
            return (AigcTaskStatus) Enum.valueOf(AigcTaskStatus.class, str);
        }

        public AigcTaskStatus(String str, int i, int i2) {
            this.value = i2;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class UpdateAnchorEffectStatusType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ UpdateAnchorEffectStatusType[] $VALUES;
        public static final UpdateAnchorEffectStatusType OVERRIDE;
        public static final UpdateAnchorEffectStatusType RESET;
        public static final UpdateAnchorEffectStatusType UPDATE;
        public final long value;

        public static EnumEntries<UpdateAnchorEffectStatusType> getEntries() {
            return $ENTRIES;
        }

        public final long getValue() {
            return this.value;
        }

        public static UpdateAnchorEffectStatusType[] values() {
            return (UpdateAnchorEffectStatusType[]) $VALUES.clone();
        }

        static {
            UpdateAnchorEffectStatusType updateAnchorEffectStatusType = new UpdateAnchorEffectStatusType("UPDATE", 0, 1L);
            UPDATE = updateAnchorEffectStatusType;
            UpdateAnchorEffectStatusType updateAnchorEffectStatusType2 = new UpdateAnchorEffectStatusType("RESET", 1, 2L);
            RESET = updateAnchorEffectStatusType2;
            UpdateAnchorEffectStatusType updateAnchorEffectStatusType3 = new UpdateAnchorEffectStatusType("OVERRIDE", 2, 3L);
            OVERRIDE = updateAnchorEffectStatusType3;
            UpdateAnchorEffectStatusType[] updateAnchorEffectStatusTypeArr = {updateAnchorEffectStatusType, updateAnchorEffectStatusType2, updateAnchorEffectStatusType3};
            $VALUES = updateAnchorEffectStatusTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(updateAnchorEffectStatusTypeArr);
        }

        public static UpdateAnchorEffectStatusType valueOf(String str) {
            return (UpdateAnchorEffectStatusType) Enum.valueOf(UpdateAnchorEffectStatusType.class, str);
        }

        public UpdateAnchorEffectStatusType(String str, int i, long j) {
            this.value = j;
        }
    }
}
