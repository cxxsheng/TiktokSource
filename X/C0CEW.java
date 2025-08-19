package X;

import android.content.Context;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.api.fulllink.InteractLinkFullLinkMonitor;
import com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor;
import com.bytedance.android.live.liveinteract.plantform.permission.model.BaseCheckException;
import com.bytedance.android.live.liveinteract.plantform.permission.model.LinkCheckResult;
import com.bytedance.android.live.liveinteract.plantform.permission.model.OperateType;
import com.bytedance.android.livesdk.message.model.RTChorusOperateType;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0CEW, reason: invalid class name */
/* loaded from: classes52.dex */
public abstract class C0CEW implements C0PAE {
    public final C0PAP LIZ;

    public C0CEW(C0PAP chorusEventHandler) {
        Intrinsics.checkNotNullParameter(chorusEventHandler, "chorusEventHandler");
        this.LIZ = chorusEventHandler;
    }

    @Override // X.C0PAE
    public final void LIZ(Context context, final String source) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(source, "source");
        OperateType operateType = OperateType.APPLY;
        ArrayList arrayList = new ArrayList();
        arrayList.add(C0CP9.LIZ(operateType, 2));
        arrayList.add(new C1GK9(context, operateType, 2));
        arrayList.add(new C1I66(context, operateType, 2));
        arrayList.add(new C1GKM(context));
        arrayList.add(new C1I65(context, operateType, 2));
        arrayList.add(new C0CP7(context, operateType));
        C0CJY.LIZ(arrayList).LIZIZ(new InterfaceC315710CJa<LinkCheckResult>() { // from class: X.0CBh
            @Override // X.InterfaceC315710CJa
            public final void LIZ(BaseCheckException exception) throws JSONException {
                Intrinsics.checkNotNullParameter(exception, "exception");
                ALogger.d("ChorusJsbService", "checkPermission onFailed");
                this.LIZ.LIZ.LIZ(source, false);
                InteractLinkFullLinkMonitor.LJ(OperateType.APPLY.ordinal(), 2, exception);
                TalkRoomBusinessFullLinkMonitor.LIZ.getClass();
                TalkRoomBusinessFullLinkMonitor.LJJJLL(exception);
                C0CB7.LJJJJI(exception);
            }

            @Override // X.InterfaceC315710CJa
            public final void onResult(LinkCheckResult linkCheckResult) throws JSONException {
                ALogger.d("ChorusJsbService", "checkPermission onSuccess");
                this.LIZ.LIZ.LIZ(source, true);
                InteractLinkFullLinkMonitor.LJFF(OperateType.APPLY.ordinal(), 2);
                TalkRoomBusinessFullLinkMonitor.LIZ.getClass();
                TalkRoomBusinessFullLinkMonitor.LJJJLZIJ();
                C0CB7.LJJJJIZL();
            }
        });
    }

    @Override // X.C0PAE
    public void LIZIZ(String musicId, String orderUserId, RTChorusOperateType actionType, int i) {
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        Intrinsics.checkNotNullParameter(musicId, "musicId");
        Intrinsics.checkNotNullParameter(orderUserId, "orderUserId");
    }
}
