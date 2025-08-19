package X;

import android.os.Message;
import android.text.TextUtils;
import com.bytedance.android.live.broadcast.api.monitor.game.CoreLinkTrace;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.livesdk.model.XTCategory;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import org.json.JSONException;

/* renamed from: X.0ncS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1445850ncS extends AbstractC1446310ndC {
    public StartLiveViewModel LIZ;
    public Message LIZIZ;

    @Override // X.InterfaceC1446410ndM
    public final void LIZIZ(C1446400ndL c1446400ndL) throws JSONException {
        Message value;
        Object obj;
        Object obj2;
        String strName;
        LiveMode value2;
        InterfaceC1162204Zt<LiveMode> interfaceC1162204ZtVl1;
        InterfaceC1162204Zt<Message> interfaceC1162204ZtXl1;
        InterfaceC1162204Zt<LiveMode> interfaceC1162204ZtVl12;
        LiveMode value3;
        LiveMode value4;
        Object obj3;
        Object obj4;
        XTCategory xTCategory;
        InterfaceC1162204Zt<Message> interfaceC1162204ZtXl12;
        StartLiveViewModel startLiveViewModel;
        InterfaceC1162304Zu room;
        InterfaceC1162204Zt<LiveMode> interfaceC1162204ZtVl13;
        String strName2;
        String string;
        LiveMode value5;
        InterfaceC1162204Zt<LiveMode> interfaceC1162204ZtVl14;
        Object obj5;
        InterfaceC1162204Zt<LiveMode> interfaceC1162204ZtVl15;
        LiveMode value6;
        InterfaceC1162204Zt<Message> interfaceC1162204ZtXl13;
        Object obj6;
        InterfaceC1162204Zt<Message> interfaceC1162204ZtXl14;
        StartLiveViewModel startLiveViewModel2 = this.LIZ;
        Object obj7 = null;
        if (startLiveViewModel2 != null && (interfaceC1162204ZtXl14 = startLiveViewModel2.Xl1()) != null) {
            value = interfaceC1162204ZtXl14.getValue();
        } else {
            value = null;
        }
        this.LIZIZ = value;
        if (value != null) {
            obj = value.obj;
        } else {
            obj = null;
        }
        if (obj instanceof Exception) {
            StartLiveViewModel startLiveViewModel3 = this.LIZ;
            if (startLiveViewModel3 != null && (interfaceC1162204ZtXl13 = startLiveViewModel3.Xl1()) != null) {
                C1445680ncB c1445680ncB = StartLiveViewModel.A4;
                Message message = this.LIZIZ;
                if (message != null) {
                    obj6 = message.obj;
                } else {
                    obj6 = null;
                }
                c1445680ncB.getClass();
                interfaceC1162204ZtXl13.setValue(C1445680ncB.LIZ(10, obj6));
            }
            StartLiveViewModel startLiveViewModel4 = this.LIZ;
            if (startLiveViewModel4 != null && (interfaceC1162204ZtVl15 = startLiveViewModel4.vl1()) != null && (value6 = interfaceC1162204ZtVl15.getValue()) != null) {
                strName2 = value6.name();
            } else {
                strName2 = null;
            }
            Message message2 = this.LIZIZ;
            if (message2 != null && (obj5 = message2.obj) != null) {
                string = obj5.toString();
            } else {
                string = null;
            }
            C639100OvJ.LIZIZ(strName2, "create_room_exception", string);
            StartLiveViewModel startLiveViewModel5 = this.LIZ;
            if (startLiveViewModel5 != null && (interfaceC1162204ZtVl14 = startLiveViewModel5.vl1()) != null) {
                value5 = interfaceC1162204ZtVl14.getValue();
            } else {
                value5 = null;
            }
            Message message3 = this.LIZIZ;
            if (message3 != null) {
                obj7 = message3.obj;
            }
            CoreLinkTrace.LJII(value5, obj7);
            return;
        }
        if (value != null) {
            obj2 = value.obj;
        } else {
            obj2 = null;
        }
        if (obj2 instanceof Room) {
            StartLiveViewModel startLiveViewModel6 = this.LIZ;
            if (startLiveViewModel6 != null && (interfaceC1162204ZtVl13 = startLiveViewModel6.vl1()) != null) {
                value4 = interfaceC1162204ZtVl13.getValue();
            } else {
                value4 = null;
            }
            Message message4 = this.LIZIZ;
            if (message4 != null) {
                obj3 = message4.obj;
            } else {
                obj3 = null;
            }
            CoreLinkTrace.LJII(value4, obj3);
            Message message5 = this.LIZIZ;
            if (message5 != null) {
                obj4 = message5.obj;
            } else {
                obj4 = null;
            }
            if ((obj4 instanceof Room) && obj4 != null && (startLiveViewModel = this.LIZ) != null && (room = startLiveViewModel.getRoom()) != null) {
                room.setValue(obj4);
            }
            StartLiveViewModel startLiveViewModel7 = this.LIZ;
            if (startLiveViewModel7 != null && (interfaceC1162204ZtXl12 = startLiveViewModel7.Xl1()) != null) {
                C1445680ncB c1445680ncB2 = StartLiveViewModel.A4;
                Message message6 = this.LIZIZ;
                if (message6 != null) {
                    obj7 = message6.obj;
                }
                c1445680ncB2.getClass();
                interfaceC1162204ZtXl12.setValue(C1445680ncB.LIZ(10, obj7));
            }
            StartLiveViewModel startLiveViewModel8 = this.LIZ;
            if (startLiveViewModel8 != null && (xTCategory = (XTCategory) ((InterfaceC1162304Zu) startLiveViewModel8.o.LIZ(startLiveViewModel8, StartLiveViewModel.B4[9])).getValue()) != null) {
                if (!TextUtils.isEmpty(xTCategory.getMCategoryName()) || !TextUtils.isEmpty(xTCategory.getMGameCategoryName())) {
                    LivePluginProperties.LIVE_BROADCAST_XT_CATEGORY.LIZJ(xTCategory);
                    return;
                }
                return;
            }
            return;
        }
        StartLiveViewModel startLiveViewModel9 = this.LIZ;
        if (startLiveViewModel9 != null && (interfaceC1162204ZtVl12 = startLiveViewModel9.vl1()) != null && (value3 = interfaceC1162204ZtVl12.getValue()) != null) {
            strName = value3.name();
        } else {
            strName = null;
        }
        C639100OvJ.LIZIZ(strName, "create_room_null", "create room null");
        StartLiveViewModel startLiveViewModel10 = this.LIZ;
        if (startLiveViewModel10 != null && (interfaceC1162204ZtXl1 = startLiveViewModel10.Xl1()) != null) {
            StartLiveViewModel.A4.getClass();
            interfaceC1162204ZtXl1.setValue(C1445680ncB.LIZ(10, null));
        }
        StartLiveViewModel startLiveViewModel11 = this.LIZ;
        if (startLiveViewModel11 != null && (interfaceC1162204ZtVl1 = startLiveViewModel11.vl1()) != null) {
            value2 = interfaceC1162204ZtVl1.getValue();
        } else {
            value2 = null;
        }
        Message message7 = this.LIZIZ;
        if (message7 != null) {
            obj7 = message7.obj;
        }
        CoreLinkTrace.LJII(value2, obj7);
    }
}
