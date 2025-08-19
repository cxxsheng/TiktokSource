package X;

import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.android.livesdk.chatroom.RoomBundleUtilsKt;
import com.bytedance.android.livesdk.room.Task.api.LiveTaskType;
import com.bytedance.android.livesdk.room.data.LiveContext;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Adx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C271620Adx extends C0BC0<C1161304Zk, LiveContext> {
    @Override // X.InterfaceC2270431Dn4
    public final String taskID() {
        return "VsPageSourceLogInitTask";
    }

    @Override // X.InterfaceC2270431Dn4
    public final LiveTaskType taskType() {
        return LiveTaskType.MAIN;
    }

    @Override // com.bytedance.android.livesdk.room.Task.base.LiveTask
    public final List<String> LIZLLL() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("RoomSessionTaskConst_SessionContainerIntentInitTask");
        return arrayList;
    }

    @Override // X.InterfaceC2270431Dn4
    public final void run() {
        C271630Ady c271630Ady;
        String str;
        String str2;
        C1161304Zk c1161304ZkLJI = LJI();
        Bundle bundle = c1161304ZkLJI.LJIILJJIL;
        if (bundle == null) {
            c271630Ady = null;
        } else {
            String string = bundle.getString("live.intent.extra.vs.VS_RECOMMEND_TYPE");
            String string2 = c1161304ZkLJI.LJIILJJIL.getString("live.intent.extra.vs.BOOST_TASK_ID");
            String string3 = c1161304ZkLJI.LJIILJJIL.getString("live.intent.extra.vs.EXTRA_INSERT_TASK_ID");
            c271630Ady = new C271630Ady();
            if (TextUtils.isEmpty(string)) {
                string = "";
            }
            Intrinsics.checkNotNullParameter(string, "<set-?>");
            c271630Ady.LIZLLL = string;
            if (TextUtils.isEmpty(string2)) {
                string2 = "";
            }
            Intrinsics.checkNotNullParameter(string2, "<set-?>");
            c271630Ady.LJIIZILJ = string2;
            if (TextUtils.isEmpty(string3)) {
                string3 = "";
            }
            Intrinsics.checkNotNullParameter(string3, "<set-?>");
            c271630Ady.LJ = string3;
            if (TextUtils.isEmpty(c1161304ZkLJI.LJ)) {
                str = "";
            } else {
                str = c1161304ZkLJI.LJ;
            }
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            c271630Ady.LIZIZ = str;
            if (TextUtils.isEmpty(c1161304ZkLJI.LJFF)) {
                str2 = "";
            } else {
                str2 = c1161304ZkLJI.LJFF;
            }
            Intrinsics.checkNotNullParameter(str2, "<set-?>");
            c271630Ady.LIZJ = str2;
            Bundle enterLiveExtra = RoomBundleUtilsKt.getEnterLiveExtra(c1161304ZkLJI.LJIILJJIL);
            if (enterLiveExtra.containsKey("push_type")) {
                String string4 = enterLiveExtra.getString("push_type", "");
                Intrinsics.checkNotNullParameter(string4, "<set-?>");
                c271630Ady.LJFF = string4;
            }
            if (enterLiveExtra.containsKey("live_video_types")) {
                c271630Ady.LJIIL = enterLiveExtra.getInt("live_video_types", 0);
            }
            String string5 = c1161304ZkLJI.LJIILJJIL.getString("live.intent.extra.VS_AWEME_VIDEO_ID");
            if (!TextUtils.isEmpty(string5)) {
                c271630Ady.LJII = string5;
            }
            if (c1161304ZkLJI.LJIILJJIL.containsKey("live.intent.extra.VS_IS_WATCHED_AWEME_VIDEO")) {
                c271630Ady.LJIIIIZZ = Integer.valueOf(c1161304ZkLJI.LJIILJJIL.getInt("live.intent.extra.VS_IS_WATCHED_AWEME_VIDEO"));
            }
        }
        ((C271890AeO) LJI().LIZIZ("RoomSessionTaskConst_live_room_container_data")).LJFF = c271630Ady;
    }
}
