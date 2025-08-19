package X;

import android.graphics.Bitmap;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.LogLevel;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLELoggerListener;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nleeditor.NLE;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.concurrent.ThreadsKt;
import kotlin.io.FilesKt__FileReadWriteKt;
import kotlin.jvm.internal.ALambdaS550S0200000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0eeX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1101180eeX {
    public static final File LIZ(NLEModel model, String str, Bitmap bitmap, String draftPath, String veModel) {
        boolean z;
        String jsonString;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(draftPath, "draftPath");
        Intrinsics.checkNotNullParameter(veModel, "veModel");
        File file = new File(draftPath, Intrinsics.stringPlus("draft_", new SimpleDateFormat("MM.dd-HHmmss.SSS", Locale.getDefault()).format(new Date())));
        if (!file.exists()) {
            file.mkdirs();
        }
        File file2 = new File(file, "model.json");
        String jsonString2 = model.toJsonString();
        Intrinsics.checkNotNullExpressionValue(jsonString2, "model.toJsonString()");
        FilesKt__FileReadWriteKt.writeText$default(file2, jsonString2, null, 2, null);
        if (model.getStage() != null) {
            File file3 = new File(file, "stage.json");
            NLENode stage = model.getStage();
            if (stage == null || (jsonString = stage.toJsonString()) == null) {
                jsonString = "empty";
            }
            FilesKt__FileReadWriteKt.writeText$default(file3, jsonString, null, 2, null);
            NLEModel nLEModelLJJJJ = NLEModel.LJJJJ(model.getStage().deepClone());
            NLEEditor nLEEditor = new NLEEditor();
            nLEEditor.LJIILLIIL(nLEModelLJJJJ);
            nLEEditor.LIZJ();
            nLEEditor.LJFF();
            ThreadsKt.thread$default(false, false, null, null, 0, new ALambdaS550S0200000_25(file, nLEEditor, 15), 31, null);
            if (bitmap != null) {
                try {
                    File file4 = new File(file, "draft_cover.png");
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    Intrinsics.checkNotNullExpressionValue(byteArray, "byteArrayStream.toByteArray()");
                    FilesKt__FileReadWriteKt.writeBytes(file4, byteArray);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.nleeditor.NLEDebugUtilsKt", "storeNLEModel", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
        if (StringsKt__StringsKt.isBlank(str)) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            try {
                FilesKt__FileReadWriteKt.writeText$default(new File(file, "ve_sequence.json"), str, null, 2, null);
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.ie.nleeditor.NLEDebugUtilsKt", "dumpNLE", "java/lang/Exception", ProfileManager.VERSION);
                NLELoggerListener nLELoggerListener = NLE.LIZIZ;
                if (nLELoggerListener != null) {
                    nLELoggerListener.onLog(LogLevel.LEVEL_WARNING, Intrinsics.stringPlus("dump NLE: write ve sequnece json error! ", e2.getMessage()));
                }
            }
        }
        if (!StringsKt__StringsKt.isBlank(veModel)) {
            try {
                FilesKt__FileReadWriteKt.writeText$default(new File(file, "ve_model.json"), veModel, null, 2, null);
                return file;
            } catch (Exception e3) {
                CatcherTrace.reportThrowable(e3, "c.b.ie.nleeditor.NLEDebugUtilsKt", "dumpNLE", "java/lang/Exception", ProfileManager.VERSION);
                NLELoggerListener nLELoggerListener2 = NLE.LIZIZ;
                if (nLELoggerListener2 != null) {
                    nLELoggerListener2.onLog(LogLevel.LEVEL_WARNING, Intrinsics.stringPlus("dump NLE: write ve model json error! ", e3.getMessage()));
                }
            }
        }
        return file;
    }
}
