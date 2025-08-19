package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.message.model.ControlMessage;
import com.bytedance.android.livesdk.message.model.RoomMessage;
import com.bytedance.android.livesdk.utils.ntp.LiveNtpUtil;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.android.livesdkapi.message.TextFormat;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.09vw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2572909vw {
    public static C2536909q8 LIZIZ(String str) {
        C2536909q8 c2536909q8 = new C2536909q8();
        CommonMessageData commonMessageData = new CommonMessageData();
        commonMessageData.createTime = LiveNtpUtil.currentTimeMillis();
        commonMessageData.showMsg = true;
        c2536909q8.setBaseMessage(commonMessageData);
        c2536909q8.isLocalInsertMsg = true;
        c2536909q8.setSchema("");
        c2536909q8.h = R.drawable.__res_0x7f08638d;
        IText iText = (IText) C21248617yr.LIZLLL(IText.class);
        iText.setDefaultPattern(str);
        TextFormat textFormat = new TextFormat();
        textFormat.setColor("#FFFFFF");
        iText.setDefaultFormat(textFormat);
        commonMessageData.setDisplayText(iText);
        return c2536909q8;
    }

    public static ControlMessage LIZ(long j) {
        ControlMessage controlMessage = new ControlMessage();
        CommonMessageData commonMessageData = new CommonMessageData();
        commonMessageData.roomId = j;
        commonMessageData.messageId = -1L;
        commonMessageData.showMsg = true;
        MessageType messageType = MessageType.CONTROL;
        commonMessageData.setMethod(messageType.getWsMethod());
        controlMessage.setBaseMessage(commonMessageData);
        controlMessage.setMessageMethod(messageType.getWsMethod());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ControlMessage action = ");
        sb.append(1L);
        ALogger.d("DJTEST", StringBuilderCache.release(sb));
        controlMessage.setAction(1L);
        return controlMessage;
    }

    public static RoomMessage LIZJ(long j, String str) {
        RoomMessage roomMessage = new RoomMessage();
        MessageType messageType = MessageType.ROOM;
        roomMessage.setMessageMethod(messageType.getWsMethod());
        CommonMessageData commonMessageData = new CommonMessageData();
        commonMessageData.roomId = j;
        commonMessageData.showMsg = true;
        commonMessageData.setMethod(messageType.getWsMethod());
        roomMessage.setBaseMessage(commonMessageData);
        roomMessage.setContent(str);
        return roomMessage;
    }

    public static C2500209kD LJ(long j, Text text, User user) {
        if (text == null) {
            return null;
        }
        CommonMessageData commonMessageData = new CommonMessageData();
        commonMessageData.roomId = j;
        commonMessageData.showMsg = true;
        commonMessageData.setDisplayText(text);
        MessageType messageType = MessageType.SOCIAL;
        commonMessageData.setMethod(messageType.getWsMethod());
        C2500209kD c2500209kD = new C2500209kD();
        c2500209kD.setBaseMessage(commonMessageData);
        c2500209kD.LJIILJJIL(user);
        c2500209kD.setMessageMethod(messageType.getWsMethod());
        return c2500209kD;
    }

    public static C2572809vv LIZLLL(long j, ImageModel imageModel, String str, int i, String str2, String str3, String str4, String str5) {
        C2572809vv c2572809vv = new C2572809vv();
        CommonMessageData commonMessageData = new CommonMessageData();
        commonMessageData.roomId = j;
        c2572809vv.setBaseMessage(commonMessageData);
        c2572809vv.LJJ(imageModel);
        c2572809vv.setTraceId(str);
        c2572809vv.LJJI(i);
        c2572809vv.setContent(str2);
        c2572809vv.setColor(str3);
        c2572809vv.LJIJJ(str4);
        c2572809vv.LJIJI(str5);
        return c2572809vv;
    }
}
