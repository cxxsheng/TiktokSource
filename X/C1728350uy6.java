package X;

import android.app.Activity;
import android.content.Intent;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.creama.ImPictureSwitchCameraActivity;
import com.ss.android.ugc.aweme.im.service.security.LinkScene;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.utils.ToolsServiceHelper;
import java.io.Serializable;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uy6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1728350uy6 implements InterfaceC397180Faz {
    public static final C1728350uy6 LIZ = new C1728350uy6();

    @Override // X.InterfaceC397180Faz
    public final void clearCache() {
        C1728330uy4.LIZ.clear();
        C1728330uy4.LIZIZ.clear();
        C1728330uy4.LIZJ.clear();
        C1728330uy4.LIZLLL = false;
    }

    @Override // X.InterfaceC397180Faz
    public final void onSendMessage(Message message) {
        if (message != null && C1728330uy4.LIZ.containsKey(message.getUuid())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("监听到消息状态改变，msg.uuid = ");
            sb.append(message.getUuid());
            sb.append("，msg.status=");
            sb.append(message.getMsgStatus());
            IMLog.LIZ(StringBuilderCache.release(sb));
            C1728330uy4.LIZ(message);
        }
    }

    @Override // X.InterfaceC397180Faz
    public final void LIZ(Activity context, C397170Fay param) {
        long jLongValue;
        int iIntValue;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(param, "param");
        IMLog.i("ChangeMediaRoute from class switch_camera_activity");
        Intent intent = new Intent(context, (Class<?>) ImPictureSwitchCameraActivity.class);
        intent.putExtra("enter_from", param.LIZ);
        intent.putExtra("conversation_id", param.LIZJ);
        intent.putExtra("msg_id", param.LIZIZ);
        intent.putExtra("flower_param", param.LJ);
        intent.putExtra("goto_chat_room", param.LIZLLL);
        intent.putExtra("entrance", param.LJFF);
        HashMap<String, String> map = param.LJI;
        if ((map instanceof Serializable) && map != null) {
            intent.putExtra("params_for_activity", map);
        }
        Integer num = param.LJII;
        if (num != null && (iIntValue = num.intValue()) != -1) {
            intent.putExtra("exchange_location", iIntValue);
        }
        String str = param.LIZJ;
        if (str != null) {
            LinkScene linkScene = LinkScene.UPLOAD;
            C1744080vNT.LIZ(param, str, linkScene);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(":switch:");
            Long l = param.LIZIZ;
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            sb.append(jLongValue);
            C1744080vNT.LJIIJ(param, StringBuilderCache.release(sb), linkScene);
        }
        ToolsServiceHelper.LIZLLL(context, intent);
    }
}
