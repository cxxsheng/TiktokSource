package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.livesdk.interactivity.interactive.VSMsgBoardDataContext;
import com.bytedance.android.livesdk.interactivity.interactive.dialog.VSMsgBoardPortraitInputDialog;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ugc.live.sdk.message.wrsc.WRDSManager;
import io.reactivex.disposables.CompositeDisposable;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.07ca, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public abstract class AbstractC1943307ca extends LiveRecyclableWidget {
    public final CompositeDisposable a = new CompositeDisposable();
    public VSMsgBoardDataContext b;
    public VSMsgBoardPortraitInputDialog c;
    public boolean d;

    public abstract Map<String, String> Ig();

    public abstract InterfaceC1702406ep<InterfaceC1607800rpf> Jg(DataCenter dataCenter);

    public abstract WRDSManager Kg(DataCenter dataCenter);

    public abstract void Lg(String str, String str2, Map map);

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        this.a.clear();
        VSMsgBoardPortraitInputDialog vSMsgBoardPortraitInputDialog = this.c;
        if (vSMsgBoardPortraitInputDialog != null) {
            vSMsgBoardPortraitInputDialog.dismissAllowingStateLoss();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x02af  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x02c5 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0201  */
    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onLoad(java.lang.Object[] r14) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 717
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC1943307ca.onLoad(java.lang.Object[]):void");
    }

    public static void th(String str, String str2, JSONObject jSONObject) throws JSONException {
        try {
            jSONObject.put(str, Long.parseLong(str2));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.int5.vsm1", "pulontjob", "java/lang/Exception", ProfileManager.VERSION);
            jSONObject.put(str, 0L);
        }
    }
}
