package com.bytedance.android.live.ai.impl.recognition.vision.helper;

import X.C04YG;
import X.C442650HHg;
import X.InterfaceC1162204Zt;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class VisionTraceHelper {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class MemoryUnit {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ MemoryUnit[] $VALUES;
        public static final MemoryUnit BYTE;
        public static final MemoryUnit KB;
        public static final MemoryUnit MB;

        public static EnumEntries<MemoryUnit> getEntries() {
            return $ENTRIES;
        }

        public static MemoryUnit[] values() {
            return (MemoryUnit[]) $VALUES.clone();
        }

        static {
            MemoryUnit memoryUnit = new MemoryUnit("BYTE", 0);
            BYTE = memoryUnit;
            MemoryUnit memoryUnit2 = new MemoryUnit("KB", 1);
            KB = memoryUnit2;
            MemoryUnit memoryUnit3 = new MemoryUnit("MB", 2);
            MB = memoryUnit3;
            MemoryUnit[] memoryUnitArr = {memoryUnit, memoryUnit2, memoryUnit3};
            $VALUES = memoryUnitArr;
            $ENTRIES = EnumEntriesKt.enumEntries(memoryUnitArr);
        }

        public static MemoryUnit valueOf(String str) {
            return (MemoryUnit) Enum.valueOf(MemoryUnit.class, str);
        }

        public MemoryUnit(String str, int i) {
        }
    }

    public static Bitmap LIZJ(Bitmap bitmap, float f) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Matrix matrix = new Matrix();
        matrix.postScale(f, f);
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap, 0, 0, width, height, matrix, true);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
    }

    public static void LIZLLL(String prefix, Bitmap bitmap) throws IOException {
        Object objValueOf;
        InterfaceC1162204Zt<Room> room;
        Room value;
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(C442650HHg.LIZ()), "porn_test");
        if (!file.exists()) {
            file.mkdirs();
        }
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null) {
            objValueOf = Long.valueOf(value.getRoomId());
        } else {
            objValueOf = "pron_default";
        }
        File file2 = new File(file, objValueOf.toString());
        if (!file2.exists()) {
            file2.mkdirs();
        }
        String str = new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(new Date());
        StringBuilder sb = StringBuilderCache.get();
        sb.append(prefix);
        sb.append("_bitmap_");
        sb.append(str);
        sb.append(".jpg");
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(new File(file2, StringBuilderCache.release(sb)));
            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
            fileOutputStream.flush();
            fileOutputStream.close();
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.ai.im.rec4.vis.h.vis11", "sabittsdcar", "java/io/IOException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static Bitmap LIZIZ(int i, int i2, Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Matrix matrix = new Matrix();
        matrix.postScale(i / width, i2 / height);
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap, 0, 0, width, height, matrix, true);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
    }

    public static byte[] LIZ(ByteBuffer buffer, int i, int i2, int i3, int i4, float f) throws IOException {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(i3 * i4 * 4);
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
        bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.copyPixelsFromBuffer(buffer);
        LIZIZ(i3, i4, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap).compress(Bitmap.CompressFormat.JPEG, (int) (f * 100.0f), byteArrayOutputStream);
        try {
            byteArrayOutputStream.flush();
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.close();
            return byteArray;
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.ai.im.rec4.vis.h.vis11", "gcom60str1", "java/io/IOException", ProfileManager.VERSION);
            return null;
        }
    }
}
