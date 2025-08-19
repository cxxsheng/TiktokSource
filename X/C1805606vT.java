package X;

import O.O;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.06vT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1805606vT {
    public ArrayList<C1805706vU> LIZ;
    public ArrayList<C1805706vU> LIZIZ;

    public C1805606vT() {
        ArrayList<C1805706vU> arrayListLIZJ = LIZJ(new SSettingKey<String>() { // from class: X.06vX
        }.getValue());
        if (arrayListLIZJ != null && arrayListLIZJ.size() != 0) {
            ArrayList arrayListLIZJ2 = LIZJ(LivePluginProperties.LIVE_GROUP_TOOLBAR_RED_DOT_LOCAL_SETTING.LIZ());
            if (arrayListLIZJ2 != null && arrayListLIZJ2.size() > 0) {
                Iterator<C1805706vU> it = arrayListLIZJ.iterator();
                while (it.hasNext()) {
                    C1805706vU next = it.next();
                    C1805706vU c1805706vULIZ = LIZ(next.LIZ, arrayListLIZJ2);
                    if (c1805706vULIZ != null) {
                        next.LIZJ = c1805706vULIZ.LIZJ;
                        arrayListLIZJ2.remove(c1805706vULIZ);
                    }
                }
            }
            this.LIZ = arrayListLIZJ;
            this.LIZIZ = new ArrayList<>();
        }
    }

    public static ArrayList LIZJ(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                return (ArrayList) C1713006gX.LIZLLL().LIZJ().fromJson(str, new TypeToken<List<C1805706vU>>() { // from class: X.06vV
                }.getType());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.to.too22", "inreddotset", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                ALogger.e("ToolbarMoreRedDotManager", e);
                return null;
            }
        }
        return null;
    }

    public final void LIZIZ(String str) {
        C1805706vU c1805706vULIZ = LIZ(str, this.LIZIZ);
        if (c1805706vULIZ != null) {
            c1805706vULIZ.LIZJ = c1805706vULIZ.LIZIZ;
            if (this.LIZ != null) {
                try {
                    String json = GsonHelper.get().toJson(this.LIZ);
                    ALogger.e("ToolbarMoreRedDotManager", O.C("saveRedDotSetting fullInfo: ", json));
                    C289910BHu.LJ(LivePluginProperties.LIVE_GROUP_TOOLBAR_RED_DOT_LOCAL_SETTING, json);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.to.too22", "sareddotset", "java/lang/Exception", ProfileManager.VERSION);
                    ALogger.e("ToolbarMoreRedDotManager", e);
                }
            }
        }
    }

    public final void LJ(List<String> list) {
        ArrayList<C1805706vU> arrayList = this.LIZ;
        if (arrayList != null && arrayList.size() != 0) {
            ArrayList<C1805706vU> arrayList2 = this.LIZIZ;
            if (arrayList2 != null) {
                arrayList2.clear();
            }
            if (list != null && list.size() > 0) {
                Iterator<String> it = list.iterator();
                while (it.hasNext()) {
                    C1805706vU c1805706vULIZ = LIZ(it.next(), this.LIZ);
                    if (c1805706vULIZ != null && c1805706vULIZ.LIZJ < c1805706vULIZ.LIZIZ) {
                        this.LIZIZ.add(c1805706vULIZ);
                    }
                }
            }
        }
    }

    public static C1805706vU LIZ(String str, ArrayList arrayList) {
        if (!TextUtils.isEmpty(str) && arrayList != null && arrayList.size() > 0) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                C1805706vU c1805706vU = (C1805706vU) it.next();
                if (c1805706vU.LIZ.equals(str)) {
                    return c1805706vU;
                }
            }
            return null;
        }
        return null;
    }

    public final boolean LIZLLL(ExtendedToolbarButton extendedToolbarButton, C078V c078v) {
        C078W c078wLJIIL;
        C1805706vU c1805706vULIZ;
        if (c078v == null || (c078wLJIIL = c078v.LJIIL(extendedToolbarButton)) == null) {
            return false;
        }
        if (c078wLJIIL.showRedDot()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(extendedToolbarButton.LJFF());
            sb.append(" show red dot by behavior control");
            ALogger.d("toolbar-red-dot", StringBuilderCache.release(sb));
            return true;
        }
        if ((C1805906vW.LIZ.getValue().booleanValue() && extendedToolbarButton == ToolbarButton.HASH_TAG.extended()) || (c1805706vULIZ = LIZ(extendedToolbarButton.LJFF(), this.LIZIZ)) == null || c1805706vULIZ.LIZJ >= c1805706vULIZ.LIZIZ) {
            return false;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(extendedToolbarButton.LJFF());
        sb2.append(" show red dot by setting control");
        ALogger.d("toolbar-red-dot", StringBuilderCache.release(sb2));
        return true;
    }
}
