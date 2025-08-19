package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.sidebar.component.DefaultDiffViewCellComponent;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0WPv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C827080WPv extends DefaultDiffViewCellComponent {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C827080WPv(C849860XFl sContext) {
        super(sContext);
        Intrinsics.checkNotNullParameter(sContext, "sContext");
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIIJ(String businessId) {
        String queryParameter;
        String str;
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        if (Intrinsics.areEqual(businessId, "launch_group_chat")) {
            String schema = String.valueOf(this.a.LJ.get("schema"));
            Intrinsics.checkNotNullParameter(schema, "schema");
            if (!StringsKt__StringsKt.isBlank(schema)) {
                Uri uri = Uri.parse(schema);
                if (uri != null) {
                    queryParameter = uri.getQueryParameter("source");
                } else {
                    queryParameter = null;
                }
                Pair[] pairArr = new Pair[2];
                pairArr[0] = TuplesKt.to("enter_from", "message");
                if (Intrinsics.areEqual(queryParameter, "service_group_config")) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                pairArr[1] = TuplesKt.to("is_service_group", str);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("navigation_create_group_show", (Map<String, String>) MapsKt__MapsKt.mapOf(pairArr), "com.ss.android.ugc.aweme.sidebar.SideBarMobHelper", "com.ss.android.ugc.aweme.sidebar.SideBarMobHelper", "navigationCreateGroupShow", "(Ljava/lang/String;)V", "0");
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.DefaultDiffViewCellComponent
    public final void LJJJJLI(InterfaceC828980WXd<C829490WZc> interfaceC828980WXd, C829490WZc c829490WZc) {
        String strLIZJ;
        String queryParameter;
        String str;
        super.LJJJJLI(interfaceC828980WXd, c829490WZc);
        if (c829490WZc == null || (strLIZJ = c829490WZc.LIZJ()) == null) {
            strLIZJ = "";
        }
        if (Intrinsics.areEqual(this.a.LIZJ, "launch_group_chat") && !StringsKt__StringsKt.isBlank(strLIZJ)) {
            Uri uri = Uri.parse(strLIZJ);
            if (uri != null) {
                queryParameter = uri.getQueryParameter("source");
            } else {
                queryParameter = null;
            }
            Pair[] pairArr = new Pair[2];
            pairArr[0] = TuplesKt.to("enter_from", "message");
            if (Intrinsics.areEqual(queryParameter, "service_group_config")) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            pairArr[1] = TuplesKt.to("is_service_group", str);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("navigation_create_group_click", (Map<String, String>) MapsKt__MapsKt.mapOf(pairArr), "com.ss.android.ugc.aweme.sidebar.SideBarMobHelper", "com.ss.android.ugc.aweme.sidebar.SideBarMobHelper", "navigationCreateGroupClick", "(Ljava/lang/String;)V", "0");
        }
    }
}
