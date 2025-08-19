package X;

import android.content.Context;
import android.content.res.AssetManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonSyntaxException;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02jN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C711402jN {
    public static final List<Aweme> LIZ = new ArrayList();

    public static List LIZ(Context context) throws IOException {
        AssetManager assets;
        StringBuilder sb = new StringBuilder();
        InputStream inputStreamOpen = null;
        if (context == null) {
            assets = null;
        } else {
            try {
                assets = context.getAssets();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.set1.myp", "glocj", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        if (assets != null) {
            inputStreamOpen = assets.open("mock_profile_list.json");
        }
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpen));
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null) {
                break;
            }
            sb.append(line);
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        try {
            return GsonUtil.toList(string, Aweme[].class);
        } catch (JsonSyntaxException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pr.set1.myp", "gdemli", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
            return new ArrayList();
        }
    }
}
