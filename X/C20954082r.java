package X;

import android.content.Context;
import com.ss.android.ugc.aweme.trade.goods.settings.SettingData;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.082r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C20954082r {
    public static final /* synthetic */ int LIZ = 0;

    static {
        new LinkedList();
    }

    public static void LIZ(C16UD viewWrapper, Context context) {
        Intrinsics.checkNotNullParameter(viewWrapper, "viewWrapper");
        Intrinsics.checkNotNullParameter(context, "context");
        SettingData settingData = C20953082q.LIZ;
        String url = viewWrapper.LIZJ;
        Intrinsics.checkNotNullParameter(url, "url");
        List<String> matchUrls = C20953082q.LIZ.getMatchUrls();
        if (matchUrls != null) {
            matchUrls.contains(url);
        }
    }
}
