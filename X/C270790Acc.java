package X;

import android.content.Context;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.android.live.liveinteract.api.chatroom.model.LinkApplyType;
import com.bytedance.android.live.liveinteract.api.fulllink.InteractLinkFullLinkMonitor;
import com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor;
import com.bytedance.android.live.liveinteract.plantform.permission.model.BaseCheckException;
import com.bytedance.android.live.liveinteract.plantform.permission.model.LinkCheckResult;
import com.bytedance.android.live.liveinteract.plantform.permission.model.OperateType;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0Acc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C270790Acc implements InterfaceC270250Abk {
    @Override // X.InterfaceC270250Abk
    public final int nr() {
        return C270580AcH.LIZ();
    }

    @Override // X.InterfaceC270250Abk
    public final void pb(C04YE<Boolean> c04ye) {
        Lazy lazy = KtvSettingHelper.LIZ;
        C0CC1.LJIIJJI.getClass();
        C0CC1 c0cc1LIZ = C0CC0.LIZ();
        if (c0cc1LIZ != null) {
            c0cc1LIZ.cancelApply(c04ye, true, null);
        }
    }

    @Override // X.InterfaceC270250Abk
    public final void W01(Long l, C270240Abj listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        listener.onSuccess();
    }

    @Override // X.InterfaceC270250Abk
    public final void rQ0(Context context, IRoom room, final C270540AcD listener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Lazy lazy = KtvSettingHelper.LIZ;
        OperateType operateType = OperateType.APPLY;
        ArrayList arrayList = new ArrayList();
        arrayList.add(C0CP9.LIZ(operateType, 2));
        arrayList.add(new C1GK9(context, operateType, 2));
        arrayList.add(new C1I66(context, operateType, 2));
        arrayList.add(new C1GKM(context));
        arrayList.add(new C1GK3(context, operateType, 2));
        arrayList.add(new C1I65(context, operateType, 2));
        arrayList.add(new C0CP7(context, operateType));
        C0CJY.LIZ(arrayList).LIZIZ(new InterfaceC315710CJa<LinkCheckResult>() { // from class: X.0Acr
            @Override // X.InterfaceC315710CJa
            public final void LIZ(BaseCheckException exception) throws JSONException {
                Intrinsics.checkNotNullParameter(exception, "exception");
                listener.onFailed(exception);
                InteractLinkFullLinkMonitor.LJ(OperateType.APPLY.ordinal(), 2, exception);
                TalkRoomBusinessFullLinkMonitor.LIZ.getClass();
                TalkRoomBusinessFullLinkMonitor.LJJJLL(exception);
                C0CB7.LJJJJI(exception);
            }

            @Override // X.InterfaceC315710CJa
            public final void onResult(LinkCheckResult linkCheckResult) throws JSONException {
                listener.onSuccess();
                InteractLinkFullLinkMonitor.LJFF(OperateType.APPLY.ordinal(), 2);
                TalkRoomBusinessFullLinkMonitor.LIZ.getClass();
                TalkRoomBusinessFullLinkMonitor.LJJJLZIJ();
                C0CB7.LJJJJIZL();
            }
        });
    }

    @Override // X.InterfaceC270250Abk
    public final void Hk(KtvMusic ktvMusic, String str, LinkApplyType applyType, InterfaceC270600AcJ interfaceC270600AcJ) {
        C0CC1 c0cc1LIZ;
        Intrinsics.checkNotNullParameter(applyType, "applyType");
        Lazy lazy = KtvSettingHelper.LIZ;
        if (C0CC1.LJIIJJI != null && (c0cc1LIZ = C0CC0.LIZ()) != null) {
            c0cc1LIZ.ktvApply(ktvMusic, str, applyType, 102, interfaceC270600AcJ);
        }
    }
}
