package X;

import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import java.util.LinkedList;
import java.util.Queue;

/* renamed from: X.0BqY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C304910BqY extends AbstractC304870BqU implements Observer<KVData> {
    public final InterfaceC304790BqM b;
    public final C1450390njm c;
    public final Queue<KVData> d = new LinkedList();

    @Override // X.AbstractC304870BqU, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.removeObserver(this);
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        KVData kVData = (KVData) obj;
        if (isViewValid() && kVData != null && kVData.getKey() != null && kVData.getData() != null) {
            if (!this.a) {
                ((LinkedList) this.d).offer(kVData);
                return;
            }
            String key = kVData.getKey();
            key.getClass();
            if (!key.equals("cmd_interact_state_change")) {
                return;
            }
            C304610Bq4 c304610Bq4 = (C304610Bq4) kVData.getData();
            int i = c304610Bq4.LIZ;
            if (i == 7) {
                C1450390njm c1450390njm = this.c;
                c1450390njm.c = true;
                InterfaceC1450130njM interfaceC1450130njM = c1450390njm.f3343m;
                if (interfaceC1450130njM == null) {
                    return;
                }
                interfaceC1450130njM.onStart();
                return;
            }
            if (i == 8) {
                this.c.c = false;
                return;
            }
            if (i == 10) {
                if (this.b.getView() == null) {
                    return;
                }
                ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b.getView(), R.id.amg);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
                View view = (View) c304610Bq4.LIZIZ;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new WindowManager.LayoutParams(-1, -1));
                viewGroup.addView(view);
                return;
            }
            if (i != 11 || this.b.getView() == null) {
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews((ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b.getView(), R.id.amg));
        }
    }

    public C304910BqY(InterfaceC304790BqM interfaceC304790BqM, DataCenter dataCenter, C1450390njm c1450390njm) {
        this.b = interfaceC304790BqM;
        this.c = c1450390njm;
        this.dataCenter = dataCenter;
        dataCenter.observeForever("cmd_interact_state_change", this);
    }
}
