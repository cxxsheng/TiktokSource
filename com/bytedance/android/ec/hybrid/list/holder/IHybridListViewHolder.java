package com.bytedance.android.ec.hybrid.list.holder;

import com.bytedance.android.ec.hybrid.list.entity.ECHybridListVO;
import java.util.Map;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public interface IHybridListViewHolder {

    public static final class DefaultImpls {
        public static void lifeCycleOnPause(IHybridListViewHolder iHybridListViewHolder) {
        }

        public static void lifeCycleOnResume(IHybridListViewHolder iHybridListViewHolder) {
        }

        public static void lifeCycleOnStart(IHybridListViewHolder iHybridListViewHolder) {
        }

        public static void lifeCycleOnStop(IHybridListViewHolder iHybridListViewHolder) {
        }

        public static boolean needScrollEvent(IHybridListViewHolder iHybridListViewHolder) {
            return false;
        }

        public static void onBind(IHybridListViewHolder iHybridListViewHolder, Object obj, String itemId, ECHybridListVO.ECHybridListItemConfig eCHybridListItemConfig) {
            Intrinsics.checkNotNullParameter(itemId, "itemId");
        }

        public static void onCreate(IHybridListViewHolder iHybridListViewHolder) {
        }

        public static void onHide(IHybridListViewHolder iHybridListViewHolder) {
        }

        public static void onListScroll(IHybridListViewHolder iHybridListViewHolder, int i, int i2, double d) {
        }

        public static void onListScrollStateChange(IHybridListViewHolder iHybridListViewHolder, int i, double d) {
        }

        public static void onPageVisibleChange(IHybridListViewHolder iHybridListViewHolder, boolean z, String source, String pageSource) {
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(pageSource, "pageSource");
        }

        public static void onReceiveCustomCardEvent(IHybridListViewHolder iHybridListViewHolder, String eventName, Map<String, ? extends Object> map) {
            Intrinsics.checkNotNullParameter(eventName, "eventName");
        }

        public static void onReceiveGlobalCardEvent(IHybridListViewHolder iHybridListViewHolder, String eventName, Map<String, ? extends Object> map) {
            Intrinsics.checkNotNullParameter(eventName, "eventName");
        }

        public static void onRelease(IHybridListViewHolder iHybridListViewHolder) {
        }

        public static void onShow(IHybridListViewHolder iHybridListViewHolder) {
        }

        public static void onUnbind(IHybridListViewHolder iHybridListViewHolder) {
        }

        public static void onVideoComplete(IHybridListViewHolder iHybridListViewHolder) {
        }

        public static void preLoad(IHybridListViewHolder iHybridListViewHolder, String scheme, Integer num, Function0<Unit> function0) {
            Intrinsics.checkNotNullParameter(scheme, "scheme");
        }

        public static void sendCustomCardEvent(IHybridListViewHolder iHybridListViewHolder, String eventName, Map<String, ? extends Object> map) {
            Intrinsics.checkNotNullParameter(eventName, "eventName");
        }

        public static void sendGlobalCardEvent(IHybridListViewHolder iHybridListViewHolder, String eventName, Map<String, ? extends Object> map) {
            Intrinsics.checkNotNullParameter(eventName, "eventName");
        }

        public static void setPreLoadStatus(IHybridListViewHolder iHybridListViewHolder, PreloadStatus status) {
            Intrinsics.checkNotNullParameter(status, "status");
        }

        public static void stopVideo(IHybridListViewHolder iHybridListViewHolder) {
        }
    }

    void LLLILZLLLI(Long l);

    void lifeCycleOnPause();

    void lifeCycleOnResume();

    void lifeCycleOnStart();

    void lifeCycleOnStop();

    boolean needScrollEvent();

    void onBind(Object obj, String str, ECHybridListVO.ECHybridListItemConfig eCHybridListItemConfig);

    void onCreate();

    void onHide();

    void onListScroll(int i, int i2, double d);

    void onListScrollStateChange(int i, double d);

    void onPageVisibleChange(boolean z, String str, String str2);

    void onReceiveCustomCardEvent(String str, Map<String, ? extends Object> map);

    void onReceiveGlobalCardEvent(String str, Map<String, ? extends Object> map);

    void onRelease();

    void onShow();

    void onUnbind();

    void onVideoComplete();

    void preLoad(String str, Integer num, Function0<Unit> function0);

    void sendCustomCardEvent(String str, Map<String, ? extends Object> map);

    void sendGlobalCardEvent(String str, Map<String, ? extends Object> map);

    void setPreLoadStatus(PreloadStatus preloadStatus);

    void stopVideo();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ECCardPlayState {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ECCardPlayState[] $VALUES;
        public static final ECCardPlayState IDLE;
        public static final ECCardPlayState PLAYING;

        public static EnumEntries<ECCardPlayState> getEntries() {
            return $ENTRIES;
        }

        public static ECCardPlayState[] values() {
            return (ECCardPlayState[]) $VALUES.clone();
        }

        static {
            ECCardPlayState eCCardPlayState = new ECCardPlayState("IDLE", 0);
            IDLE = eCCardPlayState;
            ECCardPlayState eCCardPlayState2 = new ECCardPlayState("PLAYING", 1);
            PLAYING = eCCardPlayState2;
            ECCardPlayState[] eCCardPlayStateArr = {eCCardPlayState, eCCardPlayState2};
            $VALUES = eCCardPlayStateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(eCCardPlayStateArr);
        }

        public static ECCardPlayState valueOf(String str) {
            return (ECCardPlayState) Enum.valueOf(ECCardPlayState.class, str);
        }

        public ECCardPlayState(String str, int i) {
        }
    }
}
