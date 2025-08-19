package X;

import android.content.SharedPreferences;
import android.os.Message;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0fvP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1150080fvP implements InterfaceC1150110fvS {
    public static final C1150080fvP f = new C1150080fvP();
    public final HandlerC1150100fvR a;
    public List<InterfaceC1150090fvQ> b;
    public final WeakReference<List<InterfaceC1150090fvQ>> c;
    public volatile boolean d;
    public long e;

    public final boolean LIZIZ() {
        LuckyCatConfigManager luckyCatConfigManager = LuckyCatConfigManager.getInstance();
        if (luckyCatConfigManager == null) {
            return false;
        }
        String strValueOf = String.valueOf(luckyCatConfigManager.getUserId());
        if (TextUtils.isEmpty(strValueOf)) {
            return false;
        }
        return strValueOf.equals(C1150310fvm.LIZ().LIZJ("polaris_pre_active_user", ""));
    }

    public C1150080fvP() {
        HandlerC1150100fvR handlerC1150100fvR = new HandlerC1150100fvR(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
        QmiHandler.setName2(handlerC1150100fvR, "LuckyCatActiveStatusManager_<init>_mHandler");
        this.a = handlerC1150100fvR;
        this.b = new ArrayList();
        this.c = new WeakReference<>(this.b);
        this.d = true;
        this.e = 0L;
        if (LuckyCatConfigManager.getInstance().getApplication() != null) {
            C1150310fvm c1150310fvmLIZ = C1150310fvm.LIZ();
            c1150310fvmLIZ.LJ("enable_polaris_active_status_time");
            long j = c1150310fvmLIZ.LIZ.getLong("enable_polaris_active_status_time", 0L);
            this.e = j;
            if (j <= 0) {
                this.e = System.currentTimeMillis();
                C1150310fvm c1150310fvmLIZ2 = C1150310fvm.LIZ();
                long j2 = this.e;
                c1150310fvmLIZ2.LJ("enable_polaris_active_status_time");
                SharedPreferences.Editor editorEdit = c1150310fvmLIZ2.LIZ.edit();
                editorEdit.putLong("enable_polaris_active_status_time", j2);
                editorEdit.apply();
            }
        }
        LIZJ();
    }

    public final void LIZJ() {
        if (LuckyCatConfigManager.getInstance().getApplication() == null) {
            return;
        }
        C1150120fvT c1150120fvT = C1140120ffL.LIZ;
        String str = "false";
        String strLIZJ = c1150120fvT.LIZJ("is_tab_stop_prize", "false");
        if (!TextUtils.isEmpty(strLIZJ)) {
            str = strLIZJ;
        }
        boolean z = true;
        if (!Boolean.getBoolean(str)) {
            LIZ(true);
            return;
        }
        int iLIZ = c1150120fvT.LIZ("new_user_active_days", 14);
        int iLIZ2 = c1150120fvT.LIZ("tab_no_active_days", 7);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.e <= iLIZ * 86400000) {
            LIZ(true);
            return;
        }
        C1150310fvm c1150310fvmLIZ = C1150310fvm.LIZ();
        c1150310fvmLIZ.LJ("polaris_pre_active");
        long j = 0;
        long j2 = c1150310fvmLIZ.LIZ.getLong("polaris_pre_active", 0L);
        if (LIZIZ()) {
            j = j2;
        }
        if (jCurrentTimeMillis - j > iLIZ2 * 86400000) {
            z = false;
        }
        LIZ(z);
    }

    public final void LIZ(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("changeActiveStatus status : ");
        sb.append(z);
        StringBuilderCache.release(sb);
        if (this.d != z) {
            this.d = z;
            this.a.sendEmptyMessage(0);
        }
    }

    @Override // X.InterfaceC1150110fvS
    public final void handleMsg(Message message) {
        WeakReference<List<InterfaceC1150090fvQ>> weakReference;
        if (message.what == 0 && (weakReference = this.c) != null && weakReference.get() != null && this.c.get().size() != 0) {
            Iterator<InterfaceC1150090fvQ> it = this.c.get().iterator();
            while (it.hasNext() && it.next() != null) {
            }
        }
    }
}
