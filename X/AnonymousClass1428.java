package X;

import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.router.OnActivityResultCallback;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.live.feedpage.SkylightUnreadResp;
import com.ss.android.ugc.aweme.profile.model.User;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1428, reason: invalid class name */
/* loaded from: classes36.dex */
public final class AnonymousClass1428 {
    @JvmStatic
    public static boolean LIZIZ(SkylightUnreadResp resp) {
        List<User> userList;
        Intrinsics.checkNotNullParameter(resp, "resp");
        if (resp.LJJZ()) {
            if (!C1115400f1T.LIZJ() && ((userList = resp.getUserList()) == null || !(!userList.isEmpty()))) {
                return false;
            }
            return true;
        }
        if (resp.getUserList() == null || !(!r0.isEmpty())) {
            return false;
        }
        return true;
    }

    public static void LIZ(final Context context, C141Y c141y) {
        String strLIZ;
        long jLJJLJLI;
        List<User> userList;
        SkylightUnreadResp skylightUnreadResp;
        Intrinsics.checkNotNullParameter(context, "context");
        boolean zLJJZ = false;
        if (c141y != null && (skylightUnreadResp = c141y.LIZJ) != null && skylightUnreadResp.LJJZ() && !C1115400f1T.LIZJ()) {
            strLIZ = C1115400f1T.LIZ();
        } else {
            strLIZ = "视频更新";
        }
        if (c141y != null) {
            SkylightUnreadResp skylightUnreadResp2 = c141y.LIZJ;
            if (skylightUnreadResp2 != null) {
                jLJJLJLI = skylightUnreadResp2.LJJLJLI();
            } else {
                jLJJLJLI = 0;
                if (c141y == null) {
                    return;
                }
            }
            SkylightUnreadResp skylightUnreadResp3 = c141y.LIZJ;
            if (skylightUnreadResp3 != null && (userList = skylightUnreadResp3.getUserList()) != null) {
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(userList, 10));
                Iterator<T> it = userList.iterator();
                while (it.hasNext()) {
                    arrayList.add(((User) it.next()).getUid());
                }
                String[] strArr = (String[]) arrayList.toArray(new String[0]);
                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "//following/skylight/unread_list");
                smartRouteBuildRoute.withParam("enter_from", "homepage_follow");
                smartRouteBuildRoute.withParam(MiPushMessage.KEY_TITLE, strLIZ);
                smartRouteBuildRoute.withParam("unread_count", jLJJLJLI);
                SkylightUnreadResp skylightUnreadResp4 = c141y.LIZJ;
                if (skylightUnreadResp4 != null) {
                    zLJJZ = skylightUnreadResp4.LJJZ();
                }
                smartRouteBuildRoute.withParam("is_special_follow", zLJJZ);
                smartRouteBuildRoute.withParam("special_follow_ids", strArr);
                smartRouteBuildRoute.withParam("second_page", "special_follow_manage");
                smartRouteBuildRoute.open(100, new OnActivityResultCallback() { // from class: X.142D
                    @Override // com.bytedance.router.OnActivityResultCallback
                    public final void onActivityResult(int i, int i2, Intent intent) {
                        if (100 == i) {
                            Context context2 = context;
                            if (context2 instanceof FragmentActivity) {
                                C2255108lm.LIZ((FragmentActivity) context2).i.setValue(Boolean.TRUE);
                            }
                        }
                    }
                });
            }
        }
    }
}
