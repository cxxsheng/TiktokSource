package X;

import android.view.View;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmItem;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.forest.utils.LoaderUtils;
import com.bytedance.ies.ugc.aweme.poi.toolkit.btm.ErrorUploader;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0cQz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1015900cQz {
    public final String LIZ;
    public String LIZIZ;
    public final BtmItemBuilder LIZJ;
    public View LIZLLL;

    public final JSONObject LIZ() {
        BtmItem btmItemBuild = this.LIZJ.build();
        btmItemBuild.getPageFinder().btmPageId = this.LIZIZ;
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        JSONObject jSONObjectCreateBtmChain = btmSDK.createBtmChain(btmItemBuild);
        if (jSONObjectCreateBtmChain.length() == 0) {
            if (LoaderUtils.INSTANCE.isNotNullOrEmpty(btmItemBuild.getPageFinder().btmPageId)) {
                ErrorUploader.LIZ(this.LIZLLL, this.LIZ);
                return jSONObjectCreateBtmChain;
            }
            String strLJ = C1015870cQw.LJ(btmItemBuild.getPageFinder().view);
            if (strLJ != null && strLJ.length() != 0) {
                btmItemBuild.getPageFinder().btmPageId = strLJ;
                jSONObjectCreateBtmChain = btmSDK.createBtmChain(btmItemBuild);
                if (jSONObjectCreateBtmChain.length() == 0) {
                    ErrorUploader.LIZ(this.LIZLLL, this.LIZ);
                }
            } else {
                ErrorUploader.LIZ(this.LIZLLL, this.LIZ);
                return jSONObjectCreateBtmChain;
            }
        }
        return jSONObjectCreateBtmChain;
    }

    @Deprecated(message = "根据View来找页面很不靠谱，非常不推荐使用该方式来埋BTM", replaceWith = @ReplaceWith(expression = "withBtmPageId(btmPageId)", imports = {}))
    public final void LIZIZ(View view) {
        this.LIZLLL = view;
        this.LIZJ.withView(view);
    }

    public C1015900cQz(String btm, Boolean bool) {
        Intrinsics.checkNotNullParameter(btm, "btm");
        this.LIZ = btm;
        this.LIZJ = new BtmItemBuilder(btm, bool);
    }
}
