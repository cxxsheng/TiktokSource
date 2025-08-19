package com.bytedance.android.live.impl.utils.json;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class JsonItemHelper {
    public static final JsonItemHelper INSTANCE = new JsonItemHelper();

    /* loaded from: classes2.dex */
    public interface IJsonItem {
    }

    /* loaded from: classes2.dex */
    public static final class DefinitionItem implements IJsonItem {

        @SerializedName("date")
        public String date;

        @SerializedName("definition_duration")
        public List<Long> definitionDurationList;

        @SerializedName("definition_count")
        public List<Integer> definitionPvList;

        public final DefinitionItem copy(String str, List<Integer> list, List<Long> list2) {
            return new DefinitionItem(str, list, list2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof DefinitionItem)) {
                return false;
            }
            DefinitionItem definitionItem = (DefinitionItem) obj;
            return Intrinsics.areEqual(this.date, definitionItem.date) && Intrinsics.areEqual(this.definitionPvList, definitionItem.definitionPvList) && Intrinsics.areEqual(this.definitionDurationList, definitionItem.definitionDurationList);
        }

        public int hashCode() {
            String str = this.date;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            List<Integer> list = this.definitionPvList;
            int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
            List<Long> list2 = this.definitionDurationList;
            return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("DefinitionItem(date=");
            sb.append(this.date);
            sb.append(", definitionPvList=");
            sb.append(this.definitionPvList);
            sb.append(", definitionDurationList=");
            sb.append(this.definitionDurationList);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final String getDate() {
            return this.date;
        }

        public final List<Long> getDefinitionDurationList() {
            return this.definitionDurationList;
        }

        public final List<Integer> getDefinitionPvList() {
            return this.definitionPvList;
        }

        public DefinitionItem() {
            this("", CollectionsKt__CollectionsKt.mutableListOf(0, 0, 0, 0, 0), CollectionsKt__CollectionsKt.mutableListOf(0L, 0L, 0L, 0L, 0L));
        }

        public final void setDate(String str) {
            this.date = str;
        }

        public final void setDefinitionDurationList(List<Long> list) {
            this.definitionDurationList = list;
        }

        public final void setDefinitionPvList(List<Integer> list) {
            this.definitionPvList = list;
        }

        public DefinitionItem(String str, List<Integer> list, List<Long> list2) {
            this.date = str;
            this.definitionPvList = list;
            this.definitionDurationList = list2;
        }
    }

    public static final class EnterRoomDurationItem implements IJsonItem {

        @SerializedName("date")
        public String date;

        @SerializedName("enter_duration_sum")
        public long enterDurationSum;
        public int frequency;

        public final EnterRoomDurationItem copy(String str, long j, int i) {
            return new EnterRoomDurationItem(str, j, i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof EnterRoomDurationItem)) {
                return false;
            }
            EnterRoomDurationItem enterRoomDurationItem = (EnterRoomDurationItem) obj;
            return Intrinsics.areEqual(this.date, enterRoomDurationItem.date) && this.enterDurationSum == enterRoomDurationItem.enterDurationSum && this.frequency == enterRoomDurationItem.frequency;
        }

        public int hashCode() {
            String str = this.date;
            int iHashCode = str == null ? 0 : str.hashCode();
            long j = this.enterDurationSum;
            return (((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31) + this.frequency;
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("EnterRoomDurationItem(date=");
            sb.append(this.date);
            sb.append(", enterDurationSum=");
            sb.append(this.enterDurationSum);
            sb.append(", frequency=");
            sb.append(this.frequency);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final String getDate() {
            return this.date;
        }

        public final long getEnterDurationSum() {
            return this.enterDurationSum;
        }

        public final int getFrequency() {
            return this.frequency;
        }

        public EnterRoomDurationItem() {
            this("", 0L, 0);
        }

        public final void setDate(String str) {
            this.date = str;
        }

        public final void setEnterDurationSum(long j) {
            this.enterDurationSum = j;
        }

        public final void setFrequency(int i) {
            this.frequency = i;
        }

        public EnterRoomDurationItem(String str, long j, int i) {
            this.date = str;
            this.enterDurationSum = j;
            this.frequency = i;
        }
    }

    public static final class FirstFrameLoadDurationItem implements IJsonItem {

        @SerializedName("date")
        public String date;
        public int frequency;

        @SerializedName("load_duration_sum")
        public long loadDurationSum;

        public final FirstFrameLoadDurationItem copy(String str, long j, int i) {
            return new FirstFrameLoadDurationItem(str, j, i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof FirstFrameLoadDurationItem)) {
                return false;
            }
            FirstFrameLoadDurationItem firstFrameLoadDurationItem = (FirstFrameLoadDurationItem) obj;
            return Intrinsics.areEqual(this.date, firstFrameLoadDurationItem.date) && this.loadDurationSum == firstFrameLoadDurationItem.loadDurationSum && this.frequency == firstFrameLoadDurationItem.frequency;
        }

        public int hashCode() {
            String str = this.date;
            int iHashCode = str == null ? 0 : str.hashCode();
            long j = this.loadDurationSum;
            return (((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31) + this.frequency;
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("FirstFrameLoadDurationItem(date=");
            sb.append(this.date);
            sb.append(", loadDurationSum=");
            sb.append(this.loadDurationSum);
            sb.append(", frequency=");
            sb.append(this.frequency);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final String getDate() {
            return this.date;
        }

        public final int getFrequency() {
            return this.frequency;
        }

        public final long getLoadDurationSum() {
            return this.loadDurationSum;
        }

        public FirstFrameLoadDurationItem() {
            this("", 0L, 0);
        }

        public final void setDate(String str) {
            this.date = str;
        }

        public final void setFrequency(int i) {
            this.frequency = i;
        }

        public final void setLoadDurationSum(long j) {
            this.loadDurationSum = j;
        }

        public FirstFrameLoadDurationItem(String str, long j, int i) {
            this.date = str;
            this.loadDurationSum = j;
            this.frequency = i;
        }
    }

    public static final class FirstRoomPerformanceDataItem implements IJsonItem {

        @SerializedName("date")
        public String date;

        @SerializedName("first_room_performance_data")
        public JSONObject firstRoomPerformanceData;
        public int frequency;

        public final FirstRoomPerformanceDataItem copy(String str, JSONObject jSONObject, int i) {
            return new FirstRoomPerformanceDataItem(str, jSONObject, i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof FirstRoomPerformanceDataItem)) {
                return false;
            }
            FirstRoomPerformanceDataItem firstRoomPerformanceDataItem = (FirstRoomPerformanceDataItem) obj;
            return Intrinsics.areEqual(this.date, firstRoomPerformanceDataItem.date) && Intrinsics.areEqual(this.firstRoomPerformanceData, firstRoomPerformanceDataItem.firstRoomPerformanceData) && this.frequency == firstRoomPerformanceDataItem.frequency;
        }

        public int hashCode() {
            String str = this.date;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            JSONObject jSONObject = this.firstRoomPerformanceData;
            return ((iHashCode + (jSONObject != null ? jSONObject.hashCode() : 0)) * 31) + this.frequency;
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("FirstRoomPerformanceDataItem(date=");
            sb.append(this.date);
            sb.append(", firstRoomPerformanceData=");
            sb.append(this.firstRoomPerformanceData);
            sb.append(", frequency=");
            sb.append(this.frequency);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final String getDate() {
            return this.date;
        }

        public final JSONObject getFirstRoomPerformanceData() {
            return this.firstRoomPerformanceData;
        }

        public final int getFrequency() {
            return this.frequency;
        }

        public FirstRoomPerformanceDataItem() {
            this("", null, 0);
        }

        public final void setDate(String str) {
            this.date = str;
        }

        public final void setFirstRoomPerformanceData(JSONObject jSONObject) {
            this.firstRoomPerformanceData = jSONObject;
        }

        public final void setFrequency(int i) {
            this.frequency = i;
        }

        public FirstRoomPerformanceDataItem(String str, JSONObject jSONObject, int i) {
            this.date = str;
            this.firstRoomPerformanceData = jSONObject;
            this.frequency = i;
        }
    }

    /* loaded from: classes2.dex */
    public static final class GiftShowDateItem implements IJsonItem {

        @SerializedName("date")
        public String date;

        public final GiftShowDateItem copy(String str) {
            return new GiftShowDateItem(str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof GiftShowDateItem) && Intrinsics.areEqual(this.date, ((GiftShowDateItem) obj).date);
        }

        public int hashCode() {
            String str = this.date;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("GiftShowDateItem(date=");
            sb.append(this.date);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final String getDate() {
            return this.date;
        }

        public GiftShowDateItem() {
            this("");
        }

        public final void setDate(String str) {
            this.date = str;
        }

        public GiftShowDateItem(String str) {
            this.date = str;
        }
    }

    public static final class MiniWindowLoadDurationItem implements IJsonItem {

        @SerializedName("date")
        public String date;
        public int frequency;

        @SerializedName("load_duration_sum")
        public long loadDurationSum;

        public final MiniWindowLoadDurationItem copy(String str, long j, int i) {
            return new MiniWindowLoadDurationItem(str, j, i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MiniWindowLoadDurationItem)) {
                return false;
            }
            MiniWindowLoadDurationItem miniWindowLoadDurationItem = (MiniWindowLoadDurationItem) obj;
            return Intrinsics.areEqual(this.date, miniWindowLoadDurationItem.date) && this.loadDurationSum == miniWindowLoadDurationItem.loadDurationSum && this.frequency == miniWindowLoadDurationItem.frequency;
        }

        public int hashCode() {
            String str = this.date;
            int iHashCode = str == null ? 0 : str.hashCode();
            long j = this.loadDurationSum;
            return (((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31) + this.frequency;
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("MiniWindowLoadDurationItem(date=");
            sb.append(this.date);
            sb.append(", loadDurationSum=");
            sb.append(this.loadDurationSum);
            sb.append(", frequency=");
            sb.append(this.frequency);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final String getDate() {
            return this.date;
        }

        public final int getFrequency() {
            return this.frequency;
        }

        public final long getLoadDurationSum() {
            return this.loadDurationSum;
        }

        public MiniWindowLoadDurationItem() {
            this("", 0L, 0);
        }

        public final void setDate(String str) {
            this.date = str;
        }

        public final void setFrequency(int i) {
            this.frequency = i;
        }

        public final void setLoadDurationSum(long j) {
            this.loadDurationSum = j;
        }

        public MiniWindowLoadDurationItem(String str, long j, int i) {
            this.date = str;
            this.loadDurationSum = j;
            this.frequency = i;
        }
    }

    public static final class MiniWindowShowDurationItem implements IJsonItem {

        @SerializedName("date")
        public String date;
        public int frequency;

        @SerializedName("show_duration_sum")
        public long showDurationSum;

        public final MiniWindowShowDurationItem copy(String str, long j, int i) {
            return new MiniWindowShowDurationItem(str, j, i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MiniWindowShowDurationItem)) {
                return false;
            }
            MiniWindowShowDurationItem miniWindowShowDurationItem = (MiniWindowShowDurationItem) obj;
            return Intrinsics.areEqual(this.date, miniWindowShowDurationItem.date) && this.showDurationSum == miniWindowShowDurationItem.showDurationSum && this.frequency == miniWindowShowDurationItem.frequency;
        }

        public int hashCode() {
            String str = this.date;
            int iHashCode = str == null ? 0 : str.hashCode();
            long j = this.showDurationSum;
            return (((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31) + this.frequency;
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("MiniWindowShowDurationItem(date=");
            sb.append(this.date);
            sb.append(", showDurationSum=");
            sb.append(this.showDurationSum);
            sb.append(", frequency=");
            sb.append(this.frequency);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final String getDate() {
            return this.date;
        }

        public final int getFrequency() {
            return this.frequency;
        }

        public final long getShowDurationSum() {
            return this.showDurationSum;
        }

        public MiniWindowShowDurationItem() {
            this("", 0L, 0);
        }

        public final void setDate(String str) {
            this.date = str;
        }

        public final void setFrequency(int i) {
            this.frequency = i;
        }

        public final void setShowDurationSum(long j) {
            this.showDurationSum = j;
        }

        public MiniWindowShowDurationItem(String str, long j, int i) {
            this.date = str;
            this.showDurationSum = j;
            this.frequency = i;
        }
    }

    public static final class PreviewClickPvItem implements IJsonItem {

        @SerializedName("date")
        public String date;

        @SerializedName("preview_click_count")
        public int previewClickCount;

        public final PreviewClickPvItem copy(String str, int i) {
            return new PreviewClickPvItem(str, i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PreviewClickPvItem)) {
                return false;
            }
            PreviewClickPvItem previewClickPvItem = (PreviewClickPvItem) obj;
            return Intrinsics.areEqual(this.date, previewClickPvItem.date) && this.previewClickCount == previewClickPvItem.previewClickCount;
        }

        public int hashCode() {
            String str = this.date;
            return ((str == null ? 0 : str.hashCode()) * 31) + this.previewClickCount;
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("PreviewClickPvItem(date=");
            sb.append(this.date);
            sb.append(", previewClickCount=");
            sb.append(this.previewClickCount);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final String getDate() {
            return this.date;
        }

        public final int getPreviewClickCount() {
            return this.previewClickCount;
        }

        public PreviewClickPvItem() {
            this("", 0);
        }

        public final void setDate(String str) {
            this.date = str;
        }

        public final void setPreviewClickCount(int i) {
            this.previewClickCount = i;
        }

        public PreviewClickPvItem(String str, int i) {
            this.date = str;
            this.previewClickCount = i;
        }
    }

    public static final class PreviewShowPvItem implements IJsonItem {

        @SerializedName("date")
        public String date;

        @SerializedName("preview_show_count")
        public int previewShowCount;

        public final PreviewShowPvItem copy(String str, int i) {
            return new PreviewShowPvItem(str, i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PreviewShowPvItem)) {
                return false;
            }
            PreviewShowPvItem previewShowPvItem = (PreviewShowPvItem) obj;
            return Intrinsics.areEqual(this.date, previewShowPvItem.date) && this.previewShowCount == previewShowPvItem.previewShowCount;
        }

        public int hashCode() {
            String str = this.date;
            return ((str == null ? 0 : str.hashCode()) * 31) + this.previewShowCount;
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("PreviewShowPvItem(date=");
            sb.append(this.date);
            sb.append(", previewShowCount=");
            sb.append(this.previewShowCount);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final String getDate() {
            return this.date;
        }

        public final int getPreviewShowCount() {
            return this.previewShowCount;
        }

        public PreviewShowPvItem() {
            this("", 0);
        }

        public final void setDate(String str) {
            this.date = str;
        }

        public final void setPreviewShowCount(int i) {
            this.previewShowCount = i;
        }

        public PreviewShowPvItem(String str, int i) {
            this.date = str;
            this.previewShowCount = i;
        }
    }

    public static final class StallLiveSensitivity implements IJsonItem {

        @SerializedName("date")
        public String date;

        @SerializedName("stall_live_count_more_than_watch_4s")
        public long stallLiveCount;

        @SerializedName("watch_live_count_more_than_4s")
        public long watchLiveCount;

        public final StallLiveSensitivity copy(String str, long j, long j2) {
            return new StallLiveSensitivity(str, j, j2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof StallLiveSensitivity)) {
                return false;
            }
            StallLiveSensitivity stallLiveSensitivity = (StallLiveSensitivity) obj;
            return Intrinsics.areEqual(this.date, stallLiveSensitivity.date) && this.watchLiveCount == stallLiveSensitivity.watchLiveCount && this.stallLiveCount == stallLiveSensitivity.stallLiveCount;
        }

        public int hashCode() {
            String str = this.date;
            int iHashCode = str == null ? 0 : str.hashCode();
            long j = this.watchLiveCount;
            int i = ((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31;
            long j2 = this.stallLiveCount;
            return i + ((int) (j2 ^ (j2 >>> 32)));
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("StallLiveSensitivity(date=");
            sb.append(this.date);
            sb.append(", watchLiveCount=");
            sb.append(this.watchLiveCount);
            sb.append(", stallLiveCount=");
            sb.append(this.stallLiveCount);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final String getDate() {
            return this.date;
        }

        public final long getStallLiveCount() {
            return this.stallLiveCount;
        }

        public final long getWatchLiveCount() {
            return this.watchLiveCount;
        }

        public StallLiveSensitivity() {
            this("", 0L, 0L);
        }

        public final void setDate(String str) {
            this.date = str;
        }

        public final void setStallLiveCount(long j) {
            this.stallLiveCount = j;
        }

        public final void setWatchLiveCount(long j) {
            this.watchLiveCount = j;
        }

        public StallLiveSensitivity(String str, long j, long j2) {
            this.date = str;
            this.watchLiveCount = j;
            this.stallLiveCount = j2;
        }
    }

    public static final class StallRecordItem implements IJsonItem {

        @SerializedName("date")
        public String date;
        public int frequency;

        @SerializedName("stall_ui_rate_sum")
        public float stallUiRateSum;

        @SerializedName("stall_video_ui_rate_sum")
        public float stallVideoUiRateSum;

        public final StallRecordItem copy(String str, float f, float f2, int i) {
            return new StallRecordItem(str, f, f2, i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof StallRecordItem)) {
                return false;
            }
            StallRecordItem stallRecordItem = (StallRecordItem) obj;
            return Intrinsics.areEqual(this.date, stallRecordItem.date) && Float.compare(this.stallVideoUiRateSum, stallRecordItem.stallVideoUiRateSum) == 0 && Float.compare(this.stallUiRateSum, stallRecordItem.stallUiRateSum) == 0 && this.frequency == stallRecordItem.frequency;
        }

        public int hashCode() {
            String str = this.date;
            return ((((((str == null ? 0 : str.hashCode()) * 31) + Float.floatToIntBits(this.stallVideoUiRateSum)) * 31) + Float.floatToIntBits(this.stallUiRateSum)) * 31) + this.frequency;
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("StallRecordItem(date=");
            sb.append(this.date);
            sb.append(", stallVideoUiRateSum=");
            sb.append(this.stallVideoUiRateSum);
            sb.append(", stallUiRateSum=");
            sb.append(this.stallUiRateSum);
            sb.append(", frequency=");
            sb.append(this.frequency);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final String getDate() {
            return this.date;
        }

        public final int getFrequency() {
            return this.frequency;
        }

        public final float getStallUiRateSum() {
            return this.stallUiRateSum;
        }

        public final float getStallVideoUiRateSum() {
            return this.stallVideoUiRateSum;
        }

        public StallRecordItem() {
            this("", 0.0f, 0.0f, 0);
        }

        public final void setDate(String str) {
            this.date = str;
        }

        public final void setFrequency(int i) {
            this.frequency = i;
        }

        public final void setStallUiRateSum(float f) {
            this.stallUiRateSum = f;
        }

        public final void setStallVideoUiRateSum(float f) {
            this.stallVideoUiRateSum = f;
        }

        public StallRecordItem(String str, float f, float f2, int i) {
            this.date = str;
            this.stallVideoUiRateSum = f;
            this.stallUiRateSum = f2;
            this.frequency = i;
        }
    }

    public static final class StallRoomSensitivity implements IJsonItem {

        @SerializedName("date")
        public String date;

        @SerializedName("stall_room_count_more_than_watch_4s")
        public long stallRoomCount;

        @SerializedName("watch_room_count_more_than_4s")
        public long watchRoomCount;

        public final StallRoomSensitivity copy(String str, long j, long j2) {
            return new StallRoomSensitivity(str, j, j2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof StallRoomSensitivity)) {
                return false;
            }
            StallRoomSensitivity stallRoomSensitivity = (StallRoomSensitivity) obj;
            return Intrinsics.areEqual(this.date, stallRoomSensitivity.date) && this.watchRoomCount == stallRoomSensitivity.watchRoomCount && this.stallRoomCount == stallRoomSensitivity.stallRoomCount;
        }

        public int hashCode() {
            String str = this.date;
            int iHashCode = str == null ? 0 : str.hashCode();
            long j = this.watchRoomCount;
            int i = ((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31;
            long j2 = this.stallRoomCount;
            return i + ((int) (j2 ^ (j2 >>> 32)));
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("StallRoomSensitivity(date=");
            sb.append(this.date);
            sb.append(", watchRoomCount=");
            sb.append(this.watchRoomCount);
            sb.append(", stallRoomCount=");
            sb.append(this.stallRoomCount);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final String getDate() {
            return this.date;
        }

        public final long getStallRoomCount() {
            return this.stallRoomCount;
        }

        public final long getWatchRoomCount() {
            return this.watchRoomCount;
        }

        public StallRoomSensitivity() {
            this("", 0L, 0L);
        }

        public final void setDate(String str) {
            this.date = str;
        }

        public final void setStallRoomCount(long j) {
            this.stallRoomCount = j;
        }

        public final void setWatchRoomCount(long j) {
            this.watchRoomCount = j;
        }

        public StallRoomSensitivity(String str, long j, long j2) {
            this.date = str;
            this.watchRoomCount = j;
            this.stallRoomCount = j2;
        }
    }

    /* loaded from: classes2.dex */
    public static final class StartLiveDataItem implements IJsonItem {

        @SerializedName("date")
        public String date;

        @SerializedName("start_live_count")
        public int startLiveCount;

        public final StartLiveDataItem copy(String str, int i) {
            return new StartLiveDataItem(str, i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof StartLiveDataItem)) {
                return false;
            }
            StartLiveDataItem startLiveDataItem = (StartLiveDataItem) obj;
            return Intrinsics.areEqual(this.date, startLiveDataItem.date) && this.startLiveCount == startLiveDataItem.startLiveCount;
        }

        public int hashCode() {
            String str = this.date;
            return ((str == null ? 0 : str.hashCode()) * 31) + this.startLiveCount;
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("StartLiveDataItem(date=");
            sb.append(this.date);
            sb.append(", startLiveCount=");
            sb.append(this.startLiveCount);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final String getDate() {
            return this.date;
        }

        public final int getStartLiveCount() {
            return this.startLiveCount;
        }

        public StartLiveDataItem() {
            this("", 0);
        }

        public final void setDate(String str) {
            this.date = str;
        }

        public final void setStartLiveCount(int i) {
            this.startLiveCount = i;
        }

        public StartLiveDataItem(String str, int i) {
            this.date = str;
            this.startLiveCount = i;
        }
    }

    /* loaded from: classes2.dex */
    public static final class StopLiveReasonDataItem implements IJsonItem {

        @SerializedName("date")
        public String date;

        @SerializedName("reason_count_list")
        public List<Integer> reasonCountList;

        public final StopLiveReasonDataItem copy(String str, List<Integer> list) {
            return new StopLiveReasonDataItem(str, list);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof StopLiveReasonDataItem)) {
                return false;
            }
            StopLiveReasonDataItem stopLiveReasonDataItem = (StopLiveReasonDataItem) obj;
            return Intrinsics.areEqual(this.date, stopLiveReasonDataItem.date) && Intrinsics.areEqual(this.reasonCountList, stopLiveReasonDataItem.reasonCountList);
        }

        public int hashCode() {
            String str = this.date;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            List<Integer> list = this.reasonCountList;
            return iHashCode + (list != null ? list.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("StopLiveReasonDataItem(date=");
            sb.append(this.date);
            sb.append(", reasonCountList=");
            sb.append(this.reasonCountList);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final String getDate() {
            return this.date;
        }

        public final List<Integer> getReasonCountList() {
            return this.reasonCountList;
        }

        public StopLiveReasonDataItem() {
            this("", CollectionsKt__CollectionsKt.mutableListOf(0, 0, 0, 0, 0, 0, 0));
        }

        public final void setDate(String str) {
            this.date = str;
        }

        public final void setReasonCountList(List<Integer> list) {
            this.reasonCountList = list;
        }

        public StopLiveReasonDataItem(String str, List<Integer> list) {
            this.date = str;
            this.reasonCountList = list;
        }
    }

    public static final class WatchHotroomPvItem implements IJsonItem {

        @SerializedName("date")
        public String date;

        @SerializedName("watch_hotroom_count")
        public long watchHotroomCount;

        @SerializedName("watch_hotroom_duration_sum")
        public long watchHotroomDurationSum;

        @SerializedName("watch_nothotroom_count")
        public long watchNotHotroomCount;

        @SerializedName("watch_nothotroom_duration_sum")
        public long watchNotHotroomDurationSum;

        public final WatchHotroomPvItem copy(String str, long j, long j2, long j3, long j4) {
            return new WatchHotroomPvItem(str, j, j2, j3, j4);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof WatchHotroomPvItem)) {
                return false;
            }
            WatchHotroomPvItem watchHotroomPvItem = (WatchHotroomPvItem) obj;
            return Intrinsics.areEqual(this.date, watchHotroomPvItem.date) && this.watchHotroomCount == watchHotroomPvItem.watchHotroomCount && this.watchHotroomDurationSum == watchHotroomPvItem.watchHotroomDurationSum && this.watchNotHotroomCount == watchHotroomPvItem.watchNotHotroomCount && this.watchNotHotroomDurationSum == watchHotroomPvItem.watchNotHotroomDurationSum;
        }

        public int hashCode() {
            String str = this.date;
            int iHashCode = str == null ? 0 : str.hashCode();
            long j = this.watchHotroomCount;
            int i = ((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31;
            long j2 = this.watchHotroomDurationSum;
            int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
            long j3 = this.watchNotHotroomCount;
            int i3 = (i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31;
            long j4 = this.watchNotHotroomDurationSum;
            return i3 + ((int) (j4 ^ (j4 >>> 32)));
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("WatchHotroomPvItem(date=");
            sb.append(this.date);
            sb.append(", watchHotroomCount=");
            sb.append(this.watchHotroomCount);
            sb.append(", watchHotroomDurationSum=");
            sb.append(this.watchHotroomDurationSum);
            sb.append(", watchNotHotroomCount=");
            sb.append(this.watchNotHotroomCount);
            sb.append(", watchNotHotroomDurationSum=");
            sb.append(this.watchNotHotroomDurationSum);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final String getDate() {
            return this.date;
        }

        public final long getWatchHotroomCount() {
            return this.watchHotroomCount;
        }

        public final long getWatchHotroomDurationSum() {
            return this.watchHotroomDurationSum;
        }

        public final long getWatchNotHotroomCount() {
            return this.watchNotHotroomCount;
        }

        public final long getWatchNotHotroomDurationSum() {
            return this.watchNotHotroomDurationSum;
        }

        public WatchHotroomPvItem() {
            this("", 0L, 0L, 0L, 0L);
        }

        public final void setDate(String str) {
            this.date = str;
        }

        public final void setWatchHotroomCount(long j) {
            this.watchHotroomCount = j;
        }

        public final void setWatchHotroomDurationSum(long j) {
            this.watchHotroomDurationSum = j;
        }

        public final void setWatchNotHotroomCount(long j) {
            this.watchNotHotroomCount = j;
        }

        public final void setWatchNotHotroomDurationSum(long j) {
            this.watchNotHotroomDurationSum = j;
        }

        public WatchHotroomPvItem(String str, long j, long j2, long j3, long j4) {
            this.date = str;
            this.watchHotroomCount = j;
            this.watchHotroomDurationSum = j2;
            this.watchNotHotroomCount = j3;
            this.watchNotHotroomDurationSum = j4;
        }
    }

    /* loaded from: classes2.dex */
    public static final class WatchLiveDateItem implements IJsonItem {

        @SerializedName("date")
        public String date;

        public final WatchLiveDateItem copy(String str) {
            return new WatchLiveDateItem(str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof WatchLiveDateItem) && Intrinsics.areEqual(this.date, ((WatchLiveDateItem) obj).date);
        }

        public int hashCode() {
            String str = this.date;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("WatchLiveDateItem(date=");
            sb.append(this.date);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final String getDate() {
            return this.date;
        }

        public WatchLiveDateItem() {
            this("");
        }

        public final void setDate(String str) {
            this.date = str;
        }

        public WatchLiveDateItem(String str) {
            this.date = str;
        }
    }

    public static final class WatchRoomPvItem implements IJsonItem {

        @SerializedName("date")
        public String date;

        @SerializedName("watch_count")
        public int watchCount;

        public final WatchRoomPvItem copy(String str, int i) {
            return new WatchRoomPvItem(str, i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof WatchRoomPvItem)) {
                return false;
            }
            WatchRoomPvItem watchRoomPvItem = (WatchRoomPvItem) obj;
            return Intrinsics.areEqual(this.date, watchRoomPvItem.date) && this.watchCount == watchRoomPvItem.watchCount;
        }

        public int hashCode() {
            String str = this.date;
            return ((str == null ? 0 : str.hashCode()) * 31) + this.watchCount;
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("WatchRoomPvItem(date=");
            sb.append(this.date);
            sb.append(", watchCount=");
            sb.append(this.watchCount);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final String getDate() {
            return this.date;
        }

        public final int getWatchCount() {
            return this.watchCount;
        }

        public WatchRoomPvItem() {
            this("", 0);
        }

        public final void setDate(String str) {
            this.date = str;
        }

        public final void setWatchCount(int i) {
            this.watchCount = i;
        }

        public WatchRoomPvItem(String str, int i) {
            this.date = str;
            this.watchCount = i;
        }
    }
}
