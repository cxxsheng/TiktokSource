package X;

import com.bytedance.ies.cutsameconsumer.templatemodel.Crop;
import com.bytedance.ies.cutsameconsumer.templatemodel.TextSegment;
import com.bytedance.ies.cutsameconsumer.templatemodel.VideoSegment;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import com.ss.android.ugc.cut_ui.ItemCrop;
import com.ss.android.ugc.cut_ui.MediaItem;
import com.ss.android.ugc.cut_ui.TextItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eye, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1113650eye {
    public static final ArrayList<TextSegment> LIZIZ(List<TextItem> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        ArrayList<TextSegment> arrayList = new ArrayList<>();
        for (TextItem textItem : items) {
            TextSegment textSegment = new TextSegment();
            String materialId = textItem.getMaterialId();
            textSegment.LIZ();
            TextSegment.setMaterialIdNative(textSegment.LIZ, materialId);
            String text = textItem.getText();
            textSegment.LIZ();
            TextSegment.setTextNative(textSegment.LIZ, text);
            long j = 1000;
            long targetStartTime = textItem.getTargetStartTime() * j;
            textSegment.LIZ();
            TextSegment.setTargetStartTimeNative(textSegment.LIZ, targetStartTime);
            long duration = textItem.getDuration() * j;
            textSegment.LIZ();
            TextSegment.setDurationNative(textSegment.LIZ, duration);
            boolean mutable = textItem.getMutable();
            textSegment.LIZ();
            TextSegment.setIsMutableNative(textSegment.LIZ, mutable);
            double rotation = textItem.getRotation();
            textSegment.LIZ();
            TextSegment.setRotationNative(textSegment.LIZ, rotation);
            arrayList.add(textSegment);
        }
        return arrayList;
    }

    public static final ArrayList<TextItem> LIZJ(List<? extends TextSegment> textSegmentList) {
        Intrinsics.checkNotNullParameter(textSegmentList, "textSegmentList");
        ArrayList<TextItem> arrayList = new ArrayList<>();
        for (TextSegment textSegment : textSegmentList) {
            textSegment.LIZ();
            String materialId = TextSegment.getMaterialIdNative(textSegment.LIZ);
            textSegment.LIZ();
            long j = 1000;
            long durationNative = TextSegment.getDurationNative(textSegment.LIZ) / j;
            textSegment.LIZ();
            boolean isMutableNative = TextSegment.getIsMutableNative(textSegment.LIZ);
            textSegment.LIZ();
            double rotationNative = TextSegment.getRotationNative(textSegment.LIZ);
            textSegment.LIZ();
            long targetStartTimeNative = TextSegment.getTargetStartTimeNative(textSegment.LIZ) / j;
            textSegment.LIZ();
            String text = TextSegment.getTextNative(textSegment.LIZ);
            Intrinsics.checkNotNullExpressionValue(materialId, "materialId");
            Intrinsics.checkNotNullExpressionValue(text, "text");
            arrayList.add(new TextItem(durationNative, isMutableNative, materialId, rotationNative, targetStartTimeNative, text));
        }
        return arrayList;
    }

    public static final ArrayList<MediaItem> LIZLLL(List<? extends VideoSegment> videoSegmentList) {
        Intrinsics.checkNotNullParameter(videoSegmentList, "videoSegmentList");
        ArrayList<MediaItem> arrayList = new ArrayList<>();
        for (VideoSegment videoSegment : videoSegmentList) {
            videoSegment.LIZ();
            String materialIdNative = VideoSegment.getMaterialIdNative(videoSegment.LIZ);
            Intrinsics.checkNotNullExpressionValue(materialIdNative, "it.materialId");
            videoSegment.LIZ();
            long j = 1000;
            long targetStartTimeNative = VideoSegment.getTargetStartTimeNative(videoSegment.LIZ) / j;
            videoSegment.LIZ();
            boolean isMutableNative = VideoSegment.getIsMutableNative(videoSegment.LIZ);
            videoSegment.LIZ();
            String alignModeNative = VideoSegment.getAlignModeNative(videoSegment.LIZ);
            Intrinsics.checkNotNullExpressionValue(alignModeNative, "it.alignMode");
            videoSegment.LIZ();
            boolean isSubVideoNative = VideoSegment.getIsSubVideoNative(videoSegment.LIZ);
            videoSegment.LIZ();
            boolean isReverseNative = VideoSegment.getIsReverseNative(videoSegment.LIZ);
            videoSegment.LIZ();
            int cartoonTypeNative = (int) VideoSegment.getCartoonTypeNative(videoSegment.LIZ);
            videoSegment.LIZ();
            String gameplayAlgorithmNative = VideoSegment.getGameplayAlgorithmNative(videoSegment.LIZ);
            Intrinsics.checkNotNullExpressionValue(gameplayAlgorithmNative, "it.gameplayAlgorithm");
            videoSegment.LIZ();
            int widthNative = (int) VideoSegment.getWidthNative(videoSegment.LIZ);
            videoSegment.LIZ();
            int heightNative = (int) VideoSegment.getHeightNative(videoSegment.LIZ);
            videoSegment.LIZ();
            long durationNative = VideoSegment.getDurationNative(videoSegment.LIZ) / j;
            String strLIZJ = videoSegment.LIZJ();
            Intrinsics.checkNotNullExpressionValue(strLIZJ, "it.path");
            videoSegment.LIZ();
            long sourceStartTimeNative = VideoSegment.getSourceStartTimeNative(videoSegment.LIZ) / j;
            videoSegment.LIZ();
            float cropScaleNative = (float) VideoSegment.getCropScaleNative(videoSegment.LIZ);
            Crop cropLIZIZ = videoSegment.LIZIZ();
            cropLIZIZ.LIZ();
            float upperLeftXNative = (float) Crop.getUpperLeftXNative(cropLIZIZ.LIZ);
            Crop cropLIZIZ2 = videoSegment.LIZIZ();
            cropLIZIZ2.LIZ();
            float upperLeftYNative = (float) Crop.getUpperLeftYNative(cropLIZIZ2.LIZ);
            Crop cropLIZIZ3 = videoSegment.LIZIZ();
            cropLIZIZ3.LIZ();
            float lowerRightXNative = (float) Crop.getLowerRightXNative(cropLIZIZ3.LIZ);
            Crop cropLIZIZ4 = videoSegment.LIZIZ();
            cropLIZIZ4.LIZ();
            ItemCrop itemCrop = new ItemCrop(upperLeftXNative, upperLeftYNative, lowerRightXNative, (float) Crop.getLowerRightYNative(cropLIZIZ4.LIZ));
            videoSegment.LIZ();
            String typeNative = VideoSegment.getTypeNative(videoSegment.LIZ);
            Intrinsics.checkNotNullExpressionValue(typeNative, "it.type");
            videoSegment.LIZ();
            arrayList.add(new MediaItem(materialIdNative, targetStartTimeNative, isMutableNative, alignModeNative, isSubVideoNative, isReverseNative, cartoonTypeNative, gameplayAlgorithmNative, widthNative, heightNative, durationNative, strLIZJ, sourceStartTimeNative, cropScaleNative, itemCrop, typeNative, 0L, 0.0f, (int) VideoSegment.getAiMattingNative(videoSegment.LIZ), LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP));
        }
        return arrayList;
    }

    public static final ArrayList<VideoSegment> LIZ(List<? extends VideoSegment> oriVideoSegs, List<MediaItem> items) {
        VideoSegment next;
        Intrinsics.checkNotNullParameter(oriVideoSegs, "oriVideoSegs");
        Intrinsics.checkNotNullParameter(items, "items");
        ArrayList<VideoSegment> arrayList = new ArrayList<>(oriVideoSegs);
        for (MediaItem mediaItem : items) {
            Iterator<VideoSegment> it = arrayList.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    VideoSegment videoSegment = next;
                    videoSegment.LIZ();
                    if (Intrinsics.areEqual(VideoSegment.getMaterialIdNative(videoSegment.LIZ), mediaItem.a)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            VideoSegment videoSegment2 = next;
            if (videoSegment2 != null) {
                String str = mediaItem.l;
                videoSegment2.LIZ();
                VideoSegment.setPathNative(videoSegment2.LIZ, str);
                long j = 1000;
                long j2 = mediaItem.f13791m * j;
                videoSegment2.LIZ();
                VideoSegment.setSourceStartTimeNative(videoSegment2.LIZ, j2);
                boolean z = mediaItem.c;
                videoSegment2.LIZ();
                VideoSegment.setIsMutableNative(videoSegment2.LIZ, z);
                boolean z2 = mediaItem.f;
                videoSegment2.LIZ();
                VideoSegment.setIsReverseNative(videoSegment2.LIZ, z2);
                boolean z3 = mediaItem.e;
                videoSegment2.LIZ();
                VideoSegment.setIsSubVideoNative(videoSegment2.LIZ, z3);
                long j3 = mediaItem.g;
                videoSegment2.LIZ();
                VideoSegment.setCartoonTypeNative(videoSegment2.LIZ, j3);
                String str2 = mediaItem.h;
                videoSegment2.LIZ();
                VideoSegment.setGameplayAlgorithmNative(videoSegment2.LIZ, str2);
                String str3 = mediaItem.d;
                videoSegment2.LIZ();
                VideoSegment.setAlignModeNative(videoSegment2.LIZ, str3);
                long j4 = mediaItem.b * j;
                videoSegment2.LIZ();
                VideoSegment.setTargetStartTimeNative(videoSegment2.LIZ, j4);
                long j5 = mediaItem.i;
                videoSegment2.LIZ();
                VideoSegment.setWidthNative(videoSegment2.LIZ, j5);
                long j6 = mediaItem.j;
                videoSegment2.LIZ();
                VideoSegment.setHeightNative(videoSegment2.LIZ, j6);
                double d = mediaItem.n;
                videoSegment2.LIZ();
                VideoSegment.setCropScaleNative(videoSegment2.LIZ, d);
                String str4 = mediaItem.p;
                videoSegment2.LIZ();
                VideoSegment.setTypeNative(videoSegment2.LIZ, str4);
                Crop cropLIZIZ = videoSegment2.LIZIZ();
                double d2 = mediaItem.o.a;
                cropLIZIZ.LIZ();
                Crop.setUpperLeftXNative(cropLIZIZ.LIZ, d2);
                Crop cropLIZIZ2 = videoSegment2.LIZIZ();
                double d3 = mediaItem.o.b;
                cropLIZIZ2.LIZ();
                Crop.setUpperLeftYNative(cropLIZIZ2.LIZ, d3);
                Crop cropLIZIZ3 = videoSegment2.LIZIZ();
                double d4 = mediaItem.o.c;
                cropLIZIZ3.LIZ();
                Crop.setUpperRightXNative(cropLIZIZ3.LIZ, d4);
                Crop cropLIZIZ4 = videoSegment2.LIZIZ();
                double d5 = mediaItem.o.b;
                cropLIZIZ4.LIZ();
                Crop.setUpperRightYNative(cropLIZIZ4.LIZ, d5);
                Crop cropLIZIZ5 = videoSegment2.LIZIZ();
                double d6 = mediaItem.o.a;
                cropLIZIZ5.LIZ();
                Crop.setLowerLeftXNative(cropLIZIZ5.LIZ, d6);
                Crop cropLIZIZ6 = videoSegment2.LIZIZ();
                double d7 = mediaItem.o.d;
                cropLIZIZ6.LIZ();
                Crop.setLowerLeftYNative(cropLIZIZ6.LIZ, d7);
                Crop cropLIZIZ7 = videoSegment2.LIZIZ();
                double d8 = mediaItem.o.c;
                cropLIZIZ7.LIZ();
                Crop.setLowerRightXNative(cropLIZIZ7.LIZ, d8);
                Crop cropLIZIZ8 = videoSegment2.LIZIZ();
                double d9 = mediaItem.o.d;
                cropLIZIZ8.LIZ();
                Crop.setLowerRightYNative(cropLIZIZ8.LIZ, d9);
                long j7 = mediaItem.f13792t;
                videoSegment2.LIZ();
                VideoSegment.setAiMattingNative(videoSegment2.LIZ, j7);
            }
        }
        return arrayList;
    }
}
