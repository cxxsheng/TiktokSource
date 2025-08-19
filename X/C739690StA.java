package X;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.ktv.KtvRecordParam;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0StA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C739690StA {
    public static final void LIZ(EventMapBuilder eventMapBuilder, InterfaceC744940T3x provider) {
        KtvRecordParam ktvRecordParamLJI;
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        Intrinsics.checkNotNullParameter(provider, "provider");
        if (provider.LJIJJ() && (ktvRecordParamLJI = provider.LJI()) != null) {
            eventMapBuilder.appendParam("pop_music_id", ktvRecordParamLJI.getId());
            if (ktvRecordParamLJI.getRecordMode() == 1) {
                str = "audio";
            } else {
                str = UGCMonitor.TYPE_VIDEO;
            }
            eventMapBuilder.appendParam("pop_music_type", str);
            eventMapBuilder.appendParam("music_id", ktvRecordParamLJI.getMusicId());
            eventMapBuilder.appendParam("pop_music_method", ktvRecordParamLJI.getEnterMethod());
            eventMapBuilder.appendParam("music_selected_from", ktvRecordParamLJI.getMusicSelectedFrom());
            if (ktvRecordParamLJI.isFull() && ktvRecordParamLJI.getCustomSegmentInfo() == null) {
                str2 = "whole";
            } else {
                str2 = "part";
            }
            eventMapBuilder.appendParam("song_status", str2);
        }
    }

    public static final void LIZIZ(VideoPublishEditModel videoPublishEditModel, EventMapBuilder eventMapBuilder) {
        KtvRecordParam ktvRecordParam;
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        if (videoPublishEditModel != null && videoPublishEditModel.isKtvMode() && (ktvRecordParam = videoPublishEditModel.ktvRecordParam) != null) {
            eventMapBuilder.appendParam("pop_music_id", ktvRecordParam.getId());
            if (ktvRecordParam.getRecordMode() == 1) {
                str = "audio";
            } else {
                str = UGCMonitor.TYPE_VIDEO;
            }
            eventMapBuilder.appendParam("pop_music_type", str);
            eventMapBuilder.appendParam("music_id", ktvRecordParam.getMusicId());
            eventMapBuilder.appendParam("pop_music_method", ktvRecordParam.getEnterMethod());
            eventMapBuilder.appendParam("music_selected_from", ktvRecordParam.getMusicSelectedFrom());
            if (ktvRecordParam.isFull() && ktvRecordParam.getCustomSegmentInfo() == null) {
                str2 = "whole";
            } else {
                str2 = "part";
            }
            eventMapBuilder.appendParam("song_status", str2);
        }
    }
}
