package X;

import android.os.Bundle;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.comment.ui.InputFunctionConfig;
import com.ss.android.ugc.aweme.log.ReportTool;
import com.ss.android.ugc.aweme.log.ReportType;
import java.io.Serializable;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0dZ9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1059400dZ9 {
    @JvmStatic
    public static ImageView LIZ(C1055690dTA c1055690dTA, ImageView imageView, ImageView imageView2) {
        Bundle arguments;
        Serializable serializable;
        InputFunctionConfig inputFunctionConfig = null;
        if (c1055690dTA == null) {
            C1046610dEW c1046610dEW = new C1046610dEW("InputLayoutOptV2: intputContext is null in getEnterFullPageBtn", null);
            c1046610dEW.LIZJ(ReportTool.CUSTOM_EXCEPTION);
            C1064290dh2 c1064290dh2 = C1064340dh7.LIZIZ;
            ReportType reportType = ReportType.NORMAL;
            c1064290dh2.getClass();
            C1064290dh2.LIZLLL("commentloginput_layout_opt_v2", c1046610dEW, reportType);
            return imageView;
        }
        InputFunctionConfig inputFunctionConfig2 = c1055690dTA.A;
        if (inputFunctionConfig2 == null) {
            Fragment fragment = c1055690dTA.e;
            if (fragment != null && (arguments = fragment.getArguments()) != null && (serializable = arguments.getSerializable("functionConfig")) != null) {
                inputFunctionConfig = (InputFunctionConfig) serializable;
            }
            inputFunctionConfig2 = inputFunctionConfig;
        }
        if (C1059410dZA.LIZ(inputFunctionConfig2)) {
            return imageView2;
        }
        return imageView;
    }
}
