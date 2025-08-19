package X;

import android.text.TextUtils;
import android.widget.CompoundButton;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.database.ProcessSpData;

/* renamed from: X.0J65, reason: invalid class name */
/* loaded from: classes4.dex */
public class C0J65 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C0J64 a;

    @Override // java.lang.Runnable
    public final void run() {
        this.a.LIZIZ.r.setChecked(TextUtils.equals(ProcessSpData.getString("MiniAppOpenAppVersionTypeFile", this.a.LIZIZ.s, SchemaInfo.VersionType.current.name()), SchemaInfo.VersionType.latest.name()));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener(this.a.LIZIZ.r, new CompoundButton.OnCheckedChangeListener() { // from class: X.0J66
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                if (z) {
                    ProcessSpData.saveSpData("MiniAppOpenAppVersionTypeFile", this.a.a.LIZIZ.s, SchemaInfo.VersionType.latest.name());
                } else {
                    ProcessSpData.saveSpData("MiniAppOpenAppVersionTypeFile", this.a.a.LIZIZ.s, "none");
                }
            }
        });
        this.a.LIZIZ.q.setVisibility(0);
        BdpLogger.i("AboutView", "open latest switch success");
        Runnable runnable = this.a.LIZ;
        if (runnable != null) {
            runnable.run();
        }
    }

    public C0J65(C0J64 c0j64) {
        this.a = c0j64;
    }
}
