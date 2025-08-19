package X;

import Y.AComparatorS67S0000000_13;
import android.graphics.Point;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.util.Size;
import android.view.Display;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0w2R, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1769480w2R {
    public static final C1758590vks LIZ = new C1758590vks(1920, 1080);

    public static final Size LIZ(Display display, CameraCharacteristics characteristics, int i) {
        Size[] outputSizes;
        List<Size> listSortedWith;
        Intrinsics.checkNotNullParameter(display, "display");
        Intrinsics.checkNotNullParameter(characteristics, "characteristics");
        Point point = new Point();
        display.getRealSize(point);
        C1758590vks c1758590vks = new C1758590vks(point.x, point.y);
        int i2 = c1758590vks.LIZIZ;
        C1758590vks c1758590vks2 = LIZ;
        if (i2 >= c1758590vks2.LIZIZ || c1758590vks.LIZJ >= c1758590vks2.LIZJ) {
            c1758590vks = c1758590vks2;
        }
        StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) characteristics.get(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
        if (streamConfigurationMap != null && (outputSizes = streamConfigurationMap.getOutputSizes(i)) != null && (listSortedWith = ArraysKt___ArraysKt.sortedWith(outputSizes, new AComparatorS67S0000000_13(12))) != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSortedWith, 10));
            for (Size size : listSortedWith) {
                arrayList.add(new C1758590vks(size.getWidth(), size.getHeight()));
            }
            List<C1758590vks> listReversed = CollectionsKt___CollectionsKt.reversed(arrayList);
            if (listReversed != null) {
                for (C1758590vks c1758590vks3 : listReversed) {
                    if (c1758590vks3.LIZIZ <= c1758590vks.LIZIZ && c1758590vks3.LIZJ <= c1758590vks.LIZJ) {
                        Size size2 = c1758590vks3.LIZ;
                        if (size2 != null) {
                            return size2;
                        }
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }
        }
        C1758590vks c1758590vks4 = LIZ;
        return new Size(c1758590vks4.LIZIZ, c1758590vks4.LIZJ);
    }

    public static final <T> Size LIZIZ(Display display, CameraCharacteristics characteristics, Class<T> targetClass) {
        Size[] outputSizes;
        List<Size> listSortedWith;
        Intrinsics.checkNotNullParameter(display, "display");
        Intrinsics.checkNotNullParameter(characteristics, "characteristics");
        Intrinsics.checkNotNullParameter(targetClass, "targetClass");
        Point point = new Point();
        display.getRealSize(point);
        C1758590vks c1758590vks = new C1758590vks(point.x, point.y);
        int i = c1758590vks.LIZIZ;
        C1758590vks c1758590vks2 = LIZ;
        if (i >= c1758590vks2.LIZIZ || c1758590vks.LIZJ >= c1758590vks2.LIZJ) {
            c1758590vks = c1758590vks2;
        }
        StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) characteristics.get(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
        if (streamConfigurationMap != null && (outputSizes = streamConfigurationMap.getOutputSizes(targetClass)) != null && (listSortedWith = ArraysKt___ArraysKt.sortedWith(outputSizes, new AComparatorS67S0000000_13(13))) != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSortedWith, 10));
            for (Size size : listSortedWith) {
                arrayList.add(new C1758590vks(size.getWidth(), size.getHeight()));
            }
            List<C1758590vks> listReversed = CollectionsKt___CollectionsKt.reversed(arrayList);
            if (listReversed != null) {
                for (C1758590vks c1758590vks3 : listReversed) {
                    if (c1758590vks3.LIZIZ <= c1758590vks.LIZIZ && c1758590vks3.LIZJ <= c1758590vks.LIZJ) {
                        Size size2 = c1758590vks3.LIZ;
                        if (size2 != null) {
                            return size2;
                        }
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }
        }
        C1758590vks c1758590vks4 = LIZ;
        return new Size(c1758590vks4.LIZIZ, c1758590vks4.LIZJ);
    }
}
