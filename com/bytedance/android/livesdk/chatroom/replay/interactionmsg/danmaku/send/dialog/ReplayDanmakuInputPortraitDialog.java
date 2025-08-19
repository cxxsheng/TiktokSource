package com.bytedance.android.livesdk.chatroom.replay.interactionmsg.danmaku.send.dialog;

import X.C07QD;
import X.C1900007Pn;
import X.InterfaceC1726706ik;
import X.InterfaceC1727406ir;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.subjects.BehaviorSubject;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class ReplayDanmakuInputPortraitDialog extends ReplayDanmakuInputDialog implements InterfaceC1726706ik {
    public void setDataCenter(DataCenter dataCenter) {
    }

    @Override // X.InterfaceC1726706ik
    public void setInputListener(InterfaceC1727406ir interfaceC1727406ir) {
    }

    @Override // X.InterfaceC1726706ik
    public void updateBanned(boolean z) {
    }

    public void updateDanmu(boolean z) {
    }

    @Override // X.InterfaceC1726706ik
    public void updateInput(String str) {
    }

    @Override // X.InterfaceC1726706ik
    public void dismissInputDialog() {
        BehaviorSubject<Boolean> behaviorSubject;
        C07QD callerContext = getCallerContext();
        if (callerContext != null && (behaviorSubject = callerContext.LIZ) != null) {
            behaviorSubject.onNext(Boolean.TRUE);
        }
    }

    public void hideSoftKeyBoard() {
        BehaviorSubject<Boolean> behaviorSubject;
        C07QD callerContext = getCallerContext();
        if (callerContext != null && (behaviorSubject = callerContext.LIZ) != null) {
            behaviorSubject.onNext(Boolean.TRUE);
        }
    }

    @Override // X.InterfaceC1726706ik
    public void show(Activity activity, String str) {
        String str2;
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        FragmentManager supportFragmentManager = ((FragmentActivity) activity).getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        super.show(supportFragmentManager, str);
        int i = getDialogParam().LIZ;
        DataCenter dataCenter = getDialogParam().LIZIZ;
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        C1900007Pn.LIZ = i;
        if (i != 1 && i != 2) {
            str2 = "unknown";
        } else {
            str2 = "send_barrage";
        }
        C1900007Pn.LIZIZ = str2;
        C1900007Pn.LIZJ = dataCenter;
    }
}
