package X;

import android.app.Activity;
import android.app.Dialog;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.pad_impl.common.custom_view.PadCustomViewServiceImpl;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.shareplatform.root.ChannelUiKey;
import com.ss.android.ugc.aweme.shareplatform.root.SharePanelModel;
import com.ss.android.ugc.aweme.shareplatform.ui.CommonShareDialogPanel;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0e8m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1081490e8m extends AbstractC1081430e8g {
    public final List<String> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"users", "channels"});
    public final Map<ChannelKey, Integer> LIZIZ = MapsKt__MapsKt.mutableMapOf(TuplesKt.to(ChannelKey.douPlus, Integer.valueOf(ChannelUiKey.SMART_CIRCLE_DUX_TYPE.getKey())));

    @Override // X.AbstractC1081430e8g
    public final List<String> LJI() {
        return this.LIZ;
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x01ea  */
    /* JADX WARN: Type inference failed for: r0v36, types: [T, kotlin.Unit] */
    @Override // X.AbstractC1081430e8g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.shareplatform.root.SharePanelModel LIZJ(final X.C1086920eHX r18) throws org.json.JSONException, android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 553
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1081490e8m.LIZJ(X.0eHX):com.ss.android.ugc.aweme.shareplatform.root.SharePanelModel");
    }

    @Override // X.AbstractC1081430e8g
    public final Dialog LIZLLL(Activity activity, Fragment fragment, int i, SharePanelModel model) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(model, "model");
        CommonShareDialogPanel commonShareDialogPanel = new CommonShareDialogPanel(activity, fragment, PadCustomViewServiceImpl.LIZIZ().LJIIIIZZ(i, false), true);
        commonShareDialogPanel.init(model, 3);
        return commonShareDialogPanel;
    }
}
