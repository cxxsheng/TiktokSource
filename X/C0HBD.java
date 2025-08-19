package X;

import android.text.TextUtils;
import com.bytedance.common.model.ProcessEnum;
import com.bytedance.common.process.cross.CrossProcessHelper;
import com.bytedance.common.process.cross.ICrossProcessAbilityInitListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;

/* renamed from: X.0HBD, reason: invalid class name */
/* loaded from: classes3.dex */
public class C0HBD implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C0HBG a;

    @Override // java.lang.Runnable
    public final void run() {
        CrossProcessHelper.getInstance().addTargetProcessAbilityInitListener(ProcessEnum.MAIN, new ICrossProcessAbilityInitListener() { // from class: X.0HBE
            @Override // com.bytedance.common.process.cross.ICrossProcessAbilityInitListener
            public final void initFinished() {
                ArrayList arrayList = new ArrayList();
                arrayList.add("get_cur_app_status");
                CrossProcessHelper crossProcessHelper = CrossProcessHelper.getInstance();
                ProcessEnum processEnum = ProcessEnum.MAIN;
                this.LIZ.a.getClass();
                String strCallMethod = crossProcessHelper.callMethod(processEnum, "onAppStatusChanged", arrayList);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("success connection with main process,cur is in background:");
                sb.append(strCallMethod);
                sb.append(" mIsInBackGround:");
                sb.append(C0HBG.i);
                C0HZA.LJI("AppStatusObserverForChildProcess", StringBuilderCache.release(sb));
                if (!TextUtils.isEmpty(strCallMethod) && !Boolean.parseBoolean(strCallMethod) && C0HBG.i) {
                    this.LIZ.a.LIZJ();
                }
            }
        });
    }

    public C0HBD(C0HBG c0hbg) {
        this.a = c0hbg;
    }
}
