package X;

import android.content.Context;
import android.graphics.BitmapFactory;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.cutsame.prepare.PrepareFailureMessage;
import com.bytedance.ies.cutsame.prepare.VEEditorUtils$optimizeMediaSize$1;
import com.bytedance.ies.cutsame.util.FileUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.effectmanager.common.utils.MD5Utils;
import com.ss.android.vesdk.VEEditor;
import java.io.File;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* renamed from: X.0eaw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1098950eaw {
    public volatile boolean LIZ;
    public C1098930eau LIZIZ;

    public static String LIZ(String str, String str2) {
        boolean z;
        boolean zContains$default = false;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return str2;
        }
        String strSubstring = null;
        if (str != null) {
            String separator = File.separator;
            Intrinsics.checkNotNullExpressionValue(separator, "separator");
            zContains$default = StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) separator, false, 2, (Object) null);
        }
        if (zContains$default) {
            if (str != null) {
                try {
                    String separator2 = File.separator;
                    Intrinsics.checkNotNullExpressionValue(separator2, "separator");
                    strSubstring = str.substring(StringsKt__StringsKt.lastIndexOf$default((CharSequence) str, separator2, 0, false, 6, (Object) null) + 1);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String).substring(startIndex)");
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.cut1.prepare.ResizeMediaHelper", "gendty", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
            String strStringPlus = Intrinsics.stringPlus(".", strSubstring);
            if (strStringPlus.equals(".jpeg")) {
                return ".jpg";
            }
            return strStringPlus;
        }
        return str2;
    }

    public final void LIZIZ(final Context context, final List<C757760ThD> list, final int i, final Function1<? super Float, Unit> function1, final Function0<Unit> function0, final Function0<Unit> function02, final Function1<? super PrepareFailureMessage, Unit> function12) throws Throwable {
        boolean z;
        String outputPath;
        String strStringPlus;
        final C757760ThD c757760ThD = list.get(i);
        String inputPath = c757760ThD.LIZ;
        if (c757760ThD.LIZIZ == 1) {
            z = true;
        } else {
            z = false;
        }
        String separator = File.separator;
        Intrinsics.checkNotNullExpressionValue(separator, "separator");
        if (StringsKt__StringsKt.lastIndexOf$default((CharSequence) inputPath, separator, 0, false, 6, (Object) null) > 0) {
            FileUtils.LIZ.getClass();
            if (FileUtils.LJI(inputPath)) {
                if (!z) {
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inJustDecodeBounds = true;
                    FileUtils.LIZIZ(context, options, inputPath);
                    strStringPlus = Intrinsics.stringPlus(MD5Utils.getMD5String(inputPath), LIZ(options.outMimeType, ".png"));
                } else {
                    strStringPlus = Intrinsics.stringPlus(MD5Utils.getMD5String(inputPath), LIZ(context.getContentResolver().getType(Uri.parse(inputPath)), ".mp4"));
                }
            } else {
                String mD5String = MD5Utils.getMD5String(inputPath);
                String strSubstring = inputPath.substring(StringsKt__StringsKt.lastIndexOf$default((CharSequence) inputPath, '.', 0, false, 6, (Object) null));
                Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String).substring(startIndex)");
                strStringPlus = Intrinsics.stringPlus(mD5String, strSubstring);
            }
            outputPath = C1097480eYZ.LIZ + ((Object) separator) + strStringPlus;
        } else {
            outputPath = "";
        }
        if (this.LIZ) {
            return;
        }
        if (C1098990eb0.LIZ.LIZJ(outputPath)) {
            Intrinsics.checkNotNullParameter(outputPath, "newPath");
            c757760ThD.LIZLLL = true;
            c757760ThD.LIZ = outputPath;
            if (function0 != null) {
                function0.invoke();
            }
            int i2 = i + 1;
            if (i2 < list.size()) {
                LIZIZ(context, list, i2, function1, function0, function02, function12);
                return;
            } else {
                function02.invoke();
                return;
            }
        }
        VEEditor vEEditor = C1098900ear.LIZ;
        String workSpacePath = C1097480eYZ.LIZ;
        InterfaceC1098970eay interfaceC1098970eay = new InterfaceC1098970eay() { // from class: X.0eat
            @Override // X.InterfaceC1098970eay
            public final void onProgress(float f) {
                Function1<Float, Unit> function13 = function1;
                if (function13 != null) {
                    function13.invoke(Float.valueOf(f));
                }
            }

            @Override // X.InterfaceC1098970eay
            public final void LIZ(C1098930eau task) {
                Intrinsics.checkNotNullParameter(task, "task");
                C1098950eaw c1098950eaw = this.LIZ;
                c1098950eaw.LIZIZ = task;
                if (c1098950eaw.LIZ) {
                    task.LIZ();
                }
            }

            @Override // X.InterfaceC1098970eay
            public final void onCancel(String inputPath2, String outputPath2) {
                Intrinsics.checkNotNullParameter(inputPath2, "inputPath");
                Intrinsics.checkNotNullParameter(outputPath2, "outputPath");
                FileUtils fileUtils = FileUtils.LIZ;
                File file = new File(outputPath2);
                fileUtils.getClass();
                FileUtils.LJIIIZ(file);
            }

            @Override // X.InterfaceC1098970eay
            public final void onSuccess(String inputPath2, String outputPath2) throws Throwable {
                Intrinsics.checkNotNullParameter(inputPath2, "inputPath");
                Intrinsics.checkNotNullParameter(outputPath2, "outputPath");
                C757760ThD c757760ThD2 = c757760ThD;
                c757760ThD2.getClass();
                c757760ThD2.LIZLLL = true;
                c757760ThD2.LIZ = outputPath2;
                C1098990eb0.LIZ.LIZ(outputPath2);
                Function0<Unit> function03 = function0;
                if (function03 != null) {
                    function03.invoke();
                }
                int i3 = i + 1;
                if (i3 < list.size()) {
                    this.LIZ.LIZIZ(context, list, i3, function1, function0, function02, function12);
                } else {
                    function02.invoke();
                }
            }

            @Override // X.InterfaceC1098970eay
            public final void onError(String inputPath2, String outputPath2, String errorInfo) {
                Intrinsics.checkNotNullParameter(inputPath2, "inputPath");
                Intrinsics.checkNotNullParameter(outputPath2, "outputPath");
                Intrinsics.checkNotNullParameter(errorInfo, "errorInfo");
                FileUtils fileUtils = FileUtils.LIZ;
                File file = new File(outputPath2);
                fileUtils.getClass();
                FileUtils.LJIIIZ(file);
                function12.invoke(new PrepareFailureMessage(inputPath2, outputPath2, errorInfo));
            }
        };
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(inputPath, "inputPath");
        Intrinsics.checkNotNullParameter(outputPath, "outputPath");
        Intrinsics.checkNotNullParameter(workSpacePath, "workSpacePath");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new VEEditorUtils$optimizeMediaSize$1(context, inputPath, 1920, 1920, interfaceC1098970eay, outputPath, workSpacePath, null, null), 2, null);
    }
}
